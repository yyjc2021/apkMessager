package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.HashSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.NqZ */
/* loaded from: classes9.dex */
public final class C49558NqZ implements InterfaceC162327iY {
    public static final C29T A03 = C29T.A04;
    public Context A00;
    public C273418w A01;
    public boolean A02;

    /* JADX WARN: Multi-variable type inference failed */
    private final InterfaceC161587hM A00(EnumC34131dQ enumC34131dQ, Integer num, int i) throws Resources.NotFoundException {
        C143736ng c143736ng;
        if (this.A02) {
            MigColorScheme migColorScheme = (MigColorScheme) C273318u.A05(this.A00, 66203);
            Integer num2 = C0RG.A00;
            String string = AbstractC93744aC.A06(this.A01).getString(i);
            C18O.A1N(migColorScheme, 1, num2);
            C7R1 c7r1 = new C7R1();
            c7r1.A01 = migColorScheme;
            c7r1.A00 = enumC34131dQ;
            c7r1.A03 = string;
            c7r1.A02 = num2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C24750yX.A0G(num, 1);
            C143746nh c143746nh = new C143746nh();
            ((AbstractC159277dN) c143746nh).A00 = c7r1;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c143746nh.A00 = num;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c143736ng = c143746nh;
        } else {
            HashSet hashSetA0x = AnonymousClass001.A0x();
            ColorDrawable colorDrawable = new ColorDrawable(((MigColorScheme) C273318u.A05(this.A00, 66203)).BHB());
            MigColorScheme migColorScheme2 = (MigColorScheme) C273318u.A05(this.A00, 66203);
            C2N6.A07(migColorScheme2, "colorScheme");
            String string2 = AbstractC93744aC.A06(this.A01).getString(i);
            C2N6.A07(string2, "text");
            C29V c29v = C29V.A09;
            C29T c29t = A03;
            C2N6.A07(c29t, "textStyle");
            c143736ng = new C143736ng(new C174088Ay(colorDrawable, null, null, enumC34131dQ, c29v, c29t, migColorScheme2, null, null, null, null, null, null, null, null, null, null, "", "", "", "", "", string2, hashSetA0x, 10010, false), num);
        }
        return c143736ng;
    }

    @Override // p000X.InterfaceC162327iY
    public InterfaceC161587hM AJ8(C23M c23m, boolean z) {
        Integer num;
        int i;
        EnumC34131dQ enumC34131dQ;
        Integer num2;
        int iA0D = AbstractC36436HSr.A0D(c23m, 0);
        if (iA0D == 0) {
            return null;
        }
        if (iA0D != 1) {
            if (iA0D == 2) {
                num2 = C0RG.A0Y;
            } else if (iA0D == 3) {
                num2 = C0RG.A0N;
            } else {
                if (iA0D != 4) {
                    throw C18N.A16();
                }
                if (z) {
                    num = C0RG.A0j;
                    i = 2132018531;
                    enumC34131dQ = EnumC34131dQ.A0A;
                    return A00(enumC34131dQ, num, i);
                }
                num = C0RG.A01;
                i = 2132029133;
            }
            return A00(null, num2, 2132020716);
        }
        num = C0RG.A0u;
        i = 2132020715;
        enumC34131dQ = EnumC34131dQ.A7t;
        return A00(enumC34131dQ, num, i);
    }
}
