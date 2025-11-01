package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.Sjl */
/* loaded from: classes11.dex */
public final class C57254Sjl {
    public Context A00;
    public C1Ae A01;
    public C273418w A02;

    public final void A00() {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC93744aC.A0f(this.A01, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        Intent intentA08 = AnonymousClass001.A08("chat_heads_status_change");
        intentA08.putExtra("chat_heads", "close");
        ((C49Y) C273418w.A0D(this.A02)).Cur(intentA08);
    }
}
