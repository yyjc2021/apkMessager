package p000X;

import android.app.Activity;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatModelPaths;
import com.facebook.common.util.Either;
import com.facebook.fblibraries.fblogin.FirstPartySsoSessionInfo;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.graphql.executor.OfflineMutationsManager;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.growth.model.DeviceOwnerData;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueSplash;
import com.facebook.messaging.media.download.params.response.DownloadedMedia;
import com.facebook.messaging.media.photoquality.PhotoQuality;
import com.facebook.messaging.media.photoquality.PhotoQualityCacheItem;
import com.facebook.messaging.media.photoquality.PhotoQualityQueryResult;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.service.model.SetSettingsParams;
import com.facebook.native_bridge.NativeDataPromise;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.stickers.model.StickerPack;
import com.facebook.stickers.service.models.FetchStickerPacksResult;
import com.facebook.stickers.store.StickerStoreFragment;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.widget.titlebar.TitleBarButtonSpec;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.MoreExecutors;
import com.google.common.util.concurrent.SettableFuture;
import com.mapbox.mapboxsdk.C0424R;
import com.mapbox.mapboxsdk.style.layers.Property;
import dalvik.annotation.optimization.NeverInline;
import java.io.File;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Lock;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class L9u implements C4LW {

    /* renamed from: $t */
    public final int f2670$t;
    public final Object A00;
    public final Object A01;

    @NeverInline
    public L9u(C36624HaZ c36624HaZ, InterfaceC44543KyP interfaceC44543KyP, int i) {
        this.f2670$t = i;
        if (i != 0) {
            this.A00 = c36624HaZ;
            this.A01 = interfaceC44543KyP;
        } else {
            this.A01 = interfaceC44543KyP;
            this.A00 = c36624HaZ;
        }
    }

    public static L9u A00(Object obj, Object obj2, int i) {
        return new L9u(obj, obj2, i);
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        Object obj;
        OWG owg;
        int i;
        C46178Lso c46178Lso;
        AtomicBoolean atomicBoolean;
        switch (this.f2670$t) {
            case 0:
                AbstractC44810L6p.A1H(AbstractC44810L6p.A0Z(AbstractC44810L6p.A0Y(), C05A.A0E()), (InterfaceC44543KyP) this.A01, this.A00);
                return;
            case 1:
                C1GT.A00(((NjO) this.A00).A0x, this.A01, null);
                C18960nH.A0H(NjO.A0z, "Prefetching SSO credentials failed", th);
                return;
            case 2:
                ((C4LW) this.A01).onFailure(th);
                return;
            case 3:
                C24750yX.A0G(th, 0);
                C18960nH.A0H("OpenUserProfileImplementation", "failed to fetch user for contextual profile bloks action; using fallback", th);
                Function1 function1 = (Function1) this.A01;
                Object obj2 = this.A00;
                C24750yX.A0F(obj2);
                function1.invoke(obj2);
                return;
            case 4:
                AbstractC47012Maf.A00((C36624HaZ) this.A00, (InterfaceC44543KyP) this.A01, C0RG.A0u);
                return;
            case 5:
            case 32:
            default:
                return;
            case 6:
                ((AbstractC62992t9) ((L9u) this.A00).A01).setException(th);
                Iterator it = ((AbstractCollection) this.A01).iterator();
                while (it.hasNext()) {
                    AbstractC44812L6r.A1T(((MQ7) it.next()).A00);
                }
                return;
            case 7:
                obj = this.A01;
                ((AbstractC62992t9) obj).setException(th);
                return;
            case 8:
                C24750yX.A0G(th, 0);
                OTR otr = (OTR) this.A00;
                C48338MzY c48338MzY = new C48338MzY();
                c48338MzY.A00 = EnumC46609MHr.VOLTRON_MODULE_FAILURE;
                c48338MzY.A02 = th;
                otr.BwO(null, c48338MzY.A00());
                return;
            case 9:
                ((NativeDataPromise) this.A01).setException(th.toString());
                return;
            case 10:
                C24750yX.A0G(th, 0);
                ((C4LW) this.A01).onFailure(th);
                C48019MsC c48019MsC = (C48019MsC) this.A00;
                CountDownLatch countDownLatch = c48019MsC.A02;
                countDownLatch.countDown();
                C49311Nlq.A01(c48019MsC.A00, c48019MsC.A01, countDownLatch);
                return;
            case 11:
                owg = (OWG) this.A01;
                i = 0;
                owg.C4e(th, i);
                return;
            case 12:
                owg = (OWG) this.A01;
                i = 1;
                owg.C4e(th, i);
                return;
            case 13:
                C48161Muv c48161Muv = (C48161Muv) this.A01;
                if (!AbstractC44812L6r.A1Y(c48161Muv.A00)) {
                    throw AnonymousClass001.A0T("HttpRequest already handled");
                }
                c48161Muv.A04.A02(6, th);
                return;
            case 14:
                ((OfflineMutationsManager) this.A00).A0A.set(false);
                ((InterfaceC50450OTf) this.A01).CAi(!r2.A06.A02().isEmpty());
                C18960nH.A07(OfflineMutationsManager.class, "Unexpected failure during retry", th);
                return;
            case 15:
                C24750yX.A0G(th, 0);
                ((InterfaceC50456OTm) this.A00).BUl(th);
                return;
            case 16:
                C24750yX.A0G(th, 0);
                AbstractC46989MZk abstractC46989MZk = (AbstractC46989MZk) this.A01;
                abstractC46989MZk.A00().A01(EnumC46650MKc.FETCHING_FAILED);
                abstractC46989MZk.A00().A02(th);
                ((OWO) this.A00).C4R();
                return;
            case 17:
            case 20:
                c46178Lso = (C46178Lso) this.A00;
                C28051Cd c28051Cd = C46178Lso.A0W;
                AbstractC44812L6r.A0a(c46178Lso.A07, c46178Lso).A0R(false);
                atomicBoolean = c46178Lso.A0J;
                atomicBoolean.set(true);
                C46178Lso.A04(c46178Lso);
                return;
            case 18:
                C46178Lso.A03((C0M4) this.A01, (C46178Lso) this.A00);
                return;
            case 19:
                c46178Lso = (C46178Lso) this.A00;
                C28051Cd c28051Cd2 = C46178Lso.A0W;
                AbstractC44810L6p.A0J(c46178Lso.A07).A0A(EnumC46611MHt.A0s);
                atomicBoolean = c46178Lso.A0K;
                atomicBoolean.set(true);
                C46178Lso.A04(c46178Lso);
                return;
            case 21:
                OZR.A00((NNZ) this.A00);
                return;
            case 22:
                C48639NDr.A00((C48639NDr) this.A00).A02(C0RG.A06);
                return;
            case 23:
                C24750yX.A0G(th, 0);
                C18960nH.A08(N10.class, "Failed to get response for thread: %s", th, C18N.A1a(((ThreadKey) this.A00).A0w()));
                return;
            case 24:
                C24750yX.A0G(th, 0);
                C48693NKv c48693NKv = (C48693NKv) this.A01;
                FbUserSession fbUserSession = (FbUserSession) this.A00;
                synchronized (c48693NKv) {
                    C48693NKv.A01(c48693NKv, ((long) c48693NKv.A00) < 5 ? C0RG.A01 : C0RG.A0C, th);
                    c48693NKv.A02 = null;
                    C47935Mqm c47935Mqm = c48693NKv.A04;
                    if (c47935Mqm == null) {
                        c47935Mqm = new C47935Mqm();
                        c48693NKv.A04 = c47935Mqm;
                    }
                    c47935Mqm.A01 = true;
                    SetSettingsParams setSettingsParams = c48693NKv.A03;
                    if (setSettingsParams != null) {
                        c47935Mqm.A00 = setSettingsParams.A00;
                    }
                    c48693NKv.A03 = null;
                    int i2 = c48693NKv.A00;
                    if (i2 < 5) {
                        c48693NKv.A00 = i2 + 1;
                        c48693NKv.A01 = Math.min(2 * c48693NKv.A01, 600000L);
                        AbstractC93754aD.A0z(c48693NKv.A09).schedule(new RunnableC50069OBh(fbUserSession, c48693NKv), c48693NKv.A01, TimeUnit.MILLISECONDS);
                    } else {
                        c48693NKv.A00 = 0;
                        c48693NKv.A01 = 4000L;
                    }
                }
                return;
            case 25:
            case 27:
                InterfaceC50511OWd interfaceC50511OWd = (InterfaceC50511OWd) this.A01;
                Integer num = C0RG.A0C;
                if (th != null) {
                    th.toString();
                }
                interfaceC50511OWd.CPy(null, num);
                return;
            case 26:
                C47790MoJ c47790MoJ = (C47790MoJ) this.A01;
                if (th != null) {
                    th.toString();
                }
                DialogC45229LaH dialogC45229LaH = c47790MoJ.A00;
                DialogC37024HhJ dialogC37024HhJ = dialogC45229LaH.A03;
                if (dialogC37024HhJ != null) {
                    dialogC37024HhJ.show();
                }
                dialogC45229LaH.A00.removeCallbacksAndMessages(null);
                dialogC45229LaH.dismiss();
                return;
            case 28:
                ((C48145Mue) this.A00).A04 = false;
                N0V n0v = (N0V) this.A01;
                Integer num2 = C0RG.A0C;
                if (th != null) {
                    th.toString();
                }
                n0v.A00(null, num2);
                return;
            case 29:
                C46349Lxf c46349Lxf = (C46349Lxf) this.A00;
                c46349Lxf.A08.A00();
                c46349Lxf.A0A.set(MG4.FAILURE);
                return;
            case 30:
                C46350Lxg c46350Lxg = (C46350Lxg) this.A00;
                MPE mpe = ((C47954Mr5) c46350Lxg.A0O.get()).A00.A00;
                String strA00 = AbstractC36434HSp.A00(307);
                QuickPerformanceLogger quickPerformanceLogger = mpe.A00;
                if (quickPerformanceLogger != null) {
                    quickPerformanceLogger.markerAnnotate(319422465, AbstractC10760Rg.A0k("was_", "fetch_payment_methods", "_successful"), false);
                    quickPerformanceLogger.markerAnnotate(319422465, AbstractC10760Rg.A0Z("fetch_payment_methods", "_failure_reason"), strA00);
                    quickPerformanceLogger.markerPoint(319422465, AbstractC10760Rg.A0Z("fetch_payment_methods", "_end"));
                }
                c46350Lxg.A07.A00();
                c46350Lxg.A07.A00.A06.A07.A00();
                return;
            case 31:
                C18960nH.A05(C46350Lxg.class, "Failed to fetch error", th);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                C24750yX.A0G(th, 0);
                C18960nH.A0H("ConsentPromptGraphQLModel", "Failed to fetch action: %s", th);
                ((C48317MzB) this.A00).A00(th);
                return;
            case 34:
                AbstractC97294h0.A00((InterfaceC12540aG) this.A01, EnumC96704fv.CLIENT_ERROR, null, ((LD1) this.A00).A00, AbstractC10760Rg.A1C("GraphQL fetch failure: ", th));
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                C24750yX.A0G(th, 0);
                ((InterfaceC50472OUj) this.A00).BwM();
                NP2 np2 = ((LT8) this.A01).A08;
                if (np2 != null) {
                    np2.A0L("cloud_game_take_screenshot_fail", "Take game screenshot failed", th);
                    return;
                }
                return;
            case 36:
                EnumC46563MFq enumC46563MFq = (EnumC46563MFq) this.A01;
                C18960nH.A08(StickerStoreFragment.class, "Fetching store packs tab failed: %s", th, enumC46563MFq);
                StickerStoreFragment stickerStoreFragment = (StickerStoreFragment) this.A00;
                C18N.A0I(stickerStoreFragment.A0P).softReport(StickerStoreFragment.class.getName(), AnonymousClass001.A0Z(enumC46563MFq, "Fetching store packs tab failed: ", AnonymousClass001.A0k()), th);
                C34144G8w c34144G8w = stickerStoreFragment.A0R;
                C2R7 c2r7A0A = AbstractC44813L6s.A0A("sticker_store");
                c2r7A0A.A0E("action", "sticker_store_tab_load_error");
                c2r7A0A.A0E("store_tab", enumC46563MFq.toString());
                AnonymousClass066.A00(stickerStoreFragment.A04);
                c34144G8w.A00(c2r7A0A);
                int i3 = 2132023194;
                if ((th instanceof ServiceException) && ((ServiceException) th).errorCode == EnumC37701k2.CONNECTION_FAILURE) {
                    i3 = 2132033478;
                }
                stickerStoreFragment.A0B.A0E(i3);
                stickerStoreFragment.A0B.A0G(false);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                C24750yX.A0G(th, 0);
                obj = this.A00;
                ((AbstractC62992t9) obj).setException(th);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                C24750yX.A0G(th, 0);
                C18P.A0O().softReport("DocumentViewUtil", "failed to open file", th);
                Number number = (Number) this.A00;
                if (number != null) {
                    AbstractC165617oR.A1T((C133746Pz) AbstractC165627oS.A12(((C48654NEs) this.A01).A00, 49494), number.intValue());
                    return;
                }
                return;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:1078:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:1115:0x042d  */
    /* JADX WARN: Removed duplicated region for block: B:1157:0x0533  */
    /* JADX WARN: Removed duplicated region for block: B:1324:0x09cb  */
    @Override // p000X.C4LW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) throws JSONException, Resources.NotFoundException {
        C36624HaZ c36624HaZ;
        InterfaceC44543KyP interfaceC44543KyP;
        Integer num;
        ListenableFuture listenableFutureA01;
        C4LW c4lwA00;
        C0M4 c0m4;
        AbstractC62992t9 abstractC62992t9;
        C27201CqW c27201CqW;
        OWG owg;
        String str;
        int i;
        OKL okl;
        Object obj2;
        AbstractC46989MZk abstractC46989MZk;
        Object objA03;
        C46178Lso c46178Lso;
        HashSet hashSet;
        C46178Lso c46178Lso2;
        Object obj3;
        HT4 ht4A0J;
        LlZ llZ;
        C47790MoJ c47790MoJ;
        Object obj4;
        Object obj5;
        HT4 ht4A0J2;
        HT4 ht4A0J3;
        LlZ llZ2;
        N0V n0v;
        Integer num2;
        Object obj6;
        String strA0t;
        String str2;
        String str3;
        HT4 ht4;
        HT4 ht4A0J4;
        Class cls;
        int i2;
        int i3;
        HT4 ht4A0K;
        Object obj7;
        boolean z;
        String strA0T;
        Object obj8;
        switch (this.f2670$t) {
            case 0:
                AbstractC44810L6p.A1H(AbstractC44812L6r.A0x(obj), (InterfaceC44543KyP) this.A01, this.A00);
                return;
            case 1:
                NjO njO = (NjO) this.A00;
                if (C1GT.A00(njO.A0x, this.A01, null)) {
                    njO.A0y.set(obj);
                    return;
                }
                return;
            case 2:
                MQ1 mq1 = (MQ1) obj;
                ((C46828MRt) this.A00).A01 = mq1;
                ((C4LW) this.A01).onSuccess(mq1);
                return;
            case 3:
                C24750yX.A0G(obj, 0);
                AbstractC22352AkD.A1V(this.A01, obj);
                return;
            case 4:
                DownloadedMedia downloadedMedia = (DownloadedMedia) obj;
                if (downloadedMedia == null) {
                    c36624HaZ = (C36624HaZ) this.A00;
                    interfaceC44543KyP = (InterfaceC44543KyP) this.A01;
                    num = C0RG.A0u;
                } else {
                    int iIntValue = downloadedMedia.A01.intValue();
                    if (iIntValue == 0) {
                        c36624HaZ = (C36624HaZ) this.A00;
                        interfaceC44543KyP = (InterfaceC44543KyP) this.A01;
                        num = C0RG.A00;
                    } else if (iIntValue == 3) {
                        c36624HaZ = (C36624HaZ) this.A00;
                        interfaceC44543KyP = (InterfaceC44543KyP) this.A01;
                        num = C0RG.A0N;
                    } else if (iIntValue == 1) {
                        c36624HaZ = (C36624HaZ) this.A00;
                        interfaceC44543KyP = (InterfaceC44543KyP) this.A01;
                        num = C0RG.A0j;
                    }
                }
                AbstractC47012Maf.A00(c36624HaZ, interfaceC44543KyP, num);
                return;
            case 5:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                if (abstractC1519679d == null || (obj7 = abstractC1519679d.A03) == null) {
                    return;
                }
                Function1 function1 = (Function1) this.A01;
                OTG otg = (OTG) this.A00;
                Object objInvoke = function1.invoke(obj7);
                if (objInvoke != null) {
                    otg.CeJ(objInvoke);
                    return;
                }
                return;
            case 6:
                ECF.A1Z(((L9u) this.A00).A01, obj);
                Iterator it = ((AbstractCollection) this.A01).iterator();
                while (it.hasNext()) {
                    AbstractC44812L6r.A1T(((MQ7) it.next()).A00);
                }
                return;
            case 7:
                List<MQ7> list = (List) obj;
                if (list == null) {
                    abstractC62992t9 = (AbstractC62992t9) this.A01;
                    c27201CqW = null;
                    abstractC62992t9.set(c27201CqW);
                    return;
                }
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                for (MQ7 mq7 : list) {
                    if (mq7 != null) {
                        C47669MmF c47669MmF = (C47669MmF) ((C48641NDw) this.A00).A04.get();
                        SettableFuture settableFutureA0f = C18N.A0f();
                        File file = mq7.A00;
                        String path = file.getPath();
                        C24750yX.A0C(path);
                        String strA00 = C53W.A00(path);
                        if (strA00 == null) {
                            settableFutureA0f.setException(new C52312PkR(null, null, AbstractC10760Rg.A0Z("Unable to extract mime type for ", file.getPath()), Collections.emptyMap(), 0, 0L, false, false));
                        } else {
                            C44926LCt c44926LCt = new C44926LCt(file, strA00);
                            C104054tn c104054tn = ((C104034tl) C273418w.A0D(c47669MmF.A00)).A00;
                            C24750yX.A0C(c104054tn);
                            try {
                                c104054tn.DBu(AbstractC44812L6r.A0Q(), c44926LCt, new C49343NmT(mq7, settableFutureA0f, 0));
                            } catch (Exception e) {
                                settableFutureA0f.setException(e);
                            }
                        }
                        arrayListA0t.add(settableFutureA0f);
                        arrayListA0t2.add(mq7);
                    }
                }
                listenableFutureA01 = C1E6.A01(arrayListA0t);
                c4lwA00 = A00(arrayListA0t2, this, 6);
                c0m4 = ((C48641NDw) this.A00).A02;
                C1E6.A0C(c0m4, c4lwA00, listenableFutureA01);
                return;
            case 8:
                ((OTR) this.A00).BwO(((XplatModelPaths) this.A01).aRModelPaths, null);
                return;
            case 9:
                try {
                    ((NativeDataPromise) this.A01).setValue(obj);
                    return;
                } catch (Exception e2) {
                    ((NativeDataPromise) this.A01).setException(e2.toString());
                    return;
                }
            case 10:
                ((C4LW) this.A01).onSuccess(obj);
                C48019MsC c48019MsC = (C48019MsC) this.A00;
                CountDownLatch countDownLatch = c48019MsC.A02;
                countDownLatch.countDown();
                C49311Nlq.A01(c48019MsC.A00, c48019MsC.A01, countDownLatch);
                return;
            case 11:
                MQS mqs = (MQS) obj;
                owg = (OWG) this.A01;
                str = mqs.A01;
                i = mqs.A00;
                owg.CYA(str, i);
                return;
            case 12:
                MQT mqt = (MQT) obj;
                int i4 = mqt.A00;
                owg = (OWG) this.A01;
                if (i4 != 0) {
                    owg.C4e(ECF.A1I(mqt.A01), i4);
                    return;
                }
                str = null;
                i = 0;
                owg.CYA(str, i);
                return;
            case 13:
                MSB msb = (MSB) obj;
                C48161Muv c48161Muv = (C48161Muv) this.A01;
                int i5 = 0;
                if (!c48161Muv.A00.compareAndSet(false, true)) {
                    throw AnonymousClass001.A0T("HttpRequest already handled");
                }
                List list2 = c48161Muv.A05;
                int i6 = msb.A00;
                boolean zContains = list2.contains(Integer.valueOf(i6));
                NFM nfm = c48161Muv.A04;
                if (zContains) {
                    List list3 = nfm.A04;
                    list3.set(c48161Muv.A02, String.valueOf(i6));
                    int i7 = c48161Muv.A03;
                    String str4 = msb.A02;
                    if (str4 == null) {
                        str4 = "";
                    }
                    list3.set(i7, str4);
                    int i8 = c48161Muv.A01;
                    String str5 = msb.A01;
                    if (str5 == null) {
                        str5 = "";
                    }
                    list3.set(i8, str5);
                    okl = null;
                } else {
                    i5 = 7;
                    okl = new OKL(AbstractC10760Rg.A0V("Unacceptable HTTP code: ", i6));
                    okl.errorCode = 7;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                }
                nfm.A02(i5, okl);
                return;
            case 14:
                ((OfflineMutationsManager) this.A00).A0A.set(false);
                ((InterfaceC50450OTf) this.A01).CAi(!r3.A06.A02().isEmpty());
                return;
            case 15:
                InterfaceC50532OXf interfaceC50532OXf = (InterfaceC50532OXf) obj;
                C24750yX.A0G(interfaceC50532OXf, 0);
                ((InterfaceC162207iM) this.A01).BUf(interfaceC50532OXf);
                return;
            case 16:
                AbstractC1519679d abstractC1519679d2 = (AbstractC1519679d) obj;
                if (abstractC1519679d2 == null || (obj2 = abstractC1519679d2.A03) == null || (objA03 = (abstractC46989MZk = (AbstractC46989MZk) this.A01).A03(obj2)) == null) {
                    ((AbstractC46989MZk) this.A01).A00().A01(EnumC46650MKc.RENDERING_FAILED);
                    ((OWO) this.A00).C4R();
                    return;
                } else {
                    abstractC46989MZk.A00().A01(EnumC46650MKc.FETCHING_DONE);
                    ((OWO) this.A00).onSuccess(objA03);
                    return;
                }
            case 17:
                List list4 = (List) obj;
                if (list4 != null && list4.size() == 1) {
                    C46178Lso c46178Lso3 = (C46178Lso) this.A00;
                    AccountLoginSegueSplash accountLoginSegueSplash = (AccountLoginSegueSplash) ((AbstractC44967LEr) c46178Lso3).A02;
                    FirstPartySsoSessionInfo firstPartySsoSessionInfo = (FirstPartySsoSessionInfo) this.A01;
                    accountLoginSegueSplash.A04 = firstPartySsoSessionInfo;
                    C28051Cd c28051Cd = C46178Lso.A0W;
                    AbstractC44810L6p.A0J(c46178Lso3.A07).A00.A02 = firstPartySsoSessionInfo.A08;
                }
                c46178Lso = (C46178Lso) this.A00;
                C28051Cd c28051Cd2 = C46178Lso.A0W;
                AbstractC44812L6r.A0a(c46178Lso.A07, c46178Lso).A0R(true);
                c46178Lso.A0J.set(true);
                C46178Lso.A04(c46178Lso);
                return;
            case 18:
                List<FirstPartySsoSessionInfo> list5 = (List) obj;
                C0M4 c0m42 = (C0M4) this.A01;
                if (AnonymousClass001.A1U(c0m42.get()) && list5 != null && !list5.isEmpty()) {
                    LinkedHashMap linkedHashMapA10 = C18N.A10();
                    for (FirstPartySsoSessionInfo firstPartySsoSessionInfo2 : list5) {
                        String str6 = firstPartySsoSessionInfo2.A08;
                        if (!AbstractC29281Ij.A0D(str6, firstPartySsoSessionInfo2.A06)) {
                            if (AbstractC47177Mdh.A00(firstPartySsoSessionInfo2)) {
                                if (!linkedHashMapA10.containsKey(str6) || AbstractC47177Mdh.A00(firstPartySsoSessionInfo2)) {
                                    linkedHashMapA10.put(str6, firstPartySsoSessionInfo2);
                                }
                                C46178Lso c46178Lso4 = (C46178Lso) this.A00;
                                C28051Cd c28051Cd3 = C46178Lso.A0W;
                                hashSet = AbstractC44810L6p.A0J(c46178Lso4.A07).A00.A04;
                            } else {
                                C46178Lso c46178Lso5 = (C46178Lso) this.A00;
                                C28051Cd c28051Cd4 = C46178Lso.A0W;
                                hashSet = AbstractC44810L6p.A0J(c46178Lso5.A07).A00.A03;
                            }
                            hashSet.add(str6);
                        }
                    }
                    ArrayList arrayListA0v = AnonymousClass001.A0v(linkedHashMapA10.values());
                    ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                    Iterator it2 = arrayListA0v.iterator();
                    while (it2.hasNext()) {
                        AbstractC93734aB.A1a(arrayListA0t3, it2);
                    }
                    C46178Lso c46178Lso6 = (C46178Lso) this.A00;
                    C28051Cd c28051Cd5 = C46178Lso.A0W;
                    C0M4 c0m43 = c46178Lso6.A07;
                    AbstractC44810L6p.A0J(c0m43).A00.A01 = list5.size();
                    AbstractC44810L6p.A0J(c0m43).A00.A00 = arrayListA0t3.size();
                    List list6 = ((AccountLoginSegueSplash) ((AbstractC44967LEr) c46178Lso6).A02).A0A;
                    list6.clear();
                    list6.addAll(arrayListA0t3);
                }
                C46178Lso.A03(c0m42, (C46178Lso) this.A00);
                return;
            case 19:
                List list7 = (List) obj;
                if (list7 == null || list7.isEmpty()) {
                    c46178Lso2 = (C46178Lso) this.A00;
                    Object obj9 = this.A01;
                    C28051Cd c28051Cd6 = C46178Lso.A0W;
                    AbstractC44812L6r.A0a(c46178Lso2.A07, c46178Lso2).A0I(EnumC46611MHt.A3I, "ig_sso_");
                    C0M4 c0m44 = c46178Lso2.A08;
                    listenableFutureA01 = C1E6.A08(L7R.A00(MoreExecutors.listeningDecorator((ScheduledExecutorService) c0m44.get()), obj9, c46178Lso2, 15), (ScheduledExecutorService) c0m44.get(), TimeUnit.SECONDS, 5L);
                    c4lwA00 = LFk.A00(c46178Lso2, 13);
                    c0m4 = c46178Lso2.A0H;
                    C1E6.A0C(c0m4, c4lwA00, listenableFutureA01);
                    return;
                }
                Bundle bundleA0G = C18N.A0G();
                ArrayList<String> arrayListA0t4 = AnonymousClass001.A0t();
                ArrayList<Integer> arrayListA0t5 = AnonymousClass001.A0t();
                ArrayList<Integer> arrayListA0t6 = AnonymousClass001.A0t();
                HashMap mapA0w = AnonymousClass001.A0w();
                bundleA0G.putString(Property.SYMBOL_Z_ORDER_SOURCE, ConstantsKt.CAMERA_ID_FRONT);
                for (int i9 = 0; i9 < list7.size(); i9++) {
                    C57E c57e = ((C58F) list7.get(i9)).A01;
                    arrayListA0t4.add(c57e.A00);
                    int i10 = 2;
                    if (i9 == 0) {
                        i10 = 0;
                    }
                    AnonymousClass001.A1J(arrayListA0t5, i10);
                    mapA0w.put(String.valueOf(i9), c57e.A00);
                    AnonymousClass001.A1J(arrayListA0t6, i9);
                }
                bundleA0G.putStringArrayList("tokens", arrayListA0t4);
                bundleA0G.putIntegerArrayList("ig_account_status", arrayListA0t5);
                bundleA0G.putIntegerArrayList("access_token_indexes", arrayListA0t6);
                bundleA0G.putSerializable("ig_user_id_to_access_token", mapA0w);
                c46178Lso = (C46178Lso) this.A00;
                C28051Cd c28051Cd7 = C46178Lso.A0W;
                if (c46178Lso.A02 != null) {
                    AbstractC44812L6r.A0a(c46178Lso.A07, c46178Lso).A0I(EnumC46611MHt.A2o, "ig_sso_");
                    c46178Lso.A02.A05(bundleA0G, "ig_sso_user_info_fetch", 0);
                    return;
                } else {
                    c46178Lso.A0K.set(true);
                    C46178Lso.A04(c46178Lso);
                    return;
                }
            case 20:
                c46178Lso2 = (C46178Lso) this.A00;
                C0M4 c0m45 = (C0M4) this.A01;
                C28051Cd c28051Cd8 = C46178Lso.A0W;
                if (obj == null || c46178Lso2.getContext() == null || !AnonymousClass001.A1U(c0m45.get())) {
                    AbstractC44812L6r.A0a(c46178Lso2.A07, c46178Lso2).A0R(false);
                    c46178Lso2.A0J.set(true);
                    C46178Lso.A04(c46178Lso2);
                    return;
                } else {
                    listenableFutureA01 = AbstractC47460MiU.A00(c46178Lso2.getContext(), "msgr_android_access_library_caa_aymh_fetch_fb_active_access_token", "account_manager", C1F0.A00(new Object[]{EnumC1081956b.A03}), C1F0.A00(new Object[]{EnumC1082056c.A02}));
                    c4lwA00 = A00(obj, c46178Lso2, 17);
                    c0m4 = c46178Lso2.A0H;
                    C1E6.A0C(c0m4, c4lwA00, listenableFutureA01);
                    return;
                }
            case 21:
                List list8 = (List) obj;
                NNZ nnz = (NNZ) this.A00;
                if (list8 == null) {
                    OZR.A00(nnz);
                    return;
                }
                Activity activity = nnz.A00;
                Preconditions.checkNotNull(activity);
                activity.runOnUiThread(new OBM(this, list8));
                return;
            case 22:
                DeviceOwnerData deviceOwnerData = (DeviceOwnerData) obj;
                try {
                    HashMap mapA0w2 = AnonymousClass001.A0w();
                    if (deviceOwnerData != null) {
                        synchronized (deviceOwnerData) {
                            z = !deviceOwnerData.A02.isEmpty();
                        }
                        if (z) {
                            ArrayList arrayListA0t7 = AnonymousClass001.A0t();
                            for (int i11 = 0; i11 < deviceOwnerData.A00().size() && i11 < 10; i11++) {
                                arrayListA0t7.add(deviceOwnerData.A00().get(i11));
                            }
                            if (arrayListA0t7.isEmpty()) {
                                C48639NDr.A00((C48639NDr) this.A00).A02(C0RG.A05);
                            }
                            mapA0w2.put("email", arrayListA0t7);
                            C48639NDr c48639NDr = (C48639NDr) this.A00;
                            String strA0T2 = ((C47P) c48639NDr.A03.get()).A0T(mapA0w2);
                            if (strA0T2 != null) {
                                C48250Mxy c48250Mxy = c48639NDr.A07;
                                C46193Lt3 c46193Lt3 = c48250Mxy.A00;
                                C28051Cd c28051Cd9 = C46193Lt3.A0x;
                                c46193Lt3.A0B = strA0T2;
                                C1E6.A0C(c46193Lt3.A0V, new C49921O4g(strA0T2, c48250Mxy, 1), ((C44965LEo) c46193Lt3.A0i.get()).A00("account_search"));
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                } catch (AbstractC79203mA e3) {
                    C18960nH.A0H("AutoIdentificationHelper", "jsonEncode search assisted data failed", e3);
                    return;
                }
            case 23:
                PhotoQualityQueryResult photoQualityQueryResult = (PhotoQualityQueryResult) obj;
                if (photoQualityQueryResult != null) {
                    N10 n10 = (N10) this.A01;
                    ThreadKey threadKey = (ThreadKey) this.A00;
                    int i12 = photoQualityQueryResult.resolution;
                    int i13 = photoQualityQueryResult.thumbnailResolution;
                    InterfaceC50553OYf interfaceC50553OYf = n10.A08;
                    long jCurrentTimeMillis = System.currentTimeMillis() + 604800000;
                    String strA0z = threadKey.A0z();
                    C24750yX.A0C(strA0z);
                    PhotoQualityCacheItem photoQualityCacheItem = new PhotoQualityCacheItem();
                    photoQualityCacheItem.resolution = i12;
                    photoQualityCacheItem.thumbnailResolution = i13;
                    photoQualityCacheItem.expirationTimeMs = jCurrentTimeMillis;
                    photoQualityCacheItem.threadKey = strA0z;
                    photoQualityCacheItem.A00 = new PhotoQuality(i13);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    interfaceC50553OYf.Cju(threadKey, photoQualityCacheItem);
                    Collection collectionValues = interfaceC50553OYf.AA9().values();
                    C24750yX.A0G(collectionValues, 0);
                    try {
                        strA0T = C37991kY.A00().A0T(collectionValues);
                        C24750yX.A0C(strA0T);
                    } catch (Exception e4) {
                        C18960nH.A0Q("PhotoQualityCacheItem", e4, "Unable to serialize PhotoQualityCacheItem collection");
                        strA0T = "";
                    }
                    C48c c48cA0A = C273418w.A0A(n10.A04);
                    c48cA0A.CkF(AbstractC47607MlC.A01, strA0T);
                    c48cA0A.commit();
                    return;
                }
                return;
            case 24:
                C48693NKv c48693NKv = (C48693NKv) this.A01;
                FbUserSession fbUserSession = (FbUserSession) this.A00;
                synchronized (c48693NKv) {
                    C48693NKv.A01(c48693NKv, C0RG.A00, null);
                    c48693NKv.A02 = null;
                    c48693NKv.A03 = null;
                    c48693NKv.A01 = 4000L;
                    c48693NKv.A00 = 0;
                    C48693NKv.A00(fbUserSession, c48693NKv);
                }
                return;
            case 25:
                AbstractC1519679d abstractC1519679d3 = (AbstractC1519679d) obj;
                if (abstractC1519679d3 == null || (obj3 = abstractC1519679d3.A03) == null || (ht4A0J = C18N.A0J((HT4) obj3, C58462jc.class, -1601206267, -1450555993)) == null || (llZ = (LlZ) ht4A0J.A0L(-1938042241, LlZ.class, 1351252570)) == null) {
                    ((InterfaceC50511OWd) this.A01).CPz(null);
                    return;
                } else {
                    C48145Mue.A00(llZ, (InterfaceC50511OWd) this.A01, (C48145Mue) this.A00);
                    return;
                }
            case 26:
                AbstractC1519679d abstractC1519679d4 = (AbstractC1519679d) obj;
                if (abstractC1519679d4 == null || (obj4 = abstractC1519679d4.A03) == null) {
                    c47790MoJ = (C47790MoJ) this.A01;
                } else {
                    HT4 ht42 = (HT4) obj4;
                    if (ht42.A0L(-889630600, C45647Lhh.class, -1119833849) != null) {
                        HT4 ht4A0J5 = C18N.A0J(ht42, C45647Lhh.class, -889630600, -1119833849);
                        if (ht4A0J5.A0L(-860066186, C45646Lhg.class, -1849164437) == null) {
                            DialogC45229LaH dialogC45229LaH = ((C47790MoJ) this.A01).A00;
                            dialogC45229LaH.A09 = true;
                            DialogC45229LaH.A00(dialogC45229LaH);
                            return;
                        } else {
                            AbstractC44811L6q.A10(C18N.A0J(ht4A0J5, C45646Lhg.class, -860066186, -1849164437), C45649Lhj.class, -1071186542, 1297917731);
                            c47790MoJ = (C47790MoJ) this.A01;
                            AbstractC165647oU.A0K(C18N.A0J(ht4A0J5, C45646Lhg.class, -860066186, -1849164437), C45649Lhj.class, -1071186542, 1297917731).A0t(-481040315);
                        }
                    }
                }
                DialogC45229LaH dialogC45229LaH2 = c47790MoJ.A00;
                DialogC37024HhJ dialogC37024HhJ = dialogC45229LaH2.A03;
                if (dialogC37024HhJ != null) {
                    dialogC37024HhJ.show();
                }
                dialogC45229LaH2.A00.removeCallbacksAndMessages(null);
                dialogC45229LaH2.dismiss();
                return;
            case 27:
                AbstractC1519679d abstractC1519679d5 = (AbstractC1519679d) obj;
                if (abstractC1519679d5 == null || (obj5 = abstractC1519679d5.A03) == null || (ht4A0J2 = C18N.A0J((HT4) obj5, C58462jc.class, -574550122, -1774784284)) == null || ht4A0J2.getBooleanValue(1729103199) || (ht4A0J3 = C18N.A0J(ht4A0J2, C58462jc.class, 1032470220, 1949246428)) == null || (llZ2 = (LlZ) ht4A0J3.A0L(-1938042241, LlZ.class, -1357463626)) == null) {
                    ((InterfaceC50511OWd) this.A01).CPz(null);
                    return;
                } else if (!"RETRIES_EXCEEDED".equals(llZ2.A0w())) {
                    ((InterfaceC50511OWd) this.A01).CPy(llZ2, C0RG.A00);
                    return;
                } else {
                    ((C48145Mue) this.A00).A03 = true;
                    ((InterfaceC50511OWd) this.A01).CPy(null, C0RG.A01);
                    return;
                }
            case 28:
                AbstractC1519679d abstractC1519679d6 = (AbstractC1519679d) obj;
                if (abstractC1519679d6 == null || (obj6 = abstractC1519679d6.A03) == null) {
                    ((C48145Mue) this.A00).A04 = false;
                    n0v = (N0V) this.A01;
                    num2 = C0RG.A0C;
                } else {
                    C45876Llg c45876Llg = (C45876Llg) obj6;
                    if (c45876Llg.A0w() != null && c45876Llg.A0w().A0L(-1557562320, C45650Lhk.class, -815916642) != null) {
                        TreeJNI treeJNIA0H = AbstractC165607oQ.A0H(C18N.A0J(c45876Llg.A0w(), C45650Lhk.class, -1557562320, -815916642), C45652Lhm.class, -205779324, -971286613);
                        boolean booleanValue = treeJNIA0H.getBooleanValue(840861988);
                        C48145Mue c48145Mue = (C48145Mue) this.A00;
                        if (booleanValue) {
                            c48145Mue.A04 = true;
                            ((N0V) this.A01).A01.DDQ();
                            C48658NEx.A00().A01(MG2.FINAL_NOTICE_STEP);
                            return;
                        } else {
                            c48145Mue.A04 = false;
                            if (treeJNIA0H.getIntValue(-876405488) > 0) {
                                ((N0V) this.A01).A00((C45650Lhk) c45876Llg.A0w().A0L(-1557562320, C45650Lhk.class, -815916642), C0RG.A00);
                                return;
                            } else {
                                c48145Mue.A03 = true;
                                n0v = (N0V) this.A01;
                                num2 = C0RG.A01;
                            }
                        }
                    }
                }
                n0v.A00(null, num2);
                return;
            case 29:
                C46349Lxf.A01((FbUserSession) this.A01, (C46349Lxf) this.A00);
                return;
            case 30:
                ImmutableList immutableList = (ImmutableList) obj;
                C46350Lxg c46350Lxg = (C46350Lxg) this.A00;
                MPE mpe = ((C47954Mr5) c46350Lxg.A0O.get()).A00.A00;
                FbUserSession fbUserSession2 = (FbUserSession) this.A01;
                QuickPerformanceLogger quickPerformanceLogger = mpe.A00;
                if (quickPerformanceLogger != null) {
                    quickPerformanceLogger.markerAnnotate(319422465, AbstractC10760Rg.A0k("was_", "fetch_payment_methods", "_successful"), true);
                    quickPerformanceLogger.markerPoint(319422465, AbstractC10760Rg.A0Z("fetch_payment_methods", "_end"));
                }
                C46350Lxg.A04(fbUserSession2, c46350Lxg, immutableList);
                return;
            case 31:
                C46350Lxg.A05((C58462jc) obj, (C46350Lxg) this.A00);
                return;
            case 32:
                AbstractC1519679d abstractC1519679d7 = (AbstractC1519679d) obj;
                if (abstractC1519679d7 == null || (obj8 = abstractC1519679d7.A03) == null) {
                    return;
                }
                C45877Llh c45877Llh = (C45877Llh) obj8;
                if (c45877Llh.A0w() == null || AbstractC44811L6q.A0L(c45877Llh) == null || AbstractC44812L6r.A0k(c45877Llh) == null) {
                    return;
                }
                ((C180158da) C1C7.A04((AnonymousClass473) this.A01, 66536)).A00 = AbstractC44812L6r.A0k(c45877Llh);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                AbstractC1519679d abstractC1519679d8 = (AbstractC1519679d) obj;
                Either either = (Either) this.A01;
                C58462jc c58462jc = null;
                if (abstractC1519679d8 == null || (ht4 = (HT4) abstractC1519679d8.A03) == null || (ht4A0J4 = C18N.A0J(ht4, C45708Lio.class, -373090435, -1086537393)) == null) {
                    strA0t = null;
                } else {
                    if (either.A02) {
                        cls = C45707Lin.class;
                        i2 = 823433808;
                        i3 = 1922430589;
                    } else {
                        cls = C45706Lim.class;
                        i2 = 406532309;
                        i3 = -841687265;
                    }
                    HT4 ht4A0J6 = C18N.A0J(ht4A0J4, cls, i3, i2);
                    if (ht4A0J6 != null && (ht4A0K = AbstractC165647oU.A0K(ht4A0J6, C45705Lil.class, -242819004, 100888518)) != null) {
                        HT4 ht4A0J7 = C18N.A0J(ht4A0K, C45704Lik.class, 336560847, 411180486);
                        strA0t = ht4A0K.A0t(2080417808);
                        if (ht4A0J7 != null) {
                            c58462jc = (C58462jc) AbstractC165607oQ.A0H(ht4A0J7, C58462jc.class, -650232105, -988564847);
                        }
                    }
                }
                if (c58462jc == null) {
                    str2 = "ConsentPromptGraphQLModel";
                    str3 = "Failed to retrieve action from GraphQL";
                } else {
                    if (strA0t != null) {
                        C48317MzB c48317MzB = (C48317MzB) this.A00;
                        N3N n3n = c48317MzB.A01;
                        n3n.A0D = strA0t;
                        NDE nde = n3n.A0A;
                        AbstractC46711MMr abstractC46711MMr = n3n.A09;
                        Lock lock = NDE.A03;
                        lock.lock();
                        try {
                            nde.A00.put(strA0t, abstractC46711MMr);
                            lock.unlock();
                            String str7 = n3n.A0D;
                            if (str7 != null) {
                                lock.lock();
                                nde.A01.put(str7, null);
                            }
                            FbUserSession fbUserSession3 = c48317MzB.A00;
                            n3n.A05 = c58462jc;
                            if (n3n.A00.isShowing()) {
                                N3N.A00(fbUserSession3, n3n);
                            }
                            n3n.A02();
                            return;
                        } finally {
                            lock.unlock();
                        }
                    }
                    str2 = "ConsentPromptGraphQLModel";
                    str3 = "Failed to retrieve experienceId from GraphQL";
                }
                C18960nH.A0E(str2, str3);
                ((C48317MzB) this.A00).A00(null);
                return;
            case 34:
                ((LD1) this.A00).A03((GraphQLResult) obj);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                AbstractC38141kx abstractC38141kx = (AbstractC38141kx) obj;
                Uri uriA0F = AbstractC93734aB.A0F(C0FA.A0I(abstractC38141kx, "image_uri"));
                String strA0q = abstractC38141kx != null ? AbstractC93744aC.A0q(abstractC38141kx, "media_asset_id", null) : null;
                LT8 lt8 = (LT8) this.A01;
                C273418w.A0G(lt8.A0y);
                if (NPR.A04()) {
                    String strA0k = AbstractC93744aC.A0k(AbstractC93744aC.A05(lt8), 2132031296);
                    if (lt8.A0M != null) {
                        FbUserSession fbUserSession4 = lt8.A02;
                        if (fbUserSession4 == null) {
                            throw AnonymousClass001.A0O();
                        }
                        LT8.A0A(lt8, ((C36571hz) C1C7.A02(null, fbUserSession4, 67147)).A0F(uriA0F, AnonymousClass001.A0t()), strA0k);
                    }
                }
                if (strA0q != null && lt8.getContext() != null) {
                    C273418w.A0G(lt8.A0y);
                    if (NPR.A01()) {
                        lt8.A1b("media_asset", strA0q, "NT GS Share Dialog", ImmutableMap.m424of((Object) "data", (Object) AbstractC10760Rg.A0a("{'id':", strA0q, '}')), null);
                    } else {
                        AbstractC44811L6q.A1M(lt8);
                        try {
                            FbUserSession fbUserSessionA0B = AbstractC44813L6s.A0B(lt8);
                            C46938MXc c46938MXc = lt8.A0J;
                            if (c46938MXc == null) {
                                C24750yX.A0O("ntViewQueryHelper");
                                throw C0RU.createAndThrow();
                            }
                            JSONObject jSONObjectA00 = c46938MXc.A00("media_asset", strA0q, null);
                            jSONObjectA00.put("data", AbstractC10760Rg.A0a("{'id':", strA0q, '}'));
                            C40294J8p c40294J8p = lt8.A0N;
                            if (c40294J8p != null) {
                                c40294J8p.A01(fbUserSessionA0B, lt8.A0I, new NzF(lt8, 5), LT8.A01(lt8), "media_asset", jSONObjectA00.toString(), strA0q);
                            }
                        } catch (JSONException e5) {
                            AbstractC44811L6q.A1N(lt8);
                            NP2 np2 = lt8.A08;
                            if (np2 != null) {
                                NP2.A04(np2, "Error rendering NT GS Share Dialog", e5);
                            }
                        }
                    }
                }
                ((InterfaceC50472OUj) this.A00).BwM();
                return;
            case 36:
                OperationResult operationResult = (OperationResult) obj;
                StickerStoreFragment stickerStoreFragment = (StickerStoreFragment) this.A00;
                EnumC46563MFq enumC46563MFq = stickerStoreFragment.A08;
                EnumC46563MFq enumC46563MFq2 = (EnumC46563MFq) this.A01;
                if (enumC46563MFq == enumC46563MFq2) {
                    AnonymousClass066.A00(operationResult);
                    ImmutableList immutableListBuild = (ImmutableList) ((FetchStickerPacksResult) operationResult.A09()).A01.get();
                    if (enumC46563MFq2 == EnumC46563MFq.FEATURED || enumC46563MFq2 == EnumC46563MFq.AVAILABLE) {
                        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                        ImmutableList.Builder builderA0x2 = AbstractC93734aB.A0x();
                        C4GG it3 = immutableListBuild.iterator();
                        while (it3.hasNext()) {
                            StickerPack stickerPack = (StickerPack) it3.next();
                            if (enumC46563MFq2 == EnumC46563MFq.AVAILABLE || stickerPack.A0G) {
                                if (AbstractC44813L6s.A1N(stickerPack, stickerStoreFragment)) {
                                    builderA0x.add((Object) stickerPack);
                                } else {
                                    builderA0x2.add((Object) stickerPack);
                                }
                            }
                        }
                        ECG.A1P(builderA0x2, builderA0x);
                        immutableListBuild = builderA0x.build();
                    }
                    C02M.A05("StickerStoreFragment loadListViewContent", -860692268);
                    try {
                        stickerStoreFragment.A0B.A0E(2132033477);
                        stickerStoreFragment.A0B.A0G(false);
                        StickerStoreFragment.A07(stickerStoreFragment, immutableListBuild, false);
                        C48c c48cA0V = C18P.A0V(stickerStoreFragment.A0Q);
                        c48cA0V.CkB(AbstractC106674zi.A07, AbstractC93734aB.A07(C18P.A0D(stickerStoreFragment.A0O)));
                        c48cA0V.Ck8(AbstractC106674zi.A0K, 0);
                        c48cA0V.commit();
                        InterfaceC50571OZg interfaceC50571OZg = stickerStoreFragment.A0C;
                        interfaceC50571OZg.D2D(new C46462M2u(stickerStoreFragment, immutableListBuild));
                        if (stickerStoreFragment.A08 == EnumC46563MFq.OWNED) {
                            interfaceC50571OZg.Cwm(Arrays.asList(stickerStoreFragment.A0E));
                        } else {
                            interfaceC50571OZg.Cwm(Arrays.asList(new TitleBarButtonSpec[0]));
                        }
                        C02M.A00(-961883689);
                        stickerStoreFragment.A07 = enumC46563MFq2;
                        return;
                    } catch (Throwable th) {
                        C02M.A00(1296577207);
                        throw th;
                    }
                }
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                BTP btp = (BTP) obj;
                C24750yX.A0G(btp, 0);
                ((O15) this.A01).A04 = btp;
                abstractC62992t9 = (AbstractC62992t9) this.A00;
                c27201CqW = new C27201CqW((ImmutableList) btp.A01, null);
                abstractC62992t9.set(c27201CqW);
                return;
            default:
                return;
        }
    }

    public L9u(Object obj, Object obj2, int i) {
        this.f2670$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }
}
