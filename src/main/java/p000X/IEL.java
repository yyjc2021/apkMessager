package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import fxcache.model.FxCalAccountLinkageInfo;
import java.io.IOException;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public abstract class IEL extends AbstractC878046y {
    public static final C39710Itf A00(Object obj) {
        FxCalAccountLinkageInfo fxCalAccountLinkageInfoA00;
        FbUserSession fbUserSessionA0A = AbstractC93764aE.A0A(obj);
        C39710Itf c39710Itf = new C39710Itf();
        c39710Itf.A00 = fbUserSessionA0A;
        c39710Itf.A0A = fbUserSessionA0A;
        c39710Itf.A0D = "fx_fb_linkage_cache";
        c39710Itf.A0E = "fx_fb_switcher_linkage_cache";
        c39710Itf.A04 = C273318u.A00(99086);
        c39710Itf.A09 = AbstractC165607oQ.A0L();
        c39710Itf.A05 = AbstractC29061Hl.A02(fbUserSessionA0A, 99087);
        c39710Itf.A07 = AbstractC93754aD.A0Q(98840);
        c39710Itf.A08 = C273318u.A00(147630);
        c39710Itf.A02 = C273318u.A00(115627);
        C273418w c273418wA00 = C273318u.A00(98848);
        c39710Itf.A06 = c273418wA00;
        c39710Itf.A03 = C273518x.A00(16437);
        C273418w.A0G(c273418wA00);
        C18P.A0v();
        c39710Itf.A0B = (AbstractC90454Kb) (C18N.A1X(C1CO.A03(), 72342827111097527L) ? new C81533qR() : C273418w.A0D(C273318u.A00(67718)));
        c39710Itf.A01 = C273318u.A00(68663);
        C273418w.A0G(c39710Itf.A06);
        try {
            if (C41568Jjk.A00()) {
                fxCalAccountLinkageInfoA00 = AbstractC48469N6j.A00(AbstractC99654l4.A00(c39710Itf.A0A, c39710Itf.A0D, ""));
                if (fxCalAccountLinkageInfoA00 == null) {
                    C47R[] c47rArr = FxCalAccountLinkageInfo.A03;
                    fxCalAccountLinkageInfoA00 = FxCalAccountLinkageInfo.Companion.A00();
                }
            } else {
                C40715JPi c40715JPi = (C40715JPi) C273418w.A0D(c39710Itf.A04);
                FbUserSession fbUserSession = c39710Itf.A00;
                C24750yX.A0G(fbUserSession, 0);
                FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSession;
                String str = "";
                if (!fbUserSessionImpl.A04) {
                    String strBGH = C273418w.A0B(c40715JPi.A00).BGH(C18O.A0K(C41569Jjl.A00(c40715JPi), fbUserSessionImpl.A00));
                    if (strBGH != null) {
                        str = strBGH;
                    }
                }
                fxCalAccountLinkageInfoA00 = AbstractC48469N6j.A00(str);
                if (fxCalAccountLinkageInfoA00 == null) {
                    C47R[] c47rArr2 = FxCalAccountLinkageInfo.A03;
                    fxCalAccountLinkageInfoA00 = FxCalAccountLinkageInfo.Companion.A00();
                }
            }
        } catch (IOException unused) {
            C47R[] c47rArr3 = FxCalAccountLinkageInfo.A03;
            fxCalAccountLinkageInfoA00 = FxCalAccountLinkageInfo.Companion.A00();
        }
        c39710Itf.A0C = fxCalAccountLinkageInfoA00;
        c39710Itf.A0F = c39710Itf.A0N();
        c39710Itf.A0A();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c39710Itf;
    }
}
