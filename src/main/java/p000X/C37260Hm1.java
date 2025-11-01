package p000X;

import android.content.Context;
import android.graphics.Outline;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.facebook.orca.R;

/* renamed from: X.Hm1 */
/* loaded from: classes8.dex */
public final class C37260Hm1 extends ViewOutlineProvider {

    /* renamed from: $t */
    public final int f2209$t;
    public final Object A00;
    public final Object A01;

    public C37260Hm1(Object obj, Object obj2, int i) {
        this.f2209$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    @Override // android.view.ViewOutlineProvider
    public void getOutline(View view, Outline outline) {
        int iA02;
        int iA022;
        float fA02;
        int i;
        if (this.f2209$t != 0) {
            i = 0;
            boolean zA0Q = C24750yX.A0Q(0, view, outline);
            TypedValue typedValueA0g = AbstractC36435HSq.A0g();
            ((Context) this.A01).getTheme().resolveAttribute(R.attr._name_removed__res_0x7f040b79, typedValueA0g, zA0Q);
            fA02 = TypedValue.complexToDimensionPixelSize(typedValueA0g.data, C18O.A08(((View) this.A00).getContext()));
            iA02 = view.getWidth();
            iA022 = view.getHeight();
        } else {
            C24750yX.A0G(outline, 1);
            C479229a c479229a = (C479229a) this.A00;
            long jA04 = AbstractC22352AkD.A04(((C25154BrL) this.A01).A01);
            iA02 = AbstractC22356AkH.A02(c479229a, jA04);
            iA022 = AbstractC22356AkH.A02(c479229a, jA04);
            fA02 = AbstractC22356AkH.A02(c479229a, jA04);
            i = 0;
        }
        outline.setRoundRect(i, i, iA02, iA022, fA02);
    }
}
