package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.Nhv */
/* loaded from: classes9.dex */
public final class C49171Nhv implements InterfaceC876346d {
    public OY3 A00;
    public InterfaceC50551OYc A01;
    public InterfaceC50459OTr A02;
    public OWL A03;
    public OWM A04;

    @Override // p000X.InterfaceC876346d
    public MMV getExtraFileFromWorkerThread(FbUserSession fbUserSession, File file) throws IOException {
        Map mapB1J;
        OY3 oy3;
        C24750yX.A0G(file, 1);
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        OWL owl = this.A03;
        if (owl != null) {
            C03R c03rB5L = owl.B5L();
            if (AnonymousClass001.A01(c03rB5L.first) + AnonymousClass001.A01(c03rB5L.second) > 0 && (oy3 = this.A00) != null) {
                LinkedHashMap linkedHashMapA102 = C18N.A10();
                OWL owl2 = this.A03;
                if (owl2 != null) {
                    linkedHashMapA102.put("has_audio", Boolean.valueOf(owl2.BRD()));
                    C03R c03rB5L2 = owl2.B5L();
                    linkedHashMapA102.put("photo_count", c03rB5L2.first);
                    linkedHashMapA102.put("video_count", c03rB5L2.second);
                }
                linkedHashMapA10.put("attachment", C05A.A07(AbstractC93754aD.A1b("video_attachment", linkedHashMapA102)));
                linkedHashMapA10.put("audio_muted", Boolean.valueOf(oy3.BVU()));
                linkedHashMapA10.put("has_manual_volume_adjustments", Boolean.valueOf(oy3.Bcg()));
                linkedHashMapA10.put("volume_percentage", Integer.valueOf(oy3.BOQ()));
                linkedHashMapA10.put("story_to_reel", Boolean.valueOf(oy3.Aua()));
            }
        }
        C03R c03rA17 = C18N.A17("media_context", linkedHashMapA10);
        LinkedHashMap linkedHashMapA103 = C18N.A10();
        InterfaceC50551OYc interfaceC50551OYc = this.A01;
        if (interfaceC50551OYc != null && interfaceC50551OYc.B1H() != null) {
            linkedHashMapA103.put(AbstractC76793hO.A00(191), interfaceC50551OYc.B1H());
            linkedHashMapA103.put("has_manual_volume_adjustments", interfaceC50551OYc.Bcf());
            linkedHashMapA103.put("volume_percentage", interfaceC50551OYc.BOR());
            linkedHashMapA103.put("music_start_time_sec", interfaceC50551OYc.B1L());
            linkedHashMapA103.put("music_end_time_sec", interfaceC50551OYc.B1G());
            linkedHashMapA103.put("sound_sync_applied", interfaceC50551OYc.BbL());
        }
        C03R c03rA172 = C18N.A17("music_context", linkedHashMapA103);
        LinkedHashMap linkedHashMapA104 = C18N.A10();
        InterfaceC50459OTr interfaceC50459OTr = this.A02;
        if (interfaceC50459OTr != null && (mapB1J = interfaceC50459OTr.B1J()) != null && !mapB1J.isEmpty()) {
            Iterator itA12 = AnonymousClass001.A12(mapB1J);
            while (itA12.hasNext()) {
                AbstractC93754aD.A1Q(AnonymousClass001.A13(itA12), linkedHashMapA104);
            }
        }
        C03R c03rA173 = C18N.A17("music_picker_context", linkedHashMapA104);
        LinkedHashMap linkedHashMapA105 = C18N.A10();
        OWM owm = this.A04;
        if (owm != null && owm.BOR() != null) {
            linkedHashMapA105.put("has_manual_volume_adjustments", owm.Bcf());
            linkedHashMapA105.put("volume_percentage", owm.BOR());
        }
        LinkedHashMap linkedHashMapA07 = C05A.A07(c03rA17, c03rA172, c03rA173, C18N.A17("voice_over_context", linkedHashMapA105), C18N.A17("music_button_controller_context", C05A.A07(AbstractC93754aD.A1b("events", AbstractC12100Xa.A0m(AbstractC47499Mj8.A00)))));
        PrintWriter printWriter = new PrintWriter(file);
        try {
            printWriter.println(C37991kY.A00().A0T(linkedHashMapA07));
            printWriter.close();
            return LVP.A00;
        } finally {
        }
    }

    @Override // p000X.InterfaceC876346d
    public String getFilename() {
        return "creation_audio_information.txt";
    }

    @Override // p000X.InterfaceC876346d
    public /* synthetic */ boolean getShouldSendSynchronously__DO_NOT_USE_OR_YOU_WILL_GET_FIRED() {
        return false;
    }

    @Override // p000X.InterfaceC876346d
    public String getTag() {
        return "InspirationCreationAudioBugReportProvider";
    }

    @Override // p000X.InterfaceC876346d
    public boolean isMemoryIntensive() {
        return false;
    }

    @Override // p000X.InterfaceC876346d
    public boolean isUserIdentifiable() {
        return true;
    }

    @Override // p000X.InterfaceC876346d
    public void prepareDataForWriting(FbUserSession fbUserSession) {
    }
}
