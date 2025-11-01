package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import java.util.Collections;
import java.util.Set;

/* renamed from: X.3Jt */
/* loaded from: classes2.dex */
public final class C70203Jt {
    public static volatile EnumC28011By A08;
    public final ThreadKey A00;
    public final ParcelableSecondaryData A01;
    public final Long A02;
    public final String A03;
    public final boolean A04;
    public final boolean A05;
    public final EnumC28011By A06;
    public final Set A07;

    public C70203Jt(EnumC28011By enumC28011By, ThreadKey threadKey, ParcelableSecondaryData parcelableSecondaryData, Long l, String str, Set set, boolean z, boolean z2) {
        this.A04 = z;
        this.A02 = l;
        this.A01 = parcelableSecondaryData;
        this.A06 = enumC28011By;
        this.A00 = threadKey;
        this.A05 = z2;
        this.A03 = str;
        this.A07 = Collections.unmodifiableSet(set);
    }

    public EnumC28011By A00() {
        if (this.A07.contains("folderName")) {
            return this.A06;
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

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C70203Jt) {
                C70203Jt c70203Jt = (C70203Jt) obj;
                if (this.A04 != c70203Jt.A04 || !C24750yX.areEqual(this.A02, c70203Jt.A02) || !C24750yX.areEqual(this.A01, c70203Jt.A01) || A00() != c70203Jt.A00() || !C24750yX.areEqual(this.A00, c70203Jt.A00) || this.A05 != c70203Jt.A05 || !C24750yX.areEqual(this.A03, c70203Jt.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = C2N6.A04(this.A01, C2N6.A04(this.A02, C2N6.A05(this.A04)));
        EnumC28011By enumC28011ByA00 = A00();
        return C2N6.A04(this.A03, C2N6.A02(C2N6.A04(this.A00, (iA04 * 31) + (enumC28011ByA00 == null ? -1 : enumC28011ByA00.ordinal())), this.A05));
    }
}
