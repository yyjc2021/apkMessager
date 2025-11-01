package p000X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.core.widget.NestedScrollView;
import com.facebook.orca.R$drawable.C01892;

/* loaded from: classes6.dex */
public final class DIW implements InterfaceC164437mA {
    public final /* synthetic */ C55C A00;

    public DIW(C55C c55c) {
        this.A00 = c55c;
    }

    @Override // p000X.InterfaceC164437mA
    public void Bp9(Drawable drawable, int i) {
    }

    @Override // p000X.InterfaceC164437mA
    public void BpA() {
    }

    @Override // p000X.InterfaceC164437mA
    public void BpB() {
    }

    @Override // p000X.InterfaceC164437mA
    public void BpC() {
        C55C c55c = this.A00;
        C6F9 c6f9 = c55c.A00;
        if (c6f9 != null) {
            c6f9.stop();
        }
        C6F9 c6f92 = c55c.A00;
        if (c6f92 != null) {
            c6f92.A01();
        }
        C26946CmA c26946CmA = c55c.A01;
        if (c26946CmA != null) {
            boolean zA1X = C18N.A1X(C1CO.A03(), 72340821361956756L);
            C23065AwW c23065AwW = c26946CmA.A00;
            float f = NestedScrollView.A0T;
            ImageView imageView = c23065AwW.A07;
            int i = C01892.meta_ai_tab_donut;
            if (zA1X) {
                i = C01892.meta_ai_new_tab_donut;
            }
            imageView.setImageResource(i);
            float f2 = c23065AwW.A00;
            float f3 = 4.0f * (360.0f / f2);
            if (c23065AwW.A0Q) {
                C23065AwW.A05(c23065AwW, new C43341Kdl(c23065AwW, 0), f2, (int) f3, 1L, 300L);
            }
        }
    }
}
