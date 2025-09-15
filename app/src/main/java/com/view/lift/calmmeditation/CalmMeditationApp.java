package com.view.lift.calmmeditation;

import android.app.Application;

import com.google.android.exoplayer2.util.Log;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class CalmMeditationApp extends Application {

    @Override
    public void onCreate() {
        super.onCreate();

        Log.setLogger(new TimestampLogger());
    }

    static final class TimestampLogger implements Log.Logger {
        private String now() {
            return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.US).format(new Date());
        }

        private String sanitize(String message) {
            return message == null ? "" : message.replace("/DefaultLogger", "");
        }

        private String fmt(String message) {
            return "[" + now() + "] " + sanitize(message);
        }

        @Override
        public void d(String tag, String message) {
            android.util.Log.d(tag, fmt(message));
        }

        @Override
        public void i(String tag, String message) {
            android.util.Log.i(tag, fmt(message));
        }

        @Override
        public void w(String tag, String message) {
            android.util.Log.w(tag, fmt(message));
        }

        @Override
        public void e(String tag, String message) {
            android.util.Log.e(tag, fmt(message));
        }
    }
}

