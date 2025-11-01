package com.facebook.messaging.montage.msys;

import android.content.Context;
import com.facebook.inject.FbInjector;
import kotlin.Deprecated;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;

@Deprecated(message = "Temporary until we can ship msys thread list and kill threadsCache")
/* loaded from: classes4.dex */
public final class MontageMsysThreadListBroadcastListener {
    public final C273418w A00 = C273518x.A00(67424);

    public MontageMsysThreadListBroadcastListener() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        C273318u.A01(contextA00, 67065);
    }
}
