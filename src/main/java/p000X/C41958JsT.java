package p000X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.litho.LithoView;
import com.facebook.messaging.media.ephemeralmedia.viewer.gesture.EphemeralMediaViewerGestureContainer;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.orca.R;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoDataSource;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.facebook.video.player.RichVideoPlayer;
import com.facebook.video.plugins.LoadingSpinnerPlugin;
import com.facebook.video.plugins.common.VideoPlugin;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.JsT */
/* loaded from: classes8.dex */
public final class C41958JsT {
    public Context A00;
    public FrameLayout A01;
    public C0X0 A02;
    public FbUserSession A03;
    public CallerContext A04;
    public C0M4 A05;
    public C0M4 A06;
    public C0M4 A07;
    public C0M4 A08;
    public C0M4 A09;
    public C0M4 A0A;
    public C0M4 A0B;
    public C0M4 A0C;
    public C0M4 A0D;
    public C0M4 A0E;
    public C0M4 A0F;
    public LithoView A0G;
    public GJJ A0H;
    public C40629JLx A0I;
    public C40234J5x A0J;
    public EphemeralMediaViewerGestureContainer A0K;
    public C7TC A0L;
    public C7Sn A0M;
    public Message A0N;
    public ThreadSummary A0O;
    public InterfaceC44297KuI A0P;
    public InterfaceC162457il A0Q;
    public FbTextView A0R;
    public ImmutableList.Builder A0S;
    public ImmutableList.Builder A0T;
    public boolean A0U;

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0303  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A00(C41958JsT c41958JsT) {
        C7TC c7tc;
        FbTextView fbTextView;
        View view;
        String str;
        int iA05;
        int iA07;
        if (c41958JsT.A0J == null || (c7tc = c41958JsT.A0L) == null) {
            return;
        }
        boolean z = !C18O.A1Z(c7tc.A06, c7tc.A00);
        int i = 8;
        C0M4 c0m4 = c41958JsT.A0E;
        JZT jzt = (JZT) c0m4.get();
        if (z) {
            FbUserSession fbUserSession = c41958JsT.A03;
            C7TC c7tc2 = c41958JsT.A0L;
            jzt.A02(c7tc2.A00, c7tc2.A05.size(), c41958JsT.A0L.A00().A00);
            C40234J5x c40234J5x = c41958JsT.A0J;
            C40221J5k c40221J5kA00 = c41958JsT.A0L.A00();
            C5VO c5vo = c40221J5kA00.A02;
            try {
                if (c5vo == C5VO.A0G) {
                    MediaResource mediaResource = c40221J5kA00.A03;
                    J6V j6v = c40234J5x.A05;
                    if (j6v == null) {
                        C4MP c4mp = (C4MP) AbstractC272018e.A05(691);
                        Context context = c40234J5x.A00;
                        ViewGroup viewGroup = c40234J5x.A01;
                        CallerContext callerContext = c40234J5x.A03;
                        C40630JLy c40630JLy = new C40630JLy(c40234J5x);
                        AbstractC272018e.A0F(c4mp);
                        j6v = new J6V();
                        j6v.A08 = C271818c.A00(67301);
                        j6v.A07 = C271818c.A00(16397);
                        j6v.A09 = C271818c.A00(16440);
                        j6v.A06 = C271818c.A00(66543);
                        j6v.A02 = fbUserSession;
                        j6v.A00 = context;
                        j6v.A05 = AbstractC22352AkD.A0J(context, 114913);
                        C43961wV c43961wVA00 = C43961wV.A00((ViewStub) AbstractC07540Bh.A02(viewGroup, R.id._name_removed__res_0x7f0b1140));
                        c43961wVA00.A04();
                        j6v.A04 = (FbDraweeView) c43961wVA00.A01().requireViewById(R.id._name_removed__res_0x7f0b113d);
                        j6v.A01 = c43961wVA00.A01().requireViewById(R.id._name_removed__res_0x7f0b0cd0);
                        j6v.A03 = callerContext;
                        j6v.A0A = c40630JLy;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        AbstractC272018e.A0D();
                        c40234J5x.A05 = j6v;
                    }
                    j6v.A01.setVisibility(0);
                    FbDraweeView fbDraweeView = j6v.A04;
                    fbDraweeView.setVisibility(0);
                    C2CD c2cdA00 = C2CD.A00(mediaResource.A0F);
                    if (c2cdA00 != null) {
                        ((AbstractC41776JnM) j6v.A05.get()).A03 = c2cdA00;
                    }
                    C2F8 c2f8A01 = C2F8.A01(mediaResource.A0G);
                    int iA0I = AbstractC36435HSq.A0I(fbDraweeView.getResources());
                    C0M4 c0m42 = j6v.A08;
                    HTD htd = (HTD) c0m42.get();
                    if (iA0I == 1) {
                        iA05 = htd.A07();
                        iA07 = ((HTD) c0m42.get()).A05();
                    } else {
                        iA05 = htd.A05();
                        iA07 = ((HTD) c0m42.get()).A07();
                    }
                    c2f8A01.A06 = C8AF.A01(iA05, iA07);
                    AbstractC41776JnM abstractC41776JnM = (AbstractC41776JnM) j6v.A05.get();
                    abstractC41776JnM.A02 = c2f8A01.A04();
                    C37855Hyu c37855Hyu = (C37855Hyu) abstractC41776JnM;
                    ((AbstractC41776JnM) c37855Hyu).A01 = j6v.A03;
                    ((AbstractC41776JnM) c37855Hyu).A00 = new HzD(j6v, 0);
                    if (mediaResource.A02() == null) {
                        fbDraweeView.A05(c37855Hyu.A04());
                    } else {
                        C18N.A14(j6v.A07).execute(new RunnableC43093KXp(fbUserSession, c37855Hyu, j6v, mediaResource));
                    }
                    J4H j4h = c40234J5x.A06;
                    if (j4h != null) {
                        view = j4h.A02;
                        view.setVisibility(8);
                    }
                    C7Sn c7Sn = c41958JsT.A0M;
                    long j = c41958JsT.A0L.A00().A01;
                    C27628Cyu c27628Cyu = (C27628Cyu) AbstractC29061Hl.A06(c7Sn.A01, 69553);
                    C1083656w c1083656w = new C1083656w();
                    c1083656w.A08 = c27628Cyu.A00.A0P(c7Sn.A08);
                    str = c7Sn.A0A;
                    if (str != null) {
                        throw AnonymousClass001.A0O();
                    }
                    c1083656w.A08(str);
                    String strA0U = ((C78543ks) C273418w.A0D(c7Sn.A05)).A0U(C0RG.A0a, j);
                    C24750yX.A0C(strA0U);
                    c1083656w.A07(strA0U);
                    c1083656w.A05(AbstractC165627oS.A0o(c7Sn.A02));
                    c1083656w.A06(ImmutableList.m411of((Object) C109255Au.A01(AbstractC165617oR.A0D(c7Sn.A03).A0A(EnumC34131dQ.A2J, AbstractC165627oS.A0o(c7Sn.A02).AYk()), new DSL(c7Sn, 1), c7Sn.A09, -1)));
                    InterfaceC163557ke interfaceC163557keA00 = c1083656w.A00();
                    C24750yX.A0C(interfaceC163557keA00);
                    LithoView lithoView = c7Sn.A06;
                    C58H c58hA05 = C58G.A05(lithoView.A0A);
                    c58hA05.A2P(interfaceC163557keA00);
                    lithoView.A10(c58hA05.A2N());
                    if (c41958JsT.A0R.getVisibility() != 0) {
                        return;
                    } else {
                        fbTextView = c41958JsT.A0R;
                    }
                } else {
                    if (c5vo == C5VO.A0I) {
                        MediaResource mediaResource2 = c40221J5kA00.A03;
                        J4H j4h2 = c40234J5x.A06;
                        if (j4h2 == null) {
                            C4MP c4mp2 = (C4MP) AbstractC272018e.A05(692);
                            ViewGroup viewGroup2 = c40234J5x.A01;
                            Context context2 = c40234J5x.A00;
                            CallerContext callerContext2 = c40234J5x.A03;
                            AbstractC272018e.A0F(c4mp2);
                            j4h2 = new J4H();
                            C43961wV c43961wVA002 = C43961wV.A00((ViewStub) AbstractC07540Bh.A02(viewGroup2, R.id._name_removed__res_0x7f0b185d));
                            c43961wVA002.A04();
                            RichVideoPlayer richVideoPlayer = (RichVideoPlayer) c43961wVA002.A01();
                            j4h2.A02 = richVideoPlayer;
                            j4h2.A00 = context2;
                            j4h2.A01 = callerContext2;
                            richVideoPlayer.A0R(new LoadingSpinnerPlugin(context2));
                            richVideoPlayer.A0R(new VideoPlugin(context2));
                            richVideoPlayer.A0O(new PlayerOrigin(EnumC131616Hn.A1E, AbstractC22351AkC.A00(147)));
                            richVideoPlayer.A0K(C6I3.A09);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            AbstractC272018e.A0D();
                            c40234J5x.A06 = j4h2;
                        }
                        RichVideoPlayer richVideoPlayer2 = j4h2.A02;
                        richVideoPlayer2.setVisibility(0);
                        C6J1 c6j1 = new C6J1();
                        C45V c45v = new C45V();
                        Uri uri = mediaResource2.A0G;
                        Preconditions.checkNotNull(uri);
                        c45v.A03 = uri;
                        c45v.A04 = C4DM.A05;
                        c6j1.A0Z = new VideoDataSource(c45v);
                        AbstractC36439HSu.A1T(c6j1, uri);
                        c6j1.A26 = false;
                        c6j1.A27 = true;
                        C6J8 c6j8A0k = AbstractC36436HSr.A0k(fbUserSession, new VideoPlayerParams(c6j1));
                        c6j8A0k.A02(j4h2.A01);
                        richVideoPlayer2.A0P(c6j8A0k.A01());
                        EnumC105054wK enumC105054wK = EnumC105054wK.A24;
                        richVideoPlayer2.D1c(enumC105054wK, false);
                        richVideoPlayer2.ChJ(enumC105054wK);
                        c40234J5x.A04.A00();
                        J6V j6v2 = c40234J5x.A05;
                        if (j6v2 != null) {
                            j6v2.A04.setVisibility(8);
                            view = j6v2.A01;
                            view.setVisibility(8);
                        }
                    }
                    C7Sn c7Sn2 = c41958JsT.A0M;
                    long j2 = c41958JsT.A0L.A00().A01;
                    C27628Cyu c27628Cyu2 = (C27628Cyu) AbstractC29061Hl.A06(c7Sn2.A01, 69553);
                    C1083656w c1083656w2 = new C1083656w();
                    c1083656w2.A08 = c27628Cyu2.A00.A0P(c7Sn2.A08);
                    str = c7Sn2.A0A;
                    if (str != null) {
                    }
                }
            } catch (Throwable th) {
                AbstractC272018e.A0D();
                throw th;
            }
        } else {
            C7TC c7tc3 = c41958JsT.A0L;
            jzt.A02(c7tc3.A00, c7tc3.A05.size(), 6000L);
            ((JZT) c0m4.get()).A01();
            C40234J5x c40234J5x2 = c41958JsT.A0J;
            J6V j6v3 = c40234J5x2.A05;
            if (j6v3 != null) {
                j6v3.A04.setVisibility(8);
                j6v3.A01.setVisibility(8);
            }
            J4H j4h3 = c40234J5x2.A06;
            if (j4h3 != null) {
                j4h3.A02.setVisibility(8);
            }
            if (c41958JsT.A0R.getVisibility() != 8) {
                return;
            }
            fbTextView = c41958JsT.A0R;
            i = 0;
        }
        fbTextView.setVisibility(i);
    }

