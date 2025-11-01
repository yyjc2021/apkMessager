package p000X;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbpay.w3c.api.FbW3CGraphApi;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.threadview.model.botresponse.PSIQueryPlan;
import com.fbpay.w3c.security.SecurityProviderEphemeral;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* renamed from: X.AZh */
/* loaded from: classes5.dex */
public final class C21746AZh extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f844$t;
    public final Object A00;
    public final Object A01;
    public final String A02;
    public final String A03;
    public final String A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21746AZh(Object obj, Object obj2, String str, String str2, String str3, int i) {
        super(1);
        this.f844$t = i;
        this.A01 = obj;
        this.A00 = obj2;
        this.A03 = str;
        this.A02 = str2;
        this.A04 = str3;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        String string;
        Object obj2;
        String str;
        String str2;
        String strA00;
        switch (this.f844$t) {
            case 0:
                return SecurityProviderEphemeral.A03.A00(new OP4((FbUserSession) this.A00, (FbW3CGraphApi) this.A01, this.A03, this.A02, (String) obj, this.A04), false);
            case 1:
                C41681s6 c41681s6 = (C41681s6) obj;
                C24750yX.A0G(c41681s6, 0);
                ThreadKey threadKey = (ThreadKey) this.A01;
                InterfaceC164647mX interfaceC164647mX = ((C131016Ek) ((InterfaceC21908AcS) this.A00)).A00;
                String str3 = ((AbstractC187088rA) interfaceC164647mX).A05.A06;
                C24750yX.A0C(str3);
                String str4 = this.A02;
                String str5 = this.A04;
                String str6 = this.A03;
                A0Z a0z = (A0Z) AbstractC272018e.A05(69311);
                C18O.A1L(threadKey, 0, str5);
                A0Z.A00(threadKey, a0z, "copy", str3, str4, "message_action_shortcuts", str5, str6, 2L);
                if (interfaceC164647mX instanceof C5W2) {
                    string = ((C5W2) interfaceC164647mX).A03;
                } else if (interfaceC164647mX instanceof C113955Wf) {
                    C113955Wf c113955Wf = (C113955Wf) interfaceC164647mX;
                    string = C83s.A00(c113955Wf);
                    if (string == null) {
                        string = c113955Wf.A0C;
                    }
                } else {
                    C186288pk c186288pkA0U = AbstractC165607oQ.A0U(interfaceC164647mX, C1298569k.A00);
                    string = (c186288pkA0U == null || (obj2 = c186288pkA0U.A00) == null) ? null : obj2.toString();
                }
                Context context = c41681s6.A0C;
                Object systemService = context.getApplicationContext().getSystemService("clipboard");
                C24750yX.A0K(systemService, AnonymousClass000.A00(3));
                ClipboardManager clipboardManager = (ClipboardManager) systemService;
                if (string == null) {
                    string = "";
                }
                clipboardManager.setPrimaryClip(ClipData.newPlainText("message_content", string));
                AbstractC165617oR.A1T((C133746Pz) C28231Dh.A01(context, 49494), 2132020959);
                break;
            default:
                C46863MTn c46863MTn = (C46863MTn) obj;
                C24750yX.A0G(c46863MTn, 0);
                C42702KHu c42702KHu = (C42702KHu) this.A01;
                C141616ju c141616ju = (C141616ju) C273418w.A0D(c42702KHu.A03);
                String str7 = this.A03;
                C24750yX.A0G(str7, 0);
                C273418w.A0C(C141616ju.A01(c141616ju).A05).markerPoint(544418043, C141616ju.A00(c141616ju, str7, null, null), "query_relevant_messages_end");
                Map map = c46863MTn.A03;
                if (map == null) {
                    map = null;
                }
                if (map != null && !map.isEmpty()) {
                    C273418w.A0G(c42702KHu.A02);
                    if (C18N.A1X(C1CO.A0B(c42702KHu.A01, 0), 36325665161239239L) && map != null) {
                        C6CP c6cp = (C6CP) C273418w.A0D(c42702KHu.A04);
                        String str8 = this.A02;
                        BTO bto = new BTO(this.A04, ((PSIQueryPlan) this.A00).A0A, map);
                        Map map2 = c6cp.A00;
                        map2.put(str8, bto);
                        c6cp.A03.D60(C05A.A0A(map2));
                        break;
                    } else {
                        str = this.A04;
                        str2 = this.A02;
                        strA00 = ((PSIQueryPlan) this.A00).A0A;
                    }
                } else {
                    str = this.A04;
                    str2 = this.A02;
                    strA00 = MaG.A00(C0RG.A0C);
                }
                C42702KHu.A02(c42702KHu, str, null, str, str2, null, strA00, map);
                break;
        }
        return C0Es.A00;
    }
}
