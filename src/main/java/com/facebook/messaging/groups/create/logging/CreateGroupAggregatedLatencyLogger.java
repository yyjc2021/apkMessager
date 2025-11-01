package com.facebook.messaging.groups.create.logging;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.time.RealtimeSinceBootClock;
import java.io.Serializable;
import p000X.AbstractC165607oQ;
import p000X.AbstractC272018e;
import p000X.AbstractC34250GEt;
import p000X.AbstractC93734aB;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C27U;
import p000X.C33013Fhq;
import p000X.C34996Gio;
import p000X.FL8;
import p000X.GRV;
import p000X.HRB;

/* loaded from: classes7.dex */
public final class CreateGroupAggregatedLatencyLogger {
    public final GRV A03;
    public final HRB A05;
    public final C33013Fhq A06 = (C33013Fhq) AbstractC272018e.A05(101047);
    public final C273418w A02 = AbstractC93734aB.A0d();
    public final RealtimeSinceBootClock A00 = (RealtimeSinceBootClock) C272118f.A01(65753);
    public final C27U A04 = (C27U) C272118f.A01(16750);
    public final C273418w A01 = AbstractC165607oQ.A0O();

    public final class LatencyInfo implements Serializable {
        public long appStartMs;
        public long appSuccessMs;
        public String creationType;
        public long preRequestMs;
        public long requestPubAckMs;
        public long requestPublishedMs;
        public long requestResponseMs;
        public boolean sameMqttConnection;
        public long startMqttConnectionMs;
        public long startMs;
        public long uiSuccessMs;
        public long webSuccessMs;
    }

    public CreateGroupAggregatedLatencyLogger() {
        C34996Gio c34996Gio = new C34996Gio(this);
        this.A05 = c34996Gio;
        this.A03 = new GRV(c34996Gio);
    }

    public final void A00(FbUserSession fbUserSession, long j) {
        C24750yX.A0G(fbUserSession, 0);
        AbstractC34250GEt.A01(this.A03, FL8.A03, j);
    }

    public final void A01(FbUserSession fbUserSession, long j) {
        C24750yX.A0G(fbUserSession, 0);
        AbstractC34250GEt.A01(this.A03, FL8.A04, j);
    }

    public final void A02(FbUserSession fbUserSession, long j) {
        C24750yX.A0G(fbUserSession, 0);
        AbstractC34250GEt.A01(this.A03, FL8.A07, j);
    }

    public final void A03(FbUserSession fbUserSession, long j) {
        C24750yX.A0G(fbUserSession, 0);
        AbstractC34250GEt.A01(this.A03, FL8.A08, j);
    }
}
