package p000X;

import com.facebook.messaging.model.threads.ThreadSummary;
import com.google.common.base.Objects;

/* renamed from: X.33l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C673133l extends C48U {
    public ThreadSummary A00;

    @Override // p000X.InterfaceC877646s
    public C29L Auj() {
        return C29L.A08;
    }

    @Override // p000X.InterfaceC877646s
    public String BO4() {
        return "CM_CHANNEL_MANAGEMENT";
    }

    @Override // p000X.InterfaceC877646s
    public boolean Baq(InterfaceC877646s interfaceC877646s) {
        C24750yX.A0G(interfaceC877646s, 0);
        if (C24750yX.areEqual(interfaceC877646s.getClass(), C673133l.class)) {
            return Objects.equal(this.A00.A0i, ((C673133l) interfaceC877646s).A00.A0i);
        }
        return false;
    }
}
