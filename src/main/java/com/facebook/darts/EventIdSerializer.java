package com.facebook.darts;

import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import p000X.AbstractC51136Okk;
import p000X.C24750yX;
import p000X.C47R;
import p000X.C50392OQc;

/* loaded from: classes9.dex */
public final class EventIdSerializer implements C47R {
    public static final EventIdSerializer A00 = new EventIdSerializer();

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        int iAMz = decoder.AMz();
        for (EventId eventId : EventId.values()) {
            if (eventId.value == iAMz) {
                return eventId;
            }
        }
        return EventId.A1H;
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public SerialDescriptor getDescriptor() {
        return AbstractC51136Okk.A02("EventId", C50392OQc.A00);
    }

    @Override // p000X.InterfaceC874545e
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        EventId eventId = (EventId) obj;
        C24750yX.A0I(encoder, eventId);
        encoder.AR0(eventId.value);
    }
}
