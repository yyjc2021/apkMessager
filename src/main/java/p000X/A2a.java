package p000X;

import android.content.Context;
import com.facebook.xapp.messaging.composer.aibot.event.AddAiBotCommandsWithNux;

/* loaded from: classes5.dex */
public abstract class A2a {
    public static final AddAiBotCommandsWithNux A00(Context context, String str) {
        C03R c03rA02 = A02(context, str);
        return new AddAiBotCommandsWithNux((String) c03rA02.first, AbstractC93734aB.A1E(new C22571Anq[]{new C22571Anq(EnumC134246Ry.A03), AnonymousClass001.A1U(c03rA02.second) ? new C22571Anq(EnumC134246Ry.A04) : null}));
    }

    public static final C03R A01(Context context, String str) {
        C03R c03rA02 = A02(context, str);
        Object obj = c03rA02.first;
        boolean zA1U = AnonymousClass001.A1U(c03rA02.second);
        String strA0N = AbstractC30428EMr.A00().A01() != null ? AbstractC10760Rg.A0N(context.getString(2132023732), '/') : null;
        String strA01 = AbstractC182408iA.A01(context);
        BTO bto = null;
        BTO bto2 = strA01 != null ? new BTO(C0RG.A0j, strA01) : null;
        if (strA0N != null && zA1U) {
            bto = new BTO(C0RG.A0u, strA0N);
        }
        return C18N.A17(obj, AbstractC93734aB.A1E(new BTO[]{bto2, bto}));
    }

    public static final C03R A02(Context context, String str) {
        String strA0N = AbstractC30428EMr.A00().A01() != null ? AbstractC10760Rg.A0N(context.getString(2132023732), '/') : null;
        boolean z = false;
        if (strA0N != null && AbstractC18140lj.A0d(str, AbstractC10760Rg.A0M(strA0N, ' '), false)) {
            z = true;
            str = AbstractC93734aB.A18(str, strA0N.length() + 1);
        }
        return C18N.A17(str, Boolean.valueOf(z));
    }
}
