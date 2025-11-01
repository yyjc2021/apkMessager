package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.user.model.UserKey;
import java.util.BitSet;

/* renamed from: X.9P8, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9P8 extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public View.OnClickListener A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C200199dW A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C200199dW A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public UserKey A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public CharSequence A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public CharSequence A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public CharSequence A08;

    public C9P8() {
        super("WarningOnReportedThreadDialog");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == -869564779) {
            View.OnClickListener onClickListener = (View.OnClickListener) c89744Gn.A03[0];
            View view = ((C4b5) obj).A00;
            C24750yX.A0G(onClickListener, 1);
            onClickListener.onClick(view);
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C64792wc c64792wc;
        C1GB c1gbA2N;
        FbUserSession fbUserSession = this.A01;
        MigColorScheme migColorScheme = this.A04;
        CharSequence charSequence = this.A07;
        CharSequence charSequence2 = this.A08;
        CharSequence charSequence3 = this.A06;
        View.OnClickListener onClickListener = this.A00;
        C200199dW c200199dW = this.A02;
        C200199dW c200199dW2 = this.A03;
        UserKey userKey = this.A05;
        C24750yX.A0G(c41681s6, 0);
        AbstractC93764aE.A0j(1, fbUserSession, migColorScheme, charSequence);
        AbstractC93764aE.A14(charSequence3, onClickListener, c200199dW);
        C6G4 c6g4A05 = C6G3.A05(c41681s6);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A2U();
        c26uA01.A2L(charSequence2);
        C195349Jh c195349JhA05 = C196989Pr.A05(c41681s6);
        c195349JhA05.A0H();
        c195349JhA05.A2P(migColorScheme);
        c195349JhA05.A17(2132035396);
        c195349JhA05.A1a(c41681s6.A0G(C9P8.class, "WarningOnReportedThreadDialog", new Object[]{onClickListener}, -869564779));
        C196989Pr c196989PrA2N = c195349JhA05.A2N();
        C24750yX.A0C(c196989PrA2N);
        c26uA01.A2P(c196989PrA2N);
        if (userKey == null) {
            c64792wc = null;
        } else {
            EnumC53342Zk enumC53342Zk = EnumC53342Zk.A0I;
            c64792wc = new C64792wc(fbUserSession, null, AbstractC53282Ze.A0A, null, enumC53342Zk, EnumC53342Zk.A0G, EnumC53392Zp.A04, migColorScheme, userKey, null, 0);
        }
        c26uA01.A2P(c64792wc);
        C2HE c2heA05 = C2H9.A05(c41681s6, 0);
        c2heA05.A2s(false);
        c2heA05.A2p(migColorScheme);
        EnumC45451zD enumC45451zD = EnumC45451zD.A04;
        AbstractC93744aC.A1E(c2heA05, enumC45451zD);
        EnumC45451zD enumC45451zD2 = EnumC45451zD.A05;
        AbstractC165617oR.A1G(c2heA05, enumC45451zD2);
        c2heA05.A2q(charSequence);
        c2heA05.A2U();
        c2heA05.A2Y();
        AbstractC165607oQ.A1L(c26uA01, c2heA05);
        C2HE c2heA052 = C2H9.A05(c41681s6, 0);
        c2heA052.A2s(false);
        c2heA052.A2Q();
        c2heA052.A2p(migColorScheme);
        AbstractC165617oR.A1G(c2heA052, EnumC45451zD.A06);
        c2heA052.A1G(R.dimen._name_removed__res_0x7f070068);
        c2heA052.A2q(charSequence3);
        c2heA052.A2V();
        c2heA052.A2c();
        AbstractC165607oQ.A1L(c26uA01, c2heA052);
        BZB bzbA05 = C25459Bwx.A05(c41681s6);
        C25459Bwx c25459Bwx = bzbA05.A01;
        c25459Bwx.A03 = fbUserSession;
        BitSet bitSet = bzbA05.A02;
        bitSet.set(1);
        c25459Bwx.A0A = migColorScheme;
        bitSet.set(0);
        c25459Bwx.A0B = c200199dW.A02;
        bitSet.set(4);
        bzbA05.A2L(c200199dW.A01);
        EnumC44601xd enumC44601xd = EnumC44601xd.A09;
        C25459Bwx c25459Bwx2 = bzbA05.A01;
        c25459Bwx2.A07 = enumC44601xd;
        BitSet bitSet2 = bzbA05.A02;
        bitSet2.set(2);
        c25459Bwx2.A08 = EnumC84673wg.A08;
        bitSet2.set(3);
        c25459Bwx2.A02 = c200199dW.A00;
        if (c200199dW2 != null) {
            C2GK c2gkA05 = C2GI.A05(c41681s6);
            bzbA05.A0K();
            bzbA05.A0X(0.0f);
            c2gkA05.A2P(bzbA05.A2N());
            C22765ArH c22765ArHA05 = C22766ArI.A05(c41681s6);
            c22765ArHA05.A2R(migColorScheme);
            c22765ArHA05.A0K();
            c22765ArHA05.A0X(0.0f);
            c22765ArHA05.A2T(c200199dW2.A02);
            c22765ArHA05.A2L(c200199dW2.A01);
            c22765ArHA05.A2Q(c200199dW2.A00);
            c2gkA05.A2P(c22765ArHA05.A2N());
            c2gkA05.A2O(AbstractC165607oQ.A02(enumC45451zD2));
            c2gkA05.A0T();
            c2gkA05.A0D();
            c1gbA2N = c2gkA05.A01;
        } else {
            bzbA05.A0T();
            c1gbA2N = bzbA05.A2N();
        }
        C24750yX.A0F(c1gbA2N);
        c26uA01.A2P(c1gbA2N);
        c26uA01.A0z(AbstractC165607oQ.A02(EnumC45451zD.A03));
        c6g4A05.A01.A0A = c26uA01.A2N();
        c6g4A05.A02.set(0);
        c6g4A05.A2W(migColorScheme.AeB());
        c6g4A05.A2S(18.0f);
        c6g4A05.A2U(0.0f);
        c6g4A05.A0z(AbstractC165607oQ.A02(enumC45451zD));
        c6g4A05.A2i(true);
        c6g4A05.A0T();
        return c6g4A05.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A04, this.A01, this.A02, this.A03, this.A06, this.A07, this.A08, this.A05};
    }
}
