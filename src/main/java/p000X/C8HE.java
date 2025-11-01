package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;
import java.util.List;
import java.util.Map;

/* renamed from: X.8HE */
/* loaded from: classes5.dex */
public final class C8HE extends C0JW {
    public final float A00;
    public final float A01;
    public final AbstractC189798wn A02;
    public final AbstractC189798wn A03;
    public final AbstractC189798wn A04;
    public final AbstractC189798wn A05;
    public final Integer A06;
    public final boolean A07;

    public C8HE(AbstractC189798wn abstractC189798wn, AbstractC189798wn abstractC189798wn2, AbstractC189798wn abstractC189798wn3, AbstractC189798wn abstractC189798wn4, Integer num, float f, float f2, boolean z) {
        C24750yX.A0G(num, 1);
        this.A06 = num;
        this.A00 = f;
        this.A01 = f2;
        this.A07 = z;
        this.A03 = abstractC189798wn;
        this.A05 = abstractC189798wn2;
        this.A04 = abstractC189798wn3;
        this.A02 = abstractC189798wn4;
    }

    public static C186348pq A00(C186318pn c186318pn, Integer num, List list, Map map) {
        C8H3 c8h3 = C8HD.A00;
        return new C186348pq(c186318pn, new C8HE(c8h3, c8h3, c8h3, c8h3, num, 1.0f, 0.25f, false), (Integer) (-16777216), list, map, 16);
    }

    public static String A01(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "MINIMIZABLE";
            case 2:
                return "NORMAL";
            case 3:
                return "LARGE";
            default:
                return "HIDDEN";
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C8HE) {
                C8HE c8he = (C8HE) obj;
                if (this.A06 != c8he.A06 || Float.compare(this.A00, c8he.A00) != 0 || Float.compare(this.A01, c8he.A01) != 0 || this.A07 != c8he.A07 || !C24750yX.areEqual(this.A03, c8he.A03) || !C24750yX.areEqual(this.A05, c8he.A05) || !C24750yX.areEqual(this.A04, c8he.A04) || !C24750yX.areEqual(this.A02, c8he.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        Integer num = this.A06;
        return C18N.A07(this.A02, AnonymousClass002.A03(this.A04, AnonymousClass002.A03(this.A05, AnonymousClass002.A03(this.A03, AbstractC56782gY.A01(C18N.A01(C18N.A01(C18Q.A03(num, A01(num)) * 31, this.A00), this.A01), this.A07)))));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("GridFloatingLayoutConfig(mode=");
        Integer num = this.A06;
        sbA0k.append(num != null ? A01(num) : StrictModeDI.empty);
        sbA0k.append(", aspectRatio=");
        sbA0k.append(this.A00);
        sbA0k.append(", sizeRatio=");
        sbA0k.append(this.A01);
        sbA0k.append(", shouldShowMinimizableSize=");
        sbA0k.append(this.A07);
        sbA0k.append(", leftMargin=");
        sbA0k.append(this.A03);
        sbA0k.append(", topMargin=");
        sbA0k.append(this.A05);
        sbA0k.append(", rightMargin=");
        sbA0k.append(this.A04);
        sbA0k.append(", bottomMargin=");
        return AnonymousClass001.A0a(this.A02, sbA0k);
    }
}
