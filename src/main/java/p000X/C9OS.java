package p000X;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.threadview.model.xma.citations.AISearchSource;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.9OS */
/* loaded from: classes5.dex */
public final class C9OS extends C1H4 {
    public static final boolean A0H;
    public static final C4A5 A0I;
    public Drawable A00;
    public Uri A01;
    public Uri A02;
    public EnumC142696ls A03;
    public FbUserSession A04;
    public C1GB A05;
    public MigColorScheme A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public Function0 A0D;
    public Function0 A0E;
    public boolean A0F;
    public boolean A0G;

    static {
        C4A5 c4a5A03 = C1CO.A03();
        A0I = c4a5A03;
        A0H = C18N.A1X(c4a5A03, 72341104829733392L);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C26T A05(InterfaceC881248q interfaceC881248q, C9OS c9os) {
        C56822gc c56822gc;
        C29Y c29y = C29X.A02;
        Drawable drawable = c9os.A00;
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, drawable, 2));
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
        c2h4A0V.A00(c9os.A05);
        c2h4A0V.A00(new C38571IQn(null, EnumC39868IwD.A03, num, 0));
        C41681s6 c41681s6 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA01 = C61692qy.A01(null, C0RG.A1G, new C22403Al3(13, c9os, c2h4A0V2), 2);
        C41681s6 c41681s62 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
        Uri uri = c9os.A02;
        C41681s6 c41681s63 = c2h4A0V3.A00;
        if (uri != null) {
            List listA01 = D1F.A01(uri);
            if (listA01.isEmpty()) {
                c56822gc = null;
            } else {
                int size = A0H ? 3 : listA01.size();
                FbUserSession fbUserSession = c9os.A04;
                ArrayList arrayListA1R = AnonymousClass177.A1R(listA01);
                Iterator it = listA01.iterator();
                while (it.hasNext()) {
                    arrayListA1R.add(((AISearchSource) it.next()).A01);
                }
                c56822gc = new C56822gc(fbUserSession, C61672qw.A00(C61682qx.A00(AbstractC165637oT.A0M(C61682qx.A00(AbstractC165637oT.A0R(C61692qy.A01(null, num, C28u.CENTER, 1), C0RG.A0u, 2, false), C0RG.A0H, 0, Double.doubleToRawLongBits(15.0d)), AbstractC165607oQ.A0s(C0RG.A09, 0, AbstractC165627oS.A0G()), 0, AbstractC165627oS.A0F()), C0RG.A02, 0, C18O.A05(EnumC45451zD.A07)), C0RG.A0C, 0.0f, 1), c9os.A06, new C56812gb(arrayListA1R, null), Float.valueOf(16.0f), null, null, null, size, 0, false, false);
            }
        }
        c2h4A0V3.A00(c56822gc);
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s63);
        C29X c29xA00 = C61682qx.A00(null, C0RG.A0A, 0, AbstractC165627oS.A0H()).A00(C61692qy.A01(null, num, C28u.CENTER, 1));
        String str = c9os.A0C;
        C22532AnB c22532AnB = new C22532AnB(28, c2h4A0V4, c9os);
        C24750yX.A0G(str, 1);
        C9KD c9kd = new C9KD();
        c9kd.A01 = str;
        c9kd.A00 = c29xA00;
        c9kd.A02 = c22532AnB;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V4.A00(c9kd);
        AbstractC165627oS.A1H(C2H5.A0T(c41681s63, c2h4A0V4), c41681s62, c2h4A0V3, c2h4A0V2, c29xA01);
        return AbstractC165607oQ.A0Y(C2H5.A0T(c41681s6, c2h4A0V2), c41681s6AgU, c2h4A0V, c29xA0d);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        boolean z = this.A0G;
        C29X c29xA0S = C29X.A02;
        if (z) {
            c29xA0S = AbstractC165637oT.A0S(C61682qx.A00(null, C0RG.A0B, 0, Double.doubleToRawLongBits(20.0d)), C0RG.A00, C28u.FLEX_END);
        }
        C41681s6 c41681s6 = c479229a.A06;
        C167377sO c167377sO = new C167377sO(C41681s6.A00(c41681s6));
        Uri uri = this.A02;
        Boolean bool = (Boolean) C2J4.A00(c479229a, new C22424AlO(this, 5), new Object[]{uri});
        boolean zBooleanValue = bool.booleanValue();
        C1GB c1gb = this.A05;
        C1GB c1gb2 = (C1GB) C2J4.A00(c479229a, new C22431AlV(4, c479229a, this, zBooleanValue), new Object[]{bool, uri, c1gb});
        float[] fArrA00 = c167377sO.A00(zBooleanValue ? 15 : 7);
        if (c1gb2 != null) {
            return new C169417vu(c1gb2, C61682qx.A00(null, C0RG.A0B, 0, 9221401712017801236L), fArrA00);
        }
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        Integer num = C0RG.A0B;
        c2h4A0V.A00(new C169417vu(c1gb, C61682qx.A00(null, num, 0, 9221401712017801236L), fArrA00));
        C29X c29xA01 = c29xA0S;
        if (this.A0G) {
            c29xA01 = C61692qy.A01(AbstractC165637oT.A0O(null, num, 20.0d, 0), C0RG.A00, C28u.FLEX_END, 1);
        }
        C29X c29xA0P = AbstractC165637oT.A0P(null, C0RG.A00, 0);
        long jA0H = AbstractC165627oS.A0H();
        Integer num2 = C0RG.A0A;
        C29X c29xA00 = c29xA01.A00(C61682qx.A00(c29xA0P, num2, 0, jA0H)).A00(c29xA0S);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        FbUserSession fbUserSession = this.A04;
        MigColorScheme migColorScheme = this.A06;
        Drawable drawable = this.A00;
        String str = this.A0B;
        String str2 = this.A0A;
        String str3 = this.A09;
        EnumC142696ls enumC142696ls = this.A03;
        C22532AnB c22532AnB = new C22532AnB(27, c2h4A0V2, this);
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(migColorScheme, 2);
        C24750yX.A0G(drawable, 3);
        C9M8 c9m8 = new C9M8();
        c9m8.A02 = fbUserSession;
        c9m8.A03 = migColorScheme;
        c9m8.A00 = drawable;
        c9m8.A06 = str;
        c9m8.A05 = str2;
        c9m8.A04 = str3;
        c9m8.A01 = enumC142696ls;
        c9m8.A07 = c22532AnB;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC165627oS.A1H(c9m8, c41681s62, c2h4A0V2, c2h4A0V, c29xA00);
        C29X c29xA002 = c29xA0S.A00(C61672qw.A00(null, C0RG.A01, 1.0f, 1));
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
        C29X c29xA003 = C61672qw.A00(null, C0RG.A0C, 0.0f, 1);
        C41681s6 c41681s63 = c2h4A0V3.A00;
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s63);
        C29X c29xA004 = C61682qx.A00(C61682qx.A00(null, C0RG.A09, 0, Double.doubleToRawLongBits(this.A0F ? 0 : 12)), num2, 0, jA0H);
        String str4 = this.A0C;
        C22532AnB c22532AnB2 = new C22532AnB(28, c2h4A0V4, this);
        C24750yX.A0G(str4, 1);
        C9KD c9kd = new C9KD();
        c9kd.A01 = str4;
        c9kd.A00 = c29xA004;
        c9kd.A02 = c22532AnB2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC165627oS.A1H(c9kd, c41681s63, c2h4A0V4, c2h4A0V3, c29xA003);
        return AbstractC165617oR.A0H(C2H5.A0Y(c41681s62, c2h4A0V3, c29xA002), c41681s6, c2h4A0V);
    }
}
