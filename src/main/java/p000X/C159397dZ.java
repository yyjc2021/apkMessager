package p000X;

import com.google.common.collect.ImmutableList;

/* renamed from: X.7dZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C159397dZ implements InterfaceC163047jo {
    public static final C159397dZ A00 = new C159397dZ();

    @Override // p000X.InterfaceC163047jo
    public /* bridge */ /* synthetic */ InterfaceC165457nz DIk(InterfaceC165457nz interfaceC165457nz, ImmutableList immutableList, ImmutableList immutableList2) {
        C70F c70f = (C70F) interfaceC165457nz;
        C24750yX.A0G(c70f, 0);
        C157887an c157887an = new C157887an(c70f);
        c157887an.A02 = immutableList;
        C2N6.A07(immutableList, "missingPermissions");
        c157887an.A01 = immutableList2;
        C2N6.A07(immutableList2, "grantedPermissions");
        return new C70F(c157887an);
    }
}
