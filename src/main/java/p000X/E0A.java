package p000X;

import com.facebook.msys.mca.MailboxNullable;
import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public final class E0A extends C0RQ implements Function1 {
    public static final E0A A00 = new E0A();

    public E0A() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        MailboxNullable mailboxNullable = (MailboxNullable) obj;
        ECS ecs = mailboxNullable != null ? (ECS) mailboxNullable.value : null;
        boolean z = true;
        if (ecs != null && ecs.mResultSet.getBoolean(0, 15)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
