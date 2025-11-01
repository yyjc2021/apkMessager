package p000X;

import android.content.Context;
import android.os.Build;
import com.google.android.gms.common.GoogleApiAvailability;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* renamed from: X.D9w */
/* loaded from: classes6.dex */
public final class C27851D9w {
    public final C273418w A00 = C273318u.A00(115616);

    public static final void A00(Context context, C27851D9w c27851D9w) {
        ((C41796Jnj) C273418w.A0D(c27851D9w.A00)).A01(C0RG.A08);
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put(JDX.A00(C0RG.A0C), "remove_key");
        C27992DHo.A00(AbstractC067307s.A00(context).A0A(COG.A02, ""), mapA0w, c27851D9w, 7);
    }

    public static final void A01(Context context, C27851D9w c27851D9w, Integer num, String str, String str2, String str3, String str4) {
        C41796Jnj c41796Jnj;
        Integer num2;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        if (str4.length() != 0) {
            arrayListA0t = AbstractC12100Xa.A0g(C18O.A0w(str4, "||", 0));
        }
        Iterator it = arrayListA0t.iterator();
        int iIndexOf = -1;
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            if (AbstractC18130li.A0V(strA0h, str, false)) {
                iIndexOf = arrayListA0t.indexOf(strA0h);
            }
        }
        if (iIndexOf != -1) {
            arrayListA0t.remove(iIndexOf);
            c41796Jnj = (C41796Jnj) C273418w.A0D(c27851D9w.A00);
            num2 = C0RG.A02;
        } else {
            c41796Jnj = (C41796Jnj) C273418w.A0D(c27851D9w.A00);
            num2 = C0RG.A03;
        }
        c41796Jnj.A02(num2);
        arrayListA0t.add(AbstractC10760Rg.A0o(str, str2, str3, '|', '|'));
        String strA0b = AbstractC12100Xa.A0b("||", "", "", arrayListA0t, null, -1);
        byte[] bytes = strA0b.getBytes(AnonymousClass062.A05);
        C24750yX.A0C(bytes);
        if (bytes.length <= 4000) {
            A02(context, c27851D9w, num, strA0b, false);
            return;
        }
        C41796Jnj c41796Jnj2 = (C41796Jnj) C273418w.A0D(c27851D9w.A00);
        Integer num3 = C0RG.A1O;
        C24750yX.A0G(num3, 0);
        Integer num4 = C0RG.A00;
        C41796Jnj.A00(c41796Jnj2, num3, num4, num4, num4, null);
    }

    public static final void A02(Context context, C27851D9w c27851D9w, Integer num, String str, boolean z) {
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put(JDX.A00(C0RG.A0C), "remove_one_account");
        byte[] bytes = str.getBytes(AnonymousClass062.A05);
        C24750yX.A0C(bytes);
        C068708h c068708hA00 = AbstractC067307s.A00(context);
        C28351DVu c28351DVu = new C28351DVu(bytes);
        Integer num2 = C0RG.A00;
        COG cog = COG.A02;
        (num == num2 ? c068708hA00.A08(c28351DVu, cog) : c068708hA00.A09(c28351DVu, cog, "")).A04(new C27979DHb(c27851D9w, mapA0w, z));
    }

    public final C22I A03(Context context) {
        int iA04 = GoogleApiAvailability.A00.A04(context);
        if ((iA04 == 0 || iA04 == 2) && Build.VERSION.SDK_INT >= 29) {
            return AbstractC067307s.A00(context).A0B(COG.A02, "");
        }
        return null;
    }

    public final void A04(Context context, String str) throws InterruptedException {
        Integer num;
        boolean zA0V = C24750yX.A0V(str, context);
        int iA04 = GoogleApiAvailability.A00.A04(context);
        if (iA04 == 0 || iA04 == 2) {
            C22I c22iA07 = AbstractC067307s.A00(context).A07();
            try {
                c22iA07.A01.await();
            } catch (InterruptedException unused) {
            }
            Boolean bool = (Boolean) c22iA07.A00;
            num = (bool == null || !bool.booleanValue()) ? C0RG.A01 : C0RG.A00;
        } else {
            num = C0RG.A0C;
        }
        if (num != C0RG.A0C) {
            if (Build.VERSION.SDK_INT >= 29) {
                AbstractC067307s.A00(context).A0B(COG.A02, "").A04(new C27986DHi(context, num, this, str, zA0V ? 1 : 0));
            } else {
                A00(context, this);
            }
        }
    }

    public final void A05(Context context, String str, String str2, String str3) throws InterruptedException {
        Integer num;
        AbstractC22363AkO.A1U(str, str2, str3, context);
        int iA04 = GoogleApiAvailability.A00.A04(context);
        if (iA04 == 0 || iA04 == 2) {
            C22I c22iA07 = AbstractC067307s.A00(context).A07();
            try {
                c22iA07.A01.await();
            } catch (InterruptedException unused) {
            }
            Boolean bool = (Boolean) c22iA07.A00;
            num = (bool == null || !bool.booleanValue()) ? C0RG.A01 : C0RG.A00;
        } else {
            num = C0RG.A0C;
        }
        if (num != C0RG.A0C) {
            if (Build.VERSION.SDK_INT >= 29) {
                AbstractC067307s.A00(context).A0B(COG.A02, "").A04(new C27987DHj(context, this, num, str, str2, str3));
            } else {
                A01(context, this, num, str, str2, str3, "");
            }
        }
    }
}
