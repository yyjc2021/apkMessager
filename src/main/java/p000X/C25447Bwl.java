package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$color.C01872;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bwl */
/* loaded from: classes6.dex */
public final class C25447Bwl extends AbstractC63432tz {
    public static final CallerContext A04 = CallerContext.A0B("ProfileCardUnitListItemsComponentSpec");

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 12)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C89744Gn A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A02;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A03;

    public C25447Bwl() {
        super("ProfileCardUnitListItemsComponent");
    }

    public static C24012BXl A05(C41681s6 c41681s6) {
        C25447Bwl c25447Bwl = new C25447Bwl();
        C24012BXl c24012BXl = new C24012BXl(c25447Bwl, c41681s6, 0, 0);
        c24012BXl.A03 = new String[]{"colorScheme", "fbUserSession", "items"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(3);
        c24012BXl.A02 = bitSetA1D;
        c24012BXl.A01 = c25447Bwl;
        c24012BXl.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24012BXl;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        ImmutableList immutableList = this.A03;
        MigColorScheme migColorScheme = this.A02;
        C89744Gn c89744Gn = this.A01;
        C26u c26uA0X = AbstractC22354AkF.A0X(c41681s6);
        C4GG it = immutableList.iterator();
        while (it.hasNext()) {
            C27310CsQ c27310CsQ = (C27310CsQ) it.next();
            C1GB c1gbA0E = null;
            AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
            anonymousClass273A01.A10(20.0f);
            anonymousClass273A01.A11(12.0f);
            anonymousClass273A01.A0I();
            anonymousClass273A01.A2U();
            anonymousClass273A01.A1a(c89744Gn);
            String str = c27310CsQ.A01;
            C2H9 c2h9A0g = null;
            if (str != null || c27310CsQ.A00 != 0) {
                if (str != null) {
                    C53G c53gA0E = AbstractC165607oQ.A0E();
                    c53gA0E.A04(C01872._name_removed__res_0x7f1800de);
                    if (c27310CsQ.A02) {
                        ((HTF) c53gA0E).A05 = C53V.A05;
                    }
                    C53E c53eA06 = C53C.A06(c41681s6);
                    AbstractC165617oR.A18(c53eA06, c53gA0E);
                    c53eA06.A2T(A04);
                    Uri uriA04 = null;
                    try {
                        uriA04 = C0C4.A04(str);
                    } catch (SecurityException | UnsupportedOperationException unused) {
                    }
                    c53eA06.A2P(uriA04);
                    c53eA06.A0p(32.0f);
                    c53eA06.A0a(32.0f);
                    c53eA06.A1s(AnonymousClass277.RIGHT, 16.0f);
                    c1gbA0E = AbstractC22352AkD.A0F(c53eA06);
                } else {
                    int i = c27310CsQ.A00;
                    if (i != 0) {
                        C2GG c2ggA05 = C2GF.A05(c41681s6);
                        c2ggA05.A2S(i);
                        AbstractC22354AkF.A1D(c2ggA05, migColorScheme);
                        c2ggA05.A0p(32.0f);
                        c2ggA05.A0a(32.0f);
                        c2ggA05.A1s(AnonymousClass277.RIGHT, 16.0f);
                        c1gbA0E = AbstractC22352AkD.A0E(c2ggA05);
                    }
                }
            }
            anonymousClass273A01.A2P(c1gbA0E);
            C26u c26uA01 = C26D.A01(c41681s6, null, 0);
            C2HE c2heA0o = AbstractC165607oQ.A0o(c41681s6, false);
            c2heA0o.A2g(2);
            AbstractC22358AkJ.A1Q(c2heA0o, c27310CsQ.A04);
            c2heA0o.A2R();
            c2heA0o.A2p(migColorScheme);
            AbstractC165607oQ.A1L(c26uA01, c2heA0o);
            CharSequence charSequence = c27310CsQ.A03;
            if (charSequence != null) {
                C2HE c2heA05 = C2H9.A05(c41681s6, 0);
                c2heA05.A2g(2);
                AbstractC22358AkJ.A1P(c2heA05, charSequence);
                c2heA05.A2R();
                c2h9A0g = AbstractC22353AkE.A0g(migColorScheme, c2heA05);
            }
            c26uA01.A2P(c2h9A0g);
            anonymousClass273A01.A2O(c26uA01);
            AbstractC165607oQ.A1K(c26uA0X, anonymousClass273A01);
        }
        return c26uA0X.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A00, this.A03, this.A01};
    }
}
