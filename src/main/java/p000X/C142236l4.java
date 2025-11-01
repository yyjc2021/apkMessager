package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.6l4 */
/* loaded from: classes4.dex */
public final class C142236l4 {
    public static final AtomicInteger A0C = new AtomicInteger(0);
    public PeX A00;
    public EnumC142226l3 A01;
    public Long A02;
    public Map A03;
    public boolean A04;
    public boolean A05;
    public final int A06;
    public final C142206l1 A07;
    public final C142196ky A08;
    public final EnumC142216l2 A09;
    public final Integer A0A;
    public final boolean A0B;

    @NeverInline
    public C142236l4(C142206l1 c142206l1, PeX peX, C142196ky c142196ky, EnumC142226l3 enumC142226l3, EnumC142216l2 enumC142216l2, Integer num, Map map, int i, boolean z, boolean z2, boolean z3) {
        C24750yX.A0G(num, 4);
        this.A08 = c142196ky;
        this.A06 = i;
        this.A09 = enumC142216l2;
        this.A0A = num;
        this.A05 = z;
        this.A00 = peX;
        this.A02 = null;
        this.A03 = map;
        this.A07 = c142206l1;
        this.A04 = z2;
        this.A01 = enumC142226l3;
        this.A0B = z3;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C142236l4) {
                C142236l4 c142236l4 = (C142236l4) obj;
                if (!C24750yX.areEqual(this.A08, c142236l4.A08) || this.A06 != c142236l4.A06 || this.A09 != c142236l4.A09 || this.A0A != c142236l4.A0A || this.A05 != c142236l4.A05 || this.A00 != c142236l4.A00 || !C24750yX.areEqual(this.A02, c142236l4.A02) || !C24750yX.areEqual(this.A03, c142236l4.A03) || !C24750yX.areEqual(this.A07, c142236l4.A07) || this.A04 != c142236l4.A04 || this.A01 != c142236l4.A01 || this.A0B != c142236l4.A0B) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = AnonymousClass002.A03(this.A09, (C18N.A06(this.A08) + this.A06) * 31);
        int iIntValue = this.A0A.intValue();
        int iA032 = AnonymousClass002.A03(this.A03, ((AnonymousClass002.A03(this.A00, AbstractC56782gY.A01(AbstractC93754aD.A05(1 != iIntValue ? "DISABLED" : "VIA_BASE_LOGGER", iIntValue, iA03), this.A05)) * 31) + AnonymousClass001.A00(this.A02)) * 31);
        int iA00 = AbstractC56782gY.A00();
        return AbstractC56782gY.A01((AnonymousClass002.A03(this.A01, AbstractC56782gY.A01((((iA032 + iA00) * 31) + AbstractC93734aB.A02(this.A07)) * 31, this.A04)) + ((int) (0 >>> 32))) * 31, this.A0B) + iA00;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("FOAMessagingPerformanceMarker(identifier=");
        sbA0k.append(this.A08);
        sbA0k.append(AnonymousClass000.A00(86));
        sbA0k.append(this.A06);
        sbA0k.append(", markerType=");
        sbA0k.append(this.A09);
        sbA0k.append(", cancelMarkerIfBackgrounded=");
        sbA0k.append(1 - this.A0A.intValue() != 0 ? "DISABLED" : "VIA_BASE_LOGGER");
        sbA0k.append(", backStartOnTouchUp=");
        sbA0k.append(this.A05);
        sbA0k.append(", backdateType=");
        sbA0k.append(this.A00);
        sbA0k.append(", endPoint=");
        sbA0k.append((String) null);
        sbA0k.append(", startTimestamp=");
        sbA0k.append(this.A02);
        sbA0k.append(", extras=");
        sbA0k.append(this.A03);
        sbA0k.append(", surviveUserSwitch=");
        sbA0k.append(false);
        sbA0k.append(", componentAttributionConfig=");
        sbA0k.append(this.A07);
        sbA0k.append(", enableMsysComponentLogging=");
        sbA0k.append(this.A04);
        sbA0k.append(", status=");
        sbA0k.append(this.A01);
        sbA0k.append(", startUpLatencyLimit=");
        sbA0k.append(0L);
        sbA0k.append(", skipIsMarkerOnCheck=");
        sbA0k.append(this.A0B);
        sbA0k.append(", shouldSkipFOAMarker=");
        sbA0k.append(false);
        return C18P.A0o(sbA0k);
    }
}
