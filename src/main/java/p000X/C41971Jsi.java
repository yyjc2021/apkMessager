package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.media.viewer.communityhighlights.model.CommunityHighlightsMediaViewerArgs;
import com.facebook.messaging.media.viewer.sharedalbum.model.SharedAlbumMediaViewerArgs;
import com.facebook.messaging.media.viewer.theme.MediaViewerTheme;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.photos.service.MediaMessageItem;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.widget.FbImageView;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Jsi */
/* loaded from: classes8.dex */
public final class C41971Jsi {
    public Context A00;
    public Context A01;
    public View A02;
    public View A03;
    public View A04;
    public ViewStub A05;
    public ViewStub A06;
    public ViewStub A07;
    public ViewStub A08;
    public ViewStub A09;
    public ViewStub A0A;
    public ViewStub A0B;
    public ViewStub A0C;
    public ViewStub A0D;
    public Toolbar A0E;
    public C0X0 A0F;
    public FbUserSession A0G;
    public HTL A0H;
    public HTL A0I;
    public C273418w A0J;
    public C273418w A0K;
    public C273418w A0L;
    public C273418w A0M;
    public C273418w A0N;
    public C273418w A0O;
    public C273418w A0P;
    public C273418w A0Q;
    public C273418w A0R;
    public C273418w A0S;
    public C273418w A0T;
    public C273418w A0U;
    public C273418w A0V;
    public C273418w A0W;
    public C273418w A0X;
    public C273418w A0Y;
    public CommunityHighlightsMediaViewerArgs A0Z;
    public J57 A0a;
    public C40238J6b A0b;
    public InterfaceC44555Kyb A0c;
    public J58 A0d;
    public J6I A0e;
    public SharedAlbumMediaViewerArgs A0f;
    public MediaViewerTheme A0g;
    public InterfaceC44575Kyv A0h;
    public InterfaceC44575Kyv A0i;
    public InterfaceC44613KzX A0j;
    public C40263J7e A0k;
    public C40422JDr A0l;
    public C40235J5y A0m;
    public J59 A0n;
    public C40236J5z A0o;
    public C40222J5l A0p;
    public ThreadKey A0q;
    public ImmutableSet A0r;
    public Integer A0s;
    public String A0t;
    public boolean A0u;
    public boolean A0v;
    public boolean A0w;
    public boolean A0x;
    public boolean A0y;
    public boolean A0z;
    public boolean A10;
    public boolean A11;
    public boolean A12;
    public boolean A13;
    public boolean A14;
    public J3I A15;
    public String A16;

