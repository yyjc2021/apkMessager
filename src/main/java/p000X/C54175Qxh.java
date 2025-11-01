package p000X;

import android.widget.CompoundButton;

/* renamed from: X.Qxh */
/* loaded from: classes10.dex */
public final class C54175Qxh implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: $t */
    public final int f3147$t;
    public final Object A00;

    public C54175Qxh(Object obj, int i) {
        this.f3147$t = i;
        this.A00 = obj;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        switch (this.f3147$t) {
            case 0:
                ((C51748P0f) this.A00).A03 = z;
                break;
            case 1:
                C51749P0g c51749P0g = (C51749P0g) this.A00;
                InterfaceC15950gF interfaceC15950gF = C51749P0g.A04;
                c51749P0g.A01 = z;
                break;
            default:
                ((C51754P0m) this.A00).A01 = z;
                break;
        }
    }
}
