package p000X;

import android.os.Build;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.Set;

/* renamed from: X.Apx, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22697Apx implements InterfaceC165457nz {
    public static volatile InterfaceC163047jo A06;
    public static volatile ImmutableList A07;
    public static volatile ImmutableList A08;
    public final InterfaceC163047jo A00;
    public final ImmutableList A01;
    public final ImmutableList A02;
    public final ImmutableList A03;
    public final ImmutableList A04;
    public final Set A05;

    public C22697Apx(InterfaceC163047jo interfaceC163047jo, ImmutableList immutableList, ImmutableList immutableList2, ImmutableList immutableList3, ImmutableList immutableList4, Set set) {
        this.A00 = interfaceC163047jo;
        this.A01 = immutableList;
        this.A02 = immutableList2;
        this.A03 = immutableList3;
        this.A04 = immutableList4;
        this.A05 = Collections.unmodifiableSet(set);
    }

    public static DYg A00() {
        return DYg.A00;
    }

    public static ImmutableList A01() {
        int i = Build.VERSION.SDK_INT;
        String strA00 = AbstractC93724aA.A00(1);
        ImmutableList immutableListM413of = i >= 34 ? ImmutableList.m413of((Object) "android.permission.READ_MEDIA_IMAGES", (Object) strA00, (Object) "android.permission.READ_MEDIA_VISUAL_USER_SELECTED") : ImmutableList.m412of((Object) "android.permission.READ_MEDIA_IMAGES", (Object) strA00);
        C24750yX.A0C(immutableListM413of);
        return immutableListM413of;
    }

    public static ImmutableList A02() {
        return AbstractC93734aB.A0y(AnonymousClass000.A00(40));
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
                    A07 = A02();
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
            if (obj instanceof C22697Apx) {
                C22697Apx c22697Apx = (C22697Apx) obj;
                if (!C24750yX.areEqual(Anq(), c22697Apx.Anq()) || !C24750yX.areEqual(this.A01, c22697Apx.A01) || !C24750yX.areEqual(this.A02, c22697Apx.A02) || !C24750yX.areEqual(BAZ(), c22697Apx.BAZ()) || !C24750yX.areEqual(BAa(), c22697Apx.BAa())) {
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
