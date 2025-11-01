package p000X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BwD, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25413BwD extends AbstractC63432tz {
    public static final CallerContext A05 = CallerContext.A0B("SavedReplyImageHolderComponentSpec");

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Uri A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public View.OnClickListener A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public View.OnClickListener A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A04;

    public C25413BwD() {
        super("SavedReplyImageHolderComponent");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        View view;
        View.OnClickListener onClickListener;
        int i = c89744Gn.A01;
        if (i == -1827687810) {
            C4AQ c4aq = c89744Gn.A00.A01;
            view = ((C4b5) obj).A00;
            onClickListener = ((C25413BwD) c4aq).A02;
        } else {
            if (i != -1538312323) {
                if (i == -1048037474) {
                    C1GB.A04(c89744Gn, obj);
                }
                return null;
            }
            C4AQ c4aq2 = c89744Gn.A00.A01;
            view = ((C4b5) obj).A00;
            onClickListener = ((C25413BwD) c4aq2).A01;
        }
        C18P.A1I(onClickListener, view);
        onClickListener.onClick(view);
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A03;
        Uri uri = this.A00;
        MigColorScheme migColorScheme = this.A04;
        C24750yX.A0G(c41681s6, 0);
        C18P.A1J(fbUserSession, migColorScheme);
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
        if (uri == null) {
            C2GG c2ggA05 = C2GF.A05(c41681s6);
            AbstractC165617oR.A16(c2ggA05, EnumC34131dQ.A5e, c45761zkA0O);
            AbstractC22354AkF.A1D(c2ggA05, migColorScheme);
            AbstractC165617oR.A1G(c2ggA05, EnumC45451zD.A07);
            c26uA012.A2O(c2ggA05);
            C2HE c2heA0o = AbstractC165607oQ.A0o(c41681s6, false);
            c2heA0o.A2h(2132032574);
            c2heA0o.A2p(migColorScheme);
            c2heA0o.A2c();
            c2heA0o.A2V();
            AbstractC165607oQ.A1L(c26uA012, c2heA0o);
            c26uA012.A1Q(AbstractC22357AkI.A0D(C41681s6.A00(c41681s6), AbstractC165607oQ.A00(), migColorScheme.Aoq()));
            c26uA012.A2U();
            c26uA012.A2V();
            AbstractC22354AkF.A1H(c26uA012, c41681s6, C25413BwD.class, "SavedReplyImageHolderComponent", -1538312323);
            c26uA012.A0K();
        } else {
            C53E c53eA06 = C53C.A06(c41681s6);
            C53G c53gA0P = AbstractC165627oS.A0P();
            c53gA0P.A0J = true;
            Context contextA00 = C41681s6.A00(c41681s6);
            EnumC45451zD enumC45451zD = EnumC45451zD.A05;
            AbstractC22358AkJ.A19(c53eA06, c53gA0P, C53U.A00(C0CS.A00(contextA00, AbstractC165607oQ.A02(enumC45451zD))));
            c53eA06.A2P(uri);
            c53eA06.A2T(A05);
            c26uA012.A2P(AbstractC165617oR.A0E(c53eA06));
            C2GG c2ggA052 = C2GF.A05(c41681s6);
            c2ggA052.A17(2132021526);
            c2ggA052.A2S(c45761zkA0O.A01());
            c2ggA052.A2P(migColorScheme.AYk());
            c2ggA052.A1Q(AbstractC50172Iv.A05(C0CS.A00(contextA00, 6.0f), 1442840576));
            c2ggA052.A0R();
            AnonymousClass277 anonymousClass277 = AnonymousClass277.RIGHT;
            EnumC45451zD enumC45451zD2 = EnumC45451zD.A04;
            AbstractC22355AkG.A1G(c2ggA052, enumC45451zD2, anonymousClass277);
            c2ggA052.A13(AbstractC165607oQ.A02(enumC45451zD2));
            AbstractC22355AkG.A1F(c2ggA052, enumC45451zD);
            AbstractC22354AkF.A1H(c2ggA052, c41681s6, C25413BwD.class, "SavedReplyImageHolderComponent", -1827687810);
            c2ggA052.A0p(33.0f);
            c2ggA052.A0a(33.0f);
            c26uA012.A2P(AbstractC165617oR.A0C(c2ggA052));
        }
        AbstractC22352AkD.A1G(c26uA012, c26uA01);
        c26uA01.A0a(180.0f);
        return c26uA01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, this.A04, this.A03, this.A02, this.A00};
    }
}