    public static void A01(C41958JsT c41958JsT) {
        C40234J5x c40234J5x;
        J4H j4h;
        if (c41958JsT.A0L != null) {
            ((JZT) c41958JsT.A0E.get()).A00();
            if (c41958JsT.A0L.A00().A02 != C5VO.A0I || (c40234J5x = c41958JsT.A0J) == null || (j4h = c40234J5x.A06) == null) {
                return;
            }
            j4h.A02.Cgd(EnumC105054wK.A2h);
        }
    }

    public static void A02(C41958JsT c41958JsT) {
        C40234J5x c40234J5x;
        J4H j4h;
        if (c41958JsT.A0L != null) {
            JZT jzt = (JZT) c41958JsT.A0E.get();
            if (jzt.A03 && jzt.A02 != null) {
                jzt.A01();
                jzt.A03 = false;
            }
            if (c41958JsT.A0L.A00().A02 != C5VO.A0I || (c40234J5x = c41958JsT.A0J) == null || (j4h = c40234J5x.A06) == null) {
                return;
            }
            j4h.A02.ChJ(EnumC105054wK.A2h);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x003f, code lost:
    
        if ((r2.A00 + 1) < r2.A05.size()) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A03(C41958JsT c41958JsT, boolean z) {
        EphemeralMediaViewerGestureContainer ephemeralMediaViewerGestureContainer;
        C7TC c7tc;
        int i;
        if (z) {
            c41958JsT.A07.get();
            if (C18N.A1X(C1CO.A0A(c41958JsT.A03), 36315765259249938L)) {
                C7TC c7tc2 = c41958JsT.A0L;
                if (c7tc2 != null) {
                    if (c7tc2.A00 + 1 >= c7tc2.A05.size()) {
                        c7tc = c41958JsT.A0L;
                        i = 0;
                    } else {
                        c7tc = c41958JsT.A0L;
                        i = c7tc.A00 + 1;
                    }
                }
                ephemeralMediaViewerGestureContainer = c41958JsT.A0K;
                if (ephemeralMediaViewerGestureContainer == null) {
                    EphemeralMediaViewerGestureContainer.A01(ephemeralMediaViewerGestureContainer, true);
                    return;
                }
                return;
            }
            C7TC c7tc3 = c41958JsT.A0L;
            if (c7tc3 != null) {
            }
            ephemeralMediaViewerGestureContainer = c41958JsT.A0K;
            if (ephemeralMediaViewerGestureContainer == null) {
            }
        }
        c7tc.A00 = i;
        A00(c41958JsT);
    }
}
