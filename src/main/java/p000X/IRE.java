package p000X;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Build;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IRE extends C1H4 {
    public final JWP A00;
    public final EnumC40079Izt A01;
    public final EnumC40081Izv A02;
    public final EnumC41571rt A03;
    public final HTO A04;
    public final EnumC39822IvT A05;

    public IRE(SY2 sy2, EnumC40079Izt enumC40079Izt, EnumC40081Izv enumC40081Izv, EnumC41571rt enumC41571rt, HTO hto) {
        AbstractC22363AkO.A1U(sy2, enumC40081Izv, enumC40079Izt, enumC41571rt);
        JWP jwp = new JWP();
        jwp.A00 = sy2;
        jwp.A01 = "___NOT_AN_ICON";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        EnumC39822IvT enumC39822IvT = EnumC39822IvT.A07;
        this.A00 = jwp;
        this.A02 = enumC40081Izv;
        this.A01 = enumC40079Izt;
        this.A03 = enumC41571rt;
        this.A05 = enumC39822IvT;
        this.A04 = hto;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Drawable A05(JWP jwp, K4Z k4z, EnumC40079Izt enumC40079Izt, EnumC40081Izv enumC40081Izv, C40280J8a c40280J8a, EnumC39822IvT enumC39822IvT, InterfaceC881248q interfaceC881248q, int i) {
        float fA06;
        float fA062;
        float fA063;
        float fA064;
        float f;
        IF6 if6;
        Context contextA00 = C41681s6.A00(interfaceC881248q.AgU());
        Drawable drawableA03 = C45801zo.A03.A03(C18N.A0F(contextA00), k4z.A01(contextA00, jwp, enumC40079Izt, enumC40081Izv), i);
        if (drawableA03 == null) {
            return null;
        }
        C4A5 c4a5A00 = C41868Jqo.A00();
        int iOrdinal = enumC39822IvT.ordinal();
        if (iOrdinal == 2) {
            MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) c4a5A00;
            fA06 = AbstractC36435HSq.A06(mobileConfigUnsafeContext, 73184224089407592L);
            fA062 = AbstractC36435HSq.A06(mobileConfigUnsafeContext, 73184224093077618L);
            fA063 = AbstractC36435HSq.A06(mobileConfigUnsafeContext, 73184224089276518L);
            fA064 = AbstractC36435HSq.A06(mobileConfigUnsafeContext, 73184224089342055L);
            f = 2.0f;
        } else {
            if (iOrdinal != 5) {
                if6 = new IF6(0.0f, 0.0f, 0.0f, 0.0f, 0.0f);
                if (Build.VERSION.SDK_INT >= 31) {
                    return drawableA03;
                }
                if (if6.A00 <= 0.0f) {
                    return drawableA03;
                }
                int iArgb = Color.argb((int) (if6.A03 * 255.0f), 0, 0, 0);
                float f2 = if6.A04;
                float f3 = if6.A02;
                return new C37898Hzo(drawableA03, Float.valueOf(f2), Float.valueOf(if6.A01), Float.valueOf(f3), c40280J8a, r2.A0E.A01(r5), iArgb);
            }
            MobileConfigUnsafeContext mobileConfigUnsafeContext2 = (MobileConfigUnsafeContext) c4a5A00;
            fA06 = AbstractC36435HSq.A06(mobileConfigUnsafeContext2, 73184224093339764L);
            fA062 = AbstractC36435HSq.A06(mobileConfigUnsafeContext2, 73184224093274227L);
            fA063 = AbstractC36435HSq.A06(mobileConfigUnsafeContext2, 73184224093405301L);
            fA064 = AbstractC36435HSq.A06(mobileConfigUnsafeContext2, 73184224093470838L);
            f = 1.0f;
        }
        if6 = new IF6(f, fA06, fA062, fA064, fA063);
        if (Build.VERSION.SDK_INT >= 31) {
        }
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41797Jnk c41797JnkA0d = AbstractC36438HSt.A0d(c479229a);
        C03G c03gA0x = AbstractC22352AkD.A0x();
        return AbstractC36439HSu.A0S(new RunnableC43082KXe(c41797JnkA0d, this, c479229a, c03gA0x), "FDSIconKComponent", c03gA0x);
    }

    public IRE(SY2 sy2, EnumC40079Izt enumC40079Izt, EnumC40081Izv enumC40081Izv, EnumC41571rt enumC41571rt, HTO hto, EnumC39822IvT enumC39822IvT) {
        AbstractC22361AkM.A0y(1, sy2, enumC41571rt, enumC39822IvT);
        JWP jwp = new JWP();
        jwp.A00 = sy2;
        jwp.A01 = "___NOT_AN_ICON";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = jwp;
        this.A02 = enumC40081Izv;
        this.A01 = enumC40079Izt;
        this.A03 = enumC41571rt;
        this.A05 = enumC39822IvT;
        this.A04 = hto;
    }
}
