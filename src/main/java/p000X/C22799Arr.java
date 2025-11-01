package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.nativepagereply.plugins.adscontextprovider.threadviewbanner.CTMAdsThreadViewBannerImplementation;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.Arr */
/* loaded from: classes6.dex */
public final class C22799Arr implements OY2 {
    public CTMAdsThreadViewBannerImplementation A01;
    public Object A02;
    public String[] A03;
    public final Context A04;
    public final FbUserSession A05;
    public final AbstractC90674Kz A07;
    public final ThreadKey A08;
    public final InterfaceC165037nE A0A;
    public final C4H2 A06 = C1Y9.A02;
    public int A00 = -1;
    public final C1YE A09 = C1YE.A01;

    public C22799Arr(Context context, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, ThreadKey threadKey, InterfaceC165037nE interfaceC165037nE) {
        this.A04 = context;
        this.A05 = fbUserSession;
        this.A08 = threadKey;
        this.A0A = interfaceC165037nE;
        this.A07 = abstractC90674Kz;
    }

    private boolean A00() {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (this.A02 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A09;
            c1ye.A02("messaging.nativepagereply.adscontextprovider.threadviewbanner.CTMAdsThreadViewBannerImplementation");
            try {
                try {
                    Boolean boolBZU = this.A06.BZU("com.facebook.messaging.nativepagereply.plugins.adscontextprovider.AdsContextProviderKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C97W.A00 != i || (bool = C97W.A01) == null) ? C97W.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        this.A01 = new CTMAdsThreadViewBannerImplementation(this.A04, this.A05, this.A08, this.A0A);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    this.A02 = obj;
                } catch (Exception e) {
                    this.A02 = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A02 != C1Y5.A03;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [boolean, int] */
    @Override // p000X.OY2
    public String[] B1f() {
        String[] strArr = this.A03;
        if (strArr == null) {
            int i = this.A00;
            int i2 = i;
            if (i == -1) {
                ?? A1N = AnonymousClass001.A1N(A00() ? 1 : 0);
                this.A00 = A1N;
                i2 = A1N;
            }
            strArr = new String[i2];
            if (A00()) {
                strArr[0] = "ctm_ads_thread_view_banner";
            }
            this.A03 = strArr;
        }
        return strArr;
    }

    @Override // p000X.OY2
    public void CMP(C60P c60p, LC1 lc1, String str) {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A09;
        c1ye.A05("messaging.threadview.banner.ThreadViewBannerInterfaceSpec", "onPrimaryDataChanged");
        try {
            if (str.equals("ctm_ads_thread_view_banner") && A00()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.nativepagereply.adscontextprovider.threadviewbanner.CTMAdsThreadViewBannerImplementation", "onPrimaryDataChanged");
                try {
                    try {
                        CTMAdsThreadViewBannerImplementation cTMAdsThreadViewBannerImplementation = this.A01;
                        C24750yX.A0G(lc1, 1);
                        if (cTMAdsThreadViewBannerImplementation.A00) {
                            ((LBl) AbstractC93744aC.A0c(cTMAdsThreadViewBannerImplementation.A01, 1, 131556)).A02(cTMAdsThreadViewBannerImplementation.A02, cTMAdsThreadViewBannerImplementation.A04, cTMAdsThreadViewBannerImplementation.A05, C29974E3p.A00(cTMAdsThreadViewBannerImplementation, lc1, 11), 15);
                        }
                        C18P.A18(c1ye);
                    } catch (Throwable th) {
                        C18P.A18(c1ye);
                        throw th;
                    }
                } catch (Exception e) {
                    throw e;
                }
            }
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.OY2
    public void DDx(LC1 lc1, String str) {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A09;
        c1ye.A05("messaging.threadview.banner.ThreadViewBannerInterfaceSpec", "subscribe");
        try {
            if (str.equals("ctm_ads_thread_view_banner") && A00()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.nativepagereply.adscontextprovider.threadviewbanner.CTMAdsThreadViewBannerImplementation", "subscribe");
                try {
                    try {
                        this.A01.A00 = true;
                        C18P.A18(c1ye);
                    } catch (Throwable th) {
                        C18P.A18(c1ye);
                        throw th;
                    }
                } catch (Exception e) {
                    throw e;
                }
            }
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.OY2
    public void DHG(String str) {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A09;
        c1ye.A05("messaging.threadview.banner.ThreadViewBannerInterfaceSpec", "unsubscribe");
        try {
            if (str.equals("ctm_ads_thread_view_banner") && A00()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.nativepagereply.adscontextprovider.threadviewbanner.CTMAdsThreadViewBannerImplementation", "unsubscribe");
                try {
                    try {
                        CTMAdsThreadViewBannerImplementation cTMAdsThreadViewBannerImplementation = this.A01;
                        cTMAdsThreadViewBannerImplementation.A00 = false;
                        LBl lBl = (LBl) AbstractC165627oS.A12(cTMAdsThreadViewBannerImplementation.A01, 131556);
                        lBl.A0C.remove(15);
                        lBl.A0D.remove(15);
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                } catch (Throwable th) {
                    C18P.A18(c1ye);
                    throw th;
                }
            }
        } finally {
            c1ye.A00();
        }
    }
}
