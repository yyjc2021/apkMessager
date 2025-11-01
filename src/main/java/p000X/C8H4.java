package p000X;

import android.content.Context;
import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.common.dextricks.Constants;
import com.facebook.rtc.views.omnigrid.GridLayoutConfigForLayoutInput;
import com.facebook.rtc.views.omnigrid.GridSelfViewLocation;

/* renamed from: X.8H4 */
/* loaded from: classes5.dex */
public final class C8H4 extends C0JW {
    public final GridSelfViewLocation A00;
    public final AbstractC189798wn A01;
    public final AbstractC189798wn A02;
    public final AbstractC189798wn A03;
    public final AbstractC189798wn A04;
    public final AbstractC189798wn A05;
    public final AbstractC189798wn A06;
    public final AbstractC189798wn A07;
    public final AbstractC189798wn A08;
    public final Object A09;
    public final boolean A0A;
    public final boolean A0B;
    public final boolean A0C;
    public final boolean A0D;

    public /* synthetic */ C8H4(GridSelfViewLocation gridSelfViewLocation, AbstractC189798wn abstractC189798wn, AbstractC189798wn abstractC189798wn2, AbstractC189798wn abstractC189798wn3, AbstractC189798wn abstractC189798wn4, AbstractC189798wn abstractC189798wn5, AbstractC189798wn abstractC189798wn6, AbstractC189798wn abstractC189798wn7, Object obj, int i, boolean z, boolean z2, boolean z3, boolean z4) {
        GridSelfViewLocation gridSelfViewLocation2 = gridSelfViewLocation;
        AbstractC189798wn c8h3 = abstractC189798wn2;
        AbstractC189798wn c8h32 = abstractC189798wn3;
        AbstractC189798wn c8h33 = abstractC189798wn4;
        AbstractC189798wn c8h34 = abstractC189798wn5;
        AbstractC189798wn c8h35 = abstractC189798wn6;
        AbstractC189798wn c8h36 = abstractC189798wn7;
        Object obj2 = obj;
        boolean z5 = z;
        boolean z6 = z2;
        boolean z7 = z3;
        AbstractC189798wn c8h37 = (i & 1) != 0 ? new C8H3(0) : abstractC189798wn;
        c8h3 = (i & 2) != 0 ? new C8H3(0) : c8h3;
        c8h32 = (i & 4) != 0 ? new C8H3(0) : c8h32;
        c8h33 = (i & 8) != 0 ? new C8H3(0) : c8h33;
        c8h34 = (i & 16) != 0 ? new C8H3(0) : c8h34;
        c8h35 = (i & 32) != 0 ? new C8H3(0) : c8h35;
        c8h36 = (i & 64) != 0 ? new C8H3(0) : c8h36;
        C8H3 c8h38 = new C8H3(0);
        z5 = (i & 256) != 0 ? false : z5;
        z6 = (i & 512) != 0 ? false : z6;
        z7 = (i & EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH) != 0 ? false : z7;
        boolean z8 = (i & 4096) == 0 ? z4 : false;
        gridSelfViewLocation2 = (i & Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED) != 0 ? GridSelfViewLocation.TOP_RIGHT : gridSelfViewLocation2;
        obj2 = (i & Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET) != 0 ? null : obj2;
        C24750yX.A0G(c8h37, 1);
        C24750yX.A0G(c8h3, 2);
        C24750yX.A0G(c8h32, 3);
        C24750yX.A0G(c8h33, 4);
        C24750yX.A0G(c8h34, 5);
        C24750yX.A0G(c8h35, 6);
        C24750yX.A0G(c8h36, 7);
        C24750yX.A0G(gridSelfViewLocation2, 14);
        this.A05 = c8h37;
        this.A06 = c8h3;
        this.A07 = c8h32;
        this.A02 = c8h33;
        this.A03 = c8h34;
        this.A08 = c8h35;
        this.A01 = c8h36;
        this.A04 = c8h38;
        this.A0C = z5;
        this.A0D = z6;
        this.A0A = z7;
        this.A0B = z8;
        this.A00 = gridSelfViewLocation2;
        this.A09 = obj2;
    }

    public final GridLayoutConfigForLayoutInput A00(Context context) {
        C24750yX.A0G(context, 0);
        return new GridLayoutConfigForLayoutInput(this.A05.A00(context), this.A06.A00(context), this.A07.A00(context), this.A02.A00(context), this.A03.A00(context), this.A08.A00(context), this.A01.A00(context), this.A04.A00(context), this.A0C, this.A0D, false, this.A0A, this.A0B, this.A00, this.A09);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C8H4) {
                C8H4 c8h4 = (C8H4) obj;
                if (!C24750yX.areEqual(this.A05, c8h4.A05) || !C24750yX.areEqual(this.A06, c8h4.A06) || !C24750yX.areEqual(this.A07, c8h4.A07) || !C24750yX.areEqual(this.A02, c8h4.A02) || !C24750yX.areEqual(this.A03, c8h4.A03) || !C24750yX.areEqual(this.A08, c8h4.A08) || !C24750yX.areEqual(this.A01, c8h4.A01) || !C24750yX.areEqual(this.A04, c8h4.A04) || this.A0C != c8h4.A0C || this.A0D != c8h4.A0D || this.A0A != c8h4.A0A || this.A0B != c8h4.A0B || this.A00 != c8h4.A00 || !C24750yX.areEqual(this.A09, c8h4.A09)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A03(this.A00, AbstractC56782gY.A01(AbstractC56782gY.A01((AbstractC56782gY.A01(AbstractC56782gY.A01(AnonymousClass002.A03(this.A04, AnonymousClass002.A03(this.A01, AnonymousClass002.A03(this.A08, AnonymousClass002.A03(this.A03, AnonymousClass002.A03(this.A02, AnonymousClass002.A03(this.A07, AnonymousClass002.A03(this.A06, C18N.A06(this.A05)))))))), this.A0C), this.A0D) + AbstractC56782gY.A00()) * 31, this.A0A), this.A0B)) + AnonymousClass001.A00(this.A09);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("GridLayoutConfig(leftPadding=");
        sbA0k.append(this.A05);
        sbA0k.append(", rightPadding=");
        sbA0k.append(this.A06);
        sbA0k.append(", topPadding=");
        sbA0k.append(this.A07);
        sbA0k.append(", bottomPadding=");
        sbA0k.append(this.A02);
        sbA0k.append(", horizontalSpacing=");
        sbA0k.append(this.A03);
        sbA0k.append(", verticalSpacing=");
        sbA0k.append(this.A08);
        sbA0k.append(", bottomInset=");
        sbA0k.append(this.A01);
        sbA0k.append(", itemHeightOffset=");
        sbA0k.append(this.A04);
        sbA0k.append(", disablesFloatingSelfView=");
        sbA0k.append(this.A0C);
        sbA0k.append(", skipsDefaultGridLayout=");
        sbA0k.append(this.A0D);
        AbstractC165647oU.A1K(sbA0k, ", forcesHorizontalLayoutForTwoPersonLayout=");
        sbA0k.append(", appliesPaddingToFullscreenLayout=");
        sbA0k.append(this.A0A);
        sbA0k.append(", aspectFillFullscreenSingleItem=");
        sbA0k.append(this.A0B);
        sbA0k.append(", selfViewLocation=");
        sbA0k.append(this.A00);
        sbA0k.append(", layoutExtras=");
        return AnonymousClass001.A0a(this.A09, sbA0k);
    }

    public C8H4() {
        this(null, null, null, null, null, null, null, null, null, 32767, false, false, false, false);
    }
}
