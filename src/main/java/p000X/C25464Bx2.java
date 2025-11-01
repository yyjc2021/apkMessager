package p000X;

import android.text.TextUtils;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bx2, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25464Bx2 extends AbstractC63432tz {
    public static final TextUtils.TruncateAt A08 = TextUtils.TruncateAt.END;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public TextUtils.TruncateAt A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public View.OnClickListener A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A06;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A07;

    public C25464Bx2() {
        super("TopSheetContainerComponent");
        this.A01 = A08;
        this.A00 = Integer.MAX_VALUE;
    }

    public static BXF A05(C41681s6 c41681s6) {
        C25464Bx2 c25464Bx2 = new C25464Bx2();
        BXF bxf = new BXF(c25464Bx2, c41681s6, 0, 0);
        bxf.A03 = new String[]{"fbUserSession", "migColorScheme"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        bxf.A02 = bitSetA1D;
        bxf.A01 = c25464Bx2;
        bxf.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return bxf;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        switch (c89744Gn.A01) {
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            case -396433205:
                C4AQ c4aq = c89744Gn.A00.A01;
                View view = ((C4b5) obj).A00;
                View.OnClickListener onClickListener = ((C25464Bx2) c4aq).A02;
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    return null;
                }
            default:
                return null;
        }
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A03;
        MigColorScheme migColorScheme = this.A04;
        String str = this.A07;
        String str2 = this.A06;
        String str3 = this.A05;
        View.OnClickListener onClickListener = this.A02;
        int i = this.A00;
        TextUtils.TruncateAt truncateAt = this.A01;
        boolean zA1a = AbstractC22361AkM.A1a(c41681s6, fbUserSession, migColorScheme);
        C24750yX.A0G(truncateAt, 8);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        AbstractC165617oR.A1C(anonymousClass273A01, EnumC45451zD.A04);
        anonymousClass273A01.A0T();
        if (str != null || str2 != null) {
            C26u c26uA01 = C26D.A01(c41681s6, null, 0);
            c26uA01.A0K();
            if (str != null) {
                C2HE c2heA0n = AbstractC165607oQ.A0n(c41681s6, migColorScheme, 0);
                c2heA0n.A2W();
                c2heA0n.A2U();
                c2heA0n.A2q(str);
                c26uA01.A2O(c2heA0n);
            }
            if (str2 != null) {
                C2HE c2heA0n2 = AbstractC165607oQ.A0n(c41681s6, migColorScheme, 0);
                c2heA0n2.A2Z();
                c2heA0n2.A2V();
                c2heA0n2.A2q(str2);
                c2heA0n2.A2g(i);
                c2heA0n2.A2i(truncateAt);
                c26uA01.A2O(c2heA0n2);
            }
            c26uA01.A0G();
            AbstractC22352AkD.A1H(c26uA01, anonymousClass273A01);
        }
        if (str3 != null) {
            C26u c26uA012 = C26D.A01(c41681s6, null, 0);
            C53E c53eA06 = C53C.A06(c41681s6);
            C53G c53gA0E = AbstractC165607oQ.A0E();
            c53gA0E.A01(InterfaceC84623wX.A04);
            AbstractC22358AkJ.A19(c53eA06, c53gA0E, C53U.A00(10.0f));
            AbstractC22354AkF.A1G(c53eA06, str3);
            AbstractC22354AkF.A1F(c53eA06, "TopSheetContainerComponentSpec");
            AbstractC22356AkH.A1D(c53eA06);
            c26uA012.A2O(c53eA06);
            c26uA012.A0G();
            C18O.A13(c26uA012, EnumC45451zD.A03, AnonymousClass277.RIGHT);
            AbstractC22352AkD.A1H(c26uA012, anonymousClass273A01);
        }
        if (onClickListener != null) {
            String strA0P = c41681s6.A0P(2132034646);
            C9YR c9yr = C9YR.A04;
            C89744Gn c89744GnA0E = c41681s6.A0E(C25464Bx2.class, "TopSheetContainerComponent", -396433205);
            C29Y c29y = C29X.A02;
            anonymousClass273A01.A2P(new C9NO(c89744GnA0E, C61692qy.A01(null, C0RG.A00, C28u.CENTER, zA1a ? 1 : 0), c9yr, migColorScheme, strA0P, zA1a));
        }
        return anonymousClass273A01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A03, this.A05, this.A04, this.A06, null, this.A01, Integer.valueOf(this.A00), this.A07, null};
    }
}
