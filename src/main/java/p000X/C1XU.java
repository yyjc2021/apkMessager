package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.distribgw.client.DGWClient;
import com.facebook.distribgw.client.DGWClientConfig;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.zero.common.ZeroUrlRewriteRule;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.1XU */
/* loaded from: classes2.dex */
public final class C1XU implements InterfaceC89504Fm {
    public static final C28051Cd A07;
    public static final C28051Cd A08;
    public static final C28051Cd A09;
    public static final long A0A = TimeUnit.DAYS.toMillis(1);
    public final C0M4 A01 = new C271818c(65938);
    public final C0M4 A05 = new C271818c(65939);
    public final C0M4 A04 = new C271818c(66098);
    public final C0M4 A02 = new C271818c(65663);
    public final C0M4 A03 = new C271818c(65750);
    public final AtomicBoolean A06 = new AtomicBoolean(false);
    public String A00 = DGWClientConfig.FB_GATEWAY_DOMAIN;

    static {
        C28051Cd c28051Cd = (C28051Cd) AbstractC28041Cc.A05.A06("dgw_zr_host/");
        A09 = c28051Cd;
        A08 = (C28051Cd) c28051Cd.A06("last_zr_host_time");
        A07 = (C28051Cd) c28051Cd.A06("last_zr_host_url");
    }

    public static String A00() {
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342165637832395968L) ? "z-m-gateway.facebook.com" : DGWClientConfig.FB_GATEWAY_DOMAIN;
    }

    @NeverInline
    private void A01(final String str) {
        ((C1VQ) this.A05.get()).A00().schedule(new Runnable() { // from class: X.3Xb
            public static final String __redex_internal_original_name = "DGWZeroUrlRewriter$$ExternalSyntheticLambda0";

            @Override // java.lang.Runnable
            public final void run() {
                C1XU c1xu = this.A00;
                String str2 = str;
                try {
                    C02M.A05("DGWZeroUrlRewriterScheduleDomainUpdate", -505949743);
                    DGWClient dGWClientA01 = ((C1VO) c1xu.A01.get()).A01();
                    if (dGWClientA01 != null) {
                        dGWClientA01.abortAllPendingStreamsOnDomainSwitch(str2);
                    }
                    C02M.A00(433431952);
                } catch (Throwable th) {
                    C02M.A00(194381458);
                    throw th;
                }
            }
        }, 100L, TimeUnit.MILLISECONDS);
    }

    public void A02() {
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342165637832264895L) && this.A06.compareAndSet(false, true)) {
            A00();
            this.A00 = A00();
            long jNow = ((C0Js) this.A03.get()).now();
            C0M4 c0m4 = this.A02;
            long jAxM = ((FbSharedPreferences) c0m4.get()).AxM(A08, 0L);
            if (jAxM <= 0 || jNow - jAxM >= A0A) {
                return;
            }
            String strBGI = ((FbSharedPreferences) c0m4.get()).BGI(A07, A00());
            if (strBGI == null || strBGI.isEmpty()) {
                strBGI = A00();
            }
            this.A00 = strBGI;
        }
    }

    @Override // p000X.InterfaceC89504Fm
    public boolean CQz(FbUserSession fbUserSession, ImmutableList immutableList) {
        C48c c48cA0V;
        if ((fbUserSession != null && !((FbUserSessionImpl) fbUserSession).A04) || (AbstractC85663yr.A00() && C18N.A1X(C18N.A0N(C3MS.A00), 18311472809270078L))) {
            DGWClientConfig dGWClientConfigA00 = ((C1VZ) this.A04.get()).A00();
            if ((dGWClientConfigA00.zeroRatingEnabled.AWF().booleanValue() && !dGWClientConfigA00.zeroUrlRewritingV2Enabled.AWF().booleanValue()) || (AbstractC85663yr.A00() && C18N.A1X(C18N.A0N(C3MS.A00), 18311472809270078L))) {
                if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342165637832264895L)) {
                    String str = dGWClientConfigA00.gatewayDomain;
                    if (str == null) {
                        str = DGWClientConfig.FB_GATEWAY_DOMAIN;
                    }
                    C4GG it = immutableList.iterator();
                    while (it.hasNext()) {
                        ZeroUrlRewriteRule zeroUrlRewriteRule = (ZeroUrlRewriteRule) it.next();
                        if (C18O.A1V(str, zeroUrlRewriteRule.A01)) {
                            A01(zeroUrlRewriteRule.A00(str));
                        }
                    }
                } else if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313583418285461L)) {
                    A02();
                    if (((Boolean) AbstractC272018e.A05(16675)).booleanValue()) {
                        String str2 = this.A00;
                        C4GG it2 = immutableList.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            }
                            ZeroUrlRewriteRule zeroUrlRewriteRule2 = (ZeroUrlRewriteRule) it2.next();
                            if (zeroUrlRewriteRule2.A01.matcher(str2).matches()) {
                                String strA00 = zeroUrlRewriteRule2.A00(str2);
                                if (strA00 != null) {
                                    if (((Boolean) AbstractC272018e.A05(16675)).booleanValue() && !A00().equals(strA00)) {
                                        long jNow = ((C0Js) this.A03.get()).now();
                                        if (!strA00.equals(this.A00)) {
                                            A01(strA00);
                                        }
                                        this.A00 = strA00;
                                        c48cA0V = ((FbSharedPreferences) this.A02.get()).edit();
                                        c48cA0V.CkB(A08, jNow);
                                        c48cA0V.CkF(A07, strA00);
                                    }
                                }
                            }
                        }
                    } else {
                        A00();
                        if (!A00().equals(this.A00)) {
                            A01(A00());
                            this.A00 = A00();
                            c48cA0V = C18P.A0V(this.A02);
                            c48cA0V.Co4(A08);
                            c48cA0V.Co4(A07);
                            c48cA0V.commit();
                        }
                    }
                }
            }
        }
        return false;
    }
}
