package p000X;

import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import kotlin.Deprecated;

/* renamed from: X.78y */
/* loaded from: classes4.dex */
public interface InterfaceC1519378y {
    @NeverInline
    static ThreadSummary A00(InterfaceC1519378y interfaceC1519378y) {
        return interfaceC1519378y.AiQ().A03;
    }

    C60U AiQ();

    @Deprecated(message = "Use [data]")
    MessagesCollection Azv();

    @Deprecated(message = "Use [data]")
    ImmutableList BBL();

    @Deprecated(message = "Use [data]")
    User BED();

    ThreadKey BIw();

    @Deprecated(message = "Use [data]")
    ThreadSummary BJ8();
}
