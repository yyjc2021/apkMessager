package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.collect.ImmutableList;

/* renamed from: X.5fV */
/* loaded from: classes4.dex */
public final class C117405fV {
    public final C2A7 A00 = (C2A7) C272118f.A01(16759);

    public static double A00(C5VO c5vo, double d, double d2, boolean z) {
        double d3 = 1.0d;
        double d4 = 0.0d;
        if (!c5vo.equals(C5VO.A0G) && !c5vo.equals(C5VO.A08)) {
            if (c5vo.equals(C5VO.A0I) || c5vo.equals(C5VO.A07) || c5vo.equals(C5VO.A03)) {
                if (z) {
                    d3 = 0.5d;
                    d4 = 0.5d;
                }
            } else if (!c5vo.equals(C5VO.A04) && !c5vo.equals(C5VO.A05) && !c5vo.equals(C5VO.A0F) && !c5vo.equals(C5VO.A0H)) {
                if (c5vo.equals(C5VO.A06)) {
                    d4 = 0.25d;
                    d3 = 0.75d;
                } else {
                    d3 = 0.0d;
                }
            }
        }
        return ((d * d4) + (d2 * d3)) / (d4 + d3);
    }

    public static C30333EIp A01(FbUserSession fbUserSession, MediaResource mediaResource) {
        if (mediaResource != null) {
            if (!AbstractC29281Ij.A0A(mediaResource.A02())) {
                return new C30333EIp(mediaResource.A0U, null, C0RG.A0N, null, null, null);
            }
            C30333EIp c30333EIpA00 = ((C117495fe) C1C7.A04(fbUserSession, 132626)).A00(GLD.A00(mediaResource));
            if (c30333EIpA00 != null) {
                return c30333EIpA00;
            }
        }
        return C30333EIp.A0D;
    }

    public C152397Aw A02(FbUserSession fbUserSession, Message message) {
        C30333EIp c30333EIpA01;
        EnumC30327EIj enumC30327EIj;
        if (C2A7.A0F(message)) {
            ImmutableList immutableList = message.A18;
            C4GG it = immutableList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    c30333EIpA01 = C30333EIp.A0D;
                    enumC30327EIj = EnumC30327EIj.SUCCEEDED;
                    break;
                }
                c30333EIpA01 = A01(fbUserSession, AbstractC93734aB.A0q(it));
                Integer num = c30333EIpA01.A03;
                if (num != C0RG.A0N) {
                    enumC30327EIj = num == C0RG.A00 ? EnumC30327EIj.NOT_ALL_STARTED : num == C0RG.A01 ? EnumC30327EIj.IN_PHASE_ONE_PROGRESS : num == C0RG.A0C ? EnumC30327EIj.IN_PHASE_TWO_PROGRESS : EnumC30327EIj.FAILED;
                } else if (immutableList.size() == 1) {
                    enumC30327EIj = EnumC30327EIj.SUCCEEDED;
                    break;
                }
            }
        } else {
            c30333EIpA01 = C30333EIp.A0D;
            enumC30327EIj = EnumC30327EIj.NO_MEDIA_ITEMS;
        }
        return new C152397Aw(enumC30327EIj, c30333EIpA01);
    }
}
