package p000X;

import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.Collections;
import java.util.Set;

/* loaded from: classes6.dex */
public final class DYf implements InterfaceC165457nz, InterfaceC21900AcK {
    public static volatile InterfaceC163047jo A06;
    public static volatile ImmutableList A07;
    public static volatile ImmutableList A08;
    public final InterfaceC163047jo A00;
    public final ImmutableList A01;
    public final ImmutableList A02;
    public final ImmutableList A03;
    public final ImmutableList A04;
    public final Set A05;

    @NeverInline
    public DYf(InterfaceC163047jo interfaceC163047jo, ImmutableList immutableList, ImmutableList immutableList2, ImmutableList immutableList3, ImmutableList immutableList4, Set set) {
        this.A00 = interfaceC163047jo;
        C2N6.A07(immutableList, "grantedPermissions");
        this.A01 = immutableList;
        C2N6.A07(immutableList2, "missingPermissions");
        this.A02 = immutableList2;
        this.A03 = immutableList3;
        this.A04 = immutableList4;
        this.A05 = Collections.unmodifiableSet(set);
    }

    public static DYh A00() {
        return DYh.A00;
    }

    public static ImmutableList A01() {
        ImmutableList immutableListM413of = ImmutableList.m413of((Object) "android.permission.READ_MEDIA_IMAGES", (Object) AbstractC93724aA.A00(1), (Object) "android.permission.READ_MEDIA_VISUAL_USER_SELECTED");
        C24750yX.A0C(immutableListM413of);
        return immutableListM413of;
    }

    @Override // p000X.InterfaceC165457nz
    public InterfaceC163047jo Anq() {
        if (this.A05.contains("factory")) {
            return this.A00;
        }
        if (A06 == null) {
            synchronized (this) {
                if (A06 == null) {
                    A06 = A00();
                }
            }
        }
        return A06;
    }

    @Override // p000X.InterfaceC165457nz
    public ImmutableList AqT() {
        return this.A01;
    }

    @Override // p000X.InterfaceC165457nz
    public ImmutableList B0g() {
        return this.A02;
    }

    @Override // p000X.InterfaceC165457nz
    public ImmutableList BAZ() {
        if (this.A05.contains("requiredPermissions")) {
            return this.A03;
        }
        if (A07 == null) {
            synchronized (this) {
                if (A07 == null) {
                    A07 = A01();
                }
            }
        }
        return A07;
    }

    @Override // p000X.InterfaceC165457nz
    public ImmutableList BAa() {
        if (this.A05.contains(AbstractC93724aA.A00(452))) {
            return this.A04;
        }
        if (A08 == null) {
            synchronized (this) {
                if (A08 == null) {
                    A08 = A01();
                }
            }
        }
        return A08;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof DYf) {
                DYf dYf = (DYf) obj;
                if (!C24750yX.areEqual(Anq(), dYf.Anq()) || !C24750yX.areEqual(this.A01, dYf.A01) || !C24750yX.areEqual(this.A02, dYf.A02) || !C24750yX.areEqual(BAZ(), dYf.BAZ()) || !C24750yX.areEqual(BAa(), dYf.BAa())) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(BAa(), C2N6.A04(BAZ(), C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(Anq())))));
    }
}
