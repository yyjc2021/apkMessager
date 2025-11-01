package p000X;

import com.bloks.components.bkcomponentsvideo.subtitle.BKBloksSubtitlePlugin;

/* loaded from: classes8.dex */
public final class KU1 implements Runnable {
    public static final String __redex_internal_original_name = "BKBloksSubtitlePlugin$loadSubtitles$1";
    public final /* synthetic */ BKBloksSubtitlePlugin A00;
    public final /* synthetic */ C40798JSx A01;

    public KU1(BKBloksSubtitlePlugin bKBloksSubtitlePlugin, C40798JSx c40798JSx) {
        this.A00 = bKBloksSubtitlePlugin;
        this.A01 = c40798JSx;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A00.A0H.onSuccess(this.A01);
    }
}
