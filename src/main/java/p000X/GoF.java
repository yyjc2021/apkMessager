package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes7.dex */
public final class GoF implements InterfaceC44449Kwr {
    public final List A00 = AnonymousClass001.A0t();
    public final /* synthetic */ Context A01;
    public final /* synthetic */ GBE A02;
    public final /* synthetic */ Function1 A03;

    public GoF(Context context, GBE gbe, Function1 function1) {
        this.A03 = function1;
        this.A02 = gbe;
        this.A01 = context;
    }

    @Override // p000X.InterfaceC44449Kwr
    public void Bru() {
        this.A03.invoke(((GRf) C273418w.A0D(this.A02.A05)).A04(null));
    }

    @Override // p000X.InterfaceC44449Kwr
    public void Bw2(C2D2 c2d2) {
        C24750yX.A0G(c2d2, 0);
        List list = this.A00;
        list.add(c2d2);
        try {
            Bitmap bitmapA05 = c2d2.A09() instanceof C2D5 ? ECJ.A05(c2d2) : null;
        } finally {
            this.A03.invoke(((GRf) C273418w.A0D(this.A02.A05)).A04(null));
            C2D2.A05(list);
        }
    }
}
