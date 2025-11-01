package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes10.dex */
public final class RTH implements Runnable {
    public static final String __redex_internal_original_name = "CameraHost$setPreviewView$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C52834PuD A01;
    public final /* synthetic */ C201209gf A02;

    public RTH(FbUserSession fbUserSession, C52834PuD c52834PuD, C201209gf c201209gf) {
        this.A01 = c52834PuD;
        this.A00 = fbUserSession;
        this.A02 = c201209gf;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A01.A01(this.A02);
    }
}
