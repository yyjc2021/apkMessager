package p000X;

import com.facebook.presence.note.music.musicpicker.model.MusicData;
import com.facebook.presence.note.music.player.NotesMusicGrootComponent$Companion;
import java.util.TimerTask;

/* renamed from: X.Djy, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28980Djy extends TimerTask {
    public static final String __redex_internal_original_name = "MusicPickerComponent$createMusicRow$accessory$1$invoke$$inlined$schedule$1";
    public final /* synthetic */ C2JG A00;
    public final /* synthetic */ C2JG A01;
    public final /* synthetic */ C25114Bqh A02;

    public C28980Djy(C2JG c2jg, C2JG c2jg2, C25114Bqh c25114Bqh) {
        this.A02 = c25114Bqh;
        this.A00 = c2jg;
        this.A01 = c2jg2;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        C2JG c2jg = this.A00;
        C2JG c2jg2 = this.A01;
        MusicData musicData = (MusicData) c2jg.A00();
        if (musicData != null) {
            NotesMusicGrootComponent$Companion.A02(musicData);
        }
        c2jg2.A02();
        c2jg.A03(null);
    }
}
