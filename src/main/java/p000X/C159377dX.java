package p000X;

import com.google.common.collect.ImmutableList;

/* renamed from: X.7dX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C159377dX implements InterfaceC163047jo {
    public static final C159377dX A00 = new C159377dX();

    @Override // p000X.InterfaceC163047jo
    public /* bridge */ /* synthetic */ InterfaceC165457nz DIk(InterfaceC165457nz interfaceC165457nz, ImmutableList immutableList, ImmutableList immutableList2) {
        C70J c70j = (C70J) interfaceC165457nz;
        C24750yX.A0G(c70j, 0);
        C157877am c157877am = new C157877am(c70j);
        c157877am.A02 = immutableList;
        C2N6.A07(immutableList, "missingPermissions");
        c157877am.A01 = immutableList2;
        C2N6.A07(immutableList2, "grantedPermissions");
        return new C70J(c157877am);
    }
}
