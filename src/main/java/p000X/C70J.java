package p000X;

import android.os.Build;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.Set;

/* renamed from: X.70J */
/* loaded from: classes4.dex */
public final class C70J implements InterfaceC165457nz, InterfaceC21900AcK {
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

    public C70J(C157877am c157877am) {
        this.A00 = c157877am.A00;
        ImmutableList immutableList = c157877am.A01;
        C2N6.A07(immutableList, "grantedPermissions");
        this.A01 = immutableList;
        this.A06 = c157877am.A06;
        this.A07 = c157877am.A07;
        ImmutableList immutableList2 = c157877am.A02;
        C2N6.A07(immutableList2, "missingPermissions");
        this.A02 = immutableList2;
        this.A03 = c157877am.A03;
        this.A04 = c157877am.A04;
        this.A05 = Collections.unmodifiableSet(c157877am.A05);
    }

    public static C159377dX A00() {
        return C159377dX.A00;
    }

    public static ImmutableList A01() {
        ImmutableList immutableListM413of = Build.VERSION.SDK_INT >= 33 ? ImmutableList.m413of((Object) "android.permission.READ_MEDIA_AUDIO", (Object) "android.permission.READ_MEDIA_VIDEO", (Object) "android.permission.READ_MEDIA_IMAGES") : ImmutableList.m411of((Object) "android.permission.READ_EXTERNAL_STORAGE");
        C24750yX.A0F(immutableListM413of);
        return immutableListM413of;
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
                    A09 = A01();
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
            if (obj instanceof C70J) {
                C70J c70j = (C70J) obj;
                if (!C24750yX.areEqual(Anq(), c70j.Anq()) || !C24750yX.areEqual(this.A01, c70j.A01) || this.A06 != c70j.A06 || this.A07 != c70j.A07 || !C24750yX.areEqual(this.A02, c70j.A02) || !C24750yX.areEqual(BAZ(), c70j.BAZ()) || !C24750yX.areEqual(BAa(), c70j.BAa())) {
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
