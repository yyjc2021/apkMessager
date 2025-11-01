package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;
import com.facebook.orca.R$dimen.C01882;
import java.util.Arrays;
import java.util.Collections;
import java.util.Map;

/* renamed from: X.8cC */
/* loaded from: classes5.dex */
public final class C179528cC {
    public final int A00;
    public final int A01;
    public final Context A02;
    public final Map A03;

    public C179528cC() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A02 = contextA00;
        this.A01 = contextA00.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19000a);
        this.A00 = contextA00.getResources().getDimensionPixelSize(2132344832);
        this.A03 = Collections.synchronizedMap(new C06A(0));
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C1290065y A00(EnumC179518cB enumC179518cB, EnumC179498c9 enumC179498c9, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        int i;
        int i2;
        int i3;
        int i4;
        C24750yX.A0G(enumC179518cB, 1);
        C24750yX.A0G(enumC179498c9, 2);
        int iHashCode = Arrays.hashCode(new Object[]{Boolean.valueOf(z), enumC179518cB, enumC179498c9, Boolean.valueOf(z2), Boolean.valueOf(z3), Boolean.valueOf(z4), Boolean.valueOf(z5)});
        Map map = this.A03;
        Integer numValueOf = Integer.valueOf(iHashCode);
        C1290065y c1290065y = (C1290065y) map.get(numValueOf);
        if (c1290065y != null) {
            return c1290065y;
        }
        if (!z2) {
            i = this.A00;
        } else if (enumC179498c9.mergeWithTop) {
            i = 0;
        } else if (z || !enumC179518cB.groupWithTop) {
            i = this.A01;
        }
        if (!z3) {
            i2 = this.A00;
        } else if (enumC179498c9.mergeWithTop) {
            i2 = 0;
        } else if (!z || !enumC179518cB.groupWithTop) {
            i2 = this.A01;
        }
        if (!z4) {
            i3 = this.A00;
        } else if (enumC179498c9.mergeWithBottom) {
            i3 = 0;
        } else if (z || !enumC179518cB.groupWithBottom) {
            i3 = this.A01;
        }
        if (!z5) {
            i4 = this.A00;
        } else if (enumC179498c9.mergeWithBottom) {
            i4 = 0;
        } else if (!z || !enumC179518cB.groupWithBottom) {
            i4 = this.A01;
        }
        C1289965x c1289965x = new C1289965x();
        c1289965x.A03(i);
        c1289965x.A04(i2);
        c1289965x.A01(i3);
        c1289965x.A02(i4);
        C1290065y c1290065y2 = new C1290065y(c1289965x);
        map.put(numValueOf, c1290065y2);
        return c1290065y2;
    }
}
