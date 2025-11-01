package p000X;

import android.view.View;
import java.util.Collections;
import java.util.Set;

/* renamed from: X.JZh, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40952JZh {
    public static volatile Integer A07;
    public final View.OnClickListener A00;
    public final String A01;
    public final String A02;
    public final String A03;
    public final boolean A04;
    public final Integer A05;
    public final Set A06;

    /* JADX WARN: Removed duplicated region for block: B:6:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C40952JZh(View.OnClickListener onClickListener, Integer num, String str, String str2, String str3, Set set, boolean z) {
        boolean z2;
        C2N6.A07(str, "itemId");
        this.A01 = str;
        this.A00 = onClickListener;
        this.A05 = num;
        this.A02 = str2;
        C2N6.A07(str3, "title");
        this.A03 = str3;
        this.A04 = z;
        this.A06 = Collections.unmodifiableSet(set);
        C06D.A04(AnonymousClass001.A1S(this.A00));
        String str4 = this.A03;
        if (str4 != null) {
            z2 = str4.length() != 0;
        }
        C06D.A04(z2);
        C06D.A04(AnonymousClass001.A1S(this.A01));
    }

    public Integer A00() {
        if (this.A06.contains("style")) {
            return this.A05;
        }
        if (A07 == null) {
            synchronized (this) {
                if (A07 == null) {
                    A07 = C0RG.A00;
                }
            }
        }
        return A07;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40952JZh) {
                C40952JZh c40952JZh = (C40952JZh) obj;
                if (!C24750yX.areEqual(this.A01, c40952JZh.A01) || !C24750yX.areEqual(this.A00, c40952JZh.A00) || A00() != c40952JZh.A00() || !C24750yX.areEqual(this.A02, c40952JZh.A02) || !C24750yX.areEqual(this.A03, c40952JZh.A03) || this.A04 != c40952JZh.A04) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = C2N6.A04(this.A00, (C2N6.A04(this.A01, 925583489) * 31) - 1) * 31 * 31 * 31;
        Integer numA00 = A00();
        return C2N6.A02(C2N6.A04(this.A03, C2N6.A04(this.A02, ((iA04 * 31) + (numA00 != null ? numA00.intValue() : -1)) * 31)) * 31 * 31, this.A04);
    }
}
