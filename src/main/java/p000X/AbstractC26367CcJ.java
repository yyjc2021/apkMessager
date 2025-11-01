package p000X;

import com.facebook.messaging.data.repository.sharedmedia.ThreadKeyAndMedia;
import com.facebook.messaging.model.threadkey.ThreadKey;
import redex.C$StoreFenceHelper;

/* renamed from: X.CcJ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26367CcJ {
    public static final ThreadKeyAndMedia A00(ThreadKey threadKey, String str) {
        C2N6.A07(str, "mediaType");
        C2N6.A07(threadKey, "threadKey");
        ThreadKeyAndMedia threadKeyAndMedia = new ThreadKeyAndMedia();
        C2N6.A07(str, "mediaType");
        threadKeyAndMedia.A01 = str;
        C2N6.A07(threadKey, "threadKey");
        threadKeyAndMedia.A00 = threadKey;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return threadKeyAndMedia;
    }
}
