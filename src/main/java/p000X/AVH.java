package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes5.dex */
public final class AVH implements Runnable {
    public static final String __redex_internal_original_name = "RemoteEffectSharedStateImpl$downloadAndApplyPeerSharedEffect$1";
    public final /* synthetic */ long A00;
    public final /* synthetic */ C175468Ha A01;
    public final /* synthetic */ Integer A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;

    public AVH(C175468Ha c175468Ha, Integer num, String str, String str2, String str3, long j) {
        this.A01 = c175468Ha;
        this.A04 = str;
        this.A03 = str2;
        this.A02 = num;
        this.A05 = str3;
        this.A00 = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C175468Ha c175468Ha = this.A01;
        A14 a14 = (A14) C273418w.A0D(c175468Ha.A0D);
        FbUserSession fbUserSession = c175468Ha.A00;
        String str = this.A04;
        String str2 = this.A03;
        A14.A00(fbUserSession, new C21146AAc(c175468Ha, this.A02, str2, this.A05, this.A00), a14, null, str, str2, false);
    }
}
