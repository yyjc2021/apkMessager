package p000X;

/* renamed from: X.Ntr, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49682Ntr implements OU7 {

    /* renamed from: $t */
    public final int f2937$t;
    public final Object A00;
    public final Object A01;

    public C49682Ntr(Object obj, Object obj2, int i) {
        this.f2937$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    @Override // p000X.OU7
    public void BxK() {
        String str;
        int i = this.f2937$t;
        InterfaceC50567OZc interfaceC50567OZc = (InterfaceC50567OZc) this.A01;
        switch (i) {
            case 1:
                str = ((C46338Lwy) this.A00).A03;
                break;
            case 2:
            case 3:
            case 4:
            case 6:
            default:
                interfaceC50567OZc.AGE(-1, null);
                return;
            case 5:
                str = ((C46336Lww) this.A00).A03;
                break;
            case 7:
                str = ((C46337Lwx) this.A00).A04;
                break;
        }
        interfaceC50567OZc.AGE(-1, str);
    }
}
