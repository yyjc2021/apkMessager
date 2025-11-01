package com.facebook.proxygen.utils;

import p000X.AnonymousClass001;

/* loaded from: classes2.dex */
public final class Preconditions {
    public static Object checkNotNull(Object obj) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException();
    }

    public static void checkState(boolean z) {
        if (!z) {
            throw new IllegalStateException();
        }
    }

    public static Object checkNotNull(Object obj, Object obj2) {
        if (obj != null) {
            return obj;
        }
        throw AnonymousClass001.A0R(String.valueOf(obj2));
    }

    public static void checkState(boolean z, Object obj) {
        if (z) {
        } else {
            throw AnonymousClass001.A0P(String.valueOf(obj));
        }
    }
}
