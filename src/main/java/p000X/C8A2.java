package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.regex.Pattern;

/* renamed from: X.8A2 */
/* loaded from: classes5.dex */
public abstract class C8A2 {
    public static final Pattern A01 = Pattern.compile(":");
    public static final C273418w A00 = C273518x.A00(67425);

    public static final long A00(String str) {
        ThreadKey threadKeyA01 = A01(str);
        if (((ThreadKey.A0r(threadKeyA01) || ThreadKey.A0a(threadKeyA01)) && ((C54182bI) C273418w.A0D(A00)).A00(threadKeyA01)) || threadKeyA01.A19()) {
            return threadKeyA01.A0x();
        }
        throw AnonymousClass001.A0P("Method called from unsupported thread");
    }

    public static final ThreadKey A01(String str) {
        ThreadKey threadKeyA0Q = ThreadKey.A0Q(str, true);
        if (threadKeyA0Q != null) {
            return threadKeyA0Q;
        }
        throw AnonymousClass001.A0P("Thread Key is not serialized correctly");
    }
}
