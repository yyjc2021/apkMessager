package p000X;

import com.facebook.video.player.RichVideoPlayer;
import java.lang.ref.WeakReference;

/* renamed from: X.ANz, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21471ANz implements InterfaceC22209Ahk {
    public WeakReference A00;

    @Override // p000X.InterfaceC22209Ahk
    public void Bn3() {
        RichVideoPlayer richVideoPlayer;
        WeakReference weakReference = this.A00;
        if (weakReference == null || (richVideoPlayer = (RichVideoPlayer) weakReference.get()) == null) {
            return;
        }
        richVideoPlayer.Cgd(EnumC105054wK.A09);
    }

    @Override // p000X.InterfaceC22209Ahk
    public void Brl(RichVideoPlayer richVideoPlayer) {
        richVideoPlayer.A0U(true);
        this.A00 = AbstractC93734aB.A1C(richVideoPlayer);
    }

    @Override // p000X.InterfaceC22209Ahk
    public void C1M() {
        RichVideoPlayer richVideoPlayer;
        WeakReference weakReference = this.A00;
        if (weakReference == null || (richVideoPlayer = (RichVideoPlayer) weakReference.get()) == null) {
            return;
        }
        richVideoPlayer.ChJ(EnumC105054wK.A09);
    }

    @Override // p000X.InterfaceC22209Ahk
    public void Cc3() {
        this.A00 = null;
    }
}
