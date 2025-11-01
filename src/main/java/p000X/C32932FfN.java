package p000X;

import android.content.Context;
import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;

/* renamed from: X.FfN, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32932FfN {
    public Context A00;
    public Handler.Callback A01;
    public Handler A02;
    public FbUserSession A03;
    public ImmutableList A04;
    public String A05;

    public void A00(Object obj, boolean z) {
        EM9 em9 = (EM9) C1C7.A02(this.A00, this.A03, 100458);
        if (em9.A02()) {
            em9.A01(this.A05, "LoadingCallbacksAnnouncer#notifyLoadingCallbacks input: %s finished: %b", obj, Boolean.valueOf(z));
        }
        Handler handler = this.A02;
        handler.sendMessage(handler.obtainMessage(ECH.A00(z ? 1 : 0), obj));
    }
}
