package p000X;

import com.facebook.xapp.messaging.map.HeterogeneousMap;
import kotlin.jvm.functions.Function3;

/* renamed from: X.6FX, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6FX extends C0JW {
    public final int A00;
    public final HeterogeneousMap A01;
    public final CharSequence A02;
    public final Integer A03;
    public final Function3 A04;

    public C6FX(HeterogeneousMap heterogeneousMap, CharSequence charSequence, Integer num, Function3 function3, int i) {
        C24750yX.A0G(charSequence, 1);
        this.A02 = charSequence;
        this.A00 = i;
        this.A03 = num;
        this.A04 = function3;
        this.A01 = heterogeneousMap;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C6FX) {
                C6FX c6fx = (C6FX) obj;
                if (!C24750yX.areEqual(this.A02, c6fx.A02) || this.A00 != c6fx.A00 || !C24750yX.areEqual(this.A03, c6fx.A03) || !C24750yX.areEqual(this.A04, c6fx.A04) || !C24750yX.areEqual(this.A01, c6fx.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iHashCode = ((this.A02.hashCode() * 31) + this.A00) * 31;
        Integer num = this.A03;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Function3 function3 = this.A04;
        return ((iHashCode2 + (function3 != null ? function3.hashCode() : 0)) * 31) + this.A01.hashCode();
    }
}
