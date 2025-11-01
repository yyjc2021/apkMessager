package p000X;

import android.content.Context;
import android.text.Layout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.composer.quickreply.logging.type.QuickReplyLoggingType;
import com.facebook.messaging.model.platformmetadata.types.quickreply.QuickReplyItem;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.HZl, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36577HZl extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C0X0 A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C0Js A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C95F A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public QuickReplyLoggingType A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C30405ELp A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public QuickReplyItem A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ThreadKey A08;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC165037nE A09;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A0A;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A0B;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0C;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0D;

    public C36577HZl() {
        super("IceBreakerPill");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i != -1351902487) {
            if (i == -1131012487) {
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq = c1gf.A01;
                C41681s6 c41681s6 = c1gf.A00;
                C0Js c0Js = ((C36577HZl) c4aq).A03;
                C24750yX.A0I(c41681s6, c0Js);
                long jNow = c0Js.now();
                if (c41681s6.A02 != null) {
                    AbstractC22364AkP.A10(c41681s6, Long.valueOf(jNow));
                    return null;
                }
            } else if (i == -1048037474) {
                C1GB.A04(c89744Gn, obj);
                return null;
            }
            return null;
        }
        C1GF c1gf2 = c89744Gn.A00;
        C4AQ c4aq2 = c1gf2.A01;
        C41681s6 c41681s62 = c1gf2.A00;
        C36577HZl c36577HZl = (C36577HZl) c4aq2;
        C38706IVv c38706IVv = (C38706IVv) c41681s62.A0J(AbstractC165617oR.A0K(c41681s62));
        FbUserSession fbUserSession = c36577HZl.A02;
        QuickReplyItem quickReplyItem = c36577HZl.A07;
        ThreadKey threadKey = c36577HZl.A08;
        InterfaceC165037nE interfaceC165037nE = c36577HZl.A09;
        C0X0 c0x0 = c36577HZl.A01;
        int i2 = c36577HZl.A00;
        boolean z = c36577HZl.A0D;
        QuickReplyLoggingType quickReplyLoggingType = c36577HZl.A05;
        C95F c95f = c36577HZl.A04;
        C30405ELp c30405ELp = c36577HZl.A06;
        String str = c36577HZl.A0B;
        long j = c38706IVv.A00;
        AbstractC22360AkL.A1N(fbUserSession, interfaceC165037nE);
        AbstractC93744aC.A1L(c95f, 9, c30405ELp);
        if (quickReplyItem == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (threadKey == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        c95f.A00(C41681s6.A00(c41681s62), fbUserSession, null, quickReplyLoggingType, quickReplyItem, threadKey, str, i2, j, z);
        DLY dly = new DLY();
        dly.A00 = interfaceC165037nE;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (c0x0 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        c30405ELp.A01(c0x0, fbUserSession, dly, quickReplyItem, threadKey, threadKey);
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        float f;
        int i;
        int i2;
        boolean z;
        String strA0o;
        FbUserSession fbUserSession = this.A02;
        MigColorScheme migColorScheme = this.A0A;
        QuickReplyItem quickReplyItem = this.A07;
        boolean z2 = this.A0D;
        boolean z3 = this.A0C;
        C24750yX.A0G(c41681s6, 0);
        AbstractC93764aE.A0j(1, fbUserSession, migColorScheme, quickReplyItem);
        Context contextA00 = C41681s6.A00(c41681s6);
        int iA00 = C0CS.A00(contextA00, 22.0f);
        C29V c29v = C29V.A07;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        C28u c28u = C28u.CENTER;
        if (z3) {
            c29v = C29V.A09;
            alignment = Layout.Alignment.ALIGN_NORMAL;
            c28u = C28u.FLEX_END;
            f = 90.0f;
            i = 32;
            i2 = 7;
            z = true;
        } else {
            f = 85.0f;
            i = 38;
            i2 = 10;
            z = false;
        }
        C2HE c2heA05 = C2H9.A05(c41681s6, 0);
        String str = quickReplyItem.A0B;
        if (str == null) {
            strA0o = "";
        } else {
            int length = str.length() - 1;
            int i3 = 0;
            boolean z4 = false;
            while (i3 <= length) {
                int i4 = length;
                if (!z4) {
                    i4 = i3;
                }
                boolean z5 = C24750yX.A00(str.charAt(i4), 32) <= 0;
                if (z4) {
                    if (!z5) {
                        break;
                    }
                    length--;
                } else if (z5) {
                    i3++;
                } else {
                    z4 = true;
                }
            }
            strA0o = AbstractC93754aD.A0o(length, i3, str);
        }
        c2heA05.A2q(strA0o);
        c2heA05.A2c();
        c2heA05.A2n(c29v);
        c2heA05.A01.A0W = z;
        c2heA05.A2O(alignment);
        c2heA05.A2p(migColorScheme);
        float f2 = iA00;
        c2heA05.A1Q(AbstractC50172Iv.A03(f2, migColorScheme.AeB(), migColorScheme.AbE()));
        c2heA05.A11(i2);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.HORIZONTAL;
        c2heA05.A1t(anonymousClass277, 12.0f);
        c2heA05.A0g(i);
        c2heA05.A1a(c41681s6.A0B(C36577HZl.class, "IceBreakerPill"));
        C36575HZj c36575HZj = new C36575HZj(migColorScheme, f2, AbstractC36435HSq.A02(contextA00, 1.0f), migColorScheme.BHB());
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A012.A2R(c28u);
        anonymousClass273A012.A2V();
        C36579HZo c36579HZo = new C36579HZo(c41681s6, new HZn());
        c36579HZo.A0R();
        c36579HZo.A0q(200.0f);
        c36579HZo.A0b(200.0f);
        c36579HZo.A01.A00 = c36575HZj;
        c36579HZo.A02.set(0);
        anonymousClass273A012.A2O(c36579HZo);
        anonymousClass273A012.A2O(c2heA05);
        anonymousClass273A01.A2P(anonymousClass273A012.A00);
        anonymousClass273A01.A1o(c28u);
        anonymousClass273A01.A0s(12.0f);
        anonymousClass273A01.A1s(anonymousClass277, z2 ? 8 : 6);
        anonymousClass273A01.A0f(f);
        return anonymousClass273A01.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C38706IVv();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        ((C38706IVv) abstractC64162vT).A00 = 0L;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A0B, this.A0A, Boolean.valueOf(this.A0C), this.A02, this.A01, this.A07, Boolean.valueOf(this.A0D), this.A09, this.A03, Integer.valueOf(this.A00), this.A04, this.A05, this.A06, this.A08};
    }
}
