package p000X;

import android.content.Context;
import android.text.Layout;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.encryptedbackups.onetimecode.generateflow.EbOneTimeCodeGenerateFlowViewData;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.CyZ */
/* loaded from: classes6.dex */
public final class C27611CyZ {
    public DialogInterfaceC37358Hog A00;
    public DialogInterfaceC37358Hog A01;
    public C26857Ckh A02;
    public EbOneTimeCodeGenerateFlowViewData A03;
    public final Context A04;
    public final C273418w A05;
    public final C273418w A06;
    public final LithoView A07;
    public final FbUserSession A08;

    public C27611CyZ(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(fbUserSession, 2);
        this.A04 = context;
        this.A08 = fbUserSession;
        this.A05 = AbstractC22354AkF.A0U(context);
        this.A06 = C273318u.A01(context, 68401);
        C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(this.A04);
        this.A07 = LithoView.A03(C26D.A00(c41681s6A0L).A00, c41681s6A0L);
    }

    public final C26T A00(CharSequence charSequence, String str, boolean z) {
        C22877At9 c22877At9A2N;
        C2H9 c2h9A2N;
        C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(this.A04);
        C2H9 c2h9A2N2 = null;
        if (z) {
            C22876At8 c22876At8A05 = C22877At9.A05(c41681s6A0L);
            c22876At8A05.A2Q(AbstractC165627oS.A0o(this.A05));
            c22877At9A2N = c22876At8A05.A2N();
        } else {
            c22877At9A2N = null;
        }
        if (charSequence.length() == 0) {
            c2h9A2N = null;
        } else {
            C2HE c2heA05 = C2H9.A05(c41681s6A0L, 0);
            c2heA05.A0K();
            AbstractC22358AkJ.A1R(c2heA05, charSequence);
            c2heA05.A2p(AbstractC165627oS.A0o(this.A05));
            c2heA05.A2O(Layout.Alignment.ALIGN_NORMAL);
            AbstractC165617oR.A1H(c2heA05, EnumC45451zD.A06);
            c2h9A2N = c2heA05.A2N();
        }
        if (str != null && str.length() > 0) {
            C2HE c2heA052 = C2H9.A05(c41681s6A0L, 0);
            c2heA052.A0K();
            char[] charArray = str.toCharArray();
            C24750yX.A0C(charArray);
            StringBuilder sbA0k = AnonymousClass001.A0k();
            int length = charArray.length;
            if (length == 6) {
                int i = 0;
                do {
                    sbA0k.append(charArray[i]);
                    if (i == 5) {
                        break;
                    }
                    sbA0k.append(" ");
                    if (i == 2) {
                        sbA0k.append(" ");
                    }
                    i++;
                } while (i < length);
            } else {
                sbA0k.append(str);
            }
            AbstractC22356AkH.A1P(c2heA052, C24750yX.A03(sbA0k));
            c2heA052.A2U();
            c2heA052.A2p(AbstractC165627oS.A0o(this.A05));
            c2heA052.A2Q();
            AbstractC93744aC.A1E(c2heA052, EnumC45451zD.A06);
            c2h9A2N2 = c2heA052.A2N();
        }
        C26u c26uA00 = C26D.A00(c41681s6A0L);
        AbstractC165617oR.A1C(c26uA00, EnumC45451zD.A03);
        AbstractC93744aC.A1D(c26uA00, EnumC45451zD.A05);
        c26uA00.A2P(c22877At9A2N);
        c26uA00.A2P(c2h9A2N);
        return AbstractC165607oQ.A0X(c26uA00, c2h9A2N2);
    }

