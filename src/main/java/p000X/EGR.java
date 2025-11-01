package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.fbtrace.FbTraceNode;
import com.facebook.fury.context.ReqContext;
import com.facebook.fury.context.ReqContextTypeResolver;
import com.facebook.messaging.messengerkids.plugins.core.mesettings.MessengerKidsProfileSetting;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.nativepagereply.accountswitch.model.MessengerAccountSwitchUiInfo;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.wellbeing.selfremediation.block.plugins.core.groupmemberdata.ThreadSummaryGroupMemberDataProviderImplementation;
import com.facebook.messaging.wellbeing.selfremediation.block.user.BlockUserPersistingState;
import com.facebook.orca.R$dimen.C01882;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.util.concurrent.ListenableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class EGR implements InterfaceC09450Kv {

    /* renamed from: $t */
    public final int f1656$t;
    public final Object A00;

    @NeverInline
    public EGR(Object obj, int i) {
        this.f1656$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:347:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x00f5 A[Catch: all -> 0x0630, TryCatch #1 {all -> 0x0630, blocks: (B:327:0x00a6, B:329:0x00ae, B:331:0x00b9, B:333:0x00bf, B:335:0x00c8, B:336:0x00d8, B:338:0x00dc, B:339:0x00e1, B:341:0x00e5, B:348:0x00f1, B:350:0x00f5, B:353:0x00fc, B:355:0x010e, B:357:0x0112, B:360:0x011c, B:366:0x0138, B:362:0x0122, B:363:0x0133, B:368:0x0148, B:369:0x0154, B:371:0x0166, B:537:0x062b, B:538:0x062f), top: B:567:0x00a6 }] */
    /* JADX WARN: Removed duplicated region for block: B:362:0x0122 A[Catch: all -> 0x0630, TryCatch #1 {all -> 0x0630, blocks: (B:327:0x00a6, B:329:0x00ae, B:331:0x00b9, B:333:0x00bf, B:335:0x00c8, B:336:0x00d8, B:338:0x00dc, B:339:0x00e1, B:341:0x00e5, B:348:0x00f1, B:350:0x00f5, B:353:0x00fc, B:355:0x010e, B:357:0x0112, B:360:0x011c, B:366:0x0138, B:362:0x0122, B:363:0x0133, B:368:0x0148, B:369:0x0154, B:371:0x0166, B:537:0x062b, B:538:0x062f), top: B:567:0x00a6 }] */
    /* JADX WARN: Removed duplicated region for block: B:365:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x025b  */
    @Override // p000X.InterfaceC09450Kv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void CO9(Context context, Intent intent, C0NL c0nl) throws Resources.NotFoundException {
        int iA04;
        int i;
        IllegalStateException th;
        int i2;
        Serializable serializable;
        String string;
        boolean z;
        InterfaceC36362HPn interfaceC36362HPn;
        ThreadSummary threadSummaryA05;
        ThreadKey threadKey;
        ArrayList parcelableArrayListExtra;
        InterfaceC36362HPn interfaceC36362HPn2;
        switch (this.f1656$t) {
            case 0:
                iA04 = C18P.A04(intent, 1903646298);
                MessengerAccountSwitchUiInfo messengerAccountSwitchUiInfo = (MessengerAccountSwitchUiInfo) intent.getParcelableExtra("target_account_switch_ui_info");
                if (messengerAccountSwitchUiInfo != null) {
                    F4O f4o = (F4O) this.A00;
                    CallerContext callerContext = F4O.A14;
                    C34425GQr c34425GQr = f4o.A0B;
                    if (c34425GQr != null) {
                        c34425GQr.A0A(messengerAccountSwitchUiInfo, AbstractC33010Fhl.A00(f4o.getActivity()));
                    }
                } else {
                    String stringExtra = intent.getStringExtra("extra_account_switch_target_uid");
                    if (stringExtra != null && stringExtra.length() != 0) {
                        F4O.A0G((F4O) this.A00, stringExtra);
                    }
                }
                i = 2064644748;
                C0D8.A01(i, iA04);
                return;
            case 1:
                iA04 = C0D8.A00(1603543116);
                ((G4z) this.A00).A01.DGl();
                i = 1287351044;
                C0D8.A01(i, iA04);
                return;
            case 2:
                C56319S0n c56319S0n = (C56319S0n) this.A00;
                if (c56319S0n.A1e) {
                    return;
                }
                Parcelable parcelableExtra = intent.getParcelableExtra("optimistic_thread_key");
                C0CO.A02(parcelableExtra);
                ThreadKey threadKey2 = (ThreadKey) parcelableExtra;
                C18N.A1T(ThreadKey.A0s(threadKey2));
                Parcelable parcelableExtra2 = intent.getParcelableExtra("server_thread_key");
                C0CO.A02(parcelableExtra2);
                ThreadKey threadKey3 = (ThreadKey) parcelableExtra2;
                c56319S0n.A19.A08(threadKey2, threadKey3);
                c56319S0n.A1A.A08(threadKey2, threadKey3);
                return;
            case 3:
                iA04 = C18P.A04(intent, 132575113);
                ArrayList parcelableArrayListExtra2 = intent.getParcelableArrayListExtra("updated_users");
                if (parcelableArrayListExtra2 == null || parcelableArrayListExtra2.isEmpty()) {
                    i = 1339628699;
                } else {
                    Iterator itA0z = C18N.A0z(parcelableArrayListExtra2);
                    while (true) {
                        if (itA0z.hasNext()) {
                            Object next = itA0z.next();
                            C32812FcX c32812FcX = (C32812FcX) this.A00;
                            if (C24750yX.areEqual(next, c32812FcX.A08.A0n)) {
                                C33741Fuq c33741Fuq = c32812FcX.A05;
                                if (c33741Fuq != null) {
                                    c33741Fuq.A00.A1d();
                                }
                            }
                        }
                    }
                    i = 338619271;
                }
                C0D8.A01(i, iA04);
                return;
            case 4:
                iA04 = C0D8.A00(1041795821);
                C24750yX.A0G(intent, 1);
                ArrayList parcelableArrayListExtra3 = intent.getParcelableArrayListExtra("updated_users");
                if (parcelableArrayListExtra3 != null) {
                    FZ5 fz5 = (FZ5) this.A00;
                    if (parcelableArrayListExtra3.contains(fz5.A03)) {
                        C30445ENk c30445ENk = fz5.A02.A00;
                        C30445ENk.A00(c30445ENk.A01, c30445ENk);
                    }
                }
                i = -468544076;
                C0D8.A01(i, iA04);
                return;
            case 5:
                iA04 = C0D8.A00(1314818684);
                C24750yX.A0G(intent, 1);
                ArrayList parcelableArrayListExtra4 = intent.getParcelableArrayListExtra("updated_users");
                if (parcelableArrayListExtra4 == null) {
                    i = -511634145;
                } else {
                    F0B f0b = (F0B) this.A00;
                    C30299EHe c30299EHe = f0b.A0A;
                    if (c30299EHe != null) {
                        ImmutableList immutableListA0d = C18N.A0d(parcelableArrayListExtra4);
                        C35065Gjw c35065Gjw = new C35065Gjw(f0b, 1);
                        C34337GIt c34337GIt = C34337GIt.A05;
                        C24750yX.A0G(c34337GIt, 1);
                        ListenableFuture listenableFutureATu = c30299EHe.A01.ATu(c30299EHe.A00, c34337GIt, immutableListA0d);
                        C24750yX.A0G(listenableFutureATu, 0);
                        AbstractC33075FjX.A00(C2BG.A00, c35065Gjw, listenableFutureATu);
                    }
                    i = -1805713002;
                }
                C0D8.A01(i, iA04);
                return;
            case 6:
                iA04 = C18P.A04(intent, -1839898396);
                Parcelable parcelableExtra3 = intent.getParcelableExtra("user_removed");
                if (parcelableExtra3 == null) {
                    th = AnonymousClass001.A0P("deleted user should not be null");
                    i2 = -625700853;
                    C0D8.A01(i2, iA04);
                    throw th;
                }
                F0B f0b2 = (F0B) this.A00;
                HashSet hashSet = f0b2.A0M;
                if (hashSet != null) {
                    hashSet.add(parcelableExtra3);
                }
                F0B.A02(f0b2);
                i = -223525737;
                C0D8.A01(i, iA04);
                return;
            case 7:
                iA04 = C0D8.A00(451739779);
                GKS gks = (GKS) this.A00;
                synchronized (gks) {
                    gks.A0A = true;
                    gks.A03.Cus("com.facebook.orca.ACTION_KIDS_ENTRY_CHANGED");
                }
                i = -212249218;
                C0D8.A01(i, iA04);
                return;
            case 8:
                iA04 = C0D8.A00(1207235563);
                C24750yX.A0G(context, 0);
                int dimensionPixelSize = context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19001a);
                if (dimensionPixelSize > 0) {
                    C48Q c48q = (C48Q) AbstractC29061Hl.A06(((MessengerKidsProfileSetting) this.A00).A01, 100997);
                    Integer num = C0RG.A00;
                    FXD fxd = new FXD();
                    fxd.A02 = num;
                    fxd.A00 = dimensionPixelSize;
                    fxd.A01 = dimensionPixelSize;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c48q.DCN(fxd);
                }
                i = 117215442;
                C0D8.A01(i, iA04);
                return;
            case 9:
                iA04 = C0D8.A00(2025793362);
                ((F4J) this.A00).A1f(true);
                i = 139583898;
                C0D8.A01(i, iA04);
                return;
            case 10:
                iA04 = C0D8.A00(-1277957251);
                EVZ evz = (EVZ) this.A00;
                evz.A06 = true;
                EVZ.A01(evz);
                i = -257496928;
                C0D8.A01(i, iA04);
                return;
            case 11:
                iA04 = C0D8.A00(-1560133498);
                C30607EVz c30607EVz = (C30607EVz) this.A00;
                NavigationTrigger navigationTrigger = C30607EVz.A1A;
                if (c30607EVz.A0N != null) {
                    ThreadKey threadKey4 = (ThreadKey) intent.getParcelableExtra("pending_thread_key");
                    Preconditions.checkNotNull(threadKey4, "pendingThreadKey should not be null");
                    Preconditions.checkArgument(ThreadKey.A0t(threadKey4));
                    ThreadKey threadKeyBIw = c30607EVz.A0N.BIw();
                    if (threadKey4.equals(threadKeyBIw)) {
                        c30607EVz.A1Z(true);
                        GHX.A00(EnumC32434FKb.A03, (GHX) c30607EVz.A0s.get(), threadKeyBIw, C0RG.A0N, -1, threadKey4.A03);
                        try {
                            ((GKE) c30607EVz.A0C.get()).A02(threadKey4);
                        } catch (C79293mL e) {
                            C18N.A0I(c30607EVz.A0u).softReport("omni_picker", AnonymousClass001.A0Z(threadKey4, "PendingThreadsManager doesn't have pending thread key: ", AnonymousClass001.A0k()), e);
                        }
                        i = 859006553;
                    } else {
                        i = 555712911;
                    }
                } else {
                    i = 859006553;
                }
                C0D8.A01(i, iA04);
                return;
            case 12:
                iA04 = C0D8.A00(756764502);
                C30607EVz c30607EVz2 = (C30607EVz) this.A00;
                NavigationTrigger navigationTrigger2 = C30607EVz.A1A;
                if (c30607EVz2.A0N != null) {
                    ThreadKey threadKey5 = (ThreadKey) intent.getParcelableExtra("pending_thread_key");
                    Preconditions.checkNotNull(threadKey5, "pendingThreadKey should not be null");
                    Preconditions.checkArgument(ThreadKey.A0t(threadKey5));
                    ThreadKey threadKeyBIw2 = c30607EVz2.A0N.BIw();
                    if (threadKey5.equals(threadKeyBIw2)) {
                        C30607EVz.A08((ThreadKey) intent.getParcelableExtra("server_thread_key"), c30607EVz2);
                        Integer num2 = C0RG.A0C;
                        C30607EVz.A0K(c30607EVz2, num2);
                        GHX.A00(EnumC32434FKb.A03, (GHX) c30607EVz2.A0s.get(), threadKeyBIw2, num2, -1, threadKey5.A03);
                        try {
                            ((GKE) c30607EVz2.A0C.get()).A02(threadKey5);
                        } catch (C79293mL e2) {
                            C18N.A0I(c30607EVz2.A0u).softReport("omni_picker", AnonymousClass001.A0Z(threadKey5, "PendingThreadsManager doesn't have pending thread key: ", AnonymousClass001.A0k()), e2);
                        }
                        i = -1627791765;
                    } else {
                        i = -838638937;
                    }
                } else {
                    i = -1627791765;
                }
                C0D8.A01(i, iA04);
                return;
            case 13:
                iA04 = C0D8.A00(1104294598);
                EM9 em9 = (EM9) this.A00;
                synchronized (em9) {
                    try {
                        em9.A05.clear();
                    } catch (Throwable th2) {
                        th = th2;
                        i2 = 916809686;
                        break;
                    }
                }
                i = -902909832;
                C0D8.A01(i, iA04);
                return;
            case 14:
                iA04 = C0D8.A00(-1225334571);
                if (intent.hasExtra("multiple_thread_keys")) {
                    ArrayList parcelableArrayListExtra5 = intent.getParcelableArrayListExtra("multiple_thread_keys");
                    if (parcelableArrayListExtra5 == null) {
                        C18960nH.A0E(C34591Gc2.__redex_internal_original_name, "No thread keys in EXTRA_MULTIPLE_THREAD_KEYS intent");
                        i = -1688355360;
                    } else {
                        Iterator it = parcelableArrayListExtra5.iterator();
                        while (it.hasNext()) {
                            ThreadKey threadKeyA0m = ECF.A0m(it);
                            if (ThreadKey.A0s(threadKeyA0m)) {
                                C34591Gc2.A00((C34591Gc2) this.A00, threadKeyA0m.A03);
                            }
                        }
                        i = -16528431;
                    }
                } else {
                    i = -16528431;
                }
                C0D8.A01(i, iA04);
                return;
            case 15:
                iA04 = C0D8.A00(1830911459);
                C34591Gc2 c34591Gc2 = (C34591Gc2) this.A00;
                if (((FbNetworkManager) c34591Gc2.A07.get()).A0R()) {
                    synchronized (c34591Gc2) {
                        C272118f.A01(67424);
                    }
                }
                i = 1616842841;
                C0D8.A01(i, iA04);
                return;
            case 16:
                iA04 = C0D8.A00(2056499146);
                ThreadSummaryGroupMemberDataProviderImplementation.A00((ThreadSummaryGroupMemberDataProviderImplementation) this.A00);
                i = -1139849702;
                C0D8.A01(i, iA04);
                return;
            case 17:
                iA04 = C18P.A04(intent, 1657700928);
                ArrayList parcelableArrayListExtra6 = intent.getParcelableArrayListExtra("updated_users");
                if (parcelableArrayListExtra6 == null) {
                    i = 606510661;
                } else {
                    GTD gtd = (GTD) this.A00;
                    BlockUserPersistingState blockUserPersistingState = gtd.A0N;
                    if (blockUserPersistingState == null) {
                        C24750yX.A0O("state");
                        throw C0RU.createAndThrow();
                    }
                    if (parcelableArrayListExtra6.contains(blockUserPersistingState.A04)) {
                        GTD.A08(gtd, null);
                        i = 91012471;
                    }
                }
                C0D8.A01(i, iA04);
                return;
            case 18:
                iA04 = C18P.A04(intent, 2090595021);
                if (intent.getParcelableArrayListExtra("updated_users") != null) {
                    C34664GdI.A00((C34664GdI) this.A00);
                }
                i = -2002014175;
                C0D8.A01(i, iA04);
                return;
            case 19:
                iA04 = C18P.A04(intent, 963937015);
                if (intent.getParcelableArrayListExtra("updated_users") != null) {
                    G5s.A00((G5s) this.A00);
                }
                i = -1681546370;
                C0D8.A01(i, iA04);
                return;
            case 20:
                iA04 = C0D8.A00(2097455324);
                ((C124105sr) this.A00).A02();
                i = -1218140688;
                C0D8.A01(i, iA04);
                return;
            case 21:
                iA04 = C0D8.A00(2082503180);
                GBc gBc = ((F4E) this.A00).A03;
                if (gBc == null) {
                    AbstractC165607oQ.A1C();
                    throw C0RU.createAndThrow();
                }
                gBc.A01();
                i = -1903426210;
                C0D8.A01(i, iA04);
                return;
            case 22:
                iA04 = C0D8.A00(-404319519);
                if (AnonymousClass001.A1W(AnonymousClass000.A00(63), intent)) {
                    Integer numA0q = ECI.A0q(intent);
                    GEB geb = (GEB) this.A00;
                    synchronized (geb) {
                        if (C0RG.A0C.equals(numA0q)) {
                            C81243pv c81243pv = geb.A04;
                            if (c81243pv == null || c81243pv.A06() != C0C8.CONNECTED) {
                                geb.A01 = true;
                                geb.notifyAll();
                            } else {
                                C0NH c0nh = geb.A03;
                                if (c0nh != null) {
                                    c0nh.DBI(AnonymousClass001.A0X(geb), "skip cancel waiting response");
                                }
                            }
                        }
                    }
                } else {
                    Bundle extras = intent.getExtras();
                    AnonymousClass066.A00(extras);
                    String string2 = extras.getString(C18M.A00(598));
                    byte[] byteArray = extras.getByteArray("payload");
                    extras.getLong(C18M.A00(555), 0L);
                    GEB geb2 = (GEB) this.A00;
                    synchronized (geb2) {
                        if (geb2.A00 == null && Objects.equal(geb2.A05, string2)) {
                            geb2.A03(byteArray);
                            if (geb2.A04()) {
                                geb2.A00 = geb2.A00();
                            }
                            geb2.notifyAll();
                        }
                    }
                }
                i = 720935590;
                C0D8.A01(i, iA04);
                return;
            case 23:
                iA04 = C0D8.A00(-1790585243);
                C24750yX.A0G(intent, 1);
                Integer numA0q2 = ECI.A0q(intent);
                C24750yX.A0C(numA0q2);
                int iIntValue = numA0q2.intValue();
                if (iIntValue == 0 || iIntValue == 1) {
                    ECG.A1S((AbstractC62992t9) this.A00, true);
                }
                i = 1019392466;
                C0D8.A01(i, iA04);
                return;
            case 24:
                iA04 = C0D8.A00(-912049250);
                C24750yX.A0G(intent, 1);
                FbUserSession fbUserSessionA04 = ((C19p) C272118f.A01(66011)).A04(intent.getExtras());
                ReqContext reqContextA04 = C03H.A04("ThreadUpdateSubscriber", ReqContextTypeResolver.resolveName("ui_components"));
                C32810FcV c32810FcV = (C32810FcV) this.A00;
                try {
                    ArrayList parcelableArrayListExtra7 = intent.getParcelableArrayListExtra("multiple_thread_keys");
                    if (parcelableArrayListExtra7 != null) {
                        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) parcelableArrayListExtra7);
                        C24750yX.A0C(immutableListCopyOf);
                        ThreadKey threadKey6 = c32810FcV.A05;
                        if (threadKey6 != null && immutableListCopyOf.contains(threadKey6)) {
                            Bundle bundleExtra = intent.getBundleExtra("broadcast_extras");
                            if (bundleExtra != null) {
                                serializable = bundleExtra.getSerializable("broadcast_cause");
                                string = bundleExtra.getString(C18M.A00(2129));
                            } else {
                                serializable = null;
                                string = null;
                            }
                            EnumC114065Wr enumC114065Wr = EnumC114065Wr.MESSAGE_SENT_DELTA;
                            if (serializable == enumC114065Wr) {
                                C273418w.A0G(c32810FcV.A04);
                            }
                            EnumC114065Wr enumC114065Wr2 = EnumC114065Wr.READ_RECEIPT;
                            if (serializable == enumC114065Wr2 || serializable == EnumC114065Wr.DELIVERY_RECEIPT) {
                                z = true;
                                interfaceC36362HPn = c32810FcV.A06;
                                if (interfaceC36362HPn != null) {
                                    interfaceC36362HPn.Ca1(z);
                                }
                                if (serializable == enumC114065Wr2 && string != null && (threadSummaryA05 = ((C36611i3) AbstractC165617oR.A0m(c32810FcV.A01, fbUserSessionA04, 16671)).A05(c32810FcV.A05)) != null && threadSummaryA05.A29) {
                                    threadKey = c32810FcV.A05;
                                    if (!ThreadKey.A0m(threadKey) || (threadKey != null && threadKey.A1P())) {
                                        C114775aW.A02((C114775aW) C273418w.A0D(c32810FcV.A03), AbstractC76793hO.A00(644), string);
                                    } else {
                                        C114775aW.A02((C114775aW) C273418w.A0D(c32810FcV.A03), "seen", string);
                                    }
                                }
                                if (serializable == EnumC114065Wr.DELIVERY_RECEIPT) {
                                    FbTraceNode fbTraceNode = bundleExtra != null ? (FbTraceNode) bundleExtra.getParcelable(C18M.A00(1294)) : null;
                                    FhW.A00(fbTraceNode).put("op", "delivery_receipt_rendered");
                                    C273418w.A0G(c32810FcV.A02);
                                    if (fbTraceNode == null) {
                                        throw AnonymousClass001.A0O();
                                    }
                                    Parcelable.Creator creator = FbTraceNode.CREATOR;
                                }
                            } else {
                                z = false;
                                if (serializable == enumC114065Wr) {
                                }
                                interfaceC36362HPn = c32810FcV.A06;
                                if (interfaceC36362HPn != null) {
                                }
                                if (serializable == enumC114065Wr2) {
                                    threadKey = c32810FcV.A05;
                                    if (ThreadKey.A0m(threadKey)) {
                                        C114775aW.A02((C114775aW) C273418w.A0D(c32810FcV.A03), AbstractC76793hO.A00(644), string);
                                    }
                                }
                                if (serializable == EnumC114065Wr.DELIVERY_RECEIPT) {
                                }
                            }
                            C0D8.A01(i, iA04);
                            return;
                        }
                    }
                    if (reqContextA04 != null) {
                        reqContextA04.close();
                    }
                    i = -902491172;
                    C0D8.A01(i, iA04);
                    return;
                } catch (Throwable th3) {
                    try {
                        C0D8.A01(314428393, iA04);
                        throw th3;
                    } catch (Throwable th4) {
                        th = th4;
                        C0GM.A00(reqContextA04, th3);
                        i2 = 1596756243;
                        break;
                    }
                }
            case 25:
                iA04 = C0D8.A00(-1612710008);
                C24750yX.A0G(intent, 1);
                C32810FcV c32810FcV2 = (C32810FcV) this.A00;
                if (c32810FcV2.A06 != null && c32810FcV2.A07 != null && (parcelableArrayListExtra = intent.getParcelableArrayListExtra("updated_users")) != null && parcelableArrayListExtra.contains(c32810FcV2.A07) && (interfaceC36362HPn2 = c32810FcV2.A06) != null) {
                    if (c32810FcV2.A07 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    interfaceC36362HPn2.CdB();
                }
                i = -105925926;
                C0D8.A01(i, iA04);
                return;
            default:
                iA04 = C0D8.A00(911503708);
                C36492HVl c36492HVl = (C36492HVl) this.A00;
                CallerContext callerContext2 = C36492HVl.A0P;
                if (c36492HVl.A0A != null) {
                    ImmutableSet immutableSetA08 = ImmutableSet.A08(intent.getParcelableArrayListExtra("updated_users"));
                    C4GG it2 = c36492HVl.A0A.BMX().iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (immutableSetA08.contains(it2.next())) {
                                C36492HVl.A02(c36492HVl);
                            }
                        }
                    }
                }
                i = -1309950079;
                C0D8.A01(i, iA04);
                return;
        }
    }
}
