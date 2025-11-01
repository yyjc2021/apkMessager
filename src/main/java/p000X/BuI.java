package p000X;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01925;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class BuI extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public View.OnClickListener A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public View.OnClickListener A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public CVA A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC36401HRb A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public User A06;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A07;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A08;

    public BuI() {
        super("RestrictNuxComponent");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) throws Resources.NotFoundException {
        CAV cav;
        ImmutableList.Builder builder;
        BSR bsr;
        String string;
        HT1 ht1;
        int i;
        MigColorScheme migColorScheme = this.A04;
        CVA cva = this.A03;
        boolean z = this.A07;
        View.OnClickListener onClickListener = this.A01;
        View.OnClickListener onClickListener2 = this.A00;
        boolean z2 = this.A08;
        InterfaceC36401HRb interfaceC36401HRb = this.A05;
        FbUserSession fbUserSession = this.A02;
        User user = this.A06;
        C24750yX.A0G(c41681s6, 0);
        AbstractC165637oT.A11(1, migColorScheme, cva, onClickListener);
        AbstractC22361AkM.A0z(5, onClickListener2, interfaceC36401HRb, fbUserSession);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        AbstractC22353AkE.A1G(c26uA01, migColorScheme);
        if (z2) {
            C93934aX c93934aXA0f = AbstractC22360AkL.A0f(c41681s6, migColorScheme, false);
            c93934aXA0f.A2V(interfaceC36401HRb);
            AbstractC22355AkG.A1E(c26uA01, c93934aXA0f);
        }
        C273418w c273418w = cva.A04;
        String strA0l = user != null ? AbstractC93744aC.A0l((HT1) C273418w.A0D(c273418w), user.A0a.A03(), 2132029462) : ((HT1) C273418w.A0D(c273418w)).getString(2132029436);
        C24750yX.A0C(strA0l);
        if (user != null) {
            InterfaceC78183kB interfaceC78183kBA0Q = ((C36571hz) AbstractC93754aD.A0m(cva.A00, fbUserSession, 16670)).A0Q(user);
            C24750yX.A0C(interfaceC78183kBA0Q);
            CAU cau = new CAU();
            cau.A00 = interfaceC78183kBA0Q;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            cav = cau;
        } else {
            MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(cva.A01);
            C33291be c33291beA0Z = AbstractC22352AkD.A0Z();
            AbstractC22353AkE.A1O(c33291beA0Z, C01925.restrict_nux);
            cav = new CAV(AbstractC22362AkN.A03(c33291beA0Z, migColorSchemeA0o, C01925.restrict_nux_dark), "messenger_restrict_nux", "RestrictNuxComponentSpec error");
        }
        if (user != null) {
            builder = ImmutableList.builder();
            C273418w.A0G(cva.A05);
            C1BN.A0A();
            boolean zA1X = C18N.A1X(C1CO.A03(), 72343806363838666L);
            EnumC34131dQ enumC34131dQ = EnumC34131dQ.A6m;
            HT1 ht12 = (HT1) C273418w.A0D(cva.A04);
            if (zA1X) {
                string = ht12.getString(2132029441);
                ht1 = (HT1) C273418w.A0D(cva.A04);
                i = 2132029440;
            } else {
                string = ht12.getString(2132029445);
                ht1 = (HT1) C273418w.A0D(cva.A04);
                i = 2132029443;
            }
            String string2 = ht1.getString(i);
            C29V c29v = C29V.A09;
            C29T c29t = C29T.A0D;
            builder.add((Object) new BSR(enumC34131dQ, c29v, c29t, string, string2, null));
            if (!AbstractC93754aD.A1Y(cva.A03)) {
                String string3 = ((HT1) C273418w.A0D(cva.A04)).getString(zA1X ? 2132029425 : 2132029424);
                C24750yX.A0F(string3);
                builder.add((Object) new BSR(EnumC34131dQ.A04, c29v, c29t, ((HT1) C273418w.A0D(cva.A04)).getString(2132029426), string3, null));
            }
            String string4 = ((HT1) C273418w.A0D(cva.A04)).getString(zA1X ? 2132029460 : 2132029459);
            C24750yX.A0F(string4);
            bsr = new BSR(EnumC34131dQ.A7m, c29v, c29t, ((HT1) C273418w.A0D(cva.A04)).getString(2132029461), string4, null);
        } else {
            Context contextA00 = C41681s6.A00(c41681s6);
            builder = ImmutableList.builder();
            C273418w.A0G(cva.A05);
            C1BN.A0A();
            String string5 = ((HT1) C273418w.A0D(cva.A04)).getString(C18N.A1X(C1CO.A03(), 72343806363838666L) ? 2132029444 : 2132029443);
            C24750yX.A0F(string5);
            EnumC34131dQ enumC34131dQ2 = EnumC34131dQ.A6m;
            String string6 = ((HT1) C273418w.A0D(cva.A04)).getString(2132029454);
            C29V c29v2 = C29V.A09;
            C29T c29t2 = C29T.A0D;
            builder.add((Object) new BSR(enumC34131dQ2, c29v2, c29t2, string6, string5, null));
            if (!AbstractC93754aD.A1Y(cva.A03)) {
                builder.add((Object) new BSR(EnumC34131dQ.A04, c29v2, c29t2, ((HT1) C273418w.A0D(cva.A04)).getString(2132029426), ((HT1) C273418w.A0D(cva.A04)).getString(2132029434), null));
            }
            EnumC34131dQ enumC34131dQ3 = EnumC34131dQ.A7m;
            String string7 = ((HT1) C273418w.A0D(cva.A04)).getString(2132029461);
            String strA0k = AbstractC93744aC.A0k((HT1) C273418w.A0D(cva.A04), 2132029438);
            String strA0k2 = AbstractC93744aC.A0k((HT1) C273418w.A0D(cva.A04), 2132029439);
            AbstractC30254EFd abstractC30254EFdA0h = AbstractC22352AkD.A0h(contextA00, onClickListener, AbstractC165627oS.A0o(cva.A01), (EFW) C273418w.A0D(cva.A02));
            C0DK c0dkA0D = AbstractC22361AkM.A0D(contextA00, strA0k);
            if (z) {
                c0dkA0D.A06(abstractC30254EFdA0h, "%1$s", strA0k2, 33);
            } else {
                c0dkA0D.A07("%1$s", strA0k2);
            }
            bsr = new BSR(enumC34131dQ3, c29v2, c29t2, string7, c0dkA0D.A00(), null);
        }
        ImmutableList immutableListA0r = AbstractC22358AkJ.A0r(builder, bsr);
        HT1 ht13 = (HT1) C273418w.A0D(cva.A04);
        String strA0l2 = user != null ? AbstractC93744aC.A0l(ht13, user.A0a.A03(), 2132029451) : ht13.getString(R.string.ok);
        C24750yX.A0C(strA0l2);
        return AbstractC165607oQ.A0X(c26uA01, new C25014Bp5(null, CJ9.A02, new BW5(new BT7(onClickListener2, null, strA0l2, null), cav, null, null, strA0l, immutableListA0r, true, true), null, migColorScheme, false));
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A04, this.A00, this.A03, this.A02, Boolean.valueOf(this.A07), this.A05, this.A01, Boolean.valueOf(this.A08), this.A06};
    }
}
