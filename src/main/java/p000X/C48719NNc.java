package p000X;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.TextView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.NNc */
/* loaded from: classes9.dex */
public final class C48719NNc {
    public Context A00;
    public C02P A01;
    public C0M4 A02;

    public static MigColorScheme A00(C48719NNc c48719NNc) {
        return (MigColorScheme) c48719NNc.A02.get();
    }

    public static void A01(Context context, View view, HTL htl) {
        view.setBackground(new ColorDrawable(htl.A1C(context).A0A()));
    }

    public static void A02(TextView textView, C48719NNc c48719NNc) {
        textView.setTextColor(c48719NNc.A08());
    }

    public static boolean A03(C48719NNc c48719NNc) {
        return c48719NNc.A01 == C02P.A0Q;
    }

    public int A04() {
        return A03(this) ? A00(this).Ac0() : AbstractC22353AkE.A03(this.A00, EnumC41571rt.A0B);
    }

    public int A05() {
        return A03(this) ? A00(this).Ak8() : AbstractC22353AkE.A03(this.A00, EnumC41571rt.A0e);
    }

    public int A06() {
        return A03(this) ? A00(this).Amk() : AbstractC22353AkE.A03(this.A00, EnumC41571rt.A0z);
    }

    public int A07() {
        return A03(this) ? A00(this).B5o() : AbstractC22353AkE.A03(this.A00, EnumC41571rt.A1D);
    }

    public int A08() {
        if (A03(this)) {
            return A00(this).B7S();
        }
        return C41601rw.A02.A02(this.A00);
    }

    public int A09() {
        return A03(this) ? A00(this).BCT() : AbstractC22353AkE.A03(this.A00, EnumC41571rt.A20);
    }

    public int A0A() {
        if (A03(this)) {
            return A00(this).BHB();
        }
        return C41601rw.A02.A00(this.A00);
    }
}
