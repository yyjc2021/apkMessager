package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes9.dex */
public final class OE4 implements Runnable {
    public static final String __redex_internal_original_name = "QuicksilverMatchPlayerController$intializeMatchFoundViewV2$3$run$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C46977MYw A01;
    public final /* synthetic */ C48738NPt A02;

    public OE4(FbUserSession fbUserSession, C46977MYw c46977MYw, C48738NPt c48738NPt) {
        this.A02 = c48738NPt;
        this.A00 = fbUserSession;
        this.A01 = c46977MYw;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC50565OYz interfaceC50565OYz;
        C48738NPt c48738NPt = this.A02;
        C48738NPt.A08(c48738NPt);
        C48738NPt.A02(this.A00, this.A01, c48738NPt);
        C48287Mye c48287Mye = c48738NPt.A07;
        if (c48287Mye != null) {
            LT8 lt8 = c48287Mye.A00;
            String str = lt8.A0S;
            if (str != null && (interfaceC50565OYz = lt8.A0L) != null) {
                NQ6 nq6 = lt8.A0F;
                interfaceC50565OYz.CsM(str, nq6 != null ? nq6.A0E() : null);
            }
            lt8.A0S = null;
        }
    }
}
