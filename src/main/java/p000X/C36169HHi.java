package p000X;

import java.util.List;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import redex.C$StoreFenceHelper;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* renamed from: X.HHi, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final /* synthetic */ class C36169HHi implements C44E {
    public static final C36169HHi A00;
    public static final SerialDescriptor A01;

    static {
        C36169HHi c36169HHi = new C36169HHi();
        A00 = c36169HHi;
        C2WO c2woA0p = ECJ.A0p("com.facebook.presence.note.presentation.models.NoteUserProfileStyle.NoteUserProfileStyleSerialized", c36169HHi, 1);
        c2woA0p.A02("bg_colors", true);
        A01 = c2woA0p;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        return new C47R[]{AbstractC53297QAy.A00(C31765EsF.A01[0])};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        C47R[] c47rArr = C31765EsF.A01;
        List list = null;
        boolean z = false;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            if (iAMp == -1) {
                interfaceC56098RvoABN.ARV(serialDescriptor);
                C31765EsF c31765EsF = new C31765EsF();
                if (!z || !true) {
                    c31765EsF.A00 = null;
                } else {
                    c31765EsF.A00 = list;
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c31765EsF;
            }
            if (iAMp != 0) {
                throw C36256HLg.A00(iAMp);
            }
            list = (List) interfaceC56098RvoABN.AN6(c47rArr[0], serialDescriptor, 0);
            z = true;
        }
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public final SerialDescriptor getDescriptor() {
        return A01;
    }

    @Override // p000X.InterfaceC874545e
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        C31765EsF c31765EsF = (C31765EsF) obj;
        C24750yX.A0I(encoder, c31765EsF);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        C47R[] c47rArr = C31765EsF.A01;
        if (oz0ABO.D7h() || c31765EsF.A00 != null) {
            oz0ABO.AR5(c31765EsF.A00, c47rArr[0], serialDescriptor, 0);
        }
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
