package p000X;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.litho.LithoView;
import com.facebook.messaging.aibot.aiplugins.search.activity.AISearchSourceBottomSheetActivity;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.rtc.incall.impl.coplay.views.CoplayContainerConstraintView;
import com.facebook.messaging.rtc.incall.impl.coplay.views.CoplayPlayerView;
import com.facebook.messaging.rtc.incall.impl.coplay.views.CoplayProgressView;
import com.facebook.messaging.rtc.links.p066ui.dialog.RoomDialogFragment;
import com.facebook.messaging.rtc.meetups.speakeasy.model.CallLinkParticipant;
import com.facebook.messaging.sharedalbum.bottomsheet.SharedAlbumBottomSheetFragment;
import com.facebook.messaging.sharedalbum.nux.SharedAlbumNuxFragment;
import com.facebook.messaging.sharedcontent.plugins.advancedcryptomedia.tabcontent.AdvancedCryptoSharedMediaTabContentImplementation;
import com.facebook.messaging.sharedcontent.tlccontroller.TlcOpenThreadMediaGalleryActivity;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.quicksilver.webviewprocess.QuicksilverMainProcessWebView;
import com.facebook.rsys.log.gen.RslogApi;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import com.facebook.xapp.messaging.threadview.model.xma.citations.AISearchSource;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.AnI */
/* loaded from: classes6.dex */
public final class C22538AnI extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f959$t;
    public final Object A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22538AnI(int i, Object obj, Object obj2) {
        super(1);
        this.f959$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    public static C49332Fj A00(Object obj, Object obj2, int i) {
        return new C49332Fj(new C22538AnI(i, obj, obj2));
    }

    private final void A01(ThreadKey threadKey) {
        C24750yX.A0G(threadKey, 0);
        AbstractC272018e.A05(83203);
        Context contextA00 = C41681s6.A00(((AdvancedCryptoSharedMediaTabContentImplementation) this.A01).A0A);
        C79 c79 = new C79();
        c79.A00 = contextA00;
        c79.A01 = threadKey;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC22352AkD.A1V(this.A00, c79);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:384:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:492:0x0828 A[PHI: r0 r1
      0x0828: PHI (r0v265 X.S2B) = (r0v35 X.S2B), (r0v269 X.S2B) binds: [B:491:0x0826, B:335:0x0019] A[DONT_GENERATE, DONT_INLINE]
      0x0828: PHI (r1v202 android.view.View) = (r1v72 android.view.View), (r1v204 android.view.View) binds: [B:491:0x0826, B:335:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:557:0x09a4  */
    /* JADX WARN: Removed duplicated region for block: B:564:0x09b9  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        HT4 ht4A0J;
        boolean z;
        String strA0v;
        HT4 ht4A0J2;
        HT4 ht4A0J3;
        Long lA01;
        HT4 ht4A0J4;
        HT4 ht4A0J5;
        HT4 ht4A0O;
        HT4 ht4A0J6;
        HT4 ht4;
        String strA0m;
        String strA0z;
        HT4 ht42;
        HT4 ht4A0J7;
        HT4 ht4A0K;
        boolean z2;
        View viewA00;
        S2B s2b;
        C27792D4l c27792D4lA00;
        EnumC26023CNx enumC26023CNx;
        CoplayContainerConstraintView coplayContainerConstraintView;
        CoplayPlayerView coplayPlayerView;
        QuicksilverMainProcessWebView quicksilverMainProcessWebView;
        LithoView lithoView;
        CoplayPlayerView coplayPlayerView2;
        HRI hri;
        List list;
        Context contextA00;
        Intent intentA0E;
        Object objA01;
        FbUserSession fbUserSession;
        EFT eft;
        C44811xz c44811xz;
        FbUserSession fbUserSession2;
        EFT eft2;
        C44811xz c44811xz2;
        String strA0v2;
        C24823Bm0 c24823Bm0;
        InterfaceC881248q interfaceC881248q;
        boolean z3;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm;
        MailboxFutureImpl mailboxFutureImplA06;
        MailboxCallback c59118TiV;
        Object obj2 = obj;
        switch (this.f959$t) {
            case 0:
                viewA00 = AbstractC165617oR.A0F(obj2).A00();
                s2b = ((C31906EvX) this.A01).A01;
                if (s2b != null) {
                    s2b.onClick(viewA00);
                }
                return C0Es.A00;
            case 1:
                viewA00 = AbstractC165617oR.A0F(obj2).A00();
                s2b = ((C31884EvB) this.A01).A00;
                if (s2b != null) {
                }
                return C0Es.A00;
            case 2:
                C47934Mql.A00("Face Expression Fitting Version", AbstractC93754aD.A0s(obj2));
                return C0Es.A00;
            case 3:
                C27090Coh c27090Coh = (C27090Coh) obj2;
                C24750yX.A0G(c27090Coh, 0);
                Cn4 cn4 = ((C24130Bap) this.A01).A01;
                boolean z4 = c27090Coh.A01;
                C176248Ks c176248Ks = cn4.A00;
                c176248Ks.A0O = z4;
                c27792D4lA00 = C22539AnJ.A00(c176248Ks);
                c27792D4lA00.A01 = EnumC26023CNx.A01;
                c27792D4lA00.A00 = CO3.A0C;
                c27792D4lA00.A01();
                return C0Es.A00;
            case 4:
                c27792D4lA00 = AbstractC22358AkJ.A0c().A03(((C24130Bap) this.A01).A00);
                enumC26023CNx = EnumC26023CNx.A01;
                c27792D4lA00.A01 = enumC26023CNx;
                c27792D4lA00.A01();
                return C0Es.A00;
            case 5:
                C4b5 c4b5A0F = AbstractC165617oR.A0F(obj2);
                C176248Ks c176248Ks2 = ((C24131Baq) this.A01).A01;
                c4b5A0F.A00();
                c176248Ks2.A0c(null);
                return C0Es.A00;
            case 6:
                C25218BsV c25218BsV = (C25218BsV) this.A01;
                InterfaceC881248q interfaceC881248q2 = (InterfaceC881248q) this.A00;
                long j = C25218BsV.A07;
                C176248Ks c176248Ks3 = c25218BsV.A01;
                Context contextA08 = AbstractC22356AkH.A08(interfaceC881248q2);
                if (C176248Ks.A02(c176248Ks3).A03 == C0RG.A00) {
                    C176248Ks.A02(c176248Ks3).A07(C0RG.A01);
                    c27792D4lA00 = C176248Ks.A00(c176248Ks3).A02(CO6.A0O, c176248Ks3.A04);
                    enumC26023CNx = EnumC26023CNx.A0A;
                } else {
                    Activity activityA04 = C0DE.A04(contextA08);
                    if (activityA04 != null) {
                        C27792D4l c27792D4lA03 = C176248Ks.A00(c176248Ks3).A03(c176248Ks3.A04);
                        c27792D4lA03.A01 = EnumC26023CNx.A09;
                        c27792D4lA03.A01();
                        C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(AbstractC41929Jru.A01(contextA08));
                        I0d i0dA0Q = JCH.A00(c41681s6A0L).A0Q(ImmutableList.m410of());
                        I11 i11A00 = JCG.A00(c41681s6A0L);
                        i11A00.A0q(2132020988);
                        i0dA0Q.A00 = new C40600JKr(i11A00);
                        I1E i1eA00 = JCF.A00(c41681s6A0L);
                        i1eA00.A0r(2132020988);
                        I1Q i1qA00 = JCI.A00(c41681s6A0L);
                        i1qA00.A0q(SY2.ABu);
                        C40117J1g c40117J1g = new C40117J1g();
                        c40117J1g.A00 = i1qA00;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        i1eA00.A03 = c40117J1g;
                        i1eA00.A02 = DFH.A01(c176248Ks3, 117);
                        i1eA00.A01 = 2;
                        i0dA0Q.A02.add((Object) new C40599JKq(i1eA00));
                        I1E i1eA002 = JCF.A00(c41681s6A0L);
                        i1eA002.A0r(2132020976);
                        I1Q i1qA002 = JCI.A00(c41681s6A0L);
                        i1qA002.A0q(SY2.AB4);
                        C40117J1g c40117J1g2 = new C40117J1g();
                        c40117J1g2.A00 = i1qA002;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        i1eA002.A03 = c40117J1g2;
                        i1eA002.A02 = DFI.A01(contextA08, c176248Ks3, 56);
                        i1eA002.A01 = 2;
                        i0dA0Q.A02.add((Object) new C40599JKq(i1eA002));
                        JYR jyrA00 = AbstractC41811Jo4.A00(c41681s6A0L);
                        jyrA00.A01 = activityA04;
                        jyrA00.A0C = i0dA0Q;
                        jyrA00.A06 = DIS.A00;
                        jyrA00.A01(CallerContext.A0B(AbstractC165597oP.A00(129))).A02();
                        return C0Es.A00;
                    }
                    boolean zA0A = C176248Ks.A02(c176248Ks3).A0A();
                    DBU dbu = new DBU(4, c176248Ks3, zA0A);
                    DBU dbu2 = new DBU(3, c176248Ks3, zA0A);
                    C22539AnJ c22539AnJA00 = C176248Ks.A00(c176248Ks3);
                    FbUserSession fbUserSession3 = c176248Ks3.A04;
                    C27792D4l c27792D4lA02 = c22539AnJA00.A02(CO6.A01, fbUserSession3);
                    c27792D4lA02.A00 = CO3.A0G;
                    c27792D4lA02.A01();
                    boolean zA0A2 = C176248Ks.A02(c176248Ks3).A0A();
                    MigColorScheme migColorScheme = c176248Ks3.A0M;
                    if (zA0A2) {
                        C24750yX.A0G(fbUserSession3, 0);
                        boolean zA1Z = AbstractC22357AkI.A1Z(migColorScheme);
                        C23061AwO c23061AwOA00 = C23061AwO.A00(contextA08, migColorScheme);
                        c23061AwOA00.A0M(2132020985);
                        c23061AwOA00.A05(2132020984);
                        c23061AwOA00.A0B(dbu2, 2132020996);
                        c23061AwOA00.A0D(dbu, 2132020983);
                        DialogInterfaceC37358Hog dialogInterfaceC37358HogA0L = c23061AwOA00.A0L();
                        dialogInterfaceC37358HogA0L.setOnShowListener(new DDL(zA1Z ? 1 : 0, dialogInterfaceC37358HogA0L, migColorScheme, zA1Z));
                        dialogInterfaceC37358HogA0L.show();
                        c27792D4lA00 = C176248Ks.A00(c176248Ks3).A03(fbUserSession3);
                        enumC26023CNx = EnumC26023CNx.A03;
                    } else {
                        C24750yX.A0H(fbUserSession3, 0, migColorScheme);
                        C23061AwO c23061AwOA002 = C23061AwO.A00(contextA08, migColorScheme);
                        c23061AwOA002.A0M(2132020990);
                        c23061AwOA002.A05(2132020989);
                        c23061AwOA002.A0B(dbu2, 2132020996);
                        c23061AwOA002.A0D(dbu, 2132020988);
                        DialogInterfaceC37358Hog dialogInterfaceC37358HogA0L2 = c23061AwOA002.A0L();
                        dialogInterfaceC37358HogA0L2.setOnShowListener(new DDL(1, dialogInterfaceC37358HogA0L2, migColorScheme, false));
                        dialogInterfaceC37358HogA0L2.show();
                        c27792D4lA00 = C176248Ks.A00(c176248Ks3).A03(fbUserSession3);
                        enumC26023CNx = EnumC26023CNx.A09;
                    }
                }
                c27792D4lA00.A01 = enumC26023CNx;
                c27792D4lA00.A01();
                return C0Es.A00;
            case 7:
                C25218BsV c25218BsV2 = (C25218BsV) this.A01;
                InterfaceC881248q interfaceC881248q3 = (InterfaceC881248q) this.A00;
                long j2 = C25218BsV.A07;
                C176248Ks c176248Ks4 = c25218BsV2.A01;
                Context contextA082 = AbstractC22356AkH.A08(interfaceC881248q3);
                Activity activityA042 = C0DE.A04(contextA082);
                BOE boe = C176248Ks.A02(c176248Ks4).A00;
                if (activityA042 != null && boe != null) {
                    C41681s6 c41681s6A0L2 = AbstractC22352AkD.A0L(AbstractC41929Jru.A01(contextA082));
                    String strA0t = boe.A0t(1503728696);
                    String strA0t2 = boe.A0t(120242229);
                    String strA0m2 = boe.A0m();
                    C09H c09hA1O = AbstractC16950jO.A1O();
                    if (strA0m2 != null) {
                        c09hA1O.add(new JTI(SY2.AFv, null, null, new JWT(AbstractC93744aC.A0k(contextA082.getResources(), 2132021003), null, C0RG.A00), new C22481AmL(strA0m2, contextA082, 26)));
                    }
                    if (strA0t != null) {
                        c09hA1O.add(new JTI(SY2.A3q, null, null, new JWT(AbstractC93744aC.A0k(contextA082.getResources(), 2132021001), null, C0RG.A00), new C22481AmL(strA0t, contextA082, 24)));
                    }
                    if (strA0t2 != null) {
                        c09hA1O.add(new JTI(SY2.A3q, null, null, new JWT(AbstractC93744aC.A0k(contextA082.getResources(), 2132021002), null, C0RG.A00), new C22481AmL(strA0t2, contextA082, 25)));
                    }
                    new C41892JrD(activityA042, null, null, null, null, null, c41681s6A0L2, C0RG.A00, AbstractC16950jO.A1P(c09hA1O), "", null, null, null, 0, false, false).A03();
                }
                return C0Es.A00;
            case 8:
                C24276BdB c24276BdB = (C24276BdB) this.A01;
                FbUserSession fbUserSession4 = c24276BdB.A00;
                C176248Ks c176248Ks5 = c24276BdB.A01;
                C27792D4l c27792D4lA022 = AbstractC22358AkJ.A0c().A02(CO6.A01, fbUserSession4);
                c27792D4lA022.A01 = EnumC26023CNx.A06;
                c27792D4lA022.A00 = CO3.A0M;
                c27792D4lA022.A01();
                InterfaceC30182EBy interfaceC30182EBy = (InterfaceC30182EBy) c176248Ks5.A0V().orNull();
                if (interfaceC30182EBy != null && (coplayPlayerView = (coplayContainerConstraintView = (CoplayContainerConstraintView) interfaceC30182EBy).A04) != null) {
                    FbUserSession fbUserSession5 = coplayContainerConstraintView.A08;
                    synchronized (coplayPlayerView) {
                        C24750yX.A0G(fbUserSession5, 0);
                        CoplayProgressView coplayProgressView = coplayPlayerView.A04;
                        if (coplayProgressView != null && (lithoView = coplayProgressView.A00) != null) {
                            lithoView.setVisibility(4);
                        }
                        if (coplayPlayerView.A07 != null) {
                            QuicksilverMainProcessWebView quicksilverMainProcessWebView2 = coplayPlayerView.A05;
                            if (quicksilverMainProcessWebView2 != null) {
                                quicksilverMainProcessWebView2.loadData("", null, null);
                            }
                            C176248Ks c176248Ks6 = coplayPlayerView.A03;
                            if (c176248Ks6 != null) {
                                c176248Ks6.A0R = true;
                                c176248Ks6.A0U = false;
                                c176248Ks6.A00 = 0;
                                C176248Ks.A03(c176248Ks6);
                            }
                            ((C22539AnJ) C273418w.A0D(coplayPlayerView.A0A)).A02(CO6.A0H, fbUserSession5).A01();
                            String str = coplayPlayerView.A07;
                            if (str != null && (quicksilverMainProcessWebView = coplayPlayerView.A05) != null) {
                                ((M16) quicksilverMainProcessWebView).A03 = str;
                                quicksilverMainProcessWebView.A0B(str, null);
                            }
                        }
                        CoplayPlayerView.A00(fbUserSession5, ((C8QA) AbstractC29061Hl.A06(AbstractC175878It.A01(coplayPlayerView, "CoplayPlayerView"), 67469)).A01, coplayPlayerView);
                        coplayPlayerView2 = coplayPlayerView;
                    }
                }
                return C0Es.A00;
            case 9:
                C40674JNr c40674JNr = ((ILX) this.A01).A00;
                if (c40674JNr != null) {
                    C41723JmT c41723JmT = c40674JNr.A00;
                    Iterator it = c41723JmT.A09.iterator();
                    while (it.hasNext()) {
                        AbstractC1521779z abstractC1521779z = (AbstractC1521779z) it.next();
                        C6IC c6icA01 = c41723JmT.A01();
                        if (c6icA01 != null) {
                            c6icA01.Cm7(abstractC1521779z);
                            it.remove();
                        } else {
                            C78343kV.A03.A06(AbstractC36434HSp.A00(223), "Player not ready", C18N.A1Z());
                        }
                    }
                    c41723JmT.A0B = true;
                    List list2 = c41723JmT.A08;
                    synchronized (list2) {
                        Iterator it2 = list2.iterator();
                        while (it2.hasNext()) {
                            ((Runnable) it2.next()).run();
                        }
                        list2.clear();
                        coplayPlayerView2 = list2;
                    }
                }
                return C0Es.A00;
            case 10:
                int[] iArr = (int[]) obj2;
                C24750yX.A0G(iArr, 0);
                View view = (View) this.A00;
                int[] iArrA18 = AbstractC12100Xa.A18(AbstractC061004r.A0A(iArr));
                View view2 = (View) this.A01;
                int width = view2.getWidth();
                int height = view2.getHeight();
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setColors(iArrA18);
                gradientDrawable.setGradientType(0);
                gradientDrawable.setShape(0);
                gradientDrawable.setSize(width, height);
                view.setBackground(gradientDrawable);
                return C0Es.A00;
            case 11:
                int iA01 = AnonymousClass001.A01(obj2);
                C186958qt c186958qt = (C186958qt) this.A01;
                C186958qt.A00(c186958qt).markerAnnotate(16260658, iA01, "failure_reason", "engine_init_failed");
                C186958qt.A00(c186958qt).markerAnnotate(16260658, iA01, AbstractC76793hO.A00(32), ((Throwable) this.A00).getMessage());
                C186958qt.A00(c186958qt).markerEnd(16260658, iA01, (short) 3);
                return C0Es.A00;
            case 12:
                ((C9MI) this.A01).A01.CLI();
                return C0Es.A00;
            case 13:
                ((C9MI) this.A01).A01.CGv();
                return C0Es.A00;
            case 14:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj2;
                HT4 ht4A0J8 = null;
                if (abstractC1519679d != null && (ht42 = (HT4) abstractC1519679d.A03) != null && (ht4A0J7 = C18N.A0J(ht42, C23751BKi.class, 62142547, 1100028789)) != null && (ht4A0K = AbstractC165647oU.A0K(ht4A0J7, C23750BKh.class, -454623784, 342689623)) != null) {
                    ht4A0J8 = C18N.A0J(ht4A0K, C23749BKg.class, 318006550, 588482491);
                }
                if (ht4A0J8 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                if (AbstractC22354AkF.A0q(ht4A0J8, C23748BKf.class, -1444311377).size() <= 0) {
                    throw C18N.A0k();
                }
                HT4 ht4A0J9 = C18N.A0J((HT4) AbstractC12100Xa.A0U(AbstractC22354AkF.A0q(ht4A0J8, C23748BKf.class, -1444311377)), C23747BKe.class, -1136486680, -1857642143);
                if (ht4A0J9 == null || (ht4A0O = AbstractC22353AkE.A0O(ht4A0J9, C23746BKd.class, -516091237, 1978605940, -1629885517)) == null || (ht4A0J6 = C18N.A0J(ht4A0O, C23745BKc.class, 1182376494, -57954496)) == null || (ht4 = (HT4) ht4A0J6.A0N(C23744BKb.class, 2079515383)) == null || (strA0m = ht4.A0m()) == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                User userA00 = ((C8BU) C273418w.A0D(((C200519em) this.A01).A04)).A00((FbUserSession) this.A00, C18N.A0a(strA0m));
                return (userA00 == null || (strA0z = AbstractC22353AkE.A0z(userA00)) == null) ? ht4.A0t(1565793390) : strA0z;
            case 15:
                C4b5 c4b5A0F2 = AbstractC165617oR.A0F(obj2);
                C25091BqK c25091BqK = (C25091BqK) this.A01;
                float f = C25091BqK.A09;
                RoomDialogFragment roomDialogFragment = c25091BqK.A07;
                EnumC32453FKv enumC32453FKv = EnumC32453FKv.A03;
                c4b5A0F2.A00();
                roomDialogFragment.A1R(enumC32453FKv);
                return C0Es.A00;
            case 16:
                AbstractC1519679d abstractC1519679d2 = (AbstractC1519679d) obj2;
                ThreadKey threadKeyA00 = null;
                if (abstractC1519679d2 != null) {
                    try {
                        HT4 ht43 = (HT4) abstractC1519679d2.A03;
                        ht4A0J = ht43 != null ? C18N.A0J(ht43, C23757BKo.class, 270026736, -1906451668) : null;
                    } catch (IllegalArgumentException | NullPointerException e) {
                        C78343kV.A03.A04("SpeakeasyRoomUpdateInviteListMutator", "GraphQL mutation response is invalid.", e, new Object[0]);
                        throw e;
                    }
                }
                if (ht4A0J == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                String strA0t3 = ht4A0J.A0t(1379892991);
                if (strA0t3 != null) {
                    z = strA0t3.length() != 0;
                }
                C06D.A04(z);
                ImmutableList.Builder builder = ImmutableList.builder();
                HT4 ht4A0J10 = C18N.A0J(ht4A0J, C23754BKl.class, 1434631203, -299889672);
                if (C0DB.A00((ht4A0J10 == null || (ht4A0J5 = C18N.A0J(ht4A0J10, C23753BKk.class, 517167129, -862431833)) == null) ? null : AbstractC22353AkE.A0p(ht4A0J5, C23752BKj.class, -755975729))) {
                    HT4 ht4A0J11 = C18N.A0J(ht4A0J, C23754BKl.class, 1434631203, -299889672);
                    Iterator it3 = ((ht4A0J11 == null || (ht4A0J4 = C18N.A0J(ht4A0J11, C23753BKk.class, 517167129, -862431833)) == null) ? C17700kr.A00 : AbstractC22353AkE.A0p(ht4A0J4, C23752BKj.class, -755975729)).iterator();
                    while (it3.hasNext()) {
                        HT4 ht4A0V = AbstractC93734aB.A0V(it3);
                        String strA0m3 = ht4A0V.A0m();
                        String strA0l = ht4A0V.A0l();
                        if (strA0l == null) {
                            strA0l = "";
                        }
                        C2N6.A07(strA0l, "name");
                        builder.add((Object) new CallLinkParticipant(strA0m3, strA0l, null));
                    }
                }
                C32710FZp c32710FZp = (C32710FZp) this.A01;
                if (ht4A0J.A0L(-874443254, C23756BKn.class, -1285845718) != null && (ht4A0J2 = C18N.A0J(ht4A0J, C23756BKn.class, -874443254, -1285845718)) != null && (ht4A0J3 = C18N.A0J(ht4A0J2, C23755BKm.class, -1184643414, 421456938)) != null) {
                    String strA0t4 = ht4A0J3.A0t(1930607596);
                    if (strA0t4 == null || strA0t4.length() == 0) {
                        String strA0t5 = ht4A0J3.A0t(1333068768);
                        if (strA0t5 != null && strA0t5.length() != 0 && (lA01 = C2L7.A01(ht4A0J3.A0t(1333068768))) != null) {
                            C51S c51s = (C51S) C273418w.A0D(c32710FZp.A03);
                            UserKey userKeyA00 = UserKey.A00(lA01);
                            C24750yX.A0G(userKeyA00, 0);
                            threadKeyA00 = C51S.A00(c51s, userKeyA00);
                        }
                    } else {
                        Long lA012 = C2L7.A01(ht4A0J3.A0t(1930607596));
                        if (lA012 != null) {
                            C273418w.A0G(c32710FZp.A03);
                            threadKeyA00 = ThreadKey.A0A(lA012.longValue());
                        }
                    }
                }
                HT4 ht4A0J12 = C18N.A0J(ht4A0J, C23754BKl.class, 1434631203, -299889672);
                if (ht4A0J12 == null || (strA0v = ht4A0J12.A0v(GraphQLStringDefUtil.A00(), "GraphQLJoinableVideoChatsVisibilityMode", -2114671952)) == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                String strA0t6 = ht4A0J.A0t(1379892991);
                if (strA0t6 != null) {
                    return new C27595CyG(threadKeyA00, builder.build(), strA0v, strA0t6);
                }
                throw AnonymousClass001.A0P("Required value was null.");
            case 17:
                C0A7 c0a7 = (C0A7) obj2;
                C24750yX.A0G(c0a7, 0);
                Fragment fragment = (Fragment) this.A00;
                if (fragment != null) {
                    c0a7.A0L(fragment);
                }
                c0a7.A0S((Fragment) this.A01, AbstractC165597oP.A00(HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_HEIGHT), R.id.content);
                return C0Es.A00;
            case 18:
                C24750yX.A0G(obj2, 0);
                C208009u4 c208009u4 = ((C200759fm) this.A01).A00;
                RslogApi.CProxy.consoleLog(0, "Meta AI: handleCallAdded");
                if (obj2 instanceof C8PU) {
                    c208009u4.A03.A0F.invoke(obj2);
                } else {
                    obj2 = null;
                }
                if (obj2 != null) {
                    ((InterfaceC09350Kg) this.A00).resumeWith(obj2);
                    z2 = true;
                } else {
                    z2 = false;
                }
                return Boolean.valueOf(z2);
            case 19:
                if (AnonymousClass001.A1U(obj2)) {
                    J3S j3s = (J3S) this.A00;
                    C1E6.A0D(C28534DcO.A00(new C44048Kpk(8, j3s, this.A01), 64), AbstractC93744aC.A0T(j3s.A01, C18O.A0F(AbstractC93734aB.A0U(), new C84783ws(C23759BKq.class, null, "HeraMessengerCodecAvatarGetAvatarModelQuery", null, "fbandroid", null, -916007749, 0, 2740528430L, 2740528430L, false, true))));
                }
                return C0Es.A00;
            case 20:
                C30229EEa.A08((Context) this.A00, (C30229EEa) this.A01, (String) obj2, 0);
                return C0Es.A00;
            case 21:
                C4b5 c4b5 = (C4b5) obj2;
                C24750yX.A0G(c4b5, 0);
                C25234Bsl c25234Bsl = (C25234Bsl) this.A01;
                AbstractC165607oQ.A1O(AbstractC22353AkE.A0R(this.A00));
                C29T c29t = C25234Bsl.A06;
                int[] iArr2 = new int[2];
                c4b5.A00().getLocationOnScreen(iArr2);
                int i = iArr2[0];
                int i2 = iArr2[1];
                C31757Es4 c31757Es4 = c25234Bsl.A02;
                C27543Cx4 c27543Cx4 = c31757Es4.A01;
                if (c27543Cx4 != null && (hri = c27543Cx4.A02.A0C) != null) {
                    hri.Bor(i, i2, c31757Es4.A08, c31757Es4.A07, c27543Cx4.A04);
                }
                return C0Es.A00;
            case 22:
                C25234Bsl c25234Bsl2 = (C25234Bsl) this.A01;
                C29T c29t2 = C25234Bsl.A06;
                C31757Es4 c31757Es42 = c25234Bsl2.A02;
                List list3 = c31757Es42.A0D;
                if (list3 != null && (list = c31757Es42.A0E) != null) {
                    Iterator it4 = list3.iterator();
                    Iterator it5 = list.iterator();
                    ArrayList arrayListA0u = AnonymousClass001.A0u(Math.min(AnonymousClass177.A1Q(list3, 10), AnonymousClass177.A1Q(list, 10)));
                    while (it4.hasNext() && it5.hasNext()) {
                        arrayListA0u.add(new AISearchSource((String) it4.next(), null, (String) it5.next(), null, null));
                    }
                    contextA00 = ((C2H4) this.A00).A00.A0C;
                    intentA0E = C18N.A0E(contextA00, AISearchSourceBottomSheetActivity.class);
                    intentA0E.putExtra("INTENT_SEARCH_QUERY", c31757Es42.A0B);
                    intentA0E.putExtra("INTENT_SEARCH_QUERY_URL", c31757Es42.A09);
                    intentA0E.putParcelableArrayListExtra("INTENT_AI_SOURCES", AnonymousClass001.A0v(arrayListA0u));
                    objA01 = C272118f.A01(3);
                    AbstractC22354AkF.A10(contextA00, intentA0E, (C06I) objA01);
                }
                return C0Es.A00;
            case 23:
                C49412Fr c49412FrA0g = AbstractC22355AkG.A0g(obj2);
                c49412FrA0g.A01 = true;
                C25255BtB c25255BtB = (C25255BtB) this.A01;
                c49412FrA0g.A02(new C22449Alp(11, this.A00, c25255BtB), new Object[]{c25255BtB.A02});
                return C0Es.A00;
            case 24:
                C24772BlB c24772BlB = (C24772BlB) this.A01;
                fbUserSession = c24772BlB.A01;
                eft = c24772BlB.A06;
                c44811xz = c24772BlB.A05;
                if (c44811xz != null) {
                    c44811xz.A02(fbUserSession, eft);
                }
                return C0Es.A00;
            case 25:
                C24772BlB c24772BlB2 = (C24772BlB) this.A01;
                fbUserSession2 = c24772BlB2.A01;
                eft2 = c24772BlB2.A06;
                c44811xz2 = c24772BlB2.A05;
                if (c44811xz2 != null) {
                    c44811xz2.A03(fbUserSession2, eft2);
                }
                return C0Es.A00;
            case 26:
                C24694Bjv c24694Bjv = (C24694Bjv) this.A01;
                fbUserSession = c24694Bjv.A01;
                eft = c24694Bjv.A05;
                c44811xz = c24694Bjv.A04;
                if (c44811xz != null) {
                }
                return C0Es.A00;
            case 27:
                C24694Bjv c24694Bjv2 = (C24694Bjv) this.A01;
                fbUserSession2 = c24694Bjv2.A01;
                eft2 = c24694Bjv2.A05;
                c44811xz2 = c24694Bjv2.A04;
                if (c44811xz2 != null) {
                }
                return C0Es.A00;
            case 28:
                InterfaceC36305HNg interfaceC36305HNg = (InterfaceC36305HNg) this.A01;
                if (interfaceC36305HNg != null) {
                    interfaceC36305HNg.Cbq();
                }
                return C0Es.A00;
            case 29:
                C33899Fxo c33899Fxo = ((C25069Bpy) this.A01).A00;
                if (c33899Fxo != null) {
                    c33899Fxo.A00.A03();
                }
                return C0Es.A00;
            case 30:
                strA0v2 = AbstractC22356AkH.A0v(obj2);
                c24823Bm0 = (C24823Bm0) this.A01;
                interfaceC881248q = (C2H4) this.A00;
                C27571Cxp c27571Cxp = (C27571Cxp) C273418w.A0D(c24823Bm0.A01);
                FbUserSession fbUserSession6 = c24823Bm0.A00;
                c27571Cxp.A00(EnumC81693qi.A12, c24823Bm0.A04);
                AbstractC272018e.A05(163910);
                AbstractC33131FkU.A00(AbstractC22356AkH.A08(interfaceC881248q), strA0v2, C27825D8f.A01(fbUserSession6, c24823Bm0.A07));
                return C0Es.A00;
            case 31:
                strA0v2 = AbstractC22356AkH.A0v(obj2);
                c24823Bm0 = (C24823Bm0) this.A01;
                interfaceC881248q = (C479229a) this.A00;
                C27571Cxp c27571Cxp2 = (C27571Cxp) C273418w.A0D(c24823Bm0.A01);
                FbUserSession fbUserSession62 = c24823Bm0.A00;
                c27571Cxp2.A00(EnumC81693qi.A12, c24823Bm0.A04);
                AbstractC272018e.A05(163910);
                AbstractC33131FkU.A00(AbstractC22356AkH.A08(interfaceC881248q), strA0v2, C27825D8f.A01(fbUserSession62, c24823Bm0.A07));
                return C0Es.A00;
            case 32:
                Cn9 cn9 = ((C154767Kn) this.A01).A03;
                if (cn9 != null) {
                    C135536Wz.A05(cn9.A00, false);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
            case 34:
            default:
                InterfaceC21978Adb interfaceC21978Adb = ((C9N9) this.A01).A01.A00;
                if (interfaceC21978Adb != null) {
                    interfaceC21978Adb.Buc();
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                C24750yX.A0G(obj2, 0);
                A00(this.A00, this.A01, 34).A00(obj2);
                return C0Es.A00;
            case 36:
                if (((C123565ri) obj2).A01) {
                    SharedAlbumBottomSheetFragment sharedAlbumBottomSheetFragment = ((C24773BlC) this.A01).A03.A00;
                    CHG chg = MigBottomSheetDialogFragment.A00;
                    ThreadKey threadKey = sharedAlbumBottomSheetFragment.A01;
                    if (threadKey != null) {
                        C22470AmA c22470AmAA0Y = AbstractC22357AkI.A0Y(sharedAlbumBottomSheetFragment.A09);
                        String str2 = sharedAlbumBottomSheetFragment.A07;
                        if (str2 == null) {
                            C24750yX.A0O("entryPoint");
                            throw C0RU.createAndThrow();
                        }
                        C22470AmA.A01(EnumC26024CNy.BOTTOM_SHEET_CREATE, EnumC26018CNs.valueOf(str2), threadKey, c22470AmAA0Y, "click", "text_input_title");
                    }
                }
                ((C2H4) this.A00).A00.A06(C1GE.A03, C25503Bxf.class, "MigSingleLineTextInput", null, -1974694341);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                if (AnonymousClass001.A01(obj2) == 0) {
                    ((C2JG) this.A00).A03(AbstractC480029j.A08((C49D) this.A01, 2132033048));
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                SharedAlbumNuxFragment sharedAlbumNuxFragment = (SharedAlbumNuxFragment) this.A00;
                C27415Cuf c27415Cuf = SharedAlbumNuxFragment.A03;
                ThreadKey threadKey2 = sharedAlbumNuxFragment.A00;
                if (threadKey2 != null) {
                    A28 a28 = (A28) C273418w.A0D(sharedAlbumNuxFragment.A02);
                    if (sharedAlbumNuxFragment.A01) {
                        A28.A00(a28, A28.A07);
                    }
                    C22470AmA.A04(EnumC26024CNy.BOTTOM_SHEET_NUX, threadKey2, AbstractC22357AkI.A0Y(a28.A04), "impression", "none", 0L);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                long jA07 = AnonymousClass001.A07(obj2);
                MailboxFeature mailboxFeatureA0Z = AbstractC22357AkI.A0Z(((C27358CtM) this.A01).A03);
                C22388Ako c22388Ako = new C22388Ako((Function1) this.A00, 121);
                z3 = false;
                interfaceExecutorC879147rARm = mailboxFeatureA0Z.mMailboxApiHandleMetaProvider.ARm(0);
                mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, c22388Ako);
                c59118TiV = new C59118TiV(12, jA07, mailboxFeatureA0Z, mailboxFutureImplA06);
                C18P.A1A(mailboxFutureImplA06, interfaceExecutorC879147rARm, c59118TiV, z3);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                long jA072 = AnonymousClass001.A07(obj2);
                CW8 cw8 = (CW8) this.A01;
                MailboxFeature mailboxFeatureA0Z2 = AbstractC22357AkI.A0Z(cw8.A03);
                String str3 = ((BT0) this.A00).A00;
                C28270DSq c28270DSq = new C28270DSq(cw8, jA072, 2);
                z3 = false;
                interfaceExecutorC879147rARm = mailboxFeatureA0Z2.mMailboxApiHandleMetaProvider.ARm(0);
                mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, c28270DSq);
                c59118TiV = new C59013Tgk(mailboxFeatureA0Z2, mailboxFutureImplA06, str3, 5, jA072);
                C18P.A1A(mailboxFutureImplA06, interfaceExecutorC879147rARm, c59118TiV, z3);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                A01((ThreadKey) obj2);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                ThreadKey threadKeyA0V = AbstractC22356AkH.A0V(obj2);
                contextA00 = C41681s6.A00(((AdvancedCryptoSharedMediaTabContentImplementation) this.A01).A0A);
                intentA0E = C18N.A0E(contextA00, TlcOpenThreadMediaGalleryActivity.class).putExtra("thread_key", threadKeyA0V);
                C24750yX.A0C(intentA0E);
                objA01 = C273418w.A0D((C273418w) this.A00);
                AbstractC22354AkF.A10(contextA00, intentA0E, (C06I) objA01);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                ((C24639Bj2) this.A01).A05.invoke(AbstractC22352AkD.A0n(this.A00));
                return C0Es.A00;
            case 44:
                Iterable iterable = (Iterable) obj2;
                ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                if (iterable != null) {
                    Map map = (Map) this.A01;
                    LinkedHashMap linkedHashMapA10 = C18N.A10();
                    Iterator it6 = AnonymousClass177.A1T(iterable).iterator();
                    while (it6.hasNext()) {
                        ThreadSummary threadSummary = (ThreadSummary) it6.next();
                        linkedHashMapA10.put(AbstractC165617oR.A0j(threadSummary.A0i), threadSummary);
                    }
                    Iterator it7 = C22559Ane.A00(AbstractC20990qt.A0J(map), 13).iterator();
                    while (it7.hasNext()) {
                        Object obj3 = linkedHashMapA10.get(AbstractC93744aC.A0Y((Number) AbstractC22353AkE.A12(it7).first));
                        if (obj3 != null) {
                            builderA0x.add(obj3);
                        }
                    }
                }
                AbstractC62992t9 abstractC62992t9 = (AbstractC62992t9) this.A00;
                abstractC62992t9.set(builderA0x.build());
                return abstractC62992t9;
            case 45:
                C4b5 c4b52 = (C4b5) obj2;
                C24750yX.A0G(c4b52, 0);
                c4b52.A00();
                ((C24136Bav) this.A01).A00.CfU(false);
                return C0Es.A00;
            case 46:
                ((C31933Evz) this.A01).A04.C1O();
                return C0Es.A00;
            case 47:
                ((C31933Evz) this.A01).A03.A01();
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                C41161r5 c41161r5 = ((C24137Baw) this.A01).A00.A00.A07;
                if (c41161r5.Baj()) {
                    c41161r5.DA6(new C23343B4o(), C0RG.A0Y, C23343B4o.__redex_internal_original_name);
                }
                return C0Es.A00;
            case 49:
                C4b5 c4b5A0F3 = AbstractC165617oR.A0F(obj2);
                C109525Bv c109525Bv = ((C24138Bax) this.A01).A01;
                viewA00 = c4b5A0F3.A00();
                s2b = c109525Bv.A00;
                s2b.onClick(viewA00);
                return C0Es.A00;
        }
    }
}
