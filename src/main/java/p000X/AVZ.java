package p000X;

import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes5.dex */
public final class AVZ implements Runnable {
    public static final String __redex_internal_original_name = "MailboxSendBinder$sendMessageAsync$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C51R A02;
    public final /* synthetic */ C148566wF A03;
    public final /* synthetic */ InterfaceC164647mX A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ boolean A06;

    @NeverInline
    public AVZ(FbUserSession fbUserSession, C51R c51r, C148566wF c148566wF, InterfaceC164647mX interfaceC164647mX, String str, int i, boolean z) {
        this.A03 = c148566wF;
        this.A00 = i;
        this.A01 = fbUserSession;
        this.A04 = interfaceC164647mX;
        this.A06 = z;
        this.A05 = str;
        this.A02 = c51r;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C148566wF c148566wF = this.A03;
        int i = this.A00;
        FbUserSession fbUserSession = this.A01;
        InterfaceC164647mX interfaceC164647mX = this.A04;
        boolean z = this.A06;
        C148566wF.A00(fbUserSession, this.A02, c148566wF, interfaceC164647mX, this.A05, i, z);
    }
}
