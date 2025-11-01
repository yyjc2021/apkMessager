package p000X;

import com.facebook.distribgw.client.DGWClient;
import com.facebook.distribgw.client.DGWClientConfig;
import com.facebook.zero.common.ZeroUrlRewriteRule;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.55d */
/* loaded from: classes4.dex */
public final class C1079855d {
    public static final long A07 = TimeUnit.DAYS.toMillis(1);
    public static final C28051Cd A08;
    public static final C28051Cd A09;
    public static final C28051Cd A0A;
    public final C0M4 A00 = new C271818c(65938);
    public final C0M4 A02 = new C271818c(65939);
    public final C0M4 A01 = new C271818c(66098);
    public final C0M4 A03 = new C271818c(65663);
    public final C0M4 A04 = new C271818c(65750);
    public final AtomicBoolean A05 = new AtomicBoolean(false);
    public volatile String A06 = "z-m-gateway.facebook.com";

    static {
        C28051Cd c28051Cd = (C28051Cd) AbstractC28041Cc.A05.A06("dgw_zr_host/");
        A0A = c28051Cd;
        A09 = (C28051Cd) c28051Cd.A06("last_zr_host_time");
        A08 = (C28051Cd) c28051Cd.A06("last_zr_host_url");
    }

    private void A00(DGWClientConfig dGWClientConfig, String str) {
        C48c c48cA0V;
        if (str.equals(this.A06)) {
            return;
        }
        this.A06 = str;
        if ("z-m-gateway.facebook.com".equals(str)) {
            A01(this, str, 5L);
            if (!dGWClientConfig.zeroRatingCachingEnabled.AWF().booleanValue()) {
                return;
            }
            c48cA0V = C18P.A0V(this.A03);
            c48cA0V.Co4(A09);
            c48cA0V.Co4(A08);
        } else {
            A01(this, str, 500L);
            if (!dGWClientConfig.zeroRatingCachingEnabled.AWF().booleanValue()) {
                return;
            }
            c48cA0V = C18P.A0V(this.A03);
            c48cA0V.CkB(A09, C18P.A0E(this.A04));
            c48cA0V.CkF(A08, str);
        }
        c48cA0V.commit();
    }

    public static void A01(final C1079855d c1079855d, final String str, long j) {
        ((C1VQ) c1079855d.A02.get()).A00().schedule(new Runnable() { // from class: X.3Xc
            public static final String __redex_internal_original_name = "DGWZeroUrlRewriterV2$$ExternalSyntheticLambda0";

            @Override // java.lang.Runnable
            public final void run() {
                int i;
                C1079855d c1079855d2 = this.A00;
                String str2 = str;
                try {
                    if (str2.equals(c1079855d2.A06)) {
                        C02M.A05("DGWZeroUrlRewriterScheduleDomainUpdate", 1974509559);
                        DGWClient dGWClientA01 = ((C1VO) c1079855d2.A00.get()).A01();
                        if (dGWClientA01 != null) {
                            dGWClientA01.abortAllPendingStreamsOnDomainSwitch(str2);
                        } else {
                            C1079855d.A01(c1079855d2, str2, 1000L);
                        }
                        i = 457884072;
                    } else {
                        i = 548326356;
                    }
                    C02M.A00(i);
                } catch (Throwable th) {
                    C02M.A00(1080982050);
                    throw th;
                }
            }
        }, j, TimeUnit.MILLISECONDS);
    }

    public void A02(DGWClientConfig dGWClientConfig) {
        if (this.A05.compareAndSet(false, true)) {
            String str = "z-m-gateway.facebook.com";
            this.A06 = "z-m-gateway.facebook.com";
            if (dGWClientConfig.zeroRatingCachingEnabled.AWF().booleanValue()) {
                long jA0E = C18P.A0E(this.A04);
                C0M4 c0m4 = this.A03;
                long jAxM = C18N.A0Q(c0m4).AxM(A09, 0L);
                if (jAxM <= 0 || jA0E - jAxM >= A07) {
                    return;
                }
                String strBGI = C18N.A0Q(c0m4).BGI(A08, "z-m-gateway.facebook.com");
                if (strBGI != null && !strBGI.isEmpty()) {
                    str = strBGI;
                }
                this.A06 = str;
            }
        }
    }

    public void A03(ImmutableList immutableList, String str) {
        immutableList.size();
        DGWClientConfig dGWClientConfigA00 = ((C1VZ) this.A01.get()).A00();
        if (dGWClientConfigA00.zeroUrlRewritingV2Enabled.AWF().booleanValue()) {
            A02(dGWClientConfigA00);
            if (C18P.A1Q(16675) && (str == null || !str.contains("chat-e2ee-mini"))) {
                String str2 = this.A06;
                C4GG it = immutableList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    ZeroUrlRewriteRule zeroUrlRewriteRule = (ZeroUrlRewriteRule) it.next();
                    if (C18O.A1V(str2, zeroUrlRewriteRule.A01)) {
                        String strA00 = zeroUrlRewriteRule.A00(str2);
                        if (strA00 != null && !strA00.isEmpty()) {
                            A00(dGWClientConfigA00, strA00);
                            return;
                        }
                    }
                }
            }
            A00(dGWClientConfigA00, "z-m-gateway.facebook.com");
        }
    }
}