    public final void A01(LifecycleOwner lifecycleOwner, C26857Ckh c26857Ckh, CJU cju) {
        this.A02 = c26857Ckh;
        Context context = this.A04;
        C273318u.A05(context, 164079);
        FbUserSession fbUserSession = this.A08;
        EbOneTimeCodeGenerateFlowViewData ebOneTimeCodeGenerateFlowViewData = new EbOneTimeCodeGenerateFlowViewData();
        ebOneTimeCodeGenerateFlowViewData.A00 = context;
        ebOneTimeCodeGenerateFlowViewData.A01 = fbUserSession;
        ebOneTimeCodeGenerateFlowViewData.A06 = AbstractC22354AkF.A0E();
        ebOneTimeCodeGenerateFlowViewData.A07 = AbstractC22354AkF.A0F();
        ebOneTimeCodeGenerateFlowViewData.A09 = AbstractC29061Hl.A00(context, fbUserSession, 82245);
        ebOneTimeCodeGenerateFlowViewData.A05 = C273318u.A01(context, 147782);
        ebOneTimeCodeGenerateFlowViewData.A0B = AnonymousClass016.A01(C22452Als.A00(ebOneTimeCodeGenerateFlowViewData, 15));
        ebOneTimeCodeGenerateFlowViewData.A08 = AbstractC22354AkF.A0B();
        ebOneTimeCodeGenerateFlowViewData.A03 = AbstractC22352AkD.A0D(C3J.A00);
        ebOneTimeCodeGenerateFlowViewData.A02 = AbstractC22352AkD.A0D(false);
        ebOneTimeCodeGenerateFlowViewData.A0A = AbstractC22354AkF.A0M();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A03 = ebOneTimeCodeGenerateFlowViewData;
        C0M4 c0m4 = this.A06.A00;
        c0m4.get();
        C0M4 c0m42 = this.A05.A00;
        MigColorScheme migColorSchemeA0i = AbstractC22354AkF.A0i(c0m42);
        C24750yX.A0I(context, migColorSchemeA0i);
        C23061AwO c23061AwO = new C23061AwO(context, migColorSchemeA0i);
        c23061AwO.A0M(2132023116);
        c23061AwO.A05(2132023115);
        DDF.A04(c23061AwO, this, 76, 2132023113);
        DDF.A00(c23061AwO, ((C0DK) C29966E3h.A00(this, 44).invoke(AbstractC165637oT.A0H(context))).A00(), this, 77);
        c23061AwO.A0K(false);
        this.A01 = c23061AwO.A0L();
        c0m4.get();
        MigColorScheme migColorSchemeA0i2 = AbstractC22354AkF.A0i(c0m42);
        C24750yX.A0I(context, migColorSchemeA0i2);
        C23061AwO c23061AwO2 = new C23061AwO(context, migColorSchemeA0i2);
        c23061AwO2.A0M(2132023112);
        DDF.A04(c23061AwO2, this, 78, 2132023192);
        c23061AwO2.A0I(this.A07);
        c23061AwO2.A0K(false);
        this.A00 = c23061AwO2.A0L();
        EbOneTimeCodeGenerateFlowViewData ebOneTimeCodeGenerateFlowViewData2 = this.A03;
        if (ebOneTimeCodeGenerateFlowViewData2 != null) {
            DGL.A00(lifecycleOwner, ebOneTimeCodeGenerateFlowViewData2.A03, C29966E3h.A00(this, 45), 70);
            EbOneTimeCodeGenerateFlowViewData ebOneTimeCodeGenerateFlowViewData3 = this.A03;
            if (ebOneTimeCodeGenerateFlowViewData3 != null) {
                DGL.A00(lifecycleOwner, ebOneTimeCodeGenerateFlowViewData3.A02, C29966E3h.A00(this, 46), 70);
                EbOneTimeCodeGenerateFlowViewData ebOneTimeCodeGenerateFlowViewData4 = this.A03;
                if (ebOneTimeCodeGenerateFlowViewData4 != null) {
                    ebOneTimeCodeGenerateFlowViewData4.A04 = AbstractC26233CZq.A00(new C29970E3l(35, null, ebOneTimeCodeGenerateFlowViewData4));
                    C22458Aly.A03(cju, ebOneTimeCodeGenerateFlowViewData4, AbstractC93754aD.A10(), 11);
                    return;
                }
            }
        }
        C24750yX.A0O("viewData");
        throw C0RU.createAndThrow();
    }
}
