package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Fp2, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33402Fp2 {
    public static final void A00(View.OnClickListener onClickListener, FbUserSession fbUserSession, C41681s6 c41681s6, C6Y4 c6y4, MigColorScheme migColorScheme, CharSequence charSequence, Integer num, List list) {
        EnumC34131dQ enumC34131dQ;
        int i;
        C24750yX.A0G(fbUserSession, 0);
        AbstractC93754aD.A1M(charSequence, num);
        C26u c26uA00 = C26D.A00(c41681s6);
        c26uA00.A0a(300.0f);
        String string = charSequence.length() == 0 ? "" : charSequence.toString();
        if (num.intValue() != 1) {
            enumC34131dQ = EnumC34131dQ.A2J;
            i = 2132019082;
        } else {
            enumC34131dQ = EnumC34131dQ.A0h;
            i = 2132019081;
        }
        String strA0P = c41681s6.A0P(i);
        ViewOnClickListenerC34508Gag viewOnClickListenerC34508Gag = new ViewOnClickListenerC34508Gag(c6y4, onClickListener, 52);
        C33J c33j = new C33J();
        c33j.A01 = fbUserSession;
        c33j.A03 = migColorScheme;
        c33j.A05 = string;
        c33j.A02 = enumC34131dQ;
        c33j.A04 = strA0P;
        c33j.A00 = viewOnClickListenerC34508Gag;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c26uA00.A2P(c33j);
        C22957AuU c22957AuUA05 = C22945AuI.A05(c41681s6);
        ImmutableList.Builder builder = ImmutableList.builder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C27334Css c27334Css = (C27334Css) it.next();
            DAl dAl = new DAl();
            dAl.A00 = AbstractC165607oQ.A06(c27334Css);
            dAl.A07 = migColorScheme;
            dAl.A08(c27334Css.A04);
            boolean z = c27334Css.A05;
            dAl.A0A = z;
            if (z) {
                dAl.A04 = new Gv2(c6y4, c27334Css, 27);
            }
            builder.add((Object) dAl.A05());
        }
        C22957AuU.A07(c22957AuUA05, builder);
        c22957AuUA05.A0K();
        c22957AuUA05.A0D();
        C22945AuI c22945AuI = c22957AuUA05.A01;
        C24750yX.A0C(c22945AuI);
        c6y4.A01(AbstractC165607oQ.A0X(c26uA00, c22945AuI));
    }
}