    public static final void A00(C41971Jsi c41971Jsi) {
        C0X0 c0x0 = c41971Jsi.A0F;
        if (c0x0 != null) {
            KCS kcs = new KCS(c41971Jsi);
            if (c41971Jsi.A14 && c41971Jsi.A0h == null && c41971Jsi.A0i == null) {
                View viewInflate = c41971Jsi.A0A.inflate();
                FbImageView fbImageView = (FbImageView) AbstractC07540Bh.A02(viewInflate, R.id._name_removed__res_0x7f0b1757);
                if (c41971Jsi.A0s == C0RG.A0N) {
                    C26107CSa c26107CSa = (C26107CSa) C273418w.A0D(c41971Jsi.A0R);
                    FbUserSession fbUserSession = c41971Jsi.A0G;
                    C24750yX.A0F(viewInflate);
                    int i = c41971Jsi.A0g.A02;
                    ThreadKey threadKey = c41971Jsi.A0q;
                    SharedAlbumMediaViewerArgs sharedAlbumMediaViewerArgs = c41971Jsi.A0f;
                    C29680DwZ c29680DwZ = new C29680DwZ(c41971Jsi, 20);
                    AbstractC93764aE.A13(fbUserSession, viewInflate, fbImageView);
                    C18P.A1K(threadKey, c0x0);
                    if (sharedAlbumMediaViewerArgs == null) {
                        throw AnonymousClass001.A0O();
                    }
                    KCP kcp = new KCP();
                    kcp.A03 = viewInflate;
                    kcp.A0F = fbImageView;
                    kcp.A01 = i;
                    kcp.A0D = threadKey;
                    kcp.A04 = c0x0;
                    kcp.A0B = sharedAlbumMediaViewerArgs;
                    kcp.A0G = c29680DwZ;
                    kcp.A05 = fbUserSession;
                    Context contextA0B = AbstractC93734aB.A0B(viewInflate);
                    kcp.A02 = contextA0B;
                    kcp.A08 = AbstractC165607oQ.A0M();
                    kcp.A06 = AbstractC22354AkF.A0U(contextA0B);
                    kcp.A09 = C273318u.A01(contextA0B, 67082);
                    kcp.A07 = C273318u.A00(83174);
                    kcp.A0A = C273318u.A01(contextA0B, 66735);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    kcp.A0C = new DOE(c0x0, fbUserSession, c26107CSa, sharedAlbumMediaViewerArgs, threadKey);
                    c41971Jsi.A0h = kcp;
                    DEk dEk = new DEk(kcp.A05, kcp);
                    View view = kcp.A03;
                    view.setVisibility(0);
                    view.setOnClickListener(dEk);
                    AbstractC36436HSr.A1H(kcp.A0F, EnumC34131dQ.A2o, AbstractC165617oR.A0D(kcp.A08), kcp.A01);
                    AbstractC36435HSq.A1S(view);
                } else {
                    C273418w.A0G(c41971Jsi.A0U);
                    FbUserSession fbUserSession2 = c41971Jsi.A0G;
                    ThreadKey threadKey2 = c41971Jsi.A0q;
                    int i2 = c41971Jsi.A0g.A02;
                    boolean z = !c41971Jsi.A10;
                    boolean z2 = c41971Jsi.A11;
                    C18Q.A0J(1, fbUserSession2, viewInflate, fbImageView, threadKey2);
                    C24750yX.A0G(c0x0, 5);
                    KCQ kcq = new KCQ();
                    kcq.A05 = fbUserSession2;
                    kcq.A02 = viewInflate;
                    kcq.A0H = fbImageView;
                    kcq.A0F = threadKey2;
                    kcq.A04 = c0x0;
                    kcq.A00 = i2;
                    kcq.A0L = z;
                    kcq.A0P = z2;
                    Context contextA0B2 = AbstractC93734aB.A0B(viewInflate);
                    kcq.A01 = contextA0B2;
                    kcq.A09 = C273318u.A00(82036);
                    kcq.A0A = AbstractC165607oQ.A0M();
                    kcq.A08 = C273518x.A00(68692);
                    kcq.A0C = C273318u.A01(contextA0B2, 68195);
                    kcq.A07 = C273518x.A00(147715);
                    kcq.A0D = C273318u.A00(83174);
                    kcq.A0B = C273318u.A01(contextA0B2, 81979);
                    kcq.A0I = ECI.A17();
                    kcq.A0M = true;
                    kcq.A0N = true;
                    kcq.A06 = AbstractC22354AkF.A0U(contextA0B2);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c41971Jsi.A0i = kcq;
                    ViewOnClickListenerC42219Jzc viewOnClickListenerC42219Jzc = new ViewOnClickListenerC42219Jzc(kcq.A05, kcq);
                    View view2 = kcq.A02;
                    view2.setVisibility(0);
                    view2.setOnClickListener(viewOnClickListenerC42219Jzc);
                    AbstractC36436HSr.A1H(kcq.A0H, EnumC34131dQ.A2o, AbstractC165617oR.A0D(kcq.A0A), kcq.A00);
                    AbstractC36435HSq.A1S(view2);
                    InterfaceC44575Kyv interfaceC44575Kyv = c41971Jsi.A0i;
                    C24750yX.A0F(interfaceC44575Kyv);
                    interfaceC44575Kyv.CyM(kcs);
                }
            }
            if (!c41971Jsi.A0z && c41971Jsi.A0m == null) {
                View viewInflate2 = c41971Jsi.A09.inflate();
                FbImageView fbImageView2 = (FbImageView) AbstractC07540Bh.A02(viewInflate2, R.id._name_removed__res_0x7f0b1750);
                C273418w.A0G(c41971Jsi.A0T);
                FbUserSession fbUserSession3 = c41971Jsi.A0G;
                int i3 = c41971Jsi.A0g.A02;
                ThreadKey threadKey3 = c41971Jsi.A0q;
                C18Q.A0W(fbUserSession3, viewInflate2, fbImageView2);
                C24750yX.A0G(threadKey3, 5);
                C40235J5y c40235J5y = new C40235J5y();
                c40235J5y.A02 = fbUserSession3;
                c40235J5y.A01 = viewInflate2;
                c40235J5y.A06 = fbImageView2;
                c40235J5y.A00 = i3;
                c40235J5y.A05 = threadKey3;
                c40235J5y.A03 = AbstractC165607oQ.A0M();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c41971Jsi.A0m = c40235J5y;
                viewInflate2.setOnClickListener(new ViewOnClickListenerC42205JzO(c40235J5y));
                AbstractC36436HSr.A1H(c40235J5y.A06, EnumC34131dQ.A5W, AbstractC165617oR.A0D(c40235J5y.A03), c40235J5y.A00);
                AbstractC36435HSq.A1S(viewInflate2);
                C40235J5y c40235J5y2 = c41971Jsi.A0m;
                C24750yX.A0F(c40235J5y2);
                c40235J5y2.A04 = kcs;
            }
            if (!c41971Jsi.A0y && c41971Jsi.A0e == null) {
                View viewInflate3 = c41971Jsi.A08.inflate();
                FbImageView fbImageView3 = (FbImageView) AbstractC07540Bh.A02(viewInflate3, R.id._name_removed__res_0x7f0b1748);
                C273418w.A0G(c41971Jsi.A0Q);
                C24750yX.A0F(viewInflate3);
                int i4 = c41971Jsi.A0g.A02;
                ThreadKey threadKey4 = c41971Jsi.A0q;
                C24750yX.A0I(viewInflate3, fbImageView3);
                C24750yX.A0G(threadKey4, 3);
                J6I j6i = new J6I();
                j6i.A01 = viewInflate3;
                j6i.A07 = fbImageView3;
                j6i.A00 = i4;
                j6i.A06 = threadKey4;
                j6i.A04 = AbstractC165607oQ.A0M();
                j6i.A03 = C273318u.A00(83174);
                j6i.A02 = C273318u.A01(AbstractC93734aB.A0B(viewInflate3), 68195);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c41971Jsi.A0e = j6i;
                ViewOnClickListenerC42203JzM viewOnClickListenerC42203JzM = new ViewOnClickListenerC42203JzM(j6i);
                View view3 = j6i.A01;
                view3.setOnClickListener(viewOnClickListenerC42203JzM);
                AbstractC36436HSr.A1H(j6i.A07, EnumC34131dQ.A5f, AbstractC165617oR.A0D(j6i.A04), j6i.A00);
                AbstractC36435HSq.A1S(view3);
                J6I j6i2 = c41971Jsi.A0e;
                C24750yX.A0F(j6i2);
                j6i2.A05 = kcs;
            }
            ThreadKey threadKey5 = c41971Jsi.A0q;
            if (!ThreadKey.A0k(threadKey5) && !c41971Jsi.A0x && c41971Jsi.A0o == null) {
                View viewInflate4 = c41971Jsi.A0C.inflate();
                FbImageView fbImageView4 = (FbImageView) AbstractC07540Bh.A02(viewInflate4, R.id._name_removed__res_0x7f0b175a);
                C273418w.A0G(c41971Jsi.A0W);
                FbUserSession fbUserSession4 = c41971Jsi.A0G;
                int i5 = c41971Jsi.A0g.A02;
                C18Q.A0W(fbUserSession4, viewInflate4, fbImageView4);
                C24750yX.A0G(threadKey5, 5);
                C40236J5z c40236J5z = new C40236J5z();
                c40236J5z.A02 = fbUserSession4;
                c40236J5z.A01 = viewInflate4;
                c40236J5z.A06 = fbImageView4;
                c40236J5z.A00 = i5;
                c40236J5z.A05 = threadKey5;
                c40236J5z.A03 = AbstractC165607oQ.A0M();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c41971Jsi.A0o = c40236J5z;
                viewInflate4.setOnClickListener(new ViewOnClickListenerC42206JzP(c40236J5z));
                AbstractC36436HSr.A1H(c40236J5z.A06, EnumC34131dQ.A2q, AbstractC165617oR.A0D(c40236J5z.A03), c40236J5z.A00);
                AbstractC36435HSq.A1S(viewInflate4);
                C40236J5z c40236J5z2 = c41971Jsi.A0o;
                C24750yX.A0F(c40236J5z2);
                c40236J5z2.A04 = kcs;
            }
            if (c41971Jsi.A0x && c41971Jsi.A0p == null) {
                FbUserSession fbUserSession5 = c41971Jsi.A0G;
                if (C18N.A1X(C1CO.A08(), 36323023756218108L)) {
                    View viewInflate5 = c41971Jsi.A0D.inflate();
                    FbImageView fbImageView5 = (FbImageView) AbstractC07540Bh.A02(viewInflate5, R.id._name_removed__res_0x7f0b175c);
                    C273418w.A0G(c41971Jsi.A0X);
                    int i6 = c41971Jsi.A0g.A02;
                    C18Q.A0W(fbUserSession5, viewInflate5, fbImageView5);
                    C40222J5l c40222J5l = new C40222J5l();
                    c40222J5l.A02 = fbUserSession5;
                    c40222J5l.A01 = viewInflate5;
                    c40222J5l.A05 = fbImageView5;
                    c40222J5l.A00 = i6;
                    c40222J5l.A03 = AbstractC165607oQ.A0M();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c41971Jsi.A0p = c40222J5l;
                    viewInflate5.setOnClickListener(new ViewOnClickListenerC42207JzQ(c40222J5l));
                    AbstractC36436HSr.A1H(c40222J5l.A05, EnumC34131dQ.A4V, AbstractC165617oR.A0D(c40222J5l.A03), c40222J5l.A00);
                    AbstractC36435HSq.A1S(viewInflate5);
                    viewInflate5.setVisibility(0);
                    C40222J5l c40222J5l2 = c41971Jsi.A0p;
                    C24750yX.A0F(c40222J5l2);
                    c40222J5l2.A04 = kcs;
                }
            }
        }
    }

