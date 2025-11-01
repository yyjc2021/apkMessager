package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* renamed from: X.Grl, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35421Grl implements InterfaceC36306HNh {
    public Context A00;
    public G8U A01;

    /* JADX WARN: Removed duplicated region for block: B:36:0x0096  */
    @Override // p000X.InterfaceC36306HNh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CSO(int i) throws Resources.NotFoundException {
        HNU hnu;
        C23944BRv c23944BRv;
        String strA12;
        Long l;
        if (i == 0) {
            ImmutableList.Builder builder = ImmutableList.builder();
            G8U g8u = this.A01;
            C34421dv c34421dv = C34323GIe.A03;
            g8u.A00(ECI.A0k(builder, AbstractC34392GLp.A01(this.A00)), -1);
            return;
        }
        C30229EEa c30229EEa = this.A01.A00;
        C31770EsN c31770EsN = c30229EEa.A0P;
        if (c31770EsN == null || (hnu = c30229EEa.A0O) == null) {
            return;
        }
        c31770EsN.A00 = i;
        int i2 = i - 1;
        C34421dv c34421dv2 = C34323GIe.A03;
        List listA00 = AbstractC34392GLp.A00(c30229EEa.requireContext());
        if (i2 < 0 || i2 >= listA00.size()) {
            return;
        }
        Integer num = ((C34323GIe) listA00.get(i2)).A00;
        C5TV c5tv = c30229EEa.A0A;
        if (c5tv != null) {
            c5tv.A0K(num);
        }
        Integer[] numArr = c31770EsN.A03;
        if (numArr != null) {
            C33331bj c33331bj = BaseMigBottomSheetDialogFragment.A00;
            int iIntValue = numArr[i2].intValue();
            C31770EsN c31770EsN2 = c30229EEa.A0P;
            if (c31770EsN2 == null || i2 >= 3) {
                c23944BRv = null;
            } else {
                String str = c31770EsN2.A05[i2];
                if (str.length() > 0) {
                    String str2 = c31770EsN2.A04[i2];
                    if (str2.length() > 0) {
                        c23944BRv = new C23944BRv(str, str2, 2, true);
                    }
                }
            }
            C5TV c5tv2 = c30229EEa.A0A;
            if (c5tv2 == null || (l = c5tv2.A0G.A02) == null || (strA12 = ECG.A12(l)) == null) {
                strA12 = "";
            }
            AbstractC33304FnK.A00(c23944BRv, hnu, strA12, i2, iIntValue).A0x(c30229EEa.mFragmentManager, C30229EEa.__redex_internal_original_name);
        }
    }
}
