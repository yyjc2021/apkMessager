package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.rtc.meetups.speakeasy.model.SpeakeasyShareSheetModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.BroadcastFlowIntentModel;
import com.facebook.messaging.sharing.broadcastflow.logging.BroadcastFlowMnetItem;
import com.facebook.messaging.sharing.broadcastflow.model.SendState;
import com.facebook.messaging.sharing.broadcastflow.model.rooms.SpeakeasyRoomShareIntentModel;
import com.facebook.rtc.interfaces.RoomsJoinOptions;
import com.facebook.rtc.interfaces.RtcCallVideoOptions;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import com.mapbox.mapboxsdk.BuildConfig;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gsm */
/* loaded from: classes7.dex */
public final class C35465Gsm implements InterfaceC36404HRe, InterfaceC36314HNp, InterfaceC36317HNs, HR3, HQG, InterfaceC36315HNq, InterfaceC36383HQi, InterfaceC36405HRf, InterfaceC36312HNn, InterfaceC36313HNo, InterfaceC36311HNm, InterfaceC36316HNr, E8A, InterfaceC36319HNu, InterfaceC36320HNv, HM9 {
    public Context A00;
    public FbUserSession A01;
    public SpeakeasyShareSheetModel A02;
    public FTC A03;
    public C35457Gsb A04;
    public C35460Gsf A05;
    public Gsg A06;
    public C35461Gsh A07;
    public Gsi A08;
    public C35462Gsj A09;
    public C35463Gsk A0A;
    public C35464Gsl A0B;
    public C35468Gsp A0C;
    public C35469Gsq A0D;
    public C35470Gsr A0E;
    public C35482Gt3 A0F;
    public Gt4 A0G;
    public Gt5 A0H;
    public C34341GIx A0I;
    public C35495GtK A0J;
    public C35496GtL A0K;
    public ListenableFuture A0L;

    public ListenableFuture A00(ImmutableList immutableList) {
        C24750yX.A0G(immutableList, 0);
        C35470Gsr c35470Gsr = this.A0E;
        GT7 gt7 = c35470Gsr.A04;
        InterfaceC36404HRe interfaceC36404HRe = c35470Gsr.A03;
        ListenableFuture listenableFutureAu4 = c35470Gsr.A02.Au4();
        String str = interfaceC36404HRe.B0k().A0U;
        C33932FyL c33932FyL = interfaceC36404HRe.B0k().A0F;
        BroadcastFlowIntentModel broadcastFlowIntentModelA00 = AbstractC33345Fo0.A00(listenableFutureAu4, "sendMessage");
        if (broadcastFlowIntentModelA00 != null) {
            String strTrim = str.trim();
            if (broadcastFlowIntentModelA00 instanceof SpeakeasyRoomShareIntentModel) {
                return ((C34637Gcn) gt7.A0G.get()).A00(gt7.A02, broadcastFlowIntentModelA00, c33932FyL, immutableList, strTrim);
            }
        }
        return new C1FJ(false);
    }

