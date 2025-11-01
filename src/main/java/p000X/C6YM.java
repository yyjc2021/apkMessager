package p000X;

import com.facebook.messaging.threadview.plugins.banner.lifecycle.ThreadViewBannerViewController;
import redex.C$StoreFenceHelper;

/* renamed from: X.6YM, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6YM {
    public final /* synthetic */ ThreadViewBannerViewController A00;
    public final /* synthetic */ C6Y0 A01;

    public C6YM(ThreadViewBannerViewController threadViewBannerViewController, C6Y0 c6y0) {
        this.A01 = c6y0;
        this.A00 = threadViewBannerViewController;
    }

    public void A00(InterfaceC165447ny interfaceC165447ny) {
        int iAbB;
        C6Y0 c6y0 = this.A01;
        Class clsAvz = interfaceC165447ny.Avz();
        if (clsAvz != null) {
            C40191pC c40191pC = c6y0.A01;
            C24750yX.A0F(c40191pC);
            iAbB = c40191pC.A02.AbB(clsAvz);
        } else {
            iAbB = Integer.MAX_VALUE;
        }
        C7QH c7qh = new C7QH();
        c7qh.A01 = interfaceC165447ny;
        c7qh.A00 = iAbB;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c6y0.A04 = c7qh;
        C6Y0.A00(c6y0);
    }
}
