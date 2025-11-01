package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$style.C01942;

/* renamed from: X.78d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC1517378d {
    public static final void A00(C140626hx c140626hx) {
        int i = 0;
        C272118f.A01(67762);
        boolean zA0H = C34781ei.A0H();
        boolean zA0G = C34781ei.A0G();
        EnumC1517478e enumC1517478e = EnumC1517478e.A03;
        boolean zA0F = C34781ei.A0F();
        C149256xQ c149256xQ = (C149256xQ) c140626hx.A07;
        MigColorScheme migColorSchemeAf6 = c149256xQ.A0V.Af6();
        Integer numValueOf = Integer.valueOf(migColorSchemeAf6.B7S());
        Integer numValueOf2 = Integer.valueOf(migColorSchemeAf6.BCT());
        Integer numValueOf3 = Integer.valueOf(migColorSchemeAf6.BCT());
        InterfaceC22349AkA interfaceC22349AkA = c149256xQ.A0W;
        Context contextAZ5 = interfaceC22349AkA.AZ5();
        Resources resources = contextAZ5.getResources();
        C2IH c2ih = C2IH.A06;
        Integer numValueOf4 = Integer.valueOf(resources.getDimensionPixelSize(c2ih.textSizeResId));
        Integer numValueOf5 = Integer.valueOf(C01942._name_removed__res_0x7f1f071f);
        Integer numValueOf6 = Integer.valueOf(C01942._name_removed__res_0x7f1f071e);
        FbUserSession fbUserSessionAo4 = interfaceC22349AkA.Ao4();
        AbstractC1517778h.A00((zA0H || zA0G) ? new C127105yr(contextAZ5.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f1900c8), zA0H, zA0G, C34781ei.A0a(fbUserSessionAo4)) : null, C34781ei.A0Z(fbUserSessionAo4) ? new C127095yq(null, contextAZ5.getResources().getDimensionPixelSize(2132344832), contextAZ5.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19001b), i, 124) : null, c140626hx, enumC1517478e, numValueOf, numValueOf2, numValueOf3, numValueOf4, numValueOf5, numValueOf6, true, true, true, true, zA0F);
        if (((MobileConfigUnsafeContext) c140626hx.A06()).Ac4(36322589961899148L) && ((MobileConfigUnsafeContext) c140626hx.A06()).Ac4(36322589962226829L)) {
            AbstractC1517778h.A00(null, null, c140626hx, EnumC1517478e.A04, Integer.valueOf(migColorSchemeAf6.B7S()), Integer.valueOf(migColorSchemeAf6.BCT()), Integer.valueOf(migColorSchemeAf6.BCT()), Integer.valueOf(contextAZ5.getResources().getDimensionPixelSize(c2ih.textSizeResId)), numValueOf5, numValueOf6, true, true, true, true, C34781ei.A0F());
        } else if (((MobileConfigUnsafeContext) c140626hx.A06()).Ac4(36322589961899148L)) {
            AbstractC1517778h.A00(null, null, c140626hx, EnumC1517478e.A04, null, null, null, null, null, null, false, false, false, false, false);
        }
    }
}
