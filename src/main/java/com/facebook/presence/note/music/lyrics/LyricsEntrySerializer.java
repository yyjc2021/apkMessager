package com.facebook.presence.note.music.lyrics;

import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import p000X.AbstractC10760Rg;
import p000X.AbstractC51136Okk;
import p000X.C24750yX;
import p000X.C47R;
import p000X.C79363mS;
import p000X.HLC;
import p000X.InterfaceC56098Rvo;
import p000X.OZ0;

/* loaded from: classes7.dex */
public final class LyricsEntrySerializer implements C47R {
    public static final LyricsEntrySerializer A00 = new LyricsEntrySerializer();
    public static final SerialDescriptor A01 = AbstractC51136Okk.A00("lyrics", HLC.A00);

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        Long lValueOf = null;
        Long lValueOf2 = null;
        String strAND = null;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            if (iAMp == -1) {
                if (lValueOf == null || lValueOf2 == null || strAND == null) {
                    throw new C79363mS("Missing field");
                }
                LyricsEntry lyricsEntry = new LyricsEntry(lValueOf.longValue(), lValueOf2.longValue(), strAND);
                interfaceC56098RvoABN.ARV(serialDescriptor);
                return lyricsEntry;
            }
            if (iAMp == 0) {
                lValueOf = Long.valueOf(interfaceC56098RvoABN.AN4(serialDescriptor, 0));
            } else if (iAMp == 1) {
                lValueOf2 = Long.valueOf(interfaceC56098RvoABN.AN4(serialDescriptor, 1));
            } else {
                if (iAMp != 2) {
                    throw new C79363mS(AbstractC10760Rg.A0V("Unexpected index ", iAMp));
                }
                strAND = interfaceC56098RvoABN.AND(serialDescriptor, 2);
            }
        }
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public SerialDescriptor getDescriptor() {
        return A01;
    }

    @Override // p000X.InterfaceC874545e
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        LyricsEntry lyricsEntry = (LyricsEntry) obj;
        boolean zA0Q = C24750yX.A0Q(0, encoder, lyricsEntry);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        oz0ABO.AR3(serialDescriptor, 0, lyricsEntry.A01);
        oz0ABO.AR3(serialDescriptor, zA0Q ? 1 : 0, lyricsEntry.A00);
        oz0ABO.ARA(lyricsEntry.A02, serialDescriptor, 2);
        oz0ABO.ARW();
    }
}
