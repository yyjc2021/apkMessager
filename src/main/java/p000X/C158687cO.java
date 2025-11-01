package p000X;

/* renamed from: X.7cO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C158687cO implements InterfaceC162247iQ {
    public float A00;
    public float A01;

    @Override // p000X.InterfaceC162247iQ
    public /* bridge */ /* synthetic */ void BUS(Object obj, Object obj2, float f) {
        C158687cO c158687cO = (C158687cO) obj;
        C158687cO c158687cO2 = (C158687cO) obj2;
        float f2 = c158687cO.A00;
        float f3 = this.A00;
        c158687cO2.A00 = ((f2 - f3) * f) + f3;
        float f4 = c158687cO.A01;
        float f5 = this.A01;
        c158687cO2.A01 = ((f4 - f5) * f) + f5;
    }
}
