package p000X;

import android.view.Window;
import com.facebook.businessintegrity.gdpr.consents.GDPRConsentsActivity;

/* loaded from: classes8.dex */
public final class K40 implements InterfaceC44214Ksw {
    public final /* synthetic */ C37773HxD A00;

    public K40(C37773HxD c37773HxD) {
        this.A00 = c37773HxD;
    }

    @Override // p000X.InterfaceC44214Ksw
    public void CeO() {
        C37773HxD c37773HxD = this.A00;
        C40978Ja8 c40978Ja8 = ((GDPRConsentsActivity) c37773HxD.requireActivity()).A02;
        C06D.A02(c40978Ja8);
        if (c40978Ja8.A01 == 0 && c40978Ja8.A00 == -1 && c37773HxD.A05) {
            Window window = c37773HxD.requireActivity().getWindow();
            AnonymousClass066.A00(window);
            window.clearFlags(16);
        }
        if (c37773HxD.A05) {
            c37773HxD.A08.get();
            AnonymousClass066.A00(c37773HxD.A01);
            C58462jc c58462jc = c37773HxD.A03;
            AnonymousClass066.A00(c58462jc);
            C41927Jrs.A00(c37773HxD, c58462jc);
        }
    }
}
