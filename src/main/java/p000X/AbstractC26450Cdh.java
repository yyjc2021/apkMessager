package p000X;

import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.presence.note.music.musicpicker.model.MusicData;
import com.facebook.presence.note.music.snippeteditor.MusicNotesSnippetEditorFragment;
import kotlin.jvm.functions.Function3;

/* renamed from: X.Cdh, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26450Cdh {
    public static final void A00(C0X0 c0x0, C42041JuR c42041JuR, MusicData musicData, Function3 function3, long j, long j2) {
        C18O.A1N(c42041JuR, 0, function3);
        c42041JuR.A0b();
        c42041JuR.A0c();
        if (musicData != null) {
            C33331bj c33331bj = BaseMigBottomSheetDialogFragment.A00;
            C29674DwT c29674DwT = new C29674DwT(c42041JuR, 13);
            MusicNotesSnippetEditorFragment musicNotesSnippetEditorFragmentA00 = AbstractC26551CfZ.A00(null, null, null, musicData, C0RG.A00, Long.valueOf(j2), c29674DwT, function3, j, false, false);
            if (c0x0 == null || c0x0.A0a("MusicNotesSnippetEditorComponent") != null) {
                return;
            }
            musicNotesSnippetEditorFragmentA00.A0x(c0x0, "MusicNotesSnippetEditorComponent");
        }
    }
}
