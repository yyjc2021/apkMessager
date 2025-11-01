package p000X;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewManager;
import android.view.animation.LinearInterpolator;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.airbnb.lottie.LottieAnimationView;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.parcel.OpaqueParcelable;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.litho.ComponentTree;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.dialog.MenuDialogFragment;
import com.facebook.messaging.dialog.MenuDialogItem;
import com.facebook.messaging.dialog.MenuDialogParams;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.msys.thread.writewithai.event.WriteWithAiLoggingEvent;
import com.facebook.messaging.msys.thread.writewithai.event.WriteWithAiUndoLoggingEvent;
import com.facebook.messaging.reactions.MessageReactionsOverlayFragment;
import com.facebook.messaging.sharedalbum.model.SharedAlbumArgs;
import com.facebook.messaging.wellbeing.safetyecosystem.broadcastchannels.plugins.informtreatment.informtreatmentmustachetextv2.InformTreatmentMustacheTextV2Implementation;
import com.facebook.messaging.wellbeing.supportinclusion.plugins.proactivewarning.threadviewbanner.ProactiveWarningThreadViewBanner;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.note.music.musicpicker.MusicPickerBottomSheetFragment;
import com.facebook.presence.note.music.musicpicker.model.MusicData;
import com.facebook.runtimepermissions.RequestPermissionsConfig;
import com.facebook.user.model.User;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.instagram.common.p124ui.widget.reboundviewpager.ReboundViewPager;
import com.mapbox.mapboxsdk.C0424R;
import com.mapbox.mapboxsdk.location.LocationComponentOptions;
import dalvik.annotation.optimization.NeverInline;
import java.lang.reflect.InvocationTargetException;
import java.text.BreakIterator;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.AmC */
/* loaded from: classes6.dex */
public final class C22472AmC extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f937$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22472AmC(int i, Object obj, Object obj2, Object obj3) {
        super(0);
        this.f937$t = i;
        this.A01 = obj;
        this.A02 = obj2;
        this.A00 = obj3;
    }

    public static Object A00(C22472AmC c22472AmC) {
        boolean z;
        FragmentActivity fragmentActivity;
        C36624HaZ c36624HaZ = null;
        InterfaceC44543KyP interfaceC44543KyP = null;
        InterfaceC44543KyP interfaceC44543KyP2 = (InterfaceC44543KyP) c22472AmC.A01;
        if (interfaceC44543KyP2 != null) {
            c36624HaZ = (C36624HaZ) c22472AmC.A00;
            z = true;
            interfaceC44543KyP = interfaceC44543KyP2;
        } else {
            z = false;
        }
        NEW r1 = NEW.A00;
        String str = (String) NMy.A03.A0S();
        if (str == null || (fragmentActivity = (FragmentActivity) r1.A00(str)) == null) {
            throw AnonymousClass001.A0P("No active consent flow is opened!");
        }
        Fragment fragmentA0a = fragmentActivity.BH4().A0a("consent_screen");
        if (fragmentA0a == null) {
            throw AnonymousClass001.A0P("No active screen is opened!");
        }
        if (z) {
            AbstractC36680HbT.A00(c36624HaZ, C44871L9k.A01, interfaceC44543KyP);
        }
        AbstractC22359AkK.A1D(fragmentA0a, fragmentActivity.BH4());
        return C0Es.A00;
    }

    public static Object A01(C22472AmC c22472AmC) {
        C1075453g c1075453g = (C1075453g) c22472AmC.A00;
        AbstractC22361AkM.A1K(c1075453g);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        C24150Bb9 c24150Bb9 = (C24150Bb9) c22472AmC.A02;
        valueAnimatorOfFloat.addUpdateListener(new C22808As2((C45441zC) c22472AmC.A01, 15));
        valueAnimatorOfFloat.setDuration(c24150Bb9.A00);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        C0ID.A00(valueAnimatorOfFloat);
        c1075453g.A01(valueAnimatorOfFloat);
        return AbstractC22352AkD.A0K(C29681Dwa.A01(c1075453g, 43));
    }

    public static Object A02(C22472AmC c22472AmC) {
        C48192Mvg c48192Mvg = (C48192Mvg) c22472AmC.A02;
        AbstractCollection abstractCollection = (AbstractCollection) c22472AmC.A01;
        C24750yX.A0G(abstractCollection, 1);
        Iterator it = abstractCollection.iterator();
        while (it.hasNext()) {
            C28051Cd c28051CdA0K = C18O.A0K(AbstractC121185nL.A07, Uri.encode(AnonymousClass001.A0h(it)));
            C18P.A13(c48192Mvg.A02.A00, C273418w.A0A(c48192Mvg.A03), c28051CdA0K);
        }
        return C0Es.A00;
    }

    public static Object A03(C22472AmC c22472AmC) {
        String str;
        ThreadKey threadKey;
        String str2;
        C195849Lf c195849Lf = (C195849Lf) c22472AmC.A02;
        C205909pl c205909pl = c195849Lf.A03;
        C03G c03g = (C03G) c22472AmC.A01;
        MenuDialogParams menuDialogParams = (MenuDialogParams) c03g.element;
        AC9 ac9 = c205909pl.A00.A09;
        if (ac9 != null) {
            MenuDialogFragment menuDialogFragmentA06 = MenuDialogFragment.A06(menuDialogParams);
            MessageReactionsOverlayFragment messageReactionsOverlayFragment = (MessageReactionsOverlayFragment) ac9.A00;
            Capabilities capabilities = MessageReactionsOverlayFragment.A0e;
            ThreadSummary threadSummary = messageReactionsOverlayFragment.A06;
            if (threadSummary != null && threadSummary.A0i.A17()) {
                C22724AqU c22724AqU = (C22724AqU) AbstractC272018e.A05(83048);
                ThreadSummary threadSummary2 = messageReactionsOverlayFragment.A06;
                ThreadKey threadKey2 = threadSummary2.A0g;
                String string = threadKey2 != null ? Long.toString(threadKey2.A0w()) : null;
                String string2 = Long.toString(threadSummary2.A06);
                String string3 = Long.toString(threadSummary2.A0i.A04);
                Message message = messageReactionsOverlayFragment.A05;
                AnonymousClass066.A00(message);
                if (message.A0L != null) {
                    Message message2 = messageReactionsOverlayFragment.A05;
                    AnonymousClass066.A00(message2);
                    str2 = message2.A0L.A0G.f3830id;
                } else {
                    str2 = null;
                }
                FbUserSession fbUserSession = messageReactionsOverlayFragment.A01;
                AnonymousClass066.A00(fbUserSession);
                c22724AqU.A03(new CommunityMessagingLoggerModel(null, null, string, string2, string3, str2, AbstractC76793hO.A00(38), "long_press_options", "render_more_actions", "thread_view", null, AbstractC26305CbE.A00(messageReactionsOverlayFragment.getContext(), fbUserSession, messageReactionsOverlayFragment.A06)));
            }
            C4GG it = menuDialogParams.A01.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                MenuDialogItem menuDialogItem = (MenuDialogItem) it.next();
                if (messageReactionsOverlayFragment.A06 != null && menuDialogItem.A02 == FN2.A0H.f1747id) {
                    C26996Cmy c26996Cmy = (C26996Cmy) messageReactionsOverlayFragment.A0Y.get();
                    FbUserSession fbUserSession2 = messageReactionsOverlayFragment.A01;
                    AnonymousClass066.A00(fbUserSession2);
                    ThreadKey threadKey3 = messageReactionsOverlayFragment.A06.A0i;
                    Message message3 = messageReactionsOverlayFragment.A05;
                    AnonymousClass066.A00(message3);
                    C24750yX.A0H(fbUserSession2, 0, message3);
                    if (threadKey3 != null && threadKey3.A17()) {
                        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "message_action");
                        if (c62112rgA0A.isSampled() && (str = message3.A1f) != null && (threadKey = message3.A0V) != null) {
                            long jA0w = threadKey.A0w();
                            c62112rgA0A.A7f("action", "create_prompt_menu_item_impression");
                            AbstractC93734aB.A1M(c62112rgA0A, "message_action_menu");
                            c62112rgA0A.A7f("message_type", ((C82883ss) C273418w.A0D(c26996Cmy.A00)).A01(fbUserSession2, message3));
                            c62112rgA0A.A7f("thread_type", "group");
                            c62112rgA0A.A7f("mid", str);
                            c62112rgA0A.A7f("reaction", "NULL");
                            c62112rgA0A.A7f(AbstractC93724aA.A00(449), "NULL");
                            c62112rgA0A.A6X(AbstractC93724aA.A00(477), Long.valueOf(jA0w));
                            c62112rgA0A.A7f("recipient_id", null);
                            c62112rgA0A.A6X(AbstractC93724aA.A00(HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH), null);
                            c62112rgA0A.A6Z("extra", null);
                            c62112rgA0A.Beo();
                        }
                    }
                }
            }
            menuDialogFragmentA06.A02 = ac9;
            menuDialogFragmentA06.A0x(messageReactionsOverlayFragment.getChildFragmentManager(), "more menu");
        }
        ((C114775aW) c22472AmC.A00).A0C(AbstractC76793hO.A00(25));
        c195849Lf.A04.invoke(c03g.element, AnonymousClass001.A0K());
        return C0Es.A00;
    }

    public static Object A04(C22472AmC c22472AmC) {
        C2JG c2jg = (C2JG) c22472AmC.A01;
        Iterable iterable = (Iterable) c2jg.A00();
        ArrayList arrayListA1S = AnonymousClass177.A1S(iterable);
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayListA1S.add(((C23902BQf) it.next()).A0D);
        }
        AbstractC26194CXw abstractC26194CXw = ((C24698Bjz) c22472AmC.A02).A02;
        Iterable iterable2 = (Iterable) c2jg.A00();
        ArrayList arrayListA1S2 = AnonymousClass177.A1S(iterable2);
        Iterator it2 = iterable2.iterator();
        while (it2.hasNext()) {
            arrayListA1S2.add(((C23902BQf) it2.next()).A04);
        }
        Function0 function0 = (Function0) c22472AmC.A00;
        C78 c78 = (C78) abstractC26194CXw;
        C24750yX.A0G(function0, 1);
        ArrayList arrayListA1S3 = AnonymousClass177.A1S(arrayListA1S);
        Iterator it3 = arrayListA1S.iterator();
        while (it3.hasNext()) {
            C18N.A1R(arrayListA1S3, C78.A00(c78, AnonymousClass001.A0h(it3)));
        }
        C22470AmA c22470AmAA0Y = AbstractC22357AkI.A0Y(c78.A04);
        SharedAlbumArgs sharedAlbumArgs = c78.A07;
        ThreadKey threadKey = sharedAlbumArgs.A01;
        ArrayList arrayListA1S4 = AnonymousClass177.A1S(arrayListA1S);
        Iterator it4 = arrayListA1S.iterator();
        while (it4.hasNext()) {
            C18N.A1R(arrayListA1S4, Long.parseLong(AnonymousClass001.A0h(it4)));
        }
        long j = sharedAlbumArgs.A00;
        C24750yX.A0G(threadKey, 0);
        C22470AmA.A03(EnumC26024CNy.ALBUM_VIEWER_SELECT, EnumC26018CNs.NONE, threadKey, c22470AmAA0Y, "click", "button_save", arrayListA1S4, arrayListA1S3, j);
        CallerContext callerContextA0B = CallerContext.A0B("SharedAlbumViewerListenerImpl");
        C137366cA c137366cA = (C137366cA) C273418w.A0D(c78.A05);
        FbUserSession fbUserSession = c78.A02;
        C24750yX.A0F(callerContextA0B);
        Context contextA0B = AbstractC93734aB.A0B(c78.A00);
        InterfaceC165107nL interfaceC165107nL = c78.A0C;
        List listA0j = AbstractC12100Xa.A0j(arrayListA1S2);
        RequestPermissionsConfig requestPermissionsConfig = C137366cA.A05;
        c137366cA.A0A(contextA0B, fbUserSession, callerContextA0B, interfaceC165107nL, listA0j, false);
        function0.invoke();
        return C0Es.A00;
    }

    public static Object A05(C22472AmC c22472AmC) {
        ReentrantReadWriteLock.WriteLock writeLock;
        String str = (String) NMy.A03.removeLast();
        C36624HaZ c36624HaZ = (C36624HaZ) c22472AmC.A00;
        if (c36624HaZ != null) {
            C24750yX.A0G(str, 0);
            writeLock = DAe.A02.writeLock();
            C24750yX.A0C(writeLock);
            writeLock.lock();
            try {
                AbstractC26087CRf abstractC26087CRf = (AbstractC26087CRf) DAe.A00.get(str);
                if (abstractC26087CRf != null) {
                    abstractC26087CRf.A00 = c36624HaZ;
                }
            } finally {
                writeLock.unlock();
            }
        }
        C24750yX.A0G(str, 0);
        C03S.A01(C18N.A17("flowName", AbstractC12100Xa.A0W(AbstractC18130li.A0M(str, new char[]{'$'}, 0))));
        int iOrdinal = ((MGJ) c22472AmC.A02).ordinal();
        if (iOrdinal == 0) {
            DAe.A01(str);
        } else if (iOrdinal == 1) {
            DAe.A03(str);
        } else if (iOrdinal == 2) {
            DAe.A04(str);
        } else {
            if (iOrdinal != 3) {
                throw C18N.A16();
            }
            DAe.A02(str);
        }
        C47830Mox c47830Mox = new C47830Mox((C47895Mq5) c22472AmC.A01);
        writeLock = DAe.A02.writeLock();
        C24750yX.A0C(writeLock);
        writeLock.lock();
        DAe.A01.put(str, c47830Mox);
        writeLock.unlock();
        Activity activityA00 = NEW.A00.A00(str);
        if (activityA00 == null) {
            return null;
        }
        activityA00.finish();
        return C0Es.A00;
    }

    public static Object A06(C22472AmC c22472AmC) {
        C24622Bil c24622Bil = (C24622Bil) c22472AmC.A02;
        C479229a c479229a = (C479229a) c22472AmC.A00;
        boolean zA1X = C18N.A1X(C1CO.A0A(c24622Bil.A00), 36325175532214462L);
        float[] fArr = new float[8];
        int i = 0;
        do {
            fArr[i] = AbstractC165637oT.A05(c479229a, 10.0d);
            i++;
        } while (i < 8);
        RoundRectShape roundRectShape = new RoundRectShape(fArr, null, null);
        MigColorScheme migColorScheme = c24622Bil.A03;
        int iB7V = zA1X ? migColorScheme.B7V() : migColorScheme.CsG(new C2O6(migColorScheme.BHB(), migColorScheme.B7V()));
        ShapeDrawable shapeDrawable = new ShapeDrawable(roundRectShape);
        shapeDrawable.getPaint().setColor(iB7V);
        shapeDrawable.mutate();
        return shapeDrawable;
    }

    public static Object A07(C22472AmC c22472AmC) {
        C2JG c2jg = (C2JG) c22472AmC.A01;
        AbstractCollection abstractCollection = (AbstractCollection) c2jg.A00();
        MusicData musicData = ((C25228Bsf) c22472AmC.A02).A0E;
        Object obj = ((C03G) c22472AmC.A00).element;
        CJA cja = CJA.A03;
        if (musicData != null) {
            AbstractC22359AkK.A1T(cja, abstractCollection);
        } else {
            AbstractC22359AkK.A1S(cja, abstractCollection);
        }
        CJA cja2 = CJA.A02;
        if (obj != null) {
            AbstractC22359AkK.A1T(cja2, abstractCollection);
        } else {
            AbstractC22359AkK.A1S(cja2, abstractCollection);
        }
        if (abstractCollection.equals(abstractCollection)) {
            return null;
        }
        c2jg.A05(C22663ApP.A01(abstractCollection, 41));
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:309:0x02ba A[PHI: r1
      0x02ba: PHI (r1v24 java.lang.Integer) = (r1v23 java.lang.Integer), (r1v25 java.lang.Integer) binds: [B:306:0x02b0, B:308:0x02b8] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A08(C22472AmC c22472AmC, int i) {
        Function0 c50888OgQ;
        int i2;
        Object obj;
        C37131Hj2 c37131Hj2;
        List<String> queryParameters;
        switch (i) {
            case 9:
                C1075453g c1075453g = (C1075453g) c22472AmC.A01;
                c1075453g.A01(c22472AmC.A00);
                c50888OgQ = new C22490AmU(15, c22472AmC.A02, c1075453g);
                return AbstractC22352AkD.A0K(c50888OgQ);
            case 10:
            case 11:
            case 12:
            case 13:
            case 15:
            case 16:
            case 17:
            case 18:
            case 23:
            case 24:
            case 25:
            case 26:
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
            case 46:
            case 47:
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
            default:
                ((InterfaceC22333Aju) ((InterfaceC21885Ac4) c22472AmC.A02)).BUi((C80023nd) c22472AmC.A00, c22472AmC.A01);
                return C0Es.A00;
            case 14:
                C24530BhH c24530BhH = (C24530BhH) c22472AmC.A02;
                C479229a c479229a = (C479229a) c22472AmC.A01;
                String str = c24530BhH.A03;
                int i3 = c24530BhH.A00;
                C57162hE c57162hE = (C57162hE) AbstractC22352AkD.A0n(c22472AmC.A00);
                if (str.length() > i3) {
                    BreakIterator characterInstance = BreakIterator.getCharacterInstance();
                    characterInstance.setText(str);
                    characterInstance.preceding(i3 + 1);
                    C25503Bxf.A07(c479229a.A06, c57162hE, C24750yX.A05(c24530BhH.A03, 0, characterInstance.current()));
                }
                c50888OgQ = new C8sD(23);
                return AbstractC22352AkD.A0K(c50888OgQ);
            case 19:
                FbUserSession fbUserSession = (FbUserSession) c22472AmC.A00;
                C200519em c200519em = (C200519em) c22472AmC.A02;
                C273418w.A0G(c200519em.A02);
                C1OB c1obA02 = C1O9.A02(fbUserSession);
                AbstractC91064Mx abstractC91064Mx = (AbstractC91064Mx) c22472AmC.A01;
                AbstractC93734aB.A1N(abstractC91064Mx, 322006035685628L);
                return C2AA.A02(new C28510Dc0((Function1) new C22538AnI(14, fbUserSession, c200519em), 15), c1obA02.A06(abstractC91064Mx), C273418w.A0E(c200519em.A01));
            case 20:
                C90h c90h = (C90h) c22472AmC.A01;
                ((C4N0) C273418w.A0D(c90h.A03)).A04(c90h);
                ((InterfaceC186928qq) c22472AmC.A00).Cox((C97p) c22472AmC.A02);
                return C0Es.A00;
            case 21:
                ((C179318bq) c22472AmC.A02).BgH((FbUserSession) c22472AmC.A00, (C181488gO) c22472AmC.A01);
                return C0Es.A00;
            case 22:
                C24698Bjz c24698Bjz = (C24698Bjz) c22472AmC.A02;
                AbstractC26194CXw abstractC26194CXw = c24698Bjz.A02;
                FbUserSession fbUserSession2 = c24698Bjz.A00;
                Iterable iterable = (Iterable) AbstractC22352AkD.A0n(c22472AmC.A01);
                ArrayList arrayListA1S = AnonymousClass177.A1S(iterable);
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayListA1S.add(((C23902BQf) it.next()).A0D);
                }
                Object obj2 = c22472AmC.A00;
                C78 c78 = (C78) abstractC26194CXw;
                int iA04 = AbstractC93754aD.A04(fbUserSession2, obj2, 0);
                ArrayList arrayListA1S2 = AnonymousClass177.A1S(arrayListA1S);
                Iterator it2 = arrayListA1S.iterator();
                while (it2.hasNext()) {
                    C18N.A1R(arrayListA1S2, C78.A00(c78, AnonymousClass001.A0h(it2)));
                }
                C22534AnD c22534AnD = new C22534AnD(17, arrayListA1S2, fbUserSession2, arrayListA1S, c78, obj2);
                C27612Cya c27612Cya = c78.A09;
                Context contextA0B = AbstractC93734aB.A0B(c78.A00);
                C23061AwO c23061AwOA04 = ((C93784aG) C273418w.A0D(c27612Cya.A03)).A04(contextA0B);
                c23061AwOA04.A0M(2132031560);
                DDF.A03(c23061AwOA04, c27612Cya, AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS, 2132018532);
                c23061AwOA04.A0D(new NQk(iA04, contextA0B, fbUserSession2, c27612Cya, arrayListA1S, c22534AnD), 2132031580);
                AbstractC22355AkG.A17(c23061AwOA04);
                C22470AmA c22470AmAA0Y = AbstractC22357AkI.A0Y(c27612Cya.A05);
                SharedAlbumArgs sharedAlbumArgs = c27612Cya.A08;
                ThreadKey threadKey = sharedAlbumArgs.A01;
                long j = sharedAlbumArgs.A00;
                C24750yX.A0G(threadKey, 0);
                EnumC26024CNy enumC26024CNy = EnumC26024CNy.REMOVE_CONTRIBUTIONS_DIALOG;
                ArrayList arrayListA1S3 = AnonymousClass177.A1S(arrayListA1S);
                Iterator it3 = arrayListA1S.iterator();
                while (it3.hasNext()) {
                    C18N.A1R(arrayListA1S3, Long.parseLong(AnonymousClass001.A0h(it3)));
                }
                C22470AmA.A05(enumC26024CNy, threadKey, c22470AmAA0Y, "none", "impression", arrayListA1S3, j);
                return C0Es.A00;
            case 27:
                A5Y a5y = (A5Y) C272118f.A01(68361);
                Uri uri = (Uri) c22472AmC.A01;
                if (uri != null) {
                    InformTreatmentMustacheTextV2Implementation informTreatmentMustacheTextV2Implementation = (InformTreatmentMustacheTextV2Implementation) c22472AmC.A02;
                    FbUserSession fbUserSession3 = (FbUserSession) c22472AmC.A00;
                    if (C24750yX.areEqual(uri.getHost(), AnonymousClass000.A00(209)) && (queryParameters = uri.getQueryParameters("app_id")) != null && !queryParameters.isEmpty()) {
                        AbstractC47013Mag.A00(informTreatmentMustacheTextV2Implementation.A00, uri);
                    }
                    a5y.A03(fbUserSession3, informTreatmentMustacheTextV2Implementation.A03);
                }
                return C0Es.A00;
            case 28:
                ((LC1) c22472AmC.A01).A00();
                ProactiveWarningThreadViewBanner proactiveWarningThreadViewBanner = (ProactiveWarningThreadViewBanner) c22472AmC.A02;
                C141526ji c141526ji = proactiveWarningThreadViewBanner.A02;
                if (c141526ji != null) {
                    c141526ji.A01();
                }
                C273418w.A0G(proactiveWarningThreadViewBanner.A0D);
                if (C18N.A1X(C1CO.A0A(proactiveWarningThreadViewBanner.A06), 36315060885136809L)) {
                    proactiveWarningThreadViewBanner.A0H.execute(new RunnableC28762DgN((ThreadSummary) c22472AmC.A00, proactiveWarningThreadViewBanner));
                }
                return C0Es.A00;
            case 29:
                ((C34231GDt) c22472AmC.A01).A00((FbUserSession) c22472AmC.A00, AbstractC22353AkE.A0x((ThreadKey) c22472AmC.A02));
                return C0Es.A00;
            case 30:
                C24555Bhg c24555Bhg = (C24555Bhg) c22472AmC.A02;
                C479229a c479229a2 = (C479229a) c22472AmC.A01;
                User user = (User) c22472AmC.A00;
                boolean zA1Y = AbstractC93754aD.A1Y(c24555Bhg.A02);
                GGx gGx = c24555Bhg.A03.A04;
                if (zA1Y) {
                    return new DFP(c479229a2, gGx, user);
                }
                return null;
            case 31:
                C25114Bqh c25114Bqh = (C25114Bqh) c22472AmC.A02;
                C27042Cnt c27042Cnt = c25114Bqh.A07;
                MusicData musicData = (MusicData) c22472AmC.A00;
                C24750yX.A0G(musicData, 0);
                MusicPickerBottomSheetFragment musicPickerBottomSheetFragment = c27042Cnt.A00;
                C27421Cun c27421Cun = MusicPickerBottomSheetFragment.A0K;
                musicPickerBottomSheetFragment.A06 = musicData;
                musicPickerBottomSheetFragment.A0z();
                long jA0A = AbstractC93754aD.A0A(musicData.A02);
                if (musicPickerBottomSheetFragment.A07.intValue() == 0) {
                    musicPickerBottomSheetFragment.A0B.invoke(musicData, Long.valueOf(jA0A), null);
                    C0X0 c0x0 = musicPickerBottomSheetFragment.mHost.A03;
                    Bundle bundleA0G = C18N.A0G();
                    bundleA0G.putParcelable("result_music_data", new OpaqueParcelable(musicData));
                    bundleA0G.putLong("result_start_time_ms", jA0A);
                    c0x0.A1P("music_picker_result_key", bundleA0G);
                } else {
                    C0X0 c0x02 = musicPickerBottomSheetFragment.mHost.A03;
                    if (c0x02.A0a("MusicNotesSnippetEditorComponent") == null && C0A8.A01(c0x02)) {
                        long j2 = musicPickerBottomSheetFragment.A00;
                        Integer num = musicPickerBottomSheetFragment.A07;
                        AbstractC22359AkK.A1B(AbstractC26551CfZ.A00(musicPickerBottomSheetFragment.A02, musicPickerBottomSheetFragment.A03, null, musicData, num, Long.valueOf(jA0A), C29517Dtu.A00, C30008E4x.A00, j2, C18O.A1W(num, C0RG.A01), false), c0x02, "MusicNotesSnippetEditorComponent");
                    }
                }
                C81443qI c81443qI = (C81443qI) c22472AmC.A01;
                C2KO c2ko = C2KO.A0h;
                EnumC131656Hr enumC131656Hr = c25114Bqh.A02;
                C2KS c2ks = C2KS.A0V;
                long j3 = musicData.A01;
                C81443qI.A03(null, c25114Bqh.A01, enumC131656Hr, c2ko, c2ks, c81443qI, null, Long.valueOf(j3));
                EnumC26022CNw enumC26022CNw = c25114Bqh.A03;
                String str2 = musicData.A07;
                String str3 = musicData.A05;
                String strValueOf = String.valueOf(j3);
                String str4 = c25114Bqh.A09;
                C24750yX.A0G(enumC26022CNw, 0);
                AbstractC22360AkL.A1N(str2, str4);
                C81443qI.A05(enumC26022CNw, c81443qI, str2, str3, "track_selected", strValueOf, str4);
                return C0Es.A00;
            case 32:
                C2JG c2jg = (C2JG) c22472AmC.A00;
                c2jg.A03(AbstractC93734aB.A10());
                C1075453g c1075453g2 = (C1075453g) c22472AmC.A01;
                AbstractC22355AkG.A1N(c1075453g2);
                C24646Bj9 c24646Bj9 = (C24646Bj9) c22472AmC.A02;
                if (!c24646Bj9.A03) {
                    Timer timer = (Timer) AbstractC22352AkD.A0m(c1075453g2);
                    long j4 = (c24646Bj9.A00 * 1580) / LocationComponentOptions.STALE_STATE_DELAY_MS;
                    timer.scheduleAtFixedRate(new C28978Djw(c2jg), j4, j4);
                }
                i2 = 38;
                obj = c1075453g2;
                c50888OgQ = C29681Dwa.A01(obj, i2);
                return AbstractC22352AkD.A0K(c50888OgQ);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                C24838BmF c24838BmF = (C24838BmF) c22472AmC.A02;
                C120855mo c120855mo = c24838BmF.A02;
                Object obj3 = c22472AmC.A01;
                c120855mo.A04(new C22667ApT(45, obj3, c24838BmF, c22472AmC.A00));
                i2 = 40;
                obj = obj3;
                c50888OgQ = C29681Dwa.A01(obj, i2);
                return AbstractC22352AkD.A0K(c50888OgQ);
            case 34:
                return A01(c22472AmC);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                LottieAnimationView lottieAnimationView = (LottieAnimationView) c22472AmC.A00;
                lottieAnimationView.A08.A0U.removeAllListeners();
                lottieAnimationView.A04();
                lottieAnimationView.setImageResource(0);
                ((Handler) c22472AmC.A02).removeCallbacks((Runnable) c22472AmC.A01);
                return C0Es.A00;
            case 36:
                if (((C25145BrC) c22472AmC.A02).A0A.A0A) {
                    ((View) c22472AmC.A00).removeOnLayoutChangeListener((View.OnLayoutChangeListener) c22472AmC.A01);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                if (((C25145BrC) c22472AmC.A02).A0A.A0A) {
                    ((HU6) c22472AmC.A01).A05((DW6) c22472AmC.A00);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                C25145BrC c25145BrC = (C25145BrC) c22472AmC.A02;
                DW6 dw6 = new DW6(c22472AmC.A00, c25145BrC, 1);
                if (c25145BrC.A0A.A0A) {
                    ((HU6) c22472AmC.A01).A04(dw6);
                }
                c50888OgQ = A09(c22472AmC.A01, c25145BrC, dw6, 37);
                return AbstractC22352AkD.A0K(c50888OgQ);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                CVY cvy = (CVY) c22472AmC.A01;
                C40256J6t c40256J6t = (C40256J6t) c22472AmC.A00;
                cvy.A04 = c40256J6t;
                if (c40256J6t != null && (c37131Hj2 = c40256J6t.A00) != null) {
                    C066307b c066307bA09 = AbstractC066207a.A09(0, c37131Hj2.A04);
                    if (c066307bA09.isEmpty()) {
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("Cannot coerce value to an empty range: ");
                        sbA0k.append(c066307bA09);
                        throw AnonymousClass001.A0L(AnonymousClass001.A0g(sbA0k, '.'));
                    }
                    int i4 = c066307bA09.A00;
                    Integer numValueOf = Integer.valueOf(i4);
                    if (0 >= i4) {
                        int i5 = c066307bA09.A01;
                        numValueOf = Integer.valueOf(i5);
                        int iIntValue = 0 > i5 ? numValueOf.intValue() : 0;
                        if (iIntValue != c37131Hj2.A03) {
                            c37131Hj2.A03 = 0;
                            c37131Hj2.invalidateSelf();
                        }
                    }
                    return C0Es.A00;
                }
                C24647BjA c24647BjA = (C24647BjA) c22472AmC.A02;
                Function1 function1 = c24647BjA.A04;
                if (function1 != null) {
                    function1.invoke(C29685Dwe.A01(cvy, 16));
                }
                Function1 function12 = c24647BjA.A05;
                if (function12 != null) {
                    function12.invoke(C29685Dwe.A01(cvy, 17));
                }
                Runnable runnable = cvy.A05;
                if (runnable != null) {
                    cvy.A03.removeCallbacks(runnable);
                }
                cvy.A05 = null;
                cvy.A02 = SystemClock.elapsedRealtime();
                cvy.A00 = 0L;
                RunnableC28654Ded runnableC28654Ded = new RunnableC28654Ded(cvy);
                cvy.A05 = runnableC28654Ded;
                cvy.A03.post(runnableC28654Ded);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return A00(c22472AmC);
            case 44:
                return A02(c22472AmC);
            case 45:
                ((D3R) c22472AmC.A01).A01 = new C27188CqJ((C2JG) c22472AmC.A02, (C2JG) c22472AmC.A00);
                return null;
            case 49:
                C24977BoU c24977BoU = (C24977BoU) c22472AmC.A02;
                float f = c24977BoU.A00;
                C479229a c479229a3 = (C479229a) c22472AmC.A01;
                float f2 = f * C18O.A08(AbstractC480329m.A00(c479229a3)).density;
                InterfaceC30095E8h c28354DVx = c24977BoU.A02 == C0RG.A00 ? new C28354DVx() : new C28353DVw();
                FbUserSession fbUserSession4 = c24977BoU.A01;
                int iA01 = C09670Ly.A01(f2);
                C27194CqP c27194CqP = (C27194CqP) c22472AmC.A00;
                AbstractC480329m.A00(c479229a3);
                c50888OgQ = new C50888OgQ(c28354DVx.ATe(fbUserSession4, c27194CqP, iA01), 24);
                return AbstractC22352AkD.A0K(c50888OgQ);
        }
    }

    public static C22472AmC A09(Object obj, Object obj2, Object obj3, int i) {
        return new C22472AmC(i, obj, obj2, obj3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NeverInline
    private final void A0A() {
        WriteWithAiLoggingEvent writeWithAiLoggingEvent;
        boolean z = ((AnonymousClass710) this.A02).A08;
        C137236bs c137236bs = (C137236bs) this.A00;
        if (z) {
            WriteWithAiUndoLoggingEvent writeWithAiUndoLoggingEvent = new WriteWithAiUndoLoggingEvent();
            writeWithAiUndoLoggingEvent.A00 = false;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            writeWithAiLoggingEvent = writeWithAiUndoLoggingEvent;
        } else {
            writeWithAiLoggingEvent = new WriteWithAiLoggingEvent((C70z) this.A01);
        }
        AbstractC167517se.A02(c137236bs, writeWithAiLoggingEvent);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        String str;
        int i = this.f937$t;
        switch (i) {
            case 0:
                C24621Bik c24621Bik = (C24621Bik) this.A02;
                if (C18N.A1X(C1CO.A05(c24621Bik.A01), 72343617385343059L) || (str = c24621Bik.A04) == null) {
                    return null;
                }
                return AbstractC480029j.A09((C479229a) this.A00, str, 2132035588);
            case 1:
                if (C18N.A1X(C1CO.A05(((C24621Bik) this.A02).A01), 72343617385343059L)) {
                    return AbstractC480029j.A08((C479229a) this.A00, 2132023185);
                }
                return null;
            case 2:
                return A06(this);
            case 3:
                ReboundViewPager reboundViewPager = (ReboundViewPager) this.A02;
                ReboundViewPager.A09(reboundViewPager, 1);
                Object obj = this.A01;
                C24750yX.A0G(obj, 0);
                reboundViewPager.A0n.remove(obj);
                L0B l0b = reboundViewPager.A0C;
                if (l0b != null) {
                    l0b.DH6(reboundViewPager.A0j);
                }
                C27836D8t c27836D8t = (C27836D8t) this.A00;
                AbstractC42311tU.A00();
                ArrayList arrayList = c27836D8t.A07;
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    C27598CyK c27598CyK = (C27598CyK) it.next();
                    ComponentTree componentTree = c27598CyK.A00;
                    if (componentTree != null) {
                        componentTree.A0J();
                    }
                    c27598CyK.A00 = null;
                }
                arrayList.clear();
                c27836D8t.A05.A01();
                break;
            case 4:
                if (!((C24791BlU) this.A02).A08) {
                    return null;
                }
                AbstractC165627oS.A0N().A04(new RunnableC28744Dg5((C479229a) this.A01, (C57162hE) this.A00));
                return null;
            case 5:
                A0A();
                break;
            case 6:
                ((InterfaceC30162EAw) this.A01).CeP((FbUserSession) this.A00, (InterfaceC21908AcS) this.A02);
                break;
            case 7:
                int i2 = AbstractC93944aY.A00;
                C479229a c479229a = (C479229a) this.A01;
                DBA dbaA02 = DBA.A02(c479229a, 2132032591);
                DBA.A06(dbaA02, c479229a, 2132021147);
                C24513Bh0 c24513Bh0 = (C24513Bh0) this.A02;
                dbaA02.A0B(c24513Bh0.A02);
                DBA.A07(dbaA02, c24513Bh0, 75);
                C29Y c29y = C29X.A02;
                dbaA02.A00 = AbstractC165627oS.A0Y(null, C0RG.A00, C29974E3p.A00(c24513Bh0, this.A00, 14));
                return dbaA02.A09();
            case 8:
                C27355CtJ c27355CtJ = (C27355CtJ) this.A02;
                try {
                    ((ViewManager) this.A01).removeView((View) this.A00);
                } catch (IllegalArgumentException e) {
                    C18960nH.A0H("InAppNotificationController", "[In-app] encountered exception when trying to remove notification view from WindowManager.", e);
                }
                c27355CtJ.A00 = null;
                c27355CtJ.A01 = null;
                break;
            case 9:
            case 14:
            case 19:
            case 20:
            case 21:
            case 22:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
            case 34:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
            case 36:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
            default:
                return A08(this, i);
            case 10:
            case 11:
            case 12:
                ((C26173CVz) this.A02).A09.A02((EnumC25922CJu) this.A00, (BVu) this.A01);
                break;
            case 13:
                ((C8ZJ) this.A00).A01((C28456Db4) this.A01, ((C9KN) this.A02).A02);
                break;
            case 15:
                return new TNG(new C22490AmU(46, this.A01, this.A00), C29672DwR.A00(this.A02, 29));
            case 16:
                C195849Lf c195849Lf = (C195849Lf) this.A02;
                C205909pl c205909pl = c195849Lf.A03;
                MenuDialogItem menuDialogItem = (MenuDialogItem) this.A00;
                C24750yX.A0F(menuDialogItem);
                Object obj2 = c195849Lf.A02.A02;
                AC9 ac9 = c205909pl.A00.A09;
                if (ac9 != null) {
                    ac9.CEl(menuDialogItem, obj2);
                }
                ((C114775aW) this.A01).A0C(AbstractC76793hO.A00(25));
                break;
            case 17:
                return A03(this);
            case 18:
                ViewGroup viewGroup = (ViewGroup) this.A00;
                C193629Bu c193629Bu = (C193629Bu) this.A02;
                viewGroup.removeView(c193629Bu.A01);
                c193629Bu.A01 = null;
                c193629Bu.A04 = null;
                C193629Bu.A06((View) this.A01);
                C208889wJ c208889wJ = c193629Bu.A05;
                if (c208889wJ != null) {
                    C8G2.A05(c208889wJ.A01, c208889wJ.A00);
                    break;
                }
                break;
            case 23:
                return A04(this);
            case 24:
                C27612Cya c27612Cya = (C27612Cya) this.A02;
                AbstractC22359AkK.A17((Context) this.A00, c27612Cya.A02, AbstractC165627oS.A0o(c27612Cya.A04), (C93834aM) C273418w.A0D(c27612Cya.A06), 2132031617);
                AbstractC22352AkD.A1R(this.A01);
                break;
            case 25:
                final C0X0 c0x0 = (C0X0) this.A01;
                final InterfaceC88804Cb interfaceC88804Cb = (InterfaceC88804Cb) this.A02;
                final MigColorScheme migColorScheme = (MigColorScheme) this.A00;
                return new C2YB(c0x0, interfaceC88804Cb, migColorScheme) { // from class: X.42p
                    public C869642t A00;
                    public final C0X0 A01;
                    public final InterfaceC88804Cb A02;
                    public final MigColorScheme A03;

                    {
                        C24750yX.A0G(c0x0, 1);
                        C24750yX.A0G(interfaceC88804Cb, 2);
                        C24750yX.A0G(migColorScheme, 3);
                        this.A01 = c0x0;
                        this.A02 = interfaceC88804Cb;
                        this.A03 = migColorScheme;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:6:0x0029  */
                    @Override // p000X.C2YB
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public /* bridge */ /* synthetic */ C1GB Cpm(C41681s6 c41681s6, Object obj3, Object obj4) {
                        boolean z;
                        C2YI c2yi = (C2YI) obj3;
                        C24750yX.A0G(c41681s6, 0);
                        C24750yX.A0G(c2yi, 1);
                        Context context = c41681s6.A0C;
                        C24750yX.A0C(context);
                        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(context, 65552);
                        FbUserSession fbUserSession = C19p.A07;
                        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
                        if (obj4 instanceof C2YQ) {
                            z = ((C2YQ) obj4).A00;
                        }
                        Long l = c2yi.A02;
                        String strValueOf = (l == null || l.longValue() != -1) ? String.valueOf(l) : null;
                        C869442r c869442r = new C869442r(c41681s6, new C869342q());
                        InterfaceC78183kB interfaceC78183kB = c2yi.A01;
                        C869342q c869342q = c869442r.A01;
                        c869342q.A04 = interfaceC78183kB;
                        BitSet bitSet = c869442r.A02;
                        bitSet.set(6);
                        c869342q.A01 = c2yi.A00;
                        bitSet.set(4);
                        c869342q.A03 = this.A03;
                        bitSet.set(0);
                        c869342q.A05 = c2yi.A03;
                        bitSet.set(1);
                        c869342q.A00 = fbUserSessionA06;
                        bitSet.set(3);
                        C869642t c869642t = this.A00;
                        if (c869642t == null) {
                            AbstractC272018e.A05(68724);
                            c869642t = new C869642t(context, this.A01, fbUserSessionA06, this.A02);
                            this.A00 = c869642t;
                        }
                        c869342q.A02 = c869642t;
                        bitSet.set(5);
                        c869442r.A1s(AnonymousClass277.VERTICAL, EnumC45451zD.A05.A00());
                        c869442r.A1s(AnonymousClass277.END, EnumC45451zD.A03.A00());
                        c869442r.A0Z(0.0f);
                        c869342q.A07 = z;
                        bitSet.set(2);
                        c869342q.A06 = strValueOf;
                        bitSet.set(7);
                        AbstractC88894Cm.A05(bitSet, c869442r.A03, 8);
                        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
                            c869442r.A0D();
                        }
                        return c869342q;
                    }
                };
            case 26:
                C2Y4 c2y4 = (C2Y4) this.A02;
                if (C2Y4.A02(c2y4)) {
                    final Context context = (Context) this.A01;
                    return new C197999Wl(new InterfaceC22062Aey(context) { // from class: X.3UV
                        public final Context A00;

                        {
                            C24750yX.A0G(context, 1);
                            this.A00 = context;
                        }

                        @Override // p000X.InterfaceC22062Aey
                        public String AgI(C3d3 c3d3) {
                            Context context2 = this.A00;
                            C27791Ba.A02(context2, 65583);
                            C53072Yi c53072Yi = C53072Yi.A01;
                            String str2 = C53742aO.A00(context2, new C53072Yi(((C52992Xz) c3d3).A02.toString()), false).A00;
                            if (str2 != null) {
                                return str2;
                            }
                            AnonymousClass066.A00(str2);
                            throw C0RU.createAndThrow();
                        }
                    });
                }
                final FbUserSession fbUserSession = c2y4.A00;
                final MigColorScheme migColorScheme2 = (MigColorScheme) this.A00;
                return new C4HG(fbUserSession, migColorScheme2) { // from class: X.363
                    public final FbUserSession A00;
                    public final MigColorScheme A01;

                    {
                        C24750yX.A0G(migColorScheme2, 2);
                        this.A00 = fbUserSession;
                        this.A01 = migColorScheme2;
                    }

                    @Override // p000X.C4HG
                    public /* bridge */ /* synthetic */ C1GB A00(C41681s6 c41681s6, C3d3 c3d3, Object obj3) {
                        String str2 = ((C53022Yc) obj3).A00;
                        C24750yX.A0G(c41681s6, 0);
                        C53142Yp c53142Yp = new C53142Yp(c41681s6, new C53132Yo());
                        c53142Yp.A2Q(this.A00);
                        c53142Yp.A2S(new C53062Yh(C18N.A0c(), str2));
                        c53142Yp.A2R(AbstractC53102Yl.A00(C0RG.A01).A05);
                        c53142Yp.A2P(this.A01.CsG(C29V.A0B));
                        c53142Yp.A2A("thread_name");
                        return c53142Yp.A2N();
                    }
                };
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                if (((Collection) AbstractC22352AkD.A0n(this.A00)).isEmpty()) {
                    return null;
                }
                ((C24745Bkk) this.A02).A07.invoke(Float.valueOf(AbstractC165637oT.A05((C479229a) this.A01, 48.0d)));
                return null;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return A07(this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return A05(this);
        }
        return C0Es.A00;
    }
}
