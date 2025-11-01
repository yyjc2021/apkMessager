package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.NfS, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49036NfS implements InterfaceC50507OVy {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C37931kS A02;

    public C49036NfS(Context context, FbUserSession fbUserSession, C37931kS c37931kS) {
        this.A02 = c37931kS;
        this.A00 = context;
        this.A01 = fbUserSession;
    }

    @Override // p000X.InterfaceC50507OVy
    public void CY7(JT1 jt1) {
        Context context = this.A00;
        AbstractC36766Hcw.A02(context, jt1, AbstractC44889LAi.A00(context, this.A01), C44871L9k.A01, AnonymousClass001.A0w());
    }

    @Override // p000X.InterfaceC50507OVy
    public void onFailure(Throwable th) {
    }
}
