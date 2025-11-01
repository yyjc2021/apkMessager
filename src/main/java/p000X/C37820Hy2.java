package p000X;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.businessintegrity.gdpr.consents.GDPRConsentsActivity;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.messaging.business.ads.adcontext.MessengerAdContextAdItemView;
import com.facebook.messaging.business.ads.adcontext.MessengerAdContextView;
import com.facebook.messaging.business.ads.adcontext.MessengerAdsContextExtensionInputParams;
import com.facebook.messaging.business.plugins.suggestedreply.model.ReplyEntry;
import com.facebook.messaging.media.picker.MediaPickerPopupVideoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.nativepagereply.savedreplies.model.SavedReplyItem;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.payments.logging.PaymentsFlowStep;
import com.facebook.payments.transactionhub.views.HubBrandingPromiseInfoSectionView;
import com.facebook.payments.transactionhub.views.HubIntroBrandingView;
import com.facebook.stickers.service.models.StickerSuggestionsResult;
import com.facebook.user.model.User;
import com.facebook.video.engine.api.VideoDataSource;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.facebook.video.player.RichVideoPlayer;
import com.facebook.widget.hscrollrecyclerview.HScrollRecyclerView;
import com.facebook.widget.text.BetterTextView;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import libraries.fxcache.model.switcher.FxCalAccountLinkageInfoForSwitcher;
import redex.C$StoreFenceHelper;

/* renamed from: X.Hy2 */
/* loaded from: classes8.dex */
public final class C37820Hy2 extends C45I {

    /* renamed from: $t */
    public final int f2227$t;
    public final Object A00;
    public final Object A01;

