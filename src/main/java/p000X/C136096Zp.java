package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.presence.DefaultPresenceManager;
import com.facebook.proxygen.LigerSamplePolicy;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.util.Map;

/* renamed from: X.6Zp */
/* loaded from: classes4.dex */
public final class C136096Zp extends C79H {
    public ParticipantInfo A00;
    public HO6 A01;
    public C56K A02;
    public User A03;
    public UserKey A04;
    public long A05;
    public C5TN A06;
    public boolean A07;
    public final C136116Zr A0F = new Object() { // from class: X.6Zr
        public C136116Zr() {
        }
    };
    public final C46M A0D = (C46M) C272118f.A01(65608);
    public final C35261ff A0E = (C35261ff) C272118f.A01(16661);
    public final C273418w A0B = C273518x.A00(65723);
    public final C273418w A0A = C273518x.A00(16398);
    public final C273418w A09 = C273518x.A00(131142);
    public final C273418w A0C = C273518x.A00(147511);
    public final C273418w A08 = C273518x.A00(67762);

    public C136096Zp() {
        C56K c56k = C56K.A08;
        C24750yX.A0D(c56k);
        this.A02 = c56k;
    }

    private final long A00(FbUserSession fbUserSession) {
        User user = this.A03;
        if (user == null) {
            return 0L;
        }
        Long lAvK = this.A0D.AvK(user.A0n);
        C78T c78t = (C78T) C1C7.A02(null, fbUserSession, 68477);
        User user2 = this.A03;
        Number number = user2 != null ? (Number) c78t.A00.get(user2.A0n) : null;
        long jLongValue = lAvK != null ? lAvK.longValue() : 0L;
        long j = this.A05;
        long jLongValue2 = number != null ? number.longValue() : 0L;
        Integer num = this.A02.A06;
        C24750yX.A0C(num);
        return A04(num, jLongValue, j, jLongValue2);
    }

    private final void A01(FbUserSession fbUserSession) {
        ParticipantInfo participantInfo;
        UserKey userKey = null;
        if (this.A07 && (participantInfo = this.A00) != null) {
            userKey = participantInfo.A0G;
        }
        if (C24750yX.areEqual(userKey, this.A04)) {
            return;
        }
        this.A02 = C56K.A08;
        UserKey userKey2 = this.A04;
        if (userKey2 != null) {
            C46M c46m = this.A0D;
            AbstractC89004Da abstractC89004Da = super.A01;
            c46m.CpB(abstractC89004Da, userKey2);
            C0M4 c0m4 = this.A08.A00;
            c0m4.get();
            String strA0E = C34781ei.A0E(fbUserSession);
            if (((C34781ei) c0m4.get()).A0w() && strA0E.length() != 0) {
                c46m.CpB(abstractC89004Da, new UserKey(EnumC27841Bf.FACEBOOK, strA0E));
            }
            if (((Boolean) this.A09.A00.get()).booleanValue()) {
                C273418w.A0G(this.A0C);
            }
        }
        this.A04 = userKey;
        if (userKey != null) {
            C46M c46m2 = this.A0D;
            AbstractC89004Da abstractC89004Da2 = super.A01;
            c46m2.A6w(abstractC89004Da2, userKey);
            C0M4 c0m42 = this.A08.A00;
            c0m42.get();
            String strA0E2 = C34781ei.A0E(fbUserSession);
            if (((C34781ei) c0m42.get()).A0w() && strA0E2.length() != 0) {
                c46m2.A6w(abstractC89004Da2, new UserKey(EnumC27841Bf.FACEBOOK, strA0E2));
            }
            if (((Boolean) this.A09.A00.get()).booleanValue()) {
                C273418w.A0G(this.A0C);
            }
            this.A02 = ((DefaultPresenceManager) c46m2).B6u(this.A04, -1);
        }
    }

    public static final void A02(C136096Zp c136096Zp, String str) {
        if (((DefaultPresenceManager) c136096Zp.A0D).A00 != EnumC32091Xz.A03) {
            c136096Zp.A0E.A01(str);
        }
    }

