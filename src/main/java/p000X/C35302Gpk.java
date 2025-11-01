package p000X;

import android.content.res.Resources;
import com.facebook.litho.LithoView;
import java.util.List;

/* renamed from: X.Gpk, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35302Gpk implements HNU {
    public final /* synthetic */ C30229EEa A00;

    public C35302Gpk(C30229EEa c30229EEa) {
        this.A00 = c30229EEa;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0033  */
    @Override // p000X.HNU
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CSF(C23944BRv c23944BRv, int i) throws Resources.NotFoundException {
        C30237EEj c30237EEj;
        C34323GIe c34323GIe;
        String str;
        int i2;
        C30229EEa c30229EEa = this.A00;
        C30229EEa.A0J(c30229EEa);
        C31770EsN c31770EsN = c30229EEa.A0P;
        if (c31770EsN != null) {
            C34421dv c34421dv = C34323GIe.A03;
            List listA00 = AbstractC34392GLp.A00(c30229EEa.requireContext());
            if (c23944BRv == null) {
                C31770EsN c31770EsN2 = c30229EEa.A0P;
                if (c31770EsN2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                c34323GIe = (C34323GIe) listA00.get(c31770EsN2.A00 - 1);
            } else {
                c34323GIe = new C34323GIe(C0RG.A15, c23944BRv.A01, true);
                str = c23944BRv.A02;
                if (str == null) {
                }
                C24750yX.A0G(c34323GIe, 1);
                i2 = c31770EsN.A00 - 1;
                C31770EsN.A00(c34323GIe, c31770EsN, i, i2);
                if (i2 >= 0) {
                    Integer[] numArr = c31770EsN.A03;
                    if (i2 < numArr.length) {
                        numArr[i2] = Integer.valueOf(i);
                        c31770EsN.A04[i2] = str;
                    }
                }
            }
            str = "";
            C24750yX.A0G(c34323GIe, 1);
            i2 = c31770EsN.A00 - 1;
            C31770EsN.A00(c34323GIe, c31770EsN, i, i2);
            if (i2 >= 0) {
            }
        }
        LithoView lithoView = c30229EEa.A07;
        if (lithoView != null) {
            C30229EEa.A0A(lithoView, c30229EEa);
        }
        if (c23944BRv == null && (c30237EEj = c30229EEa.A0N) != null) {
            c30237EEj.A0B();
        }
        C30229EEa.A0R(c30229EEa, true);
    }
}
