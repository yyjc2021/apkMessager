package p000X;

import com.facebook.presence.note.models.MentionData;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* renamed from: X.7ev, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final /* synthetic */ class C160107ev implements C44E {
    public static final C160107ev A00;
    public static final SerialDescriptor A01;

    static {
        C160107ev c160107ev = new C160107ev();
        A00 = c160107ev;
        C2WO c2wo = new C2WO("com.facebook.presence.note.models.MentionData", c160107ev, 5);
        c2wo.A00("userId");
        c2wo.A00("name");
        c2wo.A00("index");
        c2wo.A01("mentionLength");
        c2wo.A01("userIdAsLong");
        A01 = c2wo;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        C5IV c5iv = C5IV.A01;
        OIH oih = OIH.A01;
        C5IY c5iy = C5IY.A01;
        return new C47R[]{c5iv, c5iv, oih, c5iy, c5iy};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        String strAND = null;
        String strAND2 = null;
        long jAN4 = 0;
        long jAN42 = 0;
        int i = 0;
        int iAN0 = 0;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            if (iAMp == -1) {
                interfaceC56098RvoABN.ARV(serialDescriptor);
                return new MentionData(strAND, strAND2, i, iAN0, jAN4, jAN42);
            }
            if (iAMp == 0) {
                strAND = interfaceC56098RvoABN.AND(serialDescriptor, 0);
                i |= 1;
            } else if (iAMp == 1) {
                strAND2 = interfaceC56098RvoABN.AND(serialDescriptor, 1);
                i |= 2;
            } else if (iAMp == 2) {
                iAN0 = interfaceC56098RvoABN.AN0(serialDescriptor, 2);
                i |= 4;
            } else if (iAMp == 3) {
                jAN4 = interfaceC56098RvoABN.AN4(serialDescriptor, 3);
                i |= 8;
            } else {
                if (iAMp != 4) {
                    throw new C36256HLg(iAMp);
                }
                jAN42 = interfaceC56098RvoABN.AN4(serialDescriptor, 4);
                i |= 16;
            }
        }
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public final SerialDescriptor getDescriptor() {
        return A01;
    }

    @Override // p000X.InterfaceC874545e
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        MentionData mentionData = (MentionData) obj;
        boolean zA0Q = C24750yX.A0Q(0, encoder, mentionData);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        String str = mentionData.A04;
        oz0ABO.ARA(str, serialDescriptor, 0);
        oz0ABO.ARA(mentionData.A03, serialDescriptor, zA0Q ? 1 : 0);
        oz0ABO.AR1(serialDescriptor, 2, mentionData.A00);
        boolean z = ((C111135Iz) oz0ABO).A04.A09;
        if (z || mentionData.A01 != r2.length()) {
            oz0ABO.AR3(serialDescriptor, 3, mentionData.A01);
        }
        if (z || mentionData.A02 != AbstractC93754aD.A0A(AbstractC18180ln.A0g(str))) {
            oz0ABO.AR3(serialDescriptor, 4, mentionData.A02);
        }
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
