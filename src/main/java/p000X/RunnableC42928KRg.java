package p000X;

import com.facebook.messaging.media.viewer.fragment.mediaview.MediaViewFragment;

/* renamed from: X.KRg, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC42928KRg implements Runnable {
    public static final String __redex_internal_original_name = "MediaViewFragment$videoPlaybackDelayRunnable$1";
    public final /* synthetic */ MediaViewFragment A00;

    public RunnableC42928KRg(MediaViewFragment mediaViewFragment) {
        this.A00 = mediaViewFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MediaViewFragment mediaViewFragment = this.A00;
        MediaViewFragment.A0E(mediaViewFragment);
        C40995JaQ c40995JaQ = mediaViewFragment.A0I;
        if (c40995JaQ == null) {
            C24750yX.A0O("mediaViewPagerController");
            throw C0RU.createAndThrow();
        }
        c40995JaQ.A04();
        C27638Cz5 c27638Cz5 = mediaViewFragment.A0M;
        if (c27638Cz5 != null) {
            c27638Cz5.A02();
        }
        J7l j7l = mediaViewFragment.A0U;
        if (j7l != null) {
            j7l.A00(true);
        }
    }
}
