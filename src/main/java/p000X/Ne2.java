package p000X;

import android.content.Context;
import com.facebook.orca.R;
import dalvik.annotation.optimization.NeverInline;
import java.lang.ref.WeakReference;

/* loaded from: classes9.dex */
public final class Ne2 implements InterfaceC44628Kzm {

    /* renamed from: $t */
    public final int f2868$t;
    public final String A00;

    @NeverInline
    public Ne2(String str, int i) {
        this.f2868$t = i;
        this.A00 = str;
    }

    @Override // p000X.InterfaceC44628Kzm
    public final void ASV(Context context, C118825ig c118825ig, Integer num) {
        LJS ljs;
        if (this.f2868$t == 0) {
            String str = this.A00;
            WeakReference weakReference = AbstractC48478N6v.A00;
            if (str == null || (ljs = (LJS) AbstractC48478N6v.A00.get()) == null || !str.equals(ljs.getTag(R.id._name_removed__res_0x7f0b08c3))) {
                return;
            }
            ljs.A02(ljs.A01);
            return;
        }
        C24750yX.A0G(context, 0);
        String str2 = this.A00;
        C24750yX.A0G(str2, 1);
        C44944LDo c44944LDoA03 = NO5.A00.A03(context, str2);
        if (c44944LDoA03 == null) {
            AbstractC36971HgL.A02("CDSBloksBottomSheetController", "Cannot remove without an existing bottom sheet - no bottom sheet contains the screen ID");
        } else {
            c44944LDoA03.A04.A00.A0B(str2);
        }
        J8M j8m = C36687Hba.A00;
        if (j8m != null) {
            j8m.A01();
        }
    }
}
