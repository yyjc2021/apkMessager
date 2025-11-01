package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;

/* renamed from: X.8Mq */
/* loaded from: classes5.dex */
public final class C176648Mq {
    public final C49Y A00;
    public final C8ND A01;
    public final C176598Ml A02;
    public final C176658Mr A03;
    public final C0M4 A04;
    public final Context A05;
    public final FbUserSession A06;
    public final C59562n5 A07;

    public C176648Mq(FbUserSession fbUserSession) {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A05 = contextA00;
        this.A00 = (C49Y) C28231Dh.A01(contextA00, 65619);
        this.A04 = new C271818c(65733);
        this.A03 = (C176658Mr) AbstractC272018e.A05(66349);
        this.A07 = (C59562n5) AbstractC272018e.A05(67644);
        this.A06 = fbUserSession;
        this.A01 = (C8ND) C1C7.A04(fbUserSession, 66355);
        this.A02 = (C176598Ml) C1C7.A04(fbUserSession, 66432);
    }
}
