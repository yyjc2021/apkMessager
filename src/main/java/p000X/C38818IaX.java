package p000X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.rtc.incall.impl.mediasync.playbackview.MediaSyncPlaybackView;
import com.facebook.rsys.cowatch.gen.CowatchCaptionLocale;
import com.facebook.rsys.cowatch.gen.CowatchMediaInfoModel;
import com.facebook.rsys.cowatch.gen.CowatchPlayerApi;
import com.facebook.rsys.cowatch.gen.CowatchPlayerModel;
import com.facebook.rsys.cowatch.gen.CowatchSuggestedContentQueueModel;
import com.facebook.rsys.cowatchad.gen.CowatchAdModel;
import com.facebook.rsys.state.gen.State;
import com.facebook.video.engine.api.VideoDataSource;
import com.facebook.video.engine.api.VideoPlayerParams;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.IaX */
/* loaded from: classes8.dex */
public final class C38818IaX extends C8r3 implements LifecycleObserver {
    public CowatchMediaInfoModel A00;
    public CowatchPlayerModel A01;
    public boolean A02;
    public boolean A03;
    public String A04;
    public final Context A05;
    public final FbUserSession A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final C273418w A0E;
    public final C273418w A0F;
    public final C273418w A0G;
    public final C273418w A0H;
    public final C273418w A0I;
    public final C273418w A0J;
    public final C38808IaN A0K;
    public final InterfaceC44305KuQ A0L;
    public final C41637Jkt A0M;
    public final C39090IgN A0N;
    public final C39091IgO A0O;
    public final C4JB A0P;
    public final C42589KDj A0Q;
    public final C39140IhC A0R;
    public final C39140IhC A0S;
    public final C273418w A0T;
    public final C39105Igd A0U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C38818IaX(FbUserSession fbUserSession, Context context) {
        super("MediaSyncPlaybackRsysPresenter");
        int iA04 = AbstractC93754aD.A04(fbUserSession, context, 1);
        this.A06 = fbUserSession;
        this.A05 = context;
        this.A0T = AbstractC29061Hl.A00(context, fbUserSession, 68177);
        this.A0Q = new C42589KDj(this, iA04);
        this.A0G = C273318u.A01(context, 16396);
        this.A0E = C273318u.A01(context, 114961);
        this.A0J = AbstractC29061Hl.A00(context, fbUserSession, 68132);
        this.A09 = AbstractC29061Hl.A00(context, fbUserSession, 114754);
        AbstractC22352AkD.A0J(context, 147922).get();
        this.A0M = new C41637Jkt(fbUserSession, context);
        this.A0B = AbstractC29061Hl.A00(context, fbUserSession, 114967);
        this.A07 = AbstractC29061Hl.A00(context, fbUserSession, 66071);
        this.A0C = C273318u.A01(context, 67901);
        this.A0D = C273318u.A01(context, 147744);
        this.A08 = AbstractC29061Hl.A00(context, fbUserSession, 68165);
        this.A0H = C273318u.A01(context, 115110);
        this.A0F = C273318u.A01(context, 67899);
        this.A0I = AbstractC29061Hl.A00(context, fbUserSession, 98593);
        this.A0A = AbstractC29061Hl.A00(context, fbUserSession, 114966);
        this.A0L = new C42592KDm(this);
        this.A0P = new C42594KDo(this, iA04);
        this.A0S = C39140IhC.A00(this, 15);
        this.A0R = C39140IhC.A00(this, 14);
        C39105Igd c39105Igd = new C39105Igd(this);
        this.A0U = c39105Igd;
        this.A0N = new C39090IgN(c39105Igd);
        this.A0O = new C39091IgO(c39105Igd);
        this.A0K = new C38808IaN(this, iA04);
    }

    public static final C40561pr A00(C38818IaX c38818IaX) {
        return (C40561pr) C273418w.A0D(c38818IaX.A0T);
    }

