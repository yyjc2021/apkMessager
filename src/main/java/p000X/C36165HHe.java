package p000X;

import com.facebook.presence.note.music.lyrics.LyricsEntry;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import redex.C$StoreFenceHelper;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* renamed from: X.HHe, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final /* synthetic */ class C36165HHe implements C44E {
    public static final C36165HHe A00;
    public static final SerialDescriptor A01;

    static {
        C36165HHe c36165HHe = new C36165HHe();
        A00 = c36165HHe;
        C2WO c2woA0p = ECJ.A0p("com.facebook.presence.note.music.lyrics.LyricsEntry", c36165HHe, 3);
        c2woA0p.A00("startTimeMs");
        c2woA0p.A00("endTimeMs");
        c2woA0p.A00("text");
        A01 = c2woA0p;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        C5IY c5iy = C5IY.A01;
        return new C47R[]{c5iy, c5iy, C5IV.A01};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        String strAND = null;
        long jAN4 = 0;
        long jAN42 = 0;
        int i = 0;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            if (iAMp == -1) {
                interfaceC56098RvoABN.ARV(serialDescriptor);
                if (7 != (i & 7)) {
                    AbstractC33497Fqa.A00(serialDescriptor, i, 7);
                    throw C0RU.createAndThrow();
                }
                LyricsEntry lyricsEntry = new LyricsEntry();
                lyricsEntry.A01 = jAN42;
                lyricsEntry.A00 = jAN4;
                lyricsEntry.A02 = strAND;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return lyricsEntry;
            }
            if (iAMp == 0) {
                jAN42 = interfaceC56098RvoABN.AN4(serialDescriptor, 0);
                i |= 1;
            } else if (iAMp == 1) {
                jAN4 = interfaceC56098RvoABN.AN4(serialDescriptor, 1);
                i |= 2;
            } else {
                if (iAMp != 2) {
                    throw C36256HLg.A00(iAMp);
                }
                strAND = interfaceC56098RvoABN.AND(serialDescriptor, 2);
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
        LyricsEntry lyricsEntry = (LyricsEntry) obj;
        boolean zA0Q = C24750yX.A0Q(0, encoder, lyricsEntry);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        oz0ABO.AR3(serialDescriptor, 0, lyricsEntry.A01);
        oz0ABO.AR3(serialDescriptor, zA0Q ? 1 : 0, lyricsEntry.A00);
        oz0ABO.ARA(lyricsEntry.A02, serialDescriptor, 2);
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
