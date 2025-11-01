package p000X;

import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import java.util.List;

/* renamed from: X.IqG */
/* loaded from: classes8.dex */
public final class C39513IqG extends AbstractC40253J6q {
    public final float A00;
    public final InterfaceC44169KsD A01;
    public final AbstractC40109J0y A02;
    public final InterfaceC44170KsE A03;
    public final ImagineGeneratedMedia A04;
    public final String A05;
    public final List A06;
    public final boolean A07;
    public final boolean A08;
    public final boolean A09;
    public final boolean A0A;

    public C39513IqG(InterfaceC44169KsD interfaceC44169KsD, AbstractC40109J0y abstractC40109J0y, InterfaceC44170KsE interfaceC44170KsE, ImagineGeneratedMedia imagineGeneratedMedia, String str, List list, float f, boolean z, boolean z2, boolean z3, boolean z4) {
        this.A04 = imagineGeneratedMedia;
        this.A05 = str;
        this.A09 = z;
        this.A08 = z2;
        this.A02 = abstractC40109J0y;
        this.A01 = interfaceC44169KsD;
        this.A03 = interfaceC44170KsE;
        this.A07 = z3;
        this.A00 = f;
        this.A0A = z4;
        this.A06 = list;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C39513IqG) {
                C39513IqG c39513IqG = (C39513IqG) obj;
                if (!C24750yX.areEqual(this.A04, c39513IqG.A04) || !C24750yX.areEqual(this.A05, c39513IqG.A05) || this.A09 != c39513IqG.A09 || this.A08 != c39513IqG.A08 || !C24750yX.areEqual(this.A02, c39513IqG.A02) || !C24750yX.areEqual(this.A01, c39513IqG.A01) || !C24750yX.areEqual(this.A03, c39513IqG.A03) || this.A07 != c39513IqG.A07 || Float.compare(this.A00, c39513IqG.A00) != 0 || this.A0A != c39513IqG.A0A || !C24750yX.areEqual(this.A06, c39513IqG.A06)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC56782gY.A01(C18N.A01(AbstractC56782gY.A01((AnonymousClass002.A03(this.A01, AnonymousClass002.A03(this.A02, AbstractC56782gY.A01(AbstractC56782gY.A01(((AnonymousClass001.A00(this.A04) * 31) + C18P.A05(this.A05)) * 31, this.A09), this.A08))) + AnonymousClass001.A00(this.A03)) * 31, this.A07), this.A00), this.A0A) + AbstractC93734aB.A02(this.A06);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("EditScreen(currentMedia=");
        sbA0k.append(this.A04);
        sbA0k.append(", currentEditSuggestion=");
        sbA0k.append(this.A05);
        sbA0k.append(", isUndoAvailable=");
        sbA0k.append(this.A09);
        sbA0k.append(", isRedoAvailable=");
        sbA0k.append(this.A08);
        sbA0k.append(", navigationState=");
        sbA0k.append(this.A02);
        sbA0k.append(", screenState=");
        sbA0k.append(this.A01);
        sbA0k.append(", lastAction=");
        sbA0k.append(this.A03);
        sbA0k.append(", actionButtonEnabled=");
        sbA0k.append(this.A07);
        sbA0k.append(", trueAspectRatio=");
        sbA0k.append(this.A00);
        sbA0k.append(", reportButtonEnabled=");
        sbA0k.append(this.A0A);
        sbA0k.append(", suggestionsList=");
        return AnonymousClass001.A0a(this.A06, sbA0k);
    }

    public C39513IqG() {
        this(KM1.A00, C39506Iq9.A00, null, null, null, null, 1.0f, false, false, true, true);
    }
}
