package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.messaging.accountswitch.model.MessengerAccountInfo;
import com.facebook.messaging.accountswitch.model.MessengerAccountType;
import com.facebook.messaging.business.search.model.PlatformSearchUserData;
import com.facebook.messaging.graph.plugins.lifecycle.contactmanagement.ContactManagementObserverImplementation;
import com.facebook.messaging.inbox.units.InboxTrackableItem;
import com.facebook.messaging.internalprefs.presence.MessengerInternalPresenceDebugActivity;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.model.threads.ThreadsCollection;
import com.facebook.messaging.nativepagereply.plugins.filters.filtereditemsupplier.FilteredItemSupplierImplementation;
import com.facebook.messaging.neue.threadsettings.ThreadSettingsRtcIntentLoadingActivity;
import com.facebook.messaging.rtc.meetups.speakeasy.model.CallLinkModel;
import com.facebook.messaging.rtc.meetups.speakeasy.model.SpeakeasyRoomOptionsModel;
import com.facebook.messaging.rtc.meetups.speakeasy.model.SpeakeasyShareSheetModel;
import com.facebook.messaging.rtc.meetups.speakeasy.model.SpeakeasyTopicModel;
import com.facebook.messaging.search.constants.DataSourceIdentifier;
import com.facebook.messaging.service.model.virtualfolders.FetchVirtualFolderThreadsResult;
import com.facebook.proxygen.LigerHttpResponseHandler;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.base.Optional;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gdk */
/* loaded from: classes7.dex */
public final class C34692Gdk implements C4G2 {

    /* renamed from: $t */
    public final int f1826$t;
    public final Object A00;

