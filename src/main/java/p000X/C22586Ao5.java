package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Ao5, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22586Ao5 {
    public final FbUserSession A00;
    public final C190488y4 A01;
    public final ThreadKey A02;

    @NeverInline
    public C22586Ao5(FbUserSession fbUserSession, C190488y4 c190488y4, ThreadKey threadKey) {
        C18Q.A0W(threadKey, c190488y4, fbUserSession);
        this.A02 = threadKey;
        this.A01 = c190488y4;
        this.A00 = fbUserSession;
    }
}
