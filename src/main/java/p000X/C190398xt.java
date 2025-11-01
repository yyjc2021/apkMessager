package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.8xt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C190398xt extends C1H4 {
    public final int A00;
    public final FbUserSession A01;
    public final InterfaceC22180Ah9 A02;
    public final InterfaceC22189AhI A03;
    public final InterfaceC22192AhL A04;
    public final Long A05;
    public final String A06;
    public final List A07;
    public final Map A08;
    public final Map A09;
    public final Function1 A0A;
    public final Function2 A0B;
    public final Function2 A0C;
    public final boolean A0D;
    public final MigColorScheme A0E;
    public final InterfaceC22044Aeg A0F;
    public final InterfaceC22045Aeh A0G;
    public final InterfaceC90084Ig A0H;
    public final C1727985d A0I;
    public final String A0J;
    public final C08Q A0K;
    public final boolean A0L;
    public static final int[] A0N = {0, 10, 20, 40};
    public static final EnumC190538yA A0M = EnumC190538yA.A06;

    public C190398xt(FbUserSession fbUserSession, MigColorScheme migColorScheme, InterfaceC22044Aeg interfaceC22044Aeg, InterfaceC22180Ah9 interfaceC22180Ah9, InterfaceC22045Aeh interfaceC22045Aeh, InterfaceC90084Ig interfaceC90084Ig, InterfaceC22189AhI interfaceC22189AhI, C1727985d c1727985d, InterfaceC22192AhL interfaceC22192AhL, Long l, String str, String str2, List list, Map map, Map map2, Function1 function1, Function2 function2, Function2 function22, C08Q c08q, int i, boolean z, boolean z2) {
        C18P.A1I(fbUserSession, str);
        C18O.A1P(migColorScheme, 6, function2);
        AbstractC165617oR.A1V(function1, 9, interfaceC22044Aeg);
        C24750yX.A0G(map, 13);
        this.A01 = fbUserSession;
        this.A06 = str;
        this.A0J = str2;
        this.A07 = list;
        this.A00 = i;
        this.A0E = migColorScheme;
        this.A0C = function2;
        this.A0L = z;
        this.A0A = function1;
        this.A0H = interfaceC90084Ig;
        this.A0F = interfaceC22044Aeg;
        this.A09 = map;
        this.A03 = interfaceC22189AhI;
        this.A0B = function22;
        this.A0K = c08q;
        this.A02 = interfaceC22180Ah9;
        this.A0G = interfaceC22045Aeh;
        this.A08 = map2;
        this.A0I = c1727985d;
        this.A0D = z2;
        this.A04 = interfaceC22192AhL;
        this.A05 = l;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0113  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        C29X c29xA0V;
        boolean z;
        InterfaceC22189AhI interfaceC22189AhI;
        Photo photo;
        C24750yX.A0G(c479229a, 0);
        C272118f.A01(68538);
        List list = (List) C2J4.A00(c479229a, C190408xu.A00, new Object[0]);
        C2JG c2jgA00 = C2JB.A00(c479229a, C190418xv.A00);
        C2JG c2jgA002 = C2JB.A00(c479229a, C190428xw.A00);
        Number number = (Number) C187728sQ.A00(c479229a, this, new Object[]{this.A09}, 22);
        List list2 = this.A07;
        Object objA0V = AbstractC12100Xa.A0V(list2);
        Object objA00 = c2jgA00.A00();
        InterfaceC22180Ah9 interfaceC22180Ah9 = this.A02;
        C2JI.A00(c479229a, new HU8(5, c2jgA002, c2jgA00, this), new Object[]{interfaceC22180Ah9, objA00, this.A08});
        String str = this.A06;
        C2JI.A00(c479229a, new C187728sQ(this, 21), new Object[]{str, list2});
        Collection collectionValues = ((Map) c2jgA00.A00()).values();
        if (collectionValues == null || !collectionValues.isEmpty()) {
            Iterator it = collectionValues.iterator();
            while (it.hasNext()) {
                if (it.next() == EnumC1728985n.A04) {
                    c29xA0V = null;
                    break;
                }
            }
            C29Y c29y = C29X.A02;
            c29xA0V = AbstractC165637oT.A0V(C0RG.A02, C190558yC.A00, 2);
        } else {
            C29Y c29y2 = C29X.A02;
            c29xA0V = AbstractC165637oT.A0V(C0RG.A02, C190558yC.A00, 2);
        }
        C29X c29x = C29X.A02;
        C29X c29xA00 = c29x.A00(objA0V != null ? AbstractC165637oT.A0V(C0RG.A0D, objA0V, 2) : null);
        C187128rE c187128rEA00 = C187128rE.A00(this, objA0V, 29);
        Integer num = C0RG.A04;
        C61692qy c61692qyA0t = AbstractC165607oQ.A0t(num, c187128rEA00, 2);
        if (c29xA00 == c29x) {
            c29xA00 = null;
        }
        C29X c29xA0d = AbstractC165607oQ.A0d(c29xA00, c61692qyA0t);
        C187118rD c187118rDA00 = C187118rD.A00(this, 30);
        Integer num2 = C0RG.A1G;
        C29X c29xA002 = C61692qy.A01(c29xA0d, num2, c187118rDA00, 2).A00(c29xA0V);
        C41681s6 c41681s6 = c479229a.A06;
        C26T c26tA0Y = null;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A01;
        MigColorScheme migColorScheme = this.A0E;
        C41681s6 c41681s62 = c2h4A0V.A00;
        Context contextA00 = C41681s6.A00(c41681s62);
        C272118f.A01(68538);
        int iMin = Math.min(list2.size(), C1514072p.A00(fbUserSession));
        ArrayList arrayListA0u = AnonymousClass001.A0u(iMin);
        for (int i = 0; i < iMin; i++) {
            String strA0P = AbstractC10760Rg.A0P(str, '_', i);
            Photo photo2 = (Photo) list2.get(i);
            C1282862g c1282862gB59 = null;
            String str2 = photo2 != null ? photo2.A0H : null;
            if (i != 0 || (photo = (Photo) list2.get(i)) == null) {
                z = false;
            } else {
                z = true;
                if (!photo.A0L) {
                }
            }
            int i2 = this.A00;
            List list3 = (List) list.get(Math.min(i, list.size() - 1));
            Object obj = list2.get(i);
            Map map = obj != null ? (Map) this.A0A.invoke(obj) : null;
            Photo photo3 = (Photo) list2.get(i);
            if (photo3 != null && (interfaceC22189AhI = this.A03) != null) {
                c1282862gB59 = interfaceC22189AhI.B59(contextA00, photo3);
            }
            arrayListA0u.add(new C190438xx(null, null, null, (Photo) list2.get(i), c1282862gB59, null, EnumC190568yD.A02, C28u.CENTER, EnumC49622Gn.SPACE_BETWEEN, Boolean.valueOf(z), null, null, Integer.valueOf(i2), strA0P, str2, null, null, "", null, "", C17700kr.A00, list3, map, 15.0f, 3, 0, false, false, false));
        }
        BTI bti = new BTI(A0M, arrayListA0u);
        String str3 = this.A0J;
        InterfaceC90084Ig interfaceC90084Ig = this.A0H;
        InterfaceC22044Aeg interfaceC22044Aeg = this.A0F;
        c2h4A0V.A00(new C8y0(fbUserSession, bti, migColorScheme, interfaceC22044Aeg, interfaceC22180Ah9, this.A0G, interfaceC90084Ig, C18N.A1X(AbstractC93734aB.A0o(fbUserSession, 0), 72339421203465510L) ? this.A03 : null, this.A0I, this.A04, this.A05, str, str3, C190578yE.A00, this.A0K, true, this.A0L));
        AnonymousClass271 anonymousClass271A0J = null;
        if (number != null) {
            C29X c29xA003 = C61672qw.A00(C61672qw.A00(C61692qy.A01(null, C0RG.A0Y, C2GD.ABSOLUTE, 1), C0RG.A0u, 50.0f, 1), C0RG.A15, 50.0f, 1);
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
            long jDoubleToRawLongBits = Double.doubleToRawLongBits(-26.0d);
            C29X c29xA004 = C61682qx.A00(C61682qx.A00(null, C0RG.A0C, 1, jDoubleToRawLongBits), C0RG.A0N, 1, jDoubleToRawLongBits);
            C2GO c2goA00 = C2GL.A00(c2h4A0V2.A00);
            c2goA00.A2P(new AnonymousClass867(number.floatValue()));
            AbstractC49322Fi.A00(c2goA00, c29xA004);
            anonymousClass271A0J = AbstractC165617oR.A0J(c2goA00.A2N(), c41681s6, c2h4A0V2, c29xA003);
        }
        c2h4A0V.A00(anonymousClass271A0J);
        Map map2 = (Map) c2jgA00.A00();
        Object objA002 = c2jgA002.A00();
        Collection collectionValues2 = map2.values();
        if (collectionValues2 == null || !collectionValues2.isEmpty()) {
            Iterator it2 = collectionValues2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                if (it2.next() == EnumC1728985n.A04) {
                    C64X c64x = new C64X(-12303292);
                    c64x.CxJ(true);
                    c64x.setAlpha(100);
                    long jA05 = AbstractC480029j.A05(c2h4A0V, C01882._name_removed__res_0x7f190043);
                    Integer num3 = C0RG.A00;
                    C29X c29xA005 = C61682qx.A00(null, num3, 0, jA05);
                    long jA052 = AbstractC480029j.A05(c2h4A0V, C01882._name_removed__res_0x7f190043);
                    Integer num4 = C0RG.A0C;
                    C29X c29xA01 = C61692qy.A01(AbstractC165637oT.A0N(c29xA005, AbstractC165607oQ.A0s(num4, 0, jA052), num3, c64x, 2), num2, C187118rD.A00(this, 29), 2);
                    C29X c29xA012 = C61692qy.A01(AbstractC165647oU.A0Q(null, C0RG.A01, num3, 100.0f, 0), num, C187128rE.A00(this, objA002, 28), 2);
                    C2GD c2gd = C2GD.ABSOLUTE;
                    Integer num5 = C0RG.A0Y;
                    C29X c29xA013 = C61692qy.A01(c29xA012, num5, c2gd, 1);
                    C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
                    C29X c29xA006 = C61672qw.A00(C61672qw.A00(C61692qy.A01(null, num5, c2gd, 1), C0RG.A0u, 50.0f, 1), C0RG.A15, 50.0f, 1);
                    C41681s6 c41681s63 = c2h4A0V3.A00;
                    C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s63);
                    long jDoubleToRawLongBits2 = Double.doubleToRawLongBits(-26.0d);
                    C29X c29xA007 = c29xA01.A00(C61682qx.A00(C61682qx.A00(null, num4, 1, jDoubleToRawLongBits2), C0RG.A0N, 1, jDoubleToRawLongBits2));
                    C2GO c2goA002 = C2GL.A00(c2h4A0V4.A00);
                    c2goA002.A2P(new C78673l8(null, EnumC78663l7.A18, num4, C0RG.A0T));
                    AbstractC49322Fi.A00(c2goA002, c29xA007);
                    c2h4A0V4.A00(c2goA002.A2N());
                    c26tA0Y = AbstractC165607oQ.A0Y(C2H5.A0a(c41681s63, c2h4A0V4, c29xA006), c41681s62, c2h4A0V3, c29xA013);
                    break;
                }
            }
        }
        return AbstractC165617oR.A0J(c26tA0Y, c41681s6, c2h4A0V, c29xA002);
    }
}
