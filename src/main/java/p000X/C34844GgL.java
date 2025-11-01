package p000X;

import android.net.Uri;
import com.facebook.messaging.montage.viewer.MontageViewerFragment;

/* renamed from: X.GgL, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34844GgL implements HMQ {
    public final /* synthetic */ FZM A00;
    public final /* synthetic */ C27501CwE A01;
    public final /* synthetic */ InterfaceC36408HRi A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;

    public C34844GgL(FZM fzm, C27501CwE c27501CwE, InterfaceC36408HRi interfaceC36408HRi, String str, String str2) {
        this.A00 = fzm;
        this.A03 = str;
        this.A02 = interfaceC36408HRi;
        this.A01 = c27501CwE;
        this.A04 = str2;
    }

    @Override // p000X.HMQ
    public void CaN(I04 i04) throws NumberFormatException {
        String str = this.A03;
        String str2 = ((EIG) this.A02).A01.A0G;
        if (str2 == null) {
            throw AnonymousClass001.A0O();
        }
        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "view_post_tap");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("reshare_post_id", str);
            AbstractC165617oR.A13(c62112rgA0A, str2);
        }
        C27501CwE c27501CwE = this.A01;
        String str3 = this.A04;
        MontageViewerFragment montageViewerFragment = (MontageViewerFragment) c27501CwE.A00.get();
        if (montageViewerFragment != null) {
            try {
                Uri uriA04 = C0C4.A04(str3);
                if (uriA04 != null) {
                    ((C140926iV) montageViewerFragment.A1H.get()).A0M(montageViewerFragment.getContext(), uriA04, ECF.A0K(montageViewerFragment), "MontageViewerFragment.navigateToPost");
                }
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
        }
    }
}
