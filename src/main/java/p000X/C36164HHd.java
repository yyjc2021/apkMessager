package p000X;

import com.facebook.presence.api.model.GIFMetadata;
import com.facebook.presence.note.draft.MusicNoteDraftMetadata;
import com.facebook.presence.note.draft.NotesSavedDraft;
import java.util.List;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import redex.C$StoreFenceHelper;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* renamed from: X.HHd */
/* loaded from: classes7.dex */
public final /* synthetic */ class C36164HHd implements C44E {
    public static final C36164HHd A00;
    public static final SerialDescriptor A01;

    static {
        C36164HHd c36164HHd = new C36164HHd();
        A00 = c36164HHd;
        C2WO c2woA0p = ECJ.A0p("com.facebook.presence.note.draft.NotesSavedDraft", c36164HHd, 5);
        c2woA0p.A00("timestamp");
        c2woA0p.A00("noteText");
        c2woA0p.A00("gifNote");
        c2woA0p.A00("musicNote");
        c2woA0p.A00("mentions");
        A01 = c2woA0p;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        return new C47R[]{C5IY.A01, AbstractC53297QAy.A00(C5IV.A01), AbstractC53297QAy.A00(HH2.A00), AbstractC53297QAy.A00(C36163HHc.A00), AbstractC53297QAy.A00(NotesSavedDraft.A05[4])};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        C47R[] c47rArr = NotesSavedDraft.A05;
        String strA0j = null;
        List list = null;
        long jAN4 = 0;
        int i = 0;
        GIFMetadata gIFMetadata = null;
        MusicNoteDraftMetadata musicNoteDraftMetadata = null;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            if (iAMp == -1) {
                interfaceC56098RvoABN.ARV(serialDescriptor);
                if (31 != (i & 31)) {
                    AbstractC33497Fqa.A00(serialDescriptor, i, 31);
                    throw C0RU.createAndThrow();
                }
                NotesSavedDraft notesSavedDraft = new NotesSavedDraft();
                notesSavedDraft.A00 = jAN4;
                notesSavedDraft.A03 = strA0j;
                notesSavedDraft.A01 = gIFMetadata;
                notesSavedDraft.A02 = musicNoteDraftMetadata;
                notesSavedDraft.A04 = list;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return notesSavedDraft;
            }
            if (iAMp == 0) {
                jAN4 = interfaceC56098RvoABN.AN4(serialDescriptor, 0);
                i |= 1;
            } else if (iAMp == 1) {
                strA0j = ECJ.A0j(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 1);
                i |= 2;
            } else if (iAMp == 2) {
                gIFMetadata = (GIFMetadata) interfaceC56098RvoABN.AN6(HH2.A00, serialDescriptor, 2);
                i |= 4;
            } else if (iAMp == 3) {
                musicNoteDraftMetadata = (MusicNoteDraftMetadata) interfaceC56098RvoABN.AN6(C36163HHc.A00, serialDescriptor, 3);
                i |= 8;
            } else {
                if (iAMp != 4) {
                    throw C36256HLg.A00(iAMp);
                }
                list = (List) interfaceC56098RvoABN.AN6(c47rArr[4], serialDescriptor, 4);
                i |= 16;
            }
        }
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public final SerialDescriptor getDescriptor() {
        return A01;
    }

    @Override // p000X.InterfaceC874545e
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        NotesSavedDraft notesSavedDraft = (NotesSavedDraft) obj;
        boolean zA0Q = C24750yX.A0Q(0, encoder, notesSavedDraft);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        C47R[] c47rArr = NotesSavedDraft.A05;
        oz0ABO.AR3(serialDescriptor, 0, notesSavedDraft.A00);
        oz0ABO.AR5(notesSavedDraft.A03, C5IV.A01, serialDescriptor, zA0Q ? 1 : 0);
        oz0ABO.AR5(notesSavedDraft.A01, HH2.A00, serialDescriptor, 2);
        oz0ABO.AR5(notesSavedDraft.A02, C36163HHc.A00, serialDescriptor, 3);
        oz0ABO.AR5(notesSavedDraft.A04, c47rArr[4], serialDescriptor, 4);
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
