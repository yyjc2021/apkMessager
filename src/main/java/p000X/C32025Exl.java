package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Exl, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32025Exl extends AbstractC63432tz {
    public static final ImmutableList A0D = ImmutableList.m410of();

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C34079G3r A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C34080G3s A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public ThreadKey A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public HO5 A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C53062Yh A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC78183kB A07;

    @Comparable(type = 6)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public ImmutableList A08;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A09;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A0A;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0B;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0C;

    public C32025Exl() {
        super("M4ThreadContextBanner");
        this.A08 = A0D;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        switch (c89744Gn.A01) {
            case -1115756780:
                C4AQ c4aq = c89744Gn.A00.A01;
                View view = ((C4b5) obj).A00;
                HO5 ho5 = ((C32025Exl) c4aq).A04;
                if (ho5 != null) {
                    ho5.onClick(view);
                    return null;
                }
                return null;
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            case -89929996:
                C4AQ c4aq2 = c89744Gn.A00.A01;
                View view2 = ((C4b5) obj).A00;
                C34079G3r c34079G3r = ((C32025Exl) c4aq2).A01;
                if (c34079G3r != null) {
                    C24750yX.A0G(view2, 0);
                    FbUserSession fbUserSession = c34079G3r.A02;
                    Context context = c34079G3r.A00;
                    C0X0 c0x0 = c34079G3r.A01;
                    ThreadKey threadKey = c34079G3r.A03;
                    HRZ hrz = c34079G3r.A04;
                    C182558iW.A00(C2BG.A00, (C182558iW) C273318u.A05(context, 66985), threadKey).A01(new C35077GkB(context, view2, c0x0, fbUserSession, fbUserSession, threadKey, hrz, 1));
                    return null;
                }
                return null;
            case 1612457944:
                C4AQ c4aq3 = c89744Gn.A00.A01;
                View view3 = ((C208549vb) obj).A00;
                C34080G3s c34080G3s = ((C32025Exl) c4aq3).A02;
                boolean z = false;
                if (c34080G3s != null) {
                    C24750yX.A0G(view3, 0);
                    FbUserSession fbUserSession2 = c34080G3s.A02;
                    Context context2 = c34080G3s.A00;
                    C0X0 c0x02 = c34080G3s.A01;
                    ThreadKey threadKey2 = c34080G3s.A03;
                    HRZ hrz2 = c34080G3s.A04;
                    C182558iW.A00(C2BG.A00, (C182558iW) C273318u.A05(context2, 66985), threadKey2).A01(new C35077GkB(context2, view3, c0x02, fbUserSession2, fbUserSession2, threadKey2, hrz2, 2));
                    z = true;
                }
                return Boolean.valueOf(z);
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C1GB c25169Bra;
        C2H9 c2h9A2N;
        C49302Fg c49302FgA2N;
        FbUserSession fbUserSession = this.A00;
        C53062Yh c53062Yh = this.A05;
        InterfaceC78183kB interfaceC78183kB = this.A07;
        MigColorScheme migColorScheme = this.A06;
        boolean z = this.A0C;
        String str = this.A0A;
        ImmutableList immutableList = this.A08;
        HO5 ho5 = this.A04;
        boolean z2 = this.A0B;
        ThreadKey threadKey = this.A03;
        String str2 = this.A09;
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        boolean zA0A = AbstractC29281Ij.A0A(c53062Yh.toString());
        int iA00 = (zA0A ? EnumC45451zD.A05 : EnumC45451zD.A06).A00();
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A0T();
        C28u c28u = C28u.CENTER;
        c26uA01.A2R(c28u);
        if (zA0A) {
            c26uA01.A0x(AbstractC22353AkE.A01());
        }
        c26uA01.A0v(iA00);
        EnumC45451zD enumC45451zD = EnumC45451zD.A06;
        AbstractC165617oR.A1H(c26uA01, enumC45451zD);
        boolean zA1S = AnonymousClass001.A1S(ho5);
        AbstractC272018e.A05(68671);
        C53332Zj c53332ZjA05 = C53322Zi.A05(c41681s6);
        c53332ZjA05.A2P(fbUserSession);
        C53292Zf c53292Zf = AbstractC53282Ze.A00;
        c53332ZjA05.A2Q(c53292Zf);
        c53332ZjA05.A2S(interfaceC78183kB);
        c53332ZjA05.A2R(migColorScheme);
        AbstractC22354AkF.A1H(c53332ZjA05, c41681s6, C32025Exl.class, "M4ThreadContextBanner", -1115756780);
        c53332ZjA05.A2E(zA1S);
        c53332ZjA05.A2L(AbstractC165607oQ.A09(c41681s6).getString(interfaceC78183kB.B2h() > 1 ? 2132024928 : 2132024927));
        c53332ZjA05.A28(C18M.A00(69));
        C53322Zi c53322ZiA2N = c53332ZjA05.A2N();
        Object objA04 = C1C7.A04(fbUserSession, 81932);
        UserKey userKey = !interfaceC78183kB.BMX().isEmpty() ? (UserKey) interfaceC78183kB.BMX().get(0) : null;
        if (threadKey == null || !threadKey.A1F() || userKey == null || !C18N.A1X(C1CO.A0B(fbUserSession, 0), 36324471157708385L) || (str2 == null && C18N.A1X(C1CO.A08(), 36324471157970532L))) {
            c25169Bra = c53322ZiA2N;
        } else {
            int[] iArr = C25169Bra.A06;
            c25169Bra = new C25169Bra(fbUserSession, c53322ZiA2N, CJJ.A03, c53292Zf, userKey.f3830id, new EMZ(2, c41681s6, objA04, ho5));
        }
        c26uA01.A2P(c25169Bra);
        if (!zA0A) {
            if (str == null || AbstractC33005Fhg.A00(str)) {
                c2h9A2N = null;
            } else {
                C2HE c2heA0f = AbstractC22353AkE.A0f(c41681s6, str, 0);
                c2heA0f.A2p(migColorScheme);
                c2heA0f.A2a();
                c2heA0f.A2U();
                c2heA0f.A2D(false);
                c2heA0f.A2g(1);
                c2h9A2N = c2heA0f.A2N();
            }
            if (z) {
                Drawable drawableA0A = c45761zkA0O.A0A(EnumC34131dQ.A0x, migColorScheme.BMz());
                C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
                c49312FhA05.A2S(drawableA0A);
                AbstractC93744aC.A1E(c49312FhA05, EnumC45451zD.A07);
                c49312FhA05.A0a(20.0f);
                c49312FhA05.A0p(20.0f);
                c49302FgA2N = c49312FhA05.A2N();
            } else {
                c49302FgA2N = null;
            }
            Drawable drawableA0A2 = z2 ? c45761zkA0O.A0A(EnumC34131dQ.A3u, migColorScheme.AWt()) : null;
            AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
            anonymousClass273A01.A2R(c28u);
            AbstractC93744aC.A1E(anonymousClass273A01, EnumC45451zD.A04);
            AbstractC165617oR.A1H(anonymousClass273A01, enumC45451zD);
            C53142Yp c53142Yp = new C53142Yp(c41681s6, new C53132Yo());
            c53142Yp.A2Q(fbUserSession);
            c53142Yp.A2S(c53062Yh);
            c53142Yp.A2R(C29T.A07);
            c53142Yp.A2P(migColorScheme.B7S());
            C53132Yo c53132Yo = c53142Yp.A01;
            c53132Yo.A00 = 3;
            c53132Yo.A04 = C29W.A02;
            AbstractC165617oR.A1J(c53142Yp, EnumC45451zD.A05, AnonymousClass277.RIGHT);
            c53132Yo.A02 = drawableA0A2;
            anonymousClass273A01.A2P(c53142Yp.A2N());
            anonymousClass273A01.A2P(c2h9A2N);
            anonymousClass273A01.A2P(c49302FgA2N);
            AbstractC22354AkF.A1H(anonymousClass273A01, c41681s6, C32025Exl.class, "M4ThreadContextBanner", -89929996);
            anonymousClass273A01.A1g(c41681s6.A0E(C32025Exl.class, "M4ThreadContextBanner", 1612457944));
            anonymousClass273A01.A2D(true);
            AbstractC165607oQ.A1K(c26uA01, anonymousClass273A01);
            C4GG it = immutableList.iterator();
            while (it.hasNext()) {
                c26uA01.A2P((C1GB) it.next());
            }
        }
        return c26uA01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A09, this.A06, this.A08, this.A00, Boolean.valueOf(this.A0B), Boolean.valueOf(this.A0C), this.A01, this.A02, this.A0A, this.A04, this.A03, this.A07, this.A05};
    }
}
