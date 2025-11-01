package p000X;

import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import java.util.List;

/* renamed from: X.Gpp */
/* loaded from: classes7.dex */
public final class C35307Gpp implements E87 {
    public final /* synthetic */ EVj A00;

    public C35307Gpp(EVj eVj) {
        this.A00 = eVj;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x005f  */
    @Override // p000X.E87
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void C5d(int i) {
        C23944BRv c23944BRv;
        EVj eVj = this.A00;
        C31770EsN c31770EsN = eVj.A0e;
        if (c31770EsN == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        List list = eVj.A0L;
        if (list == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        String str = eVj.A0K;
        c31770EsN.A00 = i;
        if (str != null) {
            Integer num = ((C34323GIe) list.get(i)).A00;
            C0M4 c0m4 = eVj.A03;
            if (c0m4 != null) {
                ((C5TV) c0m4.get()).A0K(num);
            }
            C33331bj c33331bj = BaseMigBottomSheetDialogFragment.A00;
            int i2 = c31770EsN.A00;
            int iIntValue = c31770EsN.A03[i2].intValue();
            if (i < 3) {
                String str2 = c31770EsN.A05[i];
                if (str2.length() != 0) {
                    String str3 = c31770EsN.A04[i];
                    c23944BRv = str3.length() != 0 ? new C23944BRv(str2, str3, 2, true) : null;
                }
            }
            AbstractC33304FnK.A00(c23944BRv, eVj.A0d, str, i2, iIntValue).A0x(eVj.mFragmentManager, EVj.__redex_internal_original_name);
        }
    }
}
