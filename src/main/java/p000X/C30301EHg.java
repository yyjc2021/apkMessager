package p000X;

import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;

/* renamed from: X.EHg, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30301EHg extends AbstractC30302EHh {
    public boolean A00;
    public final FbUserSession A01;
    public final C273418w A02;

    public C30301EHg(ViewGroup viewGroup, FbUserSession fbUserSession, C30300EHf c30300EHf) {
        super(viewGroup, c30300EHf, R.id._name_removed__res_0x7f0b1890);
        this.A01 = fbUserSession;
        this.A02 = C273318u.A01(AbstractC93734aB.A0B(viewGroup), 66204);
    }

    @Override // p000X.AbstractC30302EHh
    public void A03() {
        super.A03();
        EHW ehw = this.A06;
        EHX ehx = new EHX(ehw.A02());
        ehx.A0D = false;
        EHW.A00(ehx, ehw);
    }

    @Override // p000X.AbstractC30302EHh
    public void A05() {
        super.A05();
        EHW ehw = this.A06;
        EHX ehx = new EHX(ehw.A02());
        ehx.A0D = true;
        EHW.A00(ehx, ehw);
    }
}
