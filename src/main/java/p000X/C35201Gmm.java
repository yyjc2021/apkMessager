package p000X;

import com.facebook.messaging.montage.viewer.MontageViewerFragment;

/* renamed from: X.Gmm, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35201Gmm implements InterfaceC30114E9a {
    public final /* synthetic */ MontageViewerFragment A00;

    public C35201Gmm(MontageViewerFragment montageViewerFragment) {
        this.A00 = montageViewerFragment;
    }

    @Override // p000X.InterfaceC30114E9a
    public void DEq(String str) {
        MontageViewerFragment montageViewerFragment = this.A00;
        montageViewerFragment.A0h = !str.trim().isEmpty();
        if (montageViewerFragment.A0b == null) {
            montageViewerFragment.A0b = Long.valueOf(C18P.A0D(montageViewerFragment.A1B));
        }
    }

    @Override // p000X.InterfaceC30114E9a
    public void DIy(String str) {
        MontageViewerFragment.A0e(this.A00, str);
    }
}
