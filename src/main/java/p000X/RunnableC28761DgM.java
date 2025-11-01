package p000X;

import com.facebook.msys.mca.MailboxNullable;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.DgM, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28761DgM implements Runnable {
    public static final String __redex_internal_original_name = "ThreadTypingIndicatorControlFragment$loadTypingIndicatorDisabledAndUpdateUI$1$onCompletion$1";
    public final /* synthetic */ C25724C6v A00;
    public final /* synthetic */ MailboxNullable A01;

    @NeverInline
    public RunnableC28761DgM(C25724C6v c25724C6v, MailboxNullable mailboxNullable) {
        this.A00 = c25724C6v;
        this.A01 = mailboxNullable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Integer nullableInteger;
        C25724C6v c25724C6v = this.A00;
        ECS ecs = (ECS) this.A01.value;
        boolean zA1V = false;
        if (ecs != null && (nullableInteger = ecs.mResultSet.getNullableInteger(0, 69)) != null) {
            zA1V = AbstractC165627oS.A1V(nullableInteger.intValue());
        }
        c25724C6v.A07 = zA1V;
        c25724C6v.A1d();
    }
}
