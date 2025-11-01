package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Fp1, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33401Fp1 {
    public static final void A00(FbUserSession fbUserSession, C41681s6 c41681s6, C6Y4 c6y4, MigColorScheme migColorScheme, List list) {
        InterfaceC162277iT c5b7;
        ImmutableList immutableList;
        C18O.A1M(fbUserSession, 0, list);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A0a(300.0f);
        Context context = c41681s6.A0C;
        String string = context.getApplicationContext().getString(2132017932);
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A2J;
        String string2 = context.getApplicationContext().getString(2132019082);
        ViewOnClickListenerC34509Gah viewOnClickListenerC34509GahA00 = ViewOnClickListenerC34509Gah.A00(c6y4, 9);
        C33J c33j = new C33J();
        c33j.A01 = fbUserSession;
        c33j.A03 = migColorScheme;
        c33j.A05 = string;
        c33j.A02 = enumC34131dQ;
        c33j.A04 = string2;
        c33j.A00 = viewOnClickListenerC34509GahA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c26uA01.A2P(c33j);
        C22957AuU c22957AuUA05 = C22945AuI.A05(c41681s6);
        ViewOnClickListenerC34486GaJ viewOnClickListenerC34486GaJ = new ViewOnClickListenerC34486GaJ(7, list, c41681s6, c6y4, migColorScheme, fbUserSession);
        ImmutableList.Builder builder = ImmutableList.builder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C6YA c6ya = (C6YA) it.next();
            C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
            c1083656wA0c.A00 = AbstractC165607oQ.A06(c6ya);
            c1083656wA0c.A05(migColorScheme);
            CharSequence charSequence = c6ya.A09;
            if (charSequence == null || charSequence.length() == 0) {
                c1083656wA0c.A08(c6ya.A0A);
            } else {
                c1083656wA0c.A08(charSequence);
                c1083656wA0c.A07(c6ya.A0A);
            }
            CharSequence charSequence2 = c6ya.A08;
            if (charSequence2 != null) {
                C83K c83kA01 = C83G.A01(charSequence2.toString());
                String strA0P = c41681s6.A0P(2132017935);
                C24750yX.A0G(c83kA01, 1);
                C109725Cp c109725Cp = new C109725Cp();
                c109725Cp.A01 = migColorScheme;
                c109725Cp.A02 = strA0P;
                c109725Cp.A00 = c83kA01;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c1083656wA0c.A03 = c109725Cp;
            }
            View.OnClickListener onClickListener = c6ya.A01;
            if (onClickListener != null) {
                Gv2.A00(c1083656wA0c, c6y4, onClickListener, 26);
            }
            if (c6ya.A05 == null && c6ya.A06 == null && (immutableList = c6ya.A07) != null && immutableList.isEmpty()) {
                C27334Css c27334Css = c6ya.A04;
                if (c27334Css == null) {
                    AbstractC22358AkJ.A1N(c1083656wA0c, builder);
                } else if (c27334Css.A05) {
                    c5b7 = AbstractC22770ArN.A00(new GwI(c27334Css, c6y4, 14), migColorScheme, c27334Css.A04, null);
                } else {
                    CharSequence charSequence3 = c27334Css.A04;
                    if (charSequence3 == null) {
                        charSequence3 = "";
                    }
                    c5b7 = new C5B7(S2B.A01, migColorScheme, charSequence3, null, false);
                }
            } else {
                ViewOnClickListenerC34488GaM viewOnClickListenerC34488GaM = new ViewOnClickListenerC34488GaM(3, c6ya, migColorScheme, c6y4, viewOnClickListenerC34486GaJ, c41681s6, fbUserSession);
                C109545Bx c109545Bx = new C109545Bx();
                c109545Bx.A01 = migColorScheme;
                c109545Bx.A00 = viewOnClickListenerC34488GaM;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c5b7 = c109545Bx;
            }
            AbstractC22355AkG.A1S(c1083656wA0c, c5b7);
            AbstractC22358AkJ.A1N(c1083656wA0c, builder);
        }
        C22957AuU.A07(c22957AuUA05, builder);
        c22957AuUA05.A0K();
        c22957AuUA05.A0D();
        C22945AuI c22945AuI = c22957AuUA05.A01;
        C24750yX.A0C(c22945AuI);
        c6y4.A01(AbstractC165607oQ.A0X(c26uA01, c22945AuI));
    }
}
