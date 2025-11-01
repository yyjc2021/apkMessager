package p000X;

/* loaded from: classes5.dex */
public final class ASW implements Runnable {
    public static final String __redex_internal_original_name = "VideoStickerPlayerListenerImpl$onVideoStickerReadyToPlay$1";
    public final /* synthetic */ C6VJ A00;
    public final /* synthetic */ String A01;

    public ASW(C6VJ c6vj, String str) {
        this.A00 = c6vj;
        this.A01 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C6VJ c6vj = this.A00;
        c6vj.A00.Ce5(C6VJ.A00(c6vj), this.A01);
    }
}
