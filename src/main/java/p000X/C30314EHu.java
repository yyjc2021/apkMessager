package p000X;

import android.graphics.Rect;
import android.view.View;
import java.util.List;

/* renamed from: X.EHu */
/* loaded from: classes7.dex */
public final class C30314EHu implements InterfaceC22198AhW {
    public final /* synthetic */ C30313EHt A00;

    public C30314EHu(C30313EHt c30313EHt) {
        this.A00 = c30313EHt;
    }

    @Override // p000X.InterfaceC22198AhW
    public void BSu(List list) {
        C24750yX.A0G(list, 0);
        C30316EHw c30316EHw = this.A00.A01;
        if (c30316EHw != null) {
            c30316EHw.A03(list);
        }
    }

    @Override // p000X.InterfaceC22198AhW
    public void Buk(EJS ejs) {
        C30313EHt c30313EHt = this.A00;
        c30313EHt.A04 = true;
        C30316EHw c30316EHw = c30313EHt.A01;
        if (c30316EHw != null) {
            c30316EHw.A02(ejs, C0RG.A00);
        }
    }

    @Override // p000X.InterfaceC22198AhW
    public void CBL() {
        C30313EHt c30313EHt = this.A00;
        C273418w.A0G(c30313EHt.A06);
        if (C2Pl.A01(c30313EHt.A05)) {
            C43961wV c43961wV = c30313EHt.A0D;
            if (c43961wV.A05()) {
                int iA07 = (((HTD) C273418w.A0D(c30313EHt.A09)).A07() * 16) / 9;
                Rect rect = new Rect();
                View viewA01 = c43961wV.A01();
                C24750yX.A0C(viewA01);
                viewA01.getGlobalVisibleRect(rect);
                if (rect.bottom < iA07 || rect.top > iA07) {
                    return;
                }
                viewA01.setY((iA07 - viewA01.getHeight()) - 12.0f);
            }
        }
    }

    @Override // p000X.InterfaceC22198AhW
    public void CDP(View view, EJS ejs) {
        C30316EHw c30316EHw = this.A00.A01;
        if (c30316EHw != null) {
            c30316EHw.A00(null, ejs, false);
        }
    }
}
