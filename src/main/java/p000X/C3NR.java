package p000X;

import android.graphics.Bitmap;
import android.widget.ImageView;
import java.lang.ref.Reference;

/* renamed from: X.3NR */
/* loaded from: classes2.dex */
public final class C3NR implements InterfaceC75533dD {

    /* renamed from: $t */
    public final int f304$t;
    public final Object A00;
    public final Object A01;

    public C3NR(Object obj, Object obj2, int i) {
        this.f304$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    @Override // p000X.InterfaceC75533dD
    public /* bridge */ /* synthetic */ Object DEs(C53032Yd c53032Yd) {
        if (this.f304$t != 0) {
            C24750yX.A0G(c53032Yd, 0);
            ImageView imageView = (ImageView) ((Reference) this.A01).get();
            if (imageView != null) {
                imageView.setImageBitmap((Bitmap) c53032Yd.A07());
            }
            ((Runnable) this.A00).run();
            return null;
        }
        if (!c53032Yd.A09()) {
            return c53032Yd.A08() ? C53032Yd.A06 : C53032Yd.A01((InterfaceC75533dD) this.A01, c53032Yd, C53032Yd.A0A);
        }
        Exception excA06 = c53032Yd.A06();
        C54082b7 c54082b7 = new C54082b7();
        c54082b7.A01(excA06);
        return c54082b7.A00;
    }
}
