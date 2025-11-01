package p000X;

import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Di5, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28868Di5 implements Runnable {
    public static final String __redex_internal_original_name = "MerlinComponentSpec$onComponentFullImpression$2";
    public final /* synthetic */ long A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C6Xc A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;

    @NeverInline
    public RunnableC28868Di5(FbUserSession fbUserSession, C6Xc c6Xc, String str, String str2, long j) {
        this.A04 = str;
        this.A03 = str2;
        this.A00 = j;
        this.A02 = c6Xc;
        this.A01 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = this.A04;
        String str2 = this.A03;
        this.A02.A04(new C28042DJn(CKK.A08, str, str2, C17700kr.A00, null, 0, this.A00));
    }
}
