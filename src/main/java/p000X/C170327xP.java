package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.lang.ref.WeakReference;

/* renamed from: X.7xP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C170327xP {
    public final C0X0 A00;
    public final C273418w A01 = C273318u.A00(81947);
    public final ThreadKey A02;
    public final WeakReference A03;
    public final FbUserSession A04;

    public C170327xP(Context context, C0X0 c0x0, FbUserSession fbUserSession, ThreadKey threadKey) {
        this.A04 = fbUserSession;
        this.A02 = threadKey;
        this.A00 = c0x0;
        this.A03 = new WeakReference(context);
    }
}
