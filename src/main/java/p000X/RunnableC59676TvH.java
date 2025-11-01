package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.io.IOException;

/* renamed from: X.TvH, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class RunnableC59676TvH implements Runnable {
    public static final String __redex_internal_original_name = "AudioRecorderAsync$postAction$1$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C139016fC A01;

    public RunnableC59676TvH(FbUserSession fbUserSession, C139016fC c139016fC) {
        this.A01 = c139016fC;
        this.A00 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        C139016fC.A04(this.A00, this.A01);
    }
}
