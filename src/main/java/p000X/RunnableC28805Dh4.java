package p000X;

import android.content.Intent;
import com.facebook.messaging.inbox.jewel.plugins.storyreaction.actionhandler.StoryReactionJewelActionHandler;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Dh4, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28805Dh4 implements Runnable {
    public static final String __redex_internal_original_name = "StoryReactionJewelActionHandler$onClick$1$1";
    public final /* synthetic */ Intent A00;
    public final /* synthetic */ C273418w A01;
    public final /* synthetic */ StoryReactionJewelActionHandler A02;

    @NeverInline
    public RunnableC28805Dh4(Intent intent, C273418w c273418w, StoryReactionJewelActionHandler storyReactionJewelActionHandler) {
        this.A00 = intent;
        this.A02 = storyReactionJewelActionHandler;
        this.A01 = c273418w;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC93754aD.A0c(this.A01).A0B(this.A02.A00, this.A00);
    }
}
