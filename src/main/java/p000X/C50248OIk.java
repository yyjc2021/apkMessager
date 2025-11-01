package p000X;

import com.facebook.xapp.messaging.threadview.loader.mailbox.adapter.metadata.faqautocompletenessmustache.QuickReply;
import com.facebook.xapp.messaging.threadview.loader.mailbox.adapter.metadata.faqautocompletenessmustache.QuickReplyQuestionObject;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import redex.C$StoreFenceHelper;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* renamed from: X.OIk, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final /* synthetic */ class C50248OIk implements C44E {
    public static final C50248OIk A00;
    public static final SerialDescriptor A01;

    static {
        C50248OIk c50248OIk = new C50248OIk();
        A00 = c50248OIk;
        C2WO c2woA0p = ECJ.A0p("com.facebook.xapp.messaging.threadview.loader.mailbox.adapter.metadata.faqautocompletenessmustache.QuickReplyQuestionObject", c50248OIk, 1);
        c2woA0p.A00("quick_replies");
        A01 = c2woA0p;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        return new C47R[]{OIi.A00};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        QuickReply quickReply = null;
        int i = 0;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            if (iAMp == -1) {
                interfaceC56098RvoABN.ARV(serialDescriptor);
                if (1 != (i & 1)) {
                    AbstractC33497Fqa.A00(serialDescriptor, i, 1);
                    throw C0RU.createAndThrow();
                }
                QuickReplyQuestionObject quickReplyQuestionObject = new QuickReplyQuestionObject();
                quickReplyQuestionObject.A00 = quickReply;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return quickReplyQuestionObject;
            }
            if (iAMp != 0) {
                throw C36256HLg.A00(iAMp);
            }
            quickReply = (QuickReply) interfaceC56098RvoABN.AN8(OIi.A00, serialDescriptor, 0);
            i = 1;
        }
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public final SerialDescriptor getDescriptor() {
        return A01;
    }

    @Override // p000X.InterfaceC874545e
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        QuickReplyQuestionObject quickReplyQuestionObject = (QuickReplyQuestionObject) obj;
        C24750yX.A0I(encoder, quickReplyQuestionObject);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        oz0ABO.AR6(quickReplyQuestionObject.A00, OIi.A00, serialDescriptor, 0);
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
