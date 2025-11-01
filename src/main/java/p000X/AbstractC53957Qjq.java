package p000X;

import kotlinx.serialization.descriptors.SerialDescriptor;

/* renamed from: X.Qjq */
/* loaded from: classes10.dex */
public abstract class AbstractC53957Qjq {
    public static final CharSequence A00(int i, CharSequence charSequence) {
        String strA0u;
        StringBuilder sbA0n;
        if (charSequence.length() >= 200) {
            if (i == -1) {
                int length = charSequence.length() - 60;
                if (length > 0) {
                    sbA0n = AnonymousClass001.A0n(".....");
                    strA0u = AbstractC22356AkH.A0u(charSequence, length, charSequence.length());
                }
            } else {
                int i2 = i - 30;
                int i3 = i + 30;
                String str = i2 <= 0 ? "" : ".....";
                strA0u = i3 >= charSequence.length() ? "" : ".....";
                sbA0n = AnonymousClass001.A0n(str);
                if (i2 < 0) {
                    i2 = 0;
                }
                int length2 = charSequence.length();
                if (i3 > length2) {
                    i3 = length2;
                }
                AnonymousClass001.A1H(sbA0n, charSequence.subSequence(i2, i3));
            }
            return AnonymousClass001.A0e(strA0u, sbA0n);
        }
        return charSequence;
    }

    public static final C55463RiJ A01(CharSequence charSequence, String str, int i) {
        C18P.A1I(str, charSequence);
        StringBuilder sbA0n = AnonymousClass001.A0n(str);
        sbA0n.append("\nJSON input: ");
        String strA0b = AnonymousClass001.A0b(A00(i, charSequence), sbA0n);
        C24750yX.A0G(strA0b, 1);
        if (i >= 0) {
            strA0b = AbstractC10760Rg.A0F(i, "Unexpected JSON token at offset ", ": ", strA0b);
        }
        C24750yX.A0G(strA0b, 1);
        return new C55463RiJ(strA0b);
    }

    public static final C55464RiK A02(SerialDescriptor serialDescriptor) {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Value of type '");
        sbA0k.append(serialDescriptor.BD6());
        sbA0k.append("' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '");
        sbA0k.append(serialDescriptor.AvE());
        String strA0e = AnonymousClass001.A0e("'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.", sbA0k);
        C24750yX.A0G(strA0e, 1);
        return new C55464RiK(strA0e);
    }

    public static final void A03(String str, AbstractC1518178l abstractC1518178l) {
        abstractC1518178l.A0G(AbstractC10760Rg.A0Z("Trailing comma before the end of JSON ", str), "Trailing commas are non-complaint JSON and not allowed by default. Use 'allowTrailingCommas = true' in 'Json {}' builder to support them.", abstractC1518178l.A00 - 1);
        throw C0RU.createAndThrow();
    }
}
