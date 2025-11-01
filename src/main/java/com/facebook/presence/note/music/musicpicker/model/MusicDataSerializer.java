package com.facebook.presence.note.music.musicpicker.model;

import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import p000X.AbstractC10760Rg;
import p000X.AbstractC51136Okk;
import p000X.C24750yX;
import p000X.C47R;
import p000X.C79363mS;
import p000X.HLD;
import p000X.InterfaceC56098Rvo;
import p000X.OZ0;

/* loaded from: classes7.dex */
public final class MusicDataSerializer implements C47R {
    public static final MusicDataSerializer A00 = new MusicDataSerializer();
    public static final SerialDescriptor A01 = AbstractC51136Okk.A00("musicData", HLD.A00);

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        Long lValueOf = null;
        String strAND = null;
        Long lValueOf2 = null;
        String strAND2 = null;
        String strAND3 = null;
        String strAND4 = null;
        String strAND5 = null;
        Long lValueOf3 = null;
        Long lValueOf4 = null;
        Long lValueOf5 = null;
        String strAND6 = null;
        String strAND7 = null;
        boolean zAMi = false;
        boolean zAMi2 = false;
        boolean zAMi3 = false;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            switch (iAMp) {
                case -1:
                    if (lValueOf == null || strAND == null || strAND2 == null || strAND3 == null || strAND5 == null || lValueOf2 == null || strAND6 == null) {
                        throw new C79363mS("Missing field");
                    }
                    MusicData musicData = new MusicData(lValueOf3, lValueOf4, lValueOf5, strAND, strAND2, strAND3, strAND4, strAND5, strAND6, strAND7, null, lValueOf.longValue(), lValueOf2.longValue(), zAMi, zAMi2, zAMi3);
                    interfaceC56098RvoABN.ARV(serialDescriptor);
                    return musicData;
                case 0:
                    lValueOf = Long.valueOf(interfaceC56098RvoABN.AN4(serialDescriptor, 0));
                    break;
                case 1:
                    strAND = interfaceC56098RvoABN.AND(serialDescriptor, 1);
                    break;
                case 2:
                    strAND2 = interfaceC56098RvoABN.AND(serialDescriptor, 2);
                    break;
                case 3:
                    strAND3 = interfaceC56098RvoABN.AND(serialDescriptor, 3);
                    break;
                case 4:
                    strAND4 = interfaceC56098RvoABN.AND(serialDescriptor, 4);
                    break;
                case 5:
                    strAND5 = interfaceC56098RvoABN.AND(serialDescriptor, 5);
                    break;
                case 6:
                    lValueOf3 = Long.valueOf(interfaceC56098RvoABN.AN4(serialDescriptor, 6));
                    break;
                case 7:
                    lValueOf4 = Long.valueOf(interfaceC56098RvoABN.AN4(serialDescriptor, 7));
                    break;
                case 8:
                    lValueOf5 = Long.valueOf(interfaceC56098RvoABN.AN4(serialDescriptor, 8));
                    break;
                case 9:
                    lValueOf2 = Long.valueOf(interfaceC56098RvoABN.AN4(serialDescriptor, 9));
                    break;
                case 10:
                    strAND6 = interfaceC56098RvoABN.AND(serialDescriptor, 10);
                    break;
                case 11:
                    zAMi = interfaceC56098RvoABN.AMi(serialDescriptor, 11);
                    break;
                case 12:
                    zAMi2 = interfaceC56098RvoABN.AMi(serialDescriptor, 12);
                    break;
                case 13:
                    strAND7 = interfaceC56098RvoABN.AND(serialDescriptor, 13);
                    break;
                case 14:
                    zAMi3 = interfaceC56098RvoABN.AMi(serialDescriptor, 14);
                    break;
                default:
                    throw new C79363mS(AbstractC10760Rg.A0V("Unexpected index ", iAMp));
            }
        }
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public SerialDescriptor getDescriptor() {
        return A01;
    }

    @Override // p000X.InterfaceC874545e
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        MusicData musicData = (MusicData) obj;
        boolean zA0Q = C24750yX.A0Q(0, encoder, musicData);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        oz0ABO.AR3(serialDescriptor, 0, musicData.A01);
        oz0ABO.ARA(musicData.A0C, serialDescriptor, zA0Q ? 1 : 0);
        oz0ABO.ARA(musicData.A0B, serialDescriptor, 2);
        oz0ABO.ARA(musicData.A09, serialDescriptor, 3);
        String str = musicData.A08;
        if (str != null) {
            oz0ABO.ARA(str, serialDescriptor, 4);
        }
        oz0ABO.ARA(musicData.A0A, serialDescriptor, 5);
        Long l = musicData.A02;
        if (l != null) {
            oz0ABO.AR3(serialDescriptor, 6, l.longValue());
        }
        Long l2 = musicData.A03;
        if (l2 != null) {
            oz0ABO.AR3(serialDescriptor, 7, l2.longValue());
        }
        Long l3 = musicData.A04;
        if (l3 != null) {
            oz0ABO.AR3(serialDescriptor, 8, l3.longValue());
        }
        oz0ABO.AR3(serialDescriptor, 9, musicData.A00);
        oz0ABO.ARA(musicData.A07, serialDescriptor, 10);
        oz0ABO.AQs(serialDescriptor, 11, musicData.A0E);
        oz0ABO.AQs(serialDescriptor, 12, musicData.A0D);
        String str2 = musicData.A05;
        if (str2 != null) {
            oz0ABO.ARA(str2, serialDescriptor, 13);
        }
        oz0ABO.AQs(serialDescriptor, 14, musicData.A0F);
        oz0ABO.ARW();
    }
}
