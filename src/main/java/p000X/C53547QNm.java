package p000X;

import android.content.Context;
import android.graphics.Typeface;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inspiration.model.fonts.InspirationFont;
import com.google.common.collect.ImmutableList;
import java.util.HashMap;

/* renamed from: X.QNm */
/* loaded from: classes10.dex */
public final class C53547QNm {
    public static final InspirationFont A03;
    public Typeface A00;
    public C1Ae A01;
    public C273418w A02;

    static {
        C53758QaR c53758QaR = new C53758QaR();
        c53758QaR.A0F = true;
        c53758QaR.A08 = "ROBOTO";
        c53758QaR.A0C = "default";
        A03 = new InspirationFont(c53758QaR);
    }

    public final Typeface A00(FbUserSession fbUserSession, InspirationFont inspirationFont) {
        boolean zA0V = C24750yX.A0V(fbUserSession, inspirationFont);
        Typeface typeface = this.A00;
        if (inspirationFont.A0F) {
            return typeface;
        }
        Context context = (Context) C273418w.A0D(this.A02);
        C24750yX.A0G(context, zA0V ? 1 : 0);
        NNN nnn = (NNN) C28231Dh.A01(context, 132599);
        String str = inspirationFont.A06;
        C24750yX.A0C(str);
        String str2 = inspirationFont.A0B;
        C24750yX.A0C(str2);
        String str3 = inspirationFont.A07;
        C24750yX.A0C(str3);
        ImmutableList immutableListM411of = ImmutableList.m411of((Object) new C49364Nmo(str, str2, str3));
        C24750yX.A0C(immutableListM411of);
        HashMap mapA04 = nnn.A04(fbUserSession, immutableListM411of);
        return (mapA04 == null || !mapA04.containsKey(str)) ? typeface : (Typeface) mapA04.get(str);
    }
}
