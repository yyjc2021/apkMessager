package p000X;

import com.facebook.presence.note.draft.MusicNoteDraftMetadata;
import com.facebook.presence.note.music.lyrics.LyricsEntry;
import com.facebook.presence.note.music.lyrics.LyricsEntrySerializer;
import com.facebook.presence.note.music.musicpicker.model.MusicData;
import com.facebook.presence.note.music.musicpicker.model.MusicDataSerializer;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import redex.C$StoreFenceHelper;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* renamed from: X.HHc */
/* loaded from: classes7.dex */
public final /* synthetic */ class C36163HHc implements C44E {
    public static final C36163HHc A00;
    public static final SerialDescriptor A01;

    static {
        C36163HHc c36163HHc = new C36163HHc();
        A00 = c36163HHc;
        C2WO c2woA0p = ECJ.A0p("com.facebook.presence.note.draft.MusicNoteDraftMetadata", c36163HHc, 3);
        c2woA0p.A00("music");
        c2woA0p.A00("selectedStartTimeMs");
        c2woA0p.A00("lyrics");
        A01 = c2woA0p;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        return new C47R[]{MusicDataSerializer.A00, C5IY.A01, AbstractC53297QAy.A00(LyricsEntrySerializer.A00)};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        MusicData musicData = null;
        long jAN4 = 0;
        int i = 0;
        LyricsEntry lyricsEntry = null;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            if (iAMp == -1) {
                interfaceC56098RvoABN.ARV(serialDescriptor);
                if (7 != (i & 7)) {
                    AbstractC33497Fqa.A00(serialDescriptor, i, 7);
                    throw C0RU.createAndThrow();
                }
                MusicNoteDraftMetadata musicNoteDraftMetadata = new MusicNoteDraftMetadata();
                musicNoteDraftMetadata.A02 = musicData;
                musicNoteDraftMetadata.A00 = jAN4;
                musicNoteDraftMetadata.A01 = lyricsEntry;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return musicNoteDraftMetadata;
            }
            if (iAMp == 0) {
                musicData = (MusicData) interfaceC56098RvoABN.AN8(MusicDataSerializer.A00, serialDescriptor, 0);
                i |= 1;
            } else if (iAMp == 1) {
                jAN4 = interfaceC56098RvoABN.AN4(serialDescriptor, 1);
                i |= 2;
            } else {
                if (iAMp != 2) {
                    throw C36256HLg.A00(iAMp);
                }
                lyricsEntry = (LyricsEntry) interfaceC56098RvoABN.AN6(LyricsEntrySerializer.A00, serialDescriptor, 2);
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
        MusicNoteDraftMetadata musicNoteDraftMetadata = (MusicNoteDraftMetadata) obj;
        boolean zA0Q = C24750yX.A0Q(0, encoder, musicNoteDraftMetadata);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        oz0ABO.AR6(musicNoteDraftMetadata.A02, MusicDataSerializer.A00, serialDescriptor, 0);
        oz0ABO.AR3(serialDescriptor, zA0Q ? 1 : 0, musicNoteDraftMetadata.A00);
        oz0ABO.AR5(musicNoteDraftMetadata.A01, LyricsEntrySerializer.A00, serialDescriptor, 2);
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
