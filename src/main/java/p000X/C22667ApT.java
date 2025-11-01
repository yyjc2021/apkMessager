package p000X;

import android.animation.Animator;
import android.animation.TimeAnimator;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.pinnedmessages.plugins.production.contextmenu.PinMessageV2ContextMenuItemPluginImplementation;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapAudienceList;
import com.facebook.messaging.rtc.incall.impl.active.lobby.views.LobbyRootView;
import com.facebook.messaging.rtc.links.p066ui.dialog.RoomDialogFragment;
import com.facebook.messaging.rtc.rsys.sdk.OrcaRsysSdk;
import com.facebook.messaging.search.constants.ClientDataSourceIdentifier;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.oxygen.preloads.integration.install.layout.OpenAppConfig;
import com.facebook.oxygen.sdk.app.installapi.contract.common.ErrorType;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.note.music.musicpicker.model.MusicData;
import com.facebook.presence.note.music.player.NotesMusicGrootComponent$Companion;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.callmanager.gen.CallApi;
import com.facebook.rsys.clienttransportmonitor.gen.ClientTransportMonitorProxy;
import com.facebook.rsys.devicestats.gen.BatteryStatsReader;
import com.facebook.rsys.devicestats.gen.DeviceStatsApi;
import com.facebook.rtc.localmediashare.p106ui.LmsNuxBottomSheetFragment;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Timer;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.ApT */
/* loaded from: classes6.dex */
public final class C22667ApT extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f995$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22667ApT(int i, Object obj, Object obj2, Object obj3) {
        super(1);
        this.f995$t = i;
        this.A01 = obj;
        this.A02 = obj2;
        this.A00 = obj3;
    }

    private final void A00() {
        C24543BhU c24543BhU = (C24543BhU) this.A02;
        EnumC25967CLn enumC25967CLn = (EnumC25967CLn) this.A00;
        C5X c5x = c24543BhU.A02;
        C24750yX.A0G(enumC25967CLn, 0);
        BW0 bw0A00 = C5X.A00(c5x);
        List list = bw0A00.A02;
        boolean z = bw0A00.A03;
        String str = bw0A00.A01;
        C24750yX.A0G(list, 1);
        BW0 bw0 = new BW0();
        bw0.A00 = enumC25967CLn;
        bw0.A02 = list;
        bw0.A03 = z;
        bw0.A01 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c5x.A0a(bw0);
        C118295hQ c118295hQ = (C118295hQ) C273418w.A0D(c5x.A02);
        FbUserSession fbUserSession = c5x.A00;
        String str2 = enumC25967CLn.loggingName;
        if (((C27492Cw2) AbstractC93754aD.A0m(c118295hQ.A00, fbUserSession, 114962)).A00("cowatch_ig_media_tab_displayed")) {
            C118295hQ.A01(fbUserSession, c118295hQ, "cowatch_ig_media_tab_displayed", str2, "ig_media_picker", null);
        }
    }

    private final void A01(C4b5 c4b5) {
        C24750yX.A0G(c4b5, 0);
        AnonymousClass834 anonymousClass834 = (AnonymousClass834) this.A01;
        if (anonymousClass834 != null) {
            C479229a c479229a = (C479229a) this.A02;
            C2JG c2jg = (C2JG) this.A00;
            if (anonymousClass834.A07) {
                InterfaceC22008Ae5 interfaceC22008Ae5 = anonymousClass834.A04;
                C41681s6 c41681s6 = c479229a.A06;
                View viewA00 = c4b5.A00();
                C24750yX.A0G(c2jg, 1);
                C21252AEh c21252AEh = new C21252AEh();
                c21252AEh.A00 = c2jg;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                interfaceC22008Ae5.Bus(viewA00, c41681s6, c21252AEh, anonymousClass834);
            }
        }
    }

    private final void A02(C4b5 c4b5) {
        C24750yX.A0G(c4b5, 0);
        AnonymousClass834 anonymousClass834 = (AnonymousClass834) this.A01;
        if (anonymousClass834 != null) {
            C479229a c479229a = (C479229a) this.A02;
            C2JG c2jg = (C2JG) this.A00;
            if (anonymousClass834.A07) {
                InterfaceC22008Ae5 interfaceC22008Ae5 = anonymousClass834.A04;
                C41681s6 c41681s6 = c479229a.A06;
                View viewA00 = c4b5.A00();
                C24750yX.A0G(c2jg, 1);
                C21253AEi c21253AEi = new C21253AEi();
                c21253AEi.A00 = c2jg;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                interfaceC22008Ae5.Bus(viewA00, c41681s6, c21253AEi, anonymousClass834);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v95, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r3v56, types: [X.53g] */
    /* JADX WARN: Type inference failed for: r3v64, types: [com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapAudienceList] */
    /* JADX WARN: Type inference failed for: r3v65, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v66, types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws PackageManager.NameNotFoundException {
        CHM chm;
        PackageManager packageManager;
        Function1 function1;
        Object obj2;
        boolean zCDN;
        C2JG c2jg;
        Function1 c22819AsD;
        Context context;
        PackageInfo packageInfo;
        switch (this.f995$t) {
            case 0:
                C48707NLu.A02(AbstractC22359AkK.A09(this.A01), (C48707NLu) AbstractC29061Hl.A06((AnonymousClass473) this.A00, 132479), CLQ.A08, EnumC25889CIj.A02, null, true);
                return C0Es.A00;
            case 1:
            case 5:
                C4b5 c4b5A0F = AbstractC165617oR.A0F(obj);
                AnonymousClass203 anonymousClass203 = (AnonymousClass203) this.A00;
                View viewA00 = c4b5A0F.A00();
                int i = C479128z.A04;
                C25U c25u = (C25U) C272118f.A01(16730);
                c25u.A01 = Integer.valueOf(anonymousClass203.A04.A00);
                anonymousClass203.A05.onClick(viewA00);
                c25u.A01 = null;
                c25u.A00 = null;
                return C0Es.A00;
            case 2:
            case 6:
                AnonymousClass203 anonymousClass2032 = (AnonymousClass203) this.A00;
                int i2 = C479128z.A04;
                zCDN = anonymousClass2032.A05.CDN();
                return Boolean.valueOf(zCDN);
            case 3:
            case 7:
                InterfaceC881248q interfaceC881248q = (InterfaceC881248q) this.A01;
                AnonymousClass203 anonymousClass2033 = (AnonymousClass203) this.A00;
                int i3 = C479128z.A04;
                anonymousClass2033.A06.CeQ(interfaceC881248q.AgU());
                return C0Es.A00;
            case 4:
            case 8:
                AnonymousClass203 anonymousClass2034 = (AnonymousClass203) this.A00;
                int i4 = C479128z.A04;
                anonymousClass2034.A06.CA5();
                return C0Es.A00;
            case 9:
                C4LF c4lf = (C4LF) obj;
                C24750yX.A0G(c4lf, 0);
                Context contextA09 = AbstractC22353AkE.A09((C2H4) this.A02);
                int width = c4lf.getWidth();
                int height = c4lf.getHeight();
                float fA07 = (((HTD) C272118f.A01(67301)).A07() / C18N.A0F(contextA09).getDisplayMetrics().density) - 32.0f;
                float fA05 = (((HTD) C272118f.A01(67301)).A05() / C18N.A0F(contextA09).getDisplayMetrics().density) * 0.6f;
                float f = (width / C18N.A0F(contextA09).getDisplayMetrics().density) / (height / C18N.A0F(contextA09).getDisplayMetrics().density);
                float[] fArr = f > fA07 / fA05 ? new float[]{fA07, fA07 / f} : new float[]{f * fA05, fA05};
                ((C2JG) this.A01).A06(C22597AoG.A00(fArr, 34));
                ((C2JG) this.A00).A06(C22597AoG.A00(fArr, 35));
                return C0Es.A00;
            case 10:
                String strA0v = AbstractC22356AkH.A0v(obj);
                ThreadSummary threadSummary = (ThreadSummary) ((BTQ) this.A00).A01;
                if (threadSummary != null) {
                    Fragment fragment = (Fragment) this.A02;
                    FbUserSession fbUserSession = (FbUserSession) this.A01;
                    Context contextRequireContext = fragment.requireContext();
                    ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(threadSummary);
                    C24750yX.A0G(fbUserSession, 3);
                    GC0.A00(contextRequireContext, fbUserSession, null, threadKeyA0b, ImmutableList.m410of(), 2L, null, "", strA0v, "open_pinned_message_deep_link").A02();
                }
                return C0Es.A00;
            case 11:
                C24750yX.A0G(obj, 0);
                if (obj instanceof F2w) {
                    PinMessageV2ContextMenuItemPluginImplementation pinMessageV2ContextMenuItemPluginImplementation = (PinMessageV2ContextMenuItemPluginImplementation) this.A02;
                    Object obj3 = this.A01;
                    Object obj4 = this.A00;
                    if (obj4 != null) {
                        C23061AwO c23061AwOA04 = ((C93784aG) C273418w.A0D(pinMessageV2ContextMenuItemPluginImplementation.A05)).A04(pinMessageV2ContextMenuItemPluginImplementation.A00);
                        c23061AwOA04.A0M(2132020852);
                        c23061AwOA04.A05(2132020851);
                        DDE.A01(c23061AwOA04, obj4, obj3, 23, 2132020850);
                        c23061AwOA04.A07(DialogInterfaceOnClickListenerC27911DCz.A00);
                        AbstractC22355AkG.A17(c23061AwOA04);
                    }
                } else if (obj instanceof F2v) {
                    ((C133746Pz) C273418w.A0D(((PinMessageV2ContextMenuItemPluginImplementation) this.A02).A0A)).A02(new C152387Av(2132023194));
                }
                return C0Es.A00;
            case 12:
                C169037vG.A0D(((C479229a) this.A01).A06, (C57162hE) this.A00, AbstractC22356AkH.A0v(obj));
                return C0Es.A00;
            case 13:
                C25502Bxe.A06(((C2H4) this.A01).A00, (C57162hE) this.A00);
                return C0Es.A00;
            case 14:
                ((Function2) this.A00).invoke(Float.valueOf(((C23950we) this.A01).element), Float.valueOf(((C23950we) this.A02).element));
                return C0Es.A00;
            case 15:
                List listA0x = AbstractC22355AkG.A0x(obj);
                LinkedHashMap linkedHashMapA0s = AbstractC22352AkD.A0s(AbstractC93764aE.A03(listA0x));
                for (Object obj5 : listA0x) {
                    linkedHashMapA0s.put(((MsgrQuicksnapAudienceList) obj5).A02, obj5);
                }
                List list = (List) ((BTQ) this.A02).A00;
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                for (Object obj6 : list) {
                    if (!linkedHashMapA0s.containsKey(((MsgrQuicksnapAudienceList) obj6).A02)) {
                        arrayListA0t.add(obj6);
                    }
                }
                ArrayList arrayListA0e = AbstractC12100Xa.A0e(AnonymousClass001.A0v(listA0x), arrayListA0t);
                Map map = (Map) this.A01;
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                Iterator it = arrayListA0e.iterator();
                while (it.hasNext()) {
                    ?? r3 = (MsgrQuicksnapAudienceList) it.next();
                    String str = r3.A02;
                    if (!map.containsKey(str) || (r3 = map.get(str)) != 0) {
                        arrayListA0t2.add(r3);
                    }
                }
                Set set = (Set) this.A00;
                ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                for (Object obj7 : arrayListA0t2) {
                    AbstractC22358AkJ.A1W(((MsgrQuicksnapAudienceList) obj7).A02, obj7, arrayListA0t3, set);
                }
                return arrayListA0t3;
            case 16:
                if (C24750yX.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
                    try {
                        ?? r32 = (C1075453g) this.A00;
                        if (AbstractC22352AkD.A0m(r32) == null) {
                            C45441zC c45441zC = (C45441zC) AbstractC22352AkD.A0n(this.A01);
                            TimeAnimator timeAnimator = new TimeAnimator();
                            timeAnimator.setTimeListener(new DBG(c45441zC));
                            r32.A01(timeAnimator);
                        }
                        Animator animator = (Animator) AbstractC22352AkD.A0m(r32);
                        if (animator != null && !animator.isStarted()) {
                            C0ID.A00(animator);
                        }
                    } catch (Exception unused) {
                    }
                } else {
                    AnonymousClass001.A09().post(new RunnableC28822DhL((C1075453g) this.A00, (C2JG) this.A01, (C24414BfP) this.A02));
                }
                return C0Es.A00;
            case 17:
                C9O9 c9o9 = (C9O9) this.A02;
                C181488gO c181488gO = (C181488gO) this.A00;
                InterfaceC30123E9j interfaceC30123E9j = c9o9.A02;
                if (interfaceC30123E9j != null) {
                    interfaceC30123E9j.CPM(c181488gO);
                }
                return C0Es.A00;
            case 18:
                AbstractC1927697e abstractC1927697e = (AbstractC1927697e) obj;
                C24750yX.A0G(abstractC1927697e, 0);
                C78353kW c78353kW = C78343kV.A03;
                ?? A0k = AnonymousClass001.A0k();
                A0k.append("WaitForCallModelResult for ");
                final InterfaceC22301AjO interfaceC22301AjO = (InterfaceC22301AjO) this.A00;
                A0k.append(interfaceC22301AjO);
                A0k.append(".localCallId: ");
                String str2 = abstractC1927697e.A00;
                c78353kW.A05("RsysRtcEngine", AnonymousClass001.A0e(str2, A0k), new Object[0]);
                if (abstractC1927697e instanceof C184838mg) {
                    HTN htn = (HTN) this.A01;
                    final C8RR c8rr = (C8RR) this.A02;
                    CallModel callModelA0i = AbstractC165637oT.A0i(htn);
                    if (callModelA0i != null) {
                        c8rr.A0M.A08(C8R2.A01(callModelA0i), new InterfaceC22123Ag7() { // from class: X.8mh
                            @Override // p000X.InterfaceC22123Ag7
                            public void Bsd() {
                                InterfaceC22301AjO interfaceC22301AjO2 = interfaceC22301AjO;
                                if (interfaceC22301AjO2.BYD()) {
                                    AbstractC78323kT.A00(EnumC78313kS.A0H, null, interfaceC22301AjO2.Awk(), null, null);
                                    return;
                                }
                                interfaceC22301AjO2.ARD(10, "ConnectionServiceNotPermitted");
                                CallApi callApiAdE = interfaceC22301AjO2.AdE();
                                if (callApiAdE != null) {
                                    callApiAdE.removeWhenEnded();
                                }
                            }

                            @Override // p000X.InterfaceC22123Ag7
                            public void ByH() {
                                InterfaceC22301AjO interfaceC22301AjO2 = interfaceC22301AjO;
                                if (interfaceC22301AjO2.BYD()) {
                                    AbstractC78323kT.A00(EnumC78313kS.A0F, null, interfaceC22301AjO2.Awk(), null, null);
                                    c8rr.A0M.A0A(interfaceC22301AjO2.Awk());
                                    return;
                                }
                                C8RR c8rr2 = c8rr;
                                C8RR.A03(c8rr2, interfaceC22301AjO2);
                                C8MU c8mu = new C8MU();
                                c8mu.A02 = interfaceC22301AjO2;
                                C8RR.A05(c8rr2, c8mu);
                                interfaceC22301AjO2.D76();
                            }
                        }, interfaceC22301AjO.Awk(), callModelA0i.inviteRequestedVideo);
                        return C0Es.A00;
                    }
                    interfaceC22301AjO.ARD(10, "Missing CallModel");
                } else {
                    interfaceC22301AjO.ARD(10, AbstractC10760Rg.A0Z("No CallModel. Reason: ", str2));
                }
                CallApi callApiAdE = interfaceC22301AjO.AdE();
                if (callApiAdE != null) {
                    callApiAdE.removeWhenEnded();
                }
                return C0Es.A00;
            case 19:
                zCDN = false;
                int iA01 = AbstractC22359AkK.A01((C112665Pu) obj);
                if (iA01 != 0) {
                    if (iA01 == 1) {
                        c2jg = (C2JG) this.A00;
                        c22819AsD = new C29707Dx0(40, this.A01, this.A02);
                    }
                    return Boolean.valueOf(zCDN);
                }
                c2jg = (C2JG) this.A00;
                c22819AsD = new C22819AsD(this.A01, 3);
                c2jg.A05(c22819AsD);
                return Boolean.valueOf(zCDN);
            case 20:
                A00();
                return C0Es.A00;
            case 21:
                C24913BnS c24913BnS = (C24913BnS) this.A02;
                if (!(!C18P.A0W().Ac7(AbstractC103204s7.A0S, false))) {
                    AbstractC165607oQ.A1O(((C479229a) this.A01).A06);
                    C80113nm c80113nm = c24913BnS.A01;
                    ((InterfaceC22289Aj9) AbstractC29061Hl.A06(c80113nm.A00(), 68165)).DAQ(10);
                    function1 = c80113nm.A00;
                    obj2 = D27.A00;
                    function1.invoke(obj2);
                    return C0Es.A00;
                }
                C2JG c2jg2 = (C2JG) this.A00;
                if (!AbstractC165627oS.A1Y(c2jg2)) {
                    C479229a c479229a = (C479229a) this.A01;
                    FragmentActivity fragmentActivity = (FragmentActivity) AnonymousClass039.A00(c479229a.A06.A0C, FragmentActivity.class);
                    if (fragmentActivity != null) {
                        C0X0 c0x0BH4 = fragmentActivity.BH4();
                        C24750yX.A0C(c0x0BH4);
                        CHG chg = MigBottomSheetDialogFragment.A00;
                        String str3 = c24913BnS.A01.A04;
                        C24750yX.A0G(str3, 0);
                        LmsNuxBottomSheetFragment lmsNuxBottomSheetFragment = new LmsNuxBottomSheetFragment();
                        AbstractC22362AkN.A19(lmsNuxBottomSheetFragment, "local_call_id", str3);
                        c0x0BH4.A1M(new DG8(1, c479229a, c2jg2, c24913BnS), fragmentActivity, "result_key");
                        C0A7 c0a7 = new C0A7(c0x0BH4);
                        c0a7.A0R(lmsNuxBottomSheetFragment, "LmsNuxBottomSheetFragment");
                        c0a7.A07();
                        c2jg2.A01();
                    }
                }
                return C0Es.A00;
            case 22:
                if (AbstractC22359AkK.A1Y(obj)) {
                    C31774Et9 c31774Et9 = (C31774Et9) this.A00;
                    boolean z = c31774Et9.A0C;
                    LobbyRootView lobbyRootView = (LobbyRootView) this.A02;
                    if (z) {
                        C185128nE c185128nE = (C185128nE) C273418w.A0D(lobbyRootView.A0N);
                        C209149wt c209149wt = new C209149wt();
                        c209149wt.A00 = FOS.A0C;
                        c209149wt.A00(EnumC32517FNt.EMPTY_LOBBY);
                        c209149wt.A02 = FOQ.A01;
                        c209149wt.A05 = c31774Et9.BBC();
                        c185128nE.A03(new C209619xx(c209149wt));
                        ((F3D) this.A01).D7E(lobbyRootView.A03, lobbyRootView, c31774Et9);
                    } else {
                        C8JM.A06(LobbyRootView.A01(lobbyRootView), "milestone_join_session_answer");
                        ((F3D) this.A01).Bct();
                    }
                }
                return C0Es.A00;
            case 23:
                C4b5 c4b5A0F2 = AbstractC165617oR.A0F(obj);
                C25091BqK c25091BqK = (C25091BqK) this.A02;
                float f2 = C25091BqK.A09;
                RoomDialogFragment roomDialogFragment = c25091BqK.A07;
                EnumC32453FKv enumC32453FKv = (EnumC32453FKv) this.A00;
                c4b5A0F2.A00();
                roomDialogFragment.A1R(enumC32453FKv);
                return C0Es.A00;
            case 24:
                InterfaceC186928qq interfaceC186928qq = (InterfaceC186928qq) obj;
                C24750yX.A0G(interfaceC186928qq, 0);
                OrcaRsysSdk orcaRsysSdk = (OrcaRsysSdk) this.A02;
                C273418w.A0G(orcaRsysSdk.A07);
                Context contextA00 = FbInjector.A00();
                C8NW c8nw = (C8NW) this.A00;
                C8O2 c8o2 = (C8O2) c8nw.A0D.getValue();
                ClientTransportMonitorProxy clientTransportMonitorProxy = c8nw.getClientTransportMonitorProxy();
                if (clientTransportMonitorProxy == null) {
                    throw AnonymousClass001.A0O();
                }
                Handler handler = orcaRsysSdk.A01;
                C90h c90h = new C90h(contextA00, handler, orcaRsysSdk.A02, c8o2, clientTransportMonitorProxy, interfaceC186928qq);
                orcaRsysSdk.A0M.put(interfaceC186928qq.Awk(), c90h);
                DeviceStatsApi deviceStatsApi = (DeviceStatsApi) InterfaceC186928qq.A00(DeviceStatsApi.CONVERTER, interfaceC186928qq);
                if (deviceStatsApi != null) {
                    BatteryStatsReader batteryStatsReader = (BatteryStatsReader) C273418w.A0D(orcaRsysSdk.A03);
                    C24750yX.A0G(batteryStatsReader, 1);
                    deviceStatsApi.setBatteryStatsReader(batteryStatsReader);
                }
                Function1 function12 = (Function1) this.A01;
                if (function12 != null) {
                    function12.invoke(c90h);
                }
                AbstractC203139kG.A00(handler, new C90W(43, c90h, orcaRsysSdk));
                interfaceC186928qq.A6P(new C22686Apm(orcaRsysSdk, 0));
                return C0Es.A00;
            case 25:
                C2JG c2jg3 = (C2JG) this.A00;
                if (AbstractC165627oS.A1Y(c2jg3) && !AbstractC18130li.A0Q((CharSequence) this.A01)) {
                    c2jg3.A02();
                    C25234Bsl c25234Bsl = (C25234Bsl) this.A02;
                    C29T c29t = C25234Bsl.A06;
                    C31757Es4 c31757Es4 = c25234Bsl.A02;
                    C27289Cs3 c27289Cs3 = c31757Es4.A02;
                    if (c27289Cs3 != null && c31757Es4.A00 != EnumC32497FMp.SNIPPET_ERROR) {
                        EnumC681038m enumC681038m = c31757Es4.A03;
                        FO0 fo0 = enumC681038m == EnumC681038m.A03 ? FO0.SUMMARY_ACTIVITIES : enumC681038m == EnumC681038m.A01 ? FO0.SUMMARY_PROFILE : null;
                        EEv eEvA01 = EEv.A01(c27289Cs3.A01, C30246EEu.A05(ClientDataSourceIdentifier.A0u, C51b.A0N));
                        C24750yX.A0G(eEvA01, 0);
                        C22541AnL c22541AnL = new C22541AnL(eEvA01);
                        c22541AnL.A02 = fo0;
                        c22541AnL.A03 = c31757Es4.A0C;
                        String str4 = c31757Es4.A07;
                        c22541AnL.A04 = str4;
                        c22541AnL.A06 = c31757Es4.A05;
                        c22541AnL.A08 = false;
                        EFU efuA00 = c22541AnL.A00();
                        C35347GqU c35347GqU = c27289Cs3.A02;
                        C30244EEs c30244EEsApply = c35347GqU.A07.apply(new ELQ(efuA00, 2));
                        if (c30244EEsApply != null) {
                            ((C5TV) C1C7.A02(c35347GqU.A02, c35347GqU.A03, 49281)).A0E(c35347GqU.A09, ImmutableList.m411of((Object) c30244EEsApply), null, c27289Cs3.A03);
                            GK3 gk3 = (GK3) C272118f.A01(99235);
                            C273418w.A0C(gk3.A02).markerPoint(814293178, gk3.A00, "chunk_1_rendered");
                            GK3.A00(gk3, "bot_response_id", str4);
                        }
                    }
                }
                return C0Es.A00;
            case 26:
                C25221BsY c25221BsY = (C25221BsY) this.A02;
                CallerContext callerContext = C25221BsY.A0B;
                InterfaceC30125E9l interfaceC30125E9l = c25221BsY.A00;
                C2JG c2jg4 = (C2JG) this.A00;
                if (AbstractC165627oS.A1Y(c2jg4)) {
                    c2jg4.A05(new C8t9(false, 5));
                    interfaceC30125E9l.Bpo();
                } else {
                    interfaceC30125E9l.Bpm();
                }
                return C0Es.A00;
            case 27:
                C31933Evz c31933Evz = (C31933Evz) this.A02;
                InterfaceC881248q interfaceC881248q2 = (InterfaceC881248q) this.A01;
                FbUserSession fbUserSession2 = (FbUserSession) this.A00;
                G6C g6c = c31933Evz.A02;
                C35465Gsm c35465Gsm = c31933Evz.A03;
                C185128nE c185128nE2 = (C185128nE) AbstractC29061Hl.A06(fbUserSession2, 67152);
                G8e g8e = (G8e) AbstractC272018e.A05(99936);
                C209149wt c209149wt2 = new C209149wt();
                c209149wt2.A00 = FOS.A05;
                c209149wt2.A02 = FOQ.A03;
                C34416GQh c34416GQh = g6c.A0G;
                c209149wt2.A04 = c34416GQh.A08;
                c209149wt2.A03 = c34416GQh.A02();
                c185128nE2.A03(new C209619xx(c209149wt2));
                if (!g8e.A00(AbstractC480329m.A00(interfaceC881248q2), fbUserSession2, g6c, c35465Gsm)) {
                    c35465Gsm.AGJ();
                }
                return C0Es.A00;
            case 28:
                C2YD c2yd = (C2YD) obj;
                C24750yX.A0G(c2yd, 0);
                Object obj8 = this.A02;
                Object obj9 = this.A01;
                Object obj10 = this.A00;
                c2yd.A00(C53022Yc.class, C22472AmC.A09(obj9, obj8, obj10, 26));
                c2yd.A00(C52342Tr.class, new C22371AkX(15, obj10, obj8));
                c2yd.A02(C53042Ye.A00);
                return C0Es.A00;
            case 29:
                C2ZP.A05((InterfaceC881248q) this.A01, ((C2ZP) this.A02).A02, (C29B) this.A00);
                return C0Es.A00;
            case 30:
            case 31:
                C9z2.A01((C9cU) this.A00, ((C179578cH) this.A02).A01);
                return C0Es.A00;
            case 32:
                C0CN c0cn = (C0CN) this.A01;
                int i5 = c0cn.element + 1;
                c0cn.element = i5;
                if (i5 == ((AbstractCollection) this.A02).size()) {
                    function1 = (Function1) this.A00;
                    obj2 = true;
                    function1.invoke(obj2);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                long jA07 = AnonymousClass001.A07(obj);
                AnonymousClass473 anonymousClass473 = (AnonymousClass473) this.A02;
                C22446Alm c22446Alm = new C22446Alm(this.A00, 33);
                C273418w c273418wA02 = AbstractC29061Hl.A02(anonymousClass473, 16585);
                AbstractC45281yp.A00(new C49632Nrs(AbstractC29061Hl.A02(anonymousClass473, 65699), c273418wA02, c22446Alm, jA07), AbstractC22356AkH.A0Z(c273418wA02));
                return C0Es.A00;
            case 34:
                boolean zA1U = AnonymousClass001.A1U(obj);
                C142886mD c142886mD = (C142886mD) this.A02;
                if (zA1U) {
                    AnonymousClass473 anonymousClass4732 = (AnonymousClass473) this.A00;
                    C168537uO c168537uO = (C168537uO) this.A01;
                    ((C37781kC) AbstractC165617oR.A0m(c142886mD.A00, anonymousClass4732, 65700)).A0M(C28281DTb.A00, Long.valueOf(c168537uO.A01.A01), C6FS.A1Z.actionName, AbstractC47202MeB.A00(C0RG.A0j), 3, c168537uO.A00);
                } else {
                    C142886mD.A01((FbUserSession) this.A00, c142886mD, (C168537uO) this.A01);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                A01((C4b5) obj);
                return C0Es.A00;
            case 36:
                A02((C4b5) obj);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                ((C34231GDt) this.A01).A00((FbUserSession) this.A00, AbstractC22353AkE.A0x((ThreadKey) this.A02));
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                ((InterfaceC30138E9y) this.A01).Cy4(AbstractC22354AkF.A03(this.A00), null);
                ((InterfaceC30105E8r) this.A02).C1D();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                if (obj instanceof C25806CDs) {
                    Intent launchIntentForPackage = null;
                    if (((OpenAppConfig) this.A01).A00 > 1) {
                        C27342Ct1 c27342Ct1 = (C27342Ct1) this.A00;
                        FbUserSession fbUserSession3 = ((B3a) this.A02).A00;
                        if (fbUserSession3 == null) {
                            C18N.A1A();
                            throw C0RU.createAndThrow();
                        }
                        LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(c27342Ct1.A02);
                        if (c27342Ct1.A06) {
                            Activity activity = c27342Ct1.A01;
                            if (activity != null) {
                                activity.finish();
                            }
                        } else if (c27342Ct1.A02.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
                            LifecycleCoroutineScope lifecycleScope2 = LifecycleOwnerKt.getLifecycleScope(c27342Ct1.A02);
                            AbstractC42681u7.A02(null, null, new C22556Anb(lifecycleScope2, c27342Ct1, (InterfaceC09350Kg) null, 45), lifecycleScope2, 3);
                        } else {
                            lifecycleScope.launchWhenStarted(new C22556Anb(fbUserSession3, c27342Ct1, (InterfaceC09350Kg) null, 44));
                        }
                    } else {
                        B3a b3a = (B3a) this.A02;
                        FragmentActivity activity2 = b3a.getActivity();
                        if (activity2 != null && (packageManager = activity2.getPackageManager()) != null) {
                            launchIntentForPackage = packageManager.getLaunchIntentForPackage(AbstractC22353AkE.A0k(b3a.A05).A08.A00());
                        }
                        C09a.A00().A0B().A0B(b3a.getContext(), launchIntentForPackage);
                        AbstractC22359AkK.A1C(b3a);
                    }
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                InterfaceC30055E6s interfaceC30055E6s = (InterfaceC30055E6s) obj;
                try {
                    if (interfaceC30055E6s instanceof EC4) {
                        C23070Awb c23070Awb = (C23070Awb) this.A02;
                        if (c23070Awb.getActivity() != null) {
                            EC4 ec4 = (EC4) interfaceC30055E6s;
                            ((CheckBox) this.A01).setText(new C27295CsA(c23070Awb.requireContext(), ec4).A02);
                            View view = (View) this.A00;
                            D9l d9l = ((DU2) ((C25804CDq) ec4)).A00.A03;
                            boolean z2 = false;
                            if (C25804CDq.class.isInstance(d9l.A02.A00)) {
                                CUK cuk = d9l.A01.A02;
                                if (cuk.A01 != null || (d9l.A00.BZe() && cuk.A00 >= 33)) {
                                    z2 = true;
                                }
                            }
                            view.setEnabled(z2);
                            if (view.isEnabled()) {
                                AbstractC22353AkE.A0k(c23070Awb.A01).A01(CDN.A00);
                            }
                            AbstractC22353AkE.A0k(c23070Awb.A01).A01(new P3l(C0RG.A00, C05A.A0E()));
                        }
                    }
                } catch (Throwable th) {
                    C23070Awb c23070Awb2 = (C23070Awb) this.A02;
                    C23105AxC.A00(th, c23070Awb2.A01);
                    Fragment fragment2 = c23070Awb2.mParentFragment;
                    if ((fragment2 instanceof CHM) && (chm = (CHM) fragment2) != null) {
                        CHM.A0A(chm, ErrorType.INTERNAL_UNRECOVERABLE);
                    }
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                InterfaceC30055E6s interfaceC30055E6s2 = (InterfaceC30055E6s) obj;
                if (interfaceC30055E6s2 instanceof EC4) {
                    C23069Awa c23069Awa = (C23069Awa) this.A02;
                    if (c23069Awa.getActivity() != null) {
                        C27295CsA c27295CsA = new C27295CsA(c23069Awa.requireContext(), (EC4) interfaceC30055E6s2);
                        ((TextView) this.A00).setText(c27295CsA.A00);
                        ((TextView) this.A01).setText(c27295CsA.A01);
                        AbstractC22353AkE.A0k(c23069Awa.A00).A01(new P3l(C0RG.A0Y, C05A.A0E()));
                    }
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                Object objA0j = AbstractC22357AkI.A0j((AbstractC63202tV) obj, 0);
                if (objA0j != null) {
                    return new C23105AxC((Application) objA0j, (AbstractC26202CYj) this.A00, (InterfaceC30141EAb) this.A01, (EAN) this.A02);
                }
                throw AnonymousClass001.A0O();
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                C03R c03r = (C03R) obj;
                C24750yX.A0G(c03r, 0);
                List list2 = (List) c03r.second;
                ArrayList arrayListA0v = AbstractC22355AkG.A0v(list2, 0);
                for (Object obj11 : list2) {
                    if (((C7TU) obj11).A04() == C0RG.A01) {
                        arrayListA0v.add(obj11);
                    }
                }
                if (((BRR) this.A00).A0A == EnumC46557MFk.A03) {
                    ((AbstractC22714AqG) this.A02).A00.A08.AW6().A00(AbstractC165607oQ.A1b(arrayListA0v));
                }
                C104734vQ c104734vQ = (C104734vQ) this.A02;
                if (!(arrayListA0v instanceof Collection) || !arrayListA0v.isEmpty()) {
                    Iterator it2 = arrayListA0v.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            String strA0A = ((C7TU) it2.next()).A0A();
                            BRR brrA04 = c104734vQ.A04();
                            if (C24750yX.areEqual(strA0A, brrA04 != null ? brrA04.A07 : null)) {
                                C104734vQ.A01(c104734vQ, arrayListA0v, (Map) this.A01);
                            }
                        }
                    }
                }
                return C0Es.A00;
            case 44:
                C2JG c2jg5 = (C2JG) this.A00;
                C2JG c2jg6 = (C2JG) this.A01;
                MusicData musicData = (MusicData) c2jg5.A00();
                if (musicData != null) {
                    NotesMusicGrootComponent$Companion.A02(musicData);
                }
                c2jg6.A02();
                c2jg5.A03(null);
                return C0Es.A00;
            case 45:
                RecyclerView recyclerView = (RecyclerView) obj;
                if (recyclerView != null) {
                    C1075453g c1075453g = (C1075453g) this.A01;
                    if (AbstractC22352AkD.A0m(c1075453g) == null) {
                        c1075453g.A01(recyclerView);
                        recyclerView.A1J(new C23206Ayy(this.A00, this.A02, 2));
                    }
                }
                return C0Es.A00;
            case 46:
            case 47:
            default:
                C25235Bsm c25235Bsm = (C25235Bsm) this.A02;
                InterfaceC881248q interfaceC881248q3 = (InterfaceC881248q) this.A01;
                Note note = (Note) this.A00;
                FbUserSession fbUserSession4 = c25235Bsm.A00;
                C273418w c273418wA022 = AbstractC29061Hl.A02(fbUserSession4, 83211);
                long j = note.A07;
                if (j != 0 && note.A0O) {
                    C45611zV c45611zVA0f = AbstractC22358AkJ.A0f();
                    try {
                        context = interfaceC881248q3.AgU().A0C;
                        packageInfo = context.getPackageManager().getPackageInfo("com.facebook.katana", 0);
                        C24750yX.A0C(packageInfo);
                    } catch (PackageManager.NameNotFoundException unused2) {
                    }
                    if (packageInfo.versionCode > 1) {
                        String str5 = C33651cP.A12;
                        String strValueOf = String.valueOf(j);
                        Uri uriA0G = AbstractC93734aB.A0G(StringFormatUtil.formatStrLocaleSafe(str5, strValueOf, "deeplink", "LIBRARY_MUSIC"));
                        Uri uri = Uri.parse(StringFormatUtil.formatStrLocaleSafe("https://www.facebook.com/reels/audio/%s", strValueOf));
                        C24750yX.A0C(uri);
                        c45611zVA0f.A0C(context, uriA0G, uri, fbUserSession4, C0RG.A0J);
                    } else {
                        c45611zVA0f.A0J(AbstractC22356AkH.A08(interfaceC881248q3), fbUserSession4);
                    }
                    C81433qH c81433qH = (C81433qH) C273418w.A0D(c273418wA022);
                    BS3 bs3 = c25235Bsm.A05;
                    c81433qH.A0E(null, bs3.A02, C2KO.A04, bs3.A03, C2KS.A0V, bs3.A01(), bs3.A00, note.A05, BS3.A00(bs3), j, bs3.A0A, bs3.A09, false);
                }
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                C1075453g c1075453g2 = (C1075453g) this.A01;
                AbstractC22361AkM.A1J(c1075453g2);
                AbstractC22355AkG.A1N(c1075453g2);
                Timer timer = (Timer) AbstractC22352AkD.A0m(c1075453g2);
                if (timer != null) {
                    timer.schedule(new C22668ApU((C2JG) this.A00, (C22662ApO) this.A02), 600L, 600L);
                }
                return C0Es.A00;
            case 49:
                C24704Bk5 c24704Bk5 = (C24704Bk5) this.A02;
                Note note2 = c24704Bk5.A02;
                if (note2 != null) {
                    C81433qH.A06((C81433qH) this.A00, 26, 1);
                    CXy cXy = (CXy) this.A01;
                    BS3 bs32 = c24704Bk5.A03;
                    EnumC131656Hr enumC131656Hr = bs32.A02;
                    EnumC56827SXp enumC56827SXp = bs32.A03;
                    boolean z3 = bs32.A0A;
                    long j2 = note2.A05;
                    long jA00 = BS3.A00(bs32);
                    long j3 = note2.A07;
                    boolean z4 = bs32.A09;
                    int i6 = bs32.A00;
                    C24750yX.A0G(enumC131656Hr, 0);
                    C81433qH c81433qH2 = (C81433qH) C273418w.A0D(cXy.A00);
                    C2KL c2kl = C2KL.ONE_PX_IMPRESSION;
                    C2KN c2knA05 = AbstractC22354AkF.A05(z3 ? 1 : 0);
                    C2KO c2ko = C2KO.A05;
                    C2KS c2ks = C2KS.A0B;
                    EnumC81693qi enumC81693qi = EnumC81693qi.A21;
                    C273418w.A0D(cXy.A00);
                    c81433qH2.A0D(enumC81693qi, enumC131656Hr, c2knA05, c2ko, enumC56827SXp, EnumC81763qp.SELF, c2ks, c2kl, i6, j2, jA00, j3, z4);
                }
                return C0Es.A00;
        }
    }
}
