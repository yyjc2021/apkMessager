package p000X;

import android.view.View;

/* loaded from: classes6.dex */
public final class CHH extends AbstractC40277J7w {

    /* renamed from: $t */
    public final int f1138$t;
    public final Object A00;

    public CHH(Object obj, int i) {
        this.f1138$t = i;
        this.A00 = obj;
    }

    @Override // p000X.AbstractC40277J7w
    public void A01(View view, float f) {
        C0K4 c0k4;
        int i = this.f1138$t;
        Object obj = this.A00;
        switch (i) {
            case 0:
                int i2 = C28358DWb.A0c;
                c0k4 = ((C28358DWb) obj).A0P;
                break;
            case 1:
                int i3 = DWZ.A0Z;
                c0k4 = ((DWZ) obj).A0P;
                break;
            default:
                int i4 = C28357DWa.A0a;
                c0k4 = ((C28357DWa) obj).A0N;
                break;
        }
        C27098Cop c27098Cop = (C27098Cop) c0k4.getValue();
        if (c27098Cop != null) {
            c27098Cop.A00.D60(Float.valueOf(f));
        }
    }

    @Override // p000X.AbstractC40277J7w
    public void A02(View view, int i) {
    }
}
