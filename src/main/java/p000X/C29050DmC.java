package p000X;

import android.app.Notification;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.work.WorkerParameters;
import androidx.work.multiprocess.RemoteListenableWorker;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels.AiBotCreationViewModel;
import com.facebook.messaging.avatar.avatardetail.activity.AvatarDetailActivityViewModel;
import com.facebook.messaging.avatar.avatardetail.usecases.SendAvatarDetailMessage;
import com.facebook.messaging.encryptedbackups.basefragment.BaseFragment;
import com.facebook.messaging.mentions.xma.data.repository.ReshareStoryDetailsRepositoryImpl;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.montage.common.model.ResourceCoroutineExtKt;
import com.facebook.messaging.msys.advancedcrypto.threadsettings.AdvancedCryptoThreadOpener;
import com.facebook.messaging.search.lists.datasource.remote.ServerGraphQLSearchDataSource$fetchGraphQLResults$requestJob$1$2;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.payments.dcp.xapp.cache.InAppPurchasesPrefetchCache;
import com.facebook.payments.dcp.xapp.cache.coro.InAppPurchasesPrefetchCacheCoro;
import com.facebook.payments.dcp.xapp.controller.coro.PurchaseHistoryControllerCoro;
import com.facebook.payments.dcp.xapp.controller.coro.PurchaseHistoryControllerCoro$queryTransactionHistory$1$1;
import com.facebook.presence.note.settings.util.NotesCustomAudienceParser;
import com.facebook.proxygen.LigerSamplePolicy;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rtc.logging.connectfunnel.logger.gen.ConnectFunnel;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import com.meta.metaai.imagine.edit.model.EditCanvasMediaParams;
import com.meta.metaai.imagine.edit.model.ImagineEditCanvasParams;
import com.meta.metaai.imagine.memu.impl.data.MEmuDataRepository;
import com.meta.metaai.imagine.service.ImagineNetworkService;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.DmC */
/* loaded from: classes6.dex */
public final class C29050DmC extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f1470$t;
    public int A00;
    public Object A01;
    public Object A02;
    public Object A03;
    public final Object A04;
    public final String A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29050DmC(Object obj, Object obj2, Object obj3, String str, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f1470$t = i;
        this.A04 = obj;
        this.A01 = obj2;
        this.A02 = obj3;
        this.A05 = str;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        Object obj2;
        Object obj3;
        Object obj4;
        String str;
        int i;
        GRN grn;
        String str2;
        int i2;
        Object obj5;
        Object obj6;
        String str3;
        Object obj7;
        Object obj8;
        int i3;
        switch (this.f1470$t) {
            case 0:
                obj5 = this.A01;
                obj6 = this.A02;
                str3 = this.A05;
                obj7 = this.A04;
                obj8 = this.A03;
                i3 = 0;
                return new C29050DmC(obj5, obj6, obj8, obj7, str3, interfaceC09350Kg, i3);
            case 1:
                obj6 = this.A02;
                obj8 = this.A03;
                str3 = this.A05;
                obj7 = this.A04;
                obj5 = this.A01;
                i3 = 1;
                return new C29050DmC(obj5, obj6, obj8, obj7, str3, interfaceC09350Kg, i3);
            case 2:
                return new C29050DmC((LifecycleOwner) this.A01, (AiBotCreationViewModel) this.A04, this.A05, interfaceC09350Kg);
            case 3:
                obj7 = this.A04;
                obj6 = this.A02;
                obj5 = this.A01;
                str3 = this.A05;
                obj8 = this.A03;
                i3 = 3;
                return new C29050DmC(obj5, obj6, obj8, obj7, str3, interfaceC09350Kg, i3);
            case 4:
                obj2 = this.A04;
                obj3 = this.A01;
                obj4 = this.A02;
                str = this.A05;
                i = 4;
                C29050DmC c29050DmC = new C29050DmC(obj2, obj3, obj4, str, interfaceC09350Kg, i);
                c29050DmC.A03 = obj;
                return c29050DmC;
            case 5:
                obj5 = this.A01;
                obj6 = this.A02;
                str3 = this.A05;
                obj8 = this.A03;
                obj7 = this.A04;
                i3 = 5;
                return new C29050DmC(obj5, obj6, obj8, obj7, str3, interfaceC09350Kg, i3);
            case 6:
                str3 = this.A05;
                obj7 = this.A04;
                obj5 = this.A01;
                obj6 = this.A02;
                obj8 = this.A03;
                i3 = 6;
                return new C29050DmC(obj5, obj6, obj8, obj7, str3, interfaceC09350Kg, i3);
            case 7:
                obj6 = this.A02;
                str3 = this.A05;
                obj5 = this.A01;
                obj7 = this.A04;
                obj8 = this.A03;
                i3 = 7;
                return new C29050DmC(obj5, obj6, obj8, obj7, str3, interfaceC09350Kg, i3);
            case 8:
                obj7 = this.A04;
                obj6 = this.A02;
                obj5 = this.A01;
                str3 = this.A05;
                obj8 = this.A03;
                i3 = 8;
                return new C29050DmC(obj5, obj6, obj8, obj7, str3, interfaceC09350Kg, i3);
            case 9:
                obj7 = this.A04;
                obj5 = this.A01;
                obj8 = this.A03;
                str3 = this.A05;
                obj6 = this.A02;
                i3 = 9;
                return new C29050DmC(obj5, obj6, obj8, obj7, str3, interfaceC09350Kg, i3);
            case 10:
                obj7 = this.A04;
                obj5 = this.A01;
                str3 = this.A05;
                obj8 = this.A03;
                obj6 = this.A02;
                i3 = 10;
                return new C29050DmC(obj5, obj6, obj8, obj7, str3, interfaceC09350Kg, i3);
            case 11:
                obj7 = this.A04;
                obj8 = this.A03;
                obj5 = this.A01;
                str3 = this.A05;
                obj6 = this.A02;
                i3 = 11;
                return new C29050DmC(obj5, obj6, obj8, obj7, str3, interfaceC09350Kg, i3);
            case 12:
                grn = (GRN) this.A04;
                str2 = this.A05;
                i2 = 12;
                return new C29050DmC(grn, str2, interfaceC09350Kg, i2);
            case 13:
                grn = (GRN) this.A04;
                str2 = this.A05;
                i2 = 13;
                return new C29050DmC(grn, str2, interfaceC09350Kg, i2);
            case 14:
                obj2 = this.A04;
                obj4 = this.A02;
                str = this.A05;
                obj3 = this.A01;
                i = 14;
                C29050DmC c29050DmC2 = new C29050DmC(obj2, obj3, obj4, str, interfaceC09350Kg, i);
                c29050DmC2.A03 = obj;
                return c29050DmC2;
            case 15:
                obj7 = this.A04;
                str3 = this.A05;
                obj6 = this.A02;
                obj5 = this.A01;
                obj8 = this.A03;
                i3 = 15;
                return new C29050DmC(obj5, obj6, obj8, obj7, str3, interfaceC09350Kg, i3);
            case 16:
                obj7 = this.A04;
                str3 = this.A05;
                obj5 = this.A01;
                obj6 = this.A02;
                obj8 = this.A03;
                i3 = 16;
                return new C29050DmC(obj5, obj6, obj8, obj7, str3, interfaceC09350Kg, i3);
            case 17:
                obj5 = this.A01;
                obj6 = this.A02;
                obj7 = this.A04;
                obj8 = this.A03;
                str3 = this.A05;
                i3 = 17;
                return new C29050DmC(obj5, obj6, obj8, obj7, str3, interfaceC09350Kg, i3);
            case 18:
                obj4 = this.A02;
                str = this.A05;
                obj2 = this.A04;
                obj3 = this.A01;
                i = 18;
                C29050DmC c29050DmC22 = new C29050DmC(obj2, obj3, obj4, str, interfaceC09350Kg, i);
                c29050DmC22.A03 = obj;
                return c29050DmC22;
            default:
                obj7 = this.A04;
                str3 = this.A05;
                obj6 = this.A02;
                obj8 = this.A03;
                obj5 = this.A01;
                i3 = 19;
                return new C29050DmC(obj5, obj6, obj8, obj7, str3, interfaceC09350Kg, i3);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C29050DmC) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:374:0x0058 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:546:0x05e5  */
    /* JADX WARN: Removed duplicated region for block: B:607:0x0803 A[LOOP:6: B:606:0x0801->B:607:0x0803, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:611:0x0828 A[RETURN] */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        String str;
        Function1 function1;
        GRN grn;
        C48M c48m;
        String str2;
        List listA0t;
        Context context;
        String str3;
        ImmutableList immutableList;
        EnumC28021Bz enumC28021Bz;
        int iIntValue;
        String strA0Z;
        BQ8 bq8;
        int i;
        AiBotCreationViewModel aiBotCreationViewModel;
        Object value;
        String str4;
        List list;
        List list2;
        List list3;
        List list4;
        List list5;
        List list6;
        String str5;
        String str6;
        LifecycleOwner lifecycleOwner;
        Object value2;
        String str7;
        List list7;
        List list8;
        ArrayList arrayListA0g;
        List list9;
        List list10;
        ArrayList arrayListA0g2;
        boolean z;
        String str8;
        Object value3;
        C22456Alw c22456AlwA00;
        GRN grn2;
        C48M c48m2;
        String str9;
        Object objA01;
        ListenableFuture listenableFutureStartWork;
        C0AY c0ay;
        Object objA00;
        Object objA0F = obj;
        switch (this.f1470$t) {
            case 0:
                C0AY c0ay2 = C0AY.A02;
                if (this.A00 != 0) {
                    C0AX.A01(objA0F);
                } else {
                    C0AX.A01(objA0F);
                    AbstractC44838L7w abstractC44838L7wA01 = ((C101944pS) this.A01).A05.A01((Context) this.A02, (WorkerParameters) this.A04, this.A05);
                    if (abstractC44838L7wA01 instanceof RemoteListenableWorker) {
                        AbstractC63382tr abstractC63382tr = D2R.A00;
                        listenableFutureStartWork = D2R.A00(C0AQ.A02(AbstractC42501to.A00, new C2tq(null)), new C44832L7p(abstractC44838L7wA01, null, 31), false);
                        this.A00 = 1;
                    } else {
                        listenableFutureStartWork = abstractC44838L7wA01.startWork();
                        C24750yX.A0C(listenableFutureStartWork);
                        this.A00 = 2;
                    }
                    objA0F = AbstractC88744Br.A00(abstractC44838L7wA01, listenableFutureStartWork, this);
                    if (objA0F == c0ay2) {
                        return c0ay2;
                    }
                }
                C24750yX.A0E(objA0F);
                return objA0F;
            case 1:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA0F);
                HTZ htz = (HTZ) this.A02;
                InterfaceC44543KyP interfaceC44543KyP = (InterfaceC44543KyP) this.A03;
                C36443HSz c36443HSz = new C36443HSz();
                c36443HSz.A02(this.A05);
                c36443HSz.A03(AbstractC93754aD.A0s(this.A04));
                AbstractC36766Hcw.A01(htz, (C118825ig) this.A01, c36443HSz.A01(), interfaceC44543KyP);
                return C0Es.A00;
            case 2:
                C0AY c0ay3 = C0AY.A02;
                int i2 = this.A00;
                if (i2 == 0) {
                    C0AX.A01(objA0F);
                    aiBotCreationViewModel = (AiBotCreationViewModel) this.A04;
                    C0WC c0wc = aiBotCreationViewModel.A0K;
                    do {
                        value = c0wc.getValue();
                        C22454Alu c22454Alu = (C22454Alu) value;
                        str4 = c22454Alu.A07;
                        list = (List) c22454Alu.A02;
                        list2 = (List) c22454Alu.A04;
                        list3 = (List) c22454Alu.A03;
                        list4 = (List) c22454Alu.A05;
                        list5 = (List) c22454Alu.A00;
                        list6 = (List) c22454Alu.A01;
                        str5 = c22454Alu.A06;
                        C24750yX.A0G(list, 1);
                        AbstractC22363AkO.A1V(list2, list3, list4, list5, list6);
                    } while (!c0wc.AH4(value, new C22454Alu(str4, str5, list, list2, list3, list4, list5, list6, true)));
                    C23896BPy c23896BPy = aiBotCreationViewModel.A07;
                    if (c23896BPy != null && (str6 = c23896BPy.A01) != null) {
                        lifecycleOwner = (LifecycleOwner) this.A01;
                        String str10 = this.A05;
                        C26186CWx c26186CWx = aiBotCreationViewModel.A08;
                        Context contextA00 = AiBotCreationViewModel.A00(aiBotCreationViewModel);
                        this.A02 = aiBotCreationViewModel;
                        this.A03 = lifecycleOwner;
                        this.A00 = 1;
                        objA0F = c26186CWx.A02.A0C(contextA00, c26186CWx.A00, str10, str6, this);
                        if (objA0F == c0ay3) {
                            return c0ay3;
                        }
                    }
                    return C0Es.A00;
                }
                if (i2 != 1) {
                    throw AnonymousClass001.A0N();
                }
                lifecycleOwner = (LifecycleOwner) this.A03;
                aiBotCreationViewModel = (AiBotCreationViewModel) this.A02;
                C0AX.A01(objA0F);
                C23959BSw c23959BSw = (C23959BSw) objA0F;
                C0WC c0wc2 = aiBotCreationViewModel.A0K;
                do {
                    value2 = c0wc2.getValue();
                    C23955BSs c23955BSs = (C23955BSs) c23959BSw.A01;
                    str7 = c23955BSs.A04;
                    list7 = (List) c23955BSs.A00;
                    list8 = (List) c23955BSs.A02;
                    arrayListA0g = AbstractC12100Xa.A0g(AbstractC12100Xa.A0e(list8, list7));
                    list9 = (List) c23955BSs.A01;
                    list10 = (List) c23955BSs.A03;
                    arrayListA0g2 = AbstractC12100Xa.A0g(AbstractC12100Xa.A0e(list10, list9));
                    z = c23959BSw.A06;
                    str8 = c23959BSw.A04;
                } while (!c0wc2.AH4(value2, new C22454Alu(str7, str8, list7, list8, list9, list10, arrayListA0g, arrayListA0g2, z)));
                C0WC c0wc3 = aiBotCreationViewModel.A0G;
                do {
                    value3 = c0wc3.getValue();
                    C22456Alw c22456Alw = (C22456Alw) value3;
                    if (c22456Alw != null) {
                        String str11 = c23959BSw.A02;
                        String str12 = c23959BSw.A05;
                        c22456AlwA00 = C22456Alw.A00(null, null, null, null, null, null, c22456Alw, str11, str11, null, null, null, str12, str12, str8, null, null, -98692, 1, z, false, false, false, false, false, false);
                    } else {
                        c22456AlwA00 = null;
                    }
                } while (!c0wc3.AH4(value3, c22456AlwA00));
                if (!z) {
                    aiBotCreationViewModel.A0K(lifecycleOwner);
                    String str13 = c23959BSw.A02;
                    if (str13 != null && C18N.A1X(C34781ei.A03(AbstractC22357AkI.A0P(aiBotCreationViewModel.A03), aiBotCreationViewModel.A02), 72341650291695002L)) {
                        C48c c48cA0A = C273418w.A0A(aiBotCreationViewModel.A05);
                        C28061Ce c28061Ce = AbstractC28041Cc.A0B;
                        c48cA0A.CkF(c28061Ce.A06("ugc_ai_bot_draft_persona_id"), str13);
                        c48cA0A.commit();
                        C48c c48cA0A2 = C273418w.A0A(aiBotCreationViewModel.A05);
                        c48cA0A2.CkB(c28061Ce.A06("ugc_ai_bot_draft_persona_id_store_timestamp"), C273418w.A01(aiBotCreationViewModel.A06));
                        c48cA0A2.commit();
                    }
                }
                return C0Es.A00;
            case 3:
                C0AY c0ay4 = C0AY.A02;
                int i3 = this.A00;
                if (i3 == 0) {
                    C0AX.A01(objA0F);
                    AvatarDetailActivityViewModel avatarDetailActivityViewModel = (AvatarDetailActivityViewModel) this.A04;
                    SendAvatarDetailMessage sendAvatarDetailMessage = (SendAvatarDetailMessage) C273418w.A0D(avatarDetailActivityViewModel.A09);
                    BTS bts = (BTS) this.A02;
                    String str14 = avatarDetailActivityViewModel.A0B.f3830id;
                    C24750yX.A0C(str14);
                    Message message = (Message) this.A01;
                    String str15 = this.A05;
                    FbUserSession fbUserSession = avatarDetailActivityViewModel.A00;
                    this.A00 = 1;
                    objA0F = AbstractC42681u7.A00(this, AbstractC22353AkE.A14(), new C29042Dm4(fbUserSession, bts, sendAvatarDetailMessage, message, str14, str15, null));
                    if (objA0F == c0ay4) {
                        return c0ay4;
                    }
                } else {
                    if (i3 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA0F);
                }
                AbstractC22352AkD.A1V(this.A03, objA0F);
                return C0Es.A00;
            case 4:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA0F);
                CPX cpx = (CPX) this.A03;
                C27613Cyc c27613Cyc = (C27613Cyc) this.A04;
                BaseFragment baseFragment = (BaseFragment) this.A01;
                View view = (View) this.A02;
                String str16 = this.A05;
                AbstractC93764aE.A13(baseFragment, cpx, view);
                Context contextRequireContext = baseFragment.requireContext();
                View viewFindViewWithTag = str16 != null ? view.findViewWithTag(str16) : null;
                if (cpx.equals(C3U.A00)) {
                    i = 2132029555;
                } else {
                    if (!cpx.equals(C3V.A00)) {
                        if (!(cpx instanceof C3T)) {
                            throw C18N.A16();
                        }
                        CPZ cpz = ((C3T) cpx).A00;
                        if (cpz instanceof C25676C3j) {
                            C24750yX.A0K(cpz, "null cannot be cast to non-null type com.facebook.messaging.encryptedbackups.restoreflow.utils.RestoreCtaAction.OpenFragment");
                            c27613Cyc.A01(baseFragment, ((C25676C3j) cpz).A00.key);
                        } else {
                            if (!(cpz instanceof C25677C3k)) {
                                throw C18N.A16();
                            }
                            GTB gtb = (GTB) C273418w.A0D(c27613Cyc.A04);
                            FbUserSession fbUserSession2 = c27613Cyc.A00;
                            C24750yX.A0K(cpz, "null cannot be cast to non-null type com.facebook.messaging.encryptedbackups.restoreflow.utils.RestoreCtaAction.OpenUrl");
                            gtb.A0B(contextRequireContext, ((C25677C3k) cpz).A00, fbUserSession2);
                        }
                        return C0Es.A00;
                    }
                    i = 2132029562;
                }
                String strA0t = C18N.A0t(contextRequireContext, i);
                if (view.getParent() != null) {
                    ((C93834aM) C273418w.A0D(c27613Cyc.A05)).A02(view, viewFindViewWithTag, AbstractC165627oS.A0o(c27613Cyc.A01), strA0t, -1);
                }
                return C0Es.A00;
            case 5:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA0F);
                Message messageA0K = ((A6P) AbstractC93744aC.A0c((Context) this.A01, 1, 69572)).A0K((FbUserSession) this.A02, null, "", this.A05);
                GDE gde = (GDE) this.A03;
                Context context2 = (Context) this.A01;
                NavigationTrigger navigationTrigger = (NavigationTrigger) this.A04;
                C18O.A1L(context2, 1, navigationTrigger);
                GDE.A00(context2, null, gde, messageA0K, navigationTrigger, "ShareType.forwardMetaAi", false);
                return C0Es.A00;
            case 6:
                C0AY c0ay5 = C0AY.A02;
                int i4 = this.A00;
                if (i4 == 0) {
                    C0AX.A01(objA0F);
                    NotesCustomAudienceParser notesCustomAudienceParser = (NotesCustomAudienceParser) AbstractC272018e.A05(82622);
                    List listA04 = AbstractC22352AkD.A0y(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1).A04(this.A05, 0);
                    if (listA04.isEmpty()) {
                        listA0t = C17700kr.A00;
                        String[] strArrA1b = C18N.A1b(listA0t, 0);
                        ImmutableList.Builder builder = ImmutableList.builder();
                        while (i < r3) {
                        }
                        C2QR c2qr = (C2QR) this.A04;
                        FbUserSession fbUserSession3 = c2qr.A03;
                        Context context3 = c2qr.A00;
                        ImmutableList immutableListA01 = C1C4.A01(builder);
                        this.A00 = 1;
                        objA0F = notesCustomAudienceParser.A00(context3, fbUserSession3, immutableListA01, this, true);
                        if (objA0F == c0ay5) {
                        }
                    } else {
                        ListIterator listIteratorA0z = AbstractC93744aC.A0z(listA04);
                        while (listIteratorA0z.hasPrevious()) {
                            if (C18P.A09(listIteratorA0z) != 0) {
                                listA0t = C18P.A0t(listA04, listIteratorA0z);
                                String[] strArrA1b2 = C18N.A1b(listA0t, 0);
                                ImmutableList.Builder builder2 = ImmutableList.builder();
                                for (String str17 : strArrA1b2) {
                                    builder2.add((Object) C18N.A0a(str17));
                                }
                                C2QR c2qr2 = (C2QR) this.A04;
                                FbUserSession fbUserSession32 = c2qr2.A03;
                                Context context32 = c2qr2.A00;
                                ImmutableList immutableListA012 = C1C4.A01(builder2);
                                this.A00 = 1;
                                objA0F = notesCustomAudienceParser.A00(context32, fbUserSession32, immutableListA012, this, true);
                                if (objA0F == c0ay5) {
                                    return c0ay5;
                                }
                            }
                        }
                        listA0t = C17700kr.A00;
                        String[] strArrA1b22 = C18N.A1b(listA0t, 0);
                        ImmutableList.Builder builder22 = ImmutableList.builder();
                        while (i < r3) {
                        }
                        C2QR c2qr22 = (C2QR) this.A04;
                        FbUserSession fbUserSession322 = c2qr22.A03;
                        Context context322 = c2qr22.A00;
                        ImmutableList immutableListA0122 = C1C4.A01(builder22);
                        this.A00 = 1;
                        objA0F = notesCustomAudienceParser.A00(context322, fbUserSession322, immutableListA0122, this, true);
                        if (objA0F == c0ay5) {
                        }
                    }
                } else {
                    if (i4 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA0F);
                }
                C03R c03r = (C03R) objA0F;
                C2QR.A07((EnumC56827SXp) this.A03, (C2QR) this.A04, (C35801gd) this.A01, (C81433qH) this.A02, c03r != null ? (String) c03r.first : null);
                return C0Es.A00;
            case 7:
                C0AY c0ay6 = C0AY.A02;
                int i5 = this.A00;
                if (i5 == 0) {
                    C0AX.A01(objA0F);
                    AnonymousClass473 anonymousClass473 = (AnonymousClass473) this.A02;
                    this.A00 = 1;
                    C42811uK c42811uKA0w = AbstractC22360AkL.A0w(this);
                    ((S0M) AbstractC29061Hl.A06(anonymousClass473, 66310)).A02(new DI8(c42811uKA0w, 0), null, null, "MG_PrivateSharingMetadata");
                    objA0F = c42811uKA0w.A0F();
                    if (objA0F == c0ay6) {
                        return c0ay6;
                    }
                } else {
                    if (i5 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA0F);
                }
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                String str18 = this.A05;
                C24750yX.A0G(str18, 0);
                graphQlQueryParamSetA0U.A06(TraceFieldType.VideoId, str18);
                C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(BN4.class, null, "VideoXMADeidentifiedQuery", null, "fbandroid", null, -1546785457, 1536, 3735277496L, 3735277496L, false, true));
                AbstractC93754aD.A1B(c84793wtA0F, false);
                C92434Tx.A00((C92434Tx) objA0F, c84793wtA0F);
                C273418w.A0J(D49.A00, new C28533DcN(this.A03, this.A04, 16), AbstractC119455kA.A00(AbstractC93744aC.A0T((FbUserSession) this.A02, c84793wtA0F)));
                return C0Es.A00;
            case 8:
                C0AY c0ay7 = C0AY.A02;
                int i6 = this.A00;
                if (i6 == 0) {
                    C0AX.A01(objA0F);
                    C23092Awy c23092Awy = (C23092Awy) this.A04;
                    C273418w.A0C(((C26927Clq) C273418w.A0D(c23092Awy.A00)).A00).markerPoint(481239365, "fetch_start");
                    ReshareStoryDetailsRepositoryImpl reshareStoryDetailsRepositoryImpl = (ReshareStoryDetailsRepositoryImpl) C273418w.A0D(c23092Awy.A01);
                    FbUserSession fbUserSession4 = (FbUserSession) this.A02;
                    Context context4 = (Context) this.A01;
                    String str19 = this.A05;
                    this.A00 = 1;
                    objA0F = reshareStoryDetailsRepositoryImpl.A01(context4, fbUserSession4, str19, this);
                    if (objA0F == c0ay7) {
                        return c0ay7;
                    }
                } else {
                    if (i6 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA0F);
                }
                AbstractC26039CPi abstractC26039CPi = (AbstractC26039CPi) objA0F;
                if (!(abstractC26039CPi instanceof C4V)) {
                    if (ResourceCoroutineExtKt.A01(abstractC26039CPi) == null) {
                        C273418w.A0C(((C26927Clq) C273418w.A0D(((C23092Awy) this.A04).A00)).A00).markerPoint(481239365, "data_parse_failure");
                        strA0Z = "Failed to parse story details: Empty data";
                    }
                    bq8 = (BQ8) ResourceCoroutineExtKt.A01(abstractC26039CPi);
                    if (bq8 != null) {
                        C26927Clq c26927Clq = (C26927Clq) C273418w.A0D(((C23092Awy) this.A04).A00);
                        C273418w.A0C(c26927Clq.A00).markerAnnotate(481239365, "reshareenabled", bq8.A04);
                        C273418w.A0C(c26927Clq.A00).markerAnnotate(481239365, "mediatype", bq8.A00.name());
                    }
                    ((Function1) this.A03).invoke(ResourceCoroutineExtKt.A01(abstractC26039CPi));
                    return C0Es.A00;
                }
                C26927Clq c26927Clq2 = (C26927Clq) C273418w.A0D(((C23092Awy) this.A04).A00);
                Throwable th = ((C4V) abstractC26039CPi).A01;
                String strValueOf = String.valueOf(th.getMessage());
                C24750yX.A0G(strValueOf, 0);
                C273418w.A0C(c26927Clq2.A00).markerPoint(481239365, C18M.A00(422));
                C273418w.A0C(c26927Clq2.A00).markerAnnotate(481239365, "error", strValueOf);
                strA0Z = AnonymousClass001.A0Z(th, "Failed to fetch story details: ", AnonymousClass001.A0k());
                C18960nH.A0E("MentionXMAReshareViewModel", strA0Z);
                bq8 = (BQ8) ResourceCoroutineExtKt.A01(abstractC26039CPi);
                if (bq8 != null) {
                }
                ((Function1) this.A03).invoke(ResourceCoroutineExtKt.A01(abstractC26039CPi));
                return C0Es.A00;
            case 9:
                c0ay = C0AY.A02;
                int i7 = this.A00;
                if (i7 != 0) {
                    if (i7 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA0F);
                    return C0Es.A00;
                }
                C0AX.A01(objA0F);
                AdvancedCryptoThreadOpener advancedCryptoThreadOpener = (AdvancedCryptoThreadOpener) this.A04;
                Context context5 = (Context) this.A01;
                ImmutableList immutableList2 = (ImmutableList) this.A03;
                String str20 = this.A05;
                EnumC28021Bz enumC28021Bz2 = (EnumC28021Bz) this.A02;
                this.A00 = 1;
                objA00 = advancedCryptoThreadOpener.A03(context5, enumC28021Bz2, immutableList2, str20, this);
                if (objA00 == c0ay) {
                    return c0ay;
                }
                return C0Es.A00;
            case 10:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA0F);
                try {
                    AdvancedCryptoThreadOpener advancedCryptoThreadOpener2 = (AdvancedCryptoThreadOpener) this.A04;
                    Number number = (Number) ((C1XT) C273418w.A0D(advancedCryptoThreadOpener2.A07)).A03().get();
                    if (number != null) {
                        iIntValue = number.intValue();
                        context = (Context) this.A01;
                        str3 = this.A05;
                        immutableList = (ImmutableList) this.A03;
                        enumC28021Bz = (EnumC28021Bz) this.A02;
                    } else {
                        context = (Context) this.A01;
                        str3 = this.A05;
                        immutableList = (ImmutableList) this.A03;
                        enumC28021Bz = (EnumC28021Bz) this.A02;
                        iIntValue = 25;
                    }
                    AdvancedCryptoThreadOpener.A02(context, advancedCryptoThreadOpener2, enumC28021Bz, immutableList, str3, iIntValue);
                } catch (Exception e) {
                    e.getMessage();
                    AdvancedCryptoThreadOpener.A02((Context) this.A01, (AdvancedCryptoThreadOpener) this.A04, (EnumC28021Bz) this.A02, (ImmutableList) this.A03, this.A05, 25);
                }
                return C0Es.A00;
            case 11:
                c0ay = C0AY.A02;
                int i8 = this.A00;
                if (i8 != 0) {
                    if (i8 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA0F);
                    return C0Es.A00;
                }
                C0AX.A01(objA0F);
                G5z g5z = (G5z) this.A04;
                C32787Fbn c32787Fbn = g5z.A04;
                if (c32787Fbn == null) {
                    C24750yX.A0O("graphQlSearchFetcher");
                    throw C0RU.createAndThrow();
                }
                Object obj2 = this.A03;
                Object obj3 = this.A01;
                String str21 = this.A05;
                HK9 hk9 = new HK9(obj3, g5z, this.A02, str21, 11);
                C24750yX.A0G(obj2, 0);
                C18B c18b = new C18B(new ServerGraphQLSearchDataSource$fetchGraphQLResults$requestJob$1$2((C31768EsK) this.A01, (G65) this.A02, g5z, str21, null), C0G6.A00(new C22684Apk(hk9, c32787Fbn, obj2, obj3, (InterfaceC09350Kg) null, 29, 42)));
                HH1 hh1 = new HH1((C31768EsK) this.A01, (G65) this.A02, g5z, str21);
                this.A00 = 1;
                objA00 = c18b.collect(hh1, this);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 12:
                C0AY c0ay8 = C0AY.A02;
                int i9 = this.A00;
                if (i9 == 0) {
                    C0AX.A01(objA0F);
                    grn = (GRN) this.A04;
                    C5I4 c5i4 = GRN.A02;
                    c48m = grn.A01;
                    str2 = this.A05;
                    this.A01 = c48m;
                    this.A02 = grn;
                    this.A03 = str2;
                    this.A00 = 1;
                    if (c48m.Bej(this) == c0ay8) {
                        return c0ay8;
                    }
                } else {
                    if (i9 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    str2 = (String) this.A03;
                    grn = (GRN) this.A02;
                    c48m = (C48M) this.A01;
                    C0AX.A01(objA0F);
                }
                try {
                    C28051Cd c28051CdA00 = GRN.A00(str2);
                    C48c c48cA0A3 = C273418w.A0A(grn.A00);
                    c48cA0A3.Co4(c28051CdA00);
                    c48cA0A3.commit();
                    return C0Es.A00;
                } finally {
                    c48m.DGa(null);
                }
            case 13:
                Object obj4 = C0AY.A02;
                int i10 = this.A00;
                try {
                    if (i10 == 0) {
                        C0AX.A01(objA0F);
                        grn2 = (GRN) this.A04;
                        C5I4 c5i42 = GRN.A02;
                        c48m2 = grn2.A01;
                        str9 = this.A05;
                        this.A01 = c48m2;
                        this.A02 = grn2;
                        this.A03 = str9;
                        this.A00 = 1;
                        if (c48m2.Bej(this) == obj4) {
                            return obj4;
                        }
                    } else {
                        if (i10 != 1) {
                            c48m2 = (C48M) this.A01;
                            try {
                                C0AX.A01(objA0F);
                                objA01 = C17700kr.A00;
                                c48m2.DGa(null);
                                return objA01;
                            } catch (Throwable th2) {
                                th = th2;
                                c48m2.DGa(null);
                                throw th;
                            }
                        }
                        str9 = (String) this.A03;
                        grn2 = (GRN) this.A02;
                        c48m2 = (C48M) this.A01;
                        C0AX.A01(objA0F);
                    }
                    String strBGH = C273418w.A0B(grn2.A00).BGH(GRN.A00(str9));
                    if (strBGH == null) {
                        C17700kr c17700kr = C17700kr.A00;
                        c48m2.DGa(null);
                        return c17700kr;
                    }
                    try {
                        objA01 = GRN.A01(strBGH);
                    } catch (Exception unused) {
                        this.A01 = c48m2;
                        this.A02 = null;
                        this.A03 = null;
                        this.A00 = 2;
                        Object objA002 = AbstractC42681u7.A00(this, AbstractC22353AkE.A14(), new C29050DmC(grn2, str9, (InterfaceC09350Kg) null, 12));
                        if (objA002 != obj4) {
                            objA002 = C0Es.A00;
                        }
                        if (objA002 == obj4) {
                            return obj4;
                        }
                    }
                    c48m2.DGa(null);
                    return objA01;
                } catch (Throwable th3) {
                    th = th3;
                    c48m2.DGa(null);
                    throw th;
                }
            case 14:
                C0AY c0ay9 = C0AY.A02;
                int i11 = this.A00;
                if (i11 == 0) {
                    C0AX.A01(objA0F);
                    function1 = (Function1) this.A03;
                    C104664vI c104664vI = (C104664vI) this.A04;
                    NGU nguA03 = c104664vI.A03();
                    EnumC46557MFk enumC46557MFk = (EnumC46557MFk) this.A02;
                    String str22 = this.A05;
                    this.A03 = function1;
                    this.A00 = 1;
                    objA0F = C104664vI.A00(nguA03, enumC46557MFk, c104664vI, str22, this);
                    if (objA0F == c0ay9) {
                        return c0ay9;
                    }
                } else {
                    if (i11 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    function1 = (Function1) this.A03;
                    C0AX.A01(objA0F);
                }
                function1.invoke(new BTP((OYk) this.A01, (C155817Qt) objA0F, this.A05));
                return C0Es.A00;
            case 15:
                c0ay = C0AY.A02;
                int i12 = this.A00;
                if (i12 != 0) {
                    if (i12 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA0F);
                    return C0Es.A00;
                }
                C0AX.A01(objA0F);
                InAppPurchasesPrefetchCache.Companion companion = InAppPurchasesPrefetchCache.A04;
                PurchaseHistoryControllerCoro purchaseHistoryControllerCoro = (PurchaseHistoryControllerCoro) this.A04;
                InAppPurchasesPrefetchCacheCoro inAppPurchasesPrefetchCacheCoro = purchaseHistoryControllerCoro.A03;
                String str23 = this.A05;
                PurchaseHistoryControllerCoro$queryTransactionHistory$1$1 purchaseHistoryControllerCoro$queryTransactionHistory$1$1 = new PurchaseHistoryControllerCoro$queryTransactionHistory$1$1((NGU) this.A01, (EnumC46557MFk) this.A03, purchaseHistoryControllerCoro, (Function1) this.A02);
                this.A00 = 1;
                objA00 = companion.A00(inAppPurchasesPrefetchCacheCoro, purchaseHistoryControllerCoro$queryTransactionHistory$1$1, str23, this);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case 16:
                C0AY c0ay10 = C0AY.A02;
                int i13 = this.A00;
                if (i13 == 0) {
                    C0AX.A01(objA0F);
                    C185548ny c185548nyB1D = ((A1D) this.A04).A05.B1D();
                    if (c185548nyB1D == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    String str24 = this.A05;
                    this.A00 = 1;
                    C185518nv c185518nv = c185548nyB1D.A01;
                    C42811uK c42811uKA0w2 = AbstractC22360AkL.A0w(this);
                    AbstractC184828mf.A02(str24, E2I.A00, E2J.A00, new C22428AlS(17, c42811uKA0w2, new C0BN(), AbstractC79973nY.A02(str24), c185518nv), LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
                    objA0F = c42811uKA0w2.A0F();
                    if (objA0F == c0ay10) {
                        return c0ay10;
                    }
                } else {
                    if (i13 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA0F);
                }
                BT1 bt1 = (BT1) objA0F;
                if (bt1 != null && (str = C8QV.A00((AbstractC186988qx) this.A01).localCallId) != null) {
                    EnumC78313kS enumC78313kS = EnumC78313kS.A1K;
                    String str25 = this.A05;
                    AbstractC78323kT.A00(enumC78313kS, null, str25, ((CallModel) this.A02).sharedCallId, C18O.A0x(AbstractC165597oP.A00(668), str));
                    A1D a1d = (A1D) this.A04;
                    AnonymousClass988 anonymousClass988 = a1d.A06;
                    Context context6 = a1d.A03;
                    Notification notificationA04 = anonymousClass988.A04(context6, bt1, (AbstractC186988qx) this.A03, str, str25);
                    if (notificationA04 != null) {
                        C55322dd c55322dd = new C55322dd(context6);
                        if (a1d.A05.B1D() == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        c55322dd.A01(null, 20037, notificationA04);
                        ConnectFunnel.CProxy.markPoint(str25, 20, null);
                        Map mapA0y = AbstractC93754aD.A0y(AbstractC22352AkD.A0k(30), String.valueOf(!AbstractC185878ou.A00(context6, r6)), AbstractC22357AkI.A14(AbstractC22352AkD.A0k(29), AbstractC185878ou.A01(context6, anonymousClass988.A07())));
                        Map mapA0x = C18O.A0x(AbstractC22352AkD.A0k(16), false);
                        C24750yX.A0G(str25, 0);
                        ConnectFunnel.CProxy.annotateMultipleTyped(str25, mapA0y, mapA0x, null);
                    }
                }
                return C0Es.A00;
            case 17:
                C0AY c0ay11 = C0AY.A02;
                int i14 = this.A00;
                if (i14 == 0) {
                    C0AX.A01(objA0F);
                    Context context7 = ((C137236bs) this.A01).A00;
                    AnonymousClass473 anonymousClass4732 = (AnonymousClass473) this.A02;
                    Uri uri = (Uri) this.A04;
                    File fileA01 = ((N22) AbstractC29061Hl.A06(anonymousClass4732, 114893)).A01("topsheet", ".tmp");
                    C2AH c2ahA01 = C2AA.A01(new C28510Dc0((Function1) new C22393Akt(29, context7, fileA01), 18), ((C41873Jqt) AbstractC272018e.A05(114956)).A02(context7, uri, fileA01));
                    C24750yX.A0C(c2ahA01);
                    this.A00 = 1;
                    objA0F = AbstractC46997MZt.A00(c2ahA01, this);
                    if (objA0F == c0ay11) {
                        return c0ay11;
                    }
                } else {
                    if (i14 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA0F);
                }
                AbstractC187598s8 abstractC187598s8 = (AbstractC187598s8) objA0F;
                C137236bs c137236bs = (C137236bs) this.A01;
                CharSequence charSequence = (CharSequence) this.A03;
                String str26 = this.A05;
                String strA0j = abstractC187598s8.A0A;
                if (strA0j == null) {
                    strA0j = AbstractC93744aC.A0j();
                    abstractC187598s8.A0A = strA0j;
                }
                AnonymousClass813 anonymousClass813 = new AnonymousClass813();
                anonymousClass813.A03("image");
                anonymousClass813.A04(str26);
                AbstractC93764aE.A0z(c137236bs, anonymousClass813, strA0j);
                AbstractC167517se.A02(c137236bs, AbstractC22362AkN.A0p(C1298569k.A00, new C186288pk(charSequence, 2), abstractC187598s8));
                return C0Es.A00;
            case 18:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA0F);
                C4D0 c4d0 = (C4D0) this.A03;
                List list11 = (List) this.A02;
                String str27 = this.A05;
                C37453Hqx c37453Hqx = (C37453Hqx) this.A04;
                Object obj5 = this.A01;
                int i15 = 0;
                for (Object obj6 : list11) {
                    int i16 = i15 + 1;
                    if (i15 < 0) {
                        AbstractC16250gj.A1L();
                        throw C0RU.createAndThrow();
                    }
                    String str28 = (String) obj6;
                    EnumC39826IvX enumC39826IvX = EnumC39826IvX.A04;
                    ImagineEditCanvasParams imagineEditCanvasParams = c37453Hqx.A04;
                    EditCanvasMediaParams editCanvasMediaParams = imagineEditCanvasParams.A02;
                    Integer num = editCanvasMediaParams.A04;
                    Integer num2 = editCanvasMediaParams.A02;
                    c37453Hqx.A03.A07(new C41763Jn8(C42852KNx.A00, null, new ImagineGeneratedMedia(enumC39826IvX, EnumC40013Iyc.A02, null, null, null, null, str28, "", str27, null, null, null, null, null, null, null, null, imagineEditCanvasParams.A08, AnonymousClass001.A0t(), (num == null || num2 == null) ? ImagineNetworkService.A0B : C18N.A17(num, num2), false, false), null, str27, AnonymousClass001.A1N(i15)), AbstractC22352AkD.A0k(i15));
                    AbstractC42681u7.A01(C0RG.A00, C0AR.A00, new C43325KdS(obj5, c37453Hqx, str28, null, i15, 3), c4d0);
                    i15 = i16;
                }
                return C0Es.A00;
            default:
                c0ay = C0AY.A02;
                int i17 = this.A00;
                if (i17 != 0) {
                    if (i17 == 1) {
                        C0AX.A01(objA0F);
                    }
                    C0AX.A01(objA0F);
                    return C0Es.A00;
                }
                C0AX.A01(objA0F);
                MEmuDataRepository mEmuDataRepository = (MEmuDataRepository) this.A04;
                String str29 = this.A05;
                C41749Jmu c41749Jmu = (C41749Jmu) this.A02;
                String str30 = (String) ((C03G) this.A03).element;
                this.A00 = 1;
                objA0F = MEmuDataRepository.A00(mEmuDataRepository, c41749Jmu, str29, str30, this);
                if (objA0F == c0ay) {
                    return c0ay;
                }
                MEmuDataRepository mEmuDataRepository2 = (MEmuDataRepository) this.A04;
                String str31 = this.A05;
                ArrayList arrayListA0g3 = AbstractC12100Xa.A0g(mEmuDataRepository2.A02);
                Iterator it = arrayListA0g3.iterator();
                int i18 = 0;
                while (true) {
                    if (it.hasNext()) {
                        InterfaceC44174KsI interfaceC44174KsI = (InterfaceC44174KsI) it.next();
                        if (!(interfaceC44174KsI instanceof KNA) || !C24750yX.areEqual(((KNA) interfaceC44174KsI).A00, str31)) {
                            i18++;
                        } else if (i18 >= 0) {
                            arrayListA0g3.set(i18, objA0F);
                        }
                    }
                }
                List listA0m = AbstractC12100Xa.A0m(arrayListA0g3);
                mEmuDataRepository2.A02 = listA0m;
                InterfaceC89424Fb interfaceC89424Fb = (InterfaceC89424Fb) this.A01;
                this.A00 = 2;
                objA00 = interfaceC89424Fb.Cuo(listA0m, this);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29050DmC(Object obj, Object obj2, Object obj3, Object obj4, String str, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f1470$t = i;
        this.A01 = obj;
        this.A02 = obj2;
        this.A05 = str;
        this.A03 = obj3;
        this.A04 = obj4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29050DmC(LifecycleOwner lifecycleOwner, AiBotCreationViewModel aiBotCreationViewModel, String str, InterfaceC09350Kg interfaceC09350Kg) {
        super(2, interfaceC09350Kg);
        this.f1470$t = 2;
        this.A04 = aiBotCreationViewModel;
        this.A01 = lifecycleOwner;
        this.A05 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29050DmC(GRN grn, String str, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f1470$t = i;
        this.A04 = grn;
        this.A05 = str;
    }
}