    public static final CowatchMediaInfoModel A01(C38818IaX c38818IaX, CowatchPlayerModel cowatchPlayerModel) {
        Collection collection;
        Iterable iterable;
        Object obj = null;
        CowatchMediaInfoModel cowatchMediaInfoModel = cowatchPlayerModel.mediaInfo;
        if (!C18N.A1X(AbstractC36438HSt.A0m(c38818IaX.A0F), 36318926354791142L)) {
            return cowatchMediaInfoModel;
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        if (cowatchMediaInfoModel != null) {
            CowatchSuggestedContentQueueModel cowatchSuggestedContentQueueModel = cowatchPlayerModel.suggestedContentQueue;
            if (cowatchSuggestedContentQueueModel == null || (collection = cowatchSuggestedContentQueueModel.previousMediaInfoModels) == null) {
                collection = C17700kr.A00;
            }
            ArrayList arrayListA0f = AbstractC12100Xa.A0f(cowatchMediaInfoModel, collection);
            CowatchSuggestedContentQueueModel cowatchSuggestedContentQueueModel2 = cowatchPlayerModel.suggestedContentQueue;
            if (cowatchSuggestedContentQueueModel2 == null || (iterable = cowatchSuggestedContentQueueModel2.nextMediaInfoModels) == null) {
                iterable = C17700kr.A00;
            }
            arrayListA0t.addAll(AbstractC12100Xa.A0e(iterable, arrayListA0f));
        }
        Iterator it = arrayListA0t.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if ("".equals(((CowatchMediaInfoModel) next).mediaID)) {
                obj = next;
                break;
            }
        }
        return (CowatchMediaInfoModel) obj;
    }

    public static CowatchPlayerModel A02(C38818IaX c38818IaX) {
        AbstractC186988qx abstractC186988qxA01 = A00(c38818IaX).A01();
        InterfaceC881448s interfaceC881448s = CowatchPlayerModel.CONVERTER;
        C24750yX.A0D(interfaceC881448s);
        return (CowatchPlayerModel) abstractC186988qxA01.A05(interfaceC881448s);
    }

