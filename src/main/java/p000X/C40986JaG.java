package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;

/* renamed from: X.JaG */
/* loaded from: classes8.dex */
public final class C40986JaG {
    public Context A00;
    public C39318Imr A01;
    public C39319Imt A02;

    public static final C40986JaG A00(View view, String str) {
        C24750yX.A0G(str, 1);
        Resources resources = view.getResources();
        C40986JaG c40986JaGA00 = AbstractC40470JFp.A00(null, view, str, 0);
        c40986JaGA00.A04(resources.getColor(C01872._name_removed__res_0x7f180003));
        c40986JaGA00.A02(resources.getColor(C01872._name_removed__res_0x7f18000c));
        return c40986JaGA00;
    }

    public final void A01() {
        C39319Imt c39319Imt = this.A02;
        c39319Imt.A0C.addOnAttachStateChangeListener(new HUB(this, 6));
        C1BN.A0A();
        if (C18N.A1X(C1CO.A03(), 72339240816804305L)) {
            ((C1GO) C272118f.A01(65725)).A0D();
        }
        c39319Imt.A06();
    }

    public final void A02(int i) {
        this.A02.A0C.setBackground(AbstractC22352AkD.A06(i));
    }

    public final void A03(int i) {
        View viewRequireViewById = this.A02.A0C.requireViewById(R.id._name_removed__res_0x7f0b14b8);
        C24750yX.A0K(viewRequireViewById, "null cannot be cast to non-null type android.widget.TextView");
        ((TextView) viewRequireViewById).setMaxLines(i);
    }

    public final void A04(int i) {
        View viewRequireViewById = this.A02.A0C.requireViewById(R.id._name_removed__res_0x7f0b14b8);
        C24750yX.A0K(viewRequireViewById, "null cannot be cast to non-null type android.widget.TextView");
        ((TextView) viewRequireViewById).setTextColor(i);
    }

    public final void A05(View.OnClickListener onClickListener, int i) {
        this.A02.A0D(onClickListener, this.A00.getString(i));
    }
}
