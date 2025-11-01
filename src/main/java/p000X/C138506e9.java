package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.threadview.ThreadViewVideoStateButton;

/* renamed from: X.6e9 */
/* loaded from: classes4.dex */
public final class C138506e9 extends AbstractC36482HUz {
    public boolean A00;
    public boolean A01;
    public int A02;
    public final ThreadViewVideoStateButton A03;

    public C138506e9(Context context) {
        super(context, null, 0);
        A0D(C01932._name_removed__res_0x7f1e0591);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(context, 65552);
        FbUserSession fbUserSession = C19p.A07;
        A0g(new C186208pc(C1BN.A06(interfaceC90234Iy), this), new C186198pb(this, 0));
        this.A03 = (ThreadViewVideoStateButton) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b1027);
        this.A02 = 0;
    }

    public static final void A00(C138506e9 c138506e9) {
        L6Q l6q;
        C6IX c6ixB6L;
        if (c138506e9.A01 || c138506e9.A00 || ((l6q = ((AbstractC36482HUz) c138506e9).A08) != null && (c138506e9.A02 == 8 || (c6ixB6L = l6q.B6L()) == C6IX.A08 || c6ixB6L == C6IX.A03))) {
            c138506e9.A03.setVisibility(8);
        } else {
            c138506e9.A03.setVisibility(0);
        }
    }

    @Override // p000X.AbstractC36482HUz
    public String A0G() {
        return "ThreadViewVideoPlayButton";
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        this.A02 = i;
        AbstractC93754aD.A13(AbstractC93734aB.A0B(this));
        A00(this);
    }
}
