package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.BsD, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25201BsD extends C1H4 {
    public static final Map A0G = AnonymousClass001.A0w();
    public final FbUserSession A00;
    public final FgJ A01;
    public final C26956CmK A02;
    public final InterfaceC36392HQr A03;
    public final UBW A04;
    public final UBW A05;
    public final MigColorScheme A06;
    public final CharSequence A07;
    public final Integer A08;
    public final String A09;
    public final List A0A;
    public final boolean A0B;
    public final boolean A0C;
    public final boolean A0D;
    public final boolean A0E;
    public final boolean A0F;

    public C25201BsD(FbUserSession fbUserSession, FgJ fgJ, C26956CmK c26956CmK, InterfaceC36392HQr interfaceC36392HQr, UBW ubw, UBW ubw2, MigColorScheme migColorScheme, CharSequence charSequence, Integer num, String str, List list, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        C24750yX.A0G(str, 5);
        C24750yX.A0G(interfaceC36392HQr, 11);
        this.A00 = fbUserSession;
        this.A06 = migColorScheme;
        this.A0B = z;
        this.A05 = ubw;
        this.A09 = str;
        this.A0A = list;
        this.A0D = z2;
        this.A0F = z3;
        this.A0C = z4;
        this.A04 = ubw2;
        this.A03 = interfaceC36392HQr;
        this.A0E = z5;
        this.A08 = num;
        this.A07 = charSequence;
        this.A01 = fgJ;
        this.A02 = c26956CmK;
        Map map = A0G;
        Integer numA10 = AbstractC93734aB.A10();
        map.put(numA10, numA10);
        C18N.A1N(5, map, 1);
        C18N.A1N(4, map, 2);
        C18N.A1N(6, map, 3);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0173 A[LOOP:1: B:65:0x016d->B:67:0x0173, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01a4  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        UBW ubw;
        C27858DAo c27858DAoA00;
        FgJ fgJ;
        boolean z;
        Iterator it;
        String strA0b;
        int i;
        C27464CvY c27464CvYA0T = AbstractC22361AkM.A0T(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        MigColorScheme migColorScheme = this.A06;
        DBB dbbA00 = c27464CvYA0T.A00(c41681s6, migColorScheme);
        CharSequence charSequence = this.A07;
        if (charSequence != null) {
            dbbA00.A0L(charSequence);
        }
        boolean z2 = this.A0F;
        boolean z3 = this.A0B;
        if (z2) {
            String str = this.A09;
            UBW ubw2 = this.A05;
            String strA08 = AbstractC480029j.A08(c479229a, z3 ? 2132030805 : 2132030803);
            if (z3) {
                str = "";
            }
            C24750yX.A0G(str, 0);
            C24750yX.A0G(ubw2, 0);
            DBB.A03(null, dbbA00, ubw2, str, strA08, 0L, true, z3);
            C26956CmK c26956CmK = this.A02;
            if (c26956CmK != null) {
                C27858DAo c27858DAoA002 = C27858DAo.A00();
                EOC eoc = c26956CmK.A00;
                if (eoc != null) {
                    CharSequence title = eoc.getTitle();
                    C24750yX.A0C(title);
                    c27858DAoA002.A06 = title;
                    EOC eoc2 = c26956CmK.A00;
                    if (eoc2 != null) {
                        c27858DAoA002.A08(eoc2.A01());
                        c27858DAoA002.A07(DRS.A00(c26956CmK, 131), "android.widget.Button");
                        C27858DAo.A01(dbbA00, c27858DAoA002);
                    }
                }
                C24750yX.A0O("ringtonePreference");
                throw C0RU.createAndThrow();
            }
            if (this.A0C) {
                ubw = this.A04;
                c27858DAoA00 = C27858DAo.A00();
                C27858DAo.A03(c27858DAoA00, c479229a, 2132030742);
                c27858DAoA00.A08(AbstractC480029j.A08(c479229a, 2132030741));
            }
            dbbA00.A0B();
            if (z3 && (fgJ = this.A01) != null) {
                FbUserSession fbUserSession = this.A00;
                InterfaceC36392HQr interfaceC36392HQr = this.A03;
                Integer num = this.A08;
                z = this.A0E;
                String strA082 = AbstractC480029j.A08(c479229a, interfaceC36392HQr.ArI());
                C27789D4g c27789D4g = new C27789D4g();
                c27789D4g.A00 = strA082.hashCode();
                c27789D4g.A06 = strA082;
                c27789D4g.A03 = migColorScheme;
                DBB.A08(dbbA00, c27789D4g.A01());
                C27808D5i c27808D5i = new C27808D5i();
                c27808D5i.A03(new C35430Gru(fbUserSession, fgJ, 1));
                c27808D5i.A01 = Integer.valueOf(fgJ.A00);
                it = fgJ.A02.iterator();
                while (it.hasNext()) {
                    Object objA0o = C18N.A0o(it);
                    if (objA0o instanceof C27584Cy3) {
                        C27584Cy3 c27584Cy3 = (C27584Cy3) objA0o;
                        c27808D5i.A06(AbstractC480029j.A08(c479229a, c27584Cy3.A01), Integer.valueOf(c27584Cy3.A00));
                    }
                }
                DBB.A04(c27808D5i, dbbA00);
                if (z) {
                    if (num != null) {
                        Map map = A0G;
                        int i2 = fgJ.A00;
                        if (num != AbstractC93744aC.A0h(map, i2)) {
                            if (i2 == 0) {
                                strA0b = AbstractC10760Rg.A0b(AbstractC480029j.A08(c479229a, 2132034264), AbstractC480029j.A08(c479229a, 2132034265), '\n');
                                dbbA00.A0L(strA0b);
                            }
                            i = 2132034265;
                            strA0b = AbstractC480029j.A08(c479229a, i);
                            dbbA00.A0L(strA0b);
                        } else if (i2 == 0) {
                            i = 2132034264;
                            strA0b = AbstractC480029j.A08(c479229a, i);
                            dbbA00.A0L(strA0b);
                        }
                    }
                    dbbA00.A0B();
                } else {
                    int i3 = fgJ.A00;
                    if (i3 == 0) {
                        i = 2132034437;
                    } else if (i3 == 4) {
                        i = 2132034439;
                    } else if (i3 != 5) {
                        i = 2132034440;
                        if (i3 != 6) {
                            i = 2132034265;
                        }
                    } else {
                        i = 2132034438;
                    }
                    strA0b = AbstractC480029j.A08(c479229a, i);
                    dbbA00.A0L(strA0b);
                    dbbA00.A0B();
                }
            }
            for (C27604CyR c27604CyR : this.A0A) {
                long j = c27604CyR.A01;
                String strA083 = AbstractC480029j.A08(c479229a, c27604CyR.A00);
                boolean z4 = c27604CyR.A05;
                String str2 = c27604CyR.A03;
                C24750yX.A0C(str2);
                UBW ubw3 = c27604CyR.A02;
                C24750yX.A0C(ubw3);
                DBB.A03(null, dbbA00, ubw3, str2, strA083, j, true, z4);
            }
            return dbbA00.A0A();
        }
        boolean z5 = this.A0D;
        String str3 = this.A09;
        ubw = this.A05;
        List list = this.A0A;
        c27858DAoA00 = C27858DAo.A00();
        if (!z5) {
            C27858DAo.A03(c27858DAoA00, c479229a, z3 ? 2132025835 : 2132025837);
            c27858DAoA00.A08(str3);
            c27858DAoA00.A06(ubw);
            C27858DAo.A01(dbbA00, c27858DAoA00);
            dbbA00.A0B();
            if (!list.isEmpty()) {
                dbbA00.A0D(2132034243);
            }
            if (z3) {
                FbUserSession fbUserSession2 = this.A00;
                InterfaceC36392HQr interfaceC36392HQr2 = this.A03;
                Integer num2 = this.A08;
                z = this.A0E;
                String strA0822 = AbstractC480029j.A08(c479229a, interfaceC36392HQr2.ArI());
                C27789D4g c27789D4g2 = new C27789D4g();
                c27789D4g2.A00 = strA0822.hashCode();
                c27789D4g2.A06 = strA0822;
                c27789D4g2.A03 = migColorScheme;
                DBB.A08(dbbA00, c27789D4g2.A01());
                C27808D5i c27808D5i2 = new C27808D5i();
                c27808D5i2.A03(new C35430Gru(fbUserSession2, fgJ, 1));
                c27808D5i2.A01 = Integer.valueOf(fgJ.A00);
                it = fgJ.A02.iterator();
                while (it.hasNext()) {
                }
                DBB.A04(c27808D5i2, dbbA00);
                if (z) {
                }
            }
            while (r5.hasNext()) {
            }
            return dbbA00.A0A();
        }
        C27858DAo.A03(c27858DAoA00, c479229a, z3 ? 2132025834 : 2132025836);
        c27858DAoA00.A04 = z3 ? CJ8.DESTRUCTIVE : CJ8.REGULAR;
        c27858DAoA00.A06(ubw);
        C27858DAo.A01(dbbA00, c27858DAoA00);
        dbbA00.A0B();
        if (z3) {
        }
        while (r5.hasNext()) {
        }
        return dbbA00.A0A();
    }
}
