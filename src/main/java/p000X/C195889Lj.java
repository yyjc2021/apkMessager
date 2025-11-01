package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.9Lj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C195889Lj extends C1H4 {
    public int A00;
    public FbUserSession A01;
    public C89744Gn A02;
    public C29X A03;
    public MigColorScheme A04;
    public Integer A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        Drawable drawableA0A;
        int iAjl;
        C24750yX.A0G(c479229a, 0);
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        int iIntValue = this.A05.intValue();
        if (iIntValue == 0) {
            drawableA0A = c45761zkA0O.A0A(EnumC34131dQ.A7h, 0);
            iAjl = this.A04.Ajl();
        } else {
            if (iIntValue != 1) {
                throw C18N.A16();
            }
            drawableA0A = c45761zkA0O.A0A(EnumC34131dQ.A6H, 0);
            iAjl = this.A00;
        }
        C2O6 c2o6 = new C2O6(iAjl, iAjl);
        C79083lw c79083lwA05 = C79073lv.A05(c479229a.A06);
        c79083lwA05.A2T(this.A04);
        c79083lwA05.A2S(drawableA0A);
        c79083lwA05.A2U("");
        AbstractC165617oR.A1O(c79083lwA05, C0RG.A0N);
        EnumC84673wg enumC84673wg = EnumC84673wg.A0B;
        C79073lv c79073lv = c79083lwA05.A01;
        c79073lv.A05 = enumC84673wg;
        c79073lv.A04 = c2o6;
        c79083lwA05.A1a(this.A02);
        AbstractC49322Fi.A00(c79083lwA05, this.A03);
        return c79083lwA05.A2O();
    }
}
