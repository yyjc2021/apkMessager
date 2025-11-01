package p000X;

import android.content.Context;

/* renamed from: X.Diu */
/* loaded from: classes6.dex */
public final class C28919Diu implements InterfaceC12750aj {

    /* renamed from: $t */
    public final int f1400$t;
    public final Object A00;
    public final Object A01;

    public C28919Diu(Object obj, Object obj2, int i) {
        this.f1400$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    @Override // p000X.InterfaceC12750aj
    public /* bridge */ /* synthetic */ Object get() {
        int i;
        switch (this.f1400$t) {
            case 1:
                i = 115501;
                break;
            case 2:
                i = 32933;
                break;
            case 3:
            default:
                return C1C7.A04(C1BN.A08(this.A01), 32933);
            case 4:
                return C1C7.A04(C1BN.A08(this.A01), 99409);
            case 5:
                return C28231Dh.A01((Context) this.A01, 49309);
            case 6:
                return AbstractC65092x8.A01(((DXG) this.A01).A00, (C45661za) AbstractC165617oR.A0o(this.A00));
        }
        return C1C7.A04((AnonymousClass473) this.A01, i);
    }
}
