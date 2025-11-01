package p000X;

import android.content.Context;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import dalvik.annotation.optimization.NeverInline;
import java.util.BitSet;

/* renamed from: X.96K */
/* loaded from: classes5.dex */
public final class C96K extends AbstractC88894Cm {
    public C41681s6 A00;
    public C96L A01;
    public final BitSet A02;
    public final String[] A03;

    @NeverInline
    public C96K(C41681s6 c41681s6, C96L c96l) {
        super(c96l, c41681s6, 0, 0);
        this.A03 = new String[]{"color", "outline", "widthProp"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(3);
        this.A02 = bitSetA1D;
        this.A01 = c96l;
        this.A00 = c41681s6;
        bitSetA1D.clear();
    }

    public static int A06(Context context, C26u c26u, C41681s6 c41681s6, C2GO c2go) {
        c2go.A15(context.getColor(C01872._name_removed__res_0x7f1802e9));
        c26u.A2P(c2go.A2N());
        C96K c96k = new C96K(c41681s6, new C96L());
        c96k.A2Q(context.getColor(C01872._name_removed__res_0x7f1802eb));
        C1289965x c1289965x = new C1289965x();
        c1289965x.A00(context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19000a));
        c96k.A2R(new C96O(new C1290065y(c1289965x), true, true));
        c96k.A2P(3.0f);
        c96k.A0R();
        c96k.A0Q();
        c26u.A2P(c96k.A2N());
        return C01882._name_removed__res_0x7f19000a;
    }

    @Override // p000X.AbstractC88894Cm
    @NeverInline
    /* renamed from: A2O */
    public C96L A2N() {
        AbstractC88894Cm.A03(this.A02, this.A03);
        C18Q.A0O(this);
        return this.A01;
    }

    @NeverInline
    public void A2P(float f) {
        this.A01.A01 = super.A02.A01(f);
        this.A02.set(2);
    }

    @NeverInline
    public void A2Q(int i) {
        this.A01.A00 = i;
        this.A02.set(0);
    }

    @NeverInline
    public void A2R(C96O c96o) {
        this.A01.A02 = c96o;
        this.A02.set(1);
    }
}
