package p000X;

import android.graphics.Rect;
import com.facebook.rtc.views.omnigrid.GridSelfViewLocation;
import java.util.List;

/* renamed from: X.8H8, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8H8 extends C0JW {
    public Rect A00;
    public List A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final GridSelfViewLocation A05;
    public final Integer A06;
    public final Integer A07;
    public final Integer A08;
    public final List A09;
    public final boolean A0A;

    public C8H8(Rect rect, GridSelfViewLocation gridSelfViewLocation, Integer num, Integer num2, Integer num3, List list, List list2, int i, int i2, int i3, boolean z) {
        C24750yX.A0G(gridSelfViewLocation, 8);
        this.A03 = i;
        this.A02 = i2;
        this.A04 = i3;
        this.A09 = list;
        this.A06 = num;
        this.A0A = z;
        this.A07 = num2;
        this.A05 = gridSelfViewLocation;
        this.A00 = rect;
        this.A01 = list2;
        this.A08 = num3;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C8H8) {
                C8H8 c8h8 = (C8H8) obj;
                if (this.A03 != c8h8.A03 || this.A02 != c8h8.A02 || this.A04 != c8h8.A04 || !C24750yX.areEqual(this.A09, c8h8.A09) || this.A06 != c8h8.A06 || this.A0A != c8h8.A0A || this.A07 != c8h8.A07 || this.A05 != c8h8.A05 || !C24750yX.areEqual(this.A00, c8h8.A00) || !C24750yX.areEqual(this.A01, c8h8.A01) || !C24750yX.areEqual(this.A08, c8h8.A08)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str;
        int iHashCode = ((((((this.A03 * 31) + this.A02) * 31) + this.A04) * 31) + this.A09.hashCode()) * 31;
        int iIntValue = this.A06.intValue();
        switch (iIntValue) {
            case 1:
                str = "ON_SCROLL";
                break;
            case 2:
                str = "ALWAYS";
                break;
            default:
                str = "NEVER";
                break;
        }
        int iHashCode2 = (((iHashCode + str.hashCode() + iIntValue) * 31) + AbstractC56782gY.A02(this.A0A)) * 31;
        int iIntValue2 = this.A07.intValue();
        int iHashCode3 = (((iHashCode2 + (1 != iIntValue2 ? "ASPECT_FIT" : "SQUARE").hashCode() + iIntValue2) * 31) + this.A05.hashCode()) * 31;
        Rect rect = this.A00;
        int iHashCode4 = (iHashCode3 + (rect == null ? 0 : rect.hashCode())) * 31;
        List list = this.A01;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        Integer num = this.A08;
        return (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
    }
}
