package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.compose.p002ui.platform.AndroidCompositionLocals_androidKt;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.tigon.tigonhuc.HucClient;

/* loaded from: classes11.dex */
public abstract class THz {
    public static final C53612aB A00(Context context, SHT sht, C53292Zf c53292Zf) {
        AbstractC93764aE.A13(context, c53292Zf, sht);
        EnumC53342Zk enumC53342Zk = sht.A00;
        if (enumC53342Zk == EnumC53342Zk.A0G) {
            C53612aB c53612aB = C53612aB.A0C;
            C24750yX.A0D(c53612aB);
            return c53612aB;
        }
        C5GK c5gk = (C5GK) AbstractC272018e.A05(131243);
        MigColorScheme migColorScheme = (MigColorScheme) AbstractC272018e.A07(context, 66203);
        int i = c53292Zf.A05;
        float f = c53292Zf.A00;
        return new C53612aB(c5gk.A00(context, enumC53342Zk, migColorScheme, EnumC53632aD.BOTTOM_RIGHT, sht.A01, f, i));
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(InterfaceC10960Sg interfaceC10960Sg, UCC ucc, SHT sht, C53292Zf c53292Zf, String str, int i, int i2) {
        U61 u61ARR;
        C60001U3n c60001U3n;
        String str2 = str;
        UCC ucc2 = ucc;
        boolean zA0Q = C24750yX.A0Q(0, sht, c53292Zf);
        interfaceC10960Sg.DCg(1471383694);
        int iA03 = (i2 & 1) != 0 ? i | 6 : (i & 6) == 0 ? AbstractC22364AkP.A03(interfaceC10960Sg, sht) | i : i;
        if ((i2 & 2) != 0) {
            iA03 |= 48;
        } else if ((i & 48) == 0) {
            iA03 |= AbstractC56226RyZ.A08(interfaceC10960Sg, c53292Zf);
        }
        int i3 = i2 & 4;
        if (i3 != 0) {
            iA03 |= 384;
        } else if ((i & 384) == 0) {
            iA03 |= AbstractC56226RyZ.A0D(interfaceC10960Sg, ucc2);
        }
        int i4 = i2 & 8;
        if (i4 != 0) {
            iA03 |= 3072;
        } else if ((i & 3072) == 0) {
            iA03 |= AbstractC56226RyZ.A0E(interfaceC10960Sg, str2);
        }
        if ((iA03 & 1171) != 1170 || !interfaceC10960Sg.BEM()) {
            if (i3 != 0) {
                ucc2 = UCC.A00;
            }
            if (i4 != 0) {
                str2 = null;
            }
            EnumC53342Zk enumC53342Zk = sht.A00;
            if (enumC53342Zk == EnumC53342Zk.A0G) {
                u61ARR = interfaceC10960Sg.ARR();
                if (u61ARR != null) {
                    c60001U3n = new C60001U3n(ucc2, sht, c53292Zf, str2, i, i2, 0);
                    C58610TZj.A00(u61ARR, c60001U3n);
                }
                return;
            }
            C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
            Context context = (Context) TUZ.A04(c11000Sk, AndroidCompositionLocals_androidKt.A01);
            boolean zA1P = AnonymousClass001.A1P(iA03 & 14, 4) | AbstractC56225RyY.A1R(interfaceC10960Sg, context, c53292Zf);
            Object objA0G = C11000Sk.A0G(c11000Sk);
            if (!zA1P) {
                Object obj = objA0G;
                if (objA0G == C10950Sf.A00) {
                    C53892ad c53892ad = new C53892ad(context.getResources());
                    C53612aB c53612aBA00 = A00(context, sht, c53292Zf);
                    AbstractC272018e.A05(16804);
                    C53882ac.A00(context, enumC53342Zk.tileBadge, c53612aBA00, c53892ad);
                    C11000Sk.A0n(c11000Sk, c53892ad);
                    obj = c53892ad;
                }
                AbstractC57353Slt.A00(interfaceC10960Sg, null, ucc2, null, TK9.A00((Drawable) obj, interfaceC10960Sg), null, str2, 0.0f, ((iA03 >> 6) & 112) | (iA03 & 896), HucClient.BODY_UPLOAD_TIMEOUT_SECONDS);
            }
            C58610TZj.A00(u61ARR, c60001U3n);
        }
        interfaceC10960Sg.DB8();
        u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            c60001U3n = new C60001U3n(ucc2, sht, c53292Zf, str2, i, i2, zA0Q ? 1 : 0);
            C58610TZj.A00(u61ARR, c60001U3n);
        }
    }
}
