package p000X;

import android.content.Context;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* renamed from: X.8Wc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C177638Wc extends AbstractC63432tz {
    public static final CallerContext A07 = CallerContext.A0B("SenderContextComponentSpec");

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC34131dQ A01;

    @Comparable(type = 12)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C89744Gn A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC187048r6 A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C28u A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public CharSequence A05;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A06;

    public C177638Wc() {
        super("SenderContextComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A00;
        CharSequence charSequence = this.A05;
        InterfaceC187048r6 interfaceC187048r6 = this.A03;
        C28u c28u = this.A04;
        EnumC34131dQ enumC34131dQ = this.A01;
        boolean z = this.A06;
        C89744Gn c89744Gn = this.A02;
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(charSequence, 2);
        C24750yX.A0G(interfaceC187048r6, 3);
        C24750yX.A0G(c28u, 4);
        C273418w c273418wA00 = C273518x.A00(16710);
        C2GF c2gf = null;
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        if (enumC34131dQ != null) {
            C45761zk c45761zk = (C45761zk) c273418wA00.A00.get();
            C2GG c2ggA05 = C2GF.A05(c41681s6);
            c2ggA05.A2S(c45761zk.A05(enumC34131dQ, EnumC45771zl.SIZE_32));
            c2ggA05.A0p(16.0f);
            c2ggA05.A2P(interfaceC187048r6.BOW());
            c2ggA05.A1s(AnonymousClass277.RIGHT, 2.0f);
            if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
                c2ggA05.A0D();
            }
            c2gf = c2ggA05.A00;
            C24750yX.A0C(c2gf);
        }
        anonymousClass273A01.A2P(c2gf);
        C2HE c2heA05 = C2H9.A05(c41681s6, 0);
        c2heA05.A2t(false);
        c2heA05.A2i(TextUtils.TruncateAt.END);
        C2H9 c2h9 = c2heA05.A01;
        c2h9.A0X = false;
        c2heA05.A2q(charSequence);
        c2heA05.A1a(c89744Gn);
        int iBOW = interfaceC187048r6.BOW();
        c2heA05.A2n(new C2O6(iBOW, iBOW));
        c2heA05.A2o(C29T.A04);
        c2heA05.A2p(interfaceC187048r6.B0P());
        Context context = c41681s6.A0C;
        C24750yX.A0C(context);
        c2h9.A0E = AbstractC109225Ar.A00(context);
        c2heA05.A2g(z ? 1 : 3);
        anonymousClass273A01.A2P(c2heA05.A2N());
        anonymousClass273A01.A1t(AnonymousClass277.HORIZONTAL, 12.0f);
        anonymousClass273A01.A21(AnonymousClass277.BOTTOM, 2132344832);
        anonymousClass273A01.A1o(c28u);
        anonymousClass273A01.A2R(C28u.FLEX_START);
        return anonymousClass273A01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A04, this.A00, this.A01, null, null, null, null, this.A02, Boolean.valueOf(this.A06), this.A05, this.A03};
    }
}
