package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import java.util.Collections;
import java.util.Set;

/* renamed from: X.1gK */
/* loaded from: classes2.dex */
public final class C35641gK {
    public static volatile EnumC28011By A08;
    public static volatile EnumC28201Db A09;
    public static volatile HeterogeneousMap A0A;
    public final EnumC28011By A00;
    public final EnumC28201Db A01;
    public final ThreadKey A02;
    public final HeterogeneousMap A03;
    public final Long A04;
    public final String A05;
    public final Set A06;
    public final boolean A07;

    public C35641gK(EnumC28011By enumC28011By, EnumC28201Db enumC28201Db, ThreadKey threadKey, HeterogeneousMap heterogeneousMap, Long l, String str, Set set, boolean z) {
        this.A04 = l;
        this.A00 = enumC28011By;
        this.A05 = str;
        this.A07 = z;
        this.A03 = heterogeneousMap;
        this.A02 = threadKey;
        this.A01 = enumC28201Db;
        this.A06 = Collections.unmodifiableSet(set);
    }

    public EnumC28011By A00() {
        if (this.A06.contains("folderName")) {
            return this.A00;
        }
        if (A08 == null) {
            synchronized (this) {
                if (A08 == null) {
                    A08 = EnumC28011By.A0M;
                }
            }
        }
        return A08;
    }

    public EnumC28201Db A01() {
        if (this.A06.contains("threadTypeFilter")) {
            return this.A01;
        }
        if (A09 == null) {
            synchronized (this) {
                if (A09 == null) {
                    A09 = EnumC28201Db.A02;
                }
            }
        }
        return A09;
    }

    public HeterogeneousMap A02() {
        if (this.A06.contains("metadata")) {
            return this.A03;
        }
        if (A0A == null) {
            synchronized (this) {
                if (A0A == null) {
                    A0A = HeterogeneousMap.A02;
                }
            }
        }
        return A0A;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C35641gK) {
                C35641gK c35641gK = (C35641gK) obj;
                if (!C24750yX.areEqual(this.A04, c35641gK.A04) || A00() != c35641gK.A00() || !C24750yX.areEqual(this.A05, c35641gK.A05) || this.A07 != c35641gK.A07 || !C24750yX.areEqual(A02(), c35641gK.A02()) || !C24750yX.areEqual(this.A02, c35641gK.A02) || A01() != c35641gK.A01()) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = C2N6.A03(this.A04);
        EnumC28011By enumC28011ByA00 = A00();
        int iA04 = C2N6.A04(this.A02, C2N6.A04(A02(), C2N6.A02(C2N6.A04(this.A05, (iA03 * 31) + (enumC28011ByA00 == null ? -1 : enumC28011ByA00.ordinal())), this.A07)));
        EnumC28201Db enumC28201DbA01 = A01();
        return (iA04 * 31) + (enumC28201DbA01 != null ? enumC28201DbA01.ordinal() : -1);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ListConfig{categoryId=");
        sbA0k.append(this.A04);
        sbA0k.append(", folderName=");
        sbA0k.append(A00());
        sbA0k.append(AbstractC22351AkC.A00(18));
        sbA0k.append(this.A05);
        sbA0k.append(", isConfigurationChange=");
        sbA0k.append(this.A07);
        sbA0k.append(AbstractC36434HSp.A00(4));
        sbA0k.append(A02());
        sbA0k.append(", parentThreadKey=");
        sbA0k.append(this.A02);
        sbA0k.append(", threadTypeFilter=");
        sbA0k.append(A01());
        return C18O.A0n(sbA0k);
    }
}
