package p000X;

import android.content.Context;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.note.music.snippeteditor.MusicNotesLyricsEditorComponent$LyricsLayoutManager;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bzy, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25646Bzy extends C44141wo {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ C27541Cwy A01;
    public final /* synthetic */ C1075453g A02;
    public final /* synthetic */ C1075453g A03;
    public final /* synthetic */ C25176Brh A04;
    public final /* synthetic */ List A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25646Bzy(Context context, C27541Cwy c27541Cwy, C1075453g c1075453g, C1075453g c1075453g2, C25176Brh c25176Brh, List list, int i, boolean z, boolean z2) {
        super(context, i, z, z2);
        this.A00 = context;
        this.A04 = c25176Brh;
        this.A05 = list;
        this.A03 = c1075453g;
        this.A01 = c27541Cwy;
        this.A02 = c1075453g2;
    }

    @Override // p000X.C44141wo, p000X.AnonymousClass476
    public AbstractC882949k Avr() {
        Context context = this.A00;
        C24750yX.A0F(context);
        C25176Brh c25176Brh = this.A04;
        MigColorScheme migColorScheme = c25176Brh.A01;
        int iA05 = C25176Brh.A05(c25176Brh.A02, c25176Brh);
        List list = this.A05;
        C1075453g c1075453g = this.A03;
        C27541Cwy c27541Cwy = this.A01;
        C1075453g c1075453g2 = this.A02;
        C29978E3t c29978E3tA00 = C29978E3t.A00(c1075453g2, c25176Brh, 21);
        C29978E3t c29978E3tA002 = C29978E3t.A00(c1075453g2, c25176Brh, 22);
        C24750yX.A0G(context, 1);
        AbstractC22363AkO.A0u(2, migColorScheme, list, c1075453g, c27541Cwy);
        MusicNotesLyricsEditorComponent$LyricsLayoutManager musicNotesLyricsEditorComponent$LyricsLayoutManager = new MusicNotesLyricsEditorComponent$LyricsLayoutManager(context, 1, false);
        musicNotesLyricsEditorComponent$LyricsLayoutManager.A03 = migColorScheme;
        musicNotesLyricsEditorComponent$LyricsLayoutManager.A00 = iA05;
        musicNotesLyricsEditorComponent$LyricsLayoutManager.A04 = list;
        musicNotesLyricsEditorComponent$LyricsLayoutManager.A02 = c1075453g;
        musicNotesLyricsEditorComponent$LyricsLayoutManager.A01 = c27541Cwy;
        musicNotesLyricsEditorComponent$LyricsLayoutManager.A06 = c29978E3tA00;
        musicNotesLyricsEditorComponent$LyricsLayoutManager.A05 = c29978E3tA002;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return musicNotesLyricsEditorComponent$LyricsLayoutManager;
    }
}
