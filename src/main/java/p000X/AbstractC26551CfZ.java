package p000X;

import android.os.Bundle;
import com.facebook.base.activity.parcel.OpaqueParcelable;
import com.facebook.presence.note.music.lyrics.LyricsEntry;
import com.facebook.presence.note.music.musicpicker.model.MusicData;
import com.facebook.presence.note.music.snippeteditor.MusicNotesSnippetEditorFragment;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;

/* renamed from: X.CfZ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26551CfZ {
    public static final MusicNotesSnippetEditorFragment A00(EnumC81693qi enumC81693qi, EnumC131656Hr enumC131656Hr, LyricsEntry lyricsEntry, MusicData musicData, Integer num, Long l, Function0 function0, Function3 function3, long j, boolean z, boolean z2) {
        C24750yX.A0G(num, 10);
        MusicNotesSnippetEditorFragment musicNotesSnippetEditorFragment = new MusicNotesSnippetEditorFragment();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("arg_music_data", new OpaqueParcelable(musicData));
        bundleA0G.putLong("arg_snippet_duration_ms", j);
        bundleA0G.putBoolean("arg_can_select_lyrics", z);
        if (l != null) {
            bundleA0G.putLong("arg_start_time_ms", l.longValue());
        }
        bundleA0G.putParcelable("arg_pre_selected_lyrics", AbstractC08260Ek.A00(lyricsEntry));
        bundleA0G.putBoolean("arg_edit_mode", z2);
        bundleA0G.putSerializable("arg_original_entrypoint", enumC131656Hr);
        bundleA0G.putSerializable("arg_action_context_button_entrypoint", enumC81693qi);
        bundleA0G.putInt("arg_product", num.intValue());
        musicNotesSnippetEditorFragment.setArguments(bundleA0G);
        musicNotesSnippetEditorFragment.A07 = function3;
        musicNotesSnippetEditorFragment.A06 = function0;
        return musicNotesSnippetEditorFragment;
    }
}
