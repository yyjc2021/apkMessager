package p000X;

import android.content.ClipData;
import android.content.ClipboardManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.rtc.plugins.threadviewbutton.voip.implementation.VoipButtonImplementation;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes7.dex */
public final class HKA extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f2089$t;
    public final Object A00;
    public final Object A01;
    public final String A02;
    public final String A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public HKA(Object obj, Object obj2, String str, String str2, int i) {
        super(1);
        this.f2089$t = i;
        this.A01 = obj;
        this.A00 = obj2;
        this.A02 = str;
        this.A03 = str2;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.f2089$t) {
            case 0:
                ThreadKey threadKey = (ThreadKey) obj;
                C24750yX.A0G(threadKey, 0);
                C40829JUg c40829JUg = (C40829JUg) this.A01;
                C273418w.A0E(c40829JUg.A07).execute(new HFB((FbUserSession) this.A00, threadKey, c40829JUg, (C1289265n) AbstractC165627oS.A12(c40829JUg.A01, 68269), this.A02, this.A03));
                c40829JUg.A0E = false;
                break;
            case 1:
                VoipButtonImplementation voipButtonImplementation = (VoipButtonImplementation) this.A01;
                String str = this.A02;
                String str2 = this.A03;
                C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "call_confirm_call_button_click");
                if (c62112rgA0A.isSampled()) {
                    try {
                        AbstractC93744aC.A1A(c62112rgA0A, Long.parseLong(str));
                        c62112rgA0A.A6X("user_id", C18O.A0c(str2));
                        c62112rgA0A.Beo();
                    } catch (NumberFormatException e) {
                        C18960nH.A0N(AbstractC165597oP.A00(397), AbstractC165597oP.A00(203), str, str2, e.getMessage());
                    }
                }
                VoipButtonImplementation.A00((FbUserSession) this.A00, voipButtonImplementation);
                break;
            case 2:
                C273418w c273418wA0X = AbstractC93734aB.A0X();
                AbstractC33017Fhv.A00(FNl.T2, EnumC32516FNs.MSGR_SEARCH_INTEGRITY_SEE_RESULTS_CLICK, c273418wA0X, this.A02, this.A03);
                C33894Fxj c33894Fxj = (C33894Fxj) this.A01;
                if (c33894Fxj != null) {
                    C30230EEb.A01(null, c33894Fxj.A00, null, true);
                    break;
                }
                break;
            case 3:
                InterfaceC881248q interfaceC881248q = (InterfaceC881248q) this.A00;
                String str3 = this.A02;
                String str4 = this.A03;
                Object systemService = AbstractC480329m.A00(interfaceC881248q).getSystemService("clipboard");
                C24750yX.A0K(systemService, AnonymousClass000.A00(3));
                C1CI c1ciA0N = AbstractC165627oS.A0N();
                ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText(str3, str4));
                c1ciA0N.A06(new HDM(interfaceC881248q, str3));
                return AnonymousClass001.A0K();
            case 4:
                InterfaceC22262Aii interfaceC22262Aii = (InterfaceC22262Aii) obj;
                C24750yX.A0G(interfaceC22262Aii, 0);
                String str5 = this.A02;
                interfaceC22262Aii.C3W((EnumC52206Pfv) this.A00, (EnumC51000OiK) this.A01, str5, this.A03);
                break;
            default:
                C41626Jkh c41626Jkh = (C41626Jkh) obj;
                C24750yX.A0G(c41626Jkh, 0);
                c41626Jkh.A03 = this.A03;
                c41626Jkh.A00 = (EnumC39807IvE) this.A01;
                c41626Jkh.A02 = this.A02;
                c41626Jkh.A06 = (Function0) this.A00;
                break;
        }
        return C0Es.A00;
    }
}
