package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.base.Preconditions;
import com.google.common.collect.LinkedHashMultimap;
import java.util.concurrent.CancellationException;

/* renamed from: X.EYs, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30633EYs extends C4CG {
    public final /* synthetic */ Message A00;
    public final /* synthetic */ C5QQ A01;

    public C30633EYs(Message message, C5QQ c5qq) {
        this.A01 = c5qq;
        this.A00 = message;
    }

    @Override // p000X.C45I
    public /* bridge */ /* synthetic */ void A02(Object obj) throws Throwable {
        C5QQ c5qq = this.A01;
        GS1 gs1 = (GS1) c5qq.A0M.get();
        Message message = this.A00;
        String str = message.A1q;
        if (str != null) {
            GS1.A02(gs1, str, 60502903);
            GS1.A02(gs1, str, 60493677);
            GS1.A02(gs1, str, 60492597);
        }
        C82823sl c82823sl = (C82823sl) c5qq.A0R.get();
        ThreadKey threadKey = message.A0V;
        c82823sl.A0J(threadKey, "start_async_send_bg_bs_ok", str);
        synchronized (c5qq.A15) {
            LinkedHashMultimap linkedHashMultimap = c5qq.A0v;
            Preconditions.checkNotNull(threadKey);
            if (linkedHashMultimap.remove(threadKey, message)) {
                LinkedHashMultimap linkedHashMultimap2 = c5qq.A0w;
                Preconditions.checkNotNull(threadKey);
                linkedHashMultimap2.Cjv(threadKey, message);
            }
        }
        C70573Ma c70573Ma = (C70573Ma) c5qq.A0f.get();
        Preconditions.checkNotNull(str);
        c70573Ma.A04(str, 101);
        C5QQ.A0E(c5qq);
        C0M4 c0m4 = c5qq.A0Q;
        c0m4.get();
        Bundle bundleA01 = C1OF.A01(EnumC114065Wr.MESSAGE_QUEUED, message.A1f);
        C1OF c1ofA0e = ECF.A0e(c0m4);
        FbUserSession fbUserSession = c5qq.A01;
        Preconditions.checkNotNull(threadKey);
        c1ofA0e.A08(bundleA01, fbUserSession, threadKey, C5QQ.__redex_internal_original_name);
    }

    @Override // p000X.C45I
    public void A03(Throwable th) {
        C5QQ c5qq = this.A01;
        GS1 gs1 = (GS1) c5qq.A0M.get();
        FbUserSession fbUserSession = c5qq.A01;
        Message message = this.A00;
        String str = message.A1q;
        C24750yX.A0G(fbUserSession, 0);
        if (str != null) {
            GS1.A01(gs1, str, 60502903);
            GS1.A01(gs1, str, 60493677);
            GS1.A01(gs1, str, 60492597);
        }
        C82823sl c82823sl = (C82823sl) c5qq.A0R.get();
        ThreadKey threadKey = message.A0V;
        c82823sl.A0J(threadKey, "start_async_send_bg_bs_fail", str);
        synchronized (c5qq.A15) {
            LinkedHashMultimap linkedHashMultimap = c5qq.A0v;
            Preconditions.checkNotNull(threadKey);
            linkedHashMultimap.remove(threadKey, message);
        }
        C1OF c1ofA0e = ECF.A0e(c5qq.A0Q);
        FbUserSession fbUserSession2 = c5qq.A01;
        Preconditions.checkNotNull(threadKey);
        c1ofA0e.A09(fbUserSession2, threadKey, C5QQ.__redex_internal_original_name);
        C5QQ.A0D(threadKey, c5qq);
        C70573Ma c70573Ma = (C70573Ma) c5qq.A0f.get();
        Preconditions.checkNotNull(str);
        c70573Ma.A04(str, 102);
    }

    @Override // p000X.C45I
    public void A04(CancellationException cancellationException) {
        C5QQ c5qq = this.A01;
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
