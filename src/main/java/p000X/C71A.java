package p000X;

import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.p116ui.emoji.model.Emoji;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import java.util.List;

/* renamed from: X.71A */
/* loaded from: classes4.dex */
public class C71A implements InterfaceC163917lH {
    public final Fragment A00;
    public final FbUserSession A01;
    public final C41681s6 A02;
    public final C146726t2 A03;
    public final C146716t1 A04;
    public final EB6 A05;
    public final C146356sR A06;
    public final Integer A07;
    public final C0K4 A08;
    public final LithoView A09;
    public final ThreadKey A0A;
    public final InterfaceC22212Ahp A0B;
    public final C141166iz A0C;
    public final C6BA A0D;
    public final Emoji A0E;
    public final InterfaceC164877mu A0F;
    public final InterfaceC162977jh A0G;
    public final C0K4 A0H;
    public final C0K4 A0I;
    public final boolean A0J;
    public final boolean A0K;
    public final boolean A0L;
    public final boolean A0M;
    public final boolean A0N;
    public final boolean A0O;
    public final boolean A0P;
    public final boolean A0Q;
    public final boolean A0R;

    public C71A(Fragment fragment, FbUserSession fbUserSession, C41681s6 c41681s6, LithoView lithoView, ThreadKey threadKey, InterfaceC22212Ahp interfaceC22212Ahp, C146726t2 c146726t2, C146716t1 c146716t1, C141166iz c141166iz, C6BA c6ba, Emoji emoji, InterfaceC164877mu interfaceC164877mu, EB6 eb6, InterfaceC162977jh interfaceC162977jh, C146356sR c146356sR, Integer num, C0K4 c0k4, C0K4 c0k42, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9) {
        C18O.A1P(c146356sR, 6, interfaceC164877mu);
        this.A02 = c41681s6;
        this.A0D = c6ba;
        this.A0A = threadKey;
        this.A09 = lithoView;
        this.A0G = interfaceC162977jh;
        this.A06 = c146356sR;
        this.A0F = interfaceC164877mu;
        this.A0P = z;
        this.A0B = interfaceC22212Ahp;
        this.A0O = z2;
        this.A04 = c146716t1;
        this.A03 = c146726t2;
        this.A01 = fbUserSession;
        this.A0J = z3;
        this.A0K = z4;
        this.A05 = eb6;
        this.A0N = z5;
        this.A0M = z6;
        this.A0C = c141166iz;
        this.A0E = emoji;
        this.A07 = num;
        this.A00 = fragment;
        this.A0R = z7;
        this.A0Q = z8;
        this.A0L = z9;
        this.A0H = c0k4;
        this.A0I = c0k42;
        this.A08 = AnonymousClass016.A00(C0RG.A01, new C22424AlO(this, 2));
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A01(FbUserSession fbUserSession, Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs) {
        boolean z;
        boolean z2;
        C4A5 c4a5A03 = C1CO.A03();
        if (!capabilities.A00(219) || capabilities.A00(21)) {
            ThreadKey threadKey = this.A0A;
            if (threadKey.A06 != C2M9.A0Q) {
                if (C5TP.A01(capabilities)) {
                    z = C18N.A1X(C1CO.A08(), 36323766783070832L);
                }
                C141166iz c141166iz = this.A0C;
                boolean z3 = false;
                if (c141166iz != null) {
                    z2 = c141166iz.A00() ^ true;
                }
                boolean zA1T = ((C34781ei) C272118f.A01(67762)).A1T(String.valueOf(threadKey.A0w()));
                boolean z4 = interfaceC1518978u.AWb(AnonymousClass722.class) == null;
                AnonymousClass722 anonymousClass722 = (AnonymousClass722) interfaceC1518978u.AWb(AnonymousClass722.class);
                if (anonymousClass722 != null && anonymousClass722.A04) {
                    z3 = true;
                }
                C6BA c6ba = this.A0D;
                InterfaceC164877mu interfaceC164877mu = this.A0F;
                C52052Sj c52052SjAa0 = interfaceC164877mu.Aa0();
                C52052Sj c52052SjBM6 = interfaceC164877mu.BM6();
                C52052Sj c52052SjBM7 = interfaceC164877mu.BM7();
                C146356sR c146356sR = this.A06;
                boolean z5 = this.A0P;
                boolean z6 = this.A0O;
                C72A c72a = (C72A) this.A08.getValue();
                Emoji emoji = this.A0E;
                C70O c70o = (C70O) interfaceC1518978u.AW9(C70O.class);
                C70K c70k = (C70K) interfaceC1518978u.AW9(C70K.class);
                C147186tn c147186tn = (C147186tn) interfaceC1518978u.AW9(C147186tn.class);
                C70N c70n = (C70N) interfaceC1518978u.AW9(C70N.class);
                C1508870h c1508870h = (C1508870h) interfaceC1518978u.AW9(C1508870h.class);
                C70D c70d = (C70D) interfaceC1518978u.AW9(C70D.class);
                C70F c70f = (C70F) interfaceC1518978u.AW9(C70F.class);
                C70E c70e = (C70E) interfaceC1518978u.AW9(C70E.class);
                C1509770r c1509770r = (C1509770r) interfaceC1518978u.AW9(C1509770r.class);
                C70C c70c = (C70C) interfaceC1518978u.AW9(C70C.class);
                C70L c70l = (C70L) interfaceC1518978u.AW9(C70L.class);
                C70M c70m = (C70M) interfaceC1518978u.AW9(C70M.class);
                C1509170k c1509170k = (C1509170k) interfaceC1518978u.AW9(C1509170k.class);
                C1509270l c1509270l = (C1509270l) interfaceC1518978u.AW9(C1509270l.class);
                C1509470n c1509470n = (C1509470n) interfaceC1518978u.AW9(C1509470n.class);
                AnonymousClass704 anonymousClass704 = (AnonymousClass704) interfaceC1518978u.AW9(AnonymousClass704.class);
                C70B c70b = (C70B) interfaceC1518978u.AW9(C70B.class);
                C70H c70h = (C70H) interfaceC1518978u.AW9(C70H.class);
                C1509570o c1509570o = (C1509570o) interfaceC1518978u.AW9(C1509570o.class);
                C1509670p c1509670p = (C1509670p) interfaceC1518978u.AW9(C1509670p.class);
                C70I c70i = (C70I) interfaceC1518978u.AW9(C70I.class);
                AnonymousClass705 anonymousClass705 = (AnonymousClass705) interfaceC1518978u.AW9(AnonymousClass705.class);
                C1509870t c1509870t = (C1509870t) interfaceC1518978u.AW9(C1509870t.class);
                C1510070w c1510070w = (C1510070w) interfaceC1518978u.AW9(C1510070w.class);
                C70x c70x = (C70x) interfaceC1518978u.AWb(C70x.class);
                AnonymousClass710 anonymousClass710 = (AnonymousClass710) interfaceC1518978u.AWb(AnonymousClass710.class);
                AnonymousClass714 anonymousClass714 = (AnonymousClass714) interfaceC1518978u.AWb(AnonymousClass714.class);
                AnonymousClass716 anonymousClass716 = (threadKey.A18() || (threadKey.A13() && (zA1T || z4 || z3)) || ((threadKey.A14() && z3) || threadKey.A1B() || ThreadKey.A0q(threadKey) || threadKey.A1P())) ? (AnonymousClass716) interfaceC1518978u.AWb(AnonymousClass716.class) : null;
                C72B c72b = (C72B) interfaceC1518978u.AWb(C72B.class);
                C72C c72c = (C72C) interfaceC1518978u.AWb(C72C.class);
                List listCjW = this.A0G.CjW(capabilities, interfaceC1518978u);
                boolean z7 = this.A0J;
                boolean z8 = this.A0K;
                EB6 eb6 = this.A05;
                boolean z9 = this.A0N;
                boolean z10 = this.A0M;
                Fragment fragment = this.A00;
                Integer num = this.A07;
                boolean z11 = this.A0R;
                boolean z12 = this.A0Q;
                C72W c72w = (C72W) interfaceC1518978u.AWb(C72W.class);
                C72X c72x = (C72X) interfaceC1518978u.AWb(C72X.class);
                C72Y c72y = (C72Y) interfaceC1518978u.AWb(C72Y.class);
                C72Z c72z = (C72Z) interfaceC1518978u.AWb(C72Z.class);
                C70J c70j = (C70J) interfaceC1518978u.AWb(C70J.class);
                DX7 dx7 = (DX7) interfaceC1518978u.AWb(DX7.class);
                BTM btm = dx7 != null ? dx7.A00 : null;
                boolean z13 = this.A0L;
                C29Y c29y = C29X.A02;
                C1512972b c1512972b = new C1512972b(fragment, fbUserSession, btm, c52052SjAa0, c52052SjBM6, c52052SjBM7, new C29X(new C29X(null, new C61672qw(C0RG.A00, 100.0f, 0)), new C61692qy(C0RG.A0C, C2H0.LTR, 1)), c70j, threadKey, anonymousClass714, c72x, c141166iz, anonymousClass710, c72z, c72y, c6ba, emoji, capabilities, c70o, c1509670p, c72c, c70x, c70k, interfaceC164877mu, c70i, c1509870t, eb6, c137236bs, c1508870h, c1509270l, c72a, c70d, c1509470n, c70f, c70e, c70c, c70l, c72w, c70m, c1509170k, c1509570o, anonymousClass716, c70n, anonymousClass704, c70b, c70h, c1510070w, c1509770r, anonymousClass705, c146356sR, c147186tn, c72b, num, listCjW, this.A0H, this.A0I, z2, z5, z6, z, z7, z8, z10, z9, z11, z12, z13);
                C142566lf c142566lf = ((C70N) interfaceC1518978u.AW9(C70N.class)).A01;
                if (c142566lf == null && (c142566lf = ((C70O) interfaceC1518978u.AW9(C70O.class)).A00) == null) {
                    return c1512972b;
                }
                int i = c142566lf.A01;
                HeterogeneousMap heterogeneousMapA00 = c142566lf.A00();
                C24750yX.A0C(heterogeneousMapA00);
                return new C24951Bo4(c1512972b, this.A0B, heterogeneousMapA00, i);
            }
        } else {
            C1DO c1do = C1DO.A0A;
            MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) c4a5A03;
            if (!mobileConfigUnsafeContext.AcD(c1do, 72339781981113235L) && !mobileConfigUnsafeContext.AcD(c1do, 72340980275288300L)) {
            }
        }
        return new C196459No(fbUserSession, this.A0A, this.A0C, (C70O) interfaceC1518978u.AW9(C70O.class), c137236bs, (C72A) this.A08.getValue(), (C70N) interfaceC1518978u.AW9(C70N.class), (C70B) interfaceC1518978u.AW9(C70B.class), (AnonymousClass705) interfaceC1518978u.AW9(AnonymousClass705.class), this.A06, (C147186tn) interfaceC1518978u.AW9(C147186tn.class));
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x005f  */
    @Override // p000X.InterfaceC163917lH
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void render(C137236bs c137236bs, InterfaceC1518978u interfaceC1518978u, Capabilities capabilities) {
        int i;
        List list;
        C24750yX.A0G(c137236bs, 0);
        C24750yX.A0G(interfaceC1518978u, 1);
        C24750yX.A0G(capabilities, 2);
        if (this instanceof AnonymousClass721) {
            AnonymousClass721 anonymousClass721 = (AnonymousClass721) this;
            Integer numA00 = AnonymousClass721.A00(anonymousClass721, interfaceC1518978u);
            Integer num = anonymousClass721.A0F;
            if (num != null) {
                boolean z = num != numA00;
                boolean zA1U = AbstractC93754aD.A1U(!((C70x) interfaceC1518978u.AW9(C70x.class)).A01.isEmpty() ? 1 : 0, anonymousClass721.A0M ? 1 : 0);
                boolean zAreEqual = C24750yX.areEqual(anonymousClass721.A01, ((BWG) interfaceC1518978u.AW9(BWG.class)).A00);
                C186398pv c186398pv = ((AnonymousClass716) interfaceC1518978u.AW9(AnonymousClass716.class)).A00;
                if (c186398pv != null && (list = (List) c186398pv.A00) != null) {
                    i = 1;
                    if (list.isEmpty()) {
                    }
                    boolean zA1U2 = AbstractC93754aD.A1U(anonymousClass721.A0L ? 1 : 0, i);
                    boolean zA1U3 = AbstractC93754aD.A1U(anonymousClass721.A0K ? 1 : 0, AnonymousClass001.A1P(((C70F) interfaceC1518978u.AW9(C70F.class)).A06 ? 1 : 0, 1) ? 1 : 0);
                    if (!z) {
                    }
                    renderSync(c137236bs, interfaceC1518978u, capabilities);
                    return;
                }
                i = 0;
                boolean zA1U22 = AbstractC93754aD.A1U(anonymousClass721.A0L ? 1 : 0, i);
                boolean zA1U32 = AbstractC93754aD.A1U(anonymousClass721.A0K ? 1 : 0, AnonymousClass001.A1P(((C70F) interfaceC1518978u.AW9(C70F.class)).A06 ? 1 : 0, 1) ? 1 : 0);
                if (!z || !zAreEqual || zA1U || zA1U22 || zA1U32) {
                    renderSync(c137236bs, interfaceC1518978u, capabilities);
                    return;
                }
            }
        }
        this.A09.A11(A01(this.A01, capabilities, interfaceC1518978u, c137236bs));
    }

    @Override // p000X.InterfaceC163917lH
    public void renderSync(C137236bs c137236bs, InterfaceC1518978u interfaceC1518978u, Capabilities capabilities) {
        C24750yX.A0G(c137236bs, 0);
        C24750yX.A0G(interfaceC1518978u, 1);
        C24750yX.A0G(capabilities, 2);
        this.A09.A10(A01(this.A01, capabilities, interfaceC1518978u, c137236bs));
    }
}
