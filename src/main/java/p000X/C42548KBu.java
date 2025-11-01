package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.presence.note.music.musicpicker.model.MusicData;

/* renamed from: X.KBu, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42548KBu implements InterfaceC44276Ktx {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ JAX A01;
    public final /* synthetic */ MusicData A02;

    public C42548KBu(FbUserSession fbUserSession, JAX jax, MusicData musicData) {
        this.A01 = jax;
        this.A00 = fbUserSession;
        this.A02 = musicData;
    }

    @Override // p000X.InterfaceC44276Ktx
    public final void Csy(long j, long j2) {
        this.A01.A02(this.A00, this.A02, j, j2, true);
    }
}
