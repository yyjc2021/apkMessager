package p000X;

import android.content.Context;
import com.facebook.account.switcher.storage.DeviceBasedLoginSessionPersister;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.dbllite.data.DblLiteCredentials;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.privacy.acs.falco.FalcoACSProvider;
import java.util.LinkedHashMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.Nm5 */
/* loaded from: classes9.dex */
public final class C49323Nm5 implements C4G0, CallerContextable {
    public static final String __redex_internal_original_name = "DblLiteServiceHandler";
    public Context A00;
    public C37981kX A01;
    public C1UK A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C59362mL A06;
    public InterfaceC12750aj A07;

    @Override // p000X.C4G0
    public OperationResult BQf(C1NL c1nl) {
        C48367N0k c48367N0k;
        String str;
        String str2 = c1nl.A06;
        FbUserSession fbUserSession = c1nl.A01;
        if (str2.equals("get_dbl_nonce")) {
            String strA02 = this.A06.A02();
            C1UK c1uk = this.A02;
            InterfaceC93664a3 interfaceC93664a3A0F = AbstractC44810L6p.A0F(this.A04);
            C46750MOe c46750MOe = new C46750MOe();
            c46750MOe.A00 = strA02;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            String str3 = (String) AbstractC44810L6p.A0c(CallerContext.A09(getClass(), __redex_internal_original_name), interfaceC93664a3A0F, c1uk, c46750MOe);
            C37981kX c37981kX = this.A01;
            InterfaceC12750aj interfaceC12750aj = this.A07;
            boolean z = false;
            DblLiteCredentials dblLiteCredentials = new DblLiteCredentials(((ViewerContext) interfaceC12750aj.get()).mUserId, str3);
            synchronized (c37981kX) {
                C28051Cd c28051CdA0S = C18N.A0S(AbstractC39231n8.A00, dblLiteCredentials.userId);
                try {
                    C48c c48cA0V = C18P.A0V(c37981kX.A04);
                    c48cA0V.CkF(c28051CdA0S, c37981kX.A05.A0T(dblLiteCredentials));
                    c48cA0V.commit();
                } catch (AbstractC79203mA e) {
                    C18N.A0I(c37981kX.A03).softReport("Corrupt DblLiteCredentials Write", "", e);
                }
            }
            String string = c1nl.A00.getString("flow");
            if (AbstractC57752iI.A00(string, "account_switch_login_dbl_opt_in") || AbstractC57752iI.A00(string, "account_switch_dbl_local_auth_opt_in") || AbstractC57752iI.A00(string, "caa_login_dbl_opt_in") || AbstractC57752iI.A00(string, C18M.A00(1413))) {
                c48367N0k = (C48367N0k) this.A03.get();
                str = ((ViewerContext) interfaceC12750aj.get()).mUserId;
                z = true;
            } else if (AbstractC57752iI.A00(string, "login_local_auth_refresh")) {
                c48367N0k = (C48367N0k) this.A03.get();
                str = ((ViewerContext) interfaceC12750aj.get()).mUserId;
            }
            c48367N0k.A00(fbUserSession, str, strA02, string, z);
        } else {
            if (!str2.equals(C18M.A00(181))) {
                throw AbstractC10760Rg.A04("Unhandled operation type: ", str2);
            }
            String string2 = c1nl.A00.getString("account_id");
            String strA022 = this.A06.A02();
            C37981kX c37981kX2 = this.A01;
            DblLiteCredentials dblLiteCredentialsA01 = c37981kX2.A01(string2);
            if (dblLiteCredentialsA01 != null) {
                C1UK c1uk2 = this.A02;
                InterfaceC93664a3 interfaceC93664a3A0F2 = AbstractC44810L6p.A0F(this.A05);
                String str4 = dblLiteCredentialsA01.nonce;
                MS8 ms8 = new MS8();
                ms8.A01 = strA022;
                ms8.A00 = string2;
                ms8.A02 = str4;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c1uk2.A06(CallerContext.A09(getClass(), __redex_internal_original_name), interfaceC93664a3A0F2, ms8);
                synchronized (c37981kX2) {
                    AbstractC93754aD.A1G(C18N.A0Q(c37981kX2.A04), C18N.A0S(AbstractC39231n8.A00, string2));
                    if (((C39511nr) c37981kX2.A01.get()).A00.Ac4(18311940958936107L) || ((DeviceBasedLoginSessionPersister) c37981kX2.A02.get()).A07(string2)) {
                        ((DeviceBasedLoginSessionPersister) c37981kX2.A02.get()).A04(string2);
                        NFx nFx = (NFx) c37981kX2.A00.get();
                        LinkedHashMap linkedHashMapA10 = C18N.A10();
                        linkedHashMapA10.put(FalcoACSProvider.TAG, String.valueOf("DblLiteStorageHandler"));
                        linkedHashMapA10.put("errorMessage", "");
                        NFx.A00(fbUserSession, nFx, C0RG.A04, string2, linkedHashMapA10);
                    }
                }
            }
        }
        return OperationResult.A00;
    }
}
