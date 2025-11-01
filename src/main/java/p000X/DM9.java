package p000X;

/* loaded from: classes6.dex */
public final class DM9 implements EA9 {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C52082Sn A01;
    public final /* synthetic */ EA9 A02;

    public DM9(C52082Sn c52082Sn, EA9 ea9, int i) {
        this.A02 = ea9;
        this.A01 = c52082Sn;
        this.A00 = i;
    }

    @Override // p000X.EA9
    public void C2i() {
        this.A02.C2i();
    }

    @Override // p000X.EA9
    public CPL CXR() {
        CPL cplCXR = this.A02.CXR();
        if (cplCXR instanceof C1B) {
            C52082Sn c52082Sn = this.A01;
            c52082Sn.A02 = 1;
            int i = this.A00 + 1;
            C52082Sn.A01(c52082Sn, i, i, true);
        }
        return cplCXR;
    }

    @Override // p000X.EA9
    public void CZG(CharSequence charSequence) {
        this.A02.CZG(charSequence);
    }
}
