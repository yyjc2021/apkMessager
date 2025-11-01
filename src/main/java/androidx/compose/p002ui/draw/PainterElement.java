package androidx.compose.p002ui.draw;

import androidx.compose.p002ui.Alignment;
import p000X.AbstractC56782gY;
import p000X.AbstractC57097Sdo;
import p000X.AbstractC58639TaC;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C18N;
import p000X.C24750yX;
import p000X.THC;
import p000X.UBR;

/* loaded from: classes11.dex */
public final class PainterElement extends AbstractC58639TaC {
    public float A00;
    public Alignment A01;
    public AbstractC57097Sdo A02;
    public THC A03;
    public UBR A04;
    public boolean A05;

    @Override // p000X.AbstractC58639TaC
    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof PainterElement) {
                PainterElement painterElement = (PainterElement) obj;
                if (!C24750yX.areEqual(this.A03, painterElement.A03) || this.A05 != painterElement.A05 || !C24750yX.areEqual(this.A01, painterElement.A01) || !C24750yX.areEqual(this.A04, painterElement.A04) || Float.compare(this.A00, painterElement.A00) != 0 || !C24750yX.areEqual(this.A02, painterElement.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.AbstractC58639TaC
    public int hashCode() {
        return C18N.A01(AnonymousClass002.A03(this.A04, AnonymousClass002.A03(this.A01, AbstractC56782gY.A01(C18N.A06(this.A03), this.A05))), this.A00) + AnonymousClass001.A00(this.A02);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("PainterElement(painter=");
        sbA0k.append(this.A03);
        sbA0k.append(", sizeToIntrinsics=");
        sbA0k.append(this.A05);
        sbA0k.append(", alignment=");
        sbA0k.append(this.A01);
        sbA0k.append(", contentScale=");
        sbA0k.append(this.A04);
        sbA0k.append(", alpha=");
        sbA0k.append(this.A00);
        sbA0k.append(", colorFilter=");
        return AnonymousClass001.A0a(this.A02, sbA0k);
    }
}
