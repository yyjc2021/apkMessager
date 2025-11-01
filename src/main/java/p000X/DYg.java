package p000X;

import com.google.common.collect.ImmutableList;
import java.util.HashSet;

/* loaded from: classes6.dex */
public final class DYg implements InterfaceC163047jo {
    public static final DYg A00 = new DYg();

    @Override // p000X.InterfaceC163047jo
    public /* bridge */ /* synthetic */ InterfaceC165457nz DIk(InterfaceC165457nz interfaceC165457nz, ImmutableList immutableList, ImmutableList immutableList2) {
        C22697Apx c22697Apx = (C22697Apx) interfaceC165457nz;
        C24750yX.A0G(c22697Apx, 0);
        InterfaceC163047jo interfaceC163047jo = c22697Apx.A00;
        ImmutableList immutableList3 = c22697Apx.A03;
        ImmutableList immutableList4 = c22697Apx.A04;
        HashSet hashSet = new HashSet(c22697Apx.A05);
        C2N6.A07(immutableList, "missingPermissions");
        C2N6.A07(immutableList2, "grantedPermissions");
        return new C22697Apx(interfaceC163047jo, immutableList2, immutableList, immutableList3, immutableList4, hashSet);
    }
}
