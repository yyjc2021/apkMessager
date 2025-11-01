package p000X;

import android.os.Build;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.Set;

/* renamed from: X.70F */
/* loaded from: classes4.dex */
public final class C70F implements InterfaceC165457nz, InterfaceC21900AcK {
    public static volatile InterfaceC163047jo A08;
    public static volatile ImmutableList A09;
    public static volatile ImmutableList A0A;
    public final InterfaceC163047jo A00;
    public final ImmutableList A01;
    public final ImmutableList A02;
    public final ImmutableList A03;
    public final ImmutableList A04;
    public final Set A05;
    public final boolean A06;
    public final boolean A07;

    public C70F(C157887an c157887an) {
        this.A00 = c157887an.A00;
        ImmutableList immutableList = c157887an.A01;
        String str = "grantedPermissions";
        if (immutableList != null) {
            this.A01 = immutableList;
            this.A06 = c157887an.A06;
            this.A07 = c157887an.A07;
            immutableList = c157887an.A02;
            str = "missingPermissions";
            if (immutableList != null) {
                this.A02 = immutableList;
                this.A03 = c157887an.A03;
                this.A04 = c157887an.A04;
                this.A05 = Collections.unmodifiableSet(c157887an.A05);
                return;
            }
        }
        C2N6.A07(immutableList, str);
        throw C0RU.createAndThrow();
    }

    public C70F(ImmutableList immutableList, ImmutableList immutableList2, Set set, boolean z) {
        this.A00 = null;
        this.A01 = immutableList;
        this.A06 = z;
        this.A07 = false;
        this.A02 = immutableList2;
        this.A03 = null;
        this.A04 = null;
        this.A05 = Collections.unmodifiableSet(set);
    }

    public static C159397dZ A00() {
        return C159397dZ.A00;
    }

    public static ImmutableList A01() {
        ImmutableList immutableListM413of = Build.VERSION.SDK_INT >= 34 ? ImmutableList.m413of((Object) "android.permission.READ_MEDIA_IMAGES", (Object) "android.permission.READ_MEDIA_VIDEO", (Object) AbstractC22351AkC.A00(0)) : ImmutableList.m412of((Object) "android.permission.READ_MEDIA_IMAGES", (Object) "android.permission.READ_MEDIA_VIDEO");
        C24750yX.A0C(immutableListM413of);
        return immutableListM413of;
    }

    public static ImmutableList A02() {
        return AbstractC93734aB.A0y("android.permission.READ_EXTERNAL_STORAGE");
    }

    @Override // p000X.InterfaceC165457nz
    public InterfaceC163047jo Anq() {
        if (this.A05.contains("factory")) {
            return this.A00;
        }
        if (A08 == null) {
            synchronized (this) {
                if (A08 == null) {
                    A08 = A00();
                }
            }
        }
        return A08;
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
        if (A09 == null) {
            synchronized (this) {
                if (A09 == null) {
                    A09 = A02();
                }
            }
        }
        return A09;
    }

    @Override // p000X.InterfaceC165457nz
    public ImmutableList BAa() {
        if (this.A05.contains("requiredPermissionsMinTargetSdk")) {
            return this.A04;
        }
        if (A0A == null) {
            synchronized (this) {
                if (A0A == null) {
                    A0A = A01();
                }
            }
        }
        return A0A;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C70F) {
                C70F c70f = (C70F) obj;
                if (!C24750yX.areEqual(Anq(), c70f.Anq()) || !C24750yX.areEqual(this.A01, c70f.A01) || this.A06 != c70f.A06 || this.A07 != c70f.A07 || !C24750yX.areEqual(this.A02, c70f.A02) || !C24750yX.areEqual(BAZ(), c70f.BAZ()) || !C24750yX.areEqual(BAa(), c70f.BAa())) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(BAa(), C2N6.A04(BAZ(), C2N6.A04(this.A02, C2N6.A02(C2N6.A02(C2N6.A04(this.A01, C2N6.A03(Anq())), this.A06), this.A07))));
    }
}
