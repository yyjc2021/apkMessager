package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.messengerprefs.RingtoneInfo;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class Ex9 extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C33808Fw4 A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public RingtoneInfo A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A03;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A05;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A06;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A07;

    public Ex9() {
        super("RingtonePreferenceLayout");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        MigColorScheme migColorScheme = this.A03;
        C33808Fw4 c33808Fw4 = this.A01;
        ImmutableList immutableList = this.A04;
        String str = this.A05;
        boolean z = this.A06;
        boolean z2 = this.A07;
        RingtoneInfo ringtoneInfo = this.A02;
        AbstractC93754aD.A1K(c41681s6, migColorScheme);
        C24750yX.A0G(c33808Fw4, 3);
        C27464CvY c27464CvYA0T = AbstractC22361AkM.A0T(immutableList, 4);
        C27808D5i c27808D5i = new C27808D5i();
        C35431Grv.A00(c27808D5i, c33808Fw4, 5);
        Object obj = null;
        String str2 = str;
        if (z2) {
            str2 = null;
        }
        c27808D5i.A01 = str2;
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            RingtoneInfo ringtoneInfo2 = (RingtoneInfo) c4ggA0e.next();
            String str3 = ringtoneInfo2.A01;
            if (str3 != null && str3.length() != 0) {
                String strA0P = ringtoneInfo2.A00;
                if (strA0P == null || strA0P.length() == 0) {
                    strA0P = c41681s6.A0P(2132030807);
                }
                C24750yX.A0F(strA0P);
                c27808D5i.A06(strA0P, str3);
            }
        }
        DBB dbbA00 = c27464CvYA0T.A00(c41681s6, migColorScheme);
        if (z) {
            if (ringtoneInfo != null) {
                C27808D5i c27808D5i2 = new C27808D5i();
                C35431Grv.A00(c27808D5i2, c33808Fw4, 3);
                String str4 = null;
                if (z2) {
                    str4 = str;
                }
                c27808D5i2.A01 = str4;
                String strA0u = AbstractC165617oR.A0u(c41681s6, ringtoneInfo.A00, 2132030853);
                String str5 = ringtoneInfo.A01;
                C24750yX.A0C(str5);
                c27808D5i2.A06(strA0u, str5);
                DBB.A04(c27808D5i2, dbbA00);
            }
            C27808D5i c27808D5i3 = new C27808D5i();
            C35431Grv.A00(c27808D5i3, c33808Fw4, 4);
            if (str != null && str.length() == 0) {
                obj = "No Sound";
            }
            c27808D5i3.A01 = obj;
            c27808D5i3.A06(c41681s6.A0P(2132030823), "No Sound");
            DBB.A04(c27808D5i3, dbbA00);
        }
        DBB.A04(c27808D5i, dbbA00);
        return dbbA00.A0A();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A03, this.A00, Boolean.valueOf(this.A06), Boolean.valueOf(this.A07), this.A01, this.A04, this.A05};
    }
}