    public C34692Gdk(Object obj, int i) {
        this.f1826$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C4G2
    public /* bridge */ /* synthetic */ void CCM(Object obj, Object obj2) {
        String string;
        AbstractC35279GpM abstractC35279GpM;
        C8L0 c8l0;
        switch (this.f1826$t) {
            case 0:
                InterfaceC93344Yu interfaceC93344Yu = ((C34979GiX) this.A00).A00;
                if (interfaceC93344Yu != null) {
                    interfaceC93344Yu.BnO();
                    return;
                }
                return;
            case 1:
            case 6:
            case 7:
            default:
                return;
            case 2:
                Throwable th = (Throwable) obj2;
                F0B f0b = (F0B) this.A00;
                f0b.A0R = false;
                AbstractC93754aD.A0I(f0b.A0Z).removeCallbacks(f0b.A0f);
                C273418w.A0C(f0b.A0Y).markerEnd(5511668, (short) 3);
                C32841Fd8 c32841Fd8 = f0b.A0D;
                if (c32841Fd8 != null) {
                    String message = th != null ? th.getMessage() : null;
                    C34071G3h c34071G3h = c32841Fd8.A00.A00;
                    AtomicInteger atomicIntegerA15 = C18N.A15();
                    C1YE c1ye = c34071G3h.A03;
                    c1ye.A05("messaging.graph.contactmanagement.ContactManagementLifeCycleInterfaceSpec", "onContactLoadingFailed");
                    try {
                        if (C34071G3h.A00(c34071G3h)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.graph.lifecycle.contactmanagement.ContactManagementObserverImplementation", "onContactLoadingFailed");
                            try {
                                try {
                                    ContactManagementObserverImplementation contactManagementObserverImplementation = c34071G3h.A02;
                                    ContactManagementObserverImplementation.A00(contactManagementObserverImplementation).A00("contact_load_succeed", "false");
                                    G9Q g9qA00 = ContactManagementObserverImplementation.A00(contactManagementObserverImplementation);
                                    String strA00 = C18M.A00(1183);
                                    if (g9qA00.A00 != 0) {
                                        AbstractC93744aC.A0O(g9qA00.A01).flowEndFail(g9qA00.A00, strA00, message);
                                        g9qA00.A00 = 0L;
                                    }
                                    C18P.A18(c1ye);
                                } catch (Exception e) {
                                    throw e;
                                }
                            } catch (Throwable th2) {
                                C18P.A18(c1ye);
                                throw th2;
                            }
                        }
                        return;
                    } finally {
                        c1ye.A00();
                    }
                }
                return;
            case 3:
                C18960nH.A0J("EvidenceTopContactsLoader", "TopFriendsLoader failure", (Throwable) obj2);
                return;
            case 4:
                Iterator it = ((C34084G3x) this.A00).A04.iterator();
                while (it.hasNext()) {
                    ((HP8) it.next()).CCL();
                }
                return;
            case 5:
                C18960nH.A0Q(AbstractC22351AkC.A00(357), (Throwable) obj2, "contactsLoader.onLoadFailed");
                return;
            case 8:
                FilteredItemSupplierImplementation filteredItemSupplierImplementation = (FilteredItemSupplierImplementation) this.A00;
                C51662Qn c51662Qn = (C51662Qn) C273418w.A0D(filteredItemSupplierImplementation.A07);
                FbUserSession fbUserSession = filteredItemSupplierImplementation.A06;
                if (obj2 == null || (string = obj2.toString()) == null) {
                    string = "filtered thread list loading failed";
                }
                c51662Qn.A00(fbUserSession, string);
                EnumC37081iu enumC37081iu = EnumC37081iu.A03;
                filteredItemSupplierImplementation.A04 = filteredItemSupplierImplementation.A03;
                filteredItemSupplierImplementation.A03 = enumC37081iu;
                filteredItemSupplierImplementation.A09.A00("FILTERED_THREAD_LIST", "filtered thread list loading failed");
                return;
            case 9:
                C30601EVp c30601EVp = (C30601EVp) this.A00;
                c30601EVp.A07.A01();
                C4G2 c4g2 = c30601EVp.A04;
                if (c4g2 != null) {
                    c4g2.CCM(obj, obj2);
                    return;
                }
                return;
            case 10:
                FbFragmentActivity fbFragmentActivity = (FbFragmentActivity) this.A00;
                C18960nH.A0E("ThreadSettingsRtcIntentLoading", "Unable to load recommended RTC Contact!");
                fbFragmentActivity.finish();
                return;
            case 11:
                C34027G0u c34027G0u = ((GIX) this.A00).A01;
                if (c34027G0u == null || (c8l0 = (abstractC35279GpM = c34027G0u.A01).A02) == null) {
                    return;
                }
                c8l0.A0d(abstractC35279GpM, false);
                return;
        }
    }

    @Override // p000X.C4G2
    public /* bridge */ /* synthetic */ void CCl(Object obj, Object obj2) {
        C32841Fd8 c32841Fd8;
        C32841Fd8 c32841Fd82;
        ImmutableList immutableList;
        ImmutableList immutableListA00;
        AbstractC35279GpM abstractC35279GpM;
        C8L0 c8l0;
        switch (this.f1826$t) {
            case 0:
                InterfaceC93344Yu interfaceC93344Yu = ((C34979GiX) this.A00).A00;
                if (interfaceC93344Yu != null) {
                    interfaceC93344Yu.BnO();
                    return;
                }
                return;
            case 1:
                C32649FTj c32649FTj = (C32649FTj) obj;
                boolean zA0V = C24750yX.A0V(c32649FTj, obj2);
                if (!(obj2 instanceof M1S)) {
                    obj2 = null;
                }
                ((C476427v) C273418w.A0D(((C207329sh) this.A00).A00)).A03(new C195019Hy(c32649FTj.A00, AnonymousClass001.A1S(obj2), zA0V ? 1 : 0));
                return;
            case 2:
                F0B f0b = (F0B) this.A00;
                f0b.A0R = false;
                AbstractC93754aD.A0I(f0b.A0Z).removeCallbacks(f0b.A0f);
                C273418w.A0C(f0b.A0Y).markerEnd(5511668, (short) 2);
                int iA04 = AbstractC22359AkK.A04(f0b.A08.A02);
                if (obj2 != null && (c32841Fd82 = f0b.A0D) != null) {
                    C34071G3h c34071G3h = c32841Fd82.A00.A00;
                    AtomicInteger atomicIntegerA15 = C18N.A15();
                    C1YE c1ye = c34071G3h.A03;
                    c1ye.A05("messaging.graph.contactmanagement.ContactManagementLifeCycleInterfaceSpec", "onContactLoadingSuccess");
                    try {
                        if (C34071G3h.A00(c34071G3h)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.graph.lifecycle.contactmanagement.ContactManagementObserverImplementation", "onContactLoadingSuccess");
                            try {
                                try {
                                    ContactManagementObserverImplementation contactManagementObserverImplementation = c34071G3h.A02;
                                    G9Q g9qA00 = ContactManagementObserverImplementation.A00(contactManagementObserverImplementation);
                                    String strValueOf = String.valueOf(iA04);
                                    if (g9qA00.A00 != 0) {
                                        AbstractC93744aC.A0O(g9qA00.A01).flowAnnotate(g9qA00.A00, "contact_loaded_count", strValueOf);
                                    }
                                    ContactManagementObserverImplementation.A00(contactManagementObserverImplementation).A00("contact_load_succeed", "true");
                                } catch (Exception e) {
                                    throw e;
                                }
                            } finally {
                                C18P.A18(c1ye);
                            }
                        }
                    } finally {
                        c1ye.A00();
                    }
                }
                if (iA04 != 0 || (c32841Fd8 = f0b.A0D) == null) {
                    return;
                }
                c32841Fd8.A00();
                return;
            case 3:
                C36061h6 c36061h6 = (C36061h6) obj2;
                ImmutableList immutableListM410of = ImmutableList.m410of();
                ImmutableList immutableListA01 = null;
                if (c36061h6 != C36061h6.A0F && c36061h6 != null) {
                    ImmutableList immutableList2 = c36061h6.A08;
                    if (immutableList2 != null) {
                        FZE fze = (FZE) this.A00;
                        ImmutableList.Builder builder = ImmutableList.builder();
                        C4GG c4ggA0e = C18N.A0e(immutableList2);
                        while (c4ggA0e.hasNext()) {
                            User userA0Z = C18N.A0Z(c4ggA0e);
                            if (!C24750yX.areEqual(userA0Z.A17, fze.A03)) {
                                builder.add((Object) userA0Z);
                            }
                        }
                        immutableListM410of = C1C4.A01(builder);
                    }
                    ImmutableList immutableList3 = c36061h6.A05;
                    if (immutableList3 != null) {
                        FZE fze2 = (FZE) this.A00;
                        if (!immutableList3.isEmpty()) {
                            ImmutableList.Builder builder2 = ImmutableList.builder();
                            C4GG c4ggA0e2 = C18N.A0e(immutableList3);
                            while (c4ggA0e2.hasNext()) {
                                User userA0Z2 = C18N.A0Z(c4ggA0e2);
                                if (!C24750yX.areEqual(userA0Z2.A17, fze2.A03)) {
                                    builder2.add((Object) userA0Z2);
                                }
                            }
                            immutableListA01 = C1C4.A01(builder2);
                        }
                    }
                }
                InterfaceC36292HMt interfaceC36292HMt = ((FZE) this.A00).A02;
                if (interfaceC36292HMt != null) {
                    C24750yX.A0F(immutableListM410of);
                    interfaceC36292HMt.CCk(immutableListM410of, immutableListA01);
                    return;
                }
                return;
            case 4:
                EGX egx = (EGX) obj2;
                C24750yX.A0G(egx, 1);
                MessagesCollection messagesCollection = egx.A01;
                Iterator it = ((C34084G3x) this.A00).A04.iterator();
                if (messagesCollection != null) {
                    while (it.hasNext()) {
                        ((HP8) it.next()).CCj(messagesCollection);
                    }
                    return;
                } else {
                    while (it.hasNext()) {
                        ((HP8) it.next()).CCL();
                    }
                    return;
                }
            case 5:
                C36061h6 c36061h62 = (C36061h6) obj2;
                MessengerInternalPresenceDebugActivity messengerInternalPresenceDebugActivity = (MessengerInternalPresenceDebugActivity) this.A00;
                messengerInternalPresenceDebugActivity.A01 = c36061h62;
                if (c36061h62 == null || (immutableList = c36061h62.A07) == null) {
                    return;
                }
                MessengerInternalPresenceDebugActivity.A1C(messengerInternalPresenceDebugActivity, immutableList);
                return;
            case 6:
            case 7:
            default:
                return;
            case 8:
                FetchVirtualFolderThreadsResult fetchVirtualFolderThreadsResult = (FetchVirtualFolderThreadsResult) obj2;
                C24750yX.A0G(fetchVirtualFolderThreadsResult, 1);
                FilteredItemSupplierImplementation filteredItemSupplierImplementation = (FilteredItemSupplierImplementation) this.A00;
                ((C51662Qn) C273418w.A0D(filteredItemSupplierImplementation.A07)).A01(filteredItemSupplierImplementation.A06, fetchVirtualFolderThreadsResult.A01().A01.isEmpty() ? LigerHttpResponseHandler.DEFAULT_REASON : "none_empty");
                return;
            case 9:
                C33847Fwp c33847Fwp = (C33847Fwp) obj2;
                C30601EVp c30601EVp = (C30601EVp) this.A00;
                C30601EVp.A08(c30601EVp, c33847Fwp, false);
                C4G2 c4g2 = c30601EVp.A04;
                if (c4g2 != null) {
                    c4g2.CCl(obj, c33847Fwp);
                    return;
                }
                return;
            case 10:
                ThreadSettingsRtcIntentLoadingActivity.A1A((C36061h6) obj2, (ThreadSettingsRtcIntentLoadingActivity) this.A00);
                return;
            case 11:
                C36061h6 c36061h63 = (C36061h6) obj2;
                GIX gix = (GIX) this.A00;
                C34027G0u c34027G0u = gix.A01;
                if (c34027G0u != null && (c8l0 = (abstractC35279GpM = c34027G0u.A01).A02) != null) {
                    c8l0.A0d(abstractC35279GpM, false);
                }
                if (c36061h63 == null) {
                    immutableListA00 = C18N.A0c();
                } else {
                    C36171hI c36171hI = c36061h63.A01;
                    ImmutableList immutableList4 = c36171hI != null ? c36171hI.A00 : null;
                    if (C0DB.A00(immutableList4)) {
                        ImmutableList[] immutableListArr = {(ImmutableList) Optional.fromNullable(immutableList4).mo10or(ImmutableList.m410of()), GIX.A00(c36061h63)};
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        HashSet hashSetA0x = AnonymousClass001.A0x();
                        int i = 0;
                        do {
                            arrayListA0t.addAll(AbstractC33268Fmi.A00(immutableListArr[i], hashSetA0x));
                            i++;
                        } while (i < 2);
                        immutableListA00 = C18N.A0d(arrayListA0t);
                    } else {
                        immutableListA00 = GIX.A00(c36061h63);
                    }
                }
                C34027G0u c34027G0u2 = gix.A01;
                if (c34027G0u2 != null) {
                    ImmutableList.Builder builder3 = ImmutableList.builder();
                    C4GG c4ggA0e3 = C18N.A0e(immutableListA00);
                    int i2 = 0;
                    while (c4ggA0e3.hasNext()) {
                        User userA0Z3 = C18N.A0Z(c4ggA0e3);
                        F36 f36 = (F36) c34027G0u2.A01;
                        C8BU c8bu = (C8BU) C273418w.A0D(f36.A03);
                        FbUserSession fbUserSession = c34027G0u2.A00;
                        UserKey userKey = userA0Z3.A0n;
                        C24750yX.A0C(userKey);
                        User userA00 = c8bu.A00(fbUserSession, userKey);
                        if (userA00 != null) {
                            userA0Z3 = userA00;
                        }
                        if (!C24750yX.areEqual(userA0Z3.A17, ECH.A0i(f36.A02).A17) && !userA0Z3.A27 && !userA0Z3.A0E() && !userA0Z3.A0C() && userA0Z3.A02() == C2MA.NOT_BLOCKED) {
                            int i3 = i2 + 1;
                            if (i2 >= 60) {
                                AbstractC35279GpM abstractC35279GpM2 = c34027G0u2.A01;
                                abstractC35279GpM2.A08 = builder3.build();
                                abstractC35279GpM2.ClA();
                                return;
                            }
                            builder3.add((Object) userA0Z3);
                            i2 = i3;
                        }
                    }
                    AbstractC35279GpM abstractC35279GpM22 = c34027G0u2.A01;
                    abstractC35279GpM22.A08 = builder3.build();
                    abstractC35279GpM22.ClA();
                    return;
                }
                return;
            case 12:
                ((EVj) this.A00).A0N = false;
                return;
        }
    }

    @Override // p000X.C4G2
    public /* bridge */ /* synthetic */ void CD3(ListenableFuture listenableFuture, Object obj) {
        AbstractC35279GpM abstractC35279GpM;
        C8L0 c8l0;
        switch (this.f1826$t) {
            case 8:
                FilteredItemSupplierImplementation filteredItemSupplierImplementation = (FilteredItemSupplierImplementation) this.A00;
                EnumC37081iu enumC37081iu = EnumC37081iu.A02;
                filteredItemSupplierImplementation.A04 = filteredItemSupplierImplementation.A03;
                filteredItemSupplierImplementation.A03 = enumC37081iu;
                filteredItemSupplierImplementation.A09.A00("FILTERED_THREAD_LIST", "filtered thread list async loading started");
                break;
            case 9:
                C30601EVp c30601EVp = (C30601EVp) this.A00;
                c30601EVp.A07.A02(C0RG.A00, null);
                C4G2 c4g2 = c30601EVp.A04;
                if (c4g2 != null) {
                    c4g2.CD3(listenableFuture, obj);
                    break;
                }
                break;
            case 11:
                C34027G0u c34027G0u = ((GIX) this.A00).A01;
                if (c34027G0u != null && (c8l0 = (abstractC35279GpM = c34027G0u.A01).A02) != null) {
                    c8l0.A0d(abstractC35279GpM, true);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:337:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:458:0x03b9  */
    /* JADX WARN: Removed duplicated region for block: B:552:0x05d8  */
    /* JADX WARN: Removed duplicated region for block: B:626:? A[RETURN, SYNTHETIC] */
    @Override // p000X.C4G2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void CHR(Object obj, Object obj2) {
        C31387Elm c31387ElmA0w;
        C31666EqT c31666EqT;
        C31387Elm c31387ElmA0w2;
        HT4 ht4;
        C31666EqT c31666EqT2;
        HT4 ht4A0J;
        String strA0t;
        String string;
        HT4 ht4A0O;
        C31387Elm c31387ElmA0w3;
        HT4 ht42;
        HT4 ht4A0J2;
        C31387Elm c31387ElmA0w4;
        HT4 ht43;
        HT4 ht4A0J3;
        EVS evs;
        C36051h5 c36051h5;
        ImmutableList immutableListCopyOf;
        int i;
        Object[] objArr;
        ThreadsCollection threadsCollectionA01;
        ImmutableList immutableList;
        ImmutableList immutableListM410of;
        boolean z;
        SpeakeasyTopicModel speakeasyTopicModelA03;
        GCj gCj;
        C34416GQh c34416GQh;
        boolean z2;
        switch (this.f1826$t) {
            case 0:
                HT4 ht44 = (HT4) obj2;
                C24750yX.A0G(ht44, 1);
                C34979GiX c34979GiX = (C34979GiX) this.A00;
                C34188GBp c34188GBp = (C34188GBp) C273418w.A0D(c34979GiX.A03);
                c34188GBp.A01();
                C31666EqT c31666EqT3 = (C31666EqT) ht44.A0O(C31666EqT.class, 458178189);
                if (c31666EqT3 != null && (c31387ElmA0w = c31666EqT3.A0w()) != null && c31387ElmA0w.A0N(C31386Ell.class, -2116034858) != null && (c31666EqT = (C31666EqT) ht44.A0O(C31666EqT.class, 458178189)) != null && (c31387ElmA0w2 = c31666EqT.A0w()) != null && (ht4 = (HT4) c31387ElmA0w2.A0N(C31386Ell.class, -2116034858)) != null && ht4.A0L(-225719455, C31385Elk.class, -1297415965) != null && ((c31666EqT2 = (C31666EqT) ht44.A0O(C31666EqT.class, 458178189)) == null || (c31387ElmA0w4 = c31666EqT2.A0w()) == null || (ht43 = (HT4) c31387ElmA0w4.A0N(C31386Ell.class, -2116034858)) == null || (ht4A0J3 = C18N.A0J(ht43, C31385Elk.class, -225719455, -1297415965)) == null || !AbstractC22353AkE.A0p(ht4A0J3, C31384Elj.class, 1779104089).isEmpty())) {
                    C31666EqT c31666EqT4 = (C31666EqT) ht44.A0O(C31666EqT.class, 458178189);
                    ImmutableList immutableListA0p = (c31666EqT4 == null || (c31387ElmA0w3 = c31666EqT4.A0w()) == null || (ht42 = (HT4) c31387ElmA0w3.A0N(C31386Ell.class, -2116034858)) == null || (ht4A0J2 = C18N.A0J(ht42, C31385Elk.class, -225719455, -1297415965)) == null) ? null : AbstractC22353AkE.A0p(ht4A0J2, C31384Elj.class, 1779104089);
                    if (immutableListA0p == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    C4GG c4ggA0e = C18N.A0e(immutableListA0p);
                    while (c4ggA0e.hasNext()) {
                        HT4 ht4A0K = AbstractC165647oU.A0K(AbstractC93734aB.A0V(c4ggA0e), C31383Eli.class, 1658939685, 1567580086);
                        HT4 ht4A0J4 = C18N.A0J(ht4A0K, C31381Elg.class, -309425751, -671962733);
                        if (ht4A0J4 != null && ht4A0J4.A0m() != null && (ht4A0J = C18N.A0J(ht4A0K, C31381Elg.class, -309425751, -671962733)) != null && ht4A0J.A0l() != null) {
                            HT4 ht4A0J5 = C18N.A0J(ht4A0K, C31381Elg.class, -309425751, -671962733);
                            if (ht4A0J5 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            String strA0t2 = ht4A0J5.A0t(-1843381686);
                            String strA0l = ht4A0J5.A0l();
                            boolean booleanValue = ht4A0K.getBooleanValue(1880231575);
                            String strA0m = ht4A0J5.A0m();
                            if (strA0m != null) {
                                HT4 ht4A0J6 = C18N.A0J(ht4A0K, C31382Elh.class, -686569289, -1225834311);
                                if (ht4A0J6 != null) {
                                    strA0t = ht4A0J6.A0t(-1938933922);
                                    string = AbstractC93764aE.A0R(ht4A0J6, -1944554010).toString();
                                } else {
                                    strA0t = null;
                                    string = null;
                                }
                                String strA0n = null;
                                MessengerAccountType messengerAccountType = MessengerAccountInfo.A0H;
                                if (booleanValue) {
                                    messengerAccountType = MessengerAccountType.A09;
                                }
                                boolean z3 = !booleanValue;
                                HT4 ht4A0O2 = ECF.A0O(ht4A0J5, C31380Elf.class, 1456380698);
                                if (ht4A0O2 != null && ht4A0O2.A0n() != null && (ht4A0O = ECF.A0O(ht4A0J5, C31380Elf.class, 1456380698)) != null) {
                                    strA0n = ht4A0O.A0n();
                                }
                                MessengerAccountInfo messengerAccountInfo = new MessengerAccountInfo(messengerAccountType, strA0t, strA0l, strA0n, strA0t2, string, null, strA0m, 0, -1L, 0L, false, false, false, false, booleanValue, z3);
                                String str = messengerAccountInfo.A0A;
                                if (str != null) {
                                    C28051Cd c28051CdA0K = C18O.A0K(C30721Ph.A0E, str);
                                    synchronized (c34188GBp) {
                                        try {
                                            String strA00 = messengerAccountInfo.A00();
                                            C48c c48cA0A = C273418w.A0A(c34188GBp.A00);
                                            c48cA0A.CkF(c28051CdA0K, strA00);
                                            c48cA0A.commit();
                                        } catch (JSONException unused) {
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                InterfaceC93344Yu interfaceC93344Yu = c34979GiX.A00;
                if (interfaceC93344Yu != null) {
                    interfaceC93344Yu.BnO();
                    return;
                }
                return;
            case 1:
            case 3:
            case 4:
            case 5:
            case 11:
            default:
                return;
            case 2:
                C36061h6 c36061h6 = (C36061h6) obj2;
                F0B f0b = (F0B) this.A00;
                C273418w.A0C(f0b.A0Y).markerPoint(5511668, "new_result_update");
                if (c36061h6 != null) {
                    f0b.A08 = c36061h6;
                    C32841Fd8 c32841Fd8 = f0b.A0D;
                    if (c32841Fd8 != null) {
                        C34071G3h c34071G3h = c32841Fd8.A00.A00;
                        C18N.A19();
                        C1YE c1ye = c34071G3h.A03;
                        c1ye.A05("messaging.graph.contactmanagement.ContactManagementLifeCycleInterfaceSpec", "onContactNewResult");
                        c1ye.A00();
                    }
                }
                f0b.A1Y();
                return;
            case 6:
                C36061h6 c36061h62 = (C36061h6) obj2;
                evs = (EVS) this.A00;
                if (!evs.isAdded() || c36061h62 == null) {
                    return;
                }
                ImmutableList immutableList2 = c36061h62.A09;
                evs.A04 = immutableList2;
                if (immutableList2 != null) {
                    c36051h5 = evs.A01;
                    break;
                } else {
                    return;
                }
                break;
            case 7:
                C36061h6 c36061h63 = (C36061h6) obj2;
                evs = (EVS) this.A00;
                if (!evs.isAdded() || c36061h63 == null) {
                    return;
                }
                ImmutableList immutableList3 = c36061h63.A07;
                evs.A03 = immutableList3;
                if (immutableList3 != null) {
                    c36051h5 = evs.A00;
                    break;
                } else {
                    return;
                }
                break;
            case 8:
                FetchVirtualFolderThreadsResult fetchVirtualFolderThreadsResult = (FetchVirtualFolderThreadsResult) obj2;
                C24750yX.A0I(obj, fetchVirtualFolderThreadsResult);
                FilteredItemSupplierImplementation filteredItemSupplierImplementation = (FilteredItemSupplierImplementation) this.A00;
                filteredItemSupplierImplementation.A01 = fetchVirtualFolderThreadsResult;
                EnumC37081iu enumC37081iu = fetchVirtualFolderThreadsResult.A01().A02 ? EnumC37081iu.A05 : EnumC37081iu.A04;
                filteredItemSupplierImplementation.A04 = filteredItemSupplierImplementation.A03;
                filteredItemSupplierImplementation.A03 = enumC37081iu;
                filteredItemSupplierImplementation.A09.A00("FILTERED_THREAD_LIST", "filtered thread list result changed");
                C271918d c271918dA00 = C271918d.A00(68092);
                EnumC28201Db enumC28201DbA01 = filteredItemSupplierImplementation.A0A.A01();
                if (enumC28201DbA01 == EnumC28201Db.A06) {
                    C36711iD c36711iD = (C36711iD) c271918dA00.get();
                    FbUserSession fbUserSession = filteredItemSupplierImplementation.A06;
                    if (c36711iD.A02(fbUserSession)) {
                        C271918d c271918dA002 = C271918d.A00(69162);
                        String str2 = ((FbUserSessionImpl) fbUserSession).A00;
                        FetchVirtualFolderThreadsResult fetchVirtualFolderThreadsResult2 = filteredItemSupplierImplementation.A01;
                        if (fetchVirtualFolderThreadsResult2 == null || (threadsCollectionA01 = fetchVirtualFolderThreadsResult2.A01()) == null || (immutableList = threadsCollectionA01.A01) == null) {
                            return;
                        }
                        int size = immutableList.size();
                        for (int i2 = filteredItemSupplierImplementation.A00; i2 < size; i2++) {
                            ((C3MG) c271918dA002.get()).A03(fbUserSession, enumC28201DbA01, str2, AbstractC93734aB.A15(((ThreadSummary) immutableList.get(i2)).A0i), i2);
                        }
                        filteredItemSupplierImplementation.A00 = immutableList.size();
                        return;
                    }
                    return;
                }
                return;
            case 9:
                C33847Fwp c33847Fwp = (C33847Fwp) obj2;
                C30601EVp c30601EVp = (C30601EVp) this.A00;
                C30601EVp.A08(c30601EVp, c33847Fwp, true);
                C4G2 c4g2 = c30601EVp.A04;
                if (c4g2 != null) {
                    c4g2.CHR(obj, c33847Fwp);
                    return;
                }
                return;
            case 10:
                ThreadSettingsRtcIntentLoadingActivity.A1A((C36061h6) obj2, (ThreadSettingsRtcIntentLoadingActivity) this.A00);
                return;
            case 12:
                ImmutableList immutableList4 = (ImmutableList) obj2;
                EVj eVj = (EVj) this.A00;
                if (eVj.A0M) {
                    ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                    if (immutableList4 == null || immutableList4.isEmpty()) {
                        immutableListM410of = ImmutableList.m410of();
                    } else {
                        C4GG c4ggA0e2 = C18N.A0e(immutableList4);
                        String str3 = null;
                        int i3 = 0;
                        while (true) {
                            if (c4ggA0e2.hasNext()) {
                                String str4 = ((G48) c4ggA0e2.next()).A04;
                                if (str4 == null || C24750yX.areEqual(str3, str4) || (i3 = i3 + 1) <= 1) {
                                    str3 = str4;
                                } else {
                                    z = true;
                                }
                            } else {
                                z = false;
                            }
                        }
                        C4GG c4ggA0e3 = C18N.A0e(immutableList4);
                        String str5 = null;
                        while (c4ggA0e3.hasNext()) {
                            G48 g48 = (G48) c4ggA0e3.next();
                            String str6 = g48.A04;
                            if (z && str6 != null && !C24750yX.areEqual(str5, str6)) {
                                InterfaceC36423HSd interfaceC36423HSdA01 = EVj.A01(eVj, g48);
                                builderA0x.add((Object) new EEv(interfaceC36423HSdA01, null, G3Q.A00(interfaceC36423HSdA01, AbstractC33314FnU.A00(interfaceC36423HSdA01.AxF()), str6, g48.A01), null, null));
                            }
                            DataSourceIdentifier dataSourceIdentifier = eVj.A07;
                            if (dataSourceIdentifier != null) {
                                Object obj3 = g48.A02;
                                if (obj3 instanceof PlatformSearchUserData) {
                                    InterfaceC36423HSd interfaceC36423HSdA012 = EVj.A01(eVj, g48);
                                    C24750yX.A0K(obj3, "null cannot be cast to non-null type com.facebook.messaging.business.search.model.PlatformSearchUserData");
                                    builderA0x.add((Object) EEv.A01(interfaceC36423HSdA012, new C30246EEu((PlatformSearchUserData) obj3, null, null, null, null, dataSourceIdentifier, C51b.A0U, null, null, null, null)));
                                } else if (obj3 instanceof ThreadSummary) {
                                    ThreadSummary threadSummary = (ThreadSummary) obj3;
                                    if (threadSummary != null) {
                                        builderA0x.add((Object) EEv.A01(EVj.A01(eVj, g48), C30246EEu.A00(null, threadSummary, dataSourceIdentifier, C1070551c.A01(threadSummary))));
                                    }
                                } else if (obj3 instanceof User) {
                                    C24750yX.A0K(obj3, AbstractC22351AkC.A00(659));
                                    User user = (User) obj3;
                                    C51b c51bA0t = ECF.A0t(user);
                                    DataSourceIdentifier dataSourceIdentifier2 = eVj.A07;
                                    if (dataSourceIdentifier2 != null) {
                                        builderA0x.add((Object) EEv.A01(EVj.A01(eVj, g48), C30246EEu.A03(null, dataSourceIdentifier2, c51bA0t, user)));
                                    }
                                }
                            }
                            str5 = str6;
                        }
                        immutableListM410of = builderA0x.build();
                    }
                    C24750yX.A0C(immutableListM410of);
                    eVj.A0H = immutableListM410of;
                    eVj.A1X();
                    return;
                }
                return;
            case 13:
                CallLinkModel callLinkModel = (CallLinkModel) obj2;
                C35465Gsm c35465Gsm = ((EW4) this.A00).A0H;
                C24750yX.A0G(callLinkModel, 0);
                Gt5 gt5 = c35465Gsm.A0H;
                InterfaceC36404HRe interfaceC36404HRe = gt5.A09;
                if (!(interfaceC36404HRe.B0k().A09 instanceof C35449GsT)) {
                    return;
                }
                C35449GsT c35449GsT = (C35449GsT) interfaceC36404HRe.B0k().A09;
                if (c35449GsT == null) {
                    throw AnonymousClass001.A0O();
                }
                SpeakeasyShareSheetModel speakeasyShareSheetModel = c35449GsT.A00;
                if (speakeasyShareSheetModel == null) {
                    return;
                }
                InterfaceC36404HRe interfaceC36404HRe2 = gt5.A09;
                G6B g6bB0n = interfaceC36404HRe2.B0n();
                FOP fop = speakeasyShareSheetModel.A00;
                Integer num = speakeasyShareSheetModel.A08;
                String str7 = speakeasyShareSheetModel.A0A;
                String str8 = speakeasyShareSheetModel.A0B;
                InboxTrackableItem inboxTrackableItem = speakeasyShareSheetModel.A01;
                ImmutableList immutableList5 = speakeasyShareSheetModel.A05;
                boolean z4 = speakeasyShareSheetModel.A0E;
                boolean z5 = speakeasyShareSheetModel.A0F;
                String str9 = speakeasyShareSheetModel.A0C;
                User user2 = speakeasyShareSheetModel.A04;
                String str10 = speakeasyShareSheetModel.A0D;
                ImmutableMap immutableMap = speakeasyShareSheetModel.A07;
                ImmutableList immutableList6 = speakeasyShareSheetModel.A06;
                Long lValueOf = Long.valueOf(callLinkModel.A02);
                C273418w.A0G(gt5.A01);
                C3MV c3mv = (C3MV) AbstractC272018e.A05(99978);
                String str11 = callLinkModel.A0I;
                C24750yX.A0C(str11);
                if (str11.length() == 0 || str11.equals(C3MV.A01()) || str11.equals(C3MV.A02(c3mv))) {
                    SpeakeasyRoomOptionsModel speakeasyRoomOptionsModel = callLinkModel.A05;
                    if (speakeasyRoomOptionsModel == null || !speakeasyRoomOptionsModel.A00) {
                        speakeasyTopicModelA03 = c3mv.A03();
                        C2N6.A07(speakeasyTopicModelA03, "topic");
                        SpeakeasyShareSheetModel speakeasyShareSheetModel2 = new SpeakeasyShareSheetModel(fop, inboxTrackableItem, callLinkModel, speakeasyTopicModelA03, user2, immutableList5, immutableList6, immutableMap, num, lValueOf, str7, str8, str9, str10, z4, z5);
                        C35449GsT c35449GsT2 = new C35449GsT();
                        c35449GsT2.A00 = speakeasyShareSheetModel2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        g6bB0n.A09 = c35449GsT2;
                        c34416GQh = interfaceC36404HRe2.B0k().A0G;
                        C2N6.A06(c34416GQh);
                        if (c34416GQh != null) {
                            throw AnonymousClass001.A0R("getActionsSource");
                        }
                        FOP fop2 = c34416GQh.A00;
                        String str12 = c34416GQh.A06;
                        InboxTrackableItem inboxTrackableItem2 = c34416GQh.A01;
                        boolean z6 = c34416GQh.A0B;
                        boolean z7 = c34416GQh.A0C;
                        boolean z8 = c34416GQh.A0D;
                        boolean z9 = c34416GQh.A0E;
                        boolean z10 = c34416GQh.A0F;
                        String str13 = c34416GQh.A07;
                        String str14 = c34416GQh.A08;
                        ImmutableList immutableList7 = c34416GQh.A03;
                        String str15 = c34416GQh.A09;
                        ImmutableList immutableList8 = c34416GQh.A04;
                        ImmutableMap immutableMap2 = c34416GQh.A05;
                        ThreadKey threadKey = c34416GQh.A02;
                        HashSet hashSetA0y = C18N.A0y(c34416GQh.A0A);
                        C33879FxU c33879FxU = (C33879FxU) C273418w.A0D(gt5.A01);
                        long j = callLinkModel.A02;
                        if (j <= C273418w.A00(c33879FxU.A00) || Long.valueOf(j) == null) {
                            z2 = speakeasyShareSheetModel.A0B.equals("create_mode");
                        }
                        g6bB0n.A0G = new C34416GQh(fop2, inboxTrackableItem2, threadKey, immutableList7, immutableList8, immutableMap2, str12, str13, str14, str15, hashSetA0y, z6, z7, z8, z9, z10, z2);
                        InterfaceC36404HRe.A00(g6bB0n, interfaceC36404HRe2);
                        return;
                    }
                    gCj = new GCj();
                    gCj.A01(C3MV.A02(c3mv));
                    gCj.A00("\u1f3a4");
                    gCj.A00 = 0;
                } else {
                    C272118f.A01(65574);
                    gCj = new GCj();
                    gCj.A01(callLinkModel.A0I);
                    String str16 = callLinkModel.A09;
                    if (str16 != null) {
                        gCj.A00(str16);
                    }
                }
                speakeasyTopicModelA03 = new SpeakeasyTopicModel(gCj);
                C2N6.A07(speakeasyTopicModelA03, "topic");
                SpeakeasyShareSheetModel speakeasyShareSheetModel22 = new SpeakeasyShareSheetModel(fop, inboxTrackableItem, callLinkModel, speakeasyTopicModelA03, user2, immutableList5, immutableList6, immutableMap, num, lValueOf, str7, str8, str9, str10, z4, z5);
                C35449GsT c35449GsT22 = new C35449GsT();
                c35449GsT22.A00 = speakeasyShareSheetModel22;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                g6bB0n.A09 = c35449GsT22;
                c34416GQh = interfaceC36404HRe2.B0k().A0G;
                C2N6.A06(c34416GQh);
                if (c34416GQh != null) {
                }
                break;
        }
        c36051h5.AEA();
        if (evs.A04 == null && evs.A03 == null) {
            immutableListCopyOf = ImmutableList.m410of();
        } else {
            LinkedHashMap linkedHashMapA10 = C18N.A10();
            ImmutableList immutableList9 = evs.A03;
            if (immutableList9 != null) {
                C4GG it = immutableList9.iterator();
                while (it.hasNext()) {
                    User userA0Z = C18N.A0Z(it);
                    linkedHashMapA10.put(userA0Z.A17, userA0Z);
                }
            }
            ImmutableList immutableList10 = evs.A04;
            if (immutableList10 != null) {
                C4GG it2 = immutableList10.iterator();
                while (it2.hasNext()) {
                    User userA0Z2 = C18N.A0Z(it2);
                    linkedHashMapA10.put(userA0Z2.A17, userA0Z2);
                }
            }
            immutableListCopyOf = ImmutableList.copyOf(linkedHashMapA10.values());
        }
        ArrayList arrayListA01 = AbstractC29301Ir.A01(10);
        C4GG it3 = immutableListCopyOf.iterator();
        int i4 = 0;
        while (it3.hasNext()) {
            User userA0Z3 = C18N.A0Z(it3);
            if (i4 >= 10 || userA0Z3.A06() == null) {
                evs.A02.A01.A07(arrayListA01);
                evs.A02.A01.setVisibility(0);
                if (immutableListCopyOf.size() == 0) {
                    if (immutableListCopyOf.size() == 1) {
                        i = 2132024391;
                        objArr = new Object[]{ECH.A0g(immutableListCopyOf, 0).firstName};
                    } else {
                        int size2 = immutableListCopyOf.size();
                        String str17 = ECH.A0g(immutableListCopyOf, 0).firstName;
                        Name nameA0g = ECH.A0g(immutableListCopyOf, 1);
                        if (size2 == 2) {
                            i = 2132024392;
                            objArr = new Object[]{str17, nameA0g.firstName};
                        } else {
                            i = 2132024393;
                            objArr = new Object[]{str17, nameA0g.firstName, ECH.A0g(immutableListCopyOf, 2).firstName};
                        }
                    }
                    evs.A02.A00.setText(evs.getString(i, objArr));
                    evs.A02.A00.setVisibility(0);
                    return;
                }
                return;
            }
            Uri uriA04 = null;
            try {
                uriA04 = C0C4.A04(userA0Z3.A06());
            } catch (SecurityException | UnsupportedOperationException unused2) {
            }
            arrayListA01.add(uriA04);
            i4++;
        }
        evs.A02.A01.A07(arrayListA01);
        evs.A02.A01.setVisibility(0);
        if (immutableListCopyOf.size() == 0) {
        }
    }
}
