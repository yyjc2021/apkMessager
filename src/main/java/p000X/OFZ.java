package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes9.dex */
public final class OFZ implements Runnable {
    public static final String __redex_internal_original_name = "SoundPlayer$1";
    public final /* synthetic */ float A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ Uri A02;
    public final /* synthetic */ FbUserSession A03;
    public final /* synthetic */ C1288265b A04;

    public OFZ(Uri uri, FbUserSession fbUserSession, C1288265b c1288265b, float f, int i) {
        this.A04 = c1288265b;
        this.A03 = fbUserSession;
        this.A02 = uri;
        this.A01 = i;
        this.A00 = f;
    }

    @Override // java.lang.Runnable
    public void run() {
        C1288265b c1288265b = this.A04;
        FbUserSession fbUserSession = this.A03;
        C1288265b.A00(this.A02, fbUserSession, c1288265b, this.A00, this.A01);
    }
}