    public void A01() {
        Gt5 gt5 = this.A0H;
        C34416GQh c34416GQh = gt5.A09.B0k().A0G;
        String str = c34416GQh.A08;
        if (str == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        String str2 = c34416GQh.A09;
        if (str2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        FbUserSession fbUserSession = gt5.A00;
        G6C g6cB0k = gt5.A09.B0k();
        ((C40611px) AbstractC29061Hl.A06(fbUserSession, 66479)).A0C(gt5.A03);
        InterfaceC36314HNp interfaceC36314HNp = gt5.A06;
        if (interfaceC36314HNp.getContext() != null) {
            C35449GsT c35449GsT = (C35449GsT) g6cB0k.A09;
            if (c35449GsT == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            C33880FxV c33880FxV = (C33880FxV) C273418w.A0D(gt5.A02);
            Context context = interfaceC36314HNp.getContext();
            if (context == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            HashSet hashSetA0x = AnonymousClass001.A0x();
            ImmutableList immutableListM410of = ImmutableList.m410of();
            RoomsJoinOptions roomsJoinOptions = new RoomsJoinOptions();
            roomsJoinOptions.A07 = null;
            roomsJoinOptions.A08 = null;
            roomsJoinOptions.A05 = null;
            roomsJoinOptions.A03 = immutableListM410of;
            roomsJoinOptions.A0C = true;
            roomsJoinOptions.A0D = false;
            roomsJoinOptions.A0E = false;
            roomsJoinOptions.A01 = null;
            roomsJoinOptions.A00 = 2;
            roomsJoinOptions.A09 = str2;
            roomsJoinOptions.A0A = null;
            roomsJoinOptions.A04 = null;
            roomsJoinOptions.A02 = null;
            roomsJoinOptions.A0F = false;
            roomsJoinOptions.A06 = null;
            roomsJoinOptions.A0B = Collections.unmodifiableSet(hashSetA0x);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            FOQ foq = FOQ.A03;
            EnumC32517FNt enumC32517FNt = EnumC32517FNt.SINGLE_STEP;
            FOP fop = c35449GsT.A00.A00;
            C24750yX.A0C(fop);
            C24750yX.A0G(fbUserSession, 0);
            Uri uri = C0CP.A00;
            Uri uriA0A = Uri.parse(str2);
            C8JM c8jm = (C8JM) C1C7.A02(null, fbUserSession, 68187);
            c8jm.A08.A03(str2, "room_creation_sheet");
            C185128nE c185128nE = (C185128nE) C1C7.A02(null, fbUserSession, 67152);
            HashSet hashSetA0x2 = AnonymousClass001.A0x();
            Set setUnmodifiableSet = Collections.unmodifiableSet(AbstractC93764aE.A0e("creationVersion", hashSetA0x2, hashSetA0x2));
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A01(), AbstractC165597oP.A00(713));
            if (c62112rgA0A.isSampled()) {
                C9BV c9bv = new C9BV();
                String strA00 = C185128nE.A01(c185128nE).A00();
                if (strA00 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                c9bv.A07("tray_session_id", C185128nE.A02(c9bv, c185128nE, strA00));
                c62112rgA0A.A7h(c9bv, "session_ids");
                c62112rgA0A.A5q(fop, Property.SYMBOL_Z_ORDER_SOURCE);
                c62112rgA0A.A7f("button_type", "join");
                if (!setUnmodifiableSet.contains("creationVersion")) {
                    if (AbstractC32591FQp.A00 == null) {
                        if (AbstractC32591FQp.A00 == null) {
                            AbstractC32591FQp.A00 = enumC32517FNt;
                        }
                    }
                    enumC32517FNt = AbstractC32591FQp.A00;
                }
                c62112rgA0A.A5q(enumC32517FNt, "creation_version");
                c62112rgA0A.A5q(foq, "sheet_type");
                c62112rgA0A.A5q(EnumC32506FNa.MESSENGER, "surface");
                c62112rgA0A.A6X("video_call_link_id", Long.valueOf(AbstractC93754aD.A0A(AbstractC33272Fmm.A00(str))));
                c62112rgA0A.Beo();
            }
            if (uriA0A == null) {
                c8jm.A0E("link_resolve_failure", "invalid_link", str2, "room_creation_sheet");
                return;
            }
            C34030G0x c34030G0x = (C34030G0x) C273418w.A0D(c33880FxV.A00);
            C8JM c8jm2 = (C8JM) C1C7.A02(null, fbUserSession, 68187);
            C34352GJm c34352GJm = (C34352GJm) C273418w.A0D(c34030G0x.A00);
            if (uriA0A.getQueryParameter("funnel_session_id") == null) {
                uriA0A = AbstractC22356AkH.A0A(uriA0A.buildUpon(), "funnel_session_id", c8jm2.A08.A02());
                C24750yX.A0F(uriA0A);
            }
            long jA01 = C273418w.A01(c34030G0x.A01);
            Intent intentA03 = AbstractC76803hP.A03();
            intentA03.putExtra("perf_touch_up_endpoint", "room_creation_sheet");
            intentA03.putExtra("fb_app_id", String.valueOf(256002347743983L));
            intentA03.putExtra("fb_app_version", BuildConfig.VERSION_NAME);
            intentA03.putExtra("perf_touch_up_mono_time_ms", jA01);
            ImmutableList immutableList = roomsJoinOptions.A03;
            ArrayList arrayListA0v = immutableList != null ? AnonymousClass001.A0v(immutableList) : null;
            Integer num = roomsJoinOptions.A05;
            ImmutableList immutableList2 = roomsJoinOptions.A04;
            RtcCallVideoOptions rtcCallVideoOptionsA00 = roomsJoinOptions.A00();
            C24750yX.A0C(rtcCallVideoOptionsA00);
            c34352GJm.A01(context, intentA03, uriA0A, fbUserSession, rtcCallVideoOptionsA00, immutableList2, num, "room_creation_sheet", null, null, arrayListA0v, false, true);
        }
    }

    @Override // p000X.HR3
    public void AEF(ThreadKey threadKey) {
        this.A0K.AEF(threadKey);
    }

    @Override // p000X.InterfaceC36312HNn
    public void AGJ() {
        this.A05.AGJ();
    }

    @Override // p000X.InterfaceC36405HRf
    public void ARx() {
        this.A0J.ARx();
    }

    @Override // p000X.InterfaceC36405HRf
    public void ASk() {
        this.A0J.ASk();
    }

    @Override // p000X.InterfaceC36316HNr
    public C0X0 Apn() {
        return this.A09.A00;
    }

    @Override // p000X.InterfaceC36313HNo
    public SettableFuture Arm() {
        return this.A06.A03;
    }

    @Override // p000X.InterfaceC36317HNs
    public ListenableFuture Au4() {
        SettableFuture settableFuture = this.A0A.A07.A04;
        C24750yX.A0B(settableFuture);
        return settableFuture;
    }

    @Override // p000X.InterfaceC36404HRe
    public G6C B0k() {
        G6C g6c = this.A0B.A00.A00;
        C24750yX.A0C(g6c);
        return g6c;
    }

    @Override // p000X.InterfaceC36404HRe
    public G6B B0n() {
        return this.A0B.A00.A02();
    }

    @Override // p000X.InterfaceC36383HQi
    public void BPt(FbUserSession fbUserSession, BroadcastFlowMnetItem broadcastFlowMnetItem) throws NumberFormatException {
        this.A0F.BPt(fbUserSession, broadcastFlowMnetItem);
    }

    @Override // p000X.InterfaceC36405HRf
    public boolean Bb2() {
        return this.A0J.Bb2();
    }

    @Override // p000X.InterfaceC36319HNu
    public void BeS(EnumC32463FLf enumC32463FLf) {
        this.A0D.BeS(enumC32463FLf);
    }

    @Override // p000X.InterfaceC36311HNm
    public void BtP(String str) {
        this.A04.BtP(str);
    }

    @Override // p000X.InterfaceC36383HQi
    public void C1O() {
        this.A0F.C1O();
    }

    @Override // p000X.E8A
    public void CfU(boolean z) {
        this.A0C.CfU(z);
    }

    @Override // p000X.InterfaceC36383HQi
    public void Cfs() {
        this.A0F.Cfs();
    }

    @Override // p000X.HR3
    public void CgC(ThreadKey threadKey, User user) {
        this.A0K.CgC(threadKey, user);
    }

    @Override // p000X.HQG
    public void Cp6(C33936FyQ c33936FyQ) {
        C24750yX.A0G(c33936FyQ, 0);
        this.A0E.Cp6(c33936FyQ);
    }

    @Override // p000X.HR3
    public void CpY(C33934FyO c33934FyO) {
        C24750yX.A0G(c33934FyO, 0);
        this.A0K.CpY(c33934FyO);
    }

    @Override // p000X.HR3
    public void Cu0(View view, C1CR c1cr, ThreadKey threadKey, ThreadSummary threadSummary, BroadcastFlowMnetItem broadcastFlowMnetItem, SendState sendState, User user, String str, boolean z) {
        AbstractC93754aD.A1K(threadKey, str);
        this.A0K.Cu0(view, c1cr, threadKey, threadSummary, broadcastFlowMnetItem, sendState, user, str, z);
    }

    @Override // p000X.HQG
    public void CvG(C1CR c1cr, ThreadKey threadKey, ThreadSummary threadSummary, BroadcastFlowMnetItem broadcastFlowMnetItem, User user, String str) {
        this.A0E.CvG(c1cr, threadKey, threadSummary, broadcastFlowMnetItem, user, str);
    }

    @Override // p000X.HQG
    public void CvI() {
        this.A0E.CvI();
    }

    @Override // p000X.InterfaceC36315HNq
    public void Cyn(String str) {
        this.A08.Cyn(str);
    }

    @Override // p000X.HR3
    public void DGU(ThreadKey threadKey) {
        this.A0K.DGU(threadKey);
    }

    @Override // p000X.InterfaceC36404HRe
    public void DHM(G6C g6c) {
        this.A0B.DHM(g6c);
    }

    @Override // p000X.InterfaceC36383HQi
    public void DHv(boolean z) {
        this.A0F.DHv(z);
    }

    @Override // p000X.InterfaceC36320HNv
    public void DIY(FKH fkh, String str) {
        C24750yX.A0G(fkh, 1);
        this.A0G.DIY(fkh, "SHARE_ROOM_TO_FACEBOOK_ID");
    }

    @Override // p000X.HR3
    public void DIZ(ThreadKey threadKey, SendState sendState, String str) {
        C24750yX.A0G(sendState, 1);
        this.A0K.DIZ(threadKey, sendState, str);
    }

    @Override // p000X.HR3
    public void DJ5(GsO gsO, GsP gsP) {
        this.A0K.DJ5(gsO, gsP);
    }

    @Override // p000X.InterfaceC36314HNp
    public Context getContext() {
        return this.A07.A00;
    }
}
