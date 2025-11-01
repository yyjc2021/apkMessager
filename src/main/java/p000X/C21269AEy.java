package p000X;

import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxNullable;
import java.lang.ref.WeakReference;

/* renamed from: X.AEy */
/* loaded from: classes5.dex */
public final class C21269AEy implements MailboxCallback {
    public InterfaceC164647mX A00;
    public WeakReference A01;

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        C1730886h c1730886h;
        MailboxNullable mailboxNullable = (MailboxNullable) obj;
        C24750yX.A0G(mailboxNullable, 0);
        ECS ecs = (ECS) mailboxNullable.value;
        if (ecs == null || ecs.mResultSet.getInteger(0, 2) != 4 || (c1730886h = (C1730886h) this.A01.get()) == null) {
            return;
        }
        InterfaceC164647mX interfaceC164647mX = this.A00;
        C61Y c61y = c1730886h.A03;
        AbstractC187088rA abstractC187088rA = (AbstractC187088rA) interfaceC164647mX;
        String str = abstractC187088rA.A08;
        c61y.A00(new C6CW(C0RG.A00, str, abstractC187088rA.A0A, false));
        c1730886h.A02.DHY(str);
    }
}
