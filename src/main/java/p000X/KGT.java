package p000X;

import com.facebook.resources.p103ui.FbAutoFitTextView;

/* loaded from: classes8.dex */
public final class KGT implements InterfaceC44336Kuw {

    /* renamed from: $t */
    public final int f2412$t;
    public final Object A00;

    public KGT(Object obj, int i) {
        this.f2412$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC44336Kuw
    public final void CTz(float f) {
        switch (this.f2412$t) {
            case 0:
                C58338TAm c58338TAm = (C58338TAm) this.A00;
                if (f < c58338TAm.A00) {
                    c58338TAm.A00 = f;
                    break;
                }
                break;
            case 1:
                super/*android.widget.TextView*/.setTextSize(0, f);
                break;
            case 2:
                FbAutoFitTextView fbAutoFitTextView = (FbAutoFitTextView) this.A00;
                super/*android.widget.TextView*/.setTextSize(0, f);
                fbAutoFitTextView.A01.CTz(f);
                break;
        }
    }
}
