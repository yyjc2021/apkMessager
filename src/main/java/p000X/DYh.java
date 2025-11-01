package p000X;

import com.google.common.collect.ImmutableList;
import java.util.HashSet;

/* loaded from: classes6.dex */
public final class DYh implements InterfaceC163047jo {
    public static final DYh A00 = new DYh();

    @Override // p000X.InterfaceC163047jo
    public /* bridge */ /* synthetic */ InterfaceC165457nz DIk(InterfaceC165457nz interfaceC165457nz, ImmutableList immutableList, ImmutableList immutableList2) {
        DYf dYf = (DYf) interfaceC165457nz;
        C24750yX.A0G(dYf, 0);
        InterfaceC163047jo interfaceC163047jo = dYf.A00;
        ImmutableList immutableList3 = dYf.A03;
        ImmutableList immutableList4 = dYf.A04;
        HashSet hashSet = new HashSet(dYf.A05);
        C2N6.A07(immutableList, "missingPermissions");
        C2N6.A07(immutableList2, "grantedPermissions");
        return new DYf(interfaceC163047jo, immutableList2, immutableList, immutableList3, immutableList4, hashSet);
    }
}
