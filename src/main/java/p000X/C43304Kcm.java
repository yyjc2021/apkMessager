package p000X;

import com.meta.wearable.warp.core.api.transport.acdc.Transport;

/* renamed from: X.Kcm */
/* loaded from: classes8.dex */
public final class C43304Kcm extends C0M7 {

    /* renamed from: $t */
    public final int f2495$t;
    public int A00;
    public Object A01;
    public Object A02;
    public Object A03;
    public Object A04;
    public final Object A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43304Kcm(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(interfaceC09350Kg);
        this.f2495$t = i;
        this.A05 = obj;
    }

    public static boolean A00(int i, Object obj) {
        return (obj instanceof C43304Kcm) && ((C43304Kcm) obj).f2495$t == i;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        int i = this.f2495$t;
        this.A04 = obj;
        this.A00 |= Integer.MIN_VALUE;
        switch (i) {
            case 0:
                return Transport.A02((Transport) this.A05, this);
            case 1:
                return C42036JuI.A00(null, null, this, null, (C42036JuI) this.A05);
            case 2:
                return C42036JuI.A05(null, this, null, (C42036JuI) this.A05);
            case 3:
                return C36565HYs.A00(this, null, (C36565HYs) this.A05);
            case 4:
                return ((C36565HYs) this.A05).A01(this);
            default:
                return HZ8.A00(this, null, (HZ8) this.A05);
        }
    }
}
