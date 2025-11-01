package p000X;

import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.resources.p103ui.FbTextView;

/* loaded from: classes11.dex */
public final class SIY extends AbstractC40274J7t {
    public final /* synthetic */ SKM A00;

    public SIY(SKM skm) {
        this.A00 = skm;
    }

    @Override // p000X.AbstractC40274J7t
    public void A01(int i) {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A09(this.A00.A0B, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
    }

    @Override // p000X.AbstractC40274J7t
    public void A02(int i) {
        SKM skm = this.A00.A0G.A00.A00;
        ViewGroup viewGroup = skm.A05;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        FbTextView fbTextView = skm.A0I;
        if (fbTextView != null) {
            fbTextView.setVisibility(8);
        }
        skm.A02.removeCallbacksAndMessages(null);
    }
}
