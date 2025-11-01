package p000X;

import com.facebook.messaging.model.threads.ThreadSummary;
import java.util.List;

/* renamed from: X.59Q, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C59Q implements InterfaceC163557ke {
    public int A00;
    public int A01;
    public long A02;
    public ThreadSummary A03;
    public C27011CnN A04;
    public List A05;

    @Override // p000X.InterfaceC163557ke
    public boolean Bak(InterfaceC163557ke interfaceC163557ke) {
        if (!C24750yX.areEqual(AbstractC93754aD.A0i(interfaceC163557ke), C59Q.class)) {
            return false;
        }
        C24750yX.A0K(interfaceC163557ke, "null cannot be cast to non-null type com.facebook.messaging.threadsettings.components.sharedcontent.SharedContentRowListItem");
        C59Q c59q = (C59Q) interfaceC163557ke;
        return this.A02 == c59q.A02 && this.A00 == c59q.A00 && this.A05.size() == c59q.A05.size() && this.A01 == c59q.A01;
    }

    @Override // p000X.InterfaceC163557ke
    public long getId() {
        return this.A02;
    }
}
