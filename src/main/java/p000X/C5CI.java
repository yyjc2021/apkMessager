package p000X;

import android.content.Context;
import android.text.Layout;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.5CI, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C5CI {
    public static final C79793nF A00;

    static {
        C79793nF c79793nF = C79793nF.A02;
        A00 = new C79793nF(C5CJ.A00, 36);
    }

    public static C5CG A00(Context context, EnumC1083756x enumC1083756x, int i) {
        return new C5CG(((enumC1083756x == EnumC1083756x.REGULAR || enumC1083756x == EnumC1083756x.DESTRUCTIVE) ? C2I4.A04 : C2I4.A03).A00(context), Layout.Alignment.ALIGN_NORMAL, C2IH.A07.textSizeSp, i, 1, true);
    }

    public static C5CH A01(Context context, MigColorScheme migColorScheme, boolean z) {
        return new C5CH(C2I4.A04.A00(context), C2IH.A04.textSizeSp, z ? migColorScheme.BCT() : migColorScheme.Ak8(), true, false);
    }

    public static C5CF A02(Context context, EnumC1083756x enumC1083756x, MigColorScheme migColorScheme, boolean z) {
        C79793nF c79793nF = C79793nF.A02;
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        int iA00 = enumC45451zD.A00();
        int iA002 = EnumC45451zD.A05.A00();
        return new C5CF(A00(context, enumC1083756x, z ? enumC1083756x == EnumC1083756x.DESTRUCTIVE ? migColorScheme.Amk() : migColorScheme.B7S() : migColorScheme.Ak8()), A01(context, migColorScheme, z), A00, 56, iA00, iA00, iA002, iA002, 16, enumC45451zD.A00());
    }
}
