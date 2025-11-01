package p000X;

import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.profiledirectory.model.ProfileDirectorySummary;

/* renamed from: X.6wP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C148666wP implements InterfaceC163907lG {
    public static final C148666wP A00 = new C148666wP();
    public static final InterfaceC21907AcR A01 = C148676wQ.A00;

    @Override // p000X.InterfaceC163907lG
    public InterfaceC21907AcR Auz() {
        return A01;
    }

    @Override // p000X.InterfaceC163907lG
    public /* bridge */ /* synthetic */ InterfaceC118405he B0G(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u) {
        ProfileDirectorySummary profileDirectorySummary;
        C24750yX.A0G(interfaceC1518978u, 0);
        C1509570o c1509570o = (C1509570o) interfaceC1518978u.AWb(C1509570o.class);
        if (c1509570o == null || (profileDirectorySummary = c1509570o.A00) == null || !c1509570o.A01) {
            return null;
        }
        return new C9IU(profileDirectorySummary);
    }
}
