package com.facebook.messaging.rtc.incall.plugins.notification.feature.lowbatterynotification;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.rtc.incall.plugins.notification.feature.lowbatterynotification.LowBatteryNotificationImplementation;
import com.facebook.rsys.call.gen.CallModel;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import p000X.AQN;
import p000X.AbstractC165607oQ;
import p000X.AbstractC186988qx;
import p000X.AbstractC199529br;
import p000X.AbstractC29061Hl;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass933;
import p000X.C188518uc;
import p000X.C18P;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C99234kL;
import p000X.InterfaceC163487kX;

/* loaded from: classes5.dex */
public final class LowBatteryNotificationImplementation extends AbstractC199529br {
    public final Context A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final AnonymousClass933 A09;
    public final C188518uc A0A;
    public final FbUserSession A0B;
    public final AtomicBoolean A0C;

    /* JADX WARN: Type inference failed for: r0v17, types: [X.933] */
    public LowBatteryNotificationImplementation(FbUserSession fbUserSession, Context context) {
        C18P.A1I(context, fbUserSession);
        this.A00 = context;
        this.A0B = fbUserSession;
        this.A03 = C273318u.A01(context, 66204);
        this.A05 = C273518x.A00(66371);
        this.A01 = C273518x.A00(115534);
        this.A08 = C273518x.A00(16426);
        this.A07 = C273318u.A00(66518);
        this.A0C = AbstractC93744aC.A10();
        this.A04 = AbstractC165607oQ.A0T(fbUserSession);
        this.A0A = new C188518uc(this, 13);
        this.A06 = AbstractC29061Hl.A02(fbUserSession, 65971);
        this.A02 = AbstractC29061Hl.A02(fbUserSession, 68174);
        this.A09 = new InterfaceC163487kX() { // from class: X.933
            @Override // p000X.InterfaceC163487kX
            public void BrH() {
                LowBatteryNotificationImplementation lowBatteryNotificationImplementation = this.A00;
                LowBatteryNotificationImplementation.A00(lowBatteryNotificationImplementation, AbstractC165637oT.A0k(lowBatteryNotificationImplementation.A04));
            }

            @Override // p000X.InterfaceC163487kX
            public void CLU(Intent intent) {
            }
        };
    }

    public static final void A00(LowBatteryNotificationImplementation lowBatteryNotificationImplementation, AbstractC186988qx abstractC186988qx) {
        CallModel callModelA01 = AbstractC186988qx.A01(abstractC186988qx);
        if (callModelA01 != null && callModelA01.inCallState == 7 && ((C99234kL) C273418w.A0D(lowBatteryNotificationImplementation.A01)).A04(15) && ((AbstractC199529br) lowBatteryNotificationImplementation).A00 != null && lowBatteryNotificationImplementation.A0C.compareAndSet(false, true)) {
            AbstractC93754aD.A0z(lowBatteryNotificationImplementation.A08).schedule(new AQN(lowBatteryNotificationImplementation), 5L, TimeUnit.SECONDS);
        }
    }
}
