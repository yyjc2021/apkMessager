package libraries.zero.time;

import com.facebook.common.time.RealtimeSinceBootClock;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import p000X.AbstractC51136Okk;
import p000X.AbstractC93734aB;
import p000X.C24750yX;
import p000X.C47R;
import p000X.C5IZ;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class MillisecsSinceBootSerializer implements C47R {
    public static final MillisecsSinceBootSerializer A00 = new MillisecsSinceBootSerializer();
    public static final SerialDescriptor A01 = AbstractC51136Okk.A02("MillisecsSinceBoot", C5IZ.A00);

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        long jNow = RealtimeSinceBootClock.A00.now() - (System.currentTimeMillis() - ((decoder.AN3() * 1000) + 1730419200000L));
        MillisecsSinceBoot millisecsSinceBoot = new MillisecsSinceBoot();
        millisecsSinceBoot.A00 = jNow;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return millisecsSinceBoot;
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public SerialDescriptor getDescriptor() {
        return A01;
    }

    @Override // p000X.InterfaceC874545e
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        MillisecsSinceBoot millisecsSinceBoot = (MillisecsSinceBoot) obj;
        C24750yX.A0I(encoder, millisecsSinceBoot);
        encoder.AR2(AbstractC93734aB.A07((System.currentTimeMillis() - (RealtimeSinceBootClock.A00.now() - millisecsSinceBoot.A00)) - 1730419200000L));
    }
}
