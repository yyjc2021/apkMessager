package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableSet;
import java.util.concurrent.LinkedBlockingQueue;

/* loaded from: classes8.dex */
public final class J7k {
    public Context A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public C0M4 A07;
    public JQE A08;
    public ImmutableSet A09;
    public LinkedBlockingQueue A0A;

    public void A00(FbUserSession fbUserSession) {
        this.A02.get();
        Context context = this.A00;
        new C197199Qs(fbUserSession, context).AEA();
        ((HTL) this.A06.get()).A0k(context, fbUserSession).AEA();
        ((C186188pa) this.A03.get()).A05(context, fbUserSession).AEA();
    }
}
