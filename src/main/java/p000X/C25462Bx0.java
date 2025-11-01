package p000X;

import android.net.Uri;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bx0, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25462Bx0 extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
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
    public static final CallerContext A06 = CallerContext.A0B("PartialNuxConfirmPictureComponentSpec");
    public static final Uri A05 = Uri.EMPTY;

    public C25462Bx0() {
        super("PartialNuxConfirmPictureComponent");
        this.A00 = A05;
    }

    public static C24006BXf A05(C41681s6 c41681s6) {
        C25462Bx0 c25462Bx0 = new C25462Bx0();
        C24006BXf c24006BXf = new C24006BXf(c25462Bx0, c41681s6, 0, 0);
        c24006BXf.A03 = new String[]{"colorScheme", "fbUserSession", "onRetakeClickListener", "onUsePhotoClickListener"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(4);
        c24006BXf.A02 = bitSetA1D;
        c24006BXf.A01 = c25462Bx0;
        c24006BXf.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24006BXf;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        View view;
        View.OnClickListener onClickListener;
        int i = c89744Gn.A01;
        if (i != -1090834498) {
            if (i == -1048037474) {
                C1GB.A04(c89744Gn, obj);
                return null;
            }
            if (i == 590029071) {
                C4AQ c4aq = c89744Gn.A00.A01;
                view = ((C4b5) obj).A00;
                onClickListener = ((C25462Bx0) c4aq).A01;
            }
            return null;
        }
        C4AQ c4aq2 = c89744Gn.A00.A01;
        view = ((C4b5) obj).A00;
        onClickListener = ((C25462Bx0) c4aq2).A02;
        onClickListener.onClick(view);
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C53C c53cA0G;
        MigColorScheme migColorScheme = this.A04;
        Uri uri = this.A00;
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
        EnumC45451zD enumC45451zD = EnumC45451zD.A06;
        c26uA012.A0g(AbstractC165607oQ.A02(enumC45451zD));
        c26uA012.A0Y(1.0f);
        c26uA01.A2O(c26uA012);
        if (uri != null) {
            C53E c53eA06 = C53C.A06(c41681s6);
            AbstractC22358AkJ.A19(c53eA06, AbstractC165607oQ.A0E(), C53V.A05);
            c53eA06.A0p(228.0f);
            c53eA06.A0a(228.0f);
            c53eA06.A0G();
            c53eA06.A0Z(1.0f);
            c53eA06.A2P(uri);
            c53cA0G = AbstractC22355AkG.A0G(c53eA06, A06);
        } else {
            c53cA0G = null;
        }
        c26uA01.A2P(c53cA0G);
        C26u c26uA013 = C26D.A01(c41681s6, null, 0);
        c26uA013.A0Y(1.0f);
        c26uA01.A2O(c26uA013);
        C26u c26uA014 = C26D.A01(c41681s6, null, 0);
        AbstractC93744aC.A1D(c26uA014, enumC45451zD);
        c26uA014.A0L();
        C22824AsI c22824AsIA06 = C22824AsI.A06(c41681s6, migColorScheme);
        c22824AsIA06.A2Q(2132029744);
        AbstractC93744aC.A1E(c22824AsIA06, enumC45451zD);
        AbstractC22354AkF.A1H(c22824AsIA06, c41681s6, C25462Bx0.class, "PartialNuxConfirmPictureComponent", -1090834498);
        c26uA014.A2P(c22824AsIA06.A2N());
        C22978Aup c22978AupA05 = C22977Auo.A05(c41681s6);
        c22978AupA05.A2P(2132029745);
        c22978AupA05.A2Q(migColorScheme);
        AbstractC22362AkN.A1N(c22978AupA05, EnumC45451zD.A05, enumC45451zD);
        AbstractC22354AkF.A1H(c22978AupA05, c41681s6, C25462Bx0.class, "PartialNuxConfirmPictureComponent", 590029071);
        AbstractC22355AkG.A1C(c26uA014, c26uA01, c22978AupA05.A2N());
        return c26uA01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A04, this.A03, this.A01, this.A02, this.A00};
    }
}
