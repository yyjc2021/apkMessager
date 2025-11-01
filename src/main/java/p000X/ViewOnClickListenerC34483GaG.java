package p000X;

import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.GenericAdminMessageExtensibleData;
import com.facebook.messaging.model.messages.GenericAdminMessageInfo;
import com.facebook.messaging.model.messages.LinkCTAAdminTextProperties;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;

/* renamed from: X.GaG, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class ViewOnClickListenerC34483GaG implements View.OnClickListener {

    /* renamed from: $t */
    public final int f1786$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public ViewOnClickListenerC34483GaG(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f1786$t = i;
        this.A02 = obj4;
        this.A00 = obj;
        this.A01 = obj2;
        this.A03 = obj3;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws NumberFormatException {
        int iA05;
        int i;
        Context context;
        C58951Tfa c58951Tfa;
        int i2;
        String str;
        String str2;
        Uri uriA04;
        C15450fI c15450fI;
        switch (this.f1786$t) {
            case 0:
                iA05 = C0DX.A05(-1533561958);
                C58947TfW c58947TfW = (C58947TfW) this.A00;
                C57211Sit c57211Sit = c58947TfW.A02;
                ThreadKey threadKey = c57211Sit.A08;
                if (threadKey != null) {
                    C34447GSv c34447GSv = c58947TfW.A03;
                    User user = (User) this.A03;
                    c34447GSv.A0I(user.A17, user.A02() == C2MA.NOT_BLOCKED ? 47 : 48, threadKey.A0w());
                }
                ((C34424GQq) c57211Sit.A03.get()).A07((C0X0) this.A02, c58947TfW.A01, c57211Sit.A09, (FNA) this.A01, (User) this.A03);
                c57211Sit.A07.A00.A06.A00.A03.A00.A0z();
                i = -739203843;
                break;
            case 1:
                iA05 = C0DX.A05(-572117181);
                C58948TfX c58948TfX = (C58948TfX) this.A00;
                C57211Sit c57211Sit2 = c58948TfX.A03;
                ThreadSummary threadSummary = c57211Sit2.A09;
                EnumC28011By enumC28011By = threadSummary != null ? threadSummary.A0c : null;
                C40321pS c40321pS = (C40321pS) c57211Sit2.A05.get();
                ThreadKey threadKey2 = (ThreadKey) this.A02;
                boolean zA02 = c40321pS.A02(threadKey2).A02();
                C34447GSv c34447GSv2 = c58948TfX.A04;
                FbUserSession fbUserSession = c58948TfX.A02;
                c34447GSv2.A0I(((User) this.A03).A17, zA02 ? 13 : 26, threadKey2.A0w());
                if (zA02) {
                    DialogInterface.OnCancelListener gti = c58948TfX.A00;
                    if (gti == null) {
                        gti = new GTI(this, 0);
                        c58948TfX.A00 = gti;
                    }
                    context = c58948TfX.A01;
                    ThreadSummary threadSummary2 = c57211Sit2.A09;
                    DialogInterfaceC37358Hog dialogInterfaceC37358HogALz = ((C4HN) c57211Sit2.A04.get()).ALz(context, threadSummary2 != null ? threadSummary2.A0c : null, threadKey2, null, -1);
                    dialogInterfaceC37358HogALz.setOnCancelListener(gti);
                    dialogInterfaceC37358HogALz.show();
                    c58951Tfa = (C58951Tfa) this.A01;
                    i2 = 2132034249;
                } else {
                    ((C4HN) c57211Sit2.A04.get()).DGi(fbUserSession, enumC28011By, threadKey2, FL9.A0B, null, null);
                    c58951Tfa = (C58951Tfa) this.A01;
                    context = c58948TfX.A01;
                    i2 = 2132034250;
                }
                c58951Tfa.A00(context.getString(i2));
                i = -2090892411;
                break;
            case 2:
                iA05 = C0DX.A05(1016837879);
                FbUserSession fbUserSession2 = (FbUserSession) this.A01;
                ThreadSummary threadSummary3 = (ThreadSummary) this.A03;
                GenericAdminMessageInfo genericAdminMessageInfo = (GenericAdminMessageInfo) this.A02;
                Integer num = genericAdminMessageInfo.A07;
                if (num != null) {
                    C271918d c271918dA00 = C271918d.A00(67954);
                    ThreadKey threadKey3 = threadSummary3.A0i;
                    String strValueOf = String.valueOf(threadKey3.A05);
                    String strA15 = AbstractC93734aB.A15(threadKey3);
                    String str3 = genericAdminMessageInfo.A0B;
                    if (str3 != null) {
                        switch (num.intValue()) {
                            case 1:
                                str = "UNMUTE";
                                break;
                            case 2:
                                str = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                                break;
                            default:
                                str = "MUTE";
                                break;
                        }
                        c271918dA00.get();
                        C34243GEm.A00(fbUserSession2, strValueOf, strA15, str3, str);
                    }
                }
                i = 310714277;
                break;
            case 3:
                iA05 = C0DX.A05(1388471064);
                ((InterfaceC165037nE) this.A00).CgB(1001);
                ThreadSummary threadSummary4 = (ThreadSummary) this.A02;
                if (threadSummary4.A0i.A17()) {
                    DAX.A00((DAX) AbstractC165617oR.A0o(this.A01)).A03(DAX.A02(threadSummary4));
                }
                i = 1261527517;
                break;
            case 4:
                C32951Fft c32951Fft = (C32951Fft) this.A00;
                C6HV c6hv = (C6HV) this.A02;
                HQZ hqz = (HQZ) this.A03;
                C41951JsL.A00((C41951JsL) c32951Fft.A08.get()).A00(EnumC81693qi.A0N, C2KN.A0U, C2KO.A1B, C2KS.A06, c6hv);
                hqz.Bss();
                return;
            case 5:
                C32951Fft c32951Fft2 = (C32951Fft) this.A00;
                C6HV c6hv2 = (C6HV) this.A02;
                HQZ hqz2 = (HQZ) this.A03;
                C41951JsL.A00((C41951JsL) c32951Fft2.A08.get()).A00(EnumC81693qi.A1q, C2KN.A0U, C2KO.A1B, C2KS.A06, c6hv2);
                hqz2.CZQ();
                return;
            case 6:
                C32951Fft c32951Fft3 = (C32951Fft) this.A00;
                C6HV c6hv3 = (C6HV) this.A02;
                HQZ hqz3 = (HQZ) this.A03;
                C41951JsL.A00((C41951JsL) c32951Fft3.A08.get()).A00(EnumC81693qi.A10, C2KN.A0U, C2KO.A1B, C2KS.A06, c6hv3);
                ((C1079354x) c32951Fft3.A0A.get()).A01(EnumC32521FNx.AI_CLICK, c6hv3 == null ? "" : c6hv3.toString());
                if (hqz3 != null) {
                    hqz3.BnC();
                    return;
                }
                return;
            case 7:
                iA05 = C0DX.A05(-336422693);
                GFG.A00((FbUserSession) this.A01, (ThreadKey) this.A02, (ThreadSummary) this.A03, (C137236bs) this.A00);
                i = -2010977914;
                break;
            default:
                iA05 = C0DX.A05(1017931536);
                String str4 = null;
                GenericAdminMessageExtensibleData genericAdminMessageExtensibleData = ((GenericAdminMessageInfo) this.A02).A03;
                if (genericAdminMessageExtensibleData == null) {
                    i = 1194397727;
                    break;
                } else {
                    LinkCTAAdminTextProperties linkCTAAdminTextProperties = (LinkCTAAdminTextProperties) genericAdminMessageExtensibleData;
                    C02S c02s = (C02S) C272118f.A01(131140);
                    AbstractC272018e.A05(67833);
                    if (linkCTAAdminTextProperties != null) {
                        str2 = linkCTAAdminTextProperties.A00;
                        str4 = linkCTAAdminTextProperties.A02;
                    } else {
                        str2 = null;
                    }
                    C24750yX.A0F(linkCTAAdminTextProperties);
                    if (!"bizrtc_call_hours_setting".equals(linkCTAAdminTextProperties.A03) || c02s.A02 != C02P.A0Q) {
                        if (str2 != null && str2.length() != 0) {
                            uriA04 = null;
                            try {
                                uriA04 = C0C4.A04(str2);
                            } catch (SecurityException | UnsupportedOperationException unused) {
                            }
                            if (AbstractC33464Fq3.A00(uriA04)) {
                                c15450fI = new C15450fI(new C16070gR("com.facebook.orca.notify.SECURE_VIEW"));
                                if (uriA04 == null) {
                                    IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
                                    C0DX.A0B(437662761, iA05);
                                    throw illegalStateExceptionA0O;
                                }
                            }
                        } else if (str4 != null && str4.length() != 0) {
                            C34115G6j c34115G6j = (C34115G6j) AbstractC272018e.A05(69527);
                            FbUserSession fbUserSession3 = (FbUserSession) this.A01;
                            String str5 = linkCTAAdminTextProperties.A02;
                            C24750yX.A0G(str5, 1);
                            Uri uriA042 = null;
                            try {
                                uriA042 = C0C4.A04(str5);
                            } catch (SecurityException | UnsupportedOperationException unused2) {
                            }
                            if (AbstractC18130li.A0V(str5, "invoice_id", false) || AbstractC33464Fq3.A00(uriA042)) {
                                c34115G6j.A00((Context) this.A00, str4);
                            } else {
                                try {
                                    Uri uriA043 = C0C4.A04(str4);
                                    if (uriA043 != null) {
                                        ((C140926iV) AbstractC165617oR.A0o(this.A03)).A0M((Context) this.A00, uriA043, fbUserSession3, "PaymentsCTAAdminMessageWithLink.getAdminMessageViewModel");
                                    }
                                } catch (SecurityException | UnsupportedOperationException unused3) {
                                }
                            }
                        }
                        i = -603215572;
                        break;
                    } else {
                        uriA04 = AbstractC93734aB.A0H("fb-messenger://business_calling/call_hours_setting/");
                        C24750yX.A0C(uriA04);
                        c15450fI = new C15450fI(new C16070gR("com.facebook.orca.notify.SECURE_VIEW"));
                    }
                    c15450fI.Bd4((Context) this.A00, uriA04);
                    i = -603215572;
                }
                break;
        }
        C0DX.A0B(i, iA05);
    }
}
