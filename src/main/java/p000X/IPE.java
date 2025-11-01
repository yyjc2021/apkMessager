package p000X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import kotlin.jvm.functions.Function0;

/* loaded from: classes8.dex */
public final class IPE extends C1H4 {
    public final Function0 A00;
    public final Function0 A01;
    public final InterfaceC162197iL A02;
    public final C29X A03;

    public IPE(InterfaceC162197iL interfaceC162197iL, C29X c29x, Function0 function0, Function0 function02) {
        C18P.A1I(interfaceC162197iL, c29x);
        this.A02 = interfaceC162197iL;
        this.A03 = c29x;
        this.A00 = function0;
        this.A01 = function02;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        Drawable drawableA00 = AbstractC41132Jch.A00(c479229a, C43762Kkk.A01(c479229a, 34), AbstractC22352AkD.A1a());
        boolean z = this.A00 != null;
        C38594IRl c38594IRl = new C38594IRl(null, drawableA00, null, ImageView.ScaleType.CENTER_CROP, null, C53V.A05, this.A02, null, this.A03, "MetaAiRoundImageComponent", 0, false, true);
        if (z) {
            return AbstractC36435HSq.A16(c38594IRl, C29X.A02, new KKZ(C0RG.A01, C0RG.A00, C0RG.A0C), C43762Kkk.A01(this, 32), C43762Kkk.A01(this, 33));
        }
        return c38594IRl;
    }
}
