package p000X;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.graphservice.interfaces.PaginableList;
import com.facebook.messaging.communitymessaging.block.plugins.core.graphqlthreadmemberdata.CommunityBlockThreadMemberGraphQLDataSource;
import com.facebook.messaging.communitymessaging.block.plugins.core.groupmemberdata.CommunityGroupMemberDataProviderImplementation;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.wearable.callengine.RsysBridge;
import com.facebook.messaging.wearable.plugins.hera.impl.HeraMessengerPluginImplementation;
import com.facebook.messaging.wellbeing.enforcementfairness.plugins.hintcard.featurelimits.ReadOnlyFeatureLimitHintCardImplementation;
import com.facebook.messaging.wellbeing.enforcementfairness.plugins.takedown.message.mustachetext.MessageTakeDownMustacheTextImplementation;
import com.facebook.messaging.wellbeing.enforcementfairness.plugins.takedown.thread.groupthread.GroupThreadLimitWarningDialogImplementation;
import com.facebook.messaging.wellbeing.safetyecosystem.broadcastchannels.plugins.informtreatment.informtreatmentmustachetext.InformTreatmentMustacheTextImplementation;
import com.facebook.messaging.wellbeing.selfremediation.block.user.BlockUserFragment;
import com.facebook.orca.R;
import com.facebook.wearable.common.comms.hera.host.applinks.AppLinksTransportProvider;
import com.facebook.wearable.common.comms.hera.host.intf.IHeraHost;
import com.facebook.wearable.common.comms.hera.shared.engine.IHeraHostCallEngine;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImpl;
import com.facebook.wearable.mediastream.model.SUPToggleState;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.wearable.comms.calling.hera.engine.camera.FeatureCameraApi;
import com.meta.wearable.warp.core.api.transport.acdc.Transport;
import com.meta.wearable.warp.core.intf.transport.ITransport;
import com.meta.wearable.warp.core.utils.logging.WarpLog;
import java.util.BitSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function0;

