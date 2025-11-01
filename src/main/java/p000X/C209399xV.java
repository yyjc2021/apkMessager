package p000X;

import com.google.common.collect.ImmutableMap;
import java.util.Arrays;

/* renamed from: X.9xV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C209399xV {
    public final C8I5 A00;
    public final C9Y2 A01;
    public final ImmutableMap A02;
    public final Integer A03;
    public final String A04;

    public C209399xV(C8I5 c8i5, C9Y2 c9y2, ImmutableMap immutableMap, Integer num, String str) {
        this.A01 = c9y2;
        this.A00 = c8i5;
        this.A02 = immutableMap;
        this.A03 = num;
        this.A04 = str;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C209399xV) {
            if (obj != this) {
                C209399xV c209399xV = (C209399xV) obj;
                if (this.A01 != c209399xV.A01 || this.A00 != c209399xV.A00 || !C24750yX.areEqual(this.A02, c209399xV.A02) || !C24750yX.areEqual(this.A03, c209399xV.A03) || !C24750yX.areEqual(this.A04, c209399xV.A04)) {
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A01, this.A00, this.A02, this.A03, this.A04});
    }
}
