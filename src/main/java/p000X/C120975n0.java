package p000X;

import java.util.Arrays;
import kotlin.jvm.functions.Function0;

/* renamed from: X.5n0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C120975n0 extends C0JW {
    public final float A00;
    public final float A01;
    public final C1GB A02;
    public final Integer A03;
    public final Object A04;
    public final Function0 A05;
    public final boolean A06;
    public final boolean A07;
    public final Object[] A08;

    public C120975n0(C1GB c1gb, Integer num, Object obj, Function0 function0, Object[] objArr, float f, boolean z, boolean z2) {
        C24750yX.A0G(obj, 1);
        this.A04 = obj;
        this.A02 = c1gb;
        this.A05 = function0;
        this.A07 = z;
        this.A06 = z2;
        this.A03 = num;
        this.A01 = -1.0f;
        this.A00 = f;
        this.A08 = objArr;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C120975n0) {
                C120975n0 c120975n0 = (C120975n0) obj;
                if (!C24750yX.areEqual(this.A04, c120975n0.A04) || !C24750yX.areEqual(this.A02, c120975n0.A02) || !C24750yX.areEqual(this.A05, c120975n0.A05) || this.A07 != c120975n0.A07 || this.A06 != c120975n0.A06 || !C24750yX.areEqual(this.A03, c120975n0.A03) || Float.compare(this.A01, c120975n0.A01) != 0 || Float.compare(this.A00, c120975n0.A00) != 0 || !C24750yX.areEqual(this.A08, c120975n0.A08)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA01 = C18N.A01(C18N.A01((AbstractC56782gY.A01(AbstractC56782gY.A01((((C18N.A06(this.A04) + AnonymousClass001.A00(this.A02)) * 31) + AnonymousClass001.A00(this.A05)) * 31, this.A07), this.A06) + AnonymousClass001.A00(this.A03)) * 31, this.A01), this.A00);
        Object[] objArr = this.A08;
        return (iA01 + (objArr == null ? 0 : Arrays.hashCode(objArr))) * 31 * 31;
    }
}
