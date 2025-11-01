package p000X;

import java.util.Arrays;

/* renamed from: X.3sb */
/* loaded from: classes3.dex */
public final class C82733sb {
    public C82743sc A00;
    public final C82743sc A01;
    public final String A02;

    public C82733sb(String str) {
        C82743sc c82743sc = new C82743sc();
        this.A01 = c82743sc;
        this.A00 = c82743sc;
        if (str != null) {
            this.A02 = str;
        } else {
            C0CO.A02(str);
            throw C0RU.createAndThrow();
        }
    }

    public static void A00(C82733sb c82733sb, Object obj, String str) {
        C82743sc c82743sc = new C82743sc();
        c82733sb.A00.A00 = c82743sc;
        c82733sb.A00 = c82743sc;
        c82743sc.A01 = obj;
        c82743sc.A02 = str;
    }

    public void A01(String str, boolean z) {
        A00(this, String.valueOf(z), str);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(32);
        sb.append(this.A02);
        sb.append('{');
        String str = "";
        for (C82743sc c82743sc = this.A01.A00; c82743sc != null; c82743sc = c82743sc.A00) {
            Object obj = c82743sc.A01;
            sb.append(str);
            if (c82743sc.A02 != null) {
                sb.append(c82743sc.A02);
                sb.append('=');
            }
            if (obj == null || !obj.getClass().isArray()) {
                sb.append(obj);
            } else {
                String strDeepToString = Arrays.deepToString(new Object[]{obj});
                sb.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
            }
            str = ", ";
        }
        sb.append('}');
        return sb.toString();
    }
}
