package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.google.common.collect.ImmutableList;

/* renamed from: X.1tT */
/* loaded from: classes2.dex */
public final class C42301tT extends C4C0 {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final FbUserSession A08;

    public C42301tT(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A08 = fbUserSession;
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A05 = C273318u.A01(contextA00, 49560);
        this.A00 = C273518x.A00(16424);
        this.A01 = C273518x.A00(16422);
        this.A03 = C273318u.A00(67717);
        this.A04 = C273518x.A00(67417);
        this.A02 = C273318u.A00(67716);
        this.A07 = C273518x.A00(114698);
        this.A06 = C273518x.A00(16587);
    }

    @Override // p000X.C4C0
    public void A06(final FbUserSession fbUserSession) {
        long jA0A;
        long jA0A2;
        long jA0A3;
        C24750yX.A0G(fbUserSession, 0);
        C45631zX c45631zX = (C45631zX) C273418w.A0D(this.A02);
        C0M4 c0m4 = c45631zX.A01.A00;
        if (((C57602i2) c0m4.get()).A03()) {
            if (((C57602i2) c0m4.get()).A03()) {
                C1BN.A0C();
                jA0A3 = C18N.A0A(C1DO.A0A, C1CO.A08(), 36599357655094262L);
            } else {
                jA0A3 = 0;
            }
            if (C273418w.A00(c45631zX.A00) - C18O.A06(C273418w.A0B(c45631zX.A02), C45631zX.A06) <= jA0A3 * 1000) {
                return;
            }
        }
        C0M4 c0m42 = this.A04.A00;
        final boolean zA1X = C18N.A1X(C1CO.A04(c0m42), 72341229383916189L);
        String str = C18N.A1X(C1CO.A04(c0m42), 72341229384112799L) ? "MSGR_TREP" : "MAIN_SURFACE";
        GraphQlQueryParamSet graphQlQueryParamSet = new GraphQlQueryParamSet();
        graphQlQueryParamSet.A06("device_id", C30851Pw.A01(C273418w.A0D(this.A07)));
        graphQlQueryParamSet.A06("notification_request_source", "msgr_trep");
        graphQlQueryParamSet.A06("environment", str);
        graphQlQueryParamSet.A04("should_include_latest_notif_id", Boolean.valueOf(zA1X));
        C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSet, new C84783ws(C124415tR.class, null, "FacebookEntryPointUnseenNotifications", null, "fbandroid", null, -789305479, 0, 2347974969L, 2347974969L, false, true));
        C0M4 c0m43 = this.A03.A00;
        if (((C57602i2) c0m43.get()).A04()) {
            if (((C57602i2) c0m43.get()).A04()) {
                C1BN.A0C();
                jA0A = C18N.A0A(C1DO.A0A, C1CO.A08(), 36599357655159799L);
            } else {
                jA0A = 0;
            }
            c84793wtA0F.A0C(jA0A);
            if (((C57602i2) c0m43.get()).A04()) {
                C1BN.A0C();
                jA0A2 = C18N.A0A(C1DO.A0A, C1CO.A08(), 36599357655159799L);
            } else {
                jA0A2 = 0;
            }
            c84793wtA0F.A0B(jA0A2);
        }
        ((C95214d3) C273418w.A0D(this.A05)).A09(fbUserSession, new InterfaceC50456OTm() { // from class: X.5tT
            @Override // p000X.InterfaceC50456OTm
            public final void BUl(Throwable th) {
                C18960nH.A0Q("UnseenFBNotificationsBadgeController", th, "Server FB badge count query request failed");
            }
        }, new InterfaceC162207iM() { // from class: X.5tS
            /* JADX WARN: Removed duplicated region for block: B:54:0x01c5 A[PHI: r16
              0x01c5: PHI (r16v1 boolean) = (r16v0 boolean), (r16v0 boolean), (r16v3 boolean) binds: [B:29:0x00d0, B:31:0x00f9, B:36:0x010f] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // p000X.InterfaceC162207iM
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void BUf(InterfaceC50532OXf interfaceC50532OXf) {
                HT4 ht4;
                HT4 ht42;
                HT4 ht43;
                HT4 ht44;
                final int intValue;
                HT4 ht45;
                String strA0t;
                if (interfaceC50532OXf == null || (ht4 = (HT4) interfaceC50532OXf.BAr()) == null || (ht42 = (HT4) ht4.A0L(-816631278, C124445tU.class, -1407334207)) == null || (ht43 = (HT4) ht42.A0M(-143641452, C124455tV.class, 1895619255)) == null || (ht44 = (HT4) ht43.A0L(-931571834, C124465tW.class, -2069030373)) == null) {
                    return;
                }
                ImmutableList immutableListA0c = ht44.A0c(104993457, C124475tX.class, -393472738);
                String str2 = "";
                if (immutableListA0c != null) {
                    C4GG it = immutableListA0c.iterator();
                    C24750yX.A0C(it);
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        HT4 ht46 = (HT4) it.next();
                        HT4 ht47 = (HT4) ht46.A0W(C153947Hh.class, 79508713, 105709872, 2143359784);
                        if (C24750yX.areEqual(ht47 != null ? ht47.A0v(GraphQLStringDefUtil.A00(), "GraphQLNotifRowType", 43755135) : null, "NOTIFICATION")) {
                            HT4 ht48 = (HT4) ht46.A0W(C153947Hh.class, 79508713, 105709872, 2143359784);
                            if (ht48 != null && (ht45 = (HT4) ht48.A0L(105008944, C153937Hg.class, -891032372)) != null && (strA0t = ht45.A0t(1615403742)) != null) {
                                str2 = strA0t;
                            }
                        }
                    }
                }
                final C42301tT c42301tT = this;
                C0M4 c0m44 = c42301tT.A02.A00;
                C45631zX c45631zX2 = (C45631zX) c0m44.get();
                boolean z = true;
                C0M4 c0m45 = c45631zX2.A03.A00;
                c0m45.get();
                if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72341229383916189L)) {
                    long jA00 = C273418w.A00(c45631zX2.A00);
                    C0M4 c0m46 = c45631zX2.A02.A00;
                    if (jA00 - C18O.A06(C18N.A0R(c0m46), C45631zX.A04) > C18N.A0B(C1CO.A04(c0m45), 72622704360686706L) * 1000) {
                        intValue = ht44.getIntValue(419093924);
                    } else {
                        String strBGH = C18N.A0R(c0m46).BGH(C45631zX.A05);
                        if (strBGH == null) {
                            strBGH = "";
                        }
                        z = !strBGH.equals(str2);
                        if (!z) {
                            intValue = 0;
                        }
                    }
                }
                if (intValue != ((C4C0) c42301tT).A00.A00) {
                    ((C1CI) c42301tT.A00.A00.get()).A06(new Runnable() { // from class: X.67D
                        public static final String __redex_internal_original_name = "UnseenFBNotificationsBadgeController$registerForCountChanges$1$2";

                        @Override // java.lang.Runnable
                        public final void run() {
                            c42301tT.A05(new C42271tO(intValue, C18M.A00(24)));
                        }
                    });
                    if (z && zA1X) {
                        C45631zX c45631zX3 = (C45631zX) c0m44.get();
                        c45631zX3.A03.A00.get();
                        if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72341229383916189L)) {
                            C48c c48cA0A = C273418w.A0A(c45631zX3.A02);
                            c48cA0A.CkB(C45631zX.A04, 0L);
                            c48cA0A.commit();
                        }
                        C45631zX c45631zX4 = (C45631zX) c0m44.get();
                        c45631zX4.A03.A00.get();
                        if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72341229383916189L)) {
                            C48c c48cA0A2 = C273418w.A0A(c45631zX4.A02);
                            c48cA0A2.CkF(C45631zX.A05, str2);
                            c48cA0A2.commit();
                        }
                    }
                }
                C1OF c1of = (C1OF) c42301tT.A06.A00.get();
                Intent intent = new Intent("com.facebook.orca.ACTION_UNSEEN_FB_NOTIFS_UPDATED");
                intent.putExtra("EXTRA_BADGE_COUNT", intValue);
                C1OF.A02(intent, c1of);
                C45631zX c45631zX5 = (C45631zX) c0m44.get();
                if (((C57602i2) c45631zX5.A01.A00.get()).A03()) {
                    long jA002 = C273418w.A00(c45631zX5.A00);
                    C48c c48cA0A3 = C273418w.A0A(c45631zX5.A02);
                    c48cA0A3.CkB(C45631zX.A06, jA002);
                    c48cA0A3.commit();
                }
            }
        }, c84793wtA0F, "fb_notifications", C273418w.A0E(this.A01));
    }

    @Override // p000X.C4C0
    public void A07(FbUserSession fbUserSession) {
        ((C95214d3) C273418w.A0D(this.A05)).A0E("fb_notifications");
    }
}
