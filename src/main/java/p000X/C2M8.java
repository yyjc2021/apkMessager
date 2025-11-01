package p000X;

import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.util.Map;

/* renamed from: X.2M8, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2M8 {
    public final Map A00;

    public C2M8() {
        C03R[] c03rArr = new C03R[34];
        C2M9 c2m9 = C2M9.A0M;
        C03R c03r = new C03R(1, c2m9);
        C2M9 c2m92 = C2M9.A0D;
        C03R c03r2 = new C03R(2, c2m92);
        C03R c03r3 = new C03R(3, c2m92);
        C03R c03r4 = new C03R(4, C2M9.A0J);
        C03R c03r5 = new C03R(5, C2M9.A0H);
        C03R c03r6 = new C03R(Integer.valueOf(MapboxConstants.ANIMATION_DURATION_SHORT), c2m92);
        C03R c03r7 = new C03R(151, c2m92);
        C2M9 c2m93 = C2M9.A0C;
        C03R c03r8 = new C03R(6, c2m93);
        C03R c03r9 = new C03R(17, c2m93);
        C03R c03r10 = new C03R(7, c2m9);
        C03R c03r11 = new C03R(8, null);
        C03R c03r12 = new C03R(10, C2M9.A07);
        C03R c03r13 = new C03R(11, null);
        C2M9 c2m94 = C2M9.A0B;
        C03R c03r14 = new C03R(13, c2m94);
        C03R c03r15 = new C03R(13, c2m94);
        C2M9 c2m95 = C2M9.A02;
        C03R c03r16 = new C03R(-1, c2m95);
        C03R c03r17 = new C03R(15, c2m95);
        C2M9 c2m96 = C2M9.A01;
        C03R c03r18 = new C03R(-2, c2m96);
        C03R c03r19 = new C03R(16, c2m96);
        C2M9 c2m97 = C2M9.A09;
        System.arraycopy(new C03R[]{c03r, c03r2, c03r3, c03r4, c03r5, c03r6, c03r7, c03r8, c03r9, c03r10, c03r11, c03r12, c03r13, c03r14, c03r15, c03r16, c03r17, c03r18, c03r19, new C03R(18, c2m97), new C03R(19, c2m97), new C03R(20, null), new C03R(21, c2m97), new C03R(22, c2m97), new C03R(23, c2m97), new C03R(24, c2m97), new C03R(25, c2m97)}, 0, c03rArr, 0, 27);
        C03R c03r20 = new C03R(26, C2M9.A0A);
        C2M9 c2m98 = C2M9.A08;
        System.arraycopy(new C03R[]{c03r20, new C03R(27, c2m98), new C03R(28, c2m98), new C03R(201, C2M9.A03), new C03R(202, C2M9.A0E), new C03R(203, C2M9.A04), new C03R(204, C2M9.A0Q)}, 0, c03rArr, 27, 7);
        this.A00 = C05A.A0D(c03rArr);
    }

    public final C2M9 A00(int i) {
        if (i == 5) {
            return C2M9.A0H;
        }
        if (i == 201) {
            return C2M9.A03;
        }
        switch (i) {
            case 152:
            case 153:
                return C2M9.A05;
            case 154:
            case 155:
                return C2M9.A0S;
            default:
                C2M9 c2m9 = (C2M9) this.A00.get(Integer.valueOf(i));
                if (c2m9 == null) {
                    throw AbstractC10760Rg.A03("Unsupported msysThreadType: ", i);
                }
                return c2m9;
        }
    }
}
