package com.facebook.messaging.events.plugins.p048qp.publicchats;

import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import p000X.AbstractC93754aD;
import p000X.BQZ;
import p000X.C18P;
import p000X.C273418w;

/* loaded from: classes9.dex */
public final class EventBanner {
    public Context A00;
    public LiveData A01;
    public Observer A02;
    public FbUserSession A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public ThreadKey A07;
    public ThreadSummary A08;

    public static final int A00(BQZ bqz, EventBanner eventBanner) {
        long jA00 = C273418w.A00(eventBanner.A04);
        Long l = bqz.A06;
        if (jA00 < AbstractC93754aD.A0A(l) - 86400000) {
            return 1;
        }
        if (C273418w.A00(eventBanner.A04) < (l != null ? l.longValue() : 0L)) {
            return 2;
        }
        Long l2 = bqz.A05;
        return Math.max(AbstractC93754aD.A0A(l), l2 != null ? l2.longValue() : 0L) > C18P.A0P().now() ? 3 : 0;
    }
}
