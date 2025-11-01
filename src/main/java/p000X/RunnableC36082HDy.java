package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.base.Preconditions;

/* renamed from: X.HDy, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC36082HDy implements Runnable {
    public static final String __redex_internal_original_name = "MontageViewerPhotoController$1$1";
    public final /* synthetic */ HzD A00;
    public final /* synthetic */ C4LF A01;
    public final /* synthetic */ String A02;

    public RunnableC36082HDy(HzD hzD, C4LF c4lf, String str) {
        this.A00 = hzD;
        this.A02 = str;
        this.A01 = c4lf;
    }

    @Override // java.lang.Runnable
    public void run() {
        F1R f1r = (F1R) this.A00.A00;
        Preconditions.checkNotNull(f1r.A05);
        f1r.A07.get();
        FbUserSession fbUserSession = f1r.A03;
        String str = this.A02;
        EnumC54922cc enumC54922cc = EnumC54922cc.A03;
        C4LF c4lf = this.A01;
        int height = c4lf.getHeight();
        int width = c4lf.getWidth();
        int height2 = f1r.A05.getHeight();
        int width2 = f1r.A05.getWidth();
        C62112rg c62112rgA0A = C18O.A0A(C18P.A0J(fbUserSession), "messenger_stories_media_quality");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("media_id", str);
            c62112rgA0A.A7f("media_type", enumC54922cc.toString());
            c62112rgA0A.A6X(AbstractC93724aA.A00(1700), ECH.A0t(c62112rgA0A, ECH.A0t(c62112rgA0A, ECH.A0t(c62112rgA0A, C18N.A0l(height), "media_height", width), "media_width", height2), AbstractC93724aA.A00(1699), width2));
            c62112rgA0A.Beo();
        }
    }
}
