package p000X;

import android.view.ViewGroup;
import com.facebook.quicksilver.views.loading.QuicksilverCardlessLoadingView;

/* renamed from: X.Nyk */
/* loaded from: classes9.dex */
public final class C49781Nyk implements InterfaceC44328Kuo {

    /* renamed from: $t */
    public final int f2955$t;
    public final Object A00;

    public C49781Nyk(Object obj, int i) {
        this.f2955$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC44328Kuo
    public final void Bp5() {
        switch (this.f2955$t) {
            case 0:
                C48410N3t c48410N3t = ((LT8) this.A00).A05;
                if (c48410N3t != null) {
                    c48410N3t.A02();
                    break;
                }
                break;
            case 1:
            case 2:
            default:
                ((C48201Mvq) this.A00).A09.setVisibility(8);
                break;
            case 3:
                QuicksilverCardlessLoadingView quicksilverCardlessLoadingView = (QuicksilverCardlessLoadingView) this.A00;
                quicksilverCardlessLoadingView.A00.setVisibility(8);
                quicksilverCardlessLoadingView.A00.setTranslationY(0.0f);
                break;
            case 4:
                C48738NPt c48738NPt = (C48738NPt) this.A00;
                ViewGroup viewGroup = c48738NPt.A03;
                if (viewGroup != null) {
                    viewGroup.removeView(c48738NPt.A02);
                    c48738NPt.A03 = null;
                    c48738NPt.A02 = null;
                    c48738NPt.A0A = null;
                    c48738NPt.A0C = null;
                    c48738NPt.A0D = null;
                    break;
                }
                break;
        }
    }
}
