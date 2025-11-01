package com.facebook.messaging.groups.create.logging;

import com.facebook.auth.usersession.FbUserSession;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import java.io.Serializable;
import kotlin.enums.EnumEntries;
import p000X.AbstractC165607oQ;
import p000X.AbstractC269016z;
import p000X.AbstractC272018e;
import p000X.AbstractC93734aB;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C33013Fhq;
import p000X.C34082G3u;
import p000X.C34997Gip;
import p000X.EnumC32457FKz;
import p000X.GRV;
import p000X.HRB;
import p000X.MDo;

/* loaded from: classes7.dex */
public final class CreateGroupAggregatedReliabilityLogger {
    public final GRV A02;
    public final HRB A03;
    public final C33013Fhq A04 = (C33013Fhq) AbstractC272018e.A05(101047);
    public final C273418w A00 = AbstractC93734aB.A0d();
    public final C273418w A01 = AbstractC165607oQ.A0O();

    public final class ReliabilityInfo implements Serializable {
        public String creationType;
        public int errorCode;
        public long firstAttemptTimestamp;
        public int graphRequests;
        public int mqttRequests;
        public Outcome outcome;
        public long timeSinceFirstAttempt;

        public final class Outcome extends Enum {
            public static final /* synthetic */ EnumEntries A00;
            public static final /* synthetic */ Outcome[] A01;
            public static final Outcome A02;
            public static final Outcome A03;
            public static final Outcome A04;
            public static final Outcome A05;
            public static final Outcome A06;
            public final String rawValue;

            static {
                Outcome outcome = new Outcome(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 0, "u");
                A06 = outcome;
                Outcome outcome2 = new Outcome("SUCCESS_MQTT", 1, "m");
                A05 = outcome2;
                Outcome outcome3 = new Outcome("SUCCESS_GRAPH", 2, "g");
                A04 = outcome3;
                Outcome outcome4 = new Outcome("FAILURE_RETRYABLE", 3, "f");
                A03 = outcome4;
                Outcome outcome5 = new Outcome("FAILURE_PERMANENT", 4, MDo.__redex_internal_original_name);
                A02 = outcome5;
                Outcome[] outcomeArr = {outcome, outcome2, outcome3, outcome4, outcome5};
                A01 = outcomeArr;
                A00 = AbstractC269016z.A00(outcomeArr);
            }

            public Outcome(String str, int i, String str2) {
                super(str, i);
                this.rawValue = str2;
            }

            public static Outcome valueOf(String str) {
                return (Outcome) Enum.valueOf(Outcome.class, str);
            }

            public static Outcome[] values() {
                return (Outcome[]) A01.clone();
            }
        }
    }

    public CreateGroupAggregatedReliabilityLogger() {
        C34997Gip c34997Gip = new C34997Gip(this);
        this.A03 = c34997Gip;
        this.A02 = new GRV(c34997Gip);
    }

    public final void A00(FbUserSession fbUserSession, int i, long j) {
        C24750yX.A0G(fbUserSession, 0);
        this.A02.A03(EnumC32457FKz.A04, new C34082G3u(null, String.valueOf(j), i, true, false));
    }

    public final void A01(FbUserSession fbUserSession, long j) {
        C24750yX.A0G(fbUserSession, 0);
        this.A02.A03(EnumC32457FKz.A02, new C34082G3u(null, String.valueOf(j), 0, true, true));
    }

    public final void A02(FbUserSession fbUserSession, Integer num, long j) {
        C24750yX.A0G(fbUserSession, 0);
        this.A02.A03(EnumC32457FKz.A03, new C34082G3u(num, String.valueOf(j), 0, true, false));
    }

    public final void A03(FbUserSession fbUserSession, Integer num, long j) {
        C24750yX.A0G(fbUserSession, 0);
        this.A02.A03(EnumC32457FKz.A05, new C34082G3u(num, String.valueOf(j), 0, true, false));
    }
}
