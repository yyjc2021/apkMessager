package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.connectivity.plugins.threadview.banner.ThreadViewConnectionStatusBanner;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.LBh */
/* loaded from: classes9.dex */
public final class C44903LBh implements OY2 {
    public ThreadViewConnectionStatusBanner A01;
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

    public C44903LBh(Context context, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, ThreadKey threadKey, InterfaceC165037nE interfaceC165037nE) {
        this.A04 = context;
        this.A05 = fbUserSession;
        this.A08 = threadKey;
        this.A0A = interfaceC165037nE;
        this.A07 = abstractC90674Kz;
    }

    private boolean A00() {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (this.A02 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A09;
            c1ye.A02("messaging.connectivity.threadview.banner.ThreadViewConnectionStatusBanner");
            try {
                try {
                    Boolean boolBZU = this.A06.BZU("com.facebook.messaging.connectivity.plugins.threadview.ConnectivityThreadviewKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC46727MNh.A00;
                        if (i2 != i || (bool = AbstractC46727MNh.A01) == null) {
                            if (AbstractC46727MNh.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.connectivity.threadview.ConnectivityThreadviewKillSwitch");
                                try {
                                    try {
                                        AbstractC46727MNh.A01 = true;
                                        AbstractC46727MNh.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC46727MNh.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        this.A01 = new ThreadViewConnectionStatusBanner(this.A05, this.A04);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    this.A02 = obj;
                } catch (Exception e2) {
                    this.A02 = C1Y5.A03;
                    throw e2;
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
                strArr[0] = "connection_status";
            }
            this.A03 = strArr;
        }
        return strArr;
    }

    @Override // p000X.OY2
    public void CMP(C60P c60p, LC1 lc1, String str) {
        C18N.A19();
        C1YE c1ye = this.A09;
        c1ye.A05("messaging.threadview.banner.ThreadViewBannerInterfaceSpec", "onPrimaryDataChanged");
        c1ye.A00();
    }

    @Override // p000X.OY2
    public void DDx(LC1 lc1, String str) {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A09;
        c1ye.A05("messaging.threadview.banner.ThreadViewBannerInterfaceSpec", "subscribe");
        try {
            if (str.equals("connection_status") && A00()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.connectivity.threadview.banner.ThreadViewConnectionStatusBanner", "subscribe");
                try {
                    try {
                        ThreadViewConnectionStatusBanner threadViewConnectionStatusBanner = this.A01;
                        Context context = this.A04;
                        ThreadKey threadKey = this.A08;
                        AbstractC93764aE.A13(context, threadKey, lc1);
                        C0M4 c0m4 = threadViewConnectionStatusBanner.A02.A00;
                        ((C472025r) c0m4.get()).A06 = ThreadKey.A0v(threadKey);
                        ((C472025r) c0m4.get()).A0A(threadViewConnectionStatusBanner.A01, new LC0(context, threadViewConnectionStatusBanner, lc1), "threadview_load");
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

    @Override // p000X.OY2
    public void DHG(String str) {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A09;
        c1ye.A05("messaging.threadview.banner.ThreadViewBannerInterfaceSpec", "unsubscribe");
        try {
            if (str.equals("connection_status") && A00()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.connectivity.threadview.banner.ThreadViewConnectionStatusBanner", "unsubscribe");
                try {
                    try {
                        ThreadViewConnectionStatusBanner threadViewConnectionStatusBanner = this.A01;
                        ((C472025r) C273418w.A0D(threadViewConnectionStatusBanner.A02)).A08(threadViewConnectionStatusBanner.A01);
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
