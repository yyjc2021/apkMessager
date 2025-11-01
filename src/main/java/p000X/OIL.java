package p000X;

import com.meta.flytrap.attachment.model.AttachmentCounter;
import java.util.ArrayList;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import redex.C$StoreFenceHelper;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* loaded from: classes9.dex */
public final /* synthetic */ class OIL implements C44E {
    public final SerialDescriptor A00;
    public /* synthetic */ C47R A01;

    public OIL() {
        C2WO c2woA0p = ECJ.A0p("com.meta.flytrap.attachment.model.AttachmentCounter", this, 1);
        c2woA0p.A00("stack");
        this.A00 = c2woA0p;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        return new C47R[]{new C2WP(this.A01)};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = this.A00;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        ArrayList arrayList = null;
        int i = 0;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            if (iAMp == -1) {
                interfaceC56098RvoABN.ARV(serialDescriptor);
                if (1 != (i & 1)) {
                    AbstractC33497Fqa.A00(AttachmentCounter.A01, i, 1);
                    throw C0RU.createAndThrow();
                }
                AttachmentCounter attachmentCounter = new AttachmentCounter();
                attachmentCounter.A00 = arrayList;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return attachmentCounter;
            }
            if (iAMp != 0) {
                throw C36256HLg.A00(iAMp);
            }
            arrayList = (ArrayList) interfaceC56098RvoABN.AN8(new C2WP(this.A01), serialDescriptor, 0);
            i = 1;
        }
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public final SerialDescriptor getDescriptor() {
        return this.A00;
    }

    @Override // p000X.InterfaceC874545e
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        AttachmentCounter attachmentCounter = (AttachmentCounter) obj;
        C24750yX.A0I(encoder, attachmentCounter);
        SerialDescriptor serialDescriptor = this.A00;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        C47R c47r = this.A01;
        SerialDescriptor serialDescriptor2 = AttachmentCounter.A01;
        oz0ABO.AR6(attachmentCounter.A00, new C2WP(c47r), serialDescriptor, 0);
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public final C47R[] typeParametersSerializers() {
        return new C47R[]{this.A01};
    }
}
