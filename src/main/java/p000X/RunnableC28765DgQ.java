package p000X;

import com.facebook.presence.note.music.musicpicker.model.MusicData;
import com.facebook.presence.note.music.player.NotesMusicGrootComponent$Companion;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.DgQ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28765DgQ implements Runnable {
    public static final String __redex_internal_original_name = "MusicPickerComponent$render$1$1";
    public final /* synthetic */ MusicData A00;
    public final /* synthetic */ boolean A01;

    @NeverInline
    public RunnableC28765DgQ(MusicData musicData, boolean z) {
        this.A00 = musicData;
        this.A01 = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MusicData musicData = this.A00;
        if (musicData == null || !this.A01) {
            return;
        }
        String strValueOf = String.valueOf(musicData.A01);
        Long l = musicData.A02;
        NotesMusicGrootComponent$Companion.A04(PlayerOrigin.A0m, strValueOf, l != null ? (int) l.longValue() : 0);
    }
}
