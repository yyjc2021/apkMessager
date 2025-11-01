package p000X;

import com.facebookpay.offsite.models.message.ServerW3CShippingAddressConstants;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TGn {
    public static final TGn A04;
    public int A00;
    public int A01;
    public C59749Twk A02;
    public boolean A03;

    static {
        C59749Twk c59749Twk = C59749Twk.A02;
        TGn tGn = new TGn();
        tGn.A03 = true;
        tGn.A01 = 1;
        tGn.A00 = 1;
        tGn.A02 = c59749Twk;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A04 = tGn;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof TGn) {
                TGn tGn = (TGn) obj;
                if (this.A03 != tGn.A03 || this.A01 != tGn.A01 || this.A00 != tGn.A00 || !C24750yX.areEqual(this.A02, tGn.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A02, (((AbstractC56782gY.A01(AbstractC56782gY.A00() * 31 * 31, this.A03) + this.A01) * 31) + this.A00) * 31 * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ImeOptions(singleLine=");
        sbA0k.append(false);
        sbA0k.append(", capitalization=");
        sbA0k.append((Object) "None");
        sbA0k.append(", autoCorrect=");
        sbA0k.append(this.A03);
        sbA0k.append(", keyboardType=");
        sbA0k.append((Object) (this.A01 == 0 ? "Unspecified" : "Text"));
        sbA0k.append(", imeAction=");
        sbA0k.append((Object) (this.A00 != 0 ? ServerW3CShippingAddressConstants.DEFAULT : "None"));
        AbstractC36440HSv.A1R(sbA0k, ", platformImeOptions=");
        sbA0k.append(", hintLocales=");
        return AnonymousClass001.A0a(this.A02, sbA0k);
    }
}
