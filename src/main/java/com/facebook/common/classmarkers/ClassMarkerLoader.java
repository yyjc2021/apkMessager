package com.facebook.common.classmarkers;

import android.util.Log;

/* loaded from: classes2.dex */
public final class ClassMarkerLoader {
    public static final String TAG = "ClassMarkerLoader";

    public static void loadClass(String str) throws ClassNotFoundException {
        try {
            Class.forName(str);
        } catch (ClassNotFoundException e) {
            Log.e(TAG, String.format("Class %s not found", str), e);
        }
    }

    public static void loadColdStartClassPreloadingStartMarker() throws ClassNotFoundException {
        loadClass("com.facebook.common.classmarkers.ColdStartClassPreloadingMarkerStart");
    }

    public static void loadColdStartDDRunMarker() throws ClassNotFoundException {
        loadClass("com.facebook.common.classmarkers.IsColdStartDDRun");
    }

    public static void loadColdStartTTIRunMarker() throws ClassNotFoundException {
        loadClass("com.facebook.common.classmarkers.IsColdStartTTIRun");
    }

    public static void loadColdStartTTRCRunMarker() throws ClassNotFoundException {
        loadClass("com.facebook.common.classmarkers.IsColdStartTTRCRun");
    }

    public static void loadIsAnyIGColdStartMarker() throws ClassNotFoundException {
        loadClass("com.facebook.common.classmarkers.IsAnyIGColdStart");
    }

    public static void loadIsBackgroundRestartFinishMarker() throws ClassNotFoundException {
        loadClass("com.facebook.common.classmarkers.IsBackgroundRestartFinish");
    }

    public static void loadIsClassPreloadRunMarker() throws ClassNotFoundException {
        loadClass("com.facebook.common.classmarkers.IsClassPreloadRun");
    }

    public static void loadIsColdStartRunMarker() throws ClassNotFoundException {
        loadClass("com.facebook.common.classmarkers.IsColdStartRun");
    }

    public static void loadIsIGColdStartFromLauncherMarker() throws ClassNotFoundException {
        loadClass("com.facebook.common.classmarkers.IsIGColdStartFromLauncher");
    }

    public static void loadIsIGColdStartToFeedMarker() throws ClassNotFoundException {
        loadClass("com.facebook.common.classmarkers.IsIGColdStartToFeed");
    }

    public static void loadIsMessengerStartToInboxFinishMarker() throws ClassNotFoundException {
        loadClass("com.facebook.common.classmarkers.IsMessengerStartToInboxFinish");
    }

    public static void loadIsMessengerStartupBeginMarker() throws ClassNotFoundException {
        loadClass("com.facebook.common.classmarkers.IsMessengerStartupBegin");
    }

    public static void loadIsNotColdStartRunMarker() throws ClassNotFoundException {
        loadClass("com.facebook.common.classmarkers.IsNotColdStartRun");
    }

    public static void loadLiteLoginMessageSentMarker() throws ClassNotFoundException {
        loadClass("com.facebook.common.classmarkers.LiteLoginMessageSent");
    }

    public static void loadLiteSessionMessageReceived() throws ClassNotFoundException {
        loadClass("com.facebook.common.classmarkers.LiteSessionMessageReceived");
    }

    public static void loadMessengerStartToThreadFinishMarker() throws ClassNotFoundException {
        loadClass("com.facebook.common.classmarkers.IsMessengerStartToThreadFinish");
    }

    public static void loadMessengerThreadListToThreadViewEndMarker() throws ClassNotFoundException {
        loadClass("com.facebook.common.classmarkers.IsMessengerThreadListToThreadViewEnd");
    }

    public static void loadMessengerThreadListToThreadViewNotPreloadedMarker() throws ClassNotFoundException {
        loadClass("com.facebook.common.classmarkers.IsMessengerThreadListToThreadViewNotPreloaded");
    }

    public static void loadMessengerThreadListToThreadViewPreLoadedMarker() throws ClassNotFoundException {
        loadClass("com.facebook.common.classmarkers.IsMessengerThreadListToThreadViewPreLoaded");
    }

    public static void loadMessengerThreadListToThreadViewPreRenderedMarker() throws ClassNotFoundException {
        loadClass("com.facebook.common.classmarkers.IsMessengerThreadListToThreadViewPreRendered");
    }

    public static void loadMessengerThreadListToThreadViewStartMarker() throws ClassNotFoundException {
        loadClass("com.facebook.common.classmarkers.IsMessengerThreadListToThreadViewStart");
    }

    public static void loadMessengerWarmStartupBeginMarker() throws ClassNotFoundException {
        loadClass("com.facebook.common.classmarkers.IsMessengerWarmStartBegin");
    }

    public static void loadStoriesColdStartTTIRunMarker() throws ClassNotFoundException {
        loadClass("com.facebook.common.classmarkers.IsStoriesColdStartTTIRun");
    }
}
