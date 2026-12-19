package com.arafanur.clashsovereign

import android.content.Context
import android.content.Intent
import android.view.View
import android.widget.RemoteViews
import android.widget.RemoteViewsService

class TimelineWidgetService : RemoteViewsService() {
    override fun onGetViewFactory(intent: Intent): RemoteViewsFactory {
        return TimelineFactory(applicationContext)
    }
}

class TimelineFactory(private val context: Context) : RemoteViewsService.RemoteViewsFactory {
    private var timers: List<ActiveTimer> = emptyList()
    private var maxRem: Long = 1L

    override fun onCreate() {}

    override fun onDataSetChanged() {
        val prefs = context.getSharedPreferences("clash_widget_prefs", Context.MODE_PRIVATE)
        val raw = prefs.getString("village_json", null)
        timers = if (raw != null) ClashParser.parseTimers(raw) ?: emptyList() else emptyList()
        maxRem = maxOf(timers.maxOfOrNull { it.remainingSec } ?: 1L, 1L)
    }

    override fun onDestroy() {}
    override fun getCount(): Int = timers.size

    override fun getViewAt(position: Int): RemoteViews {
        val rv = RemoteViews(context.packageName, R.layout.widget_timeline_item)
        if (position >= timers.size) return rv
        val item = timers[position]

        rv.setTextViewText(R.id.item_name, item.name)
        rv.setTextViewText(R.id.item_lvl, "Lv${item.targetLvl}")
        rv.setTextViewText(R.id.item_time, ClashParser.formatShort(item.remainingSec))

        val pct = maxOf(5, ((item.remainingSec * 100) / maxRem).toInt())

        // Show only the matching colored progress bar
        val barIds = mapOf(
            "builder" to R.id.bar_builder,
            "hero" to R.id.bar_hero,
            "lab" to R.id.bar_lab,
            "pet" to R.id.bar_pet,
            "bb" to R.id.bar_bb
        )
        for ((type, id) in barIds) {
            if (type == item.type) {
                rv.setViewVisibility(id, View.VISIBLE)
                rv.setProgressBar(id, 100, pct, false)
            } else {
                rv.setViewVisibility(id, View.GONE)
            }
        }

        return rv
    }

    override fun getLoadingView(): RemoteViews? = null
    override fun getViewTypeCount(): Int = 1
    override fun getItemId(position: Int): Long = position.toLong()
    override fun hasStableIds(): Boolean = false
}
