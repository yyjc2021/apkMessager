package p000X;

import android.view.View;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* renamed from: X.Gpl */
/* loaded from: classes7.dex */
public final class C35303Gpl implements HNU {
    public final /* synthetic */ EVj A00;

    public C35303Gpl(EVj eVj) {
        this.A00 = eVj;
    }

    @Override // p000X.HNU
    public void CSF(C23944BRv c23944BRv, int i) {
        C34323GIe c34323GIe;
        EVj eVj = this.A00;
        View view = eVj.mView;
        if (view != null && eVj.getContext() != null) {
            AbstractC22359AkK.A1A(view, AbstractC22361AkM.A07(eVj.requireContext()));
            view.requestFocus();
        }
        C31770EsN c31770EsN = eVj.A0e;
        if (c31770EsN != null) {
            List list = eVj.A0L;
            if (list == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            if (c23944BRv == null) {
                c34323GIe = (C34323GIe) list.get(c31770EsN.A00);
            } else {
                String str = c23944BRv.A01;
                if (str == null) {
                    str = "";
                }
                c34323GIe = new C34323GIe(C0RG.A15, str, true);
            }
            String str2 = c23944BRv != null ? c23944BRv.A02 : null;
            C24750yX.A0G(c34323GIe, 1);
            C31770EsN.A00(c34323GIe, c31770EsN, i, c31770EsN.A00);
            int i2 = c31770EsN.A00;
            if (i2 >= 0) {
                Integer[] numArr = c31770EsN.A03;
                if (i2 < numArr.length) {
                    numArr[i2] = Integer.valueOf(i);
                    String[] strArr = c31770EsN.A04;
                    if (str2 == null) {
                        str2 = "";
                    }
                    strArr[i2] = str2;
                }
            }
        }
        eVj.A0N = true;
        eVj.A0H = ImmutableList.m410of();
        C273418w.A0E(eVj.A0c).execute(new RunnableC35997HAr(eVj));
        EVj.A02(eVj);
    }
}
