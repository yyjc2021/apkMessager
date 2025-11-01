package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;

/* renamed from: X.BhI, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24531BhI extends C1H4 {
    public EnumC25946CKs A00;
    public MigColorScheme A01;
    public Function0 A02;
    public Function0 A03;
    public boolean A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        int i;
        C93934aX c93934aXA05 = C93914aV.A05(AbstractC22352AkD.A0N(c479229a));
        int iOrdinal = this.A00.ordinal();
        if (iOrdinal == 0) {
            i = 2132029535;
        } else {
            if (iOrdinal != 1) {
                throw C18N.A16();
            }
            i = 2132029521;
        }
        AbstractC22354AkF.A1W(c93934aXA05, c479229a, i);
        c93934aXA05.A2T(this.A01);
        C28260DSg.A01(c93934aXA05, this, 23);
        c93934aXA05.A2a(false);
        String strA08 = AbstractC480029j.A08(c479229a, 2132023191);
        int i2 = AbstractC93944aY.A00;
        DBA dba = new DBA(strA08);
        dba.A0C(strA08);
        dba.A0B(this.A01);
        dba.A05 = this.A04;
        DBA.A05(c93934aXA05, dba, this, 80);
        return c93934aXA05.A2N();
    }
}