    public final long A04(Integer num, long j, long j2, long j3) {
        C24750yX.A0G(num, 4);
        if (j <= 0) {
            A02(this, "canonical_no_presence");
        } else {
            A02(this, "canonical_presence_checks");
            int i = 0;
            if (j2 > j) {
                i = 1;
                long j4 = j2 - j;
                if (j4 >= 180000) {
                    A02(this, "canonical_presence_lastread_stale_morethanthreshold");
                } else if (j4 >= LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT) {
                    A02(this, "canonical_presence_lastread_stale_lessthanthreshold");
                }
                j = j2;
            }
            if (j3 > j) {
                int i2 = i + 1;
                long j5 = j3 - j;
                if (j5 >= 180000) {
                    A02(this, "canonical_presence_lastsent_stale_morethanthreshold");
                } else if (j5 >= LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT) {
                    A02(this, "canonical_presence_lastsent_stale_lessthanthreshold");
                }
                if (i2 == 2) {
                    A02(this, "canonical_presence_doublestale");
                }
            } else {
                j3 = j;
            }
            AbstractC272018e.A05(49381);
            if (j3 > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis() - j3;
                if (num == C0RG.A00) {
                    return System.currentTimeMillis();
                }
                if (jCurrentTimeMillis <= 345600000) {
                    return j3;
                }
            }
        }
        return 0L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v10, types: [com.google.common.util.concurrent.ListenableFuture] */
    /* JADX WARN: Type inference failed for: r5v3, types: [com.google.common.util.concurrent.ListenableFuture] */
    /* JADX WARN: Type inference failed for: r5v5, types: [com.google.common.util.concurrent.ListenableFuture] */
    /* JADX WARN: Type inference failed for: r5v7, types: [com.google.common.util.concurrent.ListenableFuture] */
    /* JADX WARN: Type inference failed for: r5v8, types: [X.2t9, com.google.common.util.concurrent.ListenableFuture, com.google.common.util.concurrent.SettableFuture, java.lang.Object] */
    public final String A05(Context context, FbUserSession fbUserSession, User user, Integer num, String str, boolean z) {
        Map map;
        Boolean boolValueOf;
        C2AH c2ahA00;
        C24750yX.A0G(num, 3);
        User user2 = user;
        if (user == null) {
            user2 = this.A03;
        }
        boolean z2 = false;
        if (user2 != null && user2.A0D()) {
            z2 = true;
        }
        if (!z2) {
            if (!this.A0D.BZJ()) {
                return null;
            }
            Integer num2 = this.A02.A06;
            Integer num3 = C0RG.A00;
            if (num2 == num3) {
                C1517578f c1517578f = (C1517578f) AbstractC272018e.A05(49381);
                if (z) {
                    num3 = C0RG.A01;
                }
                String strA02 = c1517578f.A02(num3);
                C24750yX.A0C(strA02);
                return strA02;
            }
            if (A00(fbUserSession) == 0) {
                return null;
            }
            if (this.A03 == null) {
                return "";
            }
            C1517578f c1517578f2 = (C1517578f) AbstractC272018e.A05(49381);
            long jA00 = A00(fbUserSession);
            if (!z) {
                return c1517578f2.A01(fbUserSession, jA00);
            }
            if (jA00 <= 0) {
                return null;
            }
            int iA07 = (int) AbstractC93734aB.A07(System.currentTimeMillis() - jA00);
            int i = iA07 / 60;
            int i2 = i / 60;
            return iA07 < 60 ? C1517578f.A00(c1517578f2, 2132017723, 1) : i < 60 ? C1517578f.A00(c1517578f2, 2132017723, i) : i2 < 24 ? C1517578f.A00(c1517578f2, 2132017721, i2) : C1517578f.A00(c1517578f2, 2132017719, i2 / 24);
        }
        if (user == null) {
            return "";
        }
        if (!user.A0D()) {
            throw C18N.A0k();
        }
        String str2 = user.A17;
        C183268jp c183268jp = (C183268jp) C1C7.A02(null, fbUserSession, 67560);
        if (str2 == null) {
            C24750yX.A0F(str2);
        }
        C96I c96iA03 = c183268jp.A03(str2);
        if (c96iA03 != null) {
            C183288jr c183288jr = c96iA03.A00;
            Integer num4 = this.A02.A06;
            Integer num5 = C0RG.A00;
            if ((num4 == num5) && (c183288jr == null || !c183288jr.A01)) {
                String strA022 = ((C1517578f) AbstractC272018e.A05(49381)).A02(num5);
                C24750yX.A0C(strA022);
                return strA022;
            }
            boolean z3 = false;
            if (c183288jr != null) {
                num5 = c183288jr.A00;
                z3 = c183288jr.A01;
            }
            String strA00 = EMO.A00(context, num5, z3);
            if (c183288jr == null) {
                return strA00;
            }
            C35291fi c35291fi = (C35291fi) this.A0B.A00.get();
            if (C7CN.A00 == null) {
                synchronized (C7CN.class) {
                    if (C7CN.A00 == null) {
                        C7CN.A00 = new C7CN(c35291fi);
                    }
                }
            }
            AbstractC62122ri abstractC62122riA3q = C7CN.A00.A00.A3q("displayed_page_responsiveness_value");
            if (!abstractC62122riA3q.A0C()) {
                return strA00;
            }
            abstractC62122riA3q.A07("page_responsiveness", c183288jr.A00.intValue());
            abstractC62122riA3q.A03();
            return strA00;
        }
        C24750yX.A0G(str2, 0);
        C96I c96iA032 = c183268jp.A03(str2);
        if (c96iA032 != null) {
            c2ahA00 = C1E6.A09(c96iA032.A00);
        } else if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342165281348078365L)) {
            Map map2 = c183268jp.A03;
            ?? r5 = (ListenableFuture) map2.get(str2);
            c2ahA00 = r5;
            if (r5 == 0) {
                synchronized (c183268jp) {
                    ?? r52 = (ListenableFuture) map2.get(str2);
                    c2ahA00 = r52;
                    if (r52 == 0) {
                        ?? settableFuture = new SettableFuture();
                        C183268jp.A01(c183268jp, settableFuture, str2);
                        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342165281348143902L)) {
                            C1I7 c1i7 = (C1I7) AbstractC272018e.A05(67032);
                            C1IT c1it = (C1IT) c183268jp.A02.A00.get();
                            c1i7.A03("PageResponsivenessQuery");
                            c1i7.A04 = str2;
                            c1i7.A02("Background");
                            c1i7.A03 = "GraphQL";
                            c1i7.A01 = new Runnable() { // from class: X.8ju
                                public static final String __redex_internal_original_name = "PageResponsivenessHandler$updateFutureForPageResponsivenessFetch$1";
                                public final /* synthetic */ C183268jp A00;
                                public final /* synthetic */ SettableFuture A01;
                                public final /* synthetic */ String A02;

                                public RunnableC183318ju(C183268jp c183268jp2, SettableFuture settableFuture2, String str22) {
                                    settableFuture = settableFuture2;
                                    c183268jp = c183268jp2;
                                    str = str22;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    settableFuture.setFuture(C183268jp.A00(c183268jp, str));
                                }
                            };
                            c1it.A03(c1i7.A01(), "ReplaceExisting");
                            c2ahA00 = settableFuture2;
                        } else {
                            settableFuture2.setFuture(C183268jp.A00(c183268jp2, str22));
                            c2ahA00 = settableFuture2;
                        }
                    }
                }
            }
        } else {
            if (C1CO.A0C(2342165281348078365L)) {
                map = c183268jp2.A03;
                boolValueOf = Boolean.valueOf(map.containsKey(str22));
            } else {
                synchronized (c183268jp2) {
                    map = c183268jp2.A03;
                    boolValueOf = Boolean.valueOf(map.containsKey(str22));
                }
            }
            c2ahA00 = boolValueOf.booleanValue() ? (ListenableFuture) map.get(str22) : C183268jp.A00(c183268jp2, str22);
        }
        if (c2ahA00 != null) {
            return str;
        }
        C273418w.A0J(this.A0A, new EG8(this), c2ahA00);
        throw C0RU.createAndThrow();
    }

    public final void A06(FbUserSession fbUserSession, C5TN c5tn) {
        C24750yX.A0G(fbUserSession, 0);
        this.A06 = c5tn;
        if (c5tn != null) {
            ParticipantInfo participantInfo = c5tn.A01;
            this.A00 = participantInfo;
            this.A05 = participantInfo != null ? c5tn.A00 : -1L;
            if (participantInfo != null) {
                C48332Ba c48332Ba = (C48332Ba) C1C7.A02(null, fbUserSession, 65744);
                ParticipantInfo participantInfo2 = this.A00;
                if (participantInfo2 == null) {
                    throw AnonymousClass001.A0O();
                }
                this.A03 = c48332Ba.A00(participantInfo2.A0G);
            }
            A01(fbUserSession);
        }
        this.A00 = null;
        this.A05 = 0L;
        this.A03 = null;
        A01(fbUserSession);
    }

    public final void A07(FbUserSession fbUserSession, boolean z) {
        C24750yX.A0G(fbUserSession, 0);
        this.A07 = z;
        A01(fbUserSession);
    }
}
