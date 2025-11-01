package p000X;

/* renamed from: X.50m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1069350m implements U8X {
    public final U8X[] A00;
    public final InterfaceC163277kB A01;
    public volatile Object[] A02;

    public C1069350m(InterfaceC163277kB interfaceC163277kB, U8X[] u8xArr) {
        this.A00 = u8xArr;
        this.A01 = interfaceC163277kB;
    }

    @Override // p000X.U8X
    public Object get(Object obj) {
        Object[] objArr = this.A02;
        U8X[] u8xArr = this.A00;
        int length = u8xArr.length;
        Object[] objArr2 = new Object[length + 1];
        for (int i = 0; i < length; i++) {
            objArr2[i] = u8xArr[i].get(obj);
        }
        if (objArr != null) {
            for (int i2 = 0; i2 < length; i2++) {
                Object obj2 = objArr2[i2];
                Object obj3 = objArr[i2];
                if (obj2 == null) {
                    if (obj2 == obj3) {
                    }
                } else if (obj2.equals(obj3)) {
                }
            }
            return objArr[length];
        }
        Object objDFb = this.A01.DFb(objArr2);
        objArr2[length] = objDFb;
        this.A02 = objArr2;
        return objDFb;
    }
}
