package p000X;

import com.facebook.presence.note.presentation.models.NoteBubbleStyleSerialized;
import java.util.List;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import redex.C$StoreFenceHelper;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* renamed from: X.HHf, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final /* synthetic */ class C36166HHf implements C44E {
    public static final C36166HHf A00;
    public static final SerialDescriptor A01;

    static {
        C36166HHf c36166HHf = new C36166HHf();
        A00 = c36166HHf;
        C2WO c2woA0p = ECJ.A0p("com.facebook.presence.note.presentation.models.NoteBubbleStyleSerialized", c36166HHf, 3);
        c2woA0p.A01("text_color");
        c2woA0p.A01("bg_colors");
        c2woA0p.A01("bg_gradient_direction");
        A01 = c2woA0p;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        return new C47R[]{AbstractC53297QAy.A00(C5IV.A01), AbstractC53297QAy.A00(NoteBubbleStyleSerialized.A03[1]), AbstractC53297QAy.A00(OIH.A01)};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        C47R[] c47rArr = NoteBubbleStyleSerialized.A03;
        String strA0k = null;
        List list = null;
        Integer num = null;
        int i = 0;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            if (iAMp == -1) {
                interfaceC56098RvoABN.ARV(serialDescriptor);
                NoteBubbleStyleSerialized noteBubbleStyleSerialized = new NoteBubbleStyleSerialized();
                if ((i & 1) == 0) {
                    noteBubbleStyleSerialized.A01 = null;
                } else {
                    noteBubbleStyleSerialized.A01 = strA0k;
                }
                if ((i & 2) == 0) {
                    noteBubbleStyleSerialized.A02 = null;
                } else {
                    noteBubbleStyleSerialized.A02 = list;
                }
                if ((i & 4) == 0) {
                    noteBubbleStyleSerialized.A00 = null;
                } else {
                    noteBubbleStyleSerialized.A00 = num;
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return noteBubbleStyleSerialized;
            }
            if (iAMp == 0) {
                strA0k = ECJ.A0k(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 0);
                i |= 1;
            } else if (iAMp == 1) {
                list = (List) interfaceC56098RvoABN.AN6(c47rArr[1], serialDescriptor, 1);
                i |= 2;
            } else {
                if (iAMp != 2) {
                    throw C36256HLg.A00(iAMp);
                }
                num = (Integer) interfaceC56098RvoABN.AN6(OIH.A01, serialDescriptor, 2);
                i |= 4;
            }
        }
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public final SerialDescriptor getDescriptor() {
        return A01;
    }

    @Override // p000X.InterfaceC874545e
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        NoteBubbleStyleSerialized noteBubbleStyleSerialized = (NoteBubbleStyleSerialized) obj;
        boolean zA0Q = C24750yX.A0Q(0, encoder, noteBubbleStyleSerialized);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        C47R[] c47rArr = NoteBubbleStyleSerialized.A03;
        boolean zD7h = oz0ABO.D7h();
        if (zD7h || noteBubbleStyleSerialized.A01 != null) {
            oz0ABO.AR5(noteBubbleStyleSerialized.A01, C5IV.A01, serialDescriptor, 0);
        }
        if (zD7h || noteBubbleStyleSerialized.A02 != null) {
            oz0ABO.AR5(noteBubbleStyleSerialized.A02, c47rArr[zA0Q ? 1 : 0], serialDescriptor, zA0Q ? 1 : 0);
        }
        if (zD7h || noteBubbleStyleSerialized.A00 != null) {
            oz0ABO.AR5(noteBubbleStyleSerialized.A00, OIH.A01, serialDescriptor, 2);
        }
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
