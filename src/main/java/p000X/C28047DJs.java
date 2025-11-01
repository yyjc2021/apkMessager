package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.DJs, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28047DJs implements U9R {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C27498CwB A02;
    public final /* synthetic */ C24735Bka A03;

    public C28047DJs(Context context, FbUserSession fbUserSession, C27498CwB c27498CwB, C24735Bka c24735Bka) {
        this.A03 = c24735Bka;
        this.A01 = fbUserSession;
        this.A00 = context;
        this.A02 = c27498CwB;
    }

    @Override // p000X.U9R
    public void onFailure(Throwable th) {
        this.A02.A00(this.A01, this.A00);
    }

    @Override // p000X.U9R
    public void onSuccess() {
        this.A02.A00(this.A01, this.A00);
    }
}
