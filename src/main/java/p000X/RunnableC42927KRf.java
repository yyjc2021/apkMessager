package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.media.viewer.fragment.mediaview.MediaViewFragment;
import com.facebook.messaging.photos.service.MediaMessageItem;

/* renamed from: X.KRf, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC42927KRf implements Runnable {
    public static final String __redex_internal_original_name = "MediaViewFragment$maybeUpdateMediaItemWithLatestImageUrl$1";
    public final /* synthetic */ MediaViewFragment A00;

    public RunnableC42927KRf(MediaViewFragment mediaViewFragment) {
        this.A00 = mediaViewFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        MediaViewFragment mediaViewFragment = this.A00;
        C40995JaQ c40995JaQ = mediaViewFragment.A0I;
        if (c40995JaQ == null) {
            str = "mediaViewPagerController";
        } else {
            MediaMessageItem mediaMessageItemA03 = c40995JaQ.A03();
            AA5 aa5 = mediaViewFragment.A0Q;
            if (aa5 == null) {
                str = "photoMessageRefreshLoader";
            } else {
                FbUserSession fbUserSession = mediaViewFragment.A0A;
                if (fbUserSession != null) {
                    aa5.A00(fbUserSession, mediaMessageItemA03);
                    return;
                }
                str = "fbUserSession";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
