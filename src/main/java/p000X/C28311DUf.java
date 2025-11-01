package p000X;

/* renamed from: X.DUf */
/* loaded from: classes6.dex */
public final class C28311DUf implements C4BK {

    /* renamed from: $t */
    public final int f1363$t;
    public final Object A00;

    public C28311DUf(Object obj, int i) {
        this.f1363$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C4BK
    public /* bridge */ /* synthetic */ void ADH(Object[] objArr) {
        if (this.f1363$t == 0) {
            C24851BmS c24851BmS = (C24851BmS) this.A00;
            c24851BmS.A0C.invoke(c24851BmS.A06.A03);
            return;
        }
        C21077A1o c21077A1o = (C21077A1o) this.A00;
        InterfaceC89594Fw interfaceC89594Fw = C21077A1o.A0F;
        A62 a62 = c21077A1o.A04;
        if (a62 == null) {
            C24750yX.A0O("audioRecordingAPI");
            throw C0RU.createAndThrow();
        }
        a62.A08();
    }
}
