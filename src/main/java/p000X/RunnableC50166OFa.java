package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.OFa, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50166OFa implements Runnable {
    public static final String __redex_internal_original_name = "SoundPlayer$2";
    public final /* synthetic */ float A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ C1288265b A03;
    public final /* synthetic */ String A04;

    public RunnableC50166OFa(FbUserSession fbUserSession, C1288265b c1288265b, String str, float f, int i) {
        this.A03 = c1288265b;
        this.A02 = fbUserSession;
        this.A04 = str;
        this.A01 = i;
        this.A00 = f;
    }

    @Override // java.lang.Runnable
    public void run() {
        C1288265b c1288265b = this.A03;
        C1288265b.A04(this.A02, c1288265b, this.A04, this.A00, this.A01);
    }
}
