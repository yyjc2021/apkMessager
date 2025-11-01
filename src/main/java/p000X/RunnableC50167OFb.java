package p000X;

import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.OFb, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50167OFb implements Runnable {
    public static final String __redex_internal_original_name = "SoundPlayer$3";
    public final /* synthetic */ float A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ int A02;
    public final /* synthetic */ FbUserSession A03;
    public final /* synthetic */ C1288265b A04;

    @NeverInline
    public RunnableC50167OFb(FbUserSession fbUserSession, C1288265b c1288265b, float f, int i, int i2) {
        this.A04 = c1288265b;
        this.A03 = fbUserSession;
        this.A02 = i;
        this.A01 = i2;
        this.A00 = f;
    }

    @Override // java.lang.Runnable
    public void run() {
        C1288265b c1288265b = this.A04;
        C1288265b.A03(this.A03, c1288265b, this.A00, this.A02, this.A01);
    }
}
