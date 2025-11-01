package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.media.attachment.Kaleidoscope;

/* loaded from: classes6.dex */
public final class CHQ extends C36590Ha1 {
    public int A00;
    public int A01;
    public C36667HbG A02;
    public C118825ig A03;

    public static final boolean A00(CHQ chq) {
        C36667HbG c36667HbG = chq.A02;
        C118825ig c118825ig = chq.A03;
        if (c36667HbG != null && c118825ig != null) {
            C2IB c2ib = c36667HbG.A01;
            if (chq.A01 != 0 && chq.A00 != 0 && (c2ib.A01() != chq.A01 || c2ib.A00() != chq.A00)) {
                C36653Hb2 c36653Hb2 = C36667HbG.A04;
                C36667HbG c36667HbG2 = chq.A02;
                Context context = c118825ig.A00;
                C24750yX.A0C(context);
                C49632Go c49632GoA01 = c36653Hb2.A01(context, c36667HbG2, c118825ig, AbstractC36654Hb3.A00(chq.A03), -1);
                InterfaceC89304El interfaceC89304El = c36667HbG.A00;
                C49502Gb c49502Gb = C49502Gb.$redex_init_class;
                C36667HbG c36667HbGA03 = c36653Hb2.A03(c49632GoA01, interfaceC89304El, null, AbstractC49552Gg.A00(View.MeasureSpec.makeMeasureSpec(chq.A01, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING), View.MeasureSpec.makeMeasureSpec(chq.A00, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING)));
                chq.A02 = c36667HbGA03;
                super.D40(c36667HbGA03.A01);
                return true;
            }
        }
        return false;
    }

    public final void A0a(C36667HbG c36667HbG, C118825ig c118825ig) {
        this.A03 = c118825ig;
        this.A02 = c36667HbG;
        if (A00(this)) {
            return;
        }
        super.D40(c36667HbG != null ? c36667HbG.A01 : null);
    }

    public final void A0b(C36667HbG c36667HbG, C118825ig c118825ig, int i, int i2) {
        this.A03 = c118825ig;
        this.A02 = c36667HbG;
        this.A01 = i;
        this.A00 = i2;
        if (A00(this)) {
            return;
        }
        super.D40(c36667HbG.A01);
    }

    @Override // p000X.C36590Ha1, p000X.AbstractC36581HZq, p000X.L6O
    public void D40(C2IB c2ib) {
        throw new UnsupportedOperationException("setRenderTree should only be called in conjunction with also setting the BloksModel");
    }
}
