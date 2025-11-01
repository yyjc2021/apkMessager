package com.facebook.common.dextricks;

import android.content.Context;
import java.lang.reflect.InvocationTargetException;
import p000X.AnonymousClass001;

/* loaded from: classes.dex */
public class ZOptEagerInvoke {
    public static void run(Context context) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            Class.forName("com.facebook.common.zopt.ZOpt").getMethod("notePostColdStart", Context.class, Boolean.class).invoke(null, context, null);
        } catch (Exception e) {
            throw AnonymousClass001.A0U(e);
        }
    }
}