    public C37820Hy2(Object obj, Object obj2, int i) {
        this.f2227$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    private void A05(String str) {
        C41863Jqj c41863Jqj;
        ImmutableList immutableListBuild;
        ArrayList arrayListA0v = AnonymousClass001.A0v(((C34422GQo) this.A01).A03());
        if (arrayListA0v.isEmpty()) {
            c41863Jqj = (C41863Jqj) this.A00;
            if (c41863Jqj.A05.isEmpty()) {
                return;
            } else {
                immutableListBuild = ImmutableList.m410of();
            }
        } else {
            ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
            Iterator it = arrayListA0v.iterator();
            while (it.hasNext()) {
                SavedReplyItem savedReplyItem = (SavedReplyItem) it.next();
                String strA00 = C34406GPw.A00(savedReplyItem.A0B, str);
                JUY juy = new JUY();
                juy.A07 = savedReplyItem.A0A;
                juy.A03 = savedReplyItem.A06;
                juy.A04 = savedReplyItem.A07;
                juy.A0A = savedReplyItem.A0C;
                juy.A06 = strA00;
                C2N6.A07(strA00, "messageBody");
                juy.A09 = "SAVED_REPLY";
                juy.A00 = 2132033645;
                juy.A01 = EnumC39794Iv1.A04;
                builderA0x.add((Object) new ReplyEntry(juy));
            }
            c41863Jqj = (C41863Jqj) this.A00;
            immutableListBuild = builderA0x.build();
        }
        c41863Jqj.A05 = immutableListBuild;
    }

    /* JADX WARN: Removed duplicated region for block: B:236:0x027e  */
    @Override // p000X.C45I
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void A02(Object obj) {
        C38104I7t c38104I7t;
        String str;
        ThreadKey threadKey;
        GDPRConsentsActivity gDPRConsentsActivity;
        String str2;
        String str3;
        Object obj2;
        HT4 ht4;
        HT4 ht4A0J;
        C38106I7v c38106I7v;
        ThreadLocal threadLocal;
        DateFormat dateFormat;
        SimpleDateFormat simpleDateFormat;
        switch (this.f2227$t) {
            case 0:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                if (abstractC1519679d == null || (obj2 = abstractC1519679d.A03) == null || (ht4 = (HT4) ((HT4) obj2).A0O(C58462jc.class, 1643069864)) == null || (ht4A0J = C18N.A0J(ht4, C58462jc.class, -1777999798, 420678985)) == null) {
                    C18N.A0I(((C40978Ja8) this.A00).A03).DBI("Loading GDPR CONSENTS", "The GDPR consents flow is null or empty.");
                    gDPRConsentsActivity = ((JKL) this.A01).A00;
                    ImmutableList immutableList = GDPRConsentsActivity.A0K;
                    AbstractC36438HSt.A1J(gDPRConsentsActivity);
                    str2 = gDPRConsentsActivity.A07;
                    str3 = "fail_loaded";
                } else {
                    ImmutableList immutableListA0c = ht4A0J.A0c(1860822038, C58462jc.class, -943512873);
                    if (!immutableListA0c.isEmpty()) {
                        ((C40978Ja8) this.A00).A08 = immutableListA0c;
                        gDPRConsentsActivity = ((JKL) this.A01).A00;
                        ImmutableList immutableList2 = GDPRConsentsActivity.A0K;
                        AbstractC36438HSt.A1J(gDPRConsentsActivity);
                        C41927Jrs.A02(gDPRConsentsActivity.A07, "data_loaded");
                        if (!GDPRConsentsActivity.A1F(gDPRConsentsActivity, gDPRConsentsActivity.A00)) {
                            AbstractC36438HSt.A1J(gDPRConsentsActivity);
                            str2 = gDPRConsentsActivity.A07;
                            str3 = "empty_loaded";
                        }
                    }
                }
                C41927Jrs.A02(str2, str3);
                GDPRConsentsActivity.A1D(gDPRConsentsActivity);
                break;
            case 1:
                FxCalAccountLinkageInfoForSwitcher fxCalAccountLinkageInfoForSwitcher = (FxCalAccountLinkageInfoForSwitcher) obj;
                C24750yX.A0G(fxCalAccountLinkageInfoForSwitcher, 0);
                C39710Itf c39710Itf = (C39710Itf) this.A01;
                AbstractC90454Kb abstractC90454Kb = c39710Itf.A0B;
                CallerContext callerContext = (CallerContext) this.A00;
                AbstractC90454Kb.A01(abstractC90454Kb, "switcher_fetch_success", "fb_android_linking_cache_fx_internal", null, AbstractC76803hP.A0K(callerContext.A0G()));
                c39710Itf.A0C(callerContext, fxCalAccountLinkageInfoForSwitcher);
                ECH.A18(c39710Itf.A03).submit(new KR9(c39710Itf));
                break;
            case 2:
                AbstractC1519679d abstractC1519679d2 = (AbstractC1519679d) obj;
                JW5 jw5 = (JW5) this.A01;
                if (abstractC1519679d2 != null && (c38106I7v = (C38106I7v) abstractC1519679d2.A03) != null) {
                    C37787HxT c37787HxT = jw5.A01;
                    MessengerAdsContextExtensionInputParams messengerAdsContextExtensionInputParams = c37787HxT.A03;
                    Preconditions.checkNotNull(messengerAdsContextExtensionInputParams);
                    Preconditions.checkNotNull(messengerAdsContextExtensionInputParams.A00);
                    c37787HxT.A00.setVisibility(8);
                    c37787HxT.A02.setVisibility(0);
                    MessengerAdContextView messengerAdContextView = c37787HxT.A02;
                    FbDraweeView fbDraweeView = messengerAdContextView.A01;
                    AbstractC36437HSs.A1I(fbDraweeView, 1);
                    Context context = messengerAdContextView.getContext();
                    MigColorScheme migColorScheme = (MigColorScheme) AbstractC272018e.A07(context, 66203);
                    C2VJ c2vj = (C2VJ) C28231Dh.A01(context, 68519);
                    if (c38106I7v.A0w() != null) {
                        BetterTextView betterTextView = messengerAdContextView.A04;
                        long timeValue = c38106I7v.A0w().getTimeValue(1086564673) * 1000;
                        long jA00 = C2VJ.A00(c2vj, timeValue);
                        Date date = new Date(timeValue);
                        C56872gh c56872gh = ((C56862gg) C273418w.A0D(c2vj.A01)).A00;
                        if (jA00 < 180) {
                            threadLocal = c56872gh.A07;
                            DateFormat dateFormat2 = (DateFormat) threadLocal.get();
                            dateFormat = dateFormat2;
                            if (dateFormat2 == null) {
                                Object objClone = c56872gh.A01().clone();
                                C24750yX.A0K(objClone, C18M.A00(516));
                                SimpleDateFormat simpleDateFormat2 = (SimpleDateFormat) objClone;
                                simpleDateFormat2.applyPattern(android.text.format.DateFormat.getBestDateTimePattern(c56872gh.A0G, "MMM d h:mm a"));
                                simpleDateFormat = simpleDateFormat2;
                                threadLocal.set(simpleDateFormat);
                                dateFormat = simpleDateFormat;
                            }
                        } else {
                            threadLocal = c56872gh.A09;
                            DateFormat dateFormat3 = (DateFormat) threadLocal.get();
                            dateFormat = dateFormat3;
                            if (dateFormat3 == null) {
                                simpleDateFormat = new SimpleDateFormat("MMM d, yyyy h:mm a", c56872gh.A0G);
                                threadLocal.set(simpleDateFormat);
                                dateFormat = simpleDateFormat;
                            }
                        }
                        String str4 = dateFormat.format(date);
                        C24750yX.A0F(str4);
                        betterTextView.setText(str4);
                        ECG.A1B(betterTextView, migColorScheme);
                        if (c38106I7v.A0w().A0U(I51.class, 840769739) != null && ((HT4) c38106I7v.A0w().A0U(I51.class, 840769739)).A0l() != null) {
                            BetterTextView betterTextView2 = messengerAdContextView.A06;
                            betterTextView2.setText(((HT4) c38106I7v.A0w().A0U(I51.class, 840769739)).A0l());
                            AbstractC22355AkG.A16(betterTextView2, migColorScheme);
                            AbstractC36437HSs.A1I(betterTextView2, 1);
                            if (TextUtils.isEmpty(c38106I7v.A0w().A0t(-1359893700))) {
                                messengerAdContextView.A05.setVisibility(8);
                            } else {
                                BetterTextView betterTextView3 = messengerAdContextView.A05;
                                betterTextView3.setText(c38106I7v.A0w().A0t(-1359893700));
                                ECG.A1B(betterTextView3, migColorScheme);
                                AbstractC36437HSs.A1I(betterTextView3, 1);
                            }
                            if (((HT4) c38106I7v.A0w().A0U(I51.class, 840769739)).A0P(I50.class, 2048964395) != null && !TextUtils.isEmpty(((HT4) ((HT4) c38106I7v.A0w().A0U(I51.class, 840769739)).A0P(I50.class, 2048964395)).A0n())) {
                                Uri uriA04 = null;
                                try {
                                    uriA04 = C0C4.A04(((HT4) ((HT4) c38106I7v.A0w().A0U(I51.class, 840769739)).A0P(I50.class, 2048964395)).A0n());
                                } catch (SecurityException | UnsupportedOperationException unused) {
                                }
                                fbDraweeView.A08(uriA04, MessengerAdContextView.A07);
                            }
                        }
                        C24750yX.A0C(c38106I7v.A0w().A0c(1583793193, C38105I7u.class, 1853395224));
                        C37498Hrt c37498Hrt = (C37498Hrt) C1C7.A04(messengerAdContextView.A00, 114993);
                        ImmutableList immutableListA0x = AbstractC165607oQ.A0x(c38106I7v.A0w(), C38105I7u.class, 1583793193, 1853395224);
                        c37498Hrt.A02 = false;
                        c37498Hrt.A01 = immutableListA0x;
                        Iterator<E> it = immutableListA0x.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (!TextUtils.isEmpty(((C38105I7u) it.next()).A0w().A0q())) {
                                    c37498Hrt.A02 = true;
                                }
                            }
                        }
                        HScrollRecyclerView hScrollRecyclerView = messengerAdContextView.A03;
                        hScrollRecyclerView.A19(c37498Hrt);
                        hScrollRecyclerView.A1E(new C23193Ayl(messengerAdContextView, 1));
                        break;
                    }
                } else {
                    jw5.A00();
                    break;
                }
                break;
            case 3:
                AbstractC1519679d abstractC1519679d3 = (AbstractC1519679d) obj;
                JRW jrw = (JRW) this.A01;
                if (abstractC1519679d3 != null && (c38104I7t = (C38104I7t) abstractC1519679d3.A03) != null) {
                    C45V c45v = new C45V();
                    c45v.A04 = C4DM.A05;
                    if (c38104I7t.A0w() != null) {
                        if (!TextUtils.isEmpty(c38104I7t.A0w().A0t(752641086))) {
                            Uri uriA042 = null;
                            try {
                                uriA042 = C0C4.A04(c38104I7t.A0w().A0t(752641086));
                            } catch (SecurityException | UnsupportedOperationException unused2) {
                            }
                            c45v.A03 = uriA042;
                        }
                        if (!TextUtils.isEmpty(c38104I7t.A0w().A0t(2093822798))) {
                            Uri uriA043 = null;
                            try {
                                uriA043 = C0C4.A04(c38104I7t.A0w().A0t(2093822798));
                            } catch (SecurityException | UnsupportedOperationException unused3) {
                            }
                            c45v.A02 = uriA043;
                        }
                        if (!TextUtils.isEmpty(c38104I7t.A0w().A0t(1879474642))) {
                            c45v.A07 = c38104I7t.A0w().A0t(1879474642);
                        }
                    }
                    C6J1 c6j1 = new C6J1();
                    c6j1.A03(jrw.A02);
                    c6j1.A0Z = new VideoDataSource(c45v);
                    C6J8 c6j8A0k = AbstractC36436HSr.A0k(jrw.A00, new VideoPlayerParams(c6j1));
                    if (c38104I7t.A0w() != null && c38104I7t.A0w().A0w() != null && AbstractC22353AkE.A0p(c38104I7t.A0w().A0w(), C38030I4x.class, -1978341071).size() > 0 && AbstractC165607oQ.A0G(AbstractC22353AkE.A0p(c38104I7t.A0w().A0w(), C38030I4x.class, -1978341071), 0).A0R(C38029I4w.class, 1633606461) != null) {
                        String strA0n = ECF.A0Q(AbstractC165607oQ.A0G(AbstractC22353AkE.A0p(c38104I7t.A0w().A0w(), C38030I4x.class, -1978341071), 0), C38029I4w.class, 1633606461).A0n();
                        if (!TextUtils.isEmpty(strA0n)) {
                            c6j8A0k.A04(C2CD.A01(strA0n), "CoverImageParamsKey");
                        }
                    }
                    MessengerAdContextAdItemView messengerAdContextAdItemView = jrw.A01;
                    CallerContext callerContext2 = MessengerAdContextAdItemView.A05;
                    messengerAdContextAdItemView.A03.A0P(c6j8A0k.A01());
                    messengerAdContextAdItemView.setVisibility(0);
                    break;
                } else {
                    jrw.A01.setVisibility(8);
                    break;
                }
                break;
            case 4:
                User user = (User) obj;
                A05((user == null || (str = user.A17) == null || (threadKey = ((C41863Jqj) this.A00).A04) == null || !str.equals(C18O.A0g(threadKey))) ? null : user.A0a.firstName);
                break;
            case 5:
                C38109I7y c38109I7y = (C38109I7y) obj;
                if (c38109I7y != null && c38109I7y.A0w() != null && c38109I7y.A0w().A0L(-227150740, I5D.class, -578615034) != null && C18N.A0J(c38109I7y.A0w(), I5D.class, -227150740, -578615034).A0L(-1615725874, I5C.class, 1094993759) != null) {
                    long jA04 = AbstractC22355AkG.A04(C18N.A0J(c38109I7y.A0w(), I5D.class, -227150740, -578615034).A0L(-1615725874, I5C.class, 1094993759).getIntValue(-683774460));
                    C41736Jmh c41736Jmh = ((JLU) this.A01).A00;
                    C28051Cd c28051Cd = C41736Jmh.A01;
                    C48c c48cA0V = C18P.A0V(c41736Jmh.A00);
                    c48cA0V.CkB(C41736Jmh.A02, jA04);
                    c48cA0V.commit();
                    break;
                }
                break;
            case 6:
                MediaPickerPopupVideoView mediaPickerPopupVideoView = (MediaPickerPopupVideoView) this.A00;
                CallerContext callerContext3 = MediaPickerPopupVideoView.A0A;
                mediaPickerPopupVideoView.A03 = (MediaResource) obj;
                if (mediaPickerPopupVideoView.A07) {
                    mediaPickerPopupVideoView.A0U((FbUserSession) this.A01, EnumC105054wK.A09);
                    mediaPickerPopupVideoView.A07 = false;
                    break;
                }
                break;
            case 7:
                J86 j86 = (J86) obj;
                C37762Hx2 c37762Hx2 = ((JOJ) this.A01).A00;
                if (C18N.A1X(AbstractC36439HSu.A0X(c37762Hx2.A06), 2342155660622828915L) && j86 != null) {
                    Object obj3 = c37762Hx2.A03;
                    if (obj3 instanceof C38967IdB) {
                        String str5 = j86.A01;
                        if (str5 != null) {
                            ((HubIntroBrandingView) obj3).A09.setText(str5);
                        }
                        ImmutableList immutableList3 = j86.A00;
                        if (immutableList3 != null && immutableList3.size() == 3) {
                            HubIntroBrandingView hubIntroBrandingView = (HubIntroBrandingView) c37762Hx2.A03;
                            String str6 = (String) C18N.A0p(immutableList3);
                            String strA0w = C18N.A0w(immutableList3, 1);
                            String strA0w2 = C18N.A0w(immutableList3, 2);
                            HubBrandingPromiseInfoSectionView hubBrandingPromiseInfoSectionView = hubIntroBrandingView.A06;
                            hubBrandingPromiseInfoSectionView.A00.A00.setText(str6);
                            hubBrandingPromiseInfoSectionView.A01.A00.setText(strA0w);
                            hubBrandingPromiseInfoSectionView.A02.A00.setText(strA0w2);
                        }
                    }
                }
                ((NMB) c37762Hx2.A07.get()).A04(PaymentsFlowStep.A1T, c37762Hx2.A01, AbstractC44809L6o.A00(65));
                break;
            case 8:
                StickerSuggestionsResult stickerSuggestionsResult = (StickerSuggestionsResult) ((OperationResult) obj).A09();
                C4G2 c4g2 = ((C42361K4p) this.A00).A02;
                if (c4g2 != null) {
                    Object obj4 = this.A01;
                    ImmutableList immutableListM410of = stickerSuggestionsResult.A00;
                    J2O j2o = new J2O();
                    if (immutableListM410of == null) {
                        immutableListM410of = ImmutableList.m410of();
                    }
                    j2o.A00 = immutableListM410of;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c4g2.CCl(obj4, j2o);
                    break;
                }
                break;
            case 9:
                C41864Jqk c41864Jqk = (C41864Jqk) this.A00;
                ImmutableMap immutableMap = C41864Jqk.A0C;
                c41864Jqk.A02 = null;
                ((J8U) this.A01).A01((JS7) obj);
                break;
        }
    }

    @Override // p000X.C45I
    public void A03(Throwable th) {
        switch (this.f2227$t) {
            case 0:
                C18N.A0I(((C40978Ja8) this.A00).A03).softReport("Loading GDPR CONSENTS", th);
                GDPRConsentsActivity gDPRConsentsActivity = ((JKL) this.A01).A00;
                ImmutableList immutableList = GDPRConsentsActivity.A0K;
                AbstractC36438HSt.A1J(gDPRConsentsActivity);
                C41927Jrs.A02(gDPRConsentsActivity.A07, "fail_loaded");
                GDPRConsentsActivity.A1D(gDPRConsentsActivity);
                break;
            case 1:
                C24750yX.A0G(th, 0);
                C39710Itf c39710Itf = (C39710Itf) this.A01;
                AbstractC90454Kb.A01(c39710Itf.A0B, "switcher_fetch_failure", "fb_android_linking_cache_fx_internal", null, C05A.A03(AbstractC22356AkH.A1b("error_message", th.getMessage(), C18N.A17(AbstractC76793hO.A00(58), ((CallerContext) this.A00).A0G()))));
                ECH.A18(c39710Itf.A03).submit(new KR8(th));
                break;
            case 2:
                ((JW5) this.A01).A00();
                break;
            case 3:
                ((JRW) this.A01).A01.setVisibility(8);
                break;
            case 4:
                A05(null);
                break;
            case 6:
                MediaPickerPopupVideoView mediaPickerPopupVideoView = (MediaPickerPopupVideoView) this.A00;
                CallerContext callerContext = MediaPickerPopupVideoView.A0A;
                RichVideoPlayer richVideoPlayer = mediaPickerPopupVideoView.A04;
                if (richVideoPlayer != null) {
                    richVideoPlayer.setVisibility(4);
                }
                JMB jmb = mediaPickerPopupVideoView.A02;
                if (jmb != null) {
                    jmb.A00.A07.A04();
                }
                C18N.A0I(mediaPickerPopupVideoView.A08).softReport(MediaPickerPopupVideoView.class.getName(), "Failed to fetch media resource for video", th);
                break;
            case 7:
                C37762Hx2 c37762Hx2 = ((JOJ) this.A01).A00;
                ((NMB) c37762Hx2.A07.get()).A05(PaymentsFlowStep.A1T, c37762Hx2.A01, th);
                break;
            case 8:
                C4G2 c4g2 = ((C42361K4p) this.A00).A02;
                if (c4g2 != null) {
                    c4g2.CCM(this.A01, th);
                    break;
                }
                break;
            case 9:
                C41864Jqk c41864Jqk = (C41864Jqk) this.A00;
                ImmutableMap immutableMap = C41864Jqk.A0C;
                c41864Jqk.A02 = null;
                ((J8U) this.A01).A00();
                break;
        }
    }
}
