package p000X;

import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxNullable;

/* loaded from: classes8.dex */
public final class KEH implements MailboxCallback {

    /* renamed from: $t */
    public final int f2405$t;
    public final Object A00;

    public KEH(Object obj, int i) {
        this.f2405$t = i;
        this.A00 = obj;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxNullable mailboxNullable = (MailboxNullable) obj;
        if (this.f2405$t != 0) {
            C38822Iac c38822Iac = (C38822Iac) this.A00;
            Boolean bool = (Boolean) mailboxNullable.value;
            c38822Iac.A04 = bool != null ? bool.booleanValue() : false;
            c38822Iac.A1d();
            return;
        }
        C24750yX.A0G(mailboxNullable, 0);
        ECS ecs = (ECS) mailboxNullable.value;
        if (ecs == null || Long.valueOf(ecs.mResultSet.getLong(0, 0)) == null || ecs.mResultSet.getString(0, 1) == null) {
            return;
        }
        ((AbstractC62992t9) this.A00).set(AbstractC36435HSq.A0e(Long.valueOf(ecs.mResultSet.getLong(0, 0)), ecs.mResultSet.getString(0, 1)));
    }
}
