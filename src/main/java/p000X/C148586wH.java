package p000X;

import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.List;

/* renamed from: X.6wH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C148586wH implements InterfaceC163907lG {
    public static final C148586wH A01 = new C148586wH();
    public static final C5WI A00 = C5WI.A00;

    @Override // p000X.InterfaceC163907lG
    public /* bridge */ /* synthetic */ InterfaceC21907AcR Auz() {
        return A00;
    }

    @Override // p000X.InterfaceC163907lG
    public /* bridge */ /* synthetic */ InterfaceC118405he B0G(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u) {
        C24750yX.A0G(interfaceC1518978u, 0);
        C70u c70u = (C70u) interfaceC1518978u.AWb(C70u.class);
        if (c70u == null) {
            return null;
        }
        List list = c70u.A00;
        if (list.isEmpty()) {
            return null;
        }
        return new C186288pk(list, 0);
    }
}
