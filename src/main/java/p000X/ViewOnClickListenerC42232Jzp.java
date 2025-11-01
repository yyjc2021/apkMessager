package p000X;

import android.view.View;

/* renamed from: X.Jzp */
/* loaded from: classes8.dex */
public final class ViewOnClickListenerC42232Jzp implements View.OnClickListener {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ C37767Hx7 A02;

    public ViewOnClickListenerC42232Jzp(C37767Hx7 c37767Hx7, int i, int i2) {
        this.A02 = c37767Hx7;
        this.A01 = i;
        this.A00 = i2;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i;
        int iA05 = C0DX.A05(-1728153923);
        int i2 = this.A01;
        int i3 = this.A00;
        if (i2 == i3) {
            i = 827919415;
        } else {
            C37767Hx7 c37767Hx7 = this.A02;
            c37767Hx7.A01.A01(c37767Hx7.A00, i3);
            C37767Hx7.A01(c37767Hx7);
            i = -1896212350;
        }
        C0DX.A0B(i, iA05);
    }
}
