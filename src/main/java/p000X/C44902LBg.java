package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.xapp.messaging.threadview.loader.mailbox.adapter.metadata.faqautocompletenessmustache.QuickReplyAnswerObject;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.LBg, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C44902LBg implements C68G {
    public final FbUserSession A00;
    public final C273418w A01;
    public final InterfaceC21907AcR A02 = LCS.A00;

    public C44902LBg(FbUserSession fbUserSession) {
        this.A00 = fbUserSession;
        this.A01 = AbstractC29061Hl.A02(fbUserSession, 131996);
    }

    @Override // p000X.C68G
    public InterfaceC21907AcR Auz() {
        return this.A02;
    }

    @Override // p000X.C68G
    public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) throws NumberFormatException {
        String strBIV;
        int i2;
        String strBIV2;
        C24750yX.A0G(interfaceC165077nI, 1);
        if (i >= interfaceC165077nI.getCount() - 8 && !interfaceC165077nI.BV5(i) && i > 0) {
            long j = Long.parseLong(((FbUserSessionImpl) this.A00).A02);
            long jBCz = interfaceC165077nI.BCz(i);
            long jBCz2 = interfaceC165077nI.BCz(i - 1);
            if (jBCz == j && jBCz != jBCz2 && (strBIV = interfaceC165077nI.BIV(i)) != null && (strBIV2 = interfaceC165077nI.BIV(i - 1)) != null) {
                C0M4 c0m4 = this.A01.A00;
                C47988Mrd c47988Mrd = (C47988Mrd) c0m4.get();
                Integer num = C0RG.A00;
                C24750yX.A0G(num, 0);
                Set setKeySet = c47988Mrd.A00.keySet();
                C24750yX.A0C(setKeySet);
                Iterator it = AbstractC12100Xa.A0m(setKeySet).iterator();
                while (it.hasNext()) {
                    String strA0h = AnonymousClass001.A0h(it);
                    C47988Mrd c47988Mrd2 = (C47988Mrd) c0m4.get();
                    C24750yX.A0G(strA0h, 0);
                    Object obj = c47988Mrd2.A00.get(strA0h);
                    Locale locale = Locale.ROOT;
                    if (AbstractC18130li.A0V(AbstractC93734aB.A1B(locale, strBIV2), AbstractC93734aB.A1B(locale, strA0h), false) && C24750yX.areEqual(obj, "")) {
                        LrB lrB = new LrB();
                        lrB.A02 = strA0h;
                        lrB.A01 = strBIV;
                        lrB.A03 = false;
                        lrB.A00 = num;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return lrB;
                    }
                }
                if (interfaceC165077nI instanceof C112385Of) {
                    C112385Of c112385Of = (C112385Of) interfaceC165077nI;
                    c112385Of.BIV(i2);
                    String string = c112385Of.mResultSet.getString(i2, 112);
                    if (string != null) {
                        try {
                            C50382OPs c50382OPs = C50382OPs.A00;
                            C5I5 c5i5 = C5I4.A03;
                            C5IA.A00(c50382OPs, c5i5).A00(string, C50248OIk.A00);
                            String string2 = c112385Of.mResultSet.getString(i, 112);
                            if (string2 != null) {
                                try {
                                    if (((QuickReplyAnswerObject) C5IA.A00(C50381OPr.A00, c5i5).A00(string2, C50247OIj.A00)).A00.length() > 0) {
                                        return null;
                                    }
                                } catch (C79363mS unused) {
                                }
                            }
                            LrB lrB2 = new LrB();
                            lrB2.A02 = strBIV2;
                            lrB2.A01 = strBIV;
                            lrB2.A03 = true;
                            lrB2.A00 = num;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            return lrB2;
                        } catch (C79363mS unused2) {
                        }
                    }
                }
            }
        }
        return null;
    }

    @Override // p000X.C68G
    public Integer BAX() {
        return null;
    }
}
