package p000X;

import java.util.Arrays;
import java.util.EnumMap;
import java.util.Locale;
import java.util.Map;

/* renamed from: X.4VC */
/* loaded from: classes3.dex */
public final class C4VC {
    public final Map A00 = new EnumMap(EnumC46594MHc.class);

    public static final void A00(EnumC46594MHc enumC46594MHc, StringBuilder sb, int i, int i2, boolean z) {
        String strA0o;
        String str = String.format(Locale.US, "%.01f%%", Arrays.copyOf(new Object[]{Float.valueOf((i / i2) * 100.0f)}, 1));
        C24750yX.A0C(str);
        if (z) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append(" (");
            sbA0k.append(i);
            sbA0k.append('/');
            sbA0k.append(i2);
            strA0o = C18P.A0o(sbA0k);
        } else {
            strA0o = "";
        }
        StringBuilder sbA0k2 = AnonymousClass001.A0k();
        sbA0k2.append(' ');
        sbA0k2.append(enumC46594MHc);
        AnonymousClass001.A1F(": ", str, strA0o, sbA0k2);
        sbA0k2.append('\n');
        AnonymousClass001.A1H(sb, sbA0k2);
    }
}
