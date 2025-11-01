package p000X;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LiveData;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.analytics.perf.MessagingPerformanceLogger;
import com.facebook.messaging.friendsinboxunit.plugins.inboxunit.itemsupplier.FriendsInboxUnitItemSupplierImplementation;
import com.facebook.messaging.inbox.fragment.plugins.core.eventsconfig.InboxEventsConfigProviderImpl;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.NewFriendBumpThreadData;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.neue.nullstate.RecentsTabEmptyView;
import com.facebook.messaging.newfriendbump.plugins.positionedthreads.inboxitemsprocessor.NewFriendBumpInboxItemsProcessor;
import com.facebook.messaging.threadlist.multiselect.broadcast.MultiSelectBroadcastReceiver$BulkActionsConfig;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbLinearLayout;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.widget.listview.EmptyListViewItem;
import com.facebook.xapp.messaging.threadlist.events.OnInboxLoadStateUpdate;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import com.mapbox.mapboxsdk.C0424R;
import com.mapbox.mapboxsdk.location.LocationComponentOptions;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.2r9 */
/* loaded from: classes2.dex */
public final class C61792r9 extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f111$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C61792r9(Object obj, int i) {
        super(1);
        this.f111$t = i;
        this.A00 = obj;
    }

    public static Object A00(Object obj, C61792r9 c61792r9) {
        ImmutableList immutableListM410of;
        List list = (List) obj;
        C473726k c473726k = (C473726k) C272118f.A01(16744);
        C472926b c472926b = (C472926b) AbstractC272018e.A05(16740);
        AbstractC272018e.A05(66955);
        C2A2 c2a2 = (C2A2) c61792r9.A00;
        FbUserSession fbUserSession = c2a2.A00;
        ImmutableList immutableList = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342156201787333470L) ? C26W.A04 : C26W.A05;
        C473126d c473126dA00 = c472926b.A00("contacts loader online friends coefficient");
        c473126dA00.A05 = immutableList;
        c473126dA00.A06 = list;
        c473126dA00.A01 = EnumC473326g.A03;
        c473126dA00.A0I = true;
        c473126dA00.A00 = -1;
        c473126dA00.A0A = false;
        c473126dA00.A0B = false;
        c473126dA00.A0G = ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342964550313332L);
        C0M4 c0m4 = c2a2.A04.A00;
        if (!((MobileConfigUnsafeContext) ((InterfaceC90164Io) c0m4.get())).Ac4(36319897019825958L)) {
            if (((MobileConfigUnsafeContext) ((InterfaceC90164Io) c0m4.get())).Ac4(36325446115285478L)) {
                C2AH c2ahA03 = c473726k.A03(fbUserSession, c473126dA00);
                C24750yX.A0C(c2ahA03);
                return C2AA.A02(new C62552sP((Function1) new C22404Al4(list, 5), 10), c2ahA03, C1E5.A01);
            }
            C56432fa c56432faA02 = c473726k.A02(fbUserSession, c473126dA00);
            C24750yX.A0C(c56432faA02);
            ListenableFuture listenableFutureA09 = C1E6.A09(AbstractC57502hs.A00(c56432faA02, list.size()));
            C24750yX.A0F(listenableFutureA09);
            return listenableFutureA09;
        }
        C48322Az c48322Az = (C48322Az) AbstractC29061Hl.A06(fbUserSession, 66828);
        Context contextA00 = FbInjector.A00();
        C24750yX.A0C(contextA00);
        c473126dA00.A0H = true;
        C2BG c2bg = C2BG.A00;
        C24750yX.A0G(c2bg, 5);
        C2BF c2bf = c48322Az.A00;
        C24750yX.A0G(c2bf, 1);
        C2BH c2bh = new C2BH(contextA00, c2bg, c473126dA00);
        C473126d c473126d = c2bh.A02;
        C2BI c2bi = new InterfaceC75783dc() { // from class: X.2BI
            public final /* synthetic */ Context A00;
            public final /* synthetic */ C473126d A01;
            public final /* synthetic */ C2BF A02;

            public C2BI(Context context, C473126d c473126d2, C2BF c2bf2) {
                c2bf = c2bf2;
                c473126d = c473126d2;
                context = context;
            }

            @Override // p000X.InterfaceC75783dc
            public ListenableFuture ATJ(ImmutableList immutableList2) {
                C473126d c473126dClone;
                C1278860r c1278860r;
                C24750yX.A0G(immutableList2, 0);
                if (immutableList2.isEmpty()) {
                    c1278860r = (C1278860r) C273418w.A0D(c2bf.A00);
                    c473126dClone = c473126d;
                } else {
                    c473126dClone = c473126d.clone();
                    C24750yX.A0C(c473126dClone);
                    c473126dClone.A06 = immutableList2;
                    c1278860r = (C1278860r) c2bf.A00.A00.get();
                }
                FbUserSession fbUserSession2 = c1278860r.A00;
                C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession2, 67638);
                C475527g c475527g = (C475527g) AbstractC29061Hl.A06(fbUserSession2, 65846);
                String str = c473126dClone.A03;
                if (str == null || str.length() == 0) {
                    return c475527g.A06(((C477328e) c273418wA02.A00.get()).A00(c473126dClone));
                }
                Collection collection = c473126dClone.A05;
                if (collection == null) {
                    collection = C17700kr.A00;
                }
                return c475527g.A05(str, c473126dClone.A02, collection);
            }
        };
        C2BK c2bk = (C2BK) c2bf2.A01.A00.get();
        C187188rL c187188rL = new C187188rL(new C187188rL(c2bi, c2bk, 1), c2bk, 0);
        Collection collection = c473126d2.A06;
        if (collection != null) {
            immutableListM410of = ImmutableList.copyOf((Iterable) collection);
            C24750yX.A0C(immutableListM410of);
        } else {
            immutableListM410of = ImmutableList.m410of();
        }
        ListenableFuture listenableFutureATJ = c187188rL.ATJ(immutableListM410of);
        C26G c26g = C26G.A01;
        ListenableFuture listenableFutureA02 = C2AA.A02(new L7T((Function1) new C61932rN(0, c2bh, c2bf2, immutableListM410of), 20), listenableFutureATJ, c26g);
        Lifecycle lifecycle = c2bh.A01;
        if (!C24750yX.areEqual(lifecycle, c2bg)) {
            listenableFutureA02 = AbstractC33076FjY.A00(lifecycle, listenableFutureA02);
        }
        return C2AA.A02(new ECW((Function1) new ECX(3), 15), listenableFutureA02, c26g);
    }

    public static Object A01(Object obj, C61792r9 c61792r9) throws Resources.NotFoundException {
        C23061AwO c23061AwO;
        int i;
        DialogInterface.OnClickListener onClickListener;
        EnumC680638i enumC680638i = (EnumC680638i) obj;
        C24750yX.A0G(enumC680638i, 0);
        C463622e c463622e = (C463622e) c61792r9.A00;
        AbstractC90674Kz abstractC90674Kz = c463622e.A04;
        ImmutableSet<ThreadKey> immutableSetA00 = C37311jI.A00((C37311jI) abstractC90674Kz.A00(68240));
        if (enumC680638i == EnumC680638i.DELETE) {
            Context context = c463622e.A02;
            MigColorScheme migColorScheme = (MigColorScheme) C273318u.A05(context, 66203);
            AbstractC272018e.A05(68401);
            C24750yX.A0I(context, migColorScheme);
            c23061AwO = new C23061AwO(context, migColorScheme);
            ImmutableSet immutableSetA002 = C37311jI.A00((C37311jI) abstractC90674Kz.A00(68240));
            c23061AwO.A0P(context.getResources().getQuantityString(R.plurals._name_removed__res_0x7f120015, immutableSetA002.size(), AnonymousClass001.A1Z(immutableSetA002.size())));
            c23061AwO.A05(2132019492);
            c23061AwO.A0D(new DDE(immutableSetA002, c463622e, 29), 2132019494);
            i = 2132019493;
            onClickListener = new DialogInterface.OnClickListener() { // from class: X.3N1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i2) {
                    dialogInterface.dismiss();
                }
            };
        } else {
            if (enumC680638i != EnumC680638i.LEAVE) {
                for (ThreadKey threadKey : immutableSetA00) {
                    C24750yX.A0F(threadKey);
                    C463622e.A00(enumC680638i, threadKey, c463622e);
                }
                GS7.A00.A04(enumC680638i, immutableSetA00.size());
                return C0Es.A00;
            }
            Context context2 = c463622e.A02;
            MigColorScheme migColorScheme2 = (MigColorScheme) C273318u.A05(context2, 66203);
            ImmutableSet immutableSetA003 = C37311jI.A00((C37311jI) abstractC90674Kz.A00(68240));
            int size = immutableSetA003.size();
            C22371AkX c22371AkX = new C22371AkX(12, immutableSetA003, c463622e);
            AbstractC272018e.A05(68401);
            C24750yX.A0I(context2, migColorScheme2);
            c23061AwO = new C23061AwO(context2, migColorScheme2);
            String quantityString = context2.getResources().getQuantityString(R.plurals._name_removed__res_0x7f12005a, size, AnonymousClass001.A1Z(size));
            C24750yX.A0C(quantityString);
            c23061AwO.A0P(quantityString);
            c23061AwO.A0D(new DialogInterfaceOnClickListenerC48749NQv(c22371AkX, 32), 2132024635);
            i = 2132019721;
            onClickListener = new DialogInterface.OnClickListener() { // from class: X.3N0
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i2) {
                }
            };
        }
        c23061AwO.A0B(onClickListener, i);
        c23061AwO.A0L().show();
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x0150  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A02(Object obj, C61792r9 c61792r9, int i) throws Throwable {
        C1DO c1do;
        InterfaceC90164Io interfaceC90164Io;
        long j;
        boolean zA1V;
        boolean zA1U;
        C33891cx c33891cx;
        Map map;
        Object objInvoke;
        C1GB c1gb;
        switch (i) {
            case 1:
                map = (Map) obj;
                C24750yX.A0G(map, 0);
                map.put("phase", "attachEffect");
                objInvoke = C3DQ.A00((InterfaceC877046k) c61792r9.A00);
                map.put("reader.owner", objInvoke);
                return C0Es.A00;
            case 2:
                map = (Map) obj;
                C24750yX.A0G(map, 0);
                map.put("phase", "resolve");
                c1gb = ((AnonymousClass260) c61792r9.A00).A04;
                objInvoke = c1gb.getSimpleName();
                map.put("reader.owner", objInvoke);
                return C0Es.A00;
            case 4:
                map = (Map) obj;
                C24750yX.A0G(map, 0);
                map.put("phase", "layout");
                c1gb = (C1GB) c61792r9.A00;
                objInvoke = c1gb.getSimpleName();
                map.put("reader.owner", objInvoke);
                return C0Es.A00;
            case 7:
                map = (Map) obj;
                C24750yX.A0G(map, 0);
                map.put("phase", "bind");
                C49482Fz c49482Fz = (C49482Fz) c61792r9.A00;
                map.put("reader.binder", c49482Fz);
                Function0 function0 = c49482Fz.A00;
                objInvoke = function0 != null ? function0.invoke() : null;
                map.put("reader.owner", objInvoke);
                return C0Es.A00;
            case 9:
                ((C2TO) c61792r9.A00).A00.invoke();
                return C0Es.A00;
            case 16:
                ((FriendsInboxUnitItemSupplierImplementation) c61792r9.A00).A02.A00("FRIENDS_INBOX_UNIT", "selected threads changed");
                return C0Es.A00;
            case 17:
                C34871er.A0D((C34871er) c61792r9.A00, AnonymousClass001.A1U(obj));
                return C0Es.A00;
            case 21:
                ((C35541gA) c61792r9.A00).A04 = AnonymousClass001.A1U(obj);
                return C0Es.A00;
            case 29:
                zA1U = AnonymousClass001.A1U(obj);
                c33891cx = (C33891cx) c61792r9.A00;
                MultiSelectBroadcastReceiver$BulkActionsConfig multiSelectBroadcastReceiver$BulkActionsConfig = c33891cx.A0C;
                c33891cx.A0C = new MultiSelectBroadcastReceiver$BulkActionsConfig(0, zA1U, false, multiSelectBroadcastReceiver$BulkActionsConfig.A03, multiSelectBroadcastReceiver$BulkActionsConfig.A01, multiSelectBroadcastReceiver$BulkActionsConfig.A02, multiSelectBroadcastReceiver$BulkActionsConfig.A04);
                C33891cx.A0D(c33891cx);
                C33891cx.A0G(c33891cx);
                c33891cx.A1f(!zA1U);
                return C0Es.A00;
            case 30:
                MultiSelectBroadcastReceiver$BulkActionsConfig multiSelectBroadcastReceiver$BulkActionsConfig2 = (MultiSelectBroadcastReceiver$BulkActionsConfig) obj;
                C24750yX.A0G(multiSelectBroadcastReceiver$BulkActionsConfig2, 0);
                C33891cx c33891cx2 = (C33891cx) c61792r9.A00;
                c33891cx2.A0C = multiSelectBroadcastReceiver$BulkActionsConfig2;
                C33891cx.A0D(c33891cx2);
                C33891cx.A0G(c33891cx2);
                return C0Es.A00;
            case 31:
                zA1U = AnonymousClass001.A1U(obj);
                c33891cx = (C33891cx) c61792r9.A00;
                c33891cx.A1f(!zA1U);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                InterfaceC877646s interfaceC877646s = (InterfaceC877646s) obj;
                C24750yX.A0G(interfaceC877646s, 0);
                if (interfaceC877646s instanceof C29B) {
                    ThreadSummary threadSummary = ((C29B) interfaceC877646s).A01;
                    long j2 = threadSummary != null ? threadSummary.A0N : 0L;
                    zA1V = true;
                    if (j2 > ((NewFriendBumpInboxItemsProcessor) c61792r9.A00).A02) {
                    }
                } else {
                    zA1V = false;
                }
                return Boolean.valueOf(zA1V);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return A01(obj, c61792r9);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                boolean zA1U2 = AnonymousClass001.A1U(obj);
                C37311jI c37311jI = (C37311jI) ((C463622e) c61792r9.A00).A04.A00(68240);
                c37311jI.A03(zA1U2);
                if (!zA1U2) {
                    c37311jI.A02.clear();
                    C37311jI.A01(c37311jI);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                c1do = (C1DO) obj;
                interfaceC90164Io = (InterfaceC90164Io) c61792r9.A00;
                j = 36319411687406902L;
                C24750yX.A0F(c1do);
                zA1V = C18N.A1V(c1do, interfaceC90164Io, j);
                return Boolean.valueOf(zA1V);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                c1do = (C1DO) obj;
                interfaceC90164Io = (InterfaceC90164Io) c61792r9.A00;
                j = 36319411687996730L;
                C24750yX.A0F(c1do);
                zA1V = C18N.A1V(c1do, interfaceC90164Io, j);
                return Boolean.valueOf(zA1V);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                c1do = (C1DO) obj;
                C24750yX.A0G(c1do, 0);
                interfaceC90164Io = (InterfaceC90164Io) c61792r9.A00;
                j = 36319411687013681L;
                zA1V = C18N.A1V(c1do, interfaceC90164Io, j);
                return Boolean.valueOf(zA1V);
            case 44:
                c1do = (C1DO) obj;
                C24750yX.A0G(c1do, 0);
                interfaceC90164Io = (InterfaceC90164Io) c61792r9.A00;
                j = 36319411687079218L;
                zA1V = C18N.A1V(c1do, interfaceC90164Io, j);
                return Boolean.valueOf(zA1V);
            default:
                Context context = ((C37741k8) c61792r9.A00).A00;
                C27229Cqy c27229Cqy = new C27229Cqy();
                c27229Cqy.A00 = android.R.string.ok;
                c27229Cqy.A01 = null;
                c27229Cqy.A02 = false;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                CTI cti = new CTI();
                cti.A00 = context;
                cti.A01 = c27229Cqy;
                cti.A02 = null;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                ((CWS) obj).A00(cti);
                return C0Es.A00;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:383:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x02e5  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws Throwable {
        String str;
        InterfaceC875945w interfaceC875945w;
        InterfaceC872644c onInboxLoadStateUpdate;
        String str2;
        int i;
        boolean z;
        NewFriendBumpThreadData newFriendBumpThreadData;
        int i2;
        Object c37711k3;
        LiveData liveData;
        Object obj2;
        Integer numValueOf;
        int iIntValue;
        int i3 = this.f111$t;
        switch (i3) {
            case 0:
                try {
                    ((C22I) this.A00).A05(obj);
                } catch (NullPointerException e) {
                    C18960nH.A0H("EncryptedBackupsManagerApi", "NPE during future completion - likely null completion task", e);
                }
                return C0Es.A00;
            case 1:
            case 2:
            case 4:
            case 7:
            case 9:
            case 11:
            case 12:
            case 13:
            case 16:
            case 17:
            case 21:
            case 29:
            case 30:
            case 31:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
            default:
                return A02(obj, this, i3);
            case 3:
                C24750yX.A0G(obj, 0);
                Object objA00 = ((C89744Gn) this.A00).A00(obj);
                C24750yX.A0K(objA00, "null cannot be cast to non-null type kotlin.Boolean");
                return objA00;
            case 5:
                return this.A00;
            case 6:
                C24750yX.A0G(obj, 0);
                if (obj instanceof SwipeRefreshLayout) {
                    ((C2TX) C272118f.A01(16795)).A02();
                    ((MobileConfigUnsafeContext) ((C4A5) this.A00)).Ac4(72340194296402348L);
                }
                return C0Es.A00;
            case 8:
                C49412Fr c49412Fr = (C49412Fr) obj;
                C24750yX.A0G(c49412Fr, 0);
                C49342Fk c49342Fk = (C49342Fk) this.A00;
                c49412Fr.A03(new HT6(c49342Fk, 5), new Object[]{c49342Fk.A00, c49342Fk.A01});
                return C0Es.A00;
            case 10:
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                if (mailboxNullable == null || (obj2 = mailboxNullable.value) == null) {
                    return null;
                }
                Context contextA00 = FbInjector.A00();
                C24750yX.A0C(contextA00);
                C271918d c271918d = new C271918d(contextA00, 66203);
                ECS ecs = (ECS) ((C5O9) obj2);
                int count = ecs.mResultSet.getCount();
                MigColorScheme migColorScheme = (MigColorScheme) c271918d.get();
                if (count != 0) {
                    C33291be c33291be = new C33291be();
                    c33291be.A01 = EnumC84453wE.A03;
                    c33291be.A00 = EnumC84453wE.A02;
                    EnumC84453wE enumC84453wE = (EnumC84453wE) migColorScheme.CsK(c33291be.A00());
                    int count2 = ecs.mResultSet.getCount();
                    int i4 = 0;
                    while (true) {
                        if (i4 >= count2) {
                            i4 = 0;
                        } else if (!C24750yX.areEqual(AbstractC114135Xg.A03(ecs.mResultSet.getInteger(i4, 8)), enumC84453wE.text)) {
                            i4++;
                        }
                    }
                    Integer nullableInteger = ecs.mResultSet.getNullableInteger(i4, 21);
                    numValueOf = Integer.valueOf(nullableInteger != null ? nullableInteger.intValue() : ((MigColorScheme) c271918d.get()).BHB());
                    Integer nullableInteger2 = ecs.mResultSet.getNullableInteger(i4, 31);
                    if (nullableInteger2 != null) {
                        iIntValue = nullableInteger2.intValue();
                    }
                    return new C61622qr(3, numValueOf, Integer.valueOf(iIntValue));
                }
                numValueOf = Integer.valueOf(migColorScheme.BHB());
                iIntValue = ((MigColorScheme) c271918d.get()).BHB();
                return new C61622qr(3, numValueOf, Integer.valueOf(iIntValue));
            case 14:
                ImmutableList immutableList = (ImmutableList) obj;
                C24750yX.A0G(immutableList, 0);
                SettableFuture settableFuture = new SettableFuture();
                ((C475527g) AbstractC29061Hl.A06(((C2BW) this.A00).A00, 16751)).A07(new ECZ(settableFuture, 1), immutableList);
                return settableFuture;
            case 15:
                ImmutableList immutableList2 = (ImmutableList) obj;
                C24750yX.A0G(immutableList2, 0);
                C475527g c475527g = (C475527g) AbstractC29061Hl.A06(((C2BW) this.A00).A00, 16751);
                return C475527g.A02(c475527g, (InterfaceC90764Lk) c475527g.A06.get(), immutableList2, LocationComponentOptions.STALE_STATE_DELAY_MS);
            case 18:
                C35581gE c35581gE = (C35581gE) obj;
                C34871er c34871er = (C34871er) this.A00;
                if (c35581gE != null) {
                    MessagingPerformanceLogger.A09(C34871er.A02(c34871er)).markerEnd(5505186, (short) 2);
                    if (c35581gE.A01()) {
                        C34871er.A0B(c34871er, c35581gE, "UpdateListRowItems", !c35581gE.A03);
                    }
                    Integer numA00 = C29Q.A00(c35581gE);
                    MessagingPerformanceLogger messagingPerformanceLoggerA02 = C34871er.A02(c34871er);
                    String str3 = "fbUserSession";
                    if (c34871er.A09 != null) {
                        int iIntValue2 = numA00.intValue();
                        switch (iIntValue2) {
                            case 0:
                                str = "EMPTY";
                                break;
                            case 1:
                                str = "LOADING";
                                break;
                            case 2:
                                str = "LOADED";
                                break;
                            default:
                                str = "ERROR";
                                break;
                        }
                        int[] iArr = MessagingPerformanceLogger.A0f;
                        for (int i5 = 0; i5 < 5; i5++) {
                            int i6 = iArr[i5];
                            if (AbstractC055801y.A01(i6)) {
                                MessagingPerformanceLogger.A09(messagingPerformanceLoggerA02).markerPoint(i6, AbstractC10760Rg.A0V(str, messagingPerformanceLoggerA02.A0P.incrementAndGet()));
                            }
                        }
                        ViewGroup viewGroup = c34871er.A07;
                        if (viewGroup == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        EmptyListViewItem emptyListViewItem = c34871er.A0Z;
                        if (emptyListViewItem == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        if (iIntValue2 == 1) {
                            viewGroup.setVisibility(8);
                            emptyListViewItem.setVisibility(0);
                            emptyListViewItem.A0G(true);
                            C34871er.A07(c34871er);
                            ViewGroup viewGroup2 = c34871er.A08;
                            if (viewGroup2 != null) {
                                C34871er.A05(viewGroup2, c34871er);
                            }
                            ((C480729s) c34871er.A1D.A00.get()).A00("android_messenger_thread_list_state_loading");
                            interfaceC875945w = c34871er.A0b;
                            if (interfaceC875945w != null) {
                                onInboxLoadStateUpdate = OnInboxLoadStateUpdate.A04;
                                interfaceC875945w.Cjl(onInboxLoadStateUpdate);
                            }
                            C24750yX.A0O("publisher");
                            throw C0RU.createAndThrow();
                        }
                        if (iIntValue2 == 3) {
                            viewGroup.setVisibility(8);
                            emptyListViewItem.setVisibility(0);
                            Object objA01 = c35581gE.A00.A01(C29R.class);
                            if (objA01 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            C29R c29r = (C29R) objA01;
                            C125875wA c125875wA = (C125875wA) C273418w.A0D(c34871er.A0r);
                            if (c34871er.A09 != null) {
                                String strA00 = c125875wA.A00(c29r.A00, false, true);
                                AnonymousClass066.A00(strA00);
                                C24750yX.A0C(strA00);
                                emptyListViewItem.A0F(strA00);
                                emptyListViewItem.A0G(false);
                                C34871er.A07(c34871er);
                                ViewGroup viewGroup3 = c34871er.A08;
                                if (viewGroup3 != null) {
                                    C34871er.A05(viewGroup3, c34871er);
                                }
                                ((C480729s) C273418w.A0D(c34871er.A1D)).A00("android_messenger_thread_list_state_error");
                                C37841kI c37841kI = c34871er.A0V;
                                if (c37841kI == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                c37841kI.A01(strA00);
                                interfaceC875945w = c34871er.A0b;
                                if (interfaceC875945w != null) {
                                    onInboxLoadStateUpdate = new OnInboxLoadStateUpdate("error", strA00);
                                    interfaceC875945w.Cjl(onInboxLoadStateUpdate);
                                }
                                C24750yX.A0O("publisher");
                                throw C0RU.createAndThrow();
                            }
                        } else {
                            if (iIntValue2 == 2) {
                                emptyListViewItem.setVisibility(8);
                                C34871er.A08(c34871er);
                                C34871er.A07(c34871er);
                                viewGroup.setVisibility(0);
                                ((C480729s) c34871er.A1D.A00.get()).A00("android_messenger_thread_list_state_loaded");
                                interfaceC875945w = c34871er.A0b;
                                if (interfaceC875945w != null) {
                                    onInboxLoadStateUpdate = OnInboxLoadStateUpdate.A03;
                                    interfaceC875945w.Cjl(onInboxLoadStateUpdate);
                                }
                                C24750yX.A0O("publisher");
                                throw C0RU.createAndThrow();
                            }
                            if (iIntValue2 == 0) {
                                emptyListViewItem.setVisibility(8);
                                C34871er.A08(c34871er);
                                C35211fZ c35211fZ = c34871er.A0D;
                                if (c35211fZ == null) {
                                    str2 = "messagingAnalyticsLogger";
                                } else {
                                    FbUserSession fbUserSession = c34871er.A09;
                                    if (fbUserSession != null) {
                                        c35211fZ.A03(fbUserSession, "thread_list");
                                        ViewGroup viewGroup4 = c34871er.A08;
                                        if (c34871er.A06 == null && viewGroup4 != null) {
                                            Context context = c34871er.A05;
                                            str2 = "themedContext";
                                            if (context != null) {
                                                FbLinearLayout fbLinearLayout = new FbLinearLayout(context);
                                                fbLinearLayout.setOrientation(1);
                                                Context context2 = c34871er.A05;
                                                if (context2 != null) {
                                                    View viewInflate = LayoutInflater.from(context2).inflate(C01932._name_removed__res_0x7f1e05a2, (ViewGroup) fbLinearLayout, false);
                                                    C24750yX.A0K(viewInflate, "null cannot be cast to non-null type com.facebook.messaging.neue.nullstate.RecentsTabEmptyView");
                                                    c34871er.A0R = (RecentsTabEmptyView) viewInflate;
                                                    C34871er.A05(fbLinearLayout, c34871er);
                                                    fbLinearLayout.addView(c34871er.A0R);
                                                    viewGroup4.addView(fbLinearLayout, 0, new ViewGroup.LayoutParams(-1, -1));
                                                    RecentsTabEmptyView recentsTabEmptyView = c34871er.A0R;
                                                    if (recentsTabEmptyView != null) {
                                                        recentsTabEmptyView.A00 = c34871er.A0S;
                                                        recentsTabEmptyView.A05(C34871er.A03(c34871er));
                                                    }
                                                    c34871er.A13.A00.get();
                                                    c34871er.A06 = fbLinearLayout;
                                                    C44591xc c44591xc = c34871er.A0G;
                                                    if (c44591xc != null) {
                                                        SwipeRefreshLayout swipeRefreshLayout = c44591xc.A01;
                                                        if (swipeRefreshLayout.getVisibility() != 8) {
                                                            swipeRefreshLayout.setVisibility(8);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        viewGroup.setVisibility(8);
                                        ((C480729s) c34871er.A1D.A00.get()).A00("android_messenger_thread_list_state_empty");
                                        interfaceC875945w = c34871er.A0b;
                                        if (interfaceC875945w != null) {
                                            onInboxLoadStateUpdate = OnInboxLoadStateUpdate.A02;
                                            interfaceC875945w.Cjl(onInboxLoadStateUpdate);
                                        }
                                        C24750yX.A0O("publisher");
                                        throw C0RU.createAndThrow();
                                    }
                                    str2 = "fbUserSession";
                                }
                                C24750yX.A0O(str2);
                                throw C0RU.createAndThrow();
                            }
                        }
                        C34871er.A09(c34871er);
                        C37851kJ c37851kJ = (C37851kJ) c34871er.A0y.A00.get();
                        if (c34871er.A09 != null) {
                            c37851kJ.A03(c35581gE);
                            C44061wg c44061wg = ((C43971wW) c34871er.A1A.A00.get()).A03;
                            if (c44061wg != null) {
                                c44061wg.A00.A00.BzF(c35581gE);
                                C37841kI c37841kI2 = c34871er.A0V;
                                if (c37841kI2 == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                c37841kI2.A00(c35581gE.A00());
                                ImmutableList immutableListA00 = c35581gE.A00();
                                c34871er.A04 = 0;
                                c34871er.A03 = 0;
                                Iterator<E> it = immutableListA00.iterator();
                                while (it.hasNext()) {
                                    long j = ((ThreadSummary) it.next()).A0O;
                                    if (j > 0) {
                                        c34871er.A04++;
                                        c34871er.A03 += (int) j;
                                    }
                                }
                                if (c34871er.A04 > 0) {
                                    C34871er.A0D(c34871er, false);
                                }
                                ((C48122Aa) c34871er.A0u.A00.get()).A00(c34871er.requireContext(), c35581gE);
                                return C0Es.A00;
                            }
                            str3 = "promotionBannerInterface";
                        }
                    }
                    C24750yX.A0O(str3);
                    throw C0RU.createAndThrow();
                }
                C24750yX.A08();
                throw C0RU.createAndThrow();
            case 19:
                if (!((Boolean) obj).booleanValue()) {
                    C34871er c34871er2 = (C34871er) this.A00;
                    CallerContext callerContext = C34871er.A1R;
                    C44591xc c44591xc2 = c34871er2.A0G;
                    if (c44591xc2 != null) {
                        SwipeRefreshLayout swipeRefreshLayout2 = c44591xc2.A01;
                        if (swipeRefreshLayout2.A0E) {
                            swipeRefreshLayout2.A08(false);
                        }
                    }
                }
                return C0Es.A00;
            case 20:
                C1OX c1ox = (C1OX) obj;
                C24750yX.A0G(c1ox, 0);
                InboxEventsConfigProviderImpl inboxEventsConfigProviderImpl = (InboxEventsConfigProviderImpl) this.A00;
                FbUserSession fbUserSession2 = inboxEventsConfigProviderImpl.A01;
                C39601o4 c39601o4 = new C39601o4(fbUserSession2);
                Context context3 = inboxEventsConfigProviderImpl.A00;
                c1ox.A00(new InterfaceC89224Eb() { // from class: X.1o6
                    public final InterfaceC90464Kc A00 = new C39621o7((Handler) AbstractC272018e.A05(16396));

                    @Override // p000X.InterfaceC89224Eb
                    public InterfaceC90464Kc AnB() {
                        return this.A00;
                    }
                }, new C22383Akj(26, c39601o4, inboxEventsConfigProviderImpl));
                c1ox.A00(new InterfaceC89224Eb(fbUserSession2, context3) { // from class: X.1oE
                    public final FbUserSession A00;
                    public final InterfaceC90464Kc A01;

                    public C39681oE(FbUserSession fbUserSession22, Context context32) {
                        this.A00 = fbUserSession22;
                        this.A01 = new C39701oG(context32, EnumC39691oF.A02);
                    }

                    @Override // p000X.InterfaceC89224Eb
                    public InterfaceC90464Kc AnB() {
                        return this.A01;
                    }
                }, new C22370AkW(inboxEventsConfigProviderImpl, 43));
                c1ox.A00(new InterfaceC89224Eb(fbUserSession22, context32) { // from class: X.1oU
                    public final FbUserSession A00;
                    public final InterfaceC90464Kc A01;

                    public C39841oU(FbUserSession fbUserSession22, Context context32) {
                        this.A00 = fbUserSession22;
                        this.A01 = new C39701oG(context32, EnumC39691oF.A04);
                    }

                    @Override // p000X.InterfaceC89224Eb
                    public InterfaceC90464Kc AnB() {
                        return this.A01;
                    }
                }, new C22370AkW(inboxEventsConfigProviderImpl, 44));
                c1ox.A00(new InterfaceC89224Eb() { // from class: X.1ok
                    public final InterfaceC90464Kc A00 = new C30481Oa((C4Jy) ((C1OZ) new C271918d(68480).get()).A01.A00.get());

                    @Override // p000X.InterfaceC89224Eb
                    public InterfaceC90464Kc AnB() {
                        return this.A00;
                    }
                }, new C22370AkW(c39601o4, 45));
                c1ox.A00(new InterfaceC89224Eb(fbUserSession22, context32) { // from class: X.1ol
                    public final FbUserSession A00;
                    public final InterfaceC90464Kc A01;

                    public C39991ol(FbUserSession fbUserSession22, Context context32) {
                        this.A00 = fbUserSession22;
                        this.A01 = new C39701oG(context32, EnumC39691oF.A05);
                    }

                    @Override // p000X.InterfaceC89224Eb
                    public InterfaceC90464Kc AnB() {
                        return this.A01;
                    }
                }, C40001om.A00);
                return C0Es.A00;
            case 22:
                C35581gE c35581gE2 = (C35581gE) obj;
                C37691jz c37691jz = (C37691jz) this.A00;
                if (c35581gE2 != null) {
                    C37711k3 c37711k32 = C37691jz.A01;
                    C29R c29r2 = (C29R) c35581gE2.A00.A02(null, C29R.class);
                    C29R c29r3 = c37691jz.A00;
                    if (c29r2 != c29r3) {
                        if (c29r2 != null) {
                            c37691jz.A00 = c29r2;
                            if (c29r2.A02 && c29r2.A01 == EnumC37101iw.A02) {
                                c37711k3 = new C37711k3(c29r2.A00, C0RG.A01);
                                liveData = c37691jz;
                                liveData.setValue(c37711k3);
                            }
                        } else if (c29r3 != null) {
                            c37691jz.A00 = null;
                            c37711k3 = C37691jz.A01;
                            liveData = c37691jz;
                            liveData.setValue(c37711k3);
                        }
                    }
                    return C0Es.A00;
                }
                C24750yX.A08();
                throw C0RU.createAndThrow();
            case 23:
                c37711k3 = false;
                liveData = (LiveData) this.A00;
                liveData.setValue(c37711k3);
                return C0Es.A00;
            case 24:
                ((AbstractC62992t9) this.A00).set(obj);
                return C0Es.A00;
            case 25:
                ((AbstractC62992t9) this.A00).set(null);
                return C0Es.A00;
            case 26:
            case 27:
                MailboxNullable mailboxNullable2 = (MailboxNullable) obj;
                C24750yX.A0G(mailboxNullable2, 0);
                C56562g1 c56562g1 = (C56562g1) mailboxNullable2.value;
                return c56562g1 == null ? C1E6.A09(ImmutableList.m410of()) : C56392fW.A02((C56392fW) this.A00, c56562g1);
            case 28:
                InterfaceC76203ef interfaceC76203ef = (InterfaceC76203ef) obj;
                C24750yX.A0G(interfaceC76203ef, 0);
                C34251de c34251de = (C34251de) this.A00;
                ThreadKey threadKeyA01 = c34251de.threadKey;
                if (threadKeyA01 == null) {
                    threadKeyA01 = C34251de.A01(c34251de);
                }
                interfaceC76203ef.CZr(threadKeyA01);
                return C0Es.A00;
            case 32:
                InterfaceC877646s interfaceC877646s = (InterfaceC877646s) obj;
                C24750yX.A0G(interfaceC877646s, 0);
                if (interfaceC877646s instanceof C29B) {
                    NewFriendBumpInboxItemsProcessor newFriendBumpInboxItemsProcessor = (NewFriendBumpInboxItemsProcessor) this.A00;
                    C29B c29b = (C29B) interfaceC877646s;
                    z = false;
                    if (C2PO.A03(c29b)) {
                        ThreadSummary threadSummary = c29b.A01;
                        NewFriendBumpThreadData newFriendBumpThreadData2 = threadSummary.A0n;
                        if (newFriendBumpThreadData2 != null) {
                            i2 = (newFriendBumpInboxItemsProcessor.A00 > TimeUnit.SECONDS.toMillis(newFriendBumpThreadData2.A00) ? 1 : (newFriendBumpInboxItemsProcessor.A00 == TimeUnit.SECONDS.toMillis(newFriendBumpThreadData2.A00) ? 0 : -1));
                        } else {
                            Long l = threadSummary.A1c;
                            if (l != null) {
                                i2 = (newFriendBumpInboxItemsProcessor.A00 > l.longValue() ? 1 : (newFriendBumpInboxItemsProcessor.A00 == l.longValue() ? 0 : -1));
                            }
                        }
                        if (i2 > 0) {
                            z = true;
                        }
                    }
                    boolean z2 = z ? false : true;
                    return Boolean.valueOf(z2);
                }
                return Boolean.valueOf(z2);
            case 34:
                InterfaceC877646s interfaceC877646s2 = (InterfaceC877646s) obj;
                C24750yX.A0G(interfaceC877646s2, 0);
                if (interfaceC877646s2 instanceof C29B) {
                    NewFriendBumpInboxItemsProcessor newFriendBumpInboxItemsProcessor2 = (NewFriendBumpInboxItemsProcessor) this.A00;
                    C29B c29b2 = (C29B) interfaceC877646s2;
                    z = false;
                    if (C2PO.A03(c29b2) && (newFriendBumpThreadData = c29b2.A01.A0n) != null && ((newFriendBumpInboxItemsProcessor2.A01 != 0 && c29b2.AxD().A04 == newFriendBumpInboxItemsProcessor2.A01) || !newFriendBumpThreadData.A01)) {
                    }
                    if (z) {
                    }
                    return Boolean.valueOf(z2);
                }
                return Boolean.valueOf(z2);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                ThreadSummary threadSummary2 = (ThreadSummary) obj;
                C24750yX.A0G(threadSummary2, 0);
                if (!((C2A0) this.A00).A09.get() || threadSummary2.A0O > 0) {
                }
                return Boolean.valueOf(z2);
            case 36:
                if (obj != null) {
                    return A00(obj, this);
                }
                throw new IllegalStateException("Required value was null.");
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                C189608wU c189608wU = (C189608wU) obj;
                C24750yX.A0G(c189608wU, 0);
                C8n4 c8n4 = new C072509z() { // from class: X.8n4
                    @Override // p000X.C072509z, p000X.InterfaceC09470Kx
                    public Object get(Object obj3) {
                        return ((CallModel) obj3).remoteParticipants;
                    }
                };
                C02M.A05("SubscriptionInitializerV3.selectProperty", 1783356618);
                try {
                    C02M.A05("SubscriptionInitializerV3.selectProperty", 1752229650);
                    try {
                        C06A c06a = c189608wU.A03;
                        Object arrayList = c06a.get(CallModel.class);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            c06a.put(CallModel.class, arrayList);
                        }
                        C07260Aa.A04(c8n4, 1);
                        ((List) arrayList).add(c8n4);
                        C06A c06a2 = c189608wU.A05;
                        C07260Aa.A04(c8n4, 1);
                        c06a2.put(c8n4, null);
                        C02M.A00(-1168162984);
                        C02M.A00(-931800995);
                        C185048n5 c185048n5 = new C072509z() { // from class: X.8n5
                            @Override // p000X.C072509z, p000X.InterfaceC09470Kx
                            public Object get(Object obj3) {
                                return ((CallModel) obj3).selfParticipant;
                            }
                        };
                        C02M.A05("SubscriptionInitializerV3.selectProperty", -1615532728);
                        try {
                            C02M.A05("SubscriptionInitializerV3.selectProperty", -2012007953);
                            try {
                                Object objA0t = c06a.get(CallModel.class);
                                if (objA0t == null) {
                                    objA0t = AnonymousClass001.A0t();
                                    c06a.put(CallModel.class, objA0t);
                                }
                                C07260Aa.A04(c185048n5, 1);
                                ((List) objA0t).add(c185048n5);
                                C07260Aa.A04(c185048n5, 1);
                                c06a2.put(c185048n5, null);
                                C02M.A00(-1481624519);
                                C02M.A00(-527673901);
                                C189358w1 c189358w1 = new C189358w1(this.A00, 10);
                                if (c189608wU.A00 != null) {
                                    throw AnonymousClass001.A0P(AbstractC165597oP.A00(140));
                                }
                                c189608wU.A00 = c189358w1;
                                return C0Es.A00;
                            } catch (Throwable th) {
                                C02M.A00(-1417011255);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            i = -443019705;
                            C02M.A00(i);
                            throw th;
                        }
                    } catch (Throwable th3) {
                        C02M.A00(-1368483176);
                        throw th3;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    i = -684778319;
                }
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                C1DO c1do = (C1DO) obj;
                InterfaceC90164Io interfaceC90164Io = (InterfaceC90164Io) this.A00;
                C24750yX.A0F(c1do);
                return Long.valueOf(((MobileConfigUnsafeContext) interfaceC90164Io).AxU(c1do, 36600886664369792L));
        }
    }
}
