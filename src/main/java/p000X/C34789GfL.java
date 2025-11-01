package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.RegularImmutableSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.GfL */
/* loaded from: classes7.dex */
public final class C34789GfL implements InterfaceC162087iA {
    public C0M4 A00;
    public C0M4 A01;
    public InterfaceC76673fl A02;

    public static final C34789GfL A00(C45U c45u) {
        C34789GfL c34789GfL = new C34789GfL();
        c34789GfL.A01 = ECF.A0W(null, 16664);
        c34789GfL.A02 = c45u.BBz();
        FbUserSession fbUserSessionA02 = C18O.A0C().A02();
        Integer num = C1C7.A00;
        c34789GfL.A00 = new C29931Lm((InterfaceC76673fl) null, fbUserSessionA02, 98643);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c34789GfL;
    }

    @Override // p000X.InterfaceC162087iA
    public boolean CtB(C51K c51k) throws NumberFormatException {
        ImmutableSet immutableSetA08;
        EnumC36231hP enumC36231hP;
        if (!c51k.A01()) {
            return false;
        }
        FbUserSession fbUserSessionA00 = c51k.A00();
        try {
            C32690FWv c32690FWv = (C32690FWv) this.A00.get();
            String strA0q = AbstractC93754aD.A0q(c32690FWv.A01, c32690FWv.A02);
            EnumC36231hP enumC36231hP2 = EnumC36231hP.A03;
            if (strA0q.length() == 0) {
                immutableSetA08 = RegularImmutableSet.A05;
            } else {
                List listA07 = AbstractC29281Ij.A07(strA0q, '|');
                LinkedHashSet linkedHashSetA1B = AbstractC165607oQ.A1B();
                Iterator it = listA07.iterator();
                while (it.hasNext()) {
                    String strA0h = AnonymousClass001.A0h(it);
                    try {
                        C24750yX.A0F(strA0h);
                        int i = Integer.parseInt(strA0h);
                        EnumC36231hP[] enumC36231hPArr = EnumC36231hP.A00;
                        int length = enumC36231hPArr.length;
                        int i2 = 0;
                        while (true) {
                            if (i2 >= length) {
                                enumC36231hP = EnumC36231hP.A0S;
                                break;
                            }
                            enumC36231hP = enumC36231hPArr[i2];
                            if (enumC36231hP.dbValue == i) {
                                break;
                            }
                            i2++;
                        }
                        if (enumC36231hP != EnumC36231hP.A0S) {
                            linkedHashSetA1B.add(enumC36231hP);
                        }
                    } catch (NumberFormatException e) {
                        AbstractC19000nL.A04("ContactScoreType", AbstractC10760Rg.A0Z("Failed to parse contact score type: ", strA0h), e);
                    }
                }
                immutableSetA08 = ImmutableSet.A08(linkedHashSetA1B);
            }
            C24750yX.A0C(immutableSetA08);
            if (immutableSetA08.isEmpty()) {
                return true;
            }
            ((C35981gx) this.A01.get()).A02(fbUserSessionA00, immutableSetA08);
            return true;
        } catch (Exception e2) {
            AbstractC19000nL.A05("RankingScoreSyncRetryWorker", e2, "Failed to refetch ranking scores");
            return false;
        }
    }
}
