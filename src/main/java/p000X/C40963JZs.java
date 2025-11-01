package p000X;

import com.meta.metaai.imagine.model.ImageAspectRatio;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.JZs, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40963JZs {
    public JZ2 A00;
    public JZ2 A01;
    public ImageAspectRatio A02;
    public CharSequence A03;
    public String A04;
    public String A05;
    public List A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;

    public static final C40963JZs A00(JZ2 jz2, JZ2 jz22, ImageAspectRatio imageAspectRatio, CharSequence charSequence, String str, String str2, List list, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        C24750yX.A0G(charSequence, 0);
        AbstractC93754aD.A1M(list, imageAspectRatio);
        C24750yX.A0G(str2, 10);
        C40963JZs c40963JZs = new C40963JZs();
        c40963JZs.A03 = charSequence;
        c40963JZs.A09 = z;
        c40963JZs.A0A = z2;
        c40963JZs.A00 = jz2;
        c40963JZs.A01 = jz22;
        c40963JZs.A06 = list;
        c40963JZs.A02 = imageAspectRatio;
        c40963JZs.A04 = str;
        c40963JZs.A07 = z3;
        c40963JZs.A0B = z4;
        c40963JZs.A05 = str2;
        c40963JZs.A08 = z5;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c40963JZs;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40963JZs) {
                C40963JZs c40963JZs = (C40963JZs) obj;
                if (!C24750yX.areEqual(this.A03, c40963JZs.A03) || this.A09 != c40963JZs.A09 || this.A0A != c40963JZs.A0A || !C24750yX.areEqual(this.A00, c40963JZs.A00) || !C24750yX.areEqual(this.A01, c40963JZs.A01) || !C24750yX.areEqual(this.A06, c40963JZs.A06) || this.A02 != c40963JZs.A02 || !C24750yX.areEqual(this.A04, c40963JZs.A04) || this.A07 != c40963JZs.A07 || this.A0B != c40963JZs.A0B || !C24750yX.areEqual(this.A05, c40963JZs.A05) || this.A08 != c40963JZs.A08) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AnonymousClass001.A04(this.A05, AbstractC56782gY.A01(AbstractC56782gY.A01((AnonymousClass002.A03(this.A02, AnonymousClass002.A03(this.A06, (((AbstractC56782gY.A01(AbstractC56782gY.A01(C18N.A06(this.A03), this.A09), this.A0A) + AnonymousClass001.A00(this.A00)) * 31) + AnonymousClass001.A00(this.A01)) * 31)) + AbstractC93734aB.A04(this.A04)) * 31, this.A07), this.A0B)), this.A08);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CanvasCreationUiState(currentPrompt=");
        sbA0k.append((Object) this.A03);
        sbA0k.append(", isKeyboardVisible=");
        sbA0k.append(this.A09);
        sbA0k.append(", isNullState=");
        sbA0k.append(this.A0A);
        sbA0k.append(", generatedResult=");
        sbA0k.append(this.A00);
        sbA0k.append(", previousResult=");
        sbA0k.append(this.A01);
        sbA0k.append(", suggestions=");
        sbA0k.append(this.A06);
        sbA0k.append(", aspectRatio=");
        sbA0k.append(this.A02);
        sbA0k.append(", actionButtonText=");
        sbA0k.append(this.A04);
        sbA0k.append(", hasGenerationError=");
        sbA0k.append(this.A07);
        sbA0k.append(", shouldFocusTextInput=");
        sbA0k.append(this.A0B);
        sbA0k.append(", placeholderText=");
        sbA0k.append(this.A05);
        sbA0k.append(", hideActionButton=");
        return AbstractC36440HSv.A0i(sbA0k, this.A08);
    }
}
