package androidx.compose.foundation.text.modifiers;

import java.util.List;
import kotlin.jvm.functions.Function1;
import p000X.AbstractC56782gY;
import p000X.AbstractC58639TaC;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C59557TsM;
import p000X.TNE;
import p000X.U6H;
import p000X.U7d;

/* loaded from: classes11.dex */
public final class TextAnnotatedStringElement extends AbstractC58639TaC {
    public int A00;
    public int A01;
    public int A02;
    public U7d A03;
    public C59557TsM A04;
    public TNE A05;
    public U6H A06;
    public List A07;
    public Function1 A08;
    public Function1 A09;
    public Function1 A0A;
    public boolean A0B;

    @Override // p000X.AbstractC58639TaC
    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof TextAnnotatedStringElement) {
                TextAnnotatedStringElement textAnnotatedStringElement = (TextAnnotatedStringElement) obj;
                if (!C24750yX.areEqual(this.A03, textAnnotatedStringElement.A03) || !C24750yX.areEqual(this.A04, textAnnotatedStringElement.A04) || !C24750yX.areEqual(this.A05, textAnnotatedStringElement.A05) || !C24750yX.areEqual(this.A07, textAnnotatedStringElement.A07) || !C24750yX.areEqual(this.A06, textAnnotatedStringElement.A06) || this.A0A != textAnnotatedStringElement.A0A || this.A09 != textAnnotatedStringElement.A09 || this.A02 != textAnnotatedStringElement.A02 || this.A0B != textAnnotatedStringElement.A0B || this.A00 != textAnnotatedStringElement.A00 || this.A01 != textAnnotatedStringElement.A01 || this.A08 != textAnnotatedStringElement.A08) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.AbstractC58639TaC
    public int hashCode() {
        int iA01 = (((((((((AbstractC56782gY.A01((((AnonymousClass002.A03(this.A06, AnonymousClass002.A03(this.A05, C18N.A06(this.A04))) + AnonymousClass001.A03(this.A0A)) * 31) + this.A02) * 31, this.A0B) + this.A00) * 31) + this.A01) * 31) + AnonymousClass001.A03(this.A07)) * 31) + AnonymousClass001.A03(this.A08)) * 31 * 31) + AnonymousClass001.A03(this.A03)) * 31;
        Function1 function1 = this.A09;
        return iA01 + (function1 != null ? function1.hashCode() : 0);
    }
}
