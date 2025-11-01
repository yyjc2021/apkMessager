package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.7xO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C170317xO {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C170327xP A05;
    public final ThreadKey A06;
    public final Context A07;

    public C170317xO(Context context, C0X0 c0x0, FbUserSession fbUserSession, ThreadKey threadKey) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        C24750yX.A0G(threadKey, 3);
        this.A07 = context;
        this.A00 = fbUserSession;
        this.A06 = threadKey;
        this.A03 = AbstractC29061Hl.A02(fbUserSession, 66868);
        this.A02 = AbstractC29061Hl.A02(fbUserSession, 67751);
        this.A01 = AbstractC29061Hl.A02(fbUserSession, 67685);
        this.A04 = C273318u.A00(68492);
        this.A05 = new C170327xP(context, c0x0, fbUserSession, threadKey);
    }
}
