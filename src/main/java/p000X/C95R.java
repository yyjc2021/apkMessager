package p000X;

import android.content.res.Resources;
import android.graphics.Color;
import android.util.TypedValue;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.attachments.AudioAttachmentData;
import com.facebook.messaging.composer.mediaclips.avataraudiomessages.msys.data.AvatarAudioMessagePose;
import com.facebook.messaging.model.messages.Message;
import com.facebook.orca.R$drawable.C01903;
import java.util.BitSet;
import java.util.HashSet;

/* renamed from: X.95R */
/* loaded from: classes5.dex */
public final class C95R extends C1H4 {
    public final InterfaceC22115Afx A00;
    public final FbUserSession A01;
    public final InterfaceC187048r6 A02;
    public final InterfaceC21984Adh A03;
    public final InterfaceC21985Adi A04;
    public final C181488gO A05;

    public C95R(FbUserSession fbUserSession, InterfaceC187048r6 interfaceC187048r6, InterfaceC21984Adh interfaceC21984Adh, InterfaceC21985Adi interfaceC21985Adi, InterfaceC22115Afx interfaceC22115Afx, C181488gO c181488gO) {
        this.A01 = fbUserSession;
        this.A05 = c181488gO;
        this.A03 = interfaceC21984Adh;
        this.A04 = interfaceC21985Adi;
        this.A02 = interfaceC187048r6;
        this.A00 = interfaceC22115Afx;
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x007b  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) throws Resources.NotFoundException {
        boolean z;
        AudioAttachmentData audioAttachmentData;
        AvatarAudioMessagePose avatarAudioMessagePose;
        AudioAttachmentData audioAttachmentData2;
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C1923795b.A00);
        C113755Vh c113755Vh = (C113755Vh) AbstractC272018e.A05(68352);
        C184688mO c184688mO = (C184688mO) C273318u.A05(AbstractC480329m.A00(c479229a), 98766);
        C179488c8 c179488c8 = (C179488c8) AbstractC93744aC.A0c(AbstractC480329m.A00(c479229a), 1, 68316);
        C207629tF c207629tF = (C207629tF) c2jgA00.A00();
        C181488gO c181488gO = this.A05;
        c207629tF.A03 = c181488gO;
        if (c181488gO != null) {
            C1923995e c1923995e = c207629tF.A02;
            AudioAttachmentData audioAttachmentData3 = c181488gO.A01;
            if (c1923995e == null) {
                c207629tF.A02 = new C1923995e(audioAttachmentData3);
            } else if (!C24750yX.areEqual(c1923995e.A00, audioAttachmentData3)) {
                c1923995e.A00 = audioAttachmentData3;
            }
        }
        AbstractC272018e.A05(147464);
        Message message = c181488gO.A03;
        boolean z2 = c181488gO.A0a;
        Integer num = z2 ? C0RG.A00 : C0RG.A01;
        Integer num2 = c113755Vh.A01(message) ? C0RG.A0N : C0RG.A00;
        InterfaceC187048r6 interfaceC187048r6 = this.A02;
        int iA00 = AbstractC179568cG.A00(interfaceC187048r6, num, num2);
        boolean zA01 = AbstractC178448aC.A01(c181488gO);
        C24750yX.A0G(interfaceC187048r6, 0);
        if (!interfaceC187048r6.BRR() || zA01) {
            z = false;
        } else {
            z = true;
            if (!z2) {
            }
        }
        FbUserSession fbUserSession = this.A01;
        Integer num3 = c181488gO.A0F;
        EnumC179518cB enumC179518cBA00 = AbstractC179508cA.A00(C8ZE.A01(num3), C8ZE.A00(num3));
        EnumC179498c9 enumC179498c9 = EnumC179498c9.A04;
        c179488c8.A01(enumC179518cBA00, enumC179498c9, z2);
        interfaceC187048r6.B2J(z2 ? C0RG.A00 : C0RG.A01, C0RG.A00);
        if (!C2A7.A0H(message)) {
            enumC179498c9 = EnumC179498c9.A03;
        }
        C1290065y c1290065yA01 = c179488c8.A01(enumC179518cBA00, enumC179498c9, z2);
        HashSet hashSetA0x = AnonymousClass001.A0x();
        C1923695a c1923695a = new C1923695a(c1290065yA01, AbstractC93764aE.A0e("corners", hashSetA0x, hashSetA0x), iA00, z);
        String strA01 = c184688mO.A01(fbUserSession, message, interfaceC187048r6.AiP(), false);
        C29Y c29y = C29X.A02;
        C29X c29xA01 = C61692qy.A01(null, C0RG.A0C, false, 2);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C1923895c c1923895c = new C1923895c(c41681s62, new C95d());
        C95d c95d = c1923895c.A01;
        c95d.A00 = fbUserSession;
        BitSet bitSet = c1923895c.A02;
        bitSet.set(3);
        c1923895c.A2F(false);
        c95d.A06 = c181488gO;
        bitSet.set(4);
        c1923895c.A2A("message_audio");
        c95d.A02 = interfaceC187048r6;
        bitSet.set(6);
        c95d.A05 = c1923695a;
        bitSet.set(1);
        c95d.A03 = this.A03;
        bitSet.set(2);
        c95d.A04 = this.A04;
        bitSet.set(5);
        c95d.A01 = (C207629tF) c2jgA00.A00();
        bitSet.set(0);
        c1923895c.A1l(AbstractC165607oQ.A0b(new C22732Aqe(0, c2h4A0V, this, c2jgA00)));
        c1923895c.A1f(AbstractC165607oQ.A0b(new C22732Aqe(1, c2h4A0V, this, c2jgA00)));
        c1923895c.A2L(strA01);
        AbstractC165607oQ.A1M(c1923895c);
        AbstractC165627oS.A1F(c1923895c, bitSet, c1923895c.A03, 7);
        c2h4A0V.A00(c95d);
        C207629tF c207629tF2 = (C207629tF) c2jgA00.A00();
        C1923995e c1923995e2 = c207629tF2.A02;
        if (c1923995e2 != null && (audioAttachmentData2 = c1923995e2.A00) != null && audioAttachmentData2.A02 != null && c207629tF2.A00 == null) {
            C21361AIr c21361AIr = new C21361AIr(c1923995e2);
            Resources resourcesA09 = AbstractC165607oQ.A09(c41681s62);
            float fApplyDimension = TypedValue.applyDimension(1, -10.0f, resourcesA09.getDisplayMetrics());
            float fApplyDimension2 = TypedValue.applyDimension(1, 94.0f, resourcesA09.getDisplayMetrics());
            AudioAttachmentData audioAttachmentData4 = c1923995e2.A00;
            c207629tF2.A00 = new C196679Om(audioAttachmentData4 != null ? audioAttachmentData4.A02 : null, c21361AIr, fApplyDimension, fApplyDimension2);
        }
        if (((C207629tF) c2jgA00.A00()).A00 != null) {
            c2h4A0V.A00(((C207629tF) c2jgA00.A00()).A00);
            C1923995e c1923995e3 = ((C207629tF) c2jgA00.A00()).A02;
            if (c1923995e3 != null && (audioAttachmentData = c1923995e3.A00) != null && (avatarAudioMessagePose = audioAttachmentData.A02) != null && avatarAudioMessagePose.A00 == 4) {
                C2GG c2ggA05 = C2GF.A05(c41681s62);
                c2ggA05.A2S(C01903.avatar_audio_message_cloud);
                c2ggA05.A0R();
                AnonymousClass277 anonymousClass277 = AnonymousClass277.END;
                EnumC45451zD enumC45451zD = EnumC45451zD.A07;
                c2ggA05.A1v(anonymousClass277, -enumC45451zD.A00());
                c2ggA05.A12(-enumC45451zD.A00());
                c2ggA05.A0p(24.0f);
                c2ggA05.A2U(ImageView.ScaleType.FIT_CENTER);
                AbstractC165617oR.A17(c2ggA05, c2h4A0V);
            }
        }
        return AbstractC165607oQ.A0Y(C179488c8.A00(c41681s62, c179488c8.A01(enumC179518cBA00, EnumC179498c9.A03, z2), interfaceC187048r6.B0P().BCk(), Color.alpha(interfaceC187048r6.B0P().BCk()), c181488gO.A0b), c41681s6, c2h4A0V, c29xA01);
    }
}