    public static final List A03(CowatchMediaInfoModel cowatchMediaInfoModel) {
        ArrayList arrayList = cowatchMediaInfoModel.captionAvailableLanguages;
        if (arrayList == null) {
            return C17700kr.A00;
        }
        ArrayList arrayListA1R = AnonymousClass177.A1R(arrayList);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            CowatchCaptionLocale cowatchCaptionLocale = (CowatchCaptionLocale) it.next();
            if (cowatchCaptionLocale.localizedLanguage == null) {
                throw AnonymousClass001.A0O();
            }
            String str = cowatchCaptionLocale.locale;
            C24750yX.A0B(str);
            arrayListA1R.add(new BSQ(str, String.valueOf(cowatchCaptionLocale.localizedLanguage), cowatchCaptionLocale.localizedCountry, cowatchCaptionLocale.localizedCreationMethod, cowatchCaptionLocale.captionsUrl, 6));
        }
        return arrayListA1R;
    }

    public static void A04(C38818IaX c38818IaX) {
        A06(c38818IaX, A00(c38818IaX).A01());
    }

    public static final void A05(C38818IaX c38818IaX, CowatchMediaInfoModel cowatchMediaInfoModel, CowatchPlayerModel cowatchPlayerModel) {
        boolean z;
        C41723JmT c41723JmTA0V;
        C41723JmT c41723JmTA0V2;
        C41723JmT c41723JmTA0V3;
        String strA0S;
        C6J8 c6j8;
        if (cowatchMediaInfoModel != null) {
            if (cowatchMediaInfoModel.mediaURL == null && cowatchMediaInfoModel.dashManifest == null) {
                return;
            }
            String str = cowatchMediaInfoModel.mediaID;
            String strA0Z = null;
            if (str != null && !AbstractC18130li.A0Q(str)) {
                strA0Z = AbstractC10760Rg.A0Z(str, cowatchMediaInfoModel.mediaSource);
            }
            boolean zAreEqual = C24750yX.areEqual(strA0Z, c38818IaX.A04);
            C40677JNu c40677JNu = new C40677JNu(cowatchMediaInfoModel);
            if (!zAreEqual && !A08(cowatchPlayerModel)) {
                ((J7P) C273418w.A0D(c38818IaX.A0I)).A00(c40677JNu, cowatchPlayerModel.internal.tabSelectedFromAmdPlayNow);
                if (cowatchMediaInfoModel.mediaType == 1) {
                    c38818IaX.A04 = strA0Z;
                }
            }
            if (!A07(cowatchMediaInfoModel, cowatchPlayerModel) || !AbstractC36440HSv.A1Y(c38818IaX)) {
                C41723JmT c41723JmTA0V4 = AbstractC36439HSu.A0V(c38818IaX);
                if (c41723JmTA0V4 != null) {
                    c41723JmTA0V4.A02(c38818IaX.A06);
                    return;
                }
                return;
            }
            CowatchMediaInfoModel cowatchMediaInfoModel2 = c38818IaX.A00;
            if (!C24750yX.areEqual(cowatchMediaInfoModel2 != null ? cowatchMediaInfoModel2.captionAvailableLanguages : null, cowatchMediaInfoModel.captionAvailableLanguages) && (c41723JmTA0V2 = AbstractC36439HSu.A0V(c38818IaX)) != null && c41723JmTA0V2.A0C && (c41723JmTA0V3 = AbstractC36439HSu.A0V(c38818IaX)) != null) {
                List listA03 = A03(cowatchMediaInfoModel);
                FbUserSession fbUserSession = c38818IaX.A06;
                C24750yX.A0G(listA03, 0);
                C56522SCd c56522SCdA01 = HVB.A01(c41723JmTA0V3.A07);
                if (c56522SCdA01 != null && (strA0S = c56522SCdA01.A0S()) != null) {
                    C6J9 c6j9 = c41723JmTA0V3.A07;
                    if (c6j9 == null) {
                        c6j8 = new C6J8(fbUserSession);
                    } else {
                        c6j8 = new C6J8(fbUserSession);
                        c6j8.A03(c6j9);
                    }
                    c6j8.A04(AbstractC57601Srb.A00(strA0S, listA03, c56522SCdA01.A0V(-1099189116)), "GraphQLMedia");
                    c41723JmTA0V3.A07 = c6j8.A01();
                }
            }
            if (!zAreEqual || ((c41723JmTA0V = AbstractC36439HSu.A0V(c38818IaX)) != null && !c41723JmTA0V.A0C)) {
                c38818IaX.A04 = strA0Z;
                ((JYB) C273418w.A0D(c38818IaX.A0A)).A00();
                C41723JmT c41723JmTA0V5 = AbstractC36439HSu.A0V(c38818IaX);
                if (c41723JmTA0V5 != null) {
                    FbUserSession fbUserSession2 = c38818IaX.A06;
                    String str2 = cowatchMediaInfoModel.mediaID;
                    if (str2 == null) {
                        str2 = "";
                    }
                    String str3 = cowatchMediaInfoModel.mediaURL;
                    String str4 = cowatchMediaInfoModel.dashManifest;
                    long j = cowatchMediaInfoModel.durationMs;
                    String str5 = cowatchMediaInfoModel.thumbnailUrl;
                    boolean z2 = cowatchMediaInfoModel.isLive;
                    boolean z3 = cowatchMediaInfoModel.isReportable;
                    List listA032 = A03(cowatchMediaInfoModel);
                    if (!C18N.A1X(AbstractC36438HSt.A0m(c38818IaX.A0F), 36318926354791142L) || cowatchMediaInfoModel.isNonInteractable) {
                        z = false;
                    } else {
                        C273418w.A0G(c38818IaX.A0C);
                        C272118f.A01(67900);
                        z = true;
                    }
                    String str6 = cowatchMediaInfoModel.mediaTitle;
                    boolean z4 = cowatchMediaInfoModel.isNonInteractable;
                    String str7 = cowatchMediaInfoModel.contentRating;
                    C24750yX.A0G(listA032, 9);
                    C41723JmT.A00(c41723JmTA0V5);
                    C45V c45v = new C45V();
                    c45v.A04 = C4DM.A05;
                    c45v.A07 = str4;
                    if (str3 != null) {
                        Uri uriA04 = null;
                        try {
                            uriA04 = C0C4.A04(str3);
                        } catch (SecurityException | UnsupportedOperationException unused) {
                        }
                        c45v.A03 = uriA04;
                    }
                    C6J1 c6j1 = new C6J1();
                    c6j1.A0s = str2;
                    c6j1.A27 = z;
                    c6j1.A1c = z2;
                    c6j1.A0N = (int) j;
                    c6j1.A2C = true;
                    c6j1.A0Z = new VideoDataSource(c45v);
                    C6J8 c6j8A0k = AbstractC36436HSr.A0k(fbUserSession2, new VideoPlayerParams(c6j1));
                    c6j8A0k.A04(Boolean.valueOf(z3), "ShowReportOptionKey");
                    C2CD c2cdA01 = C2CD.A01(str5);
                    if (c2cdA01 != null) {
                        c6j8A0k.A04(c2cdA01, "CoverImageParamsKey");
                    }
                    if (str6 != null) {
                        c6j8A0k.A04(str6, "CowatchVideoTitle");
                    }
                    if (str7 != null) {
                        c6j8A0k.A04(str7, "CoWatchContentRating");
                    }
                    c6j8A0k.A04(AbstractC57601Srb.A00(str2, listA032, z2), "GraphQLMedia");
                    c6j8A0k.A04(Boolean.valueOf(z4), "IsNonInteractable");
                    C6J9 c6j9A01 = c6j8A0k.A01();
                    c41723JmTA0V5.A05.A03(c41723JmTA0V5.A06, C18170lm.A00);
                    LithoView lithoView = c41723JmTA0V5.A04;
                    if (lithoView != null) {
                        boolean z5 = c41723JmTA0V5.A0A;
                        C40674JNr c40674JNr = new C40674JNr(c41723JmTA0V5);
                        ILX ilx = new ILX();
                        ilx.A02 = z5;
                        ilx.A01 = c6j9A01;
                        ilx.A00 = c40674JNr;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        lithoView.A10(ilx);
                    }
                    c41723JmTA0V5.A07 = c6j9A01;
                    c41723JmTA0V5.A0C = true;
                }
                if (C18N.A1X(AbstractC36438HSt.A0m(c38818IaX.A0F), 36314575554093626L)) {
                    C273418w.A0G(c38818IaX.A0C);
                    C272118f.A01(67900);
                }
            }
            c38818IaX.A01 = cowatchPlayerModel;
            c38818IaX.A00 = cowatchMediaInfoModel;
            if (C24750yX.areEqual(cowatchPlayerModel.mediaID, cowatchMediaInfoModel.mediaID)) {
                int i = cowatchPlayerModel.mediaPlaybackState;
                boolean z6 = true;
                if (i != 2 && i != 1) {
                    z6 = false;
                }
                C41723JmT c41723JmTA0V6 = AbstractC36439HSu.A0V(c38818IaX);
                if (c41723JmTA0V6 != null) {
                    RunnableC43059KWh runnableC43059KWh = new RunnableC43059KWh(c38818IaX, cowatchPlayerModel, z6);
                    if (c41723JmTA0V6.A0B) {
                        runnableC43059KWh.run();
                        return;
                    }
                    List list = c41723JmTA0V6.A08;
                    synchronized (list) {
                        list.add(runnableC43059KWh);
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0080 A[PHI: r13
      0x0080: PHI (r13v1 boolean) = (r13v0 boolean), (r13v4 boolean) binds: [B:125:0x0079, B:127:0x007e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0120  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A06(C38818IaX c38818IaX, AbstractC186988qx abstractC186988qx) {
        C40833JUk c40833JUk;
        CowatchMediaInfoModel cowatchMediaInfoModelA01;
        boolean z;
        int i;
        String str;
        if (AbstractC36440HSv.A1Y(c38818IaX)) {
            State state = (State) AbstractC186988qx.A04(State.CONVERTER, abstractC186988qx);
            if (state != null) {
                int i2 = state.callState;
                if (Integer.valueOf(i2) != null && (i2 == 3 || i2 == 4)) {
                    ((J7P) C273418w.A0D(c38818IaX.A0I)).A00(null, null);
                }
            }
            CowatchPlayerModel cowatchPlayerModel = (CowatchPlayerModel) AbstractC186988qx.A04(CowatchPlayerModel.CONVERTER, abstractC186988qx);
            if (cowatchPlayerModel == null || (cowatchMediaInfoModelA01 = A01(c38818IaX, cowatchPlayerModel)) == null) {
                c40833JUk = new C40833JUk();
            } else {
                CowatchPlayerModel cowatchPlayerModelA02 = A02(c38818IaX);
                C0M4 c0m4 = c38818IaX.A0C.A00;
                c0m4.get();
                C272118f.A01(67900);
                if (cowatchPlayerModelA02 == null) {
                    return;
                }
                if (!cowatchPlayerModelA02.equals(c38818IaX.A01)) {
                    A05(c38818IaX, cowatchMediaInfoModelA01, cowatchPlayerModelA02);
                }
                if (cowatchMediaInfoModelA01.mediaID != null && cowatchMediaInfoModelA01.mediaURL == null && cowatchMediaInfoModelA01.dashManifest == null) {
                    z = true;
                    if (cowatchPlayerModelA02.contentAvailability == 3) {
                    }
                    i = cowatchMediaInfoModelA01.mediaType;
                    boolean z2 = true;
                    if (i == 2) {
                    }
                } else {
                    z = false;
                    i = cowatchMediaInfoModelA01.mediaType;
                    boolean z22 = true;
                    if (i == 2) {
                        z22 = false;
                        boolean z3 = i == 1;
                        Integer numA00 = JEX.A00(cowatchMediaInfoModelA01.mediaSource);
                        boolean zA08 = A08(cowatchPlayerModelA02);
                        String str2 = cowatchMediaInfoModelA01.mediaTitle;
                        String str3 = cowatchMediaInfoModelA01.mediaSubtitle;
                        boolean z4 = cowatchPlayerModelA02.contentAvailability == 3;
                        if (cowatchPlayerModelA02.mediaPlaybackState == 3 && zA08 && cowatchPlayerModelA02.mediaID == null && C18N.A1X(AbstractC36438HSt.A0m(c38818IaX.A0F), 36313974259916794L)) {
                            C118295hQ.A00(c38818IaX.A06, (C118295hQ) C273418w.A0D(c38818IaX.A0E), "cowatch_nullstate_amd_shown");
                            c38818IaX.A0c();
                        }
                        c40833JUk = new C40833JUk();
                        c0m4.get();
                        C272118f.A01(67900);
                        c40833JUk.A03 = Float.valueOf(cowatchMediaInfoModelA01.mediaAspectRatio).toString();
                        c40833JUk.A09 = str2;
                        c40833JUk.A08 = str3;
                        c40833JUk.A02 = numA00;
                        C2N6.A07(numA00, "contentSource");
                        if (!c40833JUk.A0A.contains("contentSource")) {
                            HashSet hashSet = new HashSet(c40833JUk.A0A);
                            c40833JUk.A0A = hashSet;
                            hashSet.add("contentSource");
                        }
                        c40833JUk.A0M = z22;
                        C0M4 c0m42 = c38818IaX.A0J.A00;
                        boolean zA05 = ((C40601pw) c0m42.get()).A05();
                        boolean z5 = true;
                        if (!cowatchMediaInfoModelA01.isNonInteractable) {
                            c0m4.get();
                            C272118f.A01(67900);
                            z5 = false;
                        }
                        boolean z6 = true;
                        if (!A07(cowatchMediaInfoModelA01, cowatchPlayerModelA02)) {
                            boolean z7 = c38818IaX.A02;
                            boolean z8 = !zA05 && (z5 || A08(cowatchPlayerModelA02) || ((C40785JSf) C273418w.A0D(c38818IaX.A0M.A05)).A02);
                            if (!z7 && !z8) {
                                z6 = false;
                            }
                            c40833JUk.A0E = z6;
                            c40833JUk.A0B = !zA08;
                            c40833JUk.A0L = c38818IaX.A03;
                            boolean z9 = false;
                            if (!((C40601pw) c0m42.get()).A05()) {
                                AbstractC186988qx abstractC186988qxA01 = A00(c38818IaX).A01();
                                InterfaceC881448s interfaceC881448s = CowatchAdModel.CONVERTER;
                                C24750yX.A0D(interfaceC881448s);
                                abstractC186988qxA01.A05(interfaceC881448s);
                                c0m4.get();
                                C272118f.A01(67900);
                                z9 = !A08(cowatchPlayerModelA02);
                            }
                            c40833JUk.A0O = z9;
                            c40833JUk.A0N = true;
                            c40833JUk.A0K = ((C40601pw) c0m42.get()).A05();
                            C0M4 c0m43 = c38818IaX.A09.A00;
                            c40833JUk.A0D = ((JYG) c0m43.get()).A07;
                            c40833JUk.A00 = ((JYG) c0m43.get()).A00;
                            c40833JUk.A01 = ((JYG) c0m43.get()).A01;
                            c40833JUk.A0C = zA08;
                            c40833JUk.A0F = true;
                            c40833JUk.A07 = cowatchMediaInfoModelA01.placeholderTitle;
                            c40833JUk.A06 = cowatchMediaInfoModelA01.placeholderMessage;
                            boolean z10 = true;
                            if (!cowatchMediaInfoModelA01.isNonInteractable) {
                                c0m4.get();
                                C272118f.A01(67900);
                                z10 = false;
                            }
                            c40833JUk.A0J = z10;
                            CowatchMediaInfoModel cowatchMediaInfoModel = cowatchPlayerModelA02.mediaInfo;
                            c40833JUk.A0G = C24750yX.areEqual(cowatchMediaInfoModel != null ? cowatchMediaInfoModel.mediaID : null, cowatchMediaInfoModelA01.mediaID);
                            c40833JUk.A0I = z;
                            c40833JUk.A0H = z4;
                            int iIntValue = numA00.intValue();
                            if (iIntValue == 1) {
                                c40833JUk.A05 = cowatchMediaInfoModelA01.mediaURL;
                                c40833JUk.A04 = cowatchMediaInfoModelA01.ownerAvatarURL;
                            } else if (iIntValue != 3) {
                                if (iIntValue == 0) {
                                    str = cowatchMediaInfoModelA01.mediaFallbackURL;
                                    c40833JUk.A05 = str;
                                }
                            } else if (z3) {
                                str = cowatchMediaInfoModelA01.mediaURL;
                                c40833JUk.A05 = str;
                            }
                        }
                    }
                }
            }
            C42599KDt c42599KDt = new C42599KDt();
            c42599KDt.A0B = c40833JUk.A0B;
            c42599KDt.A03 = c40833JUk.A03;
            c42599KDt.A04 = c40833JUk.A04;
            c42599KDt.A00 = c40833JUk.A00;
            c42599KDt.A01 = c40833JUk.A01;
            c42599KDt.A02 = c40833JUk.A02;
            c42599KDt.A05 = c40833JUk.A05;
            c42599KDt.A0C = c40833JUk.A0C;
            c42599KDt.A0D = c40833JUk.A0D;
            c42599KDt.A0E = c40833JUk.A0E;
            c42599KDt.A0F = c40833JUk.A0F;
            c42599KDt.A0G = c40833JUk.A0G;
            c42599KDt.A0H = c40833JUk.A0H;
            c42599KDt.A0I = c40833JUk.A0I;
            c42599KDt.A0J = c40833JUk.A0J;
            c42599KDt.A0K = c40833JUk.A0K;
            c42599KDt.A0L = c40833JUk.A0L;
            c42599KDt.A0M = c40833JUk.A0M;
            c42599KDt.A06 = c40833JUk.A06;
            c42599KDt.A07 = c40833JUk.A07;
            c42599KDt.A0N = c40833JUk.A0N;
            c42599KDt.A0O = c40833JUk.A0O;
            c42599KDt.A08 = c40833JUk.A08;
            c42599KDt.A09 = c40833JUk.A09;
            c42599KDt.A0A = Collections.unmodifiableSet(c40833JUk.A0A);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c38818IaX.A0a(c42599KDt);
        }
    }

    public static final boolean A07(CowatchMediaInfoModel cowatchMediaInfoModel, CowatchPlayerModel cowatchPlayerModel) {
        String str;
        if (cowatchMediaInfoModel == null || (str = cowatchMediaInfoModel.mediaID) == null || str.length() == 0 || cowatchMediaInfoModel.mediaType != 2) {
            return false;
        }
        int i = cowatchPlayerModel.mediaPlaybackState;
        return i == 1 || i == 0 || i == 2;
    }

    public static final boolean A08(CowatchPlayerModel cowatchPlayerModel) {
        int i = cowatchPlayerModel.mediaPlaybackState;
        if (i == 4 || i == 5) {
            return true;
        }
        return i == 3 && cowatchPlayerModel.contentAvailability != 3;
    }

    @Override // p000X.C8r3
    public void A0W() {
        if (AbstractC36440HSv.A1Y(this)) {
            Context context = ((View) ((L6C) A0V().get())).getContext();
            if (context instanceof FragmentActivity) {
                C24750yX.A0K(context, AbstractC165597oP.A00(40));
                Lifecycle lifecycle = ((ComponentActivity) context).getLifecycle();
                if (lifecycle != null) {
                    lifecycle.removeObserver(this);
                }
            }
            C41723JmT c41723JmTA0V = AbstractC36439HSu.A0V(this);
            if (c41723JmTA0V != null) {
                c41723JmTA0V.A02(this.A06);
            }
        }
        C41723JmT c41723JmTA0V2 = AbstractC36439HSu.A0V(this);
        if (c41723JmTA0V2 == null) {
            throw AnonymousClass001.A0P("Video Player is null");
        }
        C39090IgN c39090IgN = this.A0N;
        C6IC c6icA01 = c41723JmTA0V2.A01();
        if (c6icA01 != null) {
            c6icA01.A0B(c39090IgN);
        }
        C39091IgO c39091IgO = this.A0O;
        C6IC c6icA012 = c41723JmTA0V2.A01();
        if (c6icA012 != null) {
            c6icA012.A0B(c39091IgO);
        }
        C39140IhC c39140IhC = this.A0S;
        C6IC c6icA013 = c41723JmTA0V2.A01();
        if (c6icA013 != null) {
            c6icA013.A0B(c39140IhC);
        }
        C39140IhC c39140IhC2 = this.A0R;
        C6IC c6icA014 = c41723JmTA0V2.A01();
        if (c6icA014 != null) {
            c6icA014.A0B(c39140IhC2);
        }
        this.A01 = null;
        if (!C18N.A1X(AbstractC36438HSt.A0m(this.A0F), 36318926354791142L)) {
            ((J7P) C273418w.A0D(this.A0I)).A00(null, null);
        }
        this.A04 = null;
        A00(this).A02(this.A0Q);
        ((JYG) C273418w.A0D(this.A09)).A02(this.A0K);
        ((C40601pw) C273418w.A0D(this.A0J)).A03(this.A0P);
        C41637Jkt c41637Jkt = this.A0M;
        C40785JSf c40785JSf = (C40785JSf) C273418w.A0D(c41637Jkt.A05);
        J0M j0m = c41637Jkt.A08;
        C24750yX.A0G(j0m, 0);
        c40785JSf.A03.remove(j0m);
        C0M4 c0m4 = c41637Jkt.A01;
        ((C8J7) c0m4.get()).A09(c41637Jkt.A06);
        C8J7 c8j7 = (C8J7) c0m4.get();
        if (!c8j7.A0B) {
            c8j7.A0B = true;
            Iterator it = c8j7.A0S.iterator();
            while (it.hasNext()) {
                ((AbstractC190188xX) it.next()).A04();
            }
            C8J7.A01(c8j7);
        }
        ((C40601pw) c41637Jkt.A04.get()).A03(c41637Jkt.A09);
        ((JYG) c41637Jkt.A03.get()).A02(c41637Jkt.A07);
        C41723JmT c41723JmT = c41637Jkt.A00;
        if (c41723JmT != null) {
            C39140IhC c39140IhC3 = c41637Jkt.A0A;
            C6IC c6icA015 = c41723JmT.A01();
            if (c6icA015 != null) {
                c6icA015.A0B(c39140IhC3);
            }
        }
        c41637Jkt.A00 = null;
        Set set = c41637Jkt.A0B;
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            set.remove(it2.next());
        }
        AbstractC93754aD.A0I(this.A0G).removeCallbacksAndMessages(null);
    }

    @Override // p000X.C8r3
    public /* bridge */ /* synthetic */ void A0Y(InterfaceC21975AdY interfaceC21975AdY) {
        L6C l6c = (L6C) interfaceC21975AdY;
        C24750yX.A0G(l6c, 0);
        C40561pr c40561prA00 = A00(this);
        C42589KDj c42589KDj = this.A0Q;
        c40561prA00.A03(c42589KDj, C18170lm.A00);
        c42589KDj.CFc(A00(this).A01());
        MediaSyncPlaybackView mediaSyncPlaybackView = (MediaSyncPlaybackView) l6c;
        C41723JmT c41723JmT = mediaSyncPlaybackView.A0H;
        if (c41723JmT == null) {
            throw AnonymousClass001.A0P("Video Player is null");
        }
        C41637Jkt c41637Jkt = this.A0M;
        InterfaceC44305KuQ interfaceC44305KuQ = this.A0L;
        C24750yX.A0G(interfaceC44305KuQ, 0);
        C40785JSf c40785JSf = (C40785JSf) C273418w.A0D(c41637Jkt.A05);
        J0M j0m = c41637Jkt.A08;
        C24750yX.A0G(j0m, 0);
        c40785JSf.A03.add(j0m);
        ((C8J7) c41637Jkt.A01.get()).A08(c41637Jkt.A06);
        ((C40601pw) c41637Jkt.A04.get()).A02(c41637Jkt.A09);
        ((JYG) c41637Jkt.A03.get()).A01(c41637Jkt.A07);
        c41637Jkt.A0B.add(interfaceC44305KuQ);
        c41637Jkt.A00 = c41723JmT;
        AbstractC1521779z abstractC1521779z = new AbstractC1521779z[]{c41637Jkt.A0A}[0];
        C6IC c6icA01 = c41723JmT.A01();
        if (c6icA01 != null) {
            c6icA01.Cm7(abstractC1521779z);
        } else {
            c41723JmT.A09.add(abstractC1521779z);
        }
        C41723JmT c41723JmT2 = c41637Jkt.A00;
        C24750yX.A0F(c41723JmT2);
        KSE kse = new KSE(c41637Jkt);
        if (c41723JmT2.A0B) {
            kse.run();
        } else {
            List list = c41723JmT2.A08;
            synchronized (list) {
                list.add(kse);
            }
        }
        ((JYG) C273418w.A0D(this.A09)).A01(this.A0K);
        ((C40601pw) C273418w.A0D(this.A0J)).A02(this.A0P);
        Context context = mediaSyncPlaybackView.getContext();
        if (context instanceof FragmentActivity) {
            C24750yX.A0K(context, AbstractC165597oP.A00(40));
            Lifecycle lifecycle = ((ComponentActivity) context).getLifecycle();
            if (lifecycle != null) {
                lifecycle.addObserver(this);
            }
        }
        AbstractC1521779z[] abstractC1521779zArr = {this.A0N, this.A0O, this.A0S, this.A0R};
        int i = 0;
        do {
            AbstractC1521779z abstractC1521779z2 = abstractC1521779zArr[i];
            C6IC c6icA012 = c41723JmT.A01();
            if (c6icA012 != null) {
                c6icA012.Cm7(abstractC1521779z2);
            } else {
                c41723JmT.A09.add(abstractC1521779z2);
            }
            i++;
        } while (i < 4);
        AbstractC93754aD.A0I(this.A0G).post(new KSF(this));
    }

    public void A0b() {
        ((J6D) C273418w.A0D(this.A0B)).A00 = 1;
        CowatchPlayerApi cowatchPlayerApi = (CowatchPlayerApi) C273318u.A05(this.A05, 66760);
        if (cowatchPlayerApi != null) {
            cowatchPlayerApi.endSession("close_button", "media_player");
        }
        ((C118295hQ) C273418w.A0D(this.A0E)).A03(this.A06, "close_button");
    }

    public void A0c() {
        CowatchPlayerModel cowatchPlayerModelA02 = A02(this);
        if (cowatchPlayerModelA02 != null) {
            ((C8J7) C273418w.A0D(this.A07)).A0A(C0RG.A00);
            if (JEX.A00(cowatchPlayerModelA02.mediaSource) != C0RG.A01) {
                C273418w.A0G(this.A0D);
            } else {
                ((InterfaceC22289Aj9) C273418w.A0D(this.A08)).DAQ(7);
            }
        }
    }

    public void A0d(int i) {
        this.A03 = AnonymousClass001.A1P(i, 1);
        ((C118295hQ) C273418w.A0D(this.A0E)).A02(this.A06);
        if (AbstractC36440HSv.A1Y(this)) {
            A04(this);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        CowatchPlayerModel cowatchPlayerModelA02 = A02(this);
        if (cowatchPlayerModelA02 != null) {
            int i = cowatchPlayerModelA02.mediaPlaybackState;
            if (Integer.valueOf(i) != null && (i == 5 || i == 4)) {
                AbstractC93754aD.A0I(this.A0G).post(new RunnableC43022KUw(this, cowatchPlayerModelA02));
            }
        }
        ((C118295hQ) C273418w.A0D(this.A0E)).A02(this.A06);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onStopped() {
        C41723JmT c41723JmTA0V;
        if (!AbstractC36440HSv.A1Y(this) || (c41723JmTA0V = AbstractC36439HSu.A0V(this)) == null) {
            return;
        }
        c41723JmTA0V.A02(this.A06);
    }
}
