package p000X;

import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.List;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import redex.C$StoreFenceHelper;

/* renamed from: X.RZl, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55072RZl implements C47R {
    public static final C55072RZl A00 = new C55072RZl();
    public static final SerialDescriptor A01 = AbstractC51136Okk.A02("Feature", C5IW.A00);

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) throws NumberFormatException {
        C24750yX.A0G(decoder, 0);
        List listA0w = C18O.A0w(decoder.ANC(), InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0);
        String strA0w = C18N.A0w(listA0w, 0);
        int i = Integer.parseInt(C18N.A0w(listA0w, 1));
        C24750yX.A0G(strA0w, 1);
        P15 p15 = new P15();
        p15.A01 = strA0w;
        p15.A00 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return p15;
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public SerialDescriptor getDescriptor() {
        return A01;
    }

    @Override // p000X.InterfaceC874545e
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        P15 p15 = (P15) obj;
        C24750yX.A0I(encoder, p15);
        encoder.AR9(AbstractC10760Rg.A0P(p15.A01, ',', p15.A00));
    }
}
