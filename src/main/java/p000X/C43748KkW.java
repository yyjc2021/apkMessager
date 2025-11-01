package p000X;

import android.app.Application;
import android.content.Context;
import android.graphics.ColorFilter;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.view.View;
import android.widget.ImageView;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicklog.QuickPerformanceLoggerProvider;
import com.facebook.xapp.messaging.aibot.initparams.AiComposerPreviewMetadata;
import com.facebook.xapp.messaging.aibot.initparams.OnThreadOpenLoadPreviewParamsMetadata;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.foa.widgets.AnimatableView;
import dalvik.annotation.optimization.NeverInline;
import fxcache.model.FxCalAccountLinkageInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function0;
import libraries.fxcache.model.switcher.FxCalAccountLinkageInfoForSwitcher;
import redex.C$StoreFenceHelper;

/* renamed from: X.KkW */
/* loaded from: classes8.dex */
public final class C43748KkW extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f2564$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C43748KkW(Object obj, int i) {
        super(0);
        this.f2564$t = i;
        this.A00 = obj;
    }

    public static C43748KkW A00(Object obj, int i) {
        return new C43748KkW(obj, i);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        Object obj;
        C53G c53g;
        Object next;
        KLJ klj;
        C37464HrD c37464HrD;
        String str;
        String str2;
        ViewOnAttachStateChangeListenerC54165QxU viewOnAttachStateChangeListenerC54165QxU;
        Function0 function0;
        C2JG c2jg;
        boolean z;
        switch (this.f2564$t) {
            case 0:
                return ((C40336JAf) this.A00).A01;
            case 1:
                return ((J9D) this.A00).A01;
            case 2:
                return ((IRL) this.A00).A05;
            case 3:
            case 7:
            case 9:
            case 12:
            case 13:
            case 16:
            default:
                c2jg = (C2JG) this.A00;
                z = false;
                AbstractC22355AkG.A1P(c2jg, z);
                return C0Es.A00;
            case 4:
            case 14:
            case 18:
                function0 = (Function0) this.A00;
                function0.invoke();
                return C0Es.A00;
            case 5:
                C41870Jqq c41870Jqq = new C41870Jqq();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c41870Jqq;
            case 6:
                return Boolean.valueOf(AbstractC93754aD.A1R(((List) this.A00).size()));
            case 8:
            case 11:
            case 15:
                c2jg = (C2JG) this.A00;
                z = true;
                AbstractC22355AkG.A1P(c2jg, z);
                return C0Es.A00;
            case 10:
                C0B9.A00((View) this.A00, null);
                return C0Es.A00;
            case 17:
                C273418w c273418w = AbstractC48598NBo.A00;
                return AnonymousClass001.A0K();
            case 19:
                function0 = ((IMK) this.A00).A02;
                function0.invoke();
                return C0Es.A00;
            case 20:
                function0 = ((INM) this.A00).A02;
                function0.invoke();
                return C0Es.A00;
            case 21:
                AnonymousClass473 anonymousClass473 = (AnonymousClass473) this.A00;
                C24750yX.A0G(anonymousClass473, 1);
                C39711Itg c39711Itg = new C39711Itg();
                c39711Itg.A00 = anonymousClass473;
                c39711Itg.A05 = "FACEBOOK";
                C43081up c43081upA10 = AbstractC93754aD.A10();
                C24750yX.A0C(c43081upA10);
                c39711Itg.A08 = c43081upA10;
                c39711Itg.A02 = new C81533qR();
                c39711Itg.A03 = new C81533qR();
                C44064Kq4 c44064Kq4 = new C44064Kq4();
                InterfaceC12540aG interfaceC12540aG = JJP.A00;
                C24750yX.A0C(interfaceC12540aG);
                c44064Kq4.A00 = interfaceC12540aG;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c39711Itg.A0B = c44064Kq4;
                C47R[] c47rArr = FxCalAccountLinkageInfo.A03;
                c39711Itg.A04 = FxCalAccountLinkageInfo.Companion.A00();
                C47R[] c47rArr2 = FxCalAccountLinkageInfoForSwitcher.A03;
                c39711Itg.A0C = FxCalAccountLinkageInfoForSwitcher.Companion.A00();
                EnumC39759IuS enumC39759IuS = EnumC39759IuS.A02;
                C03R c03rA17 = C18N.A17(enumC39759IuS, new C40950JZf(enumC39759IuS));
                EnumC39759IuS enumC39759IuS2 = EnumC39759IuS.A03;
                c39711Itg.A06 = C05A.A03(AbstractC22356AkH.A1b(enumC39759IuS2, new C40950JZf(enumC39759IuS2), c03rA17));
                c39711Itg.A07 = new ConcurrentHashMap(AbstractC93754aD.A0y(enumC39759IuS2, FxCalAccountLinkageInfoForSwitcher.Companion.A00(), C18N.A17(enumC39759IuS, FxCalAccountLinkageInfo.Companion.A00())));
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                String strA00 = ECE.A00(523);
                C17700kr c17700kr = C17700kr.A00;
                C24750yX.A0G(c17700kr, 2);
                C40329J9y c40329J9y = new C40329J9y();
                c40329J9y.A00 = strA00;
                c40329J9y.A01 = "";
                c40329J9y.A02 = c17700kr;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c39711Itg.A01 = c40329J9y;
                HashMap mapA0w = AnonymousClass001.A0w();
                HashMap mapA0w2 = AnonymousClass001.A0w();
                HashMap mapA0w3 = AnonymousClass001.A0w();
                HashMap mapA0w4 = AnonymousClass001.A0w();
                HashMap mapA0w5 = AnonymousClass001.A0w();
                C08O c08oA1G = AbstractC93734aB.A1G(Parcelable.class);
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                C08O c08oA1G2 = AbstractC93734aB.A1G(FxCalAccountLinkageInfo.class);
                OJH ojh = OJH.A00;
                C24750yX.A0G(ojh, 1);
                AbstractC22356AkH.A1V(c08oA1G2, ojh, arrayListA0t);
                C08O c08oA1G3 = AbstractC93734aB.A1G(FxCalAccountLinkageInfoForSwitcher.class);
                OJI oji = OJI.A01;
                C24750yX.A0G(oji, 1);
                AbstractC22356AkH.A1V(c08oA1G3, oji, arrayListA0t);
                Iterator it = arrayListA0t.iterator();
                while (it.hasNext()) {
                    C03R c03rA12 = AbstractC22353AkE.A12(it);
                    Object obj2 = c03rA12.first;
                    C47R c47r = (C47R) c03rA12.second;
                    C24750yX.A0K(obj2, "null cannot be cast to non-null type kotlin.reflect.KClass<Base of kotlinx.serialization.modules.PolymorphicModuleBuilder>");
                    C24750yX.A0K(c47r, AbstractC93724aA.A00(97));
                    C24750yX.A0G(obj2, 1);
                    C24750yX.A0G(c47r, 2);
                    String strBD6 = c47r.getDescriptor().BD6();
                    Object objA0w = mapA0w2.get(c08oA1G);
                    if (objA0w == null) {
                        objA0w = AnonymousClass001.A0w();
                        mapA0w2.put(c08oA1G, objA0w);
                    }
                    Map map = (Map) objA0w;
                    C47R c47r2 = (C47R) map.get(obj2);
                    Object objA0w2 = mapA0w4.get(c08oA1G);
                    if (objA0w2 == null) {
                        objA0w2 = AnonymousClass001.A0w();
                        mapA0w4.put(c08oA1G, objA0w2);
                    }
                    Map map2 = (Map) objA0w2;
                    if (c47r2 != null) {
                        if (!c47r2.equals(c47r)) {
                            StringBuilder sbA0k = AnonymousClass001.A0k();
                            sbA0k.append(AbstractC93724aA.A00(842));
                            sbA0k.append(obj2);
                            String strA0Z = AnonymousClass001.A0Z(c08oA1G, " already registered in the scope of ", sbA0k);
                            C24750yX.A0G(strA0Z, 1);
                            throw new J0C(strA0Z);
                        }
                        map2.remove(c47r2.getDescriptor().BD6());
                    }
                    Object obj3 = map2.get(strBD6);
                    if (obj3 != null) {
                        Object obj4 = mapA0w2.get(c08oA1G);
                        C24750yX.A0F(obj4);
                        Map map3 = (Map) obj4;
                        C24750yX.A0G(map3, 0);
                        Iterator it2 = AbstractC12100Xa.A0H(map3.entrySet()).iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                next = it2.next();
                                if (((Map.Entry) next).getValue() != obj3) {
                                }
                            } else {
                                next = null;
                            }
                        }
                        StringBuilder sbA0k2 = AnonymousClass001.A0k();
                        sbA0k2.append("Multiple polymorphic serializers for base class '");
                        sbA0k2.append(c08oA1G);
                        sbA0k2.append(ECE.A00(222));
                        sbA0k2.append(strBD6);
                        sbA0k2.append("': '");
                        sbA0k2.append(obj2);
                        sbA0k2.append("' and '");
                        sbA0k2.append(next);
                        sbA0k2.append('\'');
                        throw C18O.A0R(sbA0k2);
                    }
                    map.put(obj2, c47r);
                    map2.put(strBD6, c47r);
                }
                c39711Itg.A0A = new C5I8(mapA0w, mapA0w2, mapA0w3, mapA0w4, mapA0w5);
                c39711Itg.A09 = C5IA.A00(new C36872Heh(c39711Itg, 48), C5I4.A03);
                AbstractC42681u7.A02(null, null, new C43336Kdd(c39711Itg, null, 8), c43081upA10, 3);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c39711Itg;
            case 22:
                ((C03G) this.A00).element = null;
                return C0Es.A00;
            case 23:
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return this.A00;
            case 24:
                AnimatableView animatableView = (AnimatableView) this.A00;
                Animatable animatable = animatableView.A00;
                if (animatable != null) {
                    animatable.stop();
                }
                animatableView.A01 = false;
                return C0Es.A00;
            case 25:
                C38594IRl c38594IRl = (C38594IRl) this.A00;
                ImageView.ScaleType scaleType = c38594IRl.A04;
                if (scaleType == ImageView.ScaleType.CENTER_CROP && c38594IRl.A03 == null) {
                    c53g = new C53G(C53F.A0P);
                } else {
                    c53g = new C53G(C53F.A0P);
                    InterfaceC84623wX interfaceC84623wXA00 = AbstractC40381JBy.A00(scaleType);
                    if (interfaceC84623wXA00 == null) {
                        throw AnonymousClass002.A05(scaleType, "Unsupported scale type: ", AnonymousClass001.A0k());
                    }
                    ((HTF) c53g).A01 = interfaceC84623wXA00;
                    Drawable drawable = c38594IRl.A03;
                    if (drawable != null) {
                        c53g.A07(drawable);
                    }
                }
                C4ZN c4zn = c38594IRl.A06;
                if (c4zn != null) {
                    ((HTF) c53g).A0A = c4zn;
                }
                C53V c53v = c38594IRl.A05;
                if (c53v != null) {
                    ((HTF) c53g).A05 = c53v;
                }
                Drawable drawable2 = c38594IRl.A02;
                if (drawable2 != null) {
                    c53g.A06(drawable2);
                }
                int i = c38594IRl.A00;
                if (i > 0) {
                    c53g.A01 = i;
                }
                ColorFilter colorFilter = c38594IRl.A01;
                if (colorFilter != null) {
                    c53g.A05 = colorFilter;
                }
                c53g.A0N = c38594IRl.A07;
                return AbstractC22352AkD.A0G(c53g);
            case 26:
                IRY iry = (IRY) this.A00;
                boolean z2 = iry.A03;
                viewOnAttachStateChangeListenerC54165QxU = iry.A01;
                if (z2) {
                    viewOnAttachStateChangeListenerC54165QxU.A02();
                } else {
                    viewOnAttachStateChangeListenerC54165QxU.A05(null);
                }
                return C0Es.A00;
            case 27:
                viewOnAttachStateChangeListenerC54165QxU = ((IRY) this.A00).A01;
                viewOnAttachStateChangeListenerC54165QxU.A05(null);
                return C0Es.A00;
            case 28:
                AbstractC37438Hqe abstractC37438Hqe = (AbstractC37438Hqe) this.A00;
                obj = abstractC37438Hqe.A04;
                if (obj == null) {
                    return abstractC37438Hqe.requireArguments().getString("screen_id");
                }
                return obj;
            case 29:
                ((AbstractC37438Hqe) this.A00).A03 = AnonymousClass001.A0K();
                return C0Es.A00;
            case 30:
                AbstractC37438Hqe abstractC37438Hqe2 = (AbstractC37438Hqe) this.A00;
                obj = abstractC37438Hqe2.A00;
                if (obj == null) {
                    return AbstractC37438Hqe.A05(abstractC37438Hqe2.requireArguments());
                }
                return obj;
            case 31:
                AbstractC37438Hqe abstractC37438Hqe3 = (AbstractC37438Hqe) this.A00;
                obj = abstractC37438Hqe3.A02;
                if (obj == null) {
                    return AbstractC42008Jth.A03(AnonymousClass473.class, Integer.valueOf(abstractC37438Hqe3.requireArguments().getInt("session", -1)));
                }
                return obj;
            case 32:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
            case 34:
                Thread threadA15 = AbstractC36437HSs.A15();
                Thread threadCurrentThread = Thread.currentThread();
                if (!C24750yX.areEqual(threadA15, threadCurrentThread)) {
                    throw AbstractC36439HSu.A0m(threadCurrentThread);
                }
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return AbstractC22353AkE.A0t(this.A00);
            case 36:
                C39648Isc c39648Isc = (C39648Isc) this.A00;
                C24750yX.A0G(c39648Isc, 1);
                return c39648Isc.Aod().A01(c39648Isc, AbstractC41146Jcv.A00(c39648Isc), true);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                AbstractC37438Hqe abstractC37438Hqe4 = (AbstractC37438Hqe) this.A00;
                return new C41715JmL((Application) AbstractC22361AkM.A04(abstractC37438Hqe4), abstractC37438Hqe4.requireContext(), abstractC37438Hqe4.A09());
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                AnonymousClass473 anonymousClass473A09 = ((AbstractC37438Hqe) this.A00).A09();
                JSO jso = new JSO();
                jso.A02 = anonymousClass473A09;
                jso.A01 = QuickPerformanceLoggerProvider.getQPLInstance();
                jso.A00 = AbstractC08010Dg.A01.A03();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return jso;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return AbstractC22353AkE.A0t(this.A00);
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return AbstractC22360AkL.A0I(this.A00);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                C39648Isc c39648Isc2 = (C39648Isc) this.A00;
                C40953JZi c40953JZi = ((C42767KKo) c39648Isc2.A07()).A00.A02;
                JXL jxl = ((C42767KKo) c39648Isc2.A07()).A00.A00;
                LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(c39648Isc2);
                Application application = (Application) AbstractC22361AkM.A04(c39648Isc2);
                AnonymousClass473 anonymousClass473A092 = c39648Isc2.A09();
                JSO jso2 = (JSO) c39648Isc2.A01.getValue();
                AbstractC165637oT.A1P(c40953JZi, jxl, application);
                C24750yX.A0G(jso2, 6);
                C42312K2r c42312K2r = new C42312K2r();
                c42312K2r.A04 = c40953JZi;
                c42312K2r.A02 = jxl;
                c42312K2r.A01 = lifecycleScope;
                c42312K2r.A00 = application;
                c42312K2r.A03 = anonymousClass473A092;
                c42312K2r.A05 = jso2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c42312K2r;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                c37464HrD = ((IKB) this.A00).A00;
                InterfaceC44389Kvs interfaceC44389Kvs = ((JZO) c37464HrD.A08.getValue()).A00;
                if (interfaceC44389Kvs instanceof KLJ) {
                    KLJ klj2 = (KLJ) interfaceC44389Kvs;
                    JZN jzn = klj2.A00;
                    if (jzn == null || (str2 = jzn.A04) == null || str2.length() == 0) {
                        str2 = c37464HrD.A03.A06;
                    }
                    JXL jxl2 = c37464HrD.A02;
                    C40962JZr c40962JZrA00 = C37464HrD.A00(jzn, klj2, str2);
                    Context context = jxl2.A00;
                    C0X0 c0x0 = jxl2.A01;
                    ThreadKey threadKey = jxl2.A05;
                    String str3 = jxl2.A0A;
                    C113225St c113225St = jxl2.A06;
                    C40953JZi c40953JZi2 = jxl2.A08;
                    C22367AkT c22367AkTA0G = C18O.A0G();
                    Parcelable.Creator creator = OnThreadOpenLoadPreviewParamsMetadata.CREATOR;
                    AiComposerPreviewMetadata aiComposerPreviewMetadata = new AiComposerPreviewMetadata(c40962JZrA00.A00, c40962JZrA00.A02, C0RG.A01, c40962JZrA00.A0A, c40962JZrA00.A08, c40962JZrA00.A09, c40962JZrA00.A04, str3, "RESPONSE_CARD");
                    OnThreadOpenLoadPreviewParamsMetadata onThreadOpenLoadPreviewParamsMetadata = new OnThreadOpenLoadPreviewParamsMetadata();
                    onThreadOpenLoadPreviewParamsMetadata.A00 = aiComposerPreviewMetadata;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    if (c22367AkTA0G != null) {
                        c22367AkTA0G.A0C(context, c0x0, onThreadOpenLoadPreviewParamsMetadata, EnumC25905CJd.A02, EnumC28021Bz.A2R.toString());
                    }
                    Pio pioA03 = AbstractC53952Qjk.A03(str3);
                    boolean zA1S = AnonymousClass001.A1S(c40953JZi2.A02);
                    C113225St.A00(null, pioA03, zA1S ? EnumC26017CNr.XMA : EnumC26017CNr.ENTITY_LINK, EnumC40070Izk.A06, EnumC26019CNt.BOTTOM_SHEET, CO1.A01, threadKey, c113225St, null);
                    AbstractC42681u7.A02(null, AbstractC42631u1.A00, new C36563HYq(c37464HrD, null, 48), AbstractC36435HSq.A1O(c37464HrD), 2);
                }
                return C0Es.A00;
            case 44:
                c37464HrD = ((IKB) this.A00).A00;
                InterfaceC44389Kvs interfaceC44389Kvs2 = ((JZO) c37464HrD.A08.getValue()).A00;
                if (interfaceC44389Kvs2 instanceof KLJ) {
                    KLJ klj3 = (KLJ) interfaceC44389Kvs2;
                    JZN jzn2 = klj3.A00;
                    if (jzn2 == null || (str = jzn2.A04) == null || str.length() == 0) {
                        str = c37464HrD.A03.A06;
                    }
                    JXL jxl3 = c37464HrD.A02;
                    C40962JZr c40962JZrA002 = C37464HrD.A00(jzn2, klj3, str);
                    Context context2 = jxl3.A00;
                    LifecycleCoroutineScope lifecycleCoroutineScope = jxl3.A02;
                    FbUserSession fbUserSession = jxl3.A04;
                    ThreadKey threadKey2 = jxl3.A05;
                    C113225St.A00(null, AbstractC53952Qjk.A03(jxl3.A0A), null, EnumC40070Izk.A06, EnumC26019CNt.BOTTOM_SHEET, CO1.A08, threadKey2, jxl3.A06, null);
                    if (threadKey2.A15()) {
                        C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession, 65700);
                        C50202Iy c50202Iy = C50202Iy.A01;
                        C24750yX.A0C(c50202Iy);
                        AbstractC42681u7.A02(null, AbstractC43031uk.A02(C0RG.A00), new C43337Kde(context2, AbstractC125515vV.A01(context2.getDrawable(c50202Iy.A00(C2J0.A0E))), fbUserSession, c273418wA02, threadKey2, c40962JZrA002, null), lifecycleCoroutineScope, 2);
                    } else {
                        C273418w c273418wA022 = AbstractC29061Hl.A02(fbUserSession, 82289);
                        C272118f.A01(67762);
                        Long lA0g = AbstractC18180ln.A0g(C34781ei.A0E(fbUserSession));
                        if (lA0g != null) {
                            ThreadKey threadKeyA0K = ThreadKey.A0K(lA0g.longValue(), Long.parseLong(((FbUserSessionImpl) fbUserSession).A00));
                            CAk cAk = (CAk) C273418w.A0D(c273418wA022);
                            long jA0w = threadKey2.A0w();
                            long jA0w2 = threadKeyA0K.A0w();
                            String str4 = c40962JZrA002.A0A;
                            String str5 = c40962JZrA002.A03;
                            String str6 = c40962JZrA002.A05;
                            Long lA0g2 = str6 != null ? AbstractC18180ln.A0g(str6) : null;
                            String strA002 = AbstractC41098Jc7.A00(c40962JZrA002);
                            InterfaceExecutorC879147r interfaceExecutorC879147rARm = cAk.mMailboxApiHandleMetaProvider.ARm(0);
                            MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
                            C18P.A1A(mailboxFutureImpl, interfaceExecutorC879147rARm, new C59061Tha(cAk, mailboxFutureImpl, lA0g2, str4, str5, strA002, jA0w, jA0w2), false);
                        }
                    }
                    AbstractC42681u7.A02(null, AbstractC42631u1.A00, new C36563HYq(c37464HrD, null, 48), AbstractC36435HSq.A1O(c37464HrD), 2);
                }
                return C0Es.A00;
            case 45:
                C479229a c479229a = (C479229a) this.A00;
                EnumC40032Iyw enumC40032Iyw = EnumC40032Iyw.A17;
                C24750yX.A0I(c479229a, enumC40032Iyw);
                return AbstractC42038JuL.A09(c479229a, enumC40032Iyw, null, null);
            case 46:
            case 47:
                C37464HrD c37464HrD2 = ((IKB) this.A00).A00;
                if (c37464HrD2.A0C) {
                    JSO jso3 = c37464HrD2.A05;
                    C24750yX.A0G(C0RG.A00, 0);
                    QuickPerformanceLogger quickPerformanceLogger = jso3.A01;
                    if (quickPerformanceLogger != null) {
                        quickPerformanceLogger.markerPoint(325718833, jso3.A00, "source_attribute_rendered");
                    }
                }
                InterfaceC44389Kvs interfaceC44389Kvs3 = ((JZO) c37464HrD2.A0A.getValue()).A00;
                if ((interfaceC44389Kvs3 instanceof KLJ) && (klj = (KLJ) interfaceC44389Kvs3) != null) {
                    JXL jxl4 = c37464HrD2.A02;
                    String str7 = klj.A06;
                    C40933JYn c40933JYn = jxl4.A09;
                    if (!C24750yX.areEqual(AbstractC40551JIs.A00, str7) && str7 != null) {
                        if (c40933JYn != null) {
                            C40933JYn.A00(EnumC40064Ize.LAST_RESPONSE_TOKEN_RECEIVED, c40933JYn, str7, C05A.A0E());
                        }
                        AbstractC40551JIs.A00 = str7;
                    }
                    C36497HVq.A00(klj, c37464HrD2, ViewModelKt.getViewModelScope(c37464HrD2), 26);
                }
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                C39649Isd c39649Isd = (C39649Isd) this.A00;
                C24750yX.A0G(c39649Isd, 1);
                return c39649Isd.Aod().A01(c39649Isd, AbstractC41146Jcv.A00(c39649Isd), true);
            case 49:
                AbstractC37438Hqe abstractC37438Hqe5 = (AbstractC37438Hqe) this.A00;
                return new C41715JmL((Application) AbstractC22361AkM.A04(abstractC37438Hqe5), abstractC37438Hqe5.requireContext(), abstractC37438Hqe5.A09());
        }
    }
}
