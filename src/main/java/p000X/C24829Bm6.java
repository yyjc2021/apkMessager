package p000X;

import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.Constants;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bm6, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24829Bm6 extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public D5V A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public List A07;
    public Set A08;
    public Function1 A09;
    public Function1 A0A;
    public Function1 A0B;
    public Function1 A0C;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C03R c03rA0y;
        C26T c26tA0F;
        C27464CvY c27464CvY = (C27464CvY) C2J4.A00(c479229a, C29206Dor.A00, AbstractC22352AkD.A1b(c479229a));
        C45761zk c45761zk = (C45761zk) C2J4.A00(c479229a, C29207Dos.A00, new Object[0]);
        C57162hE c57162hE = (C57162hE) C2J4.A00(c479229a, C29208Dot.A00, new Object[0]);
        C2JI.A00(c479229a, new L8D(42, c57162hE, c479229a, this), AnonymousClass001.A1Z(this.A08.size()));
        CQC cqc = this.A02.A01;
        if (cqc instanceof C25873CHt) {
            C29Y c29y = C29X.A02;
            C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC22355AkG.A0d(C0RG.A01));
            C41681s6 c41681s6 = c479229a.A06;
            return AbstractC165607oQ.A0a(new C24936Bnp(null, EnumC45781zm.A02, this.A01, null), c41681s6, AbstractC165627oS.A0V(c41681s6), c29xA0d);
        }
        if (cqc instanceof C25872CHs) {
            C29Y c29y2 = C29X.A02;
            C29X c29xA0d2 = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(C0RG.A01, 1.0f, 1));
            C41681s6 c41681s62 = c479229a.A06;
            C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s62);
            C41681s6 c41681s63 = c2h4A0V.A00;
            String strA08 = AbstractC480029j.A08(new C479229a(c41681s63), 2132023215);
            int iBCT = this.A01.BCT();
            long jA0A = AbstractC165637oT.A0A(14.0f);
            Typeface typeface = Typeface.DEFAULT;
            long jA04 = AbstractC165617oR.A04();
            C2IM c2imA0Y = AbstractC165637oT.A0Y(c41681s63, strA08, 0, iBCT);
            AbstractC165637oT.A1D(c2h4A0V, c2imA0Y, 0, jA0A);
            AbstractC165647oU.A0r(typeface, c2h4A0V, c2imA0Y, jA04);
            AbstractC165637oT.A1G(c2imA0Y, null, false);
            c2imA0Y.A2T();
            c2imA0Y.A33(null);
            AbstractC165647oU.A17(c2imA0Y, AbstractC165627oS.A07(c2h4A0V, c2imA0Y, jA04), true, false);
            AbstractC165627oS.A1K(c2h4A0V, c2imA0Y);
            return C2H5.A0B(c41681s62, c2h4A0V, c29xA0d2);
        }
        if (!(cqc instanceof C25874CHu)) {
            throw C18N.A16();
        }
        C41681s6 c41681s64 = c479229a.A06;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s64);
        C29Y c29y3 = C29X.A02;
        C29X c29xA0P = AbstractC22362AkN.A0P(null, AbstractC22354AkF.A00(), 0);
        C41681s6 c41681s65 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s65);
        C41681s6 c41681s66 = c2h4A0V3.A00;
        String strA082 = AbstractC480029j.A08(new C479229a(c41681s66), 2132034336);
        int iB7S = this.A01.B7S();
        EnumC45451zD enumC45451zD = EnumC45451zD.A04;
        C29X c29xA0G = AbstractC22362AkN.A0G(null, AbstractC22352AkD.A00(enumC45451zD), 0);
        long jA0A2 = AbstractC165637oT.A0A(14.0f);
        Typeface typeface2 = Typeface.DEFAULT;
        long jA042 = AbstractC165617oR.A04();
        C2IM c2imA0Y2 = AbstractC165637oT.A0Y(c41681s66, strA082, 0, iB7S);
        AbstractC165637oT.A1D(c2h4A0V3, c2imA0Y2, 0, jA0A2);
        AbstractC165647oU.A0r(typeface2, c2h4A0V3, c2imA0Y2, jA042);
        c2imA0Y2.A30(null);
        AbstractC165647oU.A18(c2imA0Y2, false);
        AbstractC165647oU.A17(c2imA0Y2, AbstractC165627oS.A07(c2h4A0V3, c2imA0Y2, jA042), true, false);
        AbstractC165637oT.A14(null, c2h4A0V3, c29xA0G, c2imA0Y2);
        DEV dev = new DEV(this, 0);
        MigColorScheme migColorScheme = this.A01;
        String str = this.A03;
        String strA083 = AbstractC480029j.A08(new C479229a(c41681s66), 2132034335);
        EnumC25925CJx enumC25925CJx = EnumC25925CJx.A04;
        C24750yX.A0G(migColorScheme, 1);
        C24750yX.A0G(str, 3);
        C24828Bm5 c24828Bm5 = new C24828Bm5();
        c24828Bm5.A08 = migColorScheme;
        c24828Bm5.A0A = strA083;
        c24828Bm5.A09 = str;
        c24828Bm5.A0B = true;
        c24828Bm5.A03 = 4;
        c24828Bm5.A02 = 8;
        c24828Bm5.A0C = true;
        c24828Bm5.A01 = SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
        c24828Bm5.A00 = Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET;
        c24828Bm5.A07 = enumC25925CJx;
        c24828Bm5.A04 = dev;
        c24828Bm5.A05 = c57162hE;
        c24828Bm5.A06 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V3.A00(c24828Bm5);
        if (!this.A07.isEmpty()) {
            List list = this.A07;
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            for (Object obj : list) {
                AbstractC22358AkJ.A1W(((CZ0) obj).A01, obj, arrayListA0t, this.A08);
            }
            LinkedHashMap linkedHashMapA0s = AbstractC22352AkD.A0s(AbstractC93764aE.A03(arrayListA0t));
            Iterator it = arrayListA0t.iterator();
            while (it.hasNext()) {
                String str2 = ((CZ0) it.next()).A01;
                linkedHashMapA0s.put(str2, str2);
            }
            C22403Al3 c22403Al3A02 = C22403Al3.A02(this, arrayListA0t, 38);
            boolean zIsEmpty = arrayListA0t.isEmpty();
            C29X c29xA0K = AbstractC22363AkO.A0K(null, enumC45451zD, 0);
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            if (zIsEmpty) {
                c26tA0F = C2H5.A0F(c41681s66, new C2H4(c41681s66, arrayListA0t2), c29xA0K);
            } else {
                C2H4 c2h4 = new C2H4(c41681s66, arrayListA0t2);
                FbUserSession fbUserSession = this.A00;
                MigColorScheme migColorScheme2 = this.A01;
                C18170lm c18170lm = C18170lm.A00;
                C24750yX.A0G(fbUserSession, 1);
                C24750yX.A0G(migColorScheme2, 2);
                C18O.A1N(linkedHashMapA0s, 3, c22403Al3A02);
                C24700Bk1 c24700Bk1 = new C24700Bk1();
                c24700Bk1.A00 = fbUserSession;
                c24700Bk1.A01 = migColorScheme2;
                c24700Bk1.A02 = linkedHashMapA0s;
                c24700Bk1.A03 = c18170lm;
                c24700Bk1.A04 = c22403Al3A02;
                c24700Bk1.A06 = true;
                c24700Bk1.A05 = true;
                c26tA0F = AbstractC22358AkJ.A0S(c24700Bk1, c41681s66, c2h4, c29xA0K);
            }
            c2h4A0V3.A00(c26tA0F);
        }
        AbstractC22354AkF.A1J(c41681s65, c2h4A0V3, c2h4A0V2, c29xA0P);
        MigColorScheme migColorScheme3 = this.A01;
        int iB7P = migColorScheme3.B7P();
        Drawable drawableA0A = c45761zk.A0A(EnumC34131dQ.A6v, iB7P);
        DBB dbbA00 = c27464CvY.A00(c41681s65, migColorScheme3);
        dbbA00.A0D(2132034344);
        Iterator itA0z = AbstractC22356AkH.A0z(new C0MK[]{new C0MK("SHORT", 2132034342, 2132034343), new C0MK("MEDIUM", 2132034340, 2132034341), new C0MK("LONG", 2132034338, 2132034339)});
        while (itA0z.hasNext()) {
            C0MK c0mk = (C0MK) itA0z.next();
            String str3 = (String) c0mk.first;
            int iA01 = AnonymousClass001.A01(c0mk.second);
            int iA012 = AnonymousClass001.A01(c0mk.third);
            boolean zAreEqual = C24750yX.areEqual(this.A06, str3);
            C27858DAo c27858DAoA00 = C27858DAo.A00();
            C27858DAo.A03(c27858DAoA00, new C479229a(c41681s65), iA01);
            c27858DAoA00.A08(AbstractC480029j.A08(new C479229a(c41681s65), iA012));
            c27858DAoA00.A03 = AbstractC26530CfE.A00(this.A01, "", zAreEqual);
            c27858DAoA00.A07(new DRF(str3, this, 0), "android.widget.Button");
            C27858DAo.A01(dbbA00, c27858DAoA00);
        }
        List<CZ9> list2 = this.A02.A02;
        if (!list2.isEmpty()) {
            dbbA00.A0D(2132034337);
            for (CZ9 cz9 : list2) {
                String str4 = this.A05;
                String str5 = cz9.A00;
                boolean zAreEqual2 = C24750yX.areEqual(str4, str5);
                boolean zAreEqual3 = C24750yX.areEqual(str5, "867051314767696");
                C40931JYl c40931JYl = (C40931JYl) JJQ.A00.get(str5);
                if (c40931JYl != null) {
                    EnumC40032Iyw enumC40032Iyw = c40931JYl.A00;
                    C24750yX.A0I(c2h4A0V2, enumC40032Iyw);
                    c03rA0y = C18N.A17(AbstractC42038JuL.A09(c2h4A0V2, enumC40032Iyw, null, null), zAreEqual3 ? 0 : Integer.valueOf(AbstractC42038JuL.A03(c2h4A0V2, c40931JYl.A01, null)));
                } else {
                    c03rA0y = C18O.A0y(drawableA0A, iB7P);
                }
                Drawable drawable = (Drawable) c03rA0y.first;
                int iA04 = AbstractC22356AkH.A04(c03rA0y);
                C27858DAo c27858DAoA002 = C27858DAo.A00();
                String str6 = cz9.A01;
                c27858DAoA002.A09(str6);
                c27858DAoA002.A08(str6);
                C24750yX.A0G(drawable, 0);
                c27858DAoA002.A00 = C158027b5.A00(drawable, "", iA04, 0);
                c27858DAoA002.A03 = AbstractC26530CfE.A00(migColorScheme3, "", zAreEqual2);
                c27858DAoA002.A07(new DRR(cz9, this, 2), "android.widget.Button");
                C27858DAo.A01(dbbA00, c27858DAoA002);
            }
        }
        return AbstractC165617oR.A0H(dbbA00.A0A(), c41681s64, c2h4A0V2);
    }
}
