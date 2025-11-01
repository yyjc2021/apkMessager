package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.Set;

/* renamed from: X.60X, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C60X implements C60V {
    public static volatile HeterogeneousMap A06;
    public final int A00;
    public final C142566lf A01;
    public final HeterogeneousMap A02;
    public final C142576lg A03;
    public final ImmutableList A04;
    public final Set A05;

    public C60X(C142566lf c142566lf, HeterogeneousMap heterogeneousMap, C142576lg c142576lg, ImmutableList immutableList, Set set, int i) {
        this.A01 = c142566lf;
        this.A00 = i;
        this.A03 = c142576lg;
        this.A02 = heterogeneousMap;
        if (immutableList == null) {
            C2N6.A07(immutableList, "participants");
            throw C0RU.createAndThrow();
        }
        this.A04 = immutableList;
        this.A05 = Collections.unmodifiableSet(set);
    }

    public HeterogeneousMap A00() {
        if (this.A05.contains("metadata")) {
            return this.A02;
        }
        if (A06 == null) {
            synchronized (this) {
                if (A06 == null) {
                    Parcelable.Creator creator = HeterogeneousMap.CREATOR;
                    A06 = C35811gf.A02();
                }
            }
        }
        return A06;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C60X) {
                C60X c60x = (C60X) obj;
                if (!C24750yX.areEqual(this.A01, c60x.A01) || this.A00 != c60x.A00 || !C24750yX.areEqual(this.A03, c60x.A03) || !C24750yX.areEqual(A00(), c60x.A00()) || !C24750yX.areEqual(this.A04, c60x.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A04, C2N6.A04(A00(), C2N6.A04(this.A03, (C2N6.A03(this.A01) * 31) + this.A00)));
    }
}
