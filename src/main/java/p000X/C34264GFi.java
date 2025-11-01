package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.search.constants.ClientDataSourceIdentifier;
import com.facebook.messaging.search.repository.local.threadpk.SearchThreadPkRepository;
import com.google.common.collect.ImmutableList;
import java.lang.ref.WeakReference;
import redex.C$StoreFenceHelper;

/* renamed from: X.GFi */
/* loaded from: classes7.dex */
public final class C34264GFi {
    public static C35325Gq7 A00(Context context, FbUserSession fbUserSession, C2B8 c2b8, GK7 gk7) {
        C35326Gq8 c35326Gq8;
        C35325Gq7 c35325Gq7 = new C35325Gq7();
        c35325Gq7.A05 = C271818c.A00(66086);
        c35325Gq7.A04 = C271818c.A00(16431);
        c35325Gq7.A08 = C271818c.A00(16940);
        c35325Gq7.A02 = C271918d.A00(99214);
        c35325Gq7.A0D = new C30239EEm();
        c35325Gq7.A0F = "";
        c35325Gq7.A0I = ImmutableList.m410of();
        c35325Gq7.A0C = gk7;
        c35325Gq7.A0B = c2b8;
        ClientDataSourceIdentifier clientDataSourceIdentifierA00 = AbstractC33303FnJ.A00(gk7);
        c35325Gq7.A0A = clientDataSourceIdentifierA00;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ServerBlendedSearchItemDataSource(");
        sbA0k.append(gk7);
        c35325Gq7.A0H = AnonymousClass001.A0g(sbA0k, ')');
        c35325Gq7.A06 = AbstractC93734aB.A0L(fbUserSession, 99219);
        c35325Gq7.A09 = (G9E) C1C7.A02(context, fbUserSession, 99198);
        c35325Gq7.A07 = new C29931Lm(context, fbUserSession, 49281);
        C29931Lm c29931Lm = new C29931Lm(context, fbUserSession, 99238);
        c35325Gq7.A03 = c29931Lm;
        ((C30237EEj) c29931Lm.get()).A0C(context);
        c35325Gq7.A01 = fbUserSession;
        C0M4 c0m4 = c35325Gq7.A05;
        c0m4.get();
        if (C18N.A1X(C1CO.A05(c35325Gq7.A01), 72342084081688783L) || C18N.A1X(C1CO.A04(c0m4), 72342084082606299L) || C18N.A1X(C1CO.A04(c0m4), 72342084082737372L) || C18N.A1X(C1CO.A04(c0m4), 72342084082802909L)) {
            AbstractC272018e.A05(99227);
            WeakReference weakReferenceA1C = AbstractC93734aB.A1C(c35325Gq7);
            c35326Gq8 = new C35326Gq8();
            c35326Gq8.A00 = fbUserSession;
            c35326Gq8.A06 = clientDataSourceIdentifierA00;
            c35326Gq8.A0D = weakReferenceA1C;
            c35326Gq8.A03 = C273518x.A00(66086);
            c35326Gq8.A07 = new C30239EEm();
            c35326Gq8.A01 = C273518x.A00(65825);
            c35326Gq8.A04 = C273518x.A00(99230);
            c35326Gq8.A02 = AbstractC29061Hl.A02(fbUserSession, 99219);
            c35326Gq8.A05 = (G9E) C1C7.A05(fbUserSession, 99198);
            StringBuilder sbA0n = AnonymousClass001.A0n("ServerBlendedSearchItemDataSource(");
            sbA0n.append(gk7);
            c35326Gq8.A0C = AnonymousClass001.A0g(sbA0n, ')');
            c35326Gq8.A0E = true;
            G5z g5z = (G5z) C1C7.A02(context, fbUserSession, 99226);
            c35326Gq8.A09 = g5z;
            AbstractC272018e.A05(99231);
            FbUserSession fbUserSession2 = g5z.A00;
            C24750yX.A0G(fbUserSession2, 2);
            C32787Fbn c32787Fbn = new C32787Fbn();
            c32787Fbn.A00 = context;
            c32787Fbn.A01 = fbUserSession2;
            AbstractC272018e.A05(99228);
            GPf gPf = new GPf();
            gPf.A00 = fbUserSession2;
            String strA00 = AbstractC33301FnH.A00(EnumC32535FOl.A04._loggingName);
            if (strA00 == null) {
                strA00 = "";
            }
            gPf.A03 = new ELV(strA00);
            gPf.A01 = C273318u.A00(99229);
            gPf.A02 = C273518x.A00(66086);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c32787Fbn.A05 = gPf;
            c32787Fbn.A02 = ECF.A0X();
            c32787Fbn.A03 = C273518x.A00(16408);
            c32787Fbn.A04 = C273518x.A00(66086);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            g5z.A04 = c32787Fbn;
            if (C18N.A1X(AbstractC165617oR.A0Q(g5z.A03), 72342084082540762L)) {
                g5z.A07 = AbstractC43031uk.A02(C0RG.A0N);
            }
            g5z.A05 = c35326Gq8;
            C32949Ffp c32949Ffp = (C32949Ffp) C1C7.A02(context, fbUserSession, 99225);
            c35326Gq8.A08 = c32949Ffp;
            c32949Ffp.A00 = context;
            c32949Ffp.A03 = (C41331rM) AbstractC272018e.A05(68036);
            c32949Ffp.A04 = c35326Gq8;
            if (C18N.A1X(AbstractC165617oR.A0Q(c35326Gq8.A03), 72342084082868446L)) {
                c35326Gq8.A0A = (SearchThreadPkRepository) C1C7.A05(fbUserSession, 99464);
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        } else {
            c35326Gq8 = null;
        }
        c35325Gq7.A0E = c35326Gq8;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c35325Gq7;
    }
}
