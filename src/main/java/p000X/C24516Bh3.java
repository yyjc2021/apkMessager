package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.Bh3, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24516Bh3 extends C1H4 {
    public C273418w A00;
    public C26173CVz A01;
    public MigColorScheme A02;
    public ImmutableList A03;
    public boolean A04;

    /* JADX WARN: Removed duplicated region for block: B:25:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002f  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        C29X c29x;
        C24954Bo7 c24954Bo7;
        boolean z;
        int i;
        String strA08;
        C24750yX.A0G(c479229a, 0);
        ImmutableList immutableList = this.A03;
        ArrayList arrayListA1S = AnonymousClass177.A1S(immutableList);
        Iterator<E> it = immutableList.iterator();
        while (it.hasNext()) {
            BVt bVt = (BVt) it.next();
            C58H c58hA05 = C58G.A05(c479229a.A06);
            C24750yX.A0F(bVt);
            Integer num = bVt.A00;
            if (num != C0RG.A0C) {
                z = num != C0RG.A0N;
            }
            int iIntValue = num.intValue();
            if (iIntValue == 2) {
                i = 2132022909;
            } else if (iIntValue == 3) {
                i = 2132022910;
            } else {
                if (iIntValue != 1 && iIntValue != 0) {
                    throw C18N.A16();
                }
                strA08 = bVt.A02;
                C27549CxH c27549CxH = new C27549CxH();
                String str = bVt.A03;
                C24750yX.A0G(str, 0);
                c27549CxH.A06 = str;
                String str2 = bVt.A01;
                C24750yX.A0G(str2, 0);
                c27549CxH.A05 = str2;
                c27549CxH.A07 = !z ? bVt.A04 : null;
                c27549CxH.A04 = strA08;
                MigColorScheme migColorScheme = this.A02;
                C24750yX.A0G(migColorScheme, 0);
                c27549CxH.A03 = migColorScheme;
                String strA082 = AbstractC480029j.A08(c479229a, 2132022904);
                String strA083 = AbstractC480029j.A08(c479229a, 2132022905);
                Boolean boolValueOf = Boolean.valueOf(z);
                c27549CxH.A00 = new BTM(strA082, strA083, boolValueOf, "accept_request_button");
                c27549CxH.A01 = new BTM(AbstractC480029j.A08(c479229a, 2132022906), AbstractC480029j.A08(c479229a, 2132022907), boolValueOf, "delete_request_button");
                c27549CxH.A02 = new DPR(this, bVt);
                c58hA05.A2P(c27549CxH.A00());
                C29Y c29y = C29X.A02;
                AbstractC22360AkL.A1D(c58hA05, AbstractC165627oS.A0Y(null, C0RG.A00, C29974E3p.A00(this, bVt, 28)), C0RG.A01, C22597AoG.A00(this, 21));
                arrayListA1S.add(c58hA05.A2N());
            }
            strA08 = AbstractC480029j.A08(c479229a, i);
            C27549CxH c27549CxH2 = new C27549CxH();
            String str3 = bVt.A03;
            C24750yX.A0G(str3, 0);
            c27549CxH2.A06 = str3;
            String str22 = bVt.A01;
            C24750yX.A0G(str22, 0);
            c27549CxH2.A05 = str22;
            c27549CxH2.A07 = !z ? bVt.A04 : null;
            c27549CxH2.A04 = strA08;
            MigColorScheme migColorScheme2 = this.A02;
            C24750yX.A0G(migColorScheme2, 0);
            c27549CxH2.A03 = migColorScheme2;
            String strA0822 = AbstractC480029j.A08(c479229a, 2132022904);
            String strA0832 = AbstractC480029j.A08(c479229a, 2132022905);
            Boolean boolValueOf2 = Boolean.valueOf(z);
            c27549CxH2.A00 = new BTM(strA0822, strA0832, boolValueOf2, "accept_request_button");
            c27549CxH2.A01 = new BTM(AbstractC480029j.A08(c479229a, 2132022906), AbstractC480029j.A08(c479229a, 2132022907), boolValueOf2, "delete_request_button");
            c27549CxH2.A02 = new DPR(this, bVt);
            c58hA05.A2P(c27549CxH2.A00());
            C29Y c29y2 = C29X.A02;
            AbstractC22360AkL.A1D(c58hA05, AbstractC165627oS.A0Y(null, C0RG.A00, C29974E3p.A00(this, bVt, 28)), C0RG.A01, C22597AoG.A00(this, 21));
            arrayListA1S.add(c58hA05.A2N());
        }
        boolean z2 = this.A04;
        String strA084 = AbstractC480029j.A08(c479229a, 2132022908);
        if (z2) {
            c29x = null;
            c24954Bo7 = new C24954Bo7(this.A02, strA084, AbstractC480029j.A08(c479229a, 2132022911), C22415AlF.A00(this, 43));
        } else {
            c29x = null;
            c24954Bo7 = new C24954Bo7(this.A02, strA084, null, C29411DsC.A00);
        }
        C29Y c29y3 = C29X.A02;
        C29X c29xA0V = AbstractC22360AkL.A0V(c29x, C22597AoG.A00(this, 22));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0O = AbstractC22360AkL.A0O(c24954Bo7, c41681s6);
        ArrayList arrayListA1S2 = AnonymousClass177.A1S(arrayListA1S);
        Iterator it2 = arrayListA1S.iterator();
        while (it2.hasNext()) {
            AbstractC22357AkI.A1J(c2h4A0O, it2);
            AbstractC22352AkD.A1X(arrayListA1S2);
        }
        return C2H5.A0F(c41681s6, c2h4A0O, c29xA0V);
    }
}
