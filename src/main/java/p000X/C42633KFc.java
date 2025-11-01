package p000X;

import android.view.View;
import com.facebook.litho.BaseMountingView;
import com.facebook.litho.LithoView;

/* renamed from: X.KFc */
/* loaded from: classes8.dex */
public final class C42633KFc implements InterfaceC44328Kuo {

    /* renamed from: $t */
    public final int f2411$t;
    public final Object A00;

    public C42633KFc(Object obj, int i) {
        this.f2411$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC44328Kuo
    public final void Bp5() {
        LithoView lithoView;
        View view;
        switch (this.f2411$t) {
            case 0:
                view = ((C40965JZu) this.A00).A0C;
                break;
            case 1:
                C40340JAj c40340JAj = (C40340JAj) this.A00;
                AbstractC93754aD.A17(c40340JAj.A07);
                C37343HoH c37343HoH = c40340JAj.A07;
                if (c37343HoH == null || (lithoView = c37343HoH.A02) == null) {
                    return;
                }
                ((BaseMountingView) lithoView).A0J.A0F();
                return;
            default:
                view = ((C40294J8p) this.A00).A07;
                break;
        }
        view.setVisibility(8);
    }
}
