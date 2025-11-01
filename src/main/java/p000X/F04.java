package p000X;

import androidx.fragment.app.Fragment;
import com.facebook.orca.R;
import java.io.IOException;

/* loaded from: classes7.dex */
public final class F04 extends F06 implements UB0 {
    public C56333S1c A00;
    public EGO A01;
    public EWJ A02;

    private void A00() {
        EWJ ewj = this.A02;
        if (ewj == null || ewj.mView == null) {
            return;
        }
        EGO ego = this.A01;
        if (ego != null) {
            ego.A0C.recycle();
            ego.A0D.setOnTouchListener(null);
            this.A01 = null;
        }
        EGO ego2 = new EGO(ewj.mView, AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0717), C0RG.A00);
        this.A01 = ego2;
        ego2.A05 = new FFK(this);
        ego2.A04 = this.A02;
        ego2.A0D.setOnTouchListener(new EGN(ego2, 1));
    }

    @Override // p000X.LWD
    public void A0X() throws IOException {
        C0X0 c0x0A0V = A0V();
        if (c0x0A0V.A0X(R.id._name_removed__res_0x7f0b08f6) == null) {
            C0A7 c0a7A0F = ECF.A0F(c0x0A0V);
            c0a7A0F.A0O(new EWJ(), R.id._name_removed__res_0x7f0b08f6);
            c0a7A0F.A06();
        }
    }

    @Override // p000X.LWD
    public void A0Y(Fragment fragment) {
        if (fragment instanceof EWJ) {
            EWJ ewj = (EWJ) fragment;
            this.A02 = ewj;
            ewj.A04 = new GmV(this);
        }
    }

    @Override // p000X.LWD, p000X.UB0
    public String AYy() {
        return "message_montage";
    }

    @Override // p000X.LWD, p000X.AbstractC56630SMn, p000X.UB0
    public void BrQ() throws IOException {
        super.BrQ();
        AbstractC93744aC.A17(getContext());
        EGO ego = this.A01;
        if (ego == null) {
            A00();
            return;
        }
        ego.A09 = false;
        ego.A0A = true;
        C113475Ty c113475Ty = ego.A0F;
        c113475Ty.A06(0.0d);
        c113475Ty.A02();
    }

    @Override // p000X.AbstractC56630SMn, p000X.UB0
    public void By0() {
        AbstractC93744aC.A17(getContext());
        A00();
    }
}
