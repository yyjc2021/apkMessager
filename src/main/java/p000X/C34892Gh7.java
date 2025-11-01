package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.secure.strictmodedi.StrictModeDI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.apache.http.message.BasicNameValuePair;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gh7 */
/* loaded from: classes7.dex */
public final class C34892Gh7 implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "GetUnseenCountsMethod";
    public FbUserSession A00;
    public C30851Pw A01;
    public C54492bp A02;
    public InterfaceC12750aj A03;

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        Long lValueOf;
        List<FWQ> list = (List) obj;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new BasicNameValuePair("format", "json"));
        arrayListA0t.add(new BasicNameValuePair("device_id", this.A01.A03()));
        C38941mF c38941mF = C38941mF.A00;
        C77173i9 c77173i9 = new C77173i9(c38941mF);
        if (list == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        for (FWQ fwq : list) {
            C2L6 c2l6A0w = AbstractC93734aB.A0w(c38941mF);
            String str = null;
            c2l6A0w.A0r("uid", fwq != null ? fwq.A02 : null);
            if (fwq != null) {
                long j = fwq.A00;
                lValueOf = j != 0 ? Long.valueOf(j) : null;
                str = fwq.A01;
                c2l6A0w.A0r("session_token", str);
                c77173i9.A0h(c2l6A0w);
            }
            c2l6A0w.A0k(lValueOf, AbstractC50862Ofx.A00(17));
            if (fwq != null) {
                str = fwq.A01;
            }
            c2l6A0w.A0r("session_token", str);
            c77173i9.A0h(c2l6A0w);
        }
        arrayListA0t.add(new BasicNameValuePair("accounts", c77173i9.toString()));
        FbUserSession fbUserSession = this.A00;
        ViewerContext viewerContextA02 = C1CL.A02(fbUserSession);
        if (viewerContextA02.mIsPageContext) {
            viewerContextA02 = (ViewerContext) this.A03.get();
        }
        C864640t c864640t = new C864640t();
        ECF.A1P(c864640t, C18M.A00(2148));
        if (viewerContextA02 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        ECH.A1H(c864640t, StringFormatUtil.formatStrLocaleSafe("%s/messenger_accounts", viewerContextA02.mUserId), arrayListA0t);
        c864640t.A04(this.A02.A00(fbUserSession));
        return c864640t.A01();
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        C24750yX.A0G(c867842a, 1);
        c867842a.A03();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        AbstractC38141kx abstractC38141kxA01 = c867842a.A01();
        C24750yX.A0C(abstractC38141kxA01);
        Iterator it = abstractC38141kxA01.A0G("accounts").iterator();
        C24750yX.A0C(it);
        AbstractC38141kx abstractC38141kxA0G = abstractC38141kxA01.A0G("total_profile_badge_count_since_last_seen");
        while (it.hasNext()) {
            AbstractC38141kx abstractC38141kx = (AbstractC38141kx) it.next();
            String strA0J = C0FA.A0J(abstractC38141kx.A0G("uid"), null);
            if (strA0J == null) {
                strA0J = StrictModeDI.empty;
            }
            boolean zA0L = C0FA.A0L(abstractC38141kx.A0G("is_token_valid"), false);
            int iA02 = C0FA.A02(abstractC38141kx.A0G("badge_count"), 0);
            String strA0q = AbstractC93744aC.A0q(abstractC38141kx, AbstractC93724aA.A00(425), null);
            long jA08 = AbstractC93754aD.A08(abstractC38141kx, AbstractC50862Ofx.A00(17));
            int iA022 = C0FA.A02(abstractC38141kx.A0G("badge_count_since_last_update_time"), 0);
            C32771FbI c32771FbI = new C32771FbI();
            c32771FbI.A04 = strA0J;
            c32771FbI.A05 = zA0L;
            c32771FbI.A00 = iA02;
            c32771FbI.A03 = strA0q;
            c32771FbI.A02 = jA08;
            c32771FbI.A01 = iA022;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0t.add(c32771FbI);
        }
        int iA09 = abstractC38141kxA0G.A09(0);
        FU8 fu8 = new FU8();
        fu8.A00 = iA09;
        fu8.A01 = arrayListA0t;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return fu8;
    }
}
