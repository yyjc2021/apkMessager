package p000X;

import android.content.ActivityNotFoundException;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.callmanager.callclient.gen.CallManagerCallClient;
import com.facebook.rsys.callmanager.gen.CallManagerClient;
import com.facebook.rsys.callmanager.gen.CallManagerConfig;
import com.facebook.rsys.crypto.gen.CryptoE2eeModel;
import com.facebook.rsys.execution.gen.Task;
import com.facebook.rsys.execution.gen.TaskExecutor;
import com.facebook.rsys.metaaivoicestate.api.gen.MetaAiVoiceStateApi;
import com.facebook.rsys.metaaivoicestate.api.gen.PsiToolData;
import com.facebook.rsys.metaaivoicestate.api.gen.SummarizeUnreadToolData;
import com.facebook.rsys.state.gen.State;
import com.facebook.stickers.generatedstickers.search.GeneratedStickerSearchFragment;
import com.facebook.xapp.messaging.browser.model.MessengerInAppBrowserLaunchParam;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.8si */
/* loaded from: classes5.dex */
public final class C187868si extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f537$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C187868si(Object obj, int i) {
        super(1);
        this.f537$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:250:0x03d8  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws Throwable {
        Function0 function0;
        C41998JtT c41998JtT;
        J0S j0sA01;
        boolean zOnTouch;
        Function1 function1;
        Object objA00;
        int i;
        int i2;
        C06A c06a;
        C06A c06a2;
        C30032E5v c30032E5v;
        HT6 ht6;
        switch (this.f537$t) {
            case 0:
                InterfaceC186928qq interfaceC186928qq = (InterfaceC186928qq) obj;
                C24750yX.A0G(interfaceC186928qq, 0);
                MetaAiVoiceStateApi metaAiVoiceStateApi = (MetaAiVoiceStateApi) InterfaceC186928qq.A00(MetaAiVoiceStateApi.CONVERTER, interfaceC186928qq);
                if (metaAiVoiceStateApi != null) {
                    metaAiVoiceStateApi.sendPsiToolResponse((PsiToolData) this.A00);
                }
                return C0Es.A00;
            case 1:
                InterfaceC186928qq interfaceC186928qq2 = (InterfaceC186928qq) obj;
                C24750yX.A0G(interfaceC186928qq2, 0);
                MetaAiVoiceStateApi metaAiVoiceStateApi2 = (MetaAiVoiceStateApi) InterfaceC186928qq.A00(MetaAiVoiceStateApi.CONVERTER, interfaceC186928qq2);
                if (metaAiVoiceStateApi2 != null) {
                    metaAiVoiceStateApi2.sendSummarizeUnreadToolResponse((SummarizeUnreadToolData) this.A00);
                }
                return C0Es.A00;
            case 2:
                C24750yX.A0G(obj, 0);
                return new C22477AmH(21, obj, this.A00);
            case 3:
                C189608wU c189608wU = (C189608wU) obj;
                C24750yX.A0G(c189608wU, 0);
                C189548wM c189548wM = new C072509z() { // from class: X.8wM
                    @Override // p000X.C072509z, p000X.InterfaceC09470Kx
                    public Object get(Object obj2) {
                        return Integer.valueOf(((State) obj2).callState);
                    }
                };
                HT6 ht62 = new HT6(this.A00, 27);
                C02M.A05("SubscriptionInitializerV3.selectProperty", -1611941314);
                try {
                    C92D c92d = new C92D(ht62, 0);
                    C06A c06a3 = c189608wU.A03;
                    Object arrayList = c06a3.get(State.class);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        c06a3.put(State.class, arrayList);
                    }
                    C07260Aa.A04(c189548wM, 1);
                    ((List) arrayList).add(c189548wM);
                    C06A c06a4 = c189608wU.A05;
                    C07260Aa.A04(c189548wM, 1);
                    c06a4.put(c189548wM, c92d);
                    i2 = -1249474922;
                    C02M.A00(i2);
                    return C0Es.A00;
                } catch (Throwable th) {
                    th = th;
                    i = -485451469;
                    C02M.A00(i);
                    throw th;
                }
            case 4:
                C24750yX.A0G(obj, 0);
                return new C22477AmH(25, this.A00, obj);
            case 5:
                CallManagerClient callManagerClient = (CallManagerClient) obj;
                C24750yX.A0G(callManagerClient, 0);
                CallManagerCallClient callManagerCallClientCreateCallManager = CallManagerCallClient.CProxy.createCallManager(new CallManagerConfig(false, false), callManagerClient, C90m.A00, null);
                C24750yX.A0C(callManagerCallClientCreateCallManager);
                return callManagerCallClientCreateCallManager;
            case 6:
                final Runnable runnable = (Runnable) obj;
                C24750yX.A0G(runnable, 0);
                ((TaskExecutor) this.A00).execute(new Task() { // from class: X.8p2
                    @Override // com.facebook.rsys.execution.gen.Task
                    public void run() {
                        runnable.run();
                    }
                }, 0L);
                return C0Es.A00;
            case 7:
                C78343kV.A03.A05("MsgrRUPBlockFragment", "Learn more button clicked \u2013 launching help center", new Object[0]);
                MessengerInAppBrowserLaunchParam messengerInAppBrowserLaunchParam = new MessengerInAppBrowserLaunchParam(null, EnumC93794aH.A1V, MessengerInAppBrowserLaunchParam.A0I, null, null, null, null, null, null, false, true);
                try {
                    Uri uriA04 = C0C4.A04("https://www.facebook.com/help/218228001910904");
                    if (uriA04 != null) {
                        Fragment fragment = (Fragment) this.A00;
                        ((GTB) AbstractC272018e.A05(101283)).A0E(fragment.requireContext(), uriA04, AbstractC175878It.A02(fragment, "MsgrRUPBlockFragment"), messengerInAppBrowserLaunchParam);
                    }
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
                return C0Es.A00;
            case 8:
                C78343kV.A03.A05("MsgrRUPBlockFragment", "Update button clicked \u2013 launching play store", C18N.A1Z());
                C111455Kn c111455Kn = (C111455Kn) AbstractC272018e.A05(67683);
                try {
                    Fragment fragment2 = (Fragment) this.A00;
                    Context contextRequireContext = fragment2.requireContext();
                    String packageName = fragment2.requireContext().getPackageName();
                    C24750yX.A0C(packageName);
                    c111455Kn.A06(contextRequireContext, packageName);
                } catch (ActivityNotFoundException unused2) {
                    C06I c06i = (C06I) C272118f.A01(3);
                    Uri uriA042 = null;
                    try {
                        uriA042 = C0C4.A04("https://play.google.com/store/apps/details?id=com.facebook.orca");
                    } catch (SecurityException | UnsupportedOperationException unused3) {
                    }
                    c06i.A06().A0B(((Fragment) this.A00).getContext(), AbstractC93734aB.A0D(uriA042));
                }
                return C0Es.A00;
            case 9:
                C24750yX.A0G(obj, 0);
                AbstractC39001IeZ.A03();
                throw null;
            case 10:
                C176438Lq c176438Lq = (C176438Lq) this.A00;
                AbstractC42681u7.A02(null, null, new C22689App(c176438Lq, null, 41), c176438Lq.A06, 3);
                return C0Es.A00;
            case 11:
                C189608wU c189608wUA0T = AbstractC165617oR.A0T(obj);
                HT6 ht63 = new HT6(this.A00, 28);
                C02M.A05("SubscriptionInitializerV3.selectModel", 934080506);
                try {
                    c189608wUA0T.A04.put(CryptoE2eeModel.class, new C92D(ht63, 1));
                    i2 = 784224920;
                    C02M.A00(i2);
                    return C0Es.A00;
                } catch (Throwable th2) {
                    th = th2;
                    i = 78614258;
                    C02M.A00(i);
                    throw th;
                }
            case 12:
                zOnTouch = C18O.A1W(((C8MC) obj).A03.A00(), this.A00);
                return Boolean.valueOf(zOnTouch);
            case 13:
                return C8CK.A05.A01((Context) this.A00);
            case 14:
            case 15:
                JY6 jy6 = (JY6) obj;
                C24750yX.A0G(jy6, 0);
                zOnTouch = C24750yX.areEqual(jy6.A00(), ((FbUserSessionImpl) ((FbUserSession) ((C36556HYj) this.A00).A05.A00())).A02);
                return Boolean.valueOf(zOnTouch);
            case 16:
                C189608wU c189608wUA0T2 = AbstractC165617oR.A0T(obj);
                C21855AbU c21855AbU = new C072509z() { // from class: X.AbU
                    @Override // p000X.C072509z, p000X.InterfaceC09470Kx
                    public Object get(Object obj2) {
                        return Integer.valueOf(((State) obj2).callState);
                    }
                };
                Object obj2 = this.A00;
                HT6 ht64 = new HT6(obj2, 29);
                C02M.A05("SubscriptionInitializerV3.selectProperty", 479613960);
                try {
                    C92D c92d2 = new C92D(ht64, 2);
                    c06a = c189608wUA0T2.A03;
                    List list = (List) AbstractC165637oT.A0u(State.class, c06a);
                    C07260Aa.A04(c21855AbU, 1);
                    list.add(c21855AbU);
                    c06a2 = c189608wUA0T2.A05;
                    C07260Aa.A04(c21855AbU, 1);
                    c06a2.put(c21855AbU, c92d2);
                    C02M.A00(24786153);
                    c30032E5v = new C072509z() { // from class: X.E5v
                        @Override // p000X.C072509z, p000X.InterfaceC09470Kx
                        public Object get(Object obj3) {
                            return Boolean.valueOf(((C189508wH) obj3).A02);
                        }
                    };
                    ht6 = new HT6(obj2, 30);
                    C02M.A05("SubscriptionInitializerV3.selectProperty", -1429505801);
                } catch (Throwable th3) {
                    th = th3;
                    i = -1770052888;
                }
                try {
                    AbstractC165637oT.A1Q(AbstractC165637oT.A0u(C189508wH.class, c06a), c30032E5v, new C92D(ht6, 3), c06a2);
                    i2 = -1354447421;
                    C02M.A00(i2);
                    return C0Es.A00;
                } catch (Throwable th4) {
                    th = th4;
                    i = -825272435;
                    C02M.A00(i);
                    throw th;
                }
            case 17:
                C189608wU c189608wUA0T3 = AbstractC165617oR.A0T(obj);
                AXD axd = AXD.A00;
                HT6 ht65 = new HT6(this.A00, 31);
                C02M.A05("SubscriptionInitializerV3.selectProperty", 759844502);
                try {
                    C189608wU.A01(c189608wUA0T3, AbstractC165637oT.A0u(C9v0.class, c189608wUA0T3.A03), axd, new C92D(ht65, 4));
                    i2 = -1418785125;
                    C02M.A00(i2);
                    return C0Es.A00;
                } catch (Throwable th5) {
                    th = th5;
                    i = 1783264840;
                    C02M.A00(i);
                    throw th;
                }
            case 18:
                AbstractC186988qx abstractC186988qx = (AbstractC186988qx) obj;
                C24750yX.A0G(abstractC186988qx, 0);
                C185578o2.A01(abstractC186988qx, (C185578o2) this.A00, false, false);
                return C0Es.A00;
            case 19:
                if (AnonymousClass001.A1U(obj)) {
                    function1 = C8SI.A01;
                    objA00 = this.A00;
                    function1.invoke(objA00);
                    return C0Es.A00;
                }
                EnumC78313kS enumC78313kS = EnumC78313kS.A1M;
                String strAwk = ((InterfaceC186928qq) this.A00).Awk();
                CallModel callModel = (CallModel) ((C80023nd) AbstractC79973nY.A02(strAwk).AqB().invoke()).A00(CallModel.class);
                AbstractC78323kT.A00(enumC78313kS, null, strAwk, callModel != null ? callModel.sharedCallId : null, C18O.A0x("reason", "ConnectionService call not permitted"));
                return C0Es.A00;
            case 20:
                function0 = ((C24707Bk8) this.A00).A04;
                function0.invoke();
                return C0Es.A00;
            case 21:
                function0 = ((C24707Bk8) this.A00).A03;
                function0.invoke();
                return C0Es.A00;
            case 22:
                C27484Cvt c27484Cvt = (C27484Cvt) obj;
                C24750yX.A0G(c27484Cvt, 0);
                function1 = ((C24707Bk8) this.A00).A05;
                objA00 = c27484Cvt.A00();
                function1.invoke(objA00);
                return C0Es.A00;
            case 23:
                C112665Pu c112665Pu = (C112665Pu) obj;
                C24750yX.A0G(c112665Pu, 0);
                zOnTouch = ((C38465IMk) this.A00).A00.onTouch(c112665Pu.A01(), c112665Pu.A00());
                return Boolean.valueOf(zOnTouch);
            case 24:
            case 25:
                CharSequence text = AbstractC93744aC.A05((Fragment) this.A00).getText(R.string._name_removed__res_0x7f140152);
                C24750yX.A0C(text);
                return new IPR(EnumC65342xb.CENTER, text, C0RG.A0N, C0RG.A00);
            case 26:
                return new IPR(EnumC65342xb.CENTER, (CharSequence) this.A00, C0RG.A01, C0RG.A00);
            case 27:
                ContentValues contentValues = (ContentValues) obj;
                C24750yX.A0G(contentValues, 0);
                contentValues.put("data", (byte[]) this.A00);
                return C0Es.A00;
            case 28:
            case 29:
            default:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                return C71T.A00((C71T) this.A00, abstractC1519679d != null ? abstractC1519679d.A03 : null, null);
            case 30:
                ((C140706i8) this.A00).A00.A01(C0RG.A00, 3L, null, null, null, 3L, 24L);
                return C0Es.A00;
            case 31:
                String str = (String) obj;
                C24750yX.A0G(str, 0);
                GeneratedStickerSearchFragment generatedStickerSearchFragment = (GeneratedStickerSearchFragment) this.A00;
                generatedStickerSearchFragment.A0M = false;
                GeneratedStickerSearchFragment.A0F(generatedStickerSearchFragment, str, false);
                return C0Es.A00;
            case 32:
                C09Z c09z = (C09Z) this.A00;
                FragmentActivity activity = c09z.getActivity();
                C0X0 parentFragmentManager = c09z.getParentFragmentManager();
                if (activity != null && !activity.isFinishing() && !activity.isDestroyed() && !parentFragmentManager.A0B) {
                    c09z.A0z();
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                c41998JtT = (C41998JtT) this.A00;
                j0sA01 = C41998JtT.A01((C46408Lzd) c41998JtT.A08.getValue(), (J0S) obj);
                if (j0sA01 != null) {
                    c41998JtT.A06.setValue(j0sA01);
                }
                return C0Es.A00;
            case 34:
                c41998JtT = (C41998JtT) this.A00;
                j0sA01 = C41998JtT.A01((C46408Lzd) obj, (J0S) c41998JtT.A07.getValue());
                if (j0sA01 != null) {
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                IPK ipk = (IPK) this.A00;
                CallerContext callerContext = IPK.A04;
                function0 = ipk.A02;
                function0.invoke();
                return C0Es.A00;
            case 36:
                IPK ipk2 = (IPK) this.A00;
                CallerContext callerContext2 = IPK.A04;
                function0 = ipk2.A03;
                function0.invoke();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                function0 = ((IK3) this.A00).A00;
                function0.invoke();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                function0 = ((IQ0) this.A00).A05;
                function0.invoke();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                function0 = ((IQ0) this.A00).A04;
                function0.invoke();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                function0 = ((IQ0) this.A00).A03;
                function0.invoke();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                function0 = ((IQ0) this.A00).A06;
                function0.invoke();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                AbstractC165617oR.A0b(obj).Bz2((List) this.A00);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                AbstractC165617oR.A0b(obj).Bz8((List) this.A00);
                return C0Es.A00;
            case 44:
                AbstractC165617oR.A0b(obj).C8b((AAR) this.A00);
                return C0Es.A00;
            case 45:
                AbstractC165617oR.A0b(obj).COq((EnumC105054wK) this.A00);
                return C0Es.A00;
            case 46:
                AbstractC165617oR.A0b(obj).CWs((List) this.A00);
                return C0Es.A00;
            case 47:
                C24750yX.A0G(obj, 0);
                C167327sI c167327sI = ((C196159Mk) this.A00).A00;
                C103434sb c103434sb = c167327sI.A14;
                if ((C18N.A1X(C103434sb.A01(c103434sb), 36323131127779256L) || C18N.A1X(C103434sb.A01(c103434sb), 36323131128238011L)) && ((!C167327sI.A0m(c167327sI) || C18N.A1X(C103434sb.A01(c103434sb), 36323131127844793L)) && !C167327sI.A0m(c167327sI))) {
                    ((MobileConfigUnsafeContext) C103434sb.A01(c103434sb)).Ac4(36323131127910330L);
                }
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                ((C476427v) C272118f.A01(67668)).A03(new AAQ());
                return C0Es.A00;
            case 49:
                C49412Fr c49412Fr = (C49412Fr) obj;
                C24750yX.A0G(c49412Fr, 0);
                BtX btX = (BtX) this.A00;
                c49412Fr.A02(new C22461Am1(btX, 22), new Object[]{btX.A03});
                c49412Fr.A02(new C22461Am1(btX, 23), new Object[]{btX.A04.A03()});
                return C0Es.A00;
        }
    }
}
