package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.base.Preconditions;
import java.util.concurrent.CancellationException;

/* renamed from: X.EYv, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30636EYv extends C4CG {
    public final /* synthetic */ Message A00;
    public final /* synthetic */ Message A01;
    public final /* synthetic */ C5QQ A02;

    public C30636EYv(Message message, Message message2, C5QQ c5qq) {
        this.A02 = c5qq;
        this.A00 = message;
        this.A01 = message2;
    }

    @Override // p000X.C45I
    public /* bridge */ /* synthetic */ void A02(Object obj) {
        C5QQ c5qq = this.A02;
        GS1 gs1 = (GS1) c5qq.A0M.get();
        String str = this.A00.A1q;
        if (str != null) {
            GS1.A02(gs1, str, 60502903);
            GS1.A02(gs1, str, 60493677);
            GS1.A02(gs1, str, 60492597);
        }
        C70573Ma c70573Ma = (C70573Ma) c5qq.A0f.get();
        Message message = this.A01;
        c70573Ma.A04(message.A1q, 101);
        C0M4 c0m4 = c5qq.A0Q;
        c0m4.get();
        Bundle bundleA01 = C1OF.A01(EnumC114065Wr.MESSAGE_QUEUED, message.A1f);
        C1OF c1ofA0e = ECF.A0e(c0m4);
        FbUserSession fbUserSession = c5qq.A01;
        ThreadKey threadKey = message.A0V;
        Preconditions.checkNotNull(threadKey);
        c1ofA0e.A08(bundleA01, fbUserSession, threadKey, C5QQ.__redex_internal_original_name);
    }

    @Override // p000X.C45I
    public void A03(Throwable th) {
        C5QQ c5qq = this.A02;
        GS1 gs1 = (GS1) c5qq.A0M.get();
        FbUserSession fbUserSession = c5qq.A01;
        String str = this.A00.A1q;
        C24750yX.A0G(fbUserSession, 0);
        if (str != null) {
            GS1.A01(gs1, str, 60502903);
            GS1.A01(gs1, str, 60493677);
            GS1.A01(gs1, str, 60492597);
        }
        C70573Ma c70573Ma = (C70573Ma) c5qq.A0f.get();
        Message message = this.A01;
        c70573Ma.A04(message.A1q, 102);
        ThreadKey threadKey = message.A0V;
        Preconditions.checkNotNull(threadKey);
        C5QQ.A0D(threadKey, c5qq);
    }

    @Override // p000X.C45I
    public void A04(CancellationException cancellationException) {
        C5QQ c5qq = this.A02;
        GS1 gs1 = (GS1) c5qq.A0M.get();
        FbUserSession fbUserSession = c5qq.A01;
        String str = this.A00.A1q;
        C24750yX.A0G(fbUserSession, 0);
        if (str != null) {
            GS1.A00(gs1, str, 60502903);
            GS1.A00(gs1, str, 60493677);
            GS1.A00(gs1, str, 60492597);
        }
    }
}
