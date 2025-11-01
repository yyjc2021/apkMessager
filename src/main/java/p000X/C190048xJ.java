package p000X;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import java.util.List;

/* renamed from: X.8xJ */
/* loaded from: classes5.dex */
public final class C190048xJ {
    public static final List A0A;
    public static final List A0B;
    public static final List A0C;
    public static final List A0D;
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C0K4 A08;
    public final Context A09;

    static {
        EnumC190128xR enumC190128xR = EnumC190128xR.A05;
        EnumC190128xR enumC190128xR2 = EnumC190128xR.A02;
        A0D = AbstractC16250gj.A1H(enumC190128xR, enumC190128xR2);
        EnumC190128xR enumC190128xR3 = EnumC190128xR.A03;
        A0A = AbstractC16250gj.A1H(enumC190128xR3, EnumC190128xR.A04, enumC190128xR2);
        A0B = AbstractC16250gj.A1H(enumC190128xR3, enumC190128xR2);
        A0C = AbstractC16250gj.A1H(enumC190128xR3, enumC190128xR, enumC190128xR2);
    }

    public C190048xJ(FbUserSession fbUserSession, Context context) {
        C18P.A1I(fbUserSession, context);
        this.A00 = fbUserSession;
        this.A09 = context;
        this.A04 = AbstractC165607oQ.A0O();
        this.A05 = C273518x.A00(49204);
        this.A06 = AbstractC165607oQ.A0M();
        this.A02 = AbstractC29061Hl.A00(context, fbUserSession, 67464);
        this.A07 = AbstractC29061Hl.A00(context, fbUserSession, 66479);
        this.A03 = AbstractC29061Hl.A00(context, fbUserSession, 65713);
        this.A01 = AbstractC165607oQ.A0R(context, fbUserSession);
        this.A08 = C187138rF.A00(C0RG.A0C, this, 43);
    }

    public static final PendingIntent A00(Context context, C190048xJ c190048xJ, String str) {
        String strA01 = ((C104894vt) C273418w.A0D(c190048xJ.A05)).A01(str);
        C24750yX.A0C(strA01);
        Intent intentA08 = AnonymousClass001.A08(strA01);
        C072409y c072409y = new C072409y();
        c072409y.A0D(intentA08, context.getClassLoader());
        c072409y.A0A();
        c072409y.A08 = new C83953vD(C273418w.A06(c190048xJ.A04), "SecurePendingIntent");
        return c072409y.A02(context, 1348, 134217728);
    }
}
