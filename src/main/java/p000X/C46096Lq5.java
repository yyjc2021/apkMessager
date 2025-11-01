package p000X;

import com.facebook.browser.lite.extensions.autofill.falcologger.AutofillInteractionEventData$CredentialStatus$Companion;
import kotlinx.serialization.Serializable;

@Serializable
/* renamed from: X.Lq5 */
/* loaded from: classes9.dex */
public final class C46096Lq5 extends C0JW {
    public static final AutofillInteractionEventData$CredentialStatus$Companion Companion = new AutofillInteractionEventData$CredentialStatus$Companion();
    public String A00;
    public String A01;
    public String A02;
    public boolean A03;
    public boolean A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C46096Lq5) {
                C46096Lq5 c46096Lq5 = (C46096Lq5) obj;
                if (!C24750yX.areEqual(this.A01, c46096Lq5.A01) || !C24750yX.areEqual(this.A00, c46096Lq5.A00) || !C24750yX.areEqual(this.A02, c46096Lq5.A02) || this.A03 != c46096Lq5.A03 || this.A04 != c46096Lq5.A04) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AbstractC56782gY.A01(AnonymousClass001.A04(this.A02, AnonymousClass001.A04(this.A00, AbstractC93734aB.A03(this.A01))), this.A03), this.A04);
    }
}
