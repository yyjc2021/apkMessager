package p000X;

import android.text.TextUtils;
import java.nio.CharBuffer;
import redex.C$StoreFenceHelper;

/* renamed from: X.0XV, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0XV {
    public String A00;
    public String A01;
    public String A02;

    public C0XV(String str, String str2, String str3) {
        this.A02 = str;
        this.A00 = str2;
        this.A01 = str3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static void A00(CharBuffer charBuffer) throws NumberFormatException {
        int iLimit = charBuffer.limit() - charBuffer.position();
        if (iLimit >= 4 || iLimit <= 0) {
            throw AnonymousClass001.A0L("IPV4 octet must contain between 1 and 3 digits");
        }
        try {
            int i = Integer.parseInt(charBuffer.toString(), 10);
            if (i < 0 || i > 255) {
                throw AbstractC10760Rg.A03("IPV4 octet value must be between 0 and 255, got ", i);
            }
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(AnonymousClass001.A0Z(charBuffer, "Unable to parse decimal octet ", AnonymousClass001.A0k()), e);
        }
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        if (!TextUtils.isEmpty(this.A02)) {
            sbA0k.append("<REDACTED>");
            sbA0k.append("@");
        }
        String str = this.A00;
        if (!TextUtils.isEmpty(str)) {
            sbA0k.append(str);
        }
        String str2 = this.A01;
        if (!TextUtils.isEmpty(str2)) {
            sbA0k.append(":");
            sbA0k.append(str2);
        }
        return sbA0k.toString();
    }
}
