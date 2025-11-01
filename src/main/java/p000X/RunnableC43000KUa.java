package p000X;

import android.content.res.Configuration;
import com.facebook.messaging.photos.service.MediaMessageItem;
import redex.C$StoreFenceHelper;

/* renamed from: X.KUa, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43000KUa implements Runnable {
    public static final String __redex_internal_original_name = "MediaViewFragment$onConfigurationChanged$1";
    public final /* synthetic */ Configuration A00;
    public final /* synthetic */ MediaMessageItem A01;

    public RunnableC43000KUa(Configuration configuration, MediaMessageItem mediaMessageItem) {
        this.A01 = mediaMessageItem;
        this.A00 = configuration;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C54054QnB c54054QnBA00 = C54054QnB.A00();
        MediaMessageItem mediaMessageItem = this.A01;
        int iB3h = mediaMessageItem.B3h();
        int iB3e = mediaMessageItem.B3e();
        int i = this.A00.orientation;
        J4K j4k = new J4K();
        j4k.A02 = iB3h;
        j4k.A01 = iB3e;
        j4k.A00 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c54054QnBA00.A05(j4k);
    }
}
