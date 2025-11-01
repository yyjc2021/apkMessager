package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.OxZ */
/* loaded from: classes10.dex */
public final class C51680OxZ extends RBB {
    public final Context A00;
    public final FbUserSession A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C51680OxZ(Context context, FbUserSession fbUserSession, QXN qxn) {
        super(context, qxn, true);
        C24750yX.A0H(fbUserSession, 1, context);
        this.A01 = fbUserSession;
        this.A00 = context;
    }
}
