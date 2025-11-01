package p000X;

import android.graphics.Color;
import android.graphics.Typeface;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.attachment.EphemeralMediaData;
import com.facebook.messaging.model.attachment.EphemeralMediaState;
import com.facebook.messaging.model.attachment.EphemeralMediaType;
import com.facebook.messaging.model.messages.Message;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.collect.ImmutableList;

/* renamed from: X.9KI */
/* loaded from: classes5.dex */
public final class C9KI extends C1H4 {
    public FbUserSession A00;
    public InterfaceC187048r6 A01;
    public C181488gO A02;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0033  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        boolean z;
        EphemeralMediaData ephemeralMediaData;
        int i;
        int iB2I;
        float f;
        boolean z2;
        C24750yX.A0G(c479229a, 0);
        C179488c8 c179488c8 = (C179488c8) AbstractC93744aC.A0c(AbstractC480329m.A00(c479229a), 1, 68316);
        FbUserSession fbUserSession = this.A00;
        C180898f8 c180898f8 = (C180898f8) AbstractC29061Hl.A06(fbUserSession, 66664);
        C181488gO c181488gO = this.A02;
        boolean z3 = c181488gO.A0a;
        Message message = c181488gO.A03;
        C24750yX.A0B(message);
        if (!AbstractC209799ya.A01(message)) {
            z = z3;
        }
        String str = message.A1f;
        boolean zContains = str == null ? false : c180898f8.A03.contains(str);
        EphemeralMediaState ephemeralMediaStateA00 = z ? EphemeralMediaState.EXPIRED : AbstractC209799ya.A00(message);
        EphemeralMediaType ephemeralMediaType = EphemeralMediaType.UNKNOWN;
        ImmutableList immutableList = message.A18;
        if (immutableList == null || !AbstractC165607oQ.A1b(immutableList)) {
            ImmutableList immutableList2 = message.A10;
            if (immutableList2 != null && !immutableList2.isEmpty() && ((Attachment) immutableList2.get(0)).A06 != null && (ephemeralMediaData = ((Attachment) immutableList2.get(0)).A06) != null) {
                ephemeralMediaType = ephemeralMediaData.A02;
            }
        } else {
            MediaResource mediaResourceA0r = AbstractC93734aB.A0r(immutableList, 0);
            if ((mediaResourceA0r != null ? mediaResourceA0r.A0R : null) == C5VO.A0G) {
                ephemeralMediaType = EphemeralMediaType.PHOTO;
            } else {
                MediaResource mediaResourceA0r2 = AbstractC93734aB.A0r(immutableList, 0);
                if ((mediaResourceA0r2 != null ? mediaResourceA0r2.A0R : null) == C5VO.A0I) {
                    ephemeralMediaType = EphemeralMediaType.VIDEO;
                }
            }
        }
        C41681s6 c41681s6 = c479229a.A06;
        C195039Ia c195039IaA05 = C196819Pa.A05(c41681s6);
        c195039IaA05.A00.A03 = fbUserSession;
        c195039IaA05.A02.set(0);
        C2IM c2imA05 = C2IK.A05(c41681s6, 0);
        c2imA05.A31(EnumC49722Gy.A03);
        c2imA05.A2v(Typeface.DEFAULT_BOLD);
        if (EphemeralMediaState.UNKNOWN == ephemeralMediaStateA00 || ephemeralMediaType == ephemeralMediaType) {
            i = 2132034951;
        } else {
            EphemeralMediaState ephemeralMediaState = EphemeralMediaState.UNSEEN;
            EphemeralMediaType ephemeralMediaType2 = EphemeralMediaType.PHOTO;
            if (ephemeralMediaState == ephemeralMediaStateA00) {
                i = 2132022320;
                if (ephemeralMediaType2 == ephemeralMediaType) {
                    i = 2132022319;
                }
            } else {
                i = 2132022322;
                if (ephemeralMediaType2 == ephemeralMediaType) {
                    i = 2132022321;
                }
            }
        }
        c2imA05.A2r(i);
        InterfaceC187048r6 interfaceC187048r6 = this.A01;
        c2imA05.A2o(interfaceC187048r6.B2I(z3 ? C0RG.A00 : C0RG.A01));
        c2imA05.A2t(C01882._name_removed__res_0x7f190031);
        c2imA05.A0G();
        c2imA05.A1r(AnonymousClass277.RIGHT);
        c195039IaA05.A00.A04 = c2imA05.A2N().makeShallowCopy();
        c195039IaA05.A02.set(1);
        c195039IaA05.A00.A01 = C01892.fb_ic_play_circle_filled_20;
        if (ephemeralMediaStateA00 == EphemeralMediaState.UNSEEN) {
            iB2I = interfaceC187048r6.B7U();
        } else {
            iB2I = interfaceC187048r6.B2I(z3 ? C0RG.A00 : C0RG.A01);
        }
        c195039IaA05.A00.A00 = iB2I;
        c195039IaA05.A00.A02 = AbstractC165607oQ.A09(c41681s6).getDimensionPixelSize(2132344837);
        if (!z3) {
            int iOrdinal = ephemeralMediaStateA00.ordinal();
            f = 1.0f;
            if (iOrdinal != 2 && (iOrdinal != 3 || !zContains)) {
                f = 0.5f;
            }
        }
        c195039IaA05.A0U(f);
        AbstractC88894Cm.A00(c195039IaA05.A02, c195039IaA05.A03);
        c195039IaA05.A0D();
        C196819Pa c196819Pa = c195039IaA05.A00;
        C24750yX.A0C(c196819Pa);
        Integer num = c181488gO.A0F;
        EnumC179518cB enumC179518cBA00 = AbstractC179508cA.A00(C8ZE.A01(num), C8ZE.A00(num));
        C24750yX.A0G(enumC179518cBA00, 0);
        C1290065y c1290065yA01 = c179488c8.A01(enumC179518cBA00, EnumC179498c9.A03, z3);
        boolean zA01 = AbstractC178448aC.A01(c181488gO);
        if (!interfaceC187048r6.BRR() || zA01) {
            z2 = false;
        } else {
            z2 = true;
            if (!z3) {
            }
        }
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(C61682qx.A00(null, C0RG.A07, 0, AbstractC480029j.A05(c479229a, 2132344837)), C0RG.A04, 0, AbstractC480029j.A05(c479229a, 2132344837));
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C179548cE c179548cE = new C179548cE(c41681s62, new C179538cD());
        c179548cE.A2P(AbstractC179568cG.A00(interfaceC187048r6, z3 ? C0RG.A00 : C0RG.A01, C0RG.A00));
        c179548cE.A01.A06 = z2;
        c179548cE.A0R();
        c179548cE.A0Q();
        c179548cE.A2Q(c1290065yA01);
        c2h4A0V.A00(c179548cE.A2N());
        c2h4A0V.A00(C179488c8.A00(c41681s62, c1290065yA01, interfaceC187048r6.B0P().BCk(), Color.alpha(interfaceC187048r6.B0P().BCk()), c181488gO.A0b));
        return AbstractC165607oQ.A0Y(c196819Pa, c41681s6, c2h4A0V, c29xA00);
    }
}
