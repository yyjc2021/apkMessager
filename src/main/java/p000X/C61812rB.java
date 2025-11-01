package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.distribgw.client.ConnectivityManagerOptions;
import com.facebook.distribgw.client.DGWClientConfig;
import com.facebook.distribgw.client.DGWConnectSchedulerConfig;
import com.facebook.distribgw.client.DGWPersonalizationConfig;
import com.facebook.distribgw.client.DGWPersonalizationProperty;
import com.facebook.distribgw.client.DGWPersonalizationThreshold;
import com.facebook.distribgw.client.DGWStreamGroupRetryableLayerConfig;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.inboxsubtabs.plugins.subtabs.itemviewbinder.InboxSubtabsItemViewBinderImplementation;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadConnectivityData;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.neue.plugins.nullstate.inboxtabemptyview.MessengerInboxTabEmptyViewImplementation;
import com.facebook.messaging.storagemanagement.upsells.plugins.upsellbanner.impl.StorageManagementUpsellBanner;
import com.facebook.messaging.threadlist.plugins.core.threadsnippet.lastmessage.LastMessageSnippetImpl;
import com.facebook.messaging.wellbeing.unknowncontact.messagerequests.plugins.threadlist.threadmetadata.ThreadMetadataImplementation;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.proxygen.LigerSamplePolicy;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;
import com.facebook.xapp.messaging.threadview.surface.key.SurfaceKey;
import com.facebook.xapp.messaging.visibility.dialog.events.OnDialogNoLongerShowing;
import com.facebook.xapp.messaging.visibility.dialog.events.OnDialogShowing;
import com.mapbox.mapboxsdk.BuildConfig;
import com.mapbox.mapboxsdk.C0424R;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* renamed from: X.2rB */
/* loaded from: classes2.dex */
public final class C61812rB extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f113$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C61812rB(Object obj, int i) {
        super(0);
        this.f113$t = i;
        this.A00 = obj;
    }

    public static Object A00(ConnectivityManagerOptions connectivityManagerOptions, DGWPersonalizationConfig dGWPersonalizationConfig, C1VZ c1vz, InterfaceC88924Cq interfaceC88924Cq) {
        int iA00 = C1Vd.A00(AbstractC31691Vz.A00, interfaceC88924Cq, 100);
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC88924Cq;
        long jAxJ = mobileConfigUnsafeContext.AxJ(36604103594744900L, 1800000L);
        String strBGD = mobileConfigUnsafeContext.BGD(36885578571384443L);
        C24750yX.A0C(strBGD);
        boolean zAc4 = mobileConfigUnsafeContext.Ac4(2342156592630603150L);
        DGWStreamGroupRetryableLayerConfig dGWStreamGroupRetryableLayerConfig = new DGWStreamGroupRetryableLayerConfig(mobileConfigUnsafeContext.Ac4(2342165637831937213L), C18N.A03(mobileConfigUnsafeContext, 36604103595138117L), C18N.A03(mobileConfigUnsafeContext, 36604103596776519L), C18N.A03(mobileConfigUnsafeContext, 36604103597169736L), new DGWConnectSchedulerConfig(2, 200, 100, 100, 500, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE, MapboxConstants.ANIMATION_DURATION, 40000, true, C18N.A03(mobileConfigUnsafeContext, 36604103597694025L)), mobileConfigUnsafeContext.Ac4(36322628620209349L), mobileConfigUnsafeContext.Ac4(36322628621061323L), mobileConfigUnsafeContext.Ac4(36322628621323471L), mobileConfigUnsafeContext.Ac4(36322628618177724L));
        String strA01 = C30851Pw.A01(c1vz.A01.get());
        C273418w.A0D(c1vz.A03);
        C1WB c1wb = new InterfaceC881048o() { // from class: X.1WB
            public C1WB() {
            }

            @Override // p000X.InterfaceC881048o
            public /* bridge */ /* synthetic */ Boolean AWF() {
                return Boolean.valueOf(((MobileConfigUnsafeContext) ((InterfaceC88924Cq) c1vz.A04.A00.get())).Ac4(36313583418285461L));
            }
        };
        C1WG c1wg = new InterfaceC881048o() { // from class: X.1WG
            public C1WG() {
            }

            @Override // p000X.InterfaceC881048o
            public /* bridge */ /* synthetic */ Boolean AWF() {
                return Boolean.valueOf(((MobileConfigUnsafeContext) ((InterfaceC88924Cq) c1vz.A04.A00.get())).Ac4(36322628620668104L));
            }
        };
        C1WK c1wk = new InterfaceC881048o() { // from class: X.1WK
            public C1WK() {
            }

            @Override // p000X.InterfaceC881048o
            public /* bridge */ /* synthetic */ Boolean AWF() {
                return C18P.A0b((InterfaceC88924Cq) C273418w.A0D(c1vz.A04), 2342165637832264895L);
            }
        };
        long jAxI = mobileConfigUnsafeContext.AxI(36595058395253366L);
        long jAxI2 = mobileConfigUnsafeContext.AxI(36595058395318903L);
        long jAxI3 = mobileConfigUnsafeContext.AxI(36604103595203654L);
        boolean zAc42 = mobileConfigUnsafeContext.Ac4(2342165637832789186L);
        boolean zAc43 = mobileConfigUnsafeContext.Ac4(2342165637832920259L);
        boolean zAc44 = mobileConfigUnsafeContext.Ac4(2342165637832068286L);
        boolean zAc45 = mobileConfigUnsafeContext.Ac4(36324874884503509L);
        long jAxI4 = mobileConfigUnsafeContext.AxI(36606349861265325L);
        long jAxI5 = mobileConfigUnsafeContext.AxI(36606349861330862L);
        boolean zAc46 = mobileConfigUnsafeContext.Ac4(2342160183222284377L);
        boolean zAc47 = mobileConfigUnsafeContext.Ac4(36317174008459352L);
        boolean zAc48 = mobileConfigUnsafeContext.Ac4(2342160183224119393L);
        long jAxI6 = mobileConfigUnsafeContext.AxI(36598648987193973L);
        boolean zAc49 = mobileConfigUnsafeContext.Ac4(36322628618898625L);
        boolean zAc410 = mobileConfigUnsafeContext.Ac4(2342167068054672525L);
        boolean zAc411 = mobileConfigUnsafeContext.Ac4(36322628619553988L);
        boolean zAc412 = mobileConfigUnsafeContext.Ac4(2342165637834099910L);
        boolean zAc413 = mobileConfigUnsafeContext.Ac4(36324058841437327L);
        boolean zAc414 = mobileConfigUnsafeContext.Ac4(36317174011474019L);
        boolean zAc415 = mobileConfigUnsafeContext.Ac4(36322628620733641L);
        long jAxI7 = mobileConfigUnsafeContext.AxI(36598648985555569L);
        long jAxI8 = mobileConfigUnsafeContext.AxI(36604103598087242L);
        long jAxI9 = mobileConfigUnsafeContext.AxI(36598648986145394L);
        boolean zAc416 = mobileConfigUnsafeContext.Ac4(36317174008983643L);
        long jAxI10 = mobileConfigUnsafeContext.AxI(36598648987980406L);
        boolean zAc417 = mobileConfigUnsafeContext.Ac4(36317174009966687L);
        long jAxI11 = mobileConfigUnsafeContext.AxI(36598648986735220L);
        boolean zAc418 = mobileConfigUnsafeContext.Ac4(36317174009835614L);
        String strBGD2 = mobileConfigUnsafeContext.BGD(36880123963573244L);
        boolean zAc419 = mobileConfigUnsafeContext.Ac4(2342160183224840290L);
        boolean zAc420 = mobileConfigUnsafeContext.Ac4(2342160183225233508L);
        boolean zAc421 = mobileConfigUnsafeContext.Ac4(2342160183225299045L);
        boolean zAc422 = mobileConfigUnsafeContext.Ac4(2342160183225364582L);
        long jAxI12 = mobileConfigUnsafeContext.AxI(36598648988439159L);
        boolean zAc423 = mobileConfigUnsafeContext.Ac4(36322628621126860L);
        boolean zAc424 = mobileConfigUnsafeContext.Ac4(36322628621192397L);
        boolean zAc425 = mobileConfigUnsafeContext.Ac4(36322628621257934L);
        boolean zAc426 = mobileConfigUnsafeContext.Ac4(2342160183225954408L);
        boolean zAc427 = mobileConfigUnsafeContext.Ac4(36317174012325993L);
        boolean zAc428 = mobileConfigUnsafeContext.Ac4(36317174012391530L);
        boolean zAc429 = mobileConfigUnsafeContext.Ac4(36324058842027155L);
        boolean zAc430 = mobileConfigUnsafeContext.Ac4(36324058842289301L);
        long jAxI13 = mobileConfigUnsafeContext.AxI(36598648989225592L);
        boolean zAc431 = mobileConfigUnsafeContext.Ac4(36324058842420375L);
        boolean zAc432 = mobileConfigUnsafeContext.Ac4(36324058842354838L);
        String strA012 = mobileConfigUnsafeContext.Ac4(2342165637834230983L) ? c1vz.A00.A01() : "";
        String strA04 = ((C30841Pv) C273418w.A0D(c1vz.A02)).A04(C1QL.A2a);
        return new DGWClientConfig(iA00, strA01, strA04 != null ? strA04 : "", "android", connectivityManagerOptions, false, "256002347743983", BuildConfig.VERSION_NAME, jAxJ, strBGD, zAc4, c1wb, c1wg, c1wk, null, jAxI, jAxI2, jAxI3, zAc42, dGWPersonalizationConfig, dGWStreamGroupRetryableLayerConfig, true, zAc43, zAc44, zAc45, jAxI4, jAxI5, zAc46, zAc47, zAc48, jAxI6, zAc49, zAc410, zAc411, zAc415, null, zAc412, strA012, zAc413, zAc414, 0, 0, false, true, zAc423, zAc424, zAc425, false, true, jAxI7, jAxI9, zAc416, jAxI10, zAc417, jAxI11, zAc418, strBGD2, zAc419, zAc420, zAc421, zAc422, jAxI12, false, false, false, zAc426, jAxI8, zAc427, zAc428, zAc429, zAc430, false, jAxI13, zAc431, zAc432);
    }

    public static Object A01(ConnectivityManagerOptions connectivityManagerOptions, DGWPersonalizationConfig dGWPersonalizationConfig, C1VZ c1vz, InterfaceC88924Cq interfaceC88924Cq, int i, int i2, int i3, int i4) {
        dGWPersonalizationConfig.sgConnectTimeoutInSeconds = new DGWPersonalizationProperty(Math.max(3, i4 / 2), i4, i4 * 2, i4);
        dGWPersonalizationConfig.sgPingTimeoutInSeconds = new DGWPersonalizationProperty(Math.max(3, i2 / 2), i2, i2 * 2, i2);
        DGWPersonalizationProperty dGWPersonalizationProperty = new DGWPersonalizationProperty(Math.max(3, i / 2), i, i * 2, i);
        dGWPersonalizationConfig.tunnelConnectTimeoutInSeconds = dGWPersonalizationProperty;
        dGWPersonalizationConfig.tunnelConnectAckTimeoutInSeconds = new DGWPersonalizationProperty(Math.max(dGWPersonalizationProperty.HIGH + 1, i3 / 2), Math.max(dGWPersonalizationProperty.MID + 1, i3), Math.max(dGWPersonalizationProperty.LOW + 1, i3 * 2), Math.max(dGWPersonalizationProperty.DEFAULT + 1, i3));
        dGWPersonalizationConfig.trackSgDataLatency = true;
        return A00(connectivityManagerOptions, dGWPersonalizationConfig, c1vz, interfaceC88924Cq);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        InterfaceC88924Cq interfaceC88924CqA08;
        long j;
        switch (this.f113$t) {
            case 0:
                InboxSubtabsItemViewBinderImplementation inboxSubtabsItemViewBinderImplementation = (InboxSubtabsItemViewBinderImplementation) this.A00;
                Context context = inboxSubtabsItemViewBinderImplementation.A0E.A0C;
                C24750yX.A0C(context);
                C1Dq c1Dq = new C1Dq((C4DX) ((C49Y) C28231Dh.A01(context, 65619)));
                c1Dq.A05(new C28352DVv(inboxSubtabsItemViewBinderImplementation, 3), "navigate_to_inbox_tab");
                c1Dq.A05(new C28352DVv(inboxSubtabsItemViewBinderImplementation, 4), "inbox_filter_updated");
                c1Dq.A05(new C28352DVv(inboxSubtabsItemViewBinderImplementation, 5), "com.facebook.common.appstate.AppStateManager.USER_ENTERED_APP");
                return c1Dq.A02();
            case 1:
                return new ExecutorC63692uV(this.A00, 1);
            case 2:
                HandlerThread handlerThreadA02 = ((C1BC) ((C1CN) this.A00).A00.A00.get()).A02("MsysThreadListAdapter", -8);
                handlerThreadA02.start();
                return new Handler(handlerThreadA02.getLooper());
            case 3:
                return new ExecutorC63692uV(this.A00, 2);
            case 4:
                return AnonymousClass001.A0A(((C1BC) C273418w.A0D(((C1CN) this.A00).A00)).A02("MsysThreadViewAdapter", -8));
            case 5:
                return ((C1ZH) ((C2W7) this.A00).A08.A00.get()).A00("notification_instance");
            case 6:
                C34251de c34251de = (C34251de) this.A00;
                ThreadKey threadKeyA01 = C34251de.A01(c34251de);
                SurfaceKey surfaceKey = c34251de.surfaceKey;
                if (surfaceKey != null) {
                    return new MailboxThreadSourceKey(threadKeyA01, surfaceKey);
                }
                C24750yX.A0O("surfaceKey");
                throw C0RU.createAndThrow();
            case 7:
                final InterfaceC875945w interfaceC875945w = (InterfaceC875945w) ((C34251de) this.A00).eventPublisher$delegate.getValue();
                return new AbstractC12040Wu(interfaceC875945w) { // from class: X.6mJ
                    public final InterfaceC875945w A00;

                    {
                        C24750yX.A0G(interfaceC875945w, 1);
                        this.A00 = interfaceC875945w;
                    }

                    @Override // p000X.AbstractC12040Wu
                    public void A02(Context context2, Fragment fragment, C0X0 c0x0) {
                        if (fragment instanceof C09Z) {
                            this.A00.Cjl(new OnDialogShowing(new C08O(fragment.getClass())));
                        }
                    }

                    @Override // p000X.AbstractC12040Wu
                    public void A0A(Fragment fragment, C0X0 c0x0) {
                        if (fragment instanceof C09Z) {
                            this.A00.Cjl(new OnDialogNoLongerShowing(new C08O(fragment.getClass())));
                        }
                    }
                };
            case 8:
                final C34251de c34251de2 = (C34251de) this.A00;
                Context contextRequireContext = c34251de2.requireContext();
                ThreadKey threadKeyA012 = C34251de.A01(c34251de2);
                MailboxThreadSourceKey mailboxThreadSourceKey = (MailboxThreadSourceKey) c34251de2.dataKey$delegate.getValue();
                FbUserSession fbUserSession = c34251de2.fbUserSession;
                if (fbUserSession == null) {
                    C24750yX.A0O("fbUserSession");
                    throw C0RU.createAndThrow();
                }
                EnumC28021Bz enumC28021Bz = c34251de2.threadViewSource;
                HeterogeneousMap heterogeneousMap = c34251de2.threadInitParamsMetadata;
                InterfaceC21955AdE interfaceC21955AdE = new InterfaceC21955AdE() { // from class: X.6mK
                    @Override // p000X.InterfaceC21955AdE
                    public void Clz() {
                        C144316oc c144316oc = c34251de2.threadViewCreator;
                        if (c144316oc == null) {
                            C24750yX.A0O("threadViewCreator");
                            throw C0RU.createAndThrow();
                        }
                        c144316oc.Clz();
                    }
                };
                InterfaceC875145m interfaceC875145m = c34251de2.contentViewManager;
                if (interfaceC875145m == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                Bundle bundle = c34251de2.mArguments;
                if (bundle == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                C143636nW c143636nW = c34251de2.mailboxBroadcastSeenStateHandler;
                if (c143636nW != null) {
                    return AbstractC26458Cds.A00(contextRequireContext, bundle, c34251de2, c34251de2, fbUserSession, interfaceC875145m, threadKeyA012, interfaceC21955AdE, c34251de2, new C26953CmH(c34251de2), c34251de2, c34251de2.screenshotNotifier, enumC28021Bz, c34251de2, heterogeneousMap, c34251de2.recyclerLayoutFreezer, mailboxThreadSourceKey, c143636nW, c34251de2);
                }
                throw new IllegalStateException("Required value was null.");
            case 9:
                return new C25Q(((C34011dC) this.A00).A07);
            case 10:
                C41301rJ c41301rJ = (C41301rJ) this.A00;
                if (!((C41121qz) c41301rJ.A00.A00.get()).A00()) {
                    C273418w.A0G(c41301rJ.A01);
                    if (!C34831en.A00()) {
                        return null;
                    }
                }
                return AbstractC272018e.A05(67439);
            case 11:
                return C16320gt.A01(((C41141r1) this.A00).A00);
            case 12:
                return ((C19p) C272118f.A01(66011)).A05((Fragment) this.A00);
            case 13:
                return AbstractC29061Hl.A06((AnonymousClass473) ((C33891cx) this.A00).A0i.getValue(), 67961);
            case 14:
                MessengerInboxTabEmptyViewImplementation messengerInboxTabEmptyViewImplementation = (MessengerInboxTabEmptyViewImplementation) this.A00;
                return ((C34771eh) messengerInboxTabEmptyViewImplementation.A04.A00.get()).A05(messengerInboxTabEmptyViewImplementation.A00);
            case 15:
                C470825f c470825f = (C470825f) this.A00;
                Context context2 = c470825f.A00;
                return ((C61612qq) C273318u.A05(context2, 16934)).A02(context2, c470825f.A01, null);
            case 16:
                interfaceC88924CqA08 = C1CO.A08();
                j = 36321254229034403L;
                break;
            case 17:
                return Integer.valueOf((int) ((MobileConfigUnsafeContext) C1CO.A03()).AxI(72624267728324181L));
            case 18:
                return Boolean.valueOf(!C18N.A1X(C1CO.A03(), 72342792751752337L));
            case 19:
                return Integer.valueOf((int) ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36602729205668244L));
            case 20:
                interfaceC88924CqA08 = C1CO.A08();
                j = 36321254229493157L;
                break;
            case 21:
                interfaceC88924CqA08 = C1CO.A08();
                j = 36321254229427620L;
                break;
            case 22:
                interfaceC88924CqA08 = C1CO.A08();
                j = 36321254229558694L;
                break;
            case 23:
                interfaceC88924CqA08 = C1CO.A03();
                j = 72340211477123562L;
                break;
            case 24:
                MailboxFeature mailboxFeature = MailboxFeature.$redex_init_class;
                return new C101744p0((C4GJ) ((AnonymousClass251) this.A00).A02.A00.get());
            case 25:
                return C16320gt.A01(((C40141p4) this.A00).A00);
            case 26:
                AbstractC272018e.A05(69264);
                C2WE c2we = (C2WE) this.A00;
                return new C197209Qt(c2we.A05, c2we.A04);
            case 27:
                C1q9 c1q9 = (C1q9) this.A00;
                Function0 function0 = c1q9.A02;
                if (function0 != null) {
                    function0.invoke();
                }
                c1q9.A00 = null;
                ((C40561pr) c1q9.A03.A00.get()).A02(c1q9.A04);
                return C0Es.A00;
            case 28:
                return new C3Go((StorageManagementUpsellBanner) this.A00);
            case 29:
                AbstractC272018e.A05(68190);
                StorageManagementUpsellBanner storageManagementUpsellBanner = (StorageManagementUpsellBanner) this.A00;
                return new C23I(storageManagementUpsellBanner.A02, storageManagementUpsellBanner.A00);
            case 30:
                C2AT.A03((C2AT) this.A00);
                return Integer.valueOf((int) ((MobileConfigUnsafeContext) C1CO.A03()).AxI(72621239778214364L));
            case 31:
                MailboxFeature mailboxFeature2 = MailboxFeature.$redex_init_class;
                return new C2R2((C4GJ) ((C2AT) this.A00).A0D.A00.get());
            case 32:
                return AbstractC29061Hl.A06((AnonymousClass473) this.A00, 16787);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return AbstractC29061Hl.A06(((LastMessageSnippetImpl) this.A00).A01, 16671);
            case 34:
                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36320081700995072L)) {
                    return new C34631eO(500L);
                }
                return null;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return new C2ZT((Context) this.A00, EnumC45771zl.SIZE_16, null);
            case 36:
                C51352Oz c51352Oz = (C51352Oz) this.A00;
                if (c51352Oz.A04 == EnumC35341fo.A06) {
                    return C273318u.A05(c51352Oz.A00, 147722);
                }
                return null;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                C51352Oz c51352Oz2 = (C51352Oz) this.A00;
                if (c51352Oz2.A04 == EnumC35341fo.A0A) {
                    return C273318u.A05(c51352Oz2.A00, 67744);
                }
                return null;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                C2T3 c2t3 = (C2T3) this.A00;
                return new C2UK(c2t3.A00, c2t3.A01, c2t3.A02);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                C2T3 c2t32 = (C2T3) this.A00;
                return new C2T6(c2t32.A00, c2t32.A01, c2t32.A02);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                C2T3 c2t33 = (C2T3) this.A00;
                return new C52352Ts(c2t33.A00, c2t33.A01, c2t33.A02);
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                C56802ga c56802ga = (C56802ga) this.A00;
                List list = c56802ga.A00;
                if (list != null) {
                    return new C56812gb(list, null);
                }
                List list2 = c56802ga.A01;
                if (list2 != null) {
                    return new C56812gb(null, list2);
                }
                throw AnonymousClass001.A0O();
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return ((C48272Au) ((C2Aq) this.A00).A03.A00.get()).A00("720070872537015");
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                AbstractC272018e.A05(68343);
                C461921i c461921i = (C461921i) this.A00;
                List list3 = C461921i.A09;
                return new C2Aq(c461921i.A02, c461921i.A01);
            case 44:
                AbstractC272018e.A05(68547);
                C461921i c461921i2 = (C461921i) this.A00;
                List list4 = C461921i.A09;
                return new C182778iv(c461921i2.A02);
            case 45:
                return new AnonymousClass499(((ThreadMetadataImplementation) this.A00).A00) { // from class: X.2V4
                    public final FbUserSession A00;
                    public final AnonymousClass289 A01 = C2V5.A01;

                    public C2V4(FbUserSession fbUserSession2) {
                        this.A00 = fbUserSession2;
                    }

                    @Override // p000X.AnonymousClass499
                    public AnonymousClass289 Auy() {
                        return this.A01;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:46:0x0045  */
                    @Override // p000X.AnonymousClass499
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public /* bridge */ /* synthetic */ C4BY B07(ThreadSummary threadSummary) throws Resources.NotFoundException {
                        Resources resources;
                        int i;
                        C24750yX.A0G(threadSummary, 0);
                        if (!threadSummary.A0i.A1D()) {
                            C52962Xw c52962Xw = (C52962Xw) AbstractC272018e.A05(67551);
                            String string = "";
                            if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72341521441102837L)) {
                                if (threadSummary.A2R) {
                                    string = ((Resources) C273418w.A0D(c52962Xw.A00)).getString(2132020719);
                                    C24750yX.A0C(string);
                                }
                                if (!AbstractC18130li.A0Q(string)) {
                                    return new C2V5(string);
                                }
                            } else {
                                ThreadConnectivityData threadConnectivityData = threadSummary.A0u;
                                String str = threadSummary.A1h;
                                if (str != null) {
                                    string = str;
                                } else {
                                    c52962Xw.A01.A00.get();
                                    if (C2P5.A0G(threadSummary) && threadConnectivityData != null) {
                                        String strA01 = threadConnectivityData.A01();
                                        if (!C24750yX.areEqual(strA01, "NONE")) {
                                            int iHashCode = strA01.hashCode();
                                            if (iHashCode != -2117415362) {
                                                if (iHashCode == 888861655 && strA01.equals("BASED_ON_SETTINGS")) {
                                                    resources = (Resources) C273418w.A0D(c52962Xw.A00);
                                                    i = 2132020718;
                                                    string = resources.getString(i);
                                                    C24750yX.A0C(string);
                                                }
                                            } else if (strA01.equals("INBOX_MESSAGE_REQUEST")) {
                                                resources = (Resources) C273418w.A0D(c52962Xw.A00);
                                                i = 2132020719;
                                                string = resources.getString(i);
                                                C24750yX.A0C(string);
                                            }
                                        }
                                    }
                                }
                                if (!AbstractC18130li.A0Q(string)) {
                                }
                            }
                        }
                        return null;
                    }
                };
            case 46:
                C1VZ c1vz = (C1VZ) this.A00;
                InterfaceC90164Io interfaceC90164Io = (InterfaceC90164Io) c1vz.A04.A00.get();
                MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164Io;
                ConnectivityManagerOptions connectivityManagerOptions = new ConnectivityManagerOptions(false, mobileConfigUnsafeContext.AxI(36604112184876121L), new DGWPersonalizationProperty((int) mobileConfigUnsafeContext.AxI(36604112184286288L), (int) mobileConfigUnsafeContext.AxI(36604112184548436L), (int) mobileConfigUnsafeContext.AxI(36604112184417362L), (int) mobileConfigUnsafeContext.AxJ(36604112184155214L, 60000L)), new DGWPersonalizationProperty((int) mobileConfigUnsafeContext.AxI(36604112184351825L), (int) mobileConfigUnsafeContext.AxI(36604112184613973L), (int) mobileConfigUnsafeContext.AxI(36604112184482899L), (int) mobileConfigUnsafeContext.AxJ(36604112184220751L, LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT)), new DGWPersonalizationThreshold((int) mobileConfigUnsafeContext.AxI(36595058397940348L), (int) mobileConfigUnsafeContext.AxI(36595058398726782L)), true, mobileConfigUnsafeContext.Ac4(2342156592630406541L), mobileConfigUnsafeContext.Ac4(36322637207194854L), C1Vd.A00(C1Vc.A00, interfaceC90164Io, 0), true, mobileConfigUnsafeContext.Ac4(2342156592631389587L), mobileConfigUnsafeContext.AxI(36595058394532468L), mobileConfigUnsafeContext.AxI(36595058394598005L), mobileConfigUnsafeContext.Ac4(36313583418023316L), false, false, mobileConfigUnsafeContext.Ac4(36322637208374506L), (int) mobileConfigUnsafeContext.AxI(36604112185138268L), mobileConfigUnsafeContext.Ac4(36322637208571116L), mobileConfigUnsafeContext.Ac4(36322637208702189L), mobileConfigUnsafeContext.Ac4(36322637208767726L), false, mobileConfigUnsafeContext.Ac4(36313583423135132L));
                boolean zAc4 = mobileConfigUnsafeContext.Ac4(36322628618112187L);
                DGWPersonalizationConfig dGWPersonalizationConfig = new DGWPersonalizationConfig(new DGWPersonalizationThreshold((int) mobileConfigUnsafeContext.AxI(36604103594089531L), (int) mobileConfigUnsafeContext.AxI(36604103594482753L)), new DGWPersonalizationProperty((int) mobileConfigUnsafeContext.AxI(36604103594155068L), (int) mobileConfigUnsafeContext.AxI(36604103594548290L), (int) mobileConfigUnsafeContext.AxI(36604103594351679L), (int) mobileConfigUnsafeContext.AxJ(36604103593958457L, 10L)), new DGWPersonalizationProperty((int) mobileConfigUnsafeContext.AxI(36604103594023994L), (int) mobileConfigUnsafeContext.AxI(36604103594417216L), (int) mobileConfigUnsafeContext.AxI(36604103594220605L), (int) mobileConfigUnsafeContext.AxJ(36604103593892920L, 30L)), zAc4, false);
                return zAc4 ? A01(connectivityManagerOptions, dGWPersonalizationConfig, c1vz, interfaceC90164Io, (int) mobileConfigUnsafeContext.AxI(36605533818330820L), (int) mobileConfigUnsafeContext.AxI(36595058395318903L), (int) mobileConfigUnsafeContext.AxI(36605533818396357L), (int) mobileConfigUnsafeContext.AxI(36604103596776519L)) : A00(connectivityManagerOptions, dGWPersonalizationConfig, c1vz, interfaceC90164Io);
            case 47:
                return Boolean.valueOf(C1KL.A00((C1KL) this.A00, 8));
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return Boolean.valueOf(C1KL.A00((C1KL) this.A00, 4));
            default:
                InterfaceC76563fY interfaceC76563fY = ((C58042ip) this.A00).A0C;
                if (interfaceC76563fY != null) {
                    interfaceC76563fY.onNetworkAvailable();
                }
                return C0Es.A00;
        }
        return Boolean.valueOf(((MobileConfigUnsafeContext) interfaceC88924CqA08).Ac4(j));
    }
}
