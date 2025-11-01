package p000X;

import com.facebook.messaging.montage.viewer.MontageViewerFragment;

/* loaded from: classes7.dex */
public final class HAK implements Runnable {
    public static final String __redex_internal_original_name = "MontageViewerFragment$6$1";
    public final /* synthetic */ C35121Gkv A00;

    public HAK(C35121Gkv c35121Gkv) {
        this.A00 = c35121Gkv;
    }

    @Override // java.lang.Runnable
    public void run() {
        C35121Gkv c35121Gkv = this.A00;
        MontageViewerFragment montageViewerFragment = c35121Gkv.A01;
        int i = c35121Gkv.A00;
        if (montageViewerFragment.A0p) {
            return;
        }
        int iA04 = i + 2;
        int iA05 = ECF.A05(montageViewerFragment);
        C30291EGv c30291EGv = montageViewerFragment.A0M;
        if (c30291EGv == null || montageViewerFragment.A0I == null) {
            return;
        }
        if (iA04 > c30291EGv.A04()) {
            iA04 = montageViewerFragment.A0M.A04();
        }
        if (iA04 <= iA05) {
            iA04 = iA05 + 1;
        }
        montageViewerFragment.A0M.A0B(new C30294EGz(8), iA04);
        montageViewerFragment.A0M.A08();
        montageViewerFragment.A0I.A06();
        montageViewerFragment.A0p = true;
    }
}
