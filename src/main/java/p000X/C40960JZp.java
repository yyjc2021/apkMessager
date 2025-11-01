package p000X;

import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.JZp, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40960JZp {
    public final int A00;
    public final ImageAspectRatio A01;
    public final String A02;
    public final String A03;
    public final List A04;
    public final boolean A05;
    public final boolean A06;
    public final boolean A07;
    public final boolean A08;
    public final boolean A09;
    public final boolean A0A;

    public C40960JZp(ImageAspectRatio imageAspectRatio, String str, String str2, List list, int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        boolean z6;
        Boolean bool;
        boolean z7;
        C24750yX.A0G(str2, 8);
        this.A04 = list;
        this.A00 = i;
        this.A01 = imageAspectRatio;
        this.A06 = z;
        this.A09 = z2;
        this.A08 = z3;
        this.A03 = str;
        this.A02 = str2;
        this.A05 = z4;
        this.A0A = z5;
        boolean z8 = false;
        if ((list instanceof Collection) && list.isEmpty()) {
            z6 = false;
        } else {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((C41754Jmz) it.next()).A02 == C0RG.A00) {
                    z6 = true;
                    break;
                }
            }
            z6 = false;
        }
        List list2 = this.A04;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            z7 = true;
        } else {
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                ImagineGeneratedMedia imagineGeneratedMedia = ((C41754Jmz) it2.next()).A01;
                if (imagineGeneratedMedia != null && (bool = imagineGeneratedMedia.A05) != null && !bool.booleanValue()) {
                    z7 = false;
                    break;
                }
            }
            z7 = true;
        }
        if (!z6 && z7) {
            z8 = true;
        }
        this.A07 = z8;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40960JZp) {
                C40960JZp c40960JZp = (C40960JZp) obj;
                if (!C24750yX.areEqual(this.A04, c40960JZp.A04) || this.A00 != c40960JZp.A00 || this.A01 != c40960JZp.A01 || this.A06 != c40960JZp.A06 || this.A09 != c40960JZp.A09 || this.A08 != c40960JZp.A08 || !C24750yX.areEqual(this.A03, c40960JZp.A03) || !C24750yX.areEqual(this.A02, c40960JZp.A02) || this.A05 != c40960JZp.A05 || this.A0A != c40960JZp.A0A) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AbstractC56782gY.A01(AnonymousClass001.A04(this.A02, AnonymousClass001.A04(this.A03, AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AnonymousClass002.A03(this.A01, (C18N.A06(this.A04) + this.A00) * 31), this.A06), this.A09), this.A08))), this.A05), this.A0A);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ImagineResultsUiState(images=");
        sbA0k.append(this.A04);
        sbA0k.append(", numImagesPerPage=");
        sbA0k.append(this.A00);
        sbA0k.append(", aspectRatio=");
        sbA0k.append(this.A01);
        sbA0k.append(", fadeImages=");
        sbA0k.append(this.A06);
        sbA0k.append(", roundResultCorners=");
        sbA0k.append(this.A09);
        sbA0k.append(", promptBarEnabled=");
        sbA0k.append(this.A08);
        sbA0k.append(", promptBarText=");
        sbA0k.append(this.A03);
        sbA0k.append(", promptBarPlaceholderText=");
        sbA0k.append(this.A02);
        sbA0k.append(", alwaysShowPromptBarGenerateButton=");
        sbA0k.append(this.A05);
        sbA0k.append(", showSaveInLongPress=");
        return AbstractC36440HSv.A0i(sbA0k, this.A0A);
    }
}
