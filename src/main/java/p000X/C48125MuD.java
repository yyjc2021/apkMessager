package p000X;

import com.facebook.iabadscontext.IABAdsContext;
import com.facebook.iabadscontext.IABBwPayPalExtension;

/* renamed from: X.MuD */
/* loaded from: classes9.dex */
public final class C48125MuD {
    public static int A04;
    public static C48125MuD A05;
    public IABAdsContext A00;
    public IABBwPayPalExtension A01;
    public String A02;
    public boolean A03;

    public static void A00(AbstractC09640Lv abstractC09640Lv) {
        IABBwPayPalExtension iABBwPayPalExtension;
        String str;
        C48125MuD c48125MuD = A05;
        if (c48125MuD == null || (iABBwPayPalExtension = c48125MuD.A01) == null || (str = iABBwPayPalExtension.A02) == null) {
            return;
        }
        abstractC09640Lv.A07("test_variant", str);
    }
}
