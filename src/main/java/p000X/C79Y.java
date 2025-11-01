package p000X;

import android.content.Context;
import java.util.Map;

/* renamed from: X.79Y */
/* loaded from: classes4.dex */
public abstract class C79Y {
    public final Map A00 = AnonymousClass001.A0w();

    public abstract C09Z A01(C5UP c5up, Object obj, String str);

    public String A02() {
        return "";
    }

    public abstract String A03();

    public abstract void A04();

    public void A05(C0X0 c0x0, String str) {
        A0A(c0x0, null, str);
    }

    public void A06(L0J l0j, String str, String str2) {
        String strA03 = A03();
        Integer num = C0RG.A00;
        C5UP c5up = new C5UP(this);
        c5up.A04 = str;
        c5up.A05 = strA03;
        c5up.A03 = str2;
        c5up.A01 = l0j;
        c5up.A02 = num;
        this.A00.put(str, c5up);
    }

    public void A07(L0J l0j, String str, String str2, String str3) {
        Integer num = C0RG.A00;
        C5UP c5up = new C5UP(this);
        c5up.A04 = str;
        c5up.A05 = str2;
        c5up.A03 = str3;
        c5up.A01 = l0j;
        c5up.A02 = num;
        this.A00.put(str, c5up);
    }

    public abstract boolean A08(String str);

    public C09Z A09(Context context, C0X0 c0x0, Object obj, String str) {
        return A0A(c0x0, obj, str);
    }

    public C09Z A0A(C0X0 c0x0, Object obj, String str) {
        String str2;
        C5UP c5up = (C5UP) this.A00.get(str);
        if (c5up == null) {
            str2 = "[Profile access][No-op] data is null";
        } else {
            c5up.A00 = c0x0;
            if (A08(str)) {
                A04();
                if (c0x0 != null) {
                    if (str != null && c0x0.A0a(str) != null) {
                        return null;
                    }
                    C09Z c09zA01 = A01(c5up, obj, str);
                    if (C0A8.A01(c0x0)) {
                        c09zA01.A0x(c0x0, str);
                        return c09zA01;
                    }
                    C18960nH.A0E("ZeroDialogController", "Attempting to show fragment after onSaveInstanceState() has been called");
                    return null;
                }
                return null;
            }
            L0J l0j = c5up.A01;
            if (l0j != null) {
                l0j.BxF(obj);
                return null;
            }
            str2 = "[Profile access][No-op] dialogListener is null";
        }
        C18960nH.A0F("ZeroDialogController", str2);
        return null;
    }
}
