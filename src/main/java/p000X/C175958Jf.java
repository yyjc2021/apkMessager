package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Map;

/* renamed from: X.8Jf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C175958Jf {
    public final ThreadKey A00;
    public final ImmutableList A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final Collection A07;
    public final Map A08;
    public final boolean A09;
    public final boolean A0A;
    public final boolean A0B = true;

    public C175958Jf(ThreadKey threadKey, ImmutableList immutableList, String str, String str2, String str3, String str4, String str5, Collection collection, Map map, boolean z, boolean z2) {
        this.A07 = collection;
        this.A08 = map;
        this.A09 = z;
        this.A02 = str;
        this.A03 = str2;
        this.A04 = str3;
        this.A0A = z2;
        this.A05 = str4;
        this.A00 = threadKey;
        this.A06 = str5;
        this.A01 = immutableList;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C175958Jf) {
                C175958Jf c175958Jf = (C175958Jf) obj;
                if (!C24750yX.areEqual(this.A07, c175958Jf.A07) || !C24750yX.areEqual(this.A08, c175958Jf.A08) || this.A09 != c175958Jf.A09 || !C24750yX.areEqual(this.A02, c175958Jf.A02) || !C24750yX.areEqual(this.A03, c175958Jf.A03) || !C24750yX.areEqual(this.A04, c175958Jf.A04) || this.A0A != c175958Jf.A0A || !C24750yX.areEqual(this.A05, c175958Jf.A05) || !C24750yX.areEqual(this.A00, c175958Jf.A00) || !C24750yX.areEqual(this.A06, c175958Jf.A06) || !C24750yX.areEqual(this.A01, c175958Jf.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, C2N6.A04(this.A06, C2N6.A04(this.A00, C2N6.A04(this.A05, C2N6.A02(C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A02(C2N6.A04(this.A08, C2N6.A04(this.A07, C2N6.A05(true))), this.A09)))), this.A0A)))));
    }
}
