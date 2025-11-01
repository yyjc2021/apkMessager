package p000X;

import com.facebook.common.stringformat.StringFormatUtil;

/* loaded from: classes5.dex */
public final class AT9 implements Runnable {
    public static final String __redex_internal_original_name = "VideoPlayerWarmupUtil$warmUpVideoPlayer$1";
    public final /* synthetic */ C189248vp A00;
    public final /* synthetic */ Runnable A01;

    public AT9(C189248vp c189248vp, Runnable runnable) {
        this.A00 = c189248vp;
        this.A01 = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC89564Ft interfaceC89564Ft = (InterfaceC89564Ft) C273418w.A0D(this.A00.A04);
        C468724i c468724i = InterfaceC89564Ft.A00;
        c468724i.A04 = StringFormatUtil.formatStrLocaleSafe("FeedPlayerWarmup", C18N.A1Z());
        c468724i.A05 = "FeedPlayerWarmup";
        c468724i.A03 = this.A01;
        c468724i.A01(AnonymousClass244.A0B, AnonymousClass244.A0L, AnonymousClass244.A0Y, AnonymousClass244.A0F);
        C467223t.A00((C467223t) interfaceC89564Ft, c468724i.A00(), true);
    }
}
