package p000X;

import android.net.Uri;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.BwN */
/* loaded from: classes6.dex */
public final class C25423BwN extends AbstractC63432tz {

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
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public View.OnClickListener A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public View.OnClickListener A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC30084E7v A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A07;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A08;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A09;

    public C25423BwN() {
        super("SavedReplyCreatorComponent");
    }

    public static C24003BXc A05(C41681s6 c41681s6) {
        C25423BwN c25423BwN = new C25423BwN();
        C24003BXc c24003BXc = new C24003BXc(c25423BwN, c41681s6, 0, 0);
        c24003BXc.A03 = new String[]{"addImageClickListener", "colorScheme", "deleteClickListener", "fbUserSession", "removeImageClickListener", "saveClickListener", "selectedImageUri", "shouldShowImageSelection", "showDeleteButton"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(9);
        c24003BXc.A02 = bitSetA1D;
        c24003BXc.A01 = c25423BwN;
        c24003BXc.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24003BXc;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0027, code lost:
    
        if (r1 != null) goto L22;
     */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        View view;
        View.OnClickListener onClickListener;
        switch (c89744Gn.A01) {
            case -1879460902:
                InterfaceC30084E7v interfaceC30084E7v = ((C25423BwN) c89744Gn.A00.A01).A06;
                C24750yX.A0G(interfaceC30084E7v, 1);
                interfaceC30084E7v.Buc();
                return null;
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            case 700359340:
                C4AQ c4aq = c89744Gn.A00.A01;
                view = ((C4b5) obj).A00;
                onClickListener = ((C25423BwN) c4aq).A02;
                C18P.A1I(onClickListener, view);
                break;
            case 1034226021:
                C4AQ c4aq2 = c89744Gn.A00.A01;
                view = ((C4b5) obj).A00;
                onClickListener = ((C25423BwN) c4aq2).A03;
                C24750yX.A0G(view, 2);
                break;
            default:
                return null;
        }
        onClickListener.onClick(view);
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C25413BwD c25413BwD;
        FbUserSession fbUserSession = this.A05;
        Uri uri = this.A00;
        boolean z = this.A09;
        View.OnClickListener onClickListener = this.A01;
        View.OnClickListener onClickListener2 = this.A04;
        boolean z2 = this.A08;
        MigColorScheme migColorScheme = this.A07;
        C24750yX.A0G(c41681s6, 0);
        AbstractC22361AkM.A0y(1, fbUserSession, onClickListener, onClickListener2);
        C24750yX.A0G(migColorScheme, 7);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        AbstractC22355AkG.A1F(c26uA01, enumC45451zD);
        if (z2) {
            C25413BwD c25413BwD2 = new C25413BwD();
            C24004BXd c24004BXd = new C24004BXd(c25413BwD2, c41681s6, 0, 0);
            String[] strArr = {"addImageClickListener", "colorScheme", "fbUserSession", "removeImageClickListener", "selectedImageUri"};
            c24004BXd.A03 = strArr;
            BitSet bitSetA1D = AbstractC93734aB.A1D(5);
            c24004BXd.A02 = bitSetA1D;
            c24004BXd.A01 = c25413BwD2;
            c24004BXd.A00 = c41681s6;
            bitSetA1D.clear();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c25413BwD2.A03 = fbUserSession;
            bitSetA1D.set(2);
            c25413BwD2.A04 = migColorScheme;
            bitSetA1D.set(1);
            c25413BwD2.A00 = uri;
            bitSetA1D.set(4);
            c25413BwD2.A01 = onClickListener;
            bitSetA1D.set(0);
            c25413BwD2.A02 = onClickListener2;
            AbstractC93744aC.A1G(c24004BXd, bitSetA1D, strArr, 3, 5);
            c25413BwD = c24004BXd.A01;
            C24750yX.A0C(c25413BwD);
        } else {
            c25413BwD = null;
        }
        c26uA01.A2P(c25413BwD);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A0R();
        anonymousClass273A01.A12(AbstractC165607oQ.A02(enumC45451zD));
        AbstractC22355AkG.A1G(anonymousClass273A01, enumC45451zD, AnonymousClass277.LEFT);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.RIGHT;
        AbstractC22355AkG.A1G(anonymousClass273A01, enumC45451zD, anonymousClass277);
        if (z) {
            C22765ArH c22765ArHA05 = C22766ArI.A05(c41681s6);
            c22765ArHA05.A2P(2132032576);
            c22765ArHA05.A2R(migColorScheme);
            c22765ArHA05.A0K();
            AbstractC165617oR.A1J(c22765ArHA05, EnumC45451zD.A05, anonymousClass277);
            AbstractC22354AkF.A1H(c22765ArHA05, c41681s6, C25423BwN.class, "SavedReplyCreatorComponent", 700359340);
            c22765ArHA05.A2A("saved_reply_delete_button");
            anonymousClass273A01.A2P(c22765ArHA05.A2N());
        }
        C24067BZo c24067BZoA05 = C25457Bwv.A05(c41681s6);
        c24067BZoA05.A2P(2132032582);
        c24067BZoA05.A2M(true);
        AbstractC22354AkF.A1H(c24067BZoA05, c41681s6, C25423BwN.class, "SavedReplyCreatorComponent", -1879460902);
        c24067BZoA05.A2R(migColorScheme);
        c24067BZoA05.A0K();
        c24067BZoA05.A2A("saved_reply_save_button");
        C25457Bwv c25457BwvA2N = c24067BZoA05.A2N();
        C24750yX.A0C(c25457BwvA2N);
        AbstractC22355AkG.A1D(c26uA01, c25457BwvA2N, anonymousClass273A01);
        AbstractC22354AkF.A1H(c26uA01, c41681s6, C25423BwN.class, "SavedReplyCreatorComponent", 1034226021);
        return c26uA01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, this.A07, this.A02, this.A03, this.A05, this.A04, this.A06, this.A00, Boolean.valueOf(this.A08), Boolean.valueOf(this.A09)};
    }
}
