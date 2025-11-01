package androidx.compose.foundation.text.modifiers;

import p000X.AbstractC56782gY;
import p000X.AbstractC58639TaC;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C24750yX;
import p000X.TNE;
import p000X.U6H;
import p000X.U7d;

/* loaded from: classes11.dex */
public final class TextStringSimpleElement extends AbstractC58639TaC {
    public int A00;
    public int A01;
    public int A02;
    public U7d A03;
    public TNE A04;
    public U6H A05;
    public String A06;
    public boolean A07;

    @Override // p000X.AbstractC58639TaC
    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof TextStringSimpleElement) {
                TextStringSimpleElement textStringSimpleElement = (TextStringSimpleElement) obj;
                if (!C24750yX.areEqual(this.A03, textStringSimpleElement.A03) || !C24750yX.areEqual(this.A06, textStringSimpleElement.A06) || !C24750yX.areEqual(this.A04, textStringSimpleElement.A04) || !C24750yX.areEqual(this.A05, textStringSimpleElement.A05) || this.A02 != textStringSimpleElement.A02 || this.A07 != textStringSimpleElement.A07 || this.A00 != textStringSimpleElement.A00 || this.A01 != textStringSimpleElement.A01) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.AbstractC58639TaC
    public int hashCode() {
        return ((((AbstractC56782gY.A01((AnonymousClass002.A03(this.A05, AnonymousClass002.A03(this.A04, AbstractC93734aB.A03(this.A06))) + this.A02) * 31, this.A07) + this.A00) * 31) + this.A01) * 31) + AnonymousClass001.A03(this.A03);
    }
}
