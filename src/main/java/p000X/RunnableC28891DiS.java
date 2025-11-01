package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.msys.advancedcrypto.threadsettings.AdvancedCryptoThreadOpener;
import com.facebook.messaging.threads.intents.SecretConversationUserThreadIntentHandler;

/* renamed from: X.DiS, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28891DiS implements Runnable {
    public static final String __redex_internal_original_name = "SecretConversationUserThreadIntentHandler$getIntent$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C273418w A02;
    public final /* synthetic */ SecretConversationUserThreadIntentHandler A03;
    public final /* synthetic */ String A04;

    public RunnableC28891DiS(Context context, FbUserSession fbUserSession, C273418w c273418w, SecretConversationUserThreadIntentHandler secretConversationUserThreadIntentHandler, String str) {
        this.A00 = context;
        this.A03 = secretConversationUserThreadIntentHandler;
        this.A01 = fbUserSession;
        this.A04 = str;
        this.A02 = c273418w;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AdvancedCryptoThreadOpener advancedCryptoThreadOpener = (AdvancedCryptoThreadOpener) C273418w.A0D(this.A02);
        Context context = this.A00;
        C273418w.A0G(this.A03.A00);
        advancedCryptoThreadOpener.A04(context, EnumC28021Bz.A22, C209879yi.A00(this.A01, this.A04));
    }
}