    public static final boolean A01(C41971Jsi c41971Jsi) {
        return (C18N.A1V(new C1DO().A02(), C1CO.A08(), 36316448160164975L) || !c41971Jsi.A0z) && ((C81463qK) C273418w.A0D(c41971Jsi.A0M)).A0C(C6HV.A0B) && !c41971Jsi.A0r.contains(EnumC84593wU.A0F);
    }

    public static final boolean A02(C41971Jsi c41971Jsi, MediaMessageItem mediaMessageItem) {
        Message messageAzZ;
        if (c41971Jsi.A0s != C0RG.A0N && (messageAzZ = mediaMessageItem.AzZ()) != null && !C2A7.A0n(messageAzZ)) {
            String str = mediaMessageItem.Ayd().A0y;
            if (str != null) {
                c41971Jsi.A16 = str;
            }
            String str2 = c41971Jsi.A16;
            if (str2 == null || (!str2.equals(EnumC118355hZ.A02.value) && !str2.equals(EnumC118355hZ.A08.value))) {
                C5VO c5vo = mediaMessageItem.Ayd().A0R;
                if (c5vo == C5VO.A0G) {
                    return true;
                }
                if (c5vo == C5VO.A0I) {
                    C273418w.A0G(c41971Jsi.A0P);
                    if (C18N.A1X(C1CO.A0B(c41971Jsi.A0G, 0), 36320811846157167L)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final boolean A03(C41971Jsi c41971Jsi, MediaMessageItem mediaMessageItem, Capabilities capabilities) {
        Message messageAzZ;
        C81553qT c81553qT = (C81553qT) C273418w.A0D(c41971Jsi.A0S);
        FbUserSession fbUserSession = c41971Jsi.A0G;
        if (c81553qT.A00(fbUserSession) && ((capabilities == null || capabilities.A00(280)) && !AbstractC41818JoB.A01(fbUserSession, mediaMessageItem))) {
            AbstractC165617oR.A19(c41971Jsi.A0N, fbUserSession, 0);
            if (!C18N.A1X(C1CO.A03(), 72340937326401722L) && !c41971Jsi.A0q.A15() && (messageAzZ = mediaMessageItem.AzZ()) != null) {
                C273418w.A0G(c41971Jsi.A0L);
                if (C2A7.A0B(fbUserSession, messageAzZ)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Finally extract failed */
    public final void A04() throws Resources.NotFoundException {
        C0X0 c0x0;
        ThreadKey threadKey = this.A0q;
        Toolbar toolbar = this.A0E;
        Context context = this.A01;
        MediaViewerTheme mediaViewerTheme = this.A0g;
        int i = mediaViewerTheme.A01;
        int i2 = mediaViewerTheme.A02;
        String str = this.A0t;
        Integer numValueOf = Integer.valueOf(AbstractC165627oS.A0o(this.A0Y).B7S());
        C18Q.A0W(threadKey, toolbar, context);
        C40263J7e c40263J7e = new C40263J7e();
        c40263J7e.A05 = threadKey;
        c40263J7e.A03 = toolbar;
        c40263J7e.A02 = context;
        c40263J7e.A00 = i;
        c40263J7e.A01 = i2;
        c40263J7e.A07 = str;
        c40263J7e.A06 = numValueOf;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0k = c40263J7e;
        FbUserSession fbUserSession = this.A0G;
        c40263J7e.A00();
        C40263J7e c40263J7e2 = this.A0k;
        C24750yX.A0F(c40263J7e2);
        c40263J7e2.A04 = new JMS(this);
        View view = this.A02;
        C24750yX.A0G(view, 2);
        J3I j3i = new J3I();
        j3i.A00 = view;
        j3i.A01 = threadKey;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A15 = j3i;
        if (view.getVisibility() == 0) {
            J3I j3i2 = this.A15;
            C24750yX.A0F(j3i2);
            View view2 = j3i2.A00;
            view2.setVisibility(view2.getVisibility() == 0 ? 8 : 0);
        }
        View view3 = this.A04;
        AbstractC07540Bh.A02(view3, R.id._name_removed__res_0x7f0b1760).setVisibility(8);
        if (C272118f.A01(131141) != C02P.A0j && C272118f.A01(131141) != C02P.A0G && ((((C34331dm) C273418w.A0D(this.A0J)).A03(fbUserSession, 45) || ((C40851JVd) C273418w.A0D(this.A0O)).A00(fbUserSession)) && (c0x0 = this.A0F) != null)) {
            if (this.A12) {
                ViewStub viewStub = (ViewStub) AbstractC07540Bh.A02(view3, R.id._name_removed__res_0x7f0b0ece);
                if (this.A0s == C0RG.A0j) {
                    FrameLayout.LayoutParams layoutParamsA0a = AbstractC36437HSs.A0a();
                    layoutParamsA0a.gravity = 85;
                    layoutParamsA0a.setMargins(0, 0, 0, 130);
                    viewStub.setLayoutParams(layoutParamsA0a);
                }
                HTL htl = this.A0H;
                Context context2 = this.A00;
                View viewInflate = viewStub.inflate();
                boolean z = this.A13;
                AbstractC272018e.A0F(htl);
                try {
                    C24750yX.A0G(context2, 1);
                    C18O.A1M(viewInflate, 2, c0x0);
                    C24750yX.A0G(fbUserSession, 7);
                    C40238J6b c40238J6b = new C40238J6b();
                    c40238J6b.A00 = context2;
                    c40238J6b.A01 = viewInflate;
                    c40238J6b.A0C = threadKey;
                    c40238J6b.A05 = c0x0;
                    c40238J6b.A0D = z;
                    c40238J6b.A06 = fbUserSession;
                    c40238J6b.A08 = C273318u.A00(82036);
                    c40238J6b.A0A = AbstractC165607oQ.A0M();
                    c40238J6b.A09 = C273318u.A01(context2, 66203);
                    c40238J6b.A03 = AbstractC36435HSq.A0l(viewInflate, R.id._name_removed__res_0x7f0b0ed4);
                    c40238J6b.A02 = (ImageView) AbstractC07540Bh.A02(viewInflate, R.id._name_removed__res_0x7f0b0ed2);
                    c40238J6b.A07 = C273318u.A01(context2, 66203);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC272018e.A0D();
                    this.A0b = c40238J6b;
                    if (c40238J6b.A04 == null) {
                        GQ3 gq3 = (GQ3) AbstractC272018e.A05(68400);
                        ImageView imageView = c40238J6b.A02;
                        if (imageView == null) {
                            throw AnonymousClass001.A0O();
                        }
                        EOX eoxA01 = gq3.A01(imageView, AbstractC165627oS.A0o(c40238J6b.A09));
                        c40238J6b.A04 = eoxA01;
                        C273418w.A0G(c40238J6b.A08);
                        ThreadKey threadKey2 = c40238J6b.A0C;
                        C37365Hoo c37365HooA02 = eoxA01.A02();
                        K2O k2o = eoxA01.A04;
                        c37365HooA02.inflate(R.menu._name_removed__res_0x7f0f0006, k2o);
                        MenuItem menuItemFindItem = k2o.findItem(R.id._name_removed__res_0x7f0b08f4);
                        if (menuItemFindItem != null) {
                            menuItemFindItem.getOrder();
                        }
                        if (c40238J6b.A0D) {
                            k2o.removeItem(R.id._name_removed__res_0x7f0b145f);
                        }
                        if (ThreadKey.A0k(threadKey2)) {
                            k2o.removeItem(R.id._name_removed__res_0x7f0b1385);
                        }
                        k2o.removeItem(R.id._name_removed__res_0x7f0b073c);
                        k2o.removeItem(R.id._name_removed__res_0x7f0b00b1);
                        MenuItem menuItemFindItem2 = k2o.findItem(R.id._name_removed__res_0x7f0b0a6c);
                        if (menuItemFindItem2 != null) {
                            menuItemFindItem2.setTitle(ECG.A0v(c40238J6b.A00, 2132025394));
                        }
                        MenuItem menuItemFindItem3 = k2o.findItem(R.id._name_removed__res_0x7f0b08f4);
                        if (menuItemFindItem3 != null) {
                            menuItemFindItem3.setTitle(ECG.A0v(c40238J6b.A00, 2132025393));
                        }
                        MenuItem menuItemFindItem4 = k2o.findItem(R.id._name_removed__res_0x7f0b1385);
                        if (menuItemFindItem4 != null) {
                            menuItemFindItem4.setTitle(ECG.A0v(c40238J6b.A00, 2132025397));
                        }
                        MenuItem menuItemFindItem5 = k2o.findItem(R.id._name_removed__res_0x7f0b145f);
                        if (menuItemFindItem5 != null) {
                            menuItemFindItem5.setTitle(ECG.A0v(c40238J6b.A00, 2132025399));
                        }
                        eoxA01.A01 = new K29(c40238J6b, 1);
                    }
                    ViewOnClickListenerC42201JzK viewOnClickListenerC42201JzK = new ViewOnClickListenerC42201JzK(c40238J6b);
                    View view4 = c40238J6b.A01;
                    view4.setVisibility(0);
                    view4.setOnClickListener(viewOnClickListenerC42201JzK);
                    EnumC34131dQ enumC34131dQ = EnumC34131dQ.A2l;
                    ImageView imageView2 = c40238J6b.A02;
                    AbstractC36436HSr.A1H(imageView2, enumC34131dQ, AbstractC165617oR.A0D(c40238J6b.A0A), AbstractC165627oS.A0o(c40238J6b.A07).BOc());
                    if (c40238J6b.A03.getText().length() > 8) {
                        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) AbstractC36437HSs.A0Y(imageView2);
                        layoutParams.gravity = 3;
                        imageView2.setLayoutParams(layoutParams);
                    }
                    AbstractC36435HSq.A1S(view4);
                    C40238J6b c40238J6b2 = this.A0b;
                    C24750yX.A0F(c40238J6b2);
                    c40238J6b2.A0B = new KCR(this);
                } catch (Throwable th) {
                    AbstractC272018e.A0D();
                    throw th;
                }
            }
            if (this.A0s == C0RG.A0j) {
                LithoView lithoView = (LithoView) AbstractC07540Bh.A02(this.A06.inflate(), R.id._name_removed__res_0x7f0b02c2);
                MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(this.A0Y);
                CommunityHighlightsMediaViewerArgs communityHighlightsMediaViewerArgs = this.A0Z;
                AbstractC22357AkI.A1T(fbUserSession, migColorSchemeA0o, 2);
                C24244Bcf c24244Bcf = new C24244Bcf();
                c24244Bcf.A00 = fbUserSession;
                c24244Bcf.A02 = migColorSchemeA0o;
                c24244Bcf.A01 = communityHighlightsMediaViewerArgs;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                lithoView.A11(c24244Bcf);
            }
            A00(this);
        }
        if (this.A13) {
            return;
        }
        if (this.A12 && ((C34331dm) C273418w.A0D(this.A0J)).A03(fbUserSession, 12)) {
            View viewInflate2 = this.A05.inflate();
            TextView textViewA0l = AbstractC36435HSq.A0l(viewInflate2, R.id._name_removed__res_0x7f0b0160);
            FbImageView fbImageView = (FbImageView) AbstractC07540Bh.A02(viewInflate2, R.id._name_removed__res_0x7f0b015e);
            C273418w.A0G(this.A0K);
            C24750yX.A0G(fbUserSession, 1);
            AbstractC93764aE.A0k(2, viewInflate2, fbImageView, textViewA0l);
            J57 j57 = new J57();
            j57.A02 = fbUserSession;
            j57.A00 = viewInflate2;
            j57.A03 = fbImageView;
            j57.A01 = textViewA0l;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A0a = j57;
            K09.A01(viewInflate2, this, 89);
            AbstractC36436HSr.A1H(j57.A03, EnumC34131dQ.A7I, AbstractC93754aD.A0O(), AbstractC36439HSu.A0W(viewInflate2).AYk());
            if (A01(this)) {
                View viewInflate3 = this.A0B.inflate();
                TextView textViewA0l2 = AbstractC36435HSq.A0l(viewInflate3, R.id._name_removed__res_0x7f0b1758);
                C273418w.A0G(this.A0V);
                AbstractC22357AkI.A1T(viewInflate3, textViewA0l2, 2);
                J59 j59 = new J59();
                j59.A01 = viewInflate3;
                j59.A02 = textViewA0l2;
                j59.A03 = C273518x.A00(16469);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                this.A0n = j59;
                K09 k09A00 = K09.A00(this, 90);
                j59.A00 = k09A00;
                j59.A01.setOnClickListener(k09A00);
                TextView textView = j59.A02;
                CharSequence text = textView.getText();
                if (text != null) {
                    String upperCase = text.toString().toUpperCase(((C1D3) C273418w.A0D(j59.A03)).A04());
                    C24750yX.A0C(upperCase);
                    textView.setText(upperCase);
                }
            }
        }
        if (A01(this)) {
            View viewInflate4 = this.A07.inflate();
            TextView textViewA0l3 = AbstractC36435HSq.A0l(viewInflate4, R.id._name_removed__res_0x7f0b12db);
            ImageView imageView3 = (ImageView) AbstractC07540Bh.A02(viewInflate4, R.id._name_removed__res_0x7f0b12d4);
            AbstractC272018e.A0F(this.A0I);
            AbstractC22357AkI.A1T(imageView3, textViewA0l3, 2);
            J58 j58 = new J58();
            j58.A00 = imageView3;
            j58.A01 = textViewA0l3;
            j58.A02 = AbstractC165607oQ.A0M();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A0D();
            this.A0d = j58;
            ViewOnClickListenerC42202JzL viewOnClickListenerC42202JzL = new ViewOnClickListenerC42202JzL(j58);
            ImageView imageView4 = j58.A00;
            imageView4.setOnClickListener(viewOnClickListenerC42202JzL);
            TextView textView2 = j58.A01;
            textView2.setOnClickListener(viewOnClickListenerC42202JzL);
            AbstractC36436HSr.A1G(imageView4, EnumC34131dQ.A5V, AbstractC165617oR.A0D(j58.A02));
            int dimensionPixelOffset = imageView4.getResources().getDimensionPixelOffset(C01882._name_removed__res_0x7f190004);
            imageView4.setPadding(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
            if (textView2.getText().length() > 8) {
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) AbstractC36437HSs.A0Y(imageView4);
                layoutParams2.gravity = 5;
                imageView4.setLayoutParams(layoutParams2);
            }
            J58 j582 = this.A0d;
            C24750yX.A0F(j582);
            j582.A03 = new JMR(this);
        }
    }

    public final void A05(MediaViewerTheme mediaViewerTheme) {
        C40263J7e c40263J7e = this.A0k;
        if (c40263J7e != null) {
            C24750yX.A0G(this.A0G, 0);
            c40263J7e.A01 = mediaViewerTheme.A02;
            c40263J7e.A00 = mediaViewerTheme.A01;
            c40263J7e.A00();
        }
        InterfaceC44575Kyv interfaceC44575Kyv = this.A0i;
        if (interfaceC44575Kyv != null) {
            interfaceC44575Kyv.DID(mediaViewerTheme.A02);
        }
        C40236J5z c40236J5z = this.A0o;
        if (c40236J5z != null) {
            c40236J5z.A06.setColorFilter(mediaViewerTheme.A02);
        }
        C40235J5y c40235J5y = this.A0m;
        if (c40235J5y != null) {
            c40235J5y.A06.setColorFilter(mediaViewerTheme.A02);
        }
        InterfaceC44575Kyv interfaceC44575Kyv2 = this.A0h;
        if (interfaceC44575Kyv2 != null) {
            interfaceC44575Kyv2.DID(mediaViewerTheme.A02);
        }
        C40222J5l c40222J5l = this.A0p;
        if (c40222J5l != null) {
            c40222J5l.A05.setColorFilter(mediaViewerTheme.A02);
        }
    }
}
