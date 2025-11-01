package p000X;

import java.util.Arrays;

/* loaded from: classes9.dex */
public final class Ni2 implements OTP {
    public final /* synthetic */ C26103CRw A00;
    public final /* synthetic */ E9D A01;
    public final /* synthetic */ String A02;

    public Ni2(C26103CRw c26103CRw, E9D e9d, String str) {
        this.A00 = c26103CRw;
        this.A02 = str;
        this.A01 = e9d;
    }

    @Override // p000X.OTP
    public void C2b(NjK njK) {
        NG2 ng2 = new NG2();
        ng2.A02();
        ng2.A02 = this.A02;
        njK.A04(new NiO(this, 2), ng2.A01(), Arrays.asList(this.A00.A00));
    }
}
