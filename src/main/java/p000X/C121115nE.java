package p000X;

/* renamed from: X.5nE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C121115nE implements InterfaceC164447mC {
    public C44481xR A00;

    @Override // p000X.InterfaceC164447mC
    public void CuC() {
        C44481xR c44481xR = this.A00;
        if (C44481xR.A04(c44481xR) != null) {
            C44481xR.A05();
            C44551xY c44551xY = c44481xR.A0A;
            if (C44551xY.A01(c44551xY)) {
                c44551xY.A03.CrL();
            }
        }
    }

    @Override // p000X.InterfaceC164447mC
    public void CuD(int i, int i2) {
        C44481xR c44481xR = this.A00;
        String strA04 = C44481xR.A04(c44481xR);
        if (strA04 != null) {
            c44481xR.A0U(strA04, i, i2);
        }
    }

    @Override // p000X.InterfaceC164447mC
    public void DBA(Integer num, Object obj) {
        C24750yX.A0G(num, 2);
        C44481xR c44481xR = this.A00;
        C44481xR.A05();
        C44551xY c44551xY = c44481xR.A0A;
        if (C44551xY.A01(c44551xY)) {
            c44551xY.A03.Crb(num, obj);
        }
    }

    @Override // p000X.InterfaceC164447mC
    public void DBB(Integer num, int i, int i2) {
        C24750yX.A0G(num, 2);
        C44481xR c44481xR = this.A00;
        String strA04 = C44481xR.A04(c44481xR);
        if (strA04 != null) {
            c44481xR.A0T(num, strA04, i, i2);
        }
    }
}
