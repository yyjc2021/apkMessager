package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes9.dex */
public final class OCH implements Runnable {
    public static final String __redex_internal_original_name = "SoundPlayer$8";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C1288265b A01;

    public OCH(FbUserSession fbUserSession, C1288265b c1288265b) {
        this.A01 = c1288265b;
        this.A00 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public void run() {
        C1288265b.A05(this.A01);
    }
}
