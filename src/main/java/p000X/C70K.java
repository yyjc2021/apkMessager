package p000X;

import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.Set;

/* renamed from: X.70K */
/* loaded from: classes4.dex */
public final class C70K implements InterfaceC165457nz, InterfaceC21900AcK {
    public static volatile InterfaceC163047jo A07;
    public static volatile ImmutableList A08;
    public static volatile ImmutableList A09;
    public final InterfaceC163047jo A00;
    public final ImmutableList A01;
    public final ImmutableList A02;
    public final ImmutableList A03;
    public final Set A04;
    public final boolean A05;
    public final boolean A06;

    public C70K(C157867al c157867al) {
        this.A00 = c157867al.A00;
        this.A05 = c157867al.A05;
        this.A06 = c157867al.A06;
        ImmutableList immutableList = c157867al.A01;
        if (immutableList == null) {
            C2N6.A07(immutableList, "missingPermissions");
            throw C0RU.createAndThrow();
        }
        this.A01 = immutableList;
        this.A02 = c157867al.A02;
        this.A03 = c157867al.A03;
        this.A04 = Collections.unmodifiableSet(c157867al.A04);
    }

    public C70K(ImmutableList immutableList, Set set) {
        this.A00 = null;
        this.A05 = false;
        this.A06 = false;
        this.A01 = immutableList;
        this.A02 = null;
        this.A03 = null;
        this.A04 = Collections.unmodifiableSet(set);
    }

    @Override // p000X.InterfaceC165457nz
    public InterfaceC163047jo Anq() {
        if (this.A04.contains("factory")) {
            return this.A00;
        }
        if (A07 == null) {
            synchronized (this) {
                if (A07 == null) {
                    A07 = C159387dY.A00;
                }
            }
        }
        return A07;
    }

    @Override // p000X.InterfaceC165457nz
    public /* synthetic */ ImmutableList AqT() {
        return C18N.A0c();
    }

    @Override // p000X.InterfaceC165457nz
    public ImmutableList B0g() {
        return this.A01;
    }

    @Override // p000X.InterfaceC165457nz
    public ImmutableList BAZ() {
        if (this.A04.contains("requiredPermissions")) {
            return this.A02;
        }
        if (A08 == null) {
            synchronized (this) {
                if (A08 == null) {
                    A08 = AbstractC93734aB.A0y("android.permission.RECORD_AUDIO");
                }
            }
        }
        return A08;
    }

    @Override // p000X.InterfaceC165457nz
    public ImmutableList BAa() {
        if (this.A04.contains("requiredPermissionsMinTargetSdk")) {
            return this.A03;
        }
        if (A09 == null) {
            synchronized (this) {
                if (A09 == null) {
                    A09 = AbstractC93734aB.A0y("android.permission.RECORD_AUDIO");
                }
            }
        }
        return A09;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C70K) {
                C70K c70k = (C70K) obj;
                if (!C24750yX.areEqual(Anq(), c70k.Anq()) || this.A05 != c70k.A05 || this.A06 != c70k.A06 || !C24750yX.areEqual(this.A01, c70k.A01) || !C24750yX.areEqual(BAZ(), c70k.BAZ()) || !C24750yX.areEqual(BAa(), c70k.BAa())) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(BAa(), C2N6.A04(BAZ(), C2N6.A04(this.A01, C2N6.A02(C2N6.A02(C2N6.A03(Anq()), this.A05), this.A06))));
    }
}
