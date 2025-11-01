package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.DeuteranopiaColorScheme;
import com.facebook.mig.scheme.schemes.ProtanopiaColorScheme;
import com.facebook.mig.scheme.schemes.TritanopiaColorScheme;

/* renamed from: X.BaI, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24097BaI extends C1H4 {
    public EnumC144606p6 A00;
    public MigColorScheme A01;

    /* JADX WARN: Removed duplicated region for block: B:13:0x0061  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        int i;
        int i2;
        C27464CvY c27464CvYA0T = AbstractC22361AkM.A0T(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        DBB dbbA00 = c27464CvYA0T.A00(c41681s6, this.A01);
        dbbA00.A0M(AbstractC480029j.A08(c479229a, 2132027037));
        String strA08 = AbstractC480029j.A08(c479229a, 2132027039);
        int iOrdinal = this.A00.ordinal();
        if (iOrdinal != 2) {
            i = 2132027035;
            if (iOrdinal != 1) {
                i = 2132027038;
            }
        } else {
            i = 2132027036;
        }
        dbbA00.A0H(DRS.A00(c41681s6, 1), strA08, c41681s6.A0P(i));
        dbbA00.A0B();
        dbbA00.A0M(AbstractC480029j.A08(c479229a, 2132020196));
        String strA082 = AbstractC480029j.A08(c479229a, 2132020193);
        MigColorScheme migColorScheme = this.A01;
        if ((migColorScheme instanceof DeuteranopiaColorScheme) || (migColorScheme instanceof ProtanopiaColorScheme)) {
            i2 = 2132020185;
        } else {
            i2 = 2132020184;
            if (migColorScheme instanceof TritanopiaColorScheme) {
            }
        }
        dbbA00.A0H(DRS.A00(c41681s6, 0), strA082, AbstractC480029j.A08(c479229a, i2));
        dbbA00.A0C(2132020183);
        return dbbA00.A0A();
    }
}
