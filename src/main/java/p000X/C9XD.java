package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.9XD, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9XD extends AbstractC188148tm {
    public final FbUserSession A00;
    public final ThreadKey A01;
    public final MigColorScheme A02;
    public final boolean A03;

    @NeverInline
    public C9XD(FbUserSession fbUserSession, ThreadKey threadKey, MigColorScheme migColorScheme, boolean z) {
        C18Q.A0W(fbUserSession, migColorScheme, threadKey);
        this.A00 = fbUserSession;
        this.A02 = migColorScheme;
        this.A01 = threadKey;
        this.A03 = z;
    }
}
