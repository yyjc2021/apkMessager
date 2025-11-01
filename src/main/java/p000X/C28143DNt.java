package p000X;

import android.content.Context;

/* renamed from: X.DNt, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28143DNt implements InterfaceC36291HMr {

    /* renamed from: $t */
    public final int f1259$t;
    public final Object A00;
    public final boolean A01;

    public C28143DNt(int i, Object obj, boolean z) {
        this.f1259$t = i;
        this.A01 = z;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC36291HMr
    public void C4C(Integer num) {
        switch (this.f1259$t) {
            case 0:
                C24750yX.A0G(num, 0);
                if (this.A01 && num == C0RG.A0Y) {
                    CxO cxO = (CxO) this.A00;
                    C93784aG c93784aGA0l = AbstractC22358AkJ.A0l();
                    Context context = cxO.A00;
                    C23061AwO c23061AwOA04 = c93784aGA0l.A04(context);
                    AbstractC22354AkF.A12(context, c23061AwOA04, 2132021258);
                    AbstractC22354AkF.A11(context, c23061AwOA04, 2132021255);
                    DDF.A01(c23061AwOA04, context.getString(2132021257), cxO, 54);
                    c23061AwOA04.A0B(DialogInterfaceOnClickListenerC27894DCi.A00, 2132021256);
                    c23061AwOA04.A03();
                    break;
                }
                break;
            case 1:
                C24750yX.A0G(num, 0);
                if (this.A01 && num == C0RG.A0Y) {
                    ((C27644CzF) this.A00).A02();
                    break;
                }
                break;
            default:
                GK2.A01((GK2) this.A00, this.A01);
                break;
        }
    }
}
