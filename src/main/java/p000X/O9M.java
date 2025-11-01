package p000X;

import com.facebook.orca.R;
import java.util.AbstractMap;

/* loaded from: classes9.dex */
public final class O9M implements Runnable {
    public static final String __redex_internal_original_name = "BloksTimer$1";
    public final /* synthetic */ MY5 A00;

    public O9M(MY5 my5) {
        this.A00 = my5;
    }

    @Override // java.lang.Runnable
    public void run() {
        MY5 my5 = this.A00;
        C48083MtK c48083MtK = my5.A02;
        Object obj = c48083MtK.A03.get();
        if (obj != null) {
            InterfaceC44543KyP interfaceC44543KyP = c48083MtK.A01;
            C36443HSz c36443HSzA0Y = AbstractC44810L6p.A0Y();
            c36443HSzA0Y.A02(c48083MtK.A02);
            c36443HSzA0Y.A03(obj);
            AbstractC36680HbT.A00(c48083MtK.A00, c36443HSzA0Y.A01(), interfaceC44543KyP);
        }
        if (my5.A05) {
            if (my5.A04 || my5.A06) {
                return;
            }
            my5.A01.postDelayed(this, my5.A00);
            return;
        }
        C118825ig c118825ig = (C118825ig) c48083MtK.A03.get();
        if (c118825ig != null) {
            ((AbstractMap) c118825ig.A00(R.id._name_removed__res_0x7f0b0251)).remove(c48083MtK.A02);
        }
    }
}
