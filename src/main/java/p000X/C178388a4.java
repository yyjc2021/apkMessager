package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.share.SentShareAttachment;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R;
import com.google.common.collect.ImmutableList;

/* renamed from: X.8a4 */
/* loaded from: classes5.dex */
public final class C178388a4 {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;

    public C178388a4(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A04 = C273518x.A00(67943);
        this.A06 = C273518x.A00(32873);
        this.A07 = C273518x.A00(32874);
        this.A01 = C273518x.A00(32879);
        this.A05 = C273518x.A00(67624);
        this.A09 = AbstractC29061Hl.A02(fbUserSession, 68163);
        this.A08 = C273318u.A00(68234);
        this.A03 = C273518x.A00(131140);
        this.A0B = C273318u.A00(67388);
        this.A0A = AbstractC29061Hl.A02(fbUserSession, 68377);
        this.A02 = C273518x.A00(68618);
    }

    public static final boolean A00(C181488gO c181488gO) {
        InterfaceC22304AjR interfaceC22304AjR;
        C118265hN c118265hNBG0;
        InterfaceC22304AjR interfaceC22304AjR2;
        C118265hN c118265hNBG02;
        ImmutableList immutableListBGY;
        Message message = c181488gO.A03;
        return !C2A7.A0j(message) && (message == null || (interfaceC22304AjR2 = message.A09) == null || (c118265hNBG02 = interfaceC22304AjR2.BG0()) == null || (immutableListBGY = c118265hNBG02.BGY()) == null || !immutableListBGY.contains(C6GL.A0k)) && !C2A7.A0u(message) && (((interfaceC22304AjR = message.A09) == null || (c118265hNBG0 = interfaceC22304AjR.BG0()) == null || !c118265hNBG0.BGY().contains(C6GL.A0N)) && !C2A7.A0w(message));
    }

    public final int A01(C181488gO c181488gO) {
        C24750yX.A0G(c181488gO, 0);
        if (C8ZE.A01(c181488gO.A0F)) {
            return !((C8Z1) this.A09.A00.get()).A02(c181488gO.A03) ? R.attr._name_removed__res_0x7f0409dc : R.attr._name_removed__res_0x7f0409dd;
        }
        return R.attr._name_removed__res_0x7f0409dd;
    }

    public final boolean A02(C181488gO c181488gO) {
        if ((!c181488gO.A04.A02("BLUR_MEDIA") && !c181488gO.A0m) || c181488gO.A0a) {
            return false;
        }
        AbstractC165607oQ.A0I(this.A03).get();
        "256002347743983".equals("256002347743983");
        return (!c181488gO.A04() || (c181488gO.A03() && C24750yX.areEqual(((ImageAttachmentData) c181488gO.A0R.get(0)).A0D, "image/webp"))) && C18N.A1X(C273418w.A09(this.A0A), 2342155145226031568L);
    }

    public final boolean A03(C181488gO c181488gO) {
        if (!c181488gO.A03()) {
            Message message = c181488gO.A03;
            C24750yX.A0B(message);
            if (!((C82893st) this.A07.A00.get()).A04(message) && !A05(c181488gO)) {
                return false;
            }
        }
        this.A01.A00.get();
        ImmutableList immutableList = c181488gO.A03.A10;
        if (immutableList.isEmpty()) {
            return false;
        }
        C4GG it = immutableList.iterator();
        while (it.hasNext()) {
            if (((Attachment) it.next()).A0J != null) {
                return true;
            }
        }
        return false;
    }

    public final boolean A04(C181488gO c181488gO) {
        C24750yX.A0G(c181488gO, 0);
        this.A0A.A00.get();
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342155145226162642L) && c181488gO.A0m;
    }

    public final boolean A05(C181488gO c181488gO) {
        String strA13;
        ImmutableList immutableListBGY;
        SentShareAttachment sentShareAttachment;
        Message message = c181488gO.A03;
        InterfaceC22304AjR interfaceC22304AjR = message.A09;
        if (interfaceC22304AjR == null) {
            return false;
        }
        if (C82883ss.A00((C82883ss) this.A06.A00.get(), message) == C4DA.PAYMENT && (sentShareAttachment = message.A0S) != null && sentShareAttachment.A03 != null) {
            return false;
        }
        if (((C82893st) this.A07.A00.get()).A04(message) && !AbstractC33453Fps.A00(C6GL.A06, interfaceC22304AjR)) {
            return false;
        }
        if ((c181488gO.A04.A02("DISABLE_LINKS") || c181488gO.A0m) && !c181488gO.A0a && (strA13 = AbstractC93734aB.A13(message)) != null && strA13.length() != 0 && C18N.A1X(C273418w.A09(this.A0A), 2342155145226097105L)) {
            return false;
        }
        C118265hN c118265hNBG0 = interfaceC22304AjR.BG0();
        return ((c118265hNBG0 == null || (immutableListBGY = c118265hNBG0.BGY()) == null) ? null : AbstractC12100Xa.A0V(immutableListBGY)) != C6GL.A0y;
    }

    public final boolean A06(C181488gO c181488gO) {
        Message message = c181488gO.A03;
        if (!C2A7.A0H(message) || C2A7.A0c(message)) {
            return false;
        }
        C8ZM c8zm = (C8ZM) this.A05.A00.get();
        C24750yX.A0B(message);
        return (c8zm.A00(message) || C2A7.A0M(message)) ? false : true;
    }
}