/* renamed from: X.EKm */
/* loaded from: classes7.dex */
public final class C30379EKm extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f1678$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C30379EKm(Object obj, int i) {
        super(0);
        this.f1678$t = i;
        this.A00 = obj;
    }

    public static C03b A00(Object obj, int i) {
        return AnonymousClass016.A01(new C30379EKm(obj, i));
    }

    /* JADX WARN: Removed duplicated region for block: B:312:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:433:0x0454  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() {
        boolean z;
        Object parcelable;
        String str;
        BTG btg;
        Object serializable;
        String strA00;
        int i;
        HeraHostSharedImpl heraHostSharedImpl;
        ThreadKey threadKey;
        InterfaceC875145m interfaceC875145mA00;
        String strA002;
        ThreadKey threadKey2;
        switch (this.f1678$t) {
            case 0:
            case 1:
                parcelable = ((HeraMessengerPluginImplementation) this.A00).A08;
                if (parcelable == null) {
                    str = "linkMux";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                return parcelable;
            case 2:
                return ((RsysBridge) this.A00).A0E;
            case 3:
                return ((RsysBridge) this.A00).A0H;
            case 4:
                return ((HeraMessengerPluginImplementation) this.A00).A0M;
            case 5:
                return this.A00;
            case 6:
            case 9:
            default:
                return ((HeraMessengerPluginImplementation) this.A00).A0O;
            case 7:
            case 8:
                parcelable = ((HeraMessengerPluginImplementation) this.A00).A06;
                if (parcelable == null) {
                    str = "rtcMux";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                return parcelable;
            case 10:
                try {
                    z = !C061504w.A00(((HeraMessengerPluginImplementation) this.A00).A0G);
                } catch (C0OR unused) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 11:
                WarpLog.Companion.m486w("Hera.MsgrPluginImpl", "BT permissions newly granted", (Throwable) null);
                HeraMessengerPluginImplementation heraMessengerPluginImplementation = (HeraMessengerPluginImplementation) this.A00;
                AppLinksTransportProvider appLinksTransportProvider = heraMessengerPluginImplementation.A03;
                if (appLinksTransportProvider != null) {
                    appLinksTransportProvider.onBluetoothPermissionsChanged();
                }
                Transport transport = heraMessengerPluginImplementation.A09;
                if (transport != null && transport.A0B.get()) {
                    AbstractC42681u7.A02(null, null, new C43328KdV(transport, null, 28), transport.A0G, 3);
                }
                return C0Es.A00;
            case 12:
                HeraMessengerPluginImplementation heraMessengerPluginImplementation2 = (HeraMessengerPluginImplementation) this.A00;
                IHeraHost iHeraHost = heraMessengerPluginImplementation2.A05;
                if (!(iHeraHost instanceof HeraHostSharedImpl) || (heraHostSharedImpl = (HeraHostSharedImpl) iHeraHost) == null) {
                    WarpLog.Companion.m486w("Hera.MsgrPluginImpl", "Engine is null when trying to toggle camera", (Throwable) null);
                } else {
                    IHeraHostCallEngine engine = heraHostSharedImpl.getEngine();
                    String currentCallId = engine.getCurrentCallId();
                    if (currentCallId != null) {
                        FeatureCameraApi cameraApi = engine.getCameraApi();
                        if (cameraApi == null) {
                            throw AnonymousClass001.A0O();
                        }
                        cameraApi.toggleCamera(currentCallId, ConstantsKt.DEVICE_ID_HOST, false);
                        heraMessengerPluginImplementation2.A0O.handleUserActionEventMessage(currentCallId, "GLASSES_CAMERA_TOGGLED_FROM_PHONE", null);
                    }
                }
                return C0Es.A00;
            case 13:
                return new RCZ((HeraMessengerPluginImplementation) this.A00);
            case 14:
                List list = ((HeraMessengerPluginImplementation) this.A00).A0C;
                if (list == null) {
                    str = "onDemandTransports";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((ITransport) it.next()).stop();
                }
                return C0Es.A00;
            case 15:
                WarpLog.Companion.m483i("Hera.MsgrPluginImpl", "Lazily initializing toggleButton");
                HeraMessengerPluginImplementation heraMessengerPluginImplementation3 = (HeraMessengerPluginImplementation) this.A00;
                return new C51240OoF(heraMessengerPluginImplementation3.A0H, heraMessengerPluginImplementation3.A0c);
            case 16:
                return new KQ4(((HeraMessengerPluginImplementation) this.A00).A0G, new IFD(C18O.A0k(C4e7.A00(), 36883899240023518L), C18O.A0k(C4e7.A00(), 36883899240089055L), C18O.A0k(C4e7.A00(), 36883899240482274L), C18O.A0k(C4e7.A00(), 36883899241465317L), C18O.A0k(C4e7.A00(), 36883899239499229L), C18O.A0k(C4e7.A00(), 36883899240744419L), C18O.A0k(C4e7.A00(), 36883899240809956L)));
            case 17:
                WarpLog.Companion.m478d(AbstractC50862Ofx.A00(13), "NUX bottom sheet dismissed");
                C51240OoF c51240OoF = (C51240OoF) this.A00;
                AbstractC51233Onv abstractC51233Onv = c51240OoF.A02;
                if ((abstractC51233Onv instanceof PbZ) || (abstractC51233Onv instanceof Pbb)) {
                    c51240OoF.A07(abstractC51233Onv.A00);
                }
                return C0Es.A00;
            case 18:
                SUPToggleState sUPToggleState = ((C51240OoF) this.A00).A00;
                if (sUPToggleState instanceof P7G) {
                    btg = ((P7G) sUPToggleState).A00;
                } else {
                    if (!(sUPToggleState instanceof P7F)) {
                        return null;
                    }
                    btg = ((P7F) sUPToggleState).A00;
                }
                return btg.A00;
            case 19:
                SUPToggleState sUPToggleState2 = ((C51240OoF) this.A00).A00;
                if (sUPToggleState2 instanceof P7G) {
                    z = true;
                    if (!((P7G) sUPToggleState2).A01) {
                        z = false;
                    }
                }
                return Boolean.valueOf(z);
            case 20:
                C51240OoF c51240OoF2 = (C51240OoF) this.A00;
                boolean z2 = true;
                C51240OoF.A00(c51240OoF2);
                SUPToggleState sUPToggleState3 = c51240OoF2.A00;
                if (sUPToggleState3 instanceof P7G) {
                    P7G p7g = (P7G) sUPToggleState3;
                    if (p7g.A01) {
                        BTG btg2 = p7g.A00;
                        if (((AbstractC52479Po3) btg2.A00).A01 == C0RG.A0C && !btg2.A02) {
                            C51240OoF.A04(c51240OoF2, z2);
                        } else if (!p7g.A00.A02) {
                            z2 = false;
                            C51240OoF.A04(c51240OoF2, z2);
                        }
                    }
                }
                return C0Es.A00;
            case 21:
                C51240OoF c51240OoF3 = (C51240OoF) this.A00;
                c51240OoF3.A08.A01(c51240OoF3.A00);
                return C0Es.A00;
            case 22:
                AbstractC22352AkD.A1Q(this.A00);
                return C0Es.A00;
            case 23:
                return C1CO.A03();
            case 24:
                AbstractC272018e.A05(68547);
                ReadOnlyFeatureLimitHintCardImplementation readOnlyFeatureLimitHintCardImplementation = (ReadOnlyFeatureLimitHintCardImplementation) this.A00;
                List list2 = ReadOnlyFeatureLimitHintCardImplementation.A0D;
                return new C182778iv(readOnlyFeatureLimitHintCardImplementation.A01);
            case 25:
                AbstractC272018e.A05(148055);
                return new G1I(((MessageTakeDownMustacheTextImplementation) this.A00).A01);
            case 26:
                MessageTakeDownMustacheTextImplementation messageTakeDownMustacheTextImplementation = (MessageTakeDownMustacheTextImplementation) this.A00;
                Context context = messageTakeDownMustacheTextImplementation.A00;
                C181488gO c181488gO = messageTakeDownMustacheTextImplementation.A02;
                ThreadSummary threadSummary = c181488gO.A05;
                String strA0g = (threadSummary == null || (threadKey = threadSummary.A0i) == null) ? null : C18O.A0g(threadKey);
                if (strA0g == null) {
                    strA0g = "";
                }
                String str2 = c181488gO.A03.A1f;
                String str3 = str2 != null ? str2 : "";
                HXU.A00(context);
                Map mapA0y = AbstractC93754aD.A0y("thread_id", strA0g, C18N.A17("message_id", str3));
                LinkedHashMap linkedHashMapA10 = C18N.A10();
                linkedHashMapA10.putAll(mapA0y);
                BitSet bitSetA1D = AbstractC93734aB.A1D(0);
                long jA0B = C18N.A0B((C4A5) ((G1I) messageTakeDownMustacheTextImplementation.A03.getValue()).A01.getValue(), 72624813188974297L);
                if (bitSetA1D.nextClearBit(0) < 0) {
                    throw AbstractC165607oQ.A0z();
                }
                LinkedHashMap linkedHashMapA102 = C18N.A10();
                Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
                while (itA10.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                    AbstractC165637oT.A1R(entryA13.getKey(), linkedHashMapA102, entryA13, AbstractC34577Gbo.A00);
                }
                new C48944Ndo(true, "com.bloks.www.mwb.messaging.message.taken_down.screen_query", null, C05A.A0A(linkedHashMapA10), linkedHashMapA102, 719983200, jA0B, true).A01(context, new C44971LEw(null, true, null, null, 50), AbstractC40364JBh.A00(context, null, true));
                return C0Es.A00;
            case 27:
                AbstractC272018e.A05(100612);
                GroupThreadLimitWarningDialogImplementation groupThreadLimitWarningDialogImplementation = (GroupThreadLimitWarningDialogImplementation) this.A00;
                return GGA.A00(groupThreadLimitWarningDialogImplementation.A01, groupThreadLimitWarningDialogImplementation.A04.A0i, groupThreadLimitWarningDialogImplementation.A00);
            case 28:
                interfaceC875145mA00 = AbstractC44921yC.A00(((Fragment) this.A00).mView);
                if (interfaceC875145mA00.Baj()) {
                    strA002 = B3m.__redex_internal_original_name;
                    interfaceC875145mA00.Coh(strA002);
                }
                return C0Es.A00;
            case 29:
                return AbstractC22352AkD.A07((Fragment) this.A00, R.id._name_removed__res_0x7f0b137f);
            case 30:
                interfaceC875145mA00 = AbstractC22356AkH.A0J((Fragment) this.A00);
                if (interfaceC875145mA00.Baj()) {
                    strA002 = AbstractC22351AkC.A00(724);
                    interfaceC875145mA00.Coh(strA002);
                }
                return C0Es.A00;
            case 31:
                A5Y a5y = (A5Y) C272118f.A01(68361);
                InformTreatmentMustacheTextImplementation informTreatmentMustacheTextImplementation = (InformTreatmentMustacheTextImplementation) this.A00;
                FbUserSession fbUserSession = informTreatmentMustacheTextImplementation.A02;
                C181488gO c181488gO2 = informTreatmentMustacheTextImplementation.A04;
                a5y.A03(fbUserSession, c181488gO2);
                C44827L7j c44827L7jA06 = AbstractC76803hP.A06();
                N3I n3iA0D = AbstractC165607oQ.A0D("com.bloks.www.mwb.community_messaging.attachment_hidden_bottom_sheet");
                ThreadSummary threadSummary2 = c181488gO2.A05;
                n3iA0D.A02("thread_id", (threadSummary2 == null || (threadKey2 = threadSummary2.A0i) == null) ? null : C18O.A0g(threadKey2));
                n3iA0D.A02("message_id", c181488gO2.A03.A1f);
                C44827L7j.A02(informTreatmentMustacheTextImplementation.A00, informTreatmentMustacheTextImplementation.A01, null, c44827L7jA06, n3iA0D.A00(), 45, 48);
                return C0Es.A00;
            case 32:
                C34404GPt c34404GPt = ((C32851FdL) this.A00).A00.A00;
                AtomicInteger atomicIntegerA15 = C18N.A15();
                C1YE c1ye = c34404GPt.A06;
                String strA003 = AbstractC36434HSp.A00(115);
                c1ye.A05("messaging.wellbeing.selfremediation.block.blockmemberlistdata.BlockGroupMembersDataProviderInterfaceSpec", strA003);
                try {
                    try {
                        try {
                            if (C34404GPt.A00(c34404GPt)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.communitymessaging.block.core.graphqlthreadmemberdata.CommunityBlockThreadMemberGraphQLDataSource", strA003);
                                CommunityBlockThreadMemberGraphQLDataSource communityBlockThreadMemberGraphQLDataSource = c34404GPt.A03;
                                PaginableList paginableList = communityBlockThreadMemberGraphQLDataSource.A02;
                                if (paginableList != null) {
                                    JDE.A00(communityBlockThreadMemberGraphQLDataSource.A00, C1CL.A02(communityBlockThreadMemberGraphQLDataSource.A01), paginableList, HJJ.A00, HKO.A00, 20);
                                }
                            } else {
                                if (!C34404GPt.A01(c34404GPt)) {
                                    if (C34404GPt.A02(c34404GPt)) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.wellbeing.selfremediation.block.core.groupmemberdata.ThreadSummaryGroupMemberDataProviderImplementation", strA003);
                                    }
                                    return C0Es.A00;
                                }
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.communitymessaging.block.core.groupmemberdata.CommunityGroupMemberDataProviderImplementation", strA003);
                                CommunityGroupMemberDataProviderImplementation communityGroupMemberDataProviderImplementation = c34404GPt.A04;
                                if (communityGroupMemberDataProviderImplementation.A0B) {
                                    C23116AxS c23116AxS = ((CVF) C273418w.A0D(communityGroupMemberDataProviderImplementation.A02)).A05;
                                    if (c23116AxS == null) {
                                        C24750yX.A0O("memberListResource");
                                        throw C0RU.createAndThrow();
                                    }
                                    c23116AxS.A02();
                                }
                            }
                            return C0Es.A00;
                        } catch (Exception e) {
                            throw e;
                        }
                    } finally {
                        C18P.A18(c1ye);
                    }
                } finally {
                    c1ye.A00();
                }
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                C32231F6k c32231F6k = (C32231F6k) this.A00;
                C273418w.A0G(c32231F6k.A08);
                return new C34447GSv(c32231F6k.A01, c32231F6k.A00);
            case 34:
                C32233F6m c32233F6m = (C32233F6m) this.A00;
                C273418w.A0G(c32233F6m.A08);
                return new C34447GSv(c32233F6m.A01, c32233F6m.A00);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                GDP gdp = (GDP) C272118f.A01(100600);
                BlockUserFragment blockUserFragment = (BlockUserFragment) this.A00;
                if (blockUserFragment.A00 == null) {
                    str = "fbUserSession";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                gdp.A00();
                blockUserFragment.A10();
                return C0Es.A00;
            case 36:
                GTD gtd = (GTD) this.A00;
                C273418w.A0G(gtd.A0H);
                return new C34447GSv(gtd.A02, gtd.A00);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                Bundle bundle = ((Fragment) this.A00).mArguments;
                if (bundle != null) {
                    return bundle.getParcelable("participant");
                }
                return null;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                Bundle bundle2 = ((Fragment) this.A00).mArguments;
                if (bundle2 != null) {
                    return bundle2.getString("from");
                }
                return null;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                Bundle bundle3 = ((Fragment) this.A00).mArguments;
                serializable = bundle3 != null ? bundle3.getSerializable("srx_entry_point") : null;
                strA00 = "null cannot be cast to non-null type com.facebook.messaging.wellbeing.selfremediation.analytics.SRXEntryPoint";
                C24750yX.A0K(serializable, strA00);
                return serializable;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                Bundle bundle4 = ((Fragment) this.A00).mArguments;
                serializable = bundle4 != null ? bundle4.getSerializable("srx_source") : null;
                strA00 = "null cannot be cast to non-null type com.facebook.messaging.wellbeing.selfremediation.analytics.SRXSource";
                C24750yX.A0K(serializable, strA00);
                return serializable;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                Bundle bundle5 = ((Fragment) this.A00).mArguments;
                if (bundle5 == null || (parcelable = bundle5.getParcelable("thread_key")) == null) {
                    throw C18N.A0j();
                }
                return parcelable;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                i = 82145;
                return AbstractC165617oR.A0l((Fragment) this.A00, i);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
            case 45:
                i = 66203;
                return AbstractC165617oR.A0l((Fragment) this.A00, i);
            case 44:
                return AbstractC22356AkH.A0J((Fragment) this.A00);
            case 46:
                return AbstractC22356AkH.A0J((Fragment) this.A00);
            case 47:
                serializable = ((Fragment) this.A00).requireContext().getSystemService("input_method");
                strA00 = AbstractC22351AkC.A00(3);
                C24750yX.A0K(serializable, strA00);
                return serializable;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                i = 82147;
                return AbstractC165617oR.A0l((Fragment) this.A00, i);
            case 49:
                i = 99557;
                return AbstractC165617oR.A0l((Fragment) this.A00, i);
        }
    }
}
