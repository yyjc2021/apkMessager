package p000X;

import android.text.Layout;
import android.view.inputmethod.InputConnection;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.BxP, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25487BxP extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A02;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A04;
    public C89744Gn A05;
    public C89744Gn A06;
    public C52052Sj A07;
    public C52052Sj A08;
    public C52052Sj A09;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A0A;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.STRING)
    public CharSequence A0B;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.STRING)
    public CharSequence A0C;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0D;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0E;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0F;

    @Comparable(type = 2)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String[] A0G;

    public C25487BxP() {
        super("MigPasscodeInput");
        this.A0D = false;
        this.A0E = true;
        this.A00 = 268435456;
        this.A01 = 0;
        this.A02 = 2;
        this.A0F = false;
        this.A03 = 6;
    }

    public static C24071BZs A05(C41681s6 c41681s6) {
        C25487BxP c25487BxP = new C25487BxP();
        C24071BZs c24071BZs = new C24071BZs(c25487BxP, c41681s6, 0, 0);
        c24071BZs.A03 = AbstractC22356AkH.A1a();
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        c24071BZs.A02 = bitSetA1D;
        c24071BZs.A01 = c25487BxP;
        c24071BZs.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24071BZs;
    }

    public static void A06(C41681s6 c41681s6, C57162hE c57162hE, CharSequence charSequence) {
        C52052Sj eventTrigger = C1GB.getEventTrigger(c41681s6, 83596249, c57162hE);
        if (eventTrigger != null) {
            AbstractC22361AkM.A1F(eventTrigger, charSequence);
        }
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
        } else if (i == 744738225) {
            C41681s6 c41681s6 = c89744Gn.A00.A00;
            int iA01 = AnonymousClass001.A01(c89744Gn.A03[0]);
            InputConnection inputConnection = ((C80A) obj).A01;
            C25569Byj c25569Byj = (C25569Byj) AbstractC165617oR.A0K(c41681s6);
            List list = c25569Byj.A00;
            List list2 = c25569Byj.A02;
            AbstractC22360AkL.A1O(list, list2);
            if (c41681s6.A02 != null) {
                c41681s6.A0S(AbstractC165627oS.A0W(Integer.valueOf(iA01), 0), "updateState:MigPasscodeInput.updatePasswordPlaceholder");
            }
            if (inputConnection != null) {
                C23049Aw4 c23049Aw4 = new C23049Aw4(inputConnection, true);
                c23049Aw4.A01 = c41681s6;
                c23049Aw4.A00 = iA01;
                c23049Aw4.A03 = list2;
                c23049Aw4.A02 = iA01 == 0 ? null : (C57162hE) list.get(iA01 - 1);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c23049Aw4;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0065  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        boolean z;
        C25569Byj c25569Byj = (C25569Byj) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A04;
        MigColorScheme migColorScheme = this.A0A;
        int i = this.A03;
        int i2 = this.A02;
        boolean z2 = this.A0F;
        boolean z3 = this.A0E;
        int i3 = this.A00;
        int i4 = this.A01;
        String[] strArr = this.A0G;
        boolean z4 = this.A0D;
        CharSequence charSequence = this.A0C;
        CharSequence charSequence2 = this.A0B;
        List list = c25569Byj.A00;
        List list2 = c25569Byj.A02;
        List list3 = c25569Byj.A01;
        C24750yX.A0H(fbUserSession, 1, migColorScheme);
        C24750yX.A0G(list, 13);
        AbstractC165617oR.A1X(list2, 14, list3);
        if (z2) {
            if (i2 == 1) {
                i2 = 129;
            } else {
                if (i2 != 2) {
                    throw AnonymousClass001.A0L(AbstractC10760Rg.A0i("Unable to make input type ", " password", i2));
                }
                i2 = 18;
            }
        }
        if (charSequence2 != null) {
            z = charSequence2.length() == 0;
        }
        boolean z5 = !z;
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        C28u c28u = C28u.CENTER;
        c26uA01.A2R(c28u);
        C2GK c2gkA05 = C2GI.A05(c41681s6);
        c2gkA05.A2O(8.0f);
        for (int i5 = 0; i5 < i; i5++) {
            C57162hE c57162hE = (C57162hE) list.get(i5);
            boolean zA1P = AnonymousClass001.A1P(i5, i - 1);
            AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
            anonymousClass273A01.A1Q(AbstractC22357AkI.A0D(C41681s6.A00(c41681s6), 8.0f, migColorScheme.B7V()));
            anonymousClass273A01.A2R(c28u);
            anonymousClass273A01.A0p(48.0f);
            anonymousClass273A01.A0a(56.0f);
            C24060BZh c24060BZhA05 = C25508Bxk.A05(c41681s6);
            c24060BZhA05.A2Q(fbUserSession);
            int i6 = i5 + 1;
            StringBuilder sbA0k = AnonymousClass001.A0k();
            if (charSequence2 != null) {
                AbstractC49542Gf.A08(charSequence2, sbA0k, true);
            }
            AbstractC49542Gf.A08(c41681s6.A0Q(2132024501, AnonymousClass001.A1a(Integer.valueOf(i6), i)), sbA0k, true);
            c24060BZhA05.A01.A0Q = C24750yX.A03(sbA0k);
            c24060BZhA05.A1m(c57162hE);
            c24060BZhA05.A27(AbstractC10760Rg.A0V("passcode_", i5));
            c24060BZhA05.A2R(migColorScheme);
            C25508Bxk c25508Bxk = c24060BZhA05.A01;
            c25508Bxk.A01 = 17;
            c25508Bxk.A04 = i2;
            c25508Bxk.A0X = z3;
            String str = AnonymousClass001.A1U(list3.get(i5)) ? "-" : "";
            C25508Bxk c25508Bxk2 = c24060BZhA05.A01;
            c25508Bxk2.A0S = str;
            c25508Bxk2.A00 = AbstractC22352AkD.A01(c24060BZhA05, 0.0f);
            c24060BZhA05.A0K();
            C29T c29t = C29T.A06;
            C25508Bxk c25508Bxk3 = c24060BZhA05.A01;
            c25508Bxk3.A0L = c29t;
            c25508Bxk3.A02 = zA1P ? i3 : 268435461;
            c25508Bxk3.A03 = i4;
            c25508Bxk3.A0b = strArr;
            c25508Bxk3.A0W = z4;
            C89744Gn c89744GnA0G = c41681s6.A0G(C25487BxP.class, "MigPasscodeInput", AnonymousClass001.A1Z(i5), 744738225);
            C25508Bxk c25508Bxk4 = c24060BZhA05.A01;
            c25508Bxk4.A0C = c89744GnA0G;
            C1GB c1gb = c41681s6.A02;
            c25508Bxk4.A0B = c1gb == null ? null : ((C25487BxP) c1gb).A05;
            c24060BZhA05.A2P(new DEa(c41681s6, list, list2, i5));
            anonymousClass273A01.A2O(c24060BZhA05);
            c2gkA05.A2P(anonymousClass273A01.A00);
        }
        AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A012.A0T();
        anonymousClass273A012.A1p(C2H0.LTR);
        anonymousClass273A012.A2V();
        anonymousClass273A012.A2O(c2gkA05);
        AbstractC165607oQ.A1K(c26uA01, anonymousClass273A012);
        BZX bzxA05 = C25455Bwt.A05(c41681s6);
        bzxA05.A2O(fbUserSession);
        bzxA05.A0e((i * 48) + ((i - 1) * 8));
        bzxA05.A2P(migColorScheme);
        bzxA05.A01.A00 = Layout.Alignment.ALIGN_CENTER;
        bzxA05.A2R(charSequence);
        bzxA05.A2S(z5);
        bzxA05.A2Q(charSequence2);
        bzxA05.A2H(true);
        c26uA01.A2O(bzxA05);
        return c26uA01.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C25569Byj();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v5, types: [boolean] */
    @Override // p000X.AbstractC63432tz
    public Object A0o(C52052Sj c52052Sj, Object obj, Object[] objArr) {
        C41681s6 c41681s6;
        List list;
        int iA1W;
        int length;
        int i = c52052Sj.A02;
        if (i != -1401700402) {
            if (i != 83596249) {
                if (i == 931961422) {
                    c41681s6 = c52052Sj.A00;
                    list = ((C25569Byj) AbstractC165617oR.A0K(c41681s6)).A00;
                    iA1W = AbstractC93744aC.A1W(list);
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        C25508Bxk.A0A(c41681s6, (C57162hE) it.next(), "");
                    }
                }
                return null;
            }
            C41681s6 c41681s62 = c52052Sj.A00;
            CharSequence charSequence = ((AnonymousClass815) obj).A00;
            List list2 = ((C25569Byj) AbstractC165617oR.A0K(c41681s62)).A00;
            C18P.A1I(charSequence, list2);
            String strA0u = AbstractC22356AkH.A0u(charSequence, 0, Math.min(list2.size(), charSequence.length()));
            if (strA0u != null) {
                length = strA0u.length();
                for (int i2 = 0; i2 < length; i2++) {
                    C25508Bxk.A0A(c41681s62, (C57162hE) list2.get(i2), String.valueOf(strA0u.charAt(i2)));
                }
            } else {
                length = 0;
            }
            int iMax = Math.max(length - 1, 0);
            int i3 = length > 0 ? 1 : 0;
            C25508Bxk.A09(c41681s62, (C57162hE) list2.get(iMax), i3, i3);
            return null;
        }
        c41681s6 = c52052Sj.A00;
        list = ((C25569Byj) AbstractC165617oR.A0K(c41681s6)).A00;
        iA1W = AbstractC93744aC.A1W(list);
        AbstractC22357AkI.A1I(c41681s6, list, iA1W);
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public void A0q(C41681s6 c41681s6, C44501xT c44501xT) {
        AbstractC22358AkJ.A1G(c41681s6, this.A08, this, c44501xT);
        AbstractC22358AkJ.A1G(c41681s6, this.A09, this, c44501xT);
        C52052Sj c52052Sj = this.A07;
        if (c52052Sj != null) {
            AbstractC22355AkG.A1I(c41681s6, c52052Sj, this, c44501xT);
        }
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C25569Byj c25569Byj = (C25569Byj) abstractC64162vT;
        int i = this.A03;
        ArrayList arrayListA0u = AnonymousClass001.A0u(i);
        for (int i2 = 0; i2 < i; i2++) {
            arrayListA0u.add(true);
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        for (int i3 = 0; i3 < i; i3++) {
            arrayListA0t.add(AbstractC22352AkD.A0Q());
            arrayListA0t2.add("");
        }
        c25569Byj.A00 = arrayListA0t;
        c25569Byj.A02 = arrayListA0t2;
        c25569Byj.A01 = arrayListA0u;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A0G, this.A0A, Boolean.valueOf(this.A0D), Boolean.valueOf(this.A0E), this.A0B, this.A04, Integer.valueOf(this.A00), this.A0C, Integer.valueOf(this.A01), Integer.valueOf(this.A02), Boolean.valueOf(this.A0F), Integer.valueOf(this.A03)};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
