package p000X;

/* renamed from: X.7cP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C158697cP implements InterfaceC162247iQ {
    public int A00;
    public int A01;
    public byte[] A02;
    public float[] A03;

    @Override // p000X.InterfaceC162247iQ
    public /* bridge */ /* synthetic */ void BUS(Object obj, Object obj2, float f) {
        int i;
        C158697cP c158697cP = (C158697cP) obj;
        C158697cP c158697cP2 = (C158697cP) obj2;
        int i2 = this.A00;
        if (i2 != c158697cP.A00 || (i = this.A01) != c158697cP.A01) {
            throw AnonymousClass001.A0L("paths must be equivalent for interpolation");
        }
        for (int i3 = 0; i3 < i2; i3++) {
            byte b = this.A02[i3];
            if (b != c158697cP.A02[i3]) {
                throw AnonymousClass001.A0L("paths must be equivalent for interpolation");
            }
            c158697cP2.A02[i3] = b;
        }
        c158697cP2.A00 = i2;
        for (int i4 = 0; i4 < i; i4++) {
            float[] fArr = c158697cP2.A03;
            float f2 = c158697cP.A03[i4];
            float f3 = this.A03[i4];
            fArr[i4] = ((f2 - f3) * f) + f3;
        }
    }
}
