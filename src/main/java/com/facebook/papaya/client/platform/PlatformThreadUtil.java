package com.facebook.papaya.client.platform;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import p000X.AbstractC10760Rg;
import p000X.ThreadFactoryC44817L6y;

/* loaded from: classes5.dex */
public class PlatformThreadUtil {
    public static ScheduledExecutorService createExecutor(String str) {
        if (str.equals("scheduling_thread")) {
            return Executors.newSingleThreadScheduledExecutor(new ThreadFactoryC44817L6y(5));
        }
        if (str.equals("random_thread")) {
            return Executors.newScheduledThreadPool(5, new ThreadFactoryC44817L6y(6));
        }
        throw AbstractC10760Rg.A04("No executor for type ", str);
    }
}
