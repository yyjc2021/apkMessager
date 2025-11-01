package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.proxygen.TraceFieldType;

/* loaded from: classes8.dex */
public final class JXO {
    public AbstractC90794Lp A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public C0M4 A07;
    public C0M4 A08;
    public C0M4 A09;
    public InterfaceC76673fl A0A;
    public C84883x4 A0B;
    public J7H A0C;

    public static C85303yD A00(FbUserSession fbUserSession, JXO jxo, Boolean bool, Boolean bool2, String str, String str2, String str3, boolean z) {
        String strBGI = C18N.A0Q(jxo.A03).BGI(C18N.A0T(((C28991He) AbstractC272018e.A09(jxo.A0A, 69206)).A0L), XplatRemoteAsset.UNKNOWN);
        C64352vo c64352voA00 = C64352vo.A00(136);
        c64352voA00.A0B("is_in_free_mode", bool.booleanValue());
        c64352voA00.A02(jxo.A0B.A00(), "nt_context");
        c64352voA00.A08("encrypted_subno", str);
        c64352voA00.A08("entry_point", str2);
        c64352voA00.A08(TraceFieldType.NetworkType, AbstractC36438HSt.A0v(jxo.A08));
        c64352voA00.A08("zbd_state", strBGI);
        c64352voA00.A0B("is_hping_done", bool2.booleanValue());
        c64352voA00.A08("promo", str3);
        c64352voA00.A0B("notification_acked", z);
        C0M4 c0m4 = jxo.A09;
        if (AbstractC36435HSq.A13(c0m4).A0I()) {
            c64352voA00.A09(AbstractC93724aA.A00(1017), AbstractC36438HSt.A0L(c0m4));
        }
        C84793wt c84793wtA0e = AbstractC36438HSt.A0e(c64352voA00);
        c84793wtA0e.A0F(false);
        jxo.A05.get();
        return AbstractC36439HSu.A0O(fbUserSession, c84793wtA0e).A03(c84793wtA0e);
    }

    public void A01(Context context, FbUserSession fbUserSession, InterfaceC44477KxJ interfaceC44477KxJ, String str, String str2, boolean z) {
        C57261Sjt c57261SjtA09 = AbstractC36435HSq.A13(this.A09).A09(fbUserSession, "upsell_carrier_page");
        if (c57261SjtA09 == null) {
            C0M4 c0m4 = this.A07;
            if (AbstractC93734aB.A0t(c0m4).A05(C18M.A00(88)) && AbstractC93734aB.A0t(c0m4).A05(C18M.A00(74)) && C18N.A1X(C1CO.A09(this.A04), 36320854795109266L)) {
                C0NH c0nhA0I = C18N.A0I(this.A02);
                C5ER c5er = new C5ER(context);
                DialogC39079Ifq dialogC39079Ifq = new DialogC39079Ifq(c5er, DialogC37024HhJ.A00(c5er, 0));
                dialogC39079Ifq.A02 = AbstractC93734aB.A1C(null);
                dialogC39079Ifq.A01 = null;
                dialogC39079Ifq.A00 = c0nhA0I;
                dialogC39079Ifq.setCancelable(false);
                dialogC39079Ifq.show();
                ((TG1) this.A06.get()).A00(fbUserSession, new KIW(context, fbUserSession, dialogC39079Ifq, interfaceC44477KxJ, this, str, str2, z), "carrier_page_client_on_demand");
                return;
            }
        }
        String str3 = c57261SjtA09 != null ? c57261SjtA09.A02 : "";
        C1E6.A0C(this.A01, new C49932O4r(5, context, fbUserSession, this, interfaceC44477KxJ, z), A00(fbUserSession, this, Boolean.valueOf(this.A00.A0R()), C18N.A0g(), str3 != null ? str3 : "", str, str2, z));
        interfaceC44477KxJ.CCU();
    }
}
