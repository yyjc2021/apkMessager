package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.text.Editable;
import android.text.Layout;
import android.text.TextUtils;
import android.view.View;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.GroupThreadData;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.msys.thread.writewithai.event.WriteWithAiAppliedEvent;
import com.facebook.messaging.msys.thread.writewithai.event.WriteWithAiAutoRephraseDeactivateEvent;
import com.facebook.messaging.msys.thread.writewithai.event.WriteWithAiEntryPointEvent;
import com.facebook.messaging.msys.thread.writewithai.event.WriteWithAiLaunchFlowEvent;
import com.facebook.messaging.nativepagereply.adcreation.interstitial.MessagingAdsInterstitialActivity;
import com.facebook.messaging.nativepagereply.plugins.adscontextprovider.threadviewbanner.CTMAdsThreadViewBannerImplementation;
import com.facebook.messaging.nativepagereply.privatereply.commentview.activity.PrivateReplyCommentViewActivity;
import com.facebook.messaging.privacycheckup.privacycheckupsetting.viewmodel.PrivacyCheckupSummaryViewModel;
import com.facebook.messaging.publicchats.plugins.externalsharehscrollbuttons.addtostory.AddToStoryHScrollButtonImplementation;
import com.facebook.messaging.publicchats.plugins.externalsharehscrollbuttons.sharetofacebook.ShareToFacebookHScrollButtonImplementation;
import com.facebook.messaging.quicksnap.consumption.archive.MsgrQuicksnapArchiveCardViewerFragment;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.polls.model.PollDetails;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.E3p */
/* loaded from: classes6.dex */
public final class C29974E3p extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f1566$t;
    public final Object A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C29974E3p(int i, Object obj, Object obj2) {
        super(1);
        this.f1566$t = i;
        this.A01 = obj;
        this.A00 = obj2;
    }

    public static C29974E3p A00(Object obj, Object obj2, int i) {
        return new C29974E3p(i, obj, obj2);
    }

    private final void A01(C6YA c6ya) throws Resources.NotFoundException {
        C2AO c2ao = (C2AO) C272118f.A01(66068);
        if (c6ya != null) {
            CTMAdsThreadViewBannerImplementation cTMAdsThreadViewBannerImplementation = (CTMAdsThreadViewBannerImplementation) this.A01;
            FbUserSession fbUserSession = cTMAdsThreadViewBannerImplementation.A02;
            InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
            if (c2ao.A09() && C18N.A1X(interfaceC90164IoA08, 36325746762865392L)) {
                LC1 lc1 = (LC1) this.A00;
                ThreadKey threadKey = cTMAdsThreadViewBannerImplementation.A04;
                String strA15 = AbstractC93734aB.A15(threadKey);
                String strValueOf = String.valueOf(threadKey.A05);
                String string = c6ya.A0A.toString();
                if (string == null || string.length() == 0) {
                    string = AbstractC93744aC.A0k(cTMAdsThreadViewBannerImplementation.A01.getResources(), 2132021219);
                }
                String strValueOf2 = String.valueOf(c6ya.A09);
                String string2 = cTMAdsThreadViewBannerImplementation.A01.getResources().getString(2132021220);
                String strValueOf3 = String.valueOf(c6ya.A08);
                ViewOnClickListenerC27917DEq viewOnClickListenerC27917DEq = new ViewOnClickListenerC27917DEq(cTMAdsThreadViewBannerImplementation, strValueOf, strA15, 3);
                DFI dfiA01 = DFI.A01(lc1, cTMAdsThreadViewBannerImplementation, 46);
                C6YG c6yg = new C6YG();
                c6yg.A02 = strValueOf2;
                c6yg.A00 = dfiA01;
                c6yg.A03 = strValueOf3;
                c6yg.A04 = string2;
                c6yg.A01 = viewOnClickListenerC27917DEq;
                c6yg.A05 = string;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                lc1.A01(c6yg);
                String strA0n = AbstractC93744aC.A0n(threadKey);
                C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(1640));
                if (c62112rgA0A.isSampled()) {
                    C62112rg.A06(c62112rgA0A, "biim_ctm_in_thread_banner");
                    B0T b0t = new B0T();
                    b0t.A07("thread_id", strA0n);
                    b0t.A07("ad_id", "");
                    C62112rg.A03(b0t, c62112rgA0A, fbUserSession);
                }
            }
        }
    }

    private final void A02(String str) {
        C24750yX.A0G(str, 0);
        C23129Axg c23129Axg = ((C25175Brg) this.A01).A04;
        Context contextA09 = AbstractC165617oR.A09(this.A00);
        Object objA0D = C273418w.A0D(c23129Axg.A03);
        C70z c70z = c23129Axg.A0A;
        ThreadKey threadKey = c23129Axg.A08;
        String string = c23129Axg.A0B.A00.toString();
        FbUserSession fbUserSession = c23129Axg.A01;
        AnonymousClass804.A03(contextA09, fbUserSession, threadKey, new C43786Kl8(fbUserSession, threadKey, objA0D, c70z, string, AbstractC165627oS.A0A(c70z, fbUserSession, 0)));
        C26165CVg c26165CVg = c23129Axg.A09;
        EBO ebo = c26165CVg.A05;
        String strA01 = EBO.A01(ebo);
        C03R c03r = c26165CVg.A07;
        if (c03r != null) {
            int iA04 = AbstractC22357AkI.A04(c03r);
            int iA042 = AbstractC22356AkH.A04(c03r);
            Editable editableNewEditable = Editable.Factory.getInstance().newEditable(ebo.getText());
            C24750yX.A0C(editableNewEditable);
            if (iA04 <= iA042) {
                editableNewEditable.replace(iA04, iA042, str);
                ebo.D5M(editableNewEditable);
            }
        } else {
            ebo.D5M(str);
        }
        C4H5 c4h5 = c26165CVg.A03;
        C273418w.A0G(c26165CVg.A02);
        c4h5.ARf(new WriteWithAiAppliedEvent(c70z, strA01, C18N.A1X(C1CO.A0B(c26165CVg.A00, 0), 36322976513478257L)));
        c26165CVg.A04.AGj();
        C4H5 c4h52 = c26165CVg.A03;
        WriteWithAiAutoRephraseDeactivateEvent writeWithAiAutoRephraseDeactivateEvent = new WriteWithAiAutoRephraseDeactivateEvent();
        writeWithAiAutoRephraseDeactivateEvent.A00 = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c4h52.ARf(writeWithAiAutoRephraseDeactivateEvent);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:294:0x084e  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws Resources.NotFoundException {
        boolean z;
        View view;
        Function2 function2;
        Object objA00;
        Object objA002;
        String str;
        AnonymousClass804 anonymousClass804;
        ThreadKey threadKey;
        FbUserSession fbUserSession;
        String strA03;
        C70z c70z;
        Object value;
        String strA0m;
        C23672BHh c23672BHhA0w;
        String strA0m2;
        View viewA00;
        View.OnClickListener onClickListener;
        C27802D5c c27802D5c;
        CLL cll;
        C2KS c2ks;
        EnumC81693qi enumC81693qi;
        int i;
        Context context;
        int i2;
        switch (this.f1566$t) {
            case 0:
                function2 = ((C196509Nt) this.A01).A05;
                objA00 = COD.A04;
                objA002 = AbstractC480329m.A00((InterfaceC881248q) this.A00);
                function2.invoke(objA00, objA002);
                return C0Es.A00;
            case 1:
                C24750yX.A0G(obj, 0);
                C25103BqW c25103BqW = (C25103BqW) this.A01;
                c25103BqW.A05.invoke(c25103BqW.A03, obj);
                if (c25103BqW.A06) {
                    AbstractC22352AkD.A1T(this.A00);
                }
                return C0Es.A00;
            case 2:
                C208549vb c208549vb = (C208549vb) obj;
                C24750yX.A0G(c208549vb, 0);
                C25270BtQ c25270BtQ = (C25270BtQ) this.A01;
                BTO bto = (BTO) this.A00;
                Object parent = c208549vb.A00().getParent();
                if (!(parent instanceof View) || (view = (View) parent) == null) {
                    z = false;
                } else {
                    int[] iArr = new int[2];
                    view.getLocationOnScreen(iArr);
                    int height = iArr[1] + view.getHeight();
                    C50 c50 = (C50) c25270BtQ.A02;
                    z = true;
                    C24750yX.A0G(bto, 1);
                    String str2 = bto.A02;
                    ThreadKey threadKey2 = c50.A02;
                    if ((threadKey2 == null || !threadKey2.A15()) && str2 != null) {
                        C23149Ay1 c23149Ay1 = c50.A03;
                        if (bto.equals(c23149Ay1.A02())) {
                            ((C26175CWb) C273418w.A0D(c50.A01)).A00(c50.A00, null, c23149Ay1.A09, null, str2, height);
                        }
                    }
                }
                return Boolean.valueOf(z);
            case 3:
                str = ((BTO) this.A00).A02;
                if (str != null && str.length() != 0) {
                    C23149Ay1 c23149Ay12 = ((C50) ((C25270BtQ) this.A01).A02).A03;
                    anonymousClass804 = (AnonymousClass804) C273418w.A0D(c23149Ay12.A02);
                    threadKey = c23149Ay12.A08;
                    fbUserSession = c23149Ay12.A00;
                    strA03 = C24750yX.A03(c23149Ay12.A0C.A00);
                    c70z = c23149Ay12.A09;
                    anonymousClass804.A07(fbUserSession, threadKey, c70z, str, strA03);
                }
                return C0Es.A00;
            case 4:
                A02((String) obj);
                return C0Es.A00;
            case 5:
                AbstractC26043CPm abstractC26043CPm = (AbstractC26043CPm) this.A00;
                if (abstractC26043CPm instanceof C25697C4u) {
                    C23129Axg c23129Axg = ((C25175Brg) this.A01).A04;
                    str = ((C25697C4u) abstractC26043CPm).A00;
                    anonymousClass804 = (AnonymousClass804) C273418w.A0D(c23129Axg.A03);
                    threadKey = c23129Axg.A08;
                    fbUserSession = c23129Axg.A01;
                    strA03 = C24750yX.A03(c23129Axg.A0B.A00);
                    c70z = c23129Axg.A0A;
                    anonymousClass804.A07(fbUserSession, threadKey, c70z, str, strA03);
                }
                return C0Es.A00;
            case 6:
                String strA0v = AbstractC22356AkH.A0v(obj);
                C23129Axg c23129Axg2 = ((C25175Brg) this.A01).A04;
                C0WC c0wc = c23129Axg2.A0E;
                do {
                    value = c0wc.getValue();
                } while (!c0wc.AH4(value, BTB.A00((BTB) value, CJV.A03, null, strA0v, null, null, 51)));
                c23129Axg2.A00(AbstractC165617oR.A09(this.A00), COD.A04, strA0v, true);
                return C0Es.A00;
            case 7:
                C112665Pu c112665PuA0M = AbstractC22355AkG.A0M(obj);
                C0CN c0cn = (C0CN) this.A01;
                C0CN c0cn2 = (C0CN) this.A00;
                c0cn.element = (int) c112665PuA0M.A00().getRawY();
                c0cn2.element = (int) c112665PuA0M.A00().getRawX();
                return C0Es.A00;
            case 8:
                AbstractC167517se.A02((C137236bs) this.A00, new WriteWithAiLaunchFlowEvent((WriteWithAiEntryPointEvent) this.A01, AnonymousClass001.A1U(obj), true));
                return C0Es.A00;
            case 9:
                C2YD c2yd = (C2YD) obj;
                C24750yX.A0G(c2yd, 0);
                Object obj2 = this.A01;
                c2yd.A00(C149956yZ.class, new C187108rC(obj2, 45));
                c2yd.A00(C6EJ.class, new C187108rC(obj2, 46));
                c2yd.A00(C139186fT.class, new C187108rC(obj2, 47));
                c2yd.A00(C166127pQ.class, new C187108rC(obj2, 48));
                c2yd.A00(C7pR.class, new C187108rC(obj2, 49));
                c2yd.A00(C142726lw.class, C22398Aky.A04(this.A00, obj2, 42));
                c2yd.A00(C7pS.class, C7pT.A00);
                c2yd.A00(C7pU.class, new C188458uW(obj2, 0));
                c2yd.A00(C7pV.class, new C188458uW(obj2, 1));
                c2yd.A00(C7pW.class, new C187108rC(obj2, 44));
                c2yd.A02(C166137pX.A00);
                return C0Es.A00;
            case 10:
                InterfaceC164647mX interfaceC164647mX = (InterfaceC164647mX) obj;
                C24750yX.A0G(interfaceC164647mX, 0);
                ((C168227ts) this.A00).A00(((C149256xQ) this.A01).BIw(), interfaceC164647mX);
                return C0Es.A00;
            case 11:
                A01((C6YA) obj);
                return C0Es.A00;
            case 12:
                Context contextA09 = AbstractC22359AkK.A09(this.A00);
                Intent intentA0E = C18N.A0E(contextA09, MessagingAdsInterstitialActivity.class);
                intentA0E.putExtra("entry_point", CLQ.A08.serverValue);
                AbstractC22359AkK.A16(contextA09, intentA0E);
                return C0Es.A00;
            case 13:
                C25231Bsi c25231Bsi = (C25231Bsi) this.A01;
                FbUserSession fbUserSession2 = c25231Bsi.A00;
                Context contextA0A = AbstractC22353AkE.A0A(this.A00);
                BOZ boz = c25231Bsi.A02;
                if (boz != null) {
                    String strA0m3 = boz.A0m();
                    Long lA0c = strA0m3 != null ? C18O.A0c(strA0m3) : null;
                    C271918d c271918dA00 = C271918d.A00(83003);
                    if (C25231Bsi.A06(c25231Bsi)) {
                        c271918dA00.get();
                        AbstractC22363AkO.A1T(lA0c, C18P.A0J(fbUserSession2), fbUserSession2, "biim_private_reply_open_thread_click");
                        BOY boyA0w = boz.A0w();
                        if (boyA0w != null && (c23672BHhA0w = boyA0w.A0w()) != null && (strA0m2 = c23672BHhA0w.A0m()) != null) {
                            AbstractC27820D5w.A01(contextA0A, c25231Bsi.A01.A00, AbstractC22355AkG.A0i(AbstractC22352AkD.A0g(), strA0m2), "private_reply");
                        }
                    } else {
                        c271918dA00.get();
                        AbstractC22363AkO.A1T(lA0c, AbstractC22354AkF.A04(fbUserSession2, 0), fbUserSession2, "biim_private_reply_open_comment_click");
                        CU3 cu3 = c25231Bsi.A01;
                        if (!boz.getBooleanValue(2082189195) && (strA0m = boz.A0m()) != null) {
                            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                            EZI ezi = new EZI(48);
                            ezi.A0B("ids", ImmutableList.m411of((Object) strA0m));
                            graphQlQueryParamSetA0U.A01(ezi, "input");
                            C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C23679BHo.class, "PrivateReplyReadStateMutation", null, "input", "fbandroid", -1609839429, 384, 2627381760L, 2627381760L, false, true));
                            UB1 ub1NewUpdateBuilder = C58482jf.A00().newUpdateBuilder(C64Z.class, 1133594216, boz);
                            C24750yX.A0C(ub1NewUpdateBuilder);
                            C7BM c7bm = (C7BM) ub1NewUpdateBuilder;
                            c7bm.setBoolean("is_read", (Boolean) true);
                            c99824lLA02.A0B(c7bm);
                            FbUserSession fbUserSession3 = cu3.A00;
                            D38 d38 = (D38) AbstractC29061Hl.A06(fbUserSession3, 83034);
                            d38.A01.add(strA0m);
                            D38.A00(d38);
                            C273418w.A0J(cu3.A02, new C28516Dc6(6), AbstractC22359AkK.A0t(fbUserSession3, c99824lLA02));
                        }
                        C070909i c070909iA0M = C18O.A0M();
                        Intent intentA0E2 = C18N.A0E(contextA0A, PrivateReplyCommentViewActivity.class);
                        NQ3.A06(intentA0E2, boz, "extra_comm_item");
                        c070909iA0M.A0B(contextA0A, intentA0E2);
                    }
                }
                return C0Es.A00;
            case 14:
                ((C34419GQl) this.A00).A05(((C24513Bh0) this.A01).A01);
                return C0Es.A00;
            case 15:
                viewA00 = AbstractC165617oR.A0F(obj).A00();
                onClickListener = ((C24973BoQ) this.A01).A00;
                onClickListener.onClick(viewA00);
                return C0Es.A00;
            case 16:
                viewA00 = AbstractC165617oR.A0F(obj).A00();
                onClickListener = ((C25132Bqz) this.A01).A03;
                onClickListener.onClick(viewA00);
                return C0Es.A00;
            case 17:
                viewA00 = AbstractC165617oR.A0F(obj).A00();
                onClickListener = ((C25132Bqz) this.A01).A05;
                onClickListener.onClick(viewA00);
                return C0Es.A00;
            case 18:
                C4b5 c4b5A0F = AbstractC165617oR.A0F(obj);
                C25132Bqz c25132Bqz = (C25132Bqz) this.A01;
                float f = C25132Bqz.A0D;
                AbstractC22354AkF.A15(c25132Bqz.A06, c4b5A0F);
                return C0Es.A00;
            case 19:
                C273418w c273418w = (C273418w) this.A00;
                CHG chg = MigBottomSheetDialogFragment.A00;
                C273418w.A0G(c273418w);
                AbstractC22356AkH.A1J((BaseMigBottomSheetDialogFragment) this.A01);
                C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(99));
                if (c62112rgA0A.isSampled()) {
                    AbstractC22352AkD.A1D(c62112rgA0A, "new_friend_bump_education_sheet_impression");
                    c62112rgA0A.Beo();
                }
                return C0Es.A00;
            case 20:
                C273418w c273418w2 = (C273418w) this.A00;
                CHG chg2 = MigBottomSheetDialogFragment.A00;
                C273418w.A0G(c273418w2);
                BaseMigBottomSheetDialogFragment baseMigBottomSheetDialogFragment = (BaseMigBottomSheetDialogFragment) this.A01;
                AbstractC22356AkH.A1J(baseMigBottomSheetDialogFragment);
                C62112rg c62112rgA0A2 = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(99));
                if (c62112rgA0A2.isSampled()) {
                    AbstractC22352AkD.A1D(c62112rgA0A2, "new_friend_bump_education_sheet_exit_button_click");
                    c62112rgA0A2.Beo();
                }
                baseMigBottomSheetDialogFragment.A0z();
                return C0Es.A00;
            case 21:
                C25021BpC c25021BpC = (C25021BpC) this.A01;
                User user = c25021BpC.A05;
                ThreadSummary threadSummary = c25021BpC.A02;
                InterfaceC30117E9d interfaceC30117E9d = c25021BpC.A03;
                if (user != null) {
                    interfaceC30117E9d.Ccu(user);
                } else if (threadSummary != null) {
                    interfaceC30117E9d.C8A(threadSummary);
                }
                return C0Es.A00;
            case 22:
                C1075453g c1075453g = (C1075453g) this.A00;
                if (!AbstractC22360AkL.A1X(c1075453g)) {
                    c1075453g.A00();
                    ((C24115Baa) this.A01).A01.CeW();
                }
                return C0Es.A00;
            case 23:
                EAF eaf = ((C31919Evl) this.A01).A01;
                if (eaf != null) {
                    eaf.BuY();
                }
                return C0Es.A00;
            case 24:
                EAF eaf2 = ((C31919Evl) this.A01).A01;
                if (eaf2 != null) {
                    eaf2.CGn();
                }
                return C0Es.A00;
            case 25:
                c27802D5c = (C27802D5c) AbstractC165617oR.A0o(this.A00);
                cll = ((C24994Bol) this.A01).A01;
                c2ks = C2KS.A06;
                enumC81693qi = EnumC81693qi.A1t;
                c27802D5c.A03(enumC81693qi, c2ks, cll);
                return C0Es.A00;
            case 26:
                c27802D5c = (C27802D5c) AbstractC165617oR.A0o(this.A00);
                cll = ((C24994Bol) this.A01).A01;
                c2ks = C2KS.A06;
                enumC81693qi = EnumC81693qi.A0l;
                c27802D5c.A03(enumC81693qi, c2ks, cll);
                return C0Es.A00;
            case 27:
                C24750yX.A0G(obj, 0);
                ((C1075453g) this.A00).A01(false);
                ((C24822Blz) this.A01).A09.invoke(obj);
                return C0Es.A00;
            case 28:
            case 29:
            default:
                return C0Es.A00;
            case 30:
                C4b5 c4b5A0F2 = AbstractC165617oR.A0F(obj);
                EAX eax = (EAX) this.A00;
                c4b5A0F2.A00();
                C24750yX.A0C(((C24794BlX) this.A01).A07.f3830id);
                eax.CMM();
                return C0Es.A00;
            case 31:
                C4b5 c4b5A0F3 = AbstractC165617oR.A0F(obj);
                EAX eax2 = (EAX) this.A00;
                c4b5A0F3.A00();
                C24750yX.A0C(((C24794BlX) this.A01).A07.f3830id);
                eax2.CST();
                return C0Es.A00;
            case 32:
                AbstractC165617oR.A0F(obj).A00().performHapticFeedback(1);
                ((C2JG) this.A01).A05(C22597AoG.A00(this.A00, 36));
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                C1075453g c1075453g2 = (C1075453g) this.A00;
                if (!AbstractC22360AkL.A1X(c1075453g2)) {
                    C27621Cym c27621Cym = (C27621Cym) AbstractC272018e.A05(83228);
                    C9OU c9ou = (C9OU) this.A01;
                    EnumC26007CNh enumC26007CNh = c9ou.A00;
                    ThreadSummary threadSummary2 = c9ou.A04;
                    c27621Cym.A00(enumC26007CNh, AbstractC22352AkD.A0b(threadSummary2), C18N.A0l(threadSummary2.A1B.size()));
                    c1075453g2.A00();
                }
                return C0Es.A00;
            case 34:
                C24750yX.A0G(obj, 0);
                Context contextA03 = AbstractC22354AkF.A03(this.A00);
                CHG chg3 = MigBottomSheetDialogFragment.A00;
                if (obj instanceof F2v) {
                    AbstractC22359AkK.A0s(contextA03).A02(new C152387Av(2132023194));
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                List<PollDetails> list = (List) obj;
                C24750yX.A0G(list, 0);
                MutableLiveData mutableLiveDataA0A = AbstractC22352AkD.A0A();
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                C273418w c273418w3 = (C273418w) this.A00;
                Object obj3 = this.A01;
                for (PollDetails pollDetails : list) {
                    long j = pollDetails.A02;
                    long j2 = pollDetails.A03;
                    MailboxFeature mailboxFeatureA0Z = AbstractC22357AkI.A0Z(c273418w3);
                    C59033Th6 c59033Th6 = new C59033Th6(5, mutableLiveDataA0A, obj3, pollDetails, arrayListA0t, list);
                    InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeatureA0Z, 0);
                    MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, c59033Th6);
                    C18P.A1A(mailboxFutureImplA06, interfaceExecutorC879147rA0P, new C59011Tgi(5, j, j2, mailboxFeatureA0Z, mailboxFutureImplA06), false);
                }
                return mutableLiveDataA0A;
            case 36:
                List list2 = (List) obj;
                C24750yX.A0G(list2, 0);
                C51642Ql.A01((Context) this.A00, (C51642Ql) this.A01, null, null, list2, false);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                C4b5 c4b5A0F4 = AbstractC165617oR.A0F(obj);
                function2 = ((C25168BrZ) this.A01).A04;
                objA00 = c4b5A0F4.A00();
                objA002 = ((InterfaceC30147EAh) this.A00).BDI();
                function2.invoke(objA00, objA002);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                FbUserSession fbUserSession4 = (FbUserSession) this.A01;
                return new PrivacyCheckupSummaryViewModel(fbUserSession4, new C27637Cz4(fbUserSession4, (Context) this.A00));
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                C31974Ewe c31974Ewe = (C31974Ewe) this.A01;
                c31974Ewe.A01.Bvf(null, c31974Ewe.A05, "profile_name");
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return C27751D2m.A00((Context) this.A00, (C58462jc) ((AbstractC1519679d) obj).A03);
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                AddToStoryHScrollButtonImplementation addToStoryHScrollButtonImplementation = (AddToStoryHScrollButtonImplementation) this.A01;
                FbUserSession fbUserSession5 = addToStoryHScrollButtonImplementation.A00;
                Context contextA032 = AbstractC22354AkF.A03(this.A00);
                C273418w.A0G(addToStoryHScrollButtonImplementation.A01);
                ThreadSummary threadSummary3 = addToStoryHScrollButtonImplementation.A03;
                if (threadSummary3 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                ThreadKey threadKey3 = threadSummary3.A0i;
                long j3 = threadKey3.A04;
                CO7 co7 = CO7.A0T;
                C24750yX.A0G(fbUserSession5, 0);
                C22369AkV.A02(co7, Long.valueOf(j3), 215, 117, 2);
                C273418w.A0G(addToStoryHScrollButtonImplementation.A02);
                String str3 = threadSummary3.A1s;
                GroupThreadData groupThreadDataAqk = threadSummary3.Aqk();
                if (groupThreadDataAqk == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                GFU.A00(contextA032, null, fbUserSession5, C0RG.A00, str3, groupThreadDataAqk.A0A, AbstractC93754aD.A0s(threadSummary3.A0S), C18O.A0g(threadKey3), null, null, null, null, null, (int) threadSummary3.A0E);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                ShareToFacebookHScrollButtonImplementation shareToFacebookHScrollButtonImplementation = (ShareToFacebookHScrollButtonImplementation) this.A01;
                Context contextA033 = AbstractC22354AkF.A03(this.A00);
                HXU.A00(contextA033);
                HashMap mapA0w = AnonymousClass001.A0w();
                HashMap mapA0w2 = AnonymousClass001.A0w();
                HashMap mapA0w3 = AnonymousClass001.A0w();
                new BitSet(0);
                ThreadSummary threadSummary4 = shareToFacebookHScrollButtonImplementation.A01;
                if (threadSummary4 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                mapA0w.put("thread_id", C18O.A0g(threadSummary4.A0i));
                String str4 = shareToFacebookHScrollButtonImplementation.A03;
                if (str4 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                mapA0w.put("link_url", str4);
                C49946O5f c49946O5fA0M = AbstractC165627oS.A0M();
                HashMap mapA01 = C3K5.A01(mapA0w);
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                HashMap mapA0w4 = AnonymousClass001.A0w();
                mapA0w4.putAll(mapA0w3);
                L7Y.A02(contextA033, c49946O5fA0M, "com.bloks.www.bloks.communitymessaging.publicchats.sharetofb", arrayListA0t2, mapA0w4, mapA0w2, mapA01);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                C27484Cvt c27484Cvt = (C27484Cvt) obj;
                AbstractC22355AkG.A1P((C2JG) this.A00, C18O.A1T(AbstractC93744aC.A0r(c27484Cvt.A00()).length()));
                ((C24403BfE) this.A01).A01.A05 = c27484Cvt.A00();
                return C0Es.A00;
            case 44:
                C4b5 c4b5A0F5 = AbstractC165617oR.A0F(obj);
                C24405BfG c24405BfG = (C24405BfG) this.A01;
                C479229a c479229a = (C479229a) this.A00;
                View viewA002 = c4b5A0F5.A00();
                c24405BfG.A03.invoke(c24405BfG.A02);
                AbstractC49542Gf.A07(viewA002, AbstractC480029j.A08(c479229a, 2132029526));
                return C0Es.A00;
            case 45:
                C27632Cyy c27632Cyy = (C27632Cyy) obj;
                C24750yX.A0G(c27632Cyy, 0);
                C479229a c479229a2 = (C479229a) this.A00;
                c27632Cyy.A01().A0Z(c27632Cyy.A00(), c27632Cyy.A02());
                AccessibilityNodeInfoCompat accessibilityNodeInfoCompatA02 = c27632Cyy.A02();
                C0QJ c0qj = C0QJ.A08;
                AbstractC165627oS.A1D(accessibilityNodeInfoCompatA02, AbstractC480029j.A08(c479229a2, 2132029525));
                return C0Es.A00;
            case 46:
                C9KO c9ko = (C9KO) this.A01;
                C479229a c479229a3 = (C479229a) this.A00;
                FbUserSession fbUserSession6 = c9ko.A00;
                Context contextA00 = AbstractC480329m.A00(c479229a3);
                C93784aG c93784aGA0l = AbstractC22358AkJ.A0l();
                C0CN c0cn3 = new C0CN();
                C23061AwO c23061AwOA04 = c93784aGA0l.A04(contextA00);
                InterfaceC187048r6 interfaceC187048r6 = c9ko.A01;
                LithoView lithoView = new LithoView(AbstractC22352AkD.A0L(contextA00));
                MigColorScheme migColorSchemeA0m = AbstractC93734aB.A0m(interfaceC187048r6);
                String strA08 = AbstractC480029j.A08(c479229a3, 2132019972);
                C29V c29v = C29V.A09;
                C29T c29t = C29T.A08;
                C29Y c29y = C29X.A02;
                EnumC45451zD enumC45451zD = EnumC45451zD.A06;
                lithoView.A10(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, C61682qx.A00(C61682qx.A00(C61682qx.A00(null, C0RG.A1O, 0, C18O.A05(enumC45451zD)), C0RG.A04, 0, C18O.A05(enumC45451zD)), C0RG.A05, 0, C18O.A05(enumC45451zD)), null, EnumC49722Gy.A04, c29v, null, c29t, migColorSchemeA0m, null, strA08, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
                ((HT8) c23061AwOA04).A00.A0E = lithoView;
                c23061AwOA04.A0O(new DDF(c0cn3, 117), new CharSequence[]{AbstractC480029j.A08(c479229a3, 2132019971), AbstractC480029j.A08(c479229a3, 2132019970)}, c0cn3.element);
                c23061AwOA04.A09(new DialogInterfaceOnClickListenerC21085A6j(0, contextA00, fbUserSession6, c9ko, c0cn3));
                c23061AwOA04.A08(DD4.A00);
                AbstractC22355AkG.A17(c23061AwOA04);
                return C0Es.A00;
            case 47:
                Function1 function1 = (Function1) obj;
                C24750yX.A0G(function1, 0);
                C23Q c23q = (C23Q) this.A01;
                C23Q.A00(c23q).A00(new C187358rd(function1, 16), AbstractC22357AkI.A0f(c23q.A02).A00(C18M.A00(122)), AnonymousClass001.A07(this.A00));
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                Uri uri = (Uri) obj;
                i = 0;
                C24750yX.A0G(uri, 0);
                MsgrQuicksnapArchiveCardViewerFragment msgrQuicksnapArchiveCardViewerFragment = (MsgrQuicksnapArchiveCardViewerFragment) this.A01;
                C137366cA c137366cA = (C137366cA) C273418w.A0D(msgrQuicksnapArchiveCardViewerFragment.A09);
                CallerContext callerContextA0C = CallerContext.A0C(AnonymousClass001.A0Y(msgrQuicksnapArchiveCardViewerFragment), "photo_save_photo_view");
                context = (Context) this.A00;
                InterfaceC165107nL interfaceC165107nL = msgrQuicksnapArchiveCardViewerFragment.A01;
                if (interfaceC165107nL == null) {
                    C24750yX.A0O("runtimePermissionsManager");
                    throw C0RU.createAndThrow();
                }
                c137366cA.A08(context, uri, callerContextA0C, interfaceC165107nL);
                C24750yX.A0G(context, 0);
                i2 = 2132027479;
                AbstractC165607oQ.A1G(context, AbstractC22353AkE.A0v(context, i2), i);
                return C0Es.A00;
            case 49:
                String str5 = (String) obj;
                i = 0;
                C24750yX.A0G(str5, 0);
                C23079Awk c23079Awk = (C23079Awk) ((MsgrQuicksnapArchiveCardViewerFragment) this.A01).A0C.getValue();
                C4D0 viewModelScope = ViewModelKt.getViewModelScope(c23079Awk);
                Integer num = C0RG.A00;
                AbstractC42681u7.A02(null, AbstractC43031uk.A02(num), new C22550AnU(c23079Awk, str5, null, 35), viewModelScope, 2);
                HTL htl = c23079Awk.A01;
                FbUserSession fbUserSession7 = c23079Awk.A00;
                AbstractC272018e.A0F(htl);
                try {
                    C24750yX.A0G(fbUserSession7, 1);
                    C29931Lm c29931LmA0L = AbstractC93734aB.A0L(fbUserSession7, 82736);
                    AbstractC272018e.A0D();
                    C22411AlB.A0G(c29931LmA0L.get(), null, AbstractC43031uk.A06(num), 13);
                    context = (Context) this.A00;
                    C24750yX.A0G(context, 0);
                    i2 = 2132027468;
                    AbstractC165607oQ.A1G(context, AbstractC22353AkE.A0v(context, i2), i);
                    return C0Es.A00;
                } catch (Throwable th) {
                    AbstractC272018e.A0D();
                    throw th;
                }
        }
    }
}
