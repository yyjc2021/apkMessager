package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.67P, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C67P {
    public final C67R A00;
    public final C67Q A01 = (C67Q) AbstractC272018e.A05(68053);
    public final /* synthetic */ ThreadKey A02;

    public C67P(FbUserSession fbUserSession, ThreadKey threadKey) {
        this.A02 = threadKey;
        this.A00 = new C67R(fbUserSession, threadKey);
    }
}
