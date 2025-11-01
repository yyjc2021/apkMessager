package p000X;

import android.graphics.drawable.Drawable;
import androidx.core.widget.NestedScrollView;

/* renamed from: X.55C */
/* loaded from: classes4.dex */
public final class C55C {
    public C6F9 A00;
    public C26946CmA A01;
    public final C273418w A03 = C273518x.A00(114703);
    public final C34781ei A04 = (C34781ei) C272118f.A01(67762);
    public final InterfaceC60151UAv A02 = new AbstractC36459HTy() { // from class: X.55D
        @Override // p000X.AbstractC36459HTy, p000X.InterfaceC60151UAv
        public void C5g(Drawable drawable, C4LF c4lf, int i, long j) {
            if (drawable instanceof C6F9) {
                C55C c55c = this.A00;
                if (c55c.A00 == null) {
                    C6F9 c6f9 = (C6F9) drawable;
                    c55c.A00 = c6f9;
                    final InterfaceC56121RwM interfaceC56121RwM = c6f9.A02;
                    c6f9.A02(new AbstractC50910Ogq(interfaceC56121RwM) { // from class: X.7EC
                        {
                            this.A00 = interfaceC56121RwM;
                        }

                        @Override // p000X.AbstractC50910Ogq, p000X.InterfaceC55951Rt7
                        public int getLoopCount() {
                            return 1;
                        }
                    });
                    c6f9.A0D = new DIW(c55c);
                    InterfaceC56121RwM interfaceC56121RwM2 = c6f9.A02;
                    if (interfaceC56121RwM2 != null) {
                        interfaceC56121RwM2.CiO();
                    }
                    C26946CmA c26946CmA = c55c.A01;
                    if (c26946CmA != null) {
                        C23065AwW c23065AwW = c26946CmA.A00;
                        float f = NestedScrollView.A0T;
                        c23065AwW.A07.setImageDrawable(c6f9);
                    }
                }
            }
        }
    };
}
