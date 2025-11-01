package p000X;

import com.facebook.xapp.messaging.composer.send.event.OptimisticMessageCreatedEvent;
import java.util.List;

/* renamed from: X.6vr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C148346vr implements InterfaceC22039Aeb {
    public final EBH A00;

    public C148346vr(EBH ebh) {
        C24750yX.A0G(ebh, 1);
        this.A00 = ebh;
    }

    @Override // p000X.InterfaceC22039Aeb
    public void CgG(String str, List list) {
        this.A00.ARc(new OptimisticMessageCreatedEvent(str, list));
    }
}
