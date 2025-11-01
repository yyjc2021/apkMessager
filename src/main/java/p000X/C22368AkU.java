package p000X;

import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactEntryModel;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.graphservice.interfaces.GraphQLService;
import com.facebook.graphservice.interfaces.PaginableList;
import com.facebook.messaging.aibot.plugins.core.search.decoration.AISearchXmaDecoration;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.messaging.communitymessaging.pausechat.fragment.PauseDurationController;
import com.facebook.messaging.communitymessaging.pausechat.fragment.PauseReasonController;
import com.facebook.messaging.inboxsubtabs.plugins.subtabs.itemviewbinder.InboxSubtabsItemViewBinderImplementation;
import com.facebook.messaging.lockchat.auth.AuthLockChatState;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.writewithai.event.WriteWithAiEntryPointEvent;
import com.facebook.messaging.msys.thread.writewithai.event.WriteWithAiUndoEditEvent;
import com.facebook.messaging.msys.thread.writewithai.event.WriteWithAiUndoLoggingEvent;
import com.facebook.messaging.sharedalbum.model.MediaResourceList;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.forward.event.ForwardMessageEvent;
import com.fbpay.w3c.CardDetails;
import com.google.common.util.concurrent.SettableFuture;
import com.mapbox.mapboxsdk.C0424R;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.AkU */
/* loaded from: classes6.dex */
public final class C22368AkU extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f853$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22368AkU(C479229a c479229a, C57162hE c57162hE, C2JG c2jg, C25195Bs0 c25195Bs0, int i) {
        super(0);
        this.f853$t = i;
        if (11 - i != 0) {
            this.A01 = c2jg;
            this.A03 = c25195Bs0;
            this.A02 = c479229a;
            this.A00 = c57162hE;
        } else {
            this.A02 = c2jg;
            this.A03 = c25195Bs0;
            this.A00 = c479229a;
            this.A01 = c57162hE;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A00(C22368AkU c22368AkU) {
        boolean z;
        C24588BiD c24588BiD = (C24588BiD) c22368AkU.A03;
        BQ7 bq7 = c24588BiD.A03.A00;
        boolean z2 = bq7.A03;
        if (!bq7.A04) {
            Object objA06 = AbstractC29061Hl.A06(c24588BiD.A02, 82847);
            C27756D2r c27756D2r = (C27756D2r) objA06;
            BR0 br0 = c24588BiD.A03;
            boolean z3 = br0.A01;
            long j = c24588BiD.A00;
            if (z3) {
                synchronized (objA06) {
                    C27756D2r.A00(c27756D2r, j, (short) 3);
                }
            } else {
                boolean z4 = br0.A00.A03;
                synchronized (objA06) {
                    String str = z4 ? "true" : "false";
                    Integer num = (Integer) c27756D2r.A01.get(Long.valueOf(j));
                    if (num != null) {
                        C273418w.A0C(c27756D2r.A00).markerAnnotate(499056641, num.intValue(), "has_highlights_data", str);
                    }
                    C27756D2r.A00(c27756D2r, j, (short) 2);
                }
            }
        }
        long j2 = c24588BiD.A00;
        C1075453g c1075453g = (C1075453g) c22368AkU.A01;
        Number number = (Number) AbstractC22352AkD.A0m(c1075453g);
        if (number != null) {
            z = j2 != number.longValue();
        }
        if (z2) {
            C1075453g c1075453g2 = (C1075453g) c22368AkU.A00;
            if (!AbstractC22360AkL.A1X(c1075453g2) || z) {
                c1075453g2.A00();
                AbstractC29061Hl.A06(c24588BiD.A02, 82848);
                CO8 co8 = CO8.A0R;
                Map mapA0x = C18O.A0x("fb_content_highlights_rendered", ConstantsKt.CAMERA_ID_BACK);
                String strA00 = C18M.A00(342);
                C56332fO c56332fO = new C56332fO(C18O.A0A(AbstractC93754aD.A0K(), "c4g_engagement"), 19);
                if (C0JZ.A00(c56332fO)) {
                    c56332fO.A0C("action", "impression");
                    AbstractC22352AkD.A1B(c56332fO, strA00);
                    c56332fO.A0C(Property.SYMBOL_Z_ORDER_SOURCE, "channel_item");
                    c56332fO.A0C("surface", "channels_list");
                    c56332fO.A08(co8, "parent_surface");
                    c56332fO.A00.A6Z("client_extras", mapA0x);
                    c56332fO.Beo();
                }
            }
        } else if (z) {
            ((C1075453g) c22368AkU.A00).A01(false);
        }
        c1075453g.A01(Long.valueOf(j2));
        return AbstractC165627oS.A0S(14);
    }

    public static Object A01(C22368AkU c22368AkU) {
        EnumC34131dQ enumC34131dQ;
        int i;
        C24791BlU c24791BlU = (C24791BlU) c22368AkU.A03;
        C479229a c479229a = (C479229a) c22368AkU.A02;
        C45761zk c45761zk = (C45761zk) c22368AkU.A00;
        Object obj = c22368AkU.A01;
        int iOrdinal = c24791BlU.A02.ordinal();
        if (iOrdinal == 0) {
            return null;
        }
        if (iOrdinal == 1) {
            enumC34131dQ = EnumC34131dQ.A0l;
            i = 2132033624;
        } else {
            if (iOrdinal != 2) {
                throw C18N.A16();
            }
            enumC34131dQ = EnumC34131dQ.A6G;
            i = 2132031829;
        }
        boolean z = c24791BlU.A09;
        int iAk7 = z ? c24791BlU.A03.Ak7() : c24791BlU.A00;
        C2GG c2ggA05 = C2GF.A05(c479229a.A06);
        C29Y c29y = C29X.A02;
        C28u c28u = C28u.CENTER;
        Integer num = C0RG.A00;
        C29X c29xA01 = C61692qy.A01(null, num, c28u, 1);
        Integer num2 = C0RG.A0F;
        Boolean boolValueOf = Boolean.valueOf(!z);
        AbstractC22361AkM.A1D(c2ggA05, C61692qy.A01(AbstractC165647oU.A0P(C61692qy.A01(c29xA01, num2, boolValueOf, 2), num, 0, AbstractC22357AkI.A0A()), C0RG.A01, boolValueOf, 2), C0RG.A1G, obj, 2);
        c2ggA05.A2P(iAk7);
        AbstractC165607oQ.A1M(c2ggA05);
        c2ggA05.A17(i);
        AbstractC165617oR.A16(c2ggA05, enumC34131dQ, c45761zk);
        return AbstractC22352AkD.A0E(c2ggA05);
    }

    public static Object A02(C22368AkU c22368AkU) {
        C84883x4 c84883x4 = (C84883x4) C272118f.A01(81950);
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        C38463IMi c38463IMi = (C38463IMi) c22368AkU.A03;
        boolean zA1V = AbstractC22360AkL.A1V(graphQlQueryParamSetA0U, c38463IMi.A02);
        graphQlQueryParamSetA0U.A01(c84883x4.A00(), "nt_context");
        graphQlQueryParamSetA0U.A04("enable_horizon_worlds", Boolean.valueOf(c38463IMi.A03));
        graphQlQueryParamSetA0U.A04("show_horizon_worlds_first", Boolean.valueOf(c38463IMi.A04));
        C84783ws c84783ws = new C84783ws(BCQ.class, null, "GamesDiscoveryListBloksComponentQuery", null, "fbandroid", null, -334027164, zA1V ? 1 : 0, 3343959282L, 3343959282L, zA1V, true);
        c84783ws.A00 = graphQlQueryParamSetA0U;
        C1F6 c1f6 = new C1F6();
        c1f6.A08(-338181066);
        c1f6.build();
        SettableFuture settableFutureA0k = AbstractC22360AkL.A0k(c38463IMi.A00, AbstractC22354AkF.A07(c84783ws));
        Executor executorA1F = AbstractC93734aB.A1F(16437);
        Object obj = c22368AkU.A01;
        Object obj2 = c22368AkU.A00;
        C1E6.A0E(new C28533DcN(obj2, obj, 12), settableFutureA0k, executorA1F);
        return AbstractC22352AkD.A0K(new C29678DwX(35, obj, obj2));
    }

    public static Object A03(C22368AkU c22368AkU) {
        EnumC34131dQ enumC34131dQ;
        int i;
        C24622Bil c24622Bil = (C24622Bil) c22368AkU.A03;
        C479229a c479229a = (C479229a) c22368AkU.A02;
        C45761zk c45761zk = (C45761zk) c22368AkU.A00;
        Object obj = c22368AkU.A01;
        int iOrdinal = c24622Bil.A01.ordinal();
        if (iOrdinal == 0) {
            return null;
        }
        if (iOrdinal == 1) {
            enumC34131dQ = EnumC34131dQ.A0l;
            i = 2132033624;
        } else {
            if (iOrdinal != 2) {
                throw C18N.A16();
            }
            enumC34131dQ = EnumC34131dQ.A6G;
            i = 2132031829;
        }
        boolean z = c24622Bil.A05;
        MigColorScheme migColorScheme = c24622Bil.A03;
        int iAsk = z ? migColorScheme.Ask() : migColorScheme.AWt();
        C2GG c2ggA05 = C2GF.A05(c479229a.A06);
        C29Y c29y = C29X.A02;
        C29X c29xA01 = C61692qy.A01(null, C0RG.A00, C28u.CENTER, 1);
        Integer num = C0RG.A0F;
        Boolean boolValueOf = Boolean.valueOf(!z);
        AbstractC22361AkM.A1D(c2ggA05, C61692qy.A01(C61692qy.A01(c29xA01, num, boolValueOf, 2), C0RG.A01, boolValueOf, 2), C0RG.A1G, obj, 2);
        c2ggA05.A2P(iAsk);
        AbstractC165607oQ.A1M(c2ggA05);
        c2ggA05.A17(i);
        AbstractC165617oR.A16(c2ggA05, enumC34131dQ, c45761zk);
        return AbstractC22352AkD.A0E(c2ggA05);
    }

    public static Object A04(C22368AkU c22368AkU) {
        C24609BiY c24609BiY = (C24609BiY) c22368AkU.A03;
        PaginableList paginableList = (PaginableList) c22368AkU.A01;
        PaginableList paginableList2 = (PaginableList) c22368AkU.A00;
        FbUserSession fbUserSession = c24609BiY.A00;
        C24750yX.A0G(fbUserSession, 1);
        C29931Lm c29931LmA0L = AbstractC93734aB.A0L(fbUserSession, 131257);
        if (!paginableList.hasNextPage || paginableList.isLoadingNext) {
            if (paginableList2 != null && paginableList2.hasNextPage && !paginableList2.isLoadingNext) {
                GraphQLService graphQLService = (GraphQLService) c29931LmA0L.get();
                Executor executorA1F = AbstractC93734aB.A1F(16437);
                C48022MsF c48022MsF = new C48022MsF();
                c48022MsF.A01 = 6;
                c48022MsF.A02 = new DJ3(0);
                paginableList2.loadNextPageWithService(graphQLService, c48022MsF, executorA1F);
            }
            return C0Es.A00;
        }
        GraphQLService graphQLService2 = (GraphQLService) c29931LmA0L.get();
        Executor executorA1F2 = AbstractC93734aB.A1F(16437);
        C48022MsF c48022MsF2 = new C48022MsF();
        c48022MsF2.A01 = 6;
        c48022MsF2.A02 = new DJ3(0);
        paginableList.loadNextPageWithService(graphQLService2, c48022MsF2, executorA1F2);
        return C0Es.A00;
    }

    public static Object A05(C22368AkU c22368AkU) {
        C1075453g c1075453g = (C1075453g) c22368AkU.A00;
        InterfaceC44551KyX interfaceC44551KyX = (InterfaceC44551KyX) AbstractC22352AkD.A0m(c1075453g);
        if (interfaceC44551KyX != null) {
            interfaceC44551KyX.cancel();
        }
        C24792BlV c24792BlV = (C24792BlV) c22368AkU.A03;
        InterfaceC30086E7x interfaceC30086E7x = c24792BlV.A06;
        if (!(interfaceC30086E7x instanceof BVs)) {
            c1075453g.A01(null);
            return null;
        }
        float f = ((BVs) interfaceC30086E7x).A00;
        C45441zC c45441zC = c24792BlV.A01;
        if (C18N.A00(c45441zC.A00) == f) {
            InterfaceC30087E7y interfaceC30087E7y = c24792BlV.A07;
            if (interfaceC30087E7y == null) {
                return null;
            }
            interfaceC30087E7y.Bwg(((C479229a) c22368AkU.A02).A06);
            return null;
        }
        c1075453g.A01(C27842D9h.A00(c45441zC, new DJG((C479229a) c22368AkU.A02, c24792BlV), (C27093Cok) c22368AkU.A01, new C187458rp(c24792BlV, 46), f));
        InterfaceC44551KyX interfaceC44551KyX2 = (InterfaceC44551KyX) AbstractC22352AkD.A0m(c1075453g);
        if (interfaceC44551KyX2 != null) {
            interfaceC44551KyX2.start();
        }
        return AbstractC22352AkD.A0K(C22415AlF.A00(c1075453g, 12));
    }

    public static Object A06(C22368AkU c22368AkU) {
        Community community = (Community) c22368AkU.A00;
        C24750yX.A0G(community, 0);
        C48562By c48562By = new C48562By();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("community", community);
        c48562By.setArguments(bundleA0G);
        ((InterfaceC875145m) c22368AkU.A02).CqG(c48562By, C18M.A00(147));
        ((D4P) c22368AkU.A01).A02("take_photo", AbstractC22357AkI.A0B(community), AbstractC22358AkJ.A09(community), AbstractC22358AkJ.A0B((User) c22368AkU.A03), true);
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:148:0x01f9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A07(C22368AkU c22368AkU, int i) {
        C5w7 c5w7;
        FbUserSession fbUserSession;
        Message message;
        Context context;
        String str;
        C45251ym c45251ym;
        C873844v c873844v;
        List list;
        InterfaceC88834Ce interfaceC88834Ce;
        C26738Cil c26738Cil;
        NG9 ng9;
        EnumC99524kr enumC99524kr;
        switch (i) {
            case 0:
                return new CFU((IQP) c22368AkU.A03, (C273418w) c22368AkU.A02, (C2JG) c22368AkU.A00, (PlayerOrigin) c22368AkU.A01);
            case 1:
            case 17:
            case 19:
            default:
                c5w7 = (C5w7) AbstractC165617oR.A0o(c22368AkU.A02);
                fbUserSession = (FbUserSession) c22368AkU.A01;
                message = ((AISearchXmaDecoration) c22368AkU.A03).A02.A03;
                C24750yX.A0B(message);
                context = ((C41681s6) c22368AkU.A00).A0C;
                str = "cta_2";
                c5w7.A0L(context, fbUserSession, message, null, str);
                return C0Es.A00;
            case 2:
                ng9 = (NG9) c22368AkU.A00;
                Integer num = C0RG.A01;
                enumC99524kr = EnumC99524kr.A04;
                BTK btk = new BTK(enumC99524kr, num, C0RG.A00);
                BTP btp = (BTP) c22368AkU.A02;
                AbstractC47034MbE.A00(ng9, btk, btp);
                NNj.A03(ng9, btp);
                Mb3.A00((ContactEntryModel) c22368AkU.A01, ng9, btp, (CardDetails) c22368AkU.A03);
                NMU.A03(ng9.A07, enumC99524kr);
                return C0Es.A00;
            case 3:
                ng9 = (NG9) c22368AkU.A00;
                Integer num2 = C0RG.A01;
                enumC99524kr = EnumC99524kr.A06;
                BTK btk2 = new BTK(enumC99524kr, num2, C0RG.A00);
                BTP btp2 = (BTP) c22368AkU.A02;
                AbstractC47034MbE.A00(ng9, btk2, btp2);
                NNj.A03(ng9, btp2);
                NHC.A00((ContactEntryModel) c22368AkU.A01, ng9, btp2, (CardDetails) c22368AkU.A03);
                NMU.A03(ng9.A07, enumC99524kr);
                return C0Es.A00;
            case 4:
                C479229a c479229a = (C479229a) c22368AkU.A02;
                C24874Bmp c24874Bmp = (C24874Bmp) c22368AkU.A03;
                C2JG c2jg = (C2JG) c22368AkU.A00;
                Function0 function0 = (Function0) c22368AkU.A01;
                C41681s6 c41681s6 = c479229a.A06;
                C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
                NG9 ng92 = c24874Bmp.A00;
                c2h4A0V.A00(new C38516IOj(ng92, function0, AbstractC165627oS.A1Y(c2jg)));
                if (AbstractC165627oS.A1Y(c2jg)) {
                    c2h4A0V.A00(new C46144Lry(ng92));
                }
                return C2H5.A03(c41681s6, c2h4A0V);
            case 5:
                Object value = ((LiveData) c22368AkU.A00).getValue();
                Object value2 = ((LiveData) c22368AkU.A01).getValue();
                if (value != null && value2 != null) {
                    ((LiveData) c22368AkU.A02).setValue(((Function2) c22368AkU.A03).invoke(value, value2));
                }
                return C0Es.A00;
            case 6:
                C273418w.A0G(((B6Q) ((JWR) c22368AkU.A03)).A00);
                C065606s.A07(C06q.A05, ((KQB) c22368AkU.A02).A00());
                throw AnonymousClass001.A0R("sessionId");
            case 7:
                C45441zC c45441zC = (C45441zC) c22368AkU.A02;
                if (c45441zC != null) {
                    C27429Cuw c27429Cuw = (C27429Cuw) c22368AkU.A00;
                    if (c27429Cuw != null && (c26738Cil = c27429Cuw.A00) != null) {
                        c26738Cil.A00.invoke();
                    }
                    C03G c03g = (C03G) c22368AkU.A03;
                    Object obj = c03g.element;
                    if (obj != null) {
                        c45441zC.A01.remove(obj);
                    }
                    c03g.element = null;
                }
                return C0Es.A00;
            case 8:
                c45251ym = (C45251ym) c22368AkU.A02;
                c873844v = (C873844v) c22368AkU.A01;
                list = (List) c22368AkU.A00;
                interfaceC88834Ce = ((C52202Sz) c22368AkU.A03).A0A;
                C2TZ.A04(interfaceC88834Ce, c873844v, c45251ym, list);
                return C0Es.A00;
            case 9:
                AnonymousClass461 anonymousClass461 = (AnonymousClass461) c22368AkU.A01;
                int iAUL = anonymousClass461.AUL();
                int iAUP = anonymousClass461.AUP();
                boolean zA1b = AbstractC165607oQ.A1b(((C42317K2w) ((BTS) c22368AkU.A00).A01).A01);
                Function0 function02 = (Function0) c22368AkU.A02;
                C08R c08r = (C08R) c22368AkU.A03;
                if (zA1b && function02 != null) {
                    function02.invoke();
                }
                if (c08r != null) {
                    c08r.invoke(Boolean.valueOf(zA1b), AnonymousClass001.A0K(), Long.valueOf(SystemClock.uptimeMillis()), Integer.valueOf(iAUL), Integer.valueOf(iAUP));
                }
                return C0Es.A00;
            case 10:
                c45251ym = (C45251ym) c22368AkU.A03;
                c873844v = (C873844v) c22368AkU.A02;
                list = (List) c22368AkU.A01;
                interfaceC88834Ce = (InterfaceC88834Ce) c22368AkU.A00;
                C2TZ.A04(interfaceC88834Ce, c873844v, c45251ym, list);
                return C0Es.A00;
            case 11:
                C2JG c2jg2 = (C2JG) c22368AkU.A02;
                C25195Bs0 c25195Bs0 = (C25195Bs0) c22368AkU.A03;
                c2jg2.A03(c25195Bs0.A06);
                AnonymousClass001.A09().post(new RunnableC28784Dgj((C479229a) c22368AkU.A00, (C57162hE) c22368AkU.A01, c25195Bs0));
                return null;
            case 12:
                C2JG c2jg3 = (C2JG) c22368AkU.A01;
                C25195Bs0 c25195Bs02 = (C25195Bs0) c22368AkU.A03;
                c2jg3.A03(c25195Bs02.A04);
                AnonymousClass001.A09().post(new RunnableC28785Dgk((C479229a) c22368AkU.A02, (C57162hE) c22368AkU.A00, c25195Bs02));
                return null;
            case 13:
                C23341B4m c23341B4m = (C23341B4m) c22368AkU.A03;
                C27862DAx c27862DAxA0N = AbstractC22357AkI.A0N(c23341B4m.A0Y);
                C2ON c2onA01 = C23341B4m.A01(c23341B4m);
                String str2 = ((BRU) c22368AkU.A00).A0B;
                Integer num3 = C23341B4m.A04(c23341B4m).A09;
                String strA02 = C27840D9e.A02(c23341B4m);
                boolean zA1Y = AbstractC22357AkI.A1Y(num3);
                C27862DAx.A06(c2onA01, c27862DAxA0N, Long.valueOf(C27862DAx.A02(str2)), "header_more_menu_sheet_share_ai_clicked", strA02, C27862DAx.A04(zA1Y, zA1Y, zA1Y), AbstractC27678Czn.A01(num3));
                BRU bru = ((C23938BRp) c22368AkU.A01).A02;
                if (C24750yX.areEqual(c22368AkU.A02, bru != null ? bru.A07 : null) && bru != null) {
                    C23109AxG c23109AxGA04 = C23341B4m.A04(c23341B4m);
                    C2ON c2onA012 = C23341B4m.A01(c23341B4m);
                    String str3 = bru.A0B;
                    String str4 = bru.A08;
                    if (str3 != null) {
                        C34202GCf c34202GCf = (C34202GCf) AbstractC93744aC.A0a(101328);
                        FbUserSession fbUserSession2 = c23109AxGA04.A02;
                        Context context2 = c23109AxGA04.A01;
                        C1CP c1cpA0g = AbstractC22352AkD.A0g();
                        ThreadKey threadKey = bru.A07;
                        c1cpA0g.A04(threadKey != null ? AbstractC165617oR.A0r(threadKey.A02) : null);
                        c1cpA0g.A20 = true;
                        String str5 = bru.A0A;
                        if (str5 == null) {
                            str5 = "";
                        }
                        c1cpA0g.A0S = new Name(str5);
                        c1cpA0g.A1U = String.valueOf(bru.A01);
                        User user = new User(c1cpA0g);
                        BTM btm = bru.A05;
                        String str6 = btm.A02;
                        if (str6 == null) {
                            str6 = "";
                        }
                        String str7 = btm.A03;
                        String str8 = bru.A0E;
                        String str9 = str8 != null ? str8 : "";
                        boolean zA1W = C18O.A1W(bru.A03, EnumC25989CMj.IS_PARODY_AND_ACKNOWLEDGED);
                        if (bru.A04 == EnumC25990CMk.YES) {
                            C273418w.A0G(c23109AxGA04.A03);
                            boolean z = C18N.A1X(C1CO.A05(fbUserSession2), 72340890082941057L);
                            if (c2onA012 == null) {
                                c2onA012 = C2ON.A0B;
                            }
                            c34202GCf.A01(context2, c2onA012, fbUserSession2, user, str3, str6, str7, str9, zA1W, z);
                        }
                    } else if (str4 != null) {
                        ((G6H) AbstractC93744aC.A0a(82616)).A00(c23109AxGA04.A01, c23109AxGA04.A02, str4, bru.A0A, String.valueOf(bru.A01), bru.A0D);
                    }
                }
                return C0Es.A00;
            case 14:
                C22367AkT c22367AkT = (C22367AkT) c22368AkU.A03;
                InterfaceC09800Mt[] interfaceC09800MtArr = C22367AkT.A09;
                ((C27641CzB) C273418w.A0D(c22367AkT.A06)).A01((Context) c22368AkU.A01, "AI_STUDIO_IMAGE_UPLOAD_NUX_CONSENT");
                InterfaceC875145m interfaceC875145m = (InterfaceC875145m) c22368AkU.A00;
                C24750yX.A0G(interfaceC875145m, 1);
                AbstractC22352AkD.A18(new B5Y(), interfaceC875145m, B5Y.__redex_internal_original_name);
                return C0Es.A00;
            case 15:
                C143036mS.A04((C143036mS) c22368AkU.A03).A0F((FbUserSession) c22368AkU.A00, (EnumC170477xf) c22368AkU.A02);
                AbstractC165617oR.A1Z((Function1) c22368AkU.A01, false);
                return C0Es.A00;
            case 16:
            case 18:
                c5w7 = (C5w7) AbstractC165617oR.A0o(c22368AkU.A02);
                fbUserSession = (FbUserSession) c22368AkU.A01;
                message = ((AISearchXmaDecoration) c22368AkU.A03).A02.A03;
                C24750yX.A0B(message);
                context = ((C41681s6) c22368AkU.A00).A0C;
                str = "cta_1";
                c5w7.A0L(context, fbUserSession, message, null, str);
                return C0Es.A00;
            case 20:
                AbstractC42681u7.A02(null, null, new C22938AuA(c22368AkU.A03, c22368AkU.A00, c22368AkU.A02, (InterfaceC09350Kg) null, 26), LifecycleOwnerKt.getLifecycleScope((LifecycleOwner) c22368AkU.A01), 3);
                return C0Es.A00;
            case 21:
                if (AbstractC22352AkD.A0n(c22368AkU.A01) != null) {
                    C25169Bra c25169Bra = (C25169Bra) c22368AkU.A03;
                    Context contextA09 = AbstractC165617oR.A09(c22368AkU.A02);
                    String str10 = c25169Bra.A03;
                    if (C18N.A1X(C1CO.A0A(c25169Bra.A00), 36326468317371507L)) {
                        D8w.A00.A02(contextA09, str10, "profile_coin_flip", "coin_flip_click");
                    }
                }
                return C0Es.A00;
            case 22:
                C21082A5y.A01((Context) c22368AkU.A00, (FbUserSession) c22368AkU.A01, (ThreadKey) c22368AkU.A02, AbstractC76793hO.A00(140));
                return C0Es.A00;
            case 23:
                D8U.A01((C0X0) c22368AkU.A00, (D8U) c22368AkU.A03, (CL6) c22368AkU.A01);
                return C0Es.A00;
        }
    }

    private final void A08() {
        ComposerEvent writeWithAiEntryPointEvent;
        boolean z = ((AnonymousClass710) this.A03).A08;
        C137236bs c137236bs = (C137236bs) this.A00;
        if (z) {
            WriteWithAiUndoLoggingEvent writeWithAiUndoLoggingEvent = new WriteWithAiUndoLoggingEvent();
            writeWithAiUndoLoggingEvent.A00 = true;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC167517se.A02(c137236bs, writeWithAiUndoLoggingEvent);
            writeWithAiEntryPointEvent = WriteWithAiUndoEditEvent.A00;
        } else {
            String strA01 = EBO.A01((EBO) this.A02);
            writeWithAiEntryPointEvent = new WriteWithAiEntryPointEvent((C70z) this.A01, strA01, strA01, 0, strA01.length(), true);
        }
        AbstractC167517se.A02(c137236bs, writeWithAiEntryPointEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0063  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() {
        FbUserSession fbUserSession;
        User user;
        C1CQ c1cq;
        ThreadKey threadKey;
        Function0 function0A00;
        int i;
        PauseReasonController pauseReasonController;
        boolean z;
        int i2 = this.f853$t;
        switch (i2) {
            case 1:
                C273418w.A0G((C273418w) this.A00);
                FbUserSession fbUserSession2 = C19p.A07;
                AbstractC93754aD.A1E((C273418w) this.A03);
                if (!C18N.A1X(C1CO.A08(), 36310564056138176L) || !((C1OR) AbstractC165607oQ.A14(this.A01)).A00) {
                    z = C18P.A1Z((C0K4) this.A02);
                }
                return Boolean.valueOf(z);
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            default:
                return A07(this, i2);
            case 24:
                return A00(this);
            case 25:
                return A06(this);
            case 26:
                Community community = (Community) this.A00;
                C24750yX.A0G(community, 0);
                C48562By c48562By = new C48562By();
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putParcelable("community", community);
                c48562By.setArguments(bundleA0G);
                ((InterfaceC875145m) this.A02).CqG(c48562By, C18M.A00(147));
                ((D4P) this.A01).A02("take_photo", AbstractC22357AkI.A0B(community), AbstractC22358AkJ.A09(community), AbstractC22358AkJ.A0B((User) this.A03), false);
                return C0Es.A00;
            case 27:
                PauseDurationController pauseDurationController = (PauseDurationController) this.A02;
                pauseDurationController.A00 = new C22732Aqe((C2JG) this.A00, (C2JG) this.A01, (C24807Blk) this.A03, 21);
                i = 29;
                pauseReasonController = pauseDurationController;
                function0A00 = C22592AoB.A00(pauseReasonController, i);
                return AbstractC22352AkD.A0K(function0A00);
            case 28:
                PauseReasonController pauseReasonController2 = (PauseReasonController) this.A02;
                pauseReasonController2.A00 = new C22732Aqe((C2JG) this.A01, (C2JG) this.A00, (C24807Blk) this.A03, 22);
                i = 30;
                pauseReasonController = pauseReasonController2;
                function0A00 = C22592AoB.A00(pauseReasonController, i);
                return AbstractC22352AkD.A0K(function0A00);
            case 29:
                DLV dlv = new DLV((C2JG) this.A01, (C2JG) this.A03, (C2JG) this.A02);
                C273418w c273418w = (C273418w) this.A00;
                ((C209609xw) C273418w.A0D(c273418w)).A05.add(dlv);
                function0A00 = C22408Al8.A08(c273418w, dlv, 45);
                return AbstractC22352AkD.A0K(function0A00);
            case 30:
                C1075453g c1075453g = (C1075453g) this.A01;
                C24351BeO c24351BeO = (C24351BeO) this.A03;
                c1075453g.A01(new RunnableC28799Dgy((C2JG) this.A02, c24351BeO, C18N.A0B(C131156Fa.A00((C131156Fa) this.A00), 36604520205655272L)));
                function0A00 = C29677DwW.A00(c24351BeO, c1075453g, 12);
                return AbstractC22352AkD.A0K(function0A00);
            case 31:
                ((GDE) this.A02).A01((Context) this.A00, null, (Message) ((C03G) this.A03).element, ((ForwardMessageEvent) this.A01).A00, false);
                return C0Es.A00;
            case 32:
                return A02(this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return A04(this);
            case 34:
                InboxSubtabsItemViewBinderImplementation inboxSubtabsItemViewBinderImplementation = (InboxSubtabsItemViewBinderImplementation) this.A03;
                ((AuthLockChatState) C273418w.A0D(inboxSubtabsItemViewBinderImplementation.A05)).A00.set(true);
                InboxSubtabsItemViewBinderImplementation.A01((FbUserSession) this.A00, (C35401fu) this.A01, inboxSubtabsItemViewBinderImplementation, (EnumC28201Db) this.A02);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                C0X0 c0x0 = (C0X0) this.A00;
                if (c0x0 != null && (threadKey = (ThreadKey) this.A02) != null) {
                    ((C26181CWp) C273418w.A0D(((C39195Iiq) this.A03).A0J)).A00((MediaResourceList) this.A01, c0x0, threadKey, C18P.A0i(), "MEDIA_PICKER");
                }
                return C0Es.A00;
            case 36:
                ((C26181CWp) C273418w.A0D(((C39195Iiq) this.A03).A0J)).A00((MediaResourceList) this.A01, (C0X0) this.A00, (ThreadKey) this.A02, C18P.A0i(), "MEDIA_PICKER");
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                C273418w.A0G((C273418w) this.A02);
                return C27698D0i.A00((FbUserSession) this.A01, (C2DT) AbstractC165617oR.A0o(this.A03), (ExecutorService) this.A00);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                AbstractC42681u7.A02(null, (InterfaceC09530Lf) this.A01, new C22378Ake(this.A00, this.A02, this.A03, (InterfaceC09350Kg) null, 22), AbstractC93754aD.A10(), 2);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                C27144Cpb c27144Cpb = (C27144Cpb) AbstractC22354AkF.A0w(this.A01);
                if (c27144Cpb == null) {
                    return null;
                }
                if (c27144Cpb.A01 != C0RG.A0C && AbstractC22360AkL.A1X((C1075453g) this.A02)) {
                    return null;
                }
                ILW ilw = (ILW) this.A03;
                C120855mo c120855mo = (C120855mo) this.A00;
                RecyclerView recyclerViewA00 = c120855mo.A00();
                if (recyclerViewA00 == null) {
                    return null;
                }
                recyclerViewA00.post(new RunnableC43057KWf(c120855mo, c27144Cpb, ilw));
                return null;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                String str = ((C24622Bil) this.A03).A04;
                if (str == null) {
                    return null;
                }
                C169037vG.A0D(((C479229a) this.A02).A06, (C57162hE) this.A01, str);
                AbstractC22352AkD.A1U(this.A00, str);
                return null;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return A03(this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return A01(this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                A08();
                return C0Es.A00;
            case 44:
                PaginableList paginableList = (PaginableList) this.A02;
                if (paginableList != null && paginableList.hasNextPage && !paginableList.isLoadingNext) {
                    paginableList.loadNextPageWithService((GraphQLService) AbstractC165617oR.A0o(this.A01), (C48022MsF) this.A03, (Executor) AbstractC165617oR.A0o(this.A00));
                }
                return C0Es.A00;
            case 45:
                return A05(this);
            case 46:
                return new TRr((Context) this.A00, (C0X0) this.A02, ((C4BE) this.A03).A00, (InterfaceC89444Fd) this.A01);
            case 47:
                InterfaceC30122E9i interfaceC30122E9i = (InterfaceC30122E9i) this.A02;
                if (interfaceC30122E9i != null) {
                    interfaceC30122E9i.CcV(false);
                }
                FbUserSession fbUserSession3 = (FbUserSession) this.A01;
                User user2 = (User) this.A03;
                C1CQ c1cq2 = C1CQ.INCOMING_REQUEST;
                D9W.A01(fbUserSession3, c1cq2, user2);
                if (interfaceC30122E9i != null) {
                    interfaceC30122E9i.C7A(c1cq2);
                }
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                InterfaceC30122E9i interfaceC30122E9i2 = (InterfaceC30122E9i) this.A02;
                if (interfaceC30122E9i2 != null) {
                    interfaceC30122E9i2.C7A(C1CQ.OUTGOING_REQUEST);
                }
                fbUserSession = (FbUserSession) this.A01;
                user = (User) this.A03;
                c1cq = C1CQ.OUTGOING_REQUEST;
                D9W.A01(fbUserSession, c1cq, user);
                return C0Es.A00;
            case 49:
                InterfaceC30122E9i interfaceC30122E9i3 = (InterfaceC30122E9i) this.A02;
                if (interfaceC30122E9i3 != null) {
                    interfaceC30122E9i3.C7A(C1CQ.CAN_REQUEST);
                }
                fbUserSession = (FbUserSession) this.A01;
                user = (User) this.A03;
                c1cq = C1CQ.CAN_REQUEST;
                D9W.A01(fbUserSession, c1cq, user);
                return C0Es.A00;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22368AkU(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        super(0);
        this.f853$t = i;
        this.A00 = obj;
        this.A02 = obj2;
        this.A03 = obj3;
        this.A01 = obj4;
    }
}
