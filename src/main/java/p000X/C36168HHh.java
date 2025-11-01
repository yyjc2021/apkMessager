package p000X;

import com.facebook.presence.note.presentation.models.NoteBubbleStyleSerialized;
import com.facebook.presence.note.presentation.models.NotePresentationSerialized;
import java.util.List;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import redex.C$StoreFenceHelper;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* renamed from: X.HHh, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final /* synthetic */ class C36168HHh implements C44E {
    public static final C36168HHh A00;
    public static final SerialDescriptor A01;

    static {
        C36168HHh c36168HHh = new C36168HHh();
        A00 = c36168HHh;
        C2WO c2woA0p = ECJ.A0p("com.facebook.presence.note.presentation.models.NotePresentationSerialized", c36168HHh, 4);
        c2woA0p.A00("bubble_style");
        c2woA0p.A01("assets");
        c2woA0p.A01("emojis");
        c2woA0p.A01("note_user_profile_style");
        A01 = c2woA0p;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        C47R[] c47rArr = NotePresentationSerialized.A04;
        return new C47R[]{C36166HHf.A00, AbstractC53297QAy.A00(c47rArr[1]), AbstractC53297QAy.A00(c47rArr[2]), AbstractC53297QAy.A00(C36169HHi.A00)};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        C47R[] c47rArr = NotePresentationSerialized.A04;
        NoteBubbleStyleSerialized noteBubbleStyleSerialized = null;
        List list = null;
        List list2 = null;
        C31765EsF c31765EsF = null;
        int i = 0;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            if (iAMp == -1) {
                interfaceC56098RvoABN.ARV(serialDescriptor);
                if (1 != (i & 1)) {
                    AbstractC33497Fqa.A00(serialDescriptor, i, 1);
                    throw C0RU.createAndThrow();
                }
                NotePresentationSerialized notePresentationSerialized = new NotePresentationSerialized();
                notePresentationSerialized.A00 = noteBubbleStyleSerialized;
                if ((i & 2) == 0) {
                    notePresentationSerialized.A02 = null;
                } else {
                    notePresentationSerialized.A02 = list;
                }
                if ((i & 4) == 0) {
                    notePresentationSerialized.A03 = null;
                } else {
                    notePresentationSerialized.A03 = list2;
                }
                if ((i & 8) == 0) {
                    notePresentationSerialized.A01 = null;
                } else {
                    notePresentationSerialized.A01 = c31765EsF;
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return notePresentationSerialized;
            }
            if (iAMp == 0) {
                noteBubbleStyleSerialized = (NoteBubbleStyleSerialized) interfaceC56098RvoABN.AN8(C36166HHf.A00, serialDescriptor, 0);
                i |= 1;
            } else if (iAMp == 1) {
                list = (List) interfaceC56098RvoABN.AN6(c47rArr[1], serialDescriptor, 1);
                i |= 2;
            } else if (iAMp == 2) {
                list2 = (List) interfaceC56098RvoABN.AN6(c47rArr[2], serialDescriptor, 2);
                i |= 4;
            } else {
                if (iAMp != 3) {
                    throw C36256HLg.A00(iAMp);
                }
                c31765EsF = (C31765EsF) interfaceC56098RvoABN.AN6(C36169HHi.A00, serialDescriptor, 3);
                i |= 8;
            }
        }
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public final SerialDescriptor getDescriptor() {
        return A01;
    }

    @Override // p000X.InterfaceC874545e
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        NotePresentationSerialized notePresentationSerialized = (NotePresentationSerialized) obj;
        boolean zA0Q = C24750yX.A0Q(0, encoder, notePresentationSerialized);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        C47R[] c47rArr = NotePresentationSerialized.A04;
        oz0ABO.AR6(notePresentationSerialized.A00, C36166HHf.A00, serialDescriptor, 0);
        boolean zD7h = oz0ABO.D7h();
        if (zD7h || notePresentationSerialized.A02 != null) {
            oz0ABO.AR5(notePresentationSerialized.A02, c47rArr[zA0Q ? 1 : 0], serialDescriptor, zA0Q ? 1 : 0);
        }
        if (zD7h || notePresentationSerialized.A03 != null) {
            oz0ABO.AR5(notePresentationSerialized.A03, c47rArr[2], serialDescriptor, 2);
        }
        if (zD7h || notePresentationSerialized.A01 != null) {
            oz0ABO.AR5(notePresentationSerialized.A01, C36169HHi.A00, serialDescriptor, 3);
        }
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
