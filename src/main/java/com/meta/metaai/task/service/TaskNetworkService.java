package com.meta.metaai.task.service;

import android.content.Context;
import p000X.AnonymousClass473;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C4JT;
import p000X.EnumC39894Iwd;

/* loaded from: classes8.dex */
public final class TaskNetworkService {
    public Context A00;
    public C4JT A01;
    public AnonymousClass473 A02;

    public static final String A00(EnumC39894Iwd enumC39894Iwd) {
        String str;
        int iOrdinal = enumC39894Iwd.ordinal();
        if (iOrdinal == 0) {
            str = "HOURLY";
        } else if (iOrdinal == 1) {
            str = "DAILY";
        } else if (iOrdinal == 2) {
            str = "WEEKLY";
        } else if (iOrdinal == 3) {
            str = "MONTHLY";
        } else {
            if (iOrdinal != 4) {
                throw C18N.A16();
            }
            str = "ONE_TIME";
        }
        return C24750yX.A04(str);
    }
}
