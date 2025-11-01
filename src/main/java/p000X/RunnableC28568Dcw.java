package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.composer.aibot.event.UgcImmersiveEnableQuickRepliesEvent;
import java.lang.ref.WeakReference;
import redex.C$StoreFenceHelper;

/* renamed from: X.Dcw, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28568Dcw implements Runnable {
    public static final String __redex_internal_original_name = "Delegate";
    public FbUserSession A00;
    public WeakReference A01;
    public WeakReference A02;

    @Override // java.lang.Runnable
    public void run() {
        C137236bs c137236bs;
        ThreadKey threadKey = (ThreadKey) this.A02.get();
        if (threadKey == null || (c137236bs = (C137236bs) this.A01.get()) == null) {
            return;
        }
        UgcImmersiveEnableQuickRepliesEvent ugcImmersiveEnableQuickRepliesEvent = new UgcImmersiveEnableQuickRepliesEvent();
        ugcImmersiveEnableQuickRepliesEvent.A00 = threadKey;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC167517se.A02(c137236bs, ugcImmersiveEnableQuickRepliesEvent);
    }
}
