package p000X;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import kotlin.jvm.functions.Function0;

/* renamed from: X.IOi */
/* loaded from: classes8.dex */
public final class C38515IOi extends C1H4 {
    public final NG9 A00;
    public final C29X A01;
    public final Function0 A02;

    public C38515IOi(NG9 ng9, C29X c29x, Function0 function0) {
        C24750yX.A0G(ng9, 1);
        this.A00 = ng9;
        this.A01 = c29x;
        this.A02 = function0;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        int iA00 = JV7.A00(this.A00.A0G, EnumC41571rt.A0I);
        float fA05 = AbstractC165637oT.A05(c479229a, 8.0d);
        C62O c62oA0j = AbstractC36438HSt.A0j();
        c62oA0j.setCornerRadius(fA05);
        c62oA0j.setColor(iA00);
        C29X c29xA00 = AbstractC22362AkN.A0P(AbstractC165637oT.A0T(null, C0RG.A00, new LayerDrawable((Drawable[]) AbstractC16250gj.A1E(c62oA0j).toArray(new Drawable[0]))), 12.0d, zA1b ? 1 : 0).A00(this.A01);
        C41681s6 c41681s6 = c479229a.A06;
        return AbstractC165607oQ.A0Y((C1GB) this.A02.invoke(), c41681s6, AbstractC165627oS.A0V(c41681s6), c29xA00);
    }
}
