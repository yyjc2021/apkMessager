package p000X;

import android.content.res.Resources;
import android.os.Parcelable;
import android.text.SpannableStringBuilder;
import android.text.style.RelativeSizeSpan;
import androidx.media.AudioAttributesCompat;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.composer.stax.theme.model.MigComposerColorTheme;
import com.facebook.messaging.msys.thread.writewithai.event.WriteWithAiPillSelectedEvent;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.callmanager.gen.CallApi;
import com.facebook.rsys.ended.gen.EndedModel;
import com.facebook.rsys.state.gen.State;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.commmunitymessaging.role.participantmetadata.CommunityRoleParticipantMetadata;
import com.facebook.xapp.messaging.composer.gallery.logging.event.GalleryHdSelectLoggingEvent;
import com.facebook.xapp.messaging.composer.gallery.logging.event.GalleryHdUnselectLoggingEvent;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.8qI */
/* loaded from: classes5.dex */
public final class C186598qI extends C0RQ implements Function2 {

    /* renamed from: $t */
    public final int f442$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C186598qI(Object obj, int i) {
        super(2);
        this.f442$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A00(State state, AbstractC186988qx abstractC186988qx, AbstractC186988qx abstractC186988qx2, C185578o2 c185578o2, String str) {
        boolean z;
        CallApi callApiAZD;
        A1D a1d = (A1D) c185578o2.A0L.getValue();
        if (a1d != null) {
            CallModel callModelA01 = C8QN.A01(abstractC186988qx);
            C78333kU c78333kU = C78333kU.A00;
            c78333kU.A04("MultiCallNotificationController", AbstractC10760Rg.A0Z("maybeHandleMultiCall: ", C8QV.A00(abstractC186988qx).localCallId), null);
            if (callModelA01 == null || callModelA01.inCallState != 2) {
                AbstractC186988qx abstractC186988qx3 = a1d.A00;
                if (C24750yX.areEqual(abstractC186988qx3 != null ? C8QV.A00(abstractC186988qx3).localCallId : null, C8QV.A00(abstractC186988qx).localCallId)) {
                    AbstractC186988qx abstractC186988qx4 = a1d.A00;
                    String str2 = C8QV.A00(abstractC186988qx).localCallId;
                    if (str2 != null) {
                        if (abstractC186988qx4 != null) {
                            boolean z2 = C24750yX.areEqual(C8QV.A00(abstractC186988qx4).localCallId, C8QV.A00(abstractC186988qx).localCallId);
                            CallModel callModelA012 = C8QN.A01(abstractC186988qx);
                            if (callModelA012 != null) {
                                boolean z3 = callModelA012.inCallState == 2;
                                CallModel callModelA013 = C8QN.A01(abstractC186988qx2);
                                if (callModelA013 == null || callModelA013.inCallState != 2) {
                                    z = false;
                                    if (z2 || z) {
                                        if (z3) {
                                            c78333kU.A04("MultiCallNotificationController", "MultiCall: Declining second+ multi call", null);
                                            InterfaceC186928qq interfaceC186928qqA0U = AbstractC165617oR.A0U(str2);
                                            if (interfaceC186928qqA0U != null && (callApiAZD = interfaceC186928qqA0U.AZD()) != null) {
                                                callApiAZD.end(2, "VOIPCall", true);
                                            }
                                        }
                                    } else if (z3) {
                                        if (abstractC186988qx4 == null) {
                                            InterfaceC880948m interfaceC880948m = a1d.A02;
                                            if (interfaceC880948m != null) {
                                                interfaceC880948m.ADv(null);
                                            }
                                            C42451tj c42451tj = new C42451tj(null);
                                            AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
                                            a1d.A02 = AbstractC42681u7.A02(null, null, new C29050DmC(abstractC186988qx2, callModelA012, abstractC186988qx, a1d, str2, null, 16), AbstractC42831uN.A02(c42451tj.plus(AbstractC42631u1.A00)), 3);
                                            C185548ny c185548nyB1D = a1d.A05.B1D();
                                            if (c185548nyB1D == null) {
                                                throw AnonymousClass001.A0O();
                                            }
                                            C185558nz c185558nz = c185548nyB1D.A00;
                                            ((C176398Lm) C273418w.A0D(c185558nz.A00)).A09(c185558nz.A01, false);
                                            C80113nm c80113nmA01 = AbstractC79973nY.A01(null, str2, false);
                                            c78333kU.A04("MultiCallNotificationController", AbstractC10760Rg.A0Z("Subscribing to multi-call store for ", str2), null);
                                            a1d.A01 = c80113nmA01.A01(new HK8(abstractC186988qx2, a1d, str2, 26), true);
                                        }
                                        a1d.A00 = abstractC186988qx;
                                    }
                                } else {
                                    z = true;
                                    if (a1d.A05.BE7()) {
                                    }
                                    if (z2) {
                                        if (z3) {
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        int i = state.callState;
        return (i == 4 || i == 0) ? A01(state, abstractC186988qx, c185578o2, str) : C0Es.A00;
    }

    public static Object A01(State state, AbstractC186988qx abstractC186988qx, C185578o2 c185578o2, String str) {
        A1D a1d;
        int i;
        CallModel callModel;
        Function0 function0 = (Function0) c185578o2.A0H.remove(str);
        if (function0 != null) {
            function0.invoke();
        }
        Function0 function02 = (Function0) c185578o2.A0J.remove(str);
        if (function02 != null) {
            function02.invoke();
        }
        if (str.equals(c185578o2.A04) && (a1d = (A1D) c185578o2.A0L.getValue()) != null) {
            EndedModel endedModel = (EndedModel) AbstractC186988qx.A04(EndedModel.CONVERTER, abstractC186988qx);
            AbstractC186988qx abstractC186988qx2 = a1d.A00;
            if (abstractC186988qx2 != null && ((i = state.callState) == 4 || i == 0)) {
                String str2 = state.localCallId;
                String str3 = C8QV.A00(abstractC186988qx2).localCallId;
                if (str3 != null) {
                    C78333kU c78333kU = C78333kU.A00;
                    c78333kU.A04("MultiCallNotificationController", "Active call ended while multi-call available. Attempting multi-call transition to active call.", null);
                    A1D.A00(C8QN.A01(abstractC186988qx2), a1d, str3, str2);
                    InterfaceC186928qq interfaceC186928qqA0U = AbstractC165617oR.A0U(str3);
                    if (interfaceC186928qqA0U == null) {
                        c78333kU.A04("MultiCallNotificationController", "rsys call for Multi-call not found. Cannot auto transition to active call.", null);
                    } else {
                        c78333kU.A04("MultiCallNotificationController", "Auto transitioning multi-call to active call.", null);
                        C185548ny c185548nyB1D = a1d.A05.B1D();
                        if (c185548nyB1D != null) {
                            if (!C24750yX.areEqual(endedModel != null ? endedModel.subReason : null, "multi_call_answered") && (callModel = (CallModel) AbstractC165627oS.A0r(interfaceC186928qqA0U.Awk()).A00(CallModel.class)) != null) {
                                C8SI.A00(c185548nyB1D.A01.A02, callModel, interfaceC186928qqA0U, new C187868si(interfaceC186928qqA0U, 19));
                            }
                        }
                        c185578o2.A04 = C8QV.A00(abstractC186988qx2).localCallId;
                        C185578o2.A01(abstractC186988qx2, c185578o2, false, false);
                    }
                }
            }
        }
        return C0Es.A00;
    }

    @NeverInline
    private final void A02(EAW eaw) {
        C24750yX.A0G(eaw, 0);
        C4H5 c4h5 = (C4H5) this.A00;
        WriteWithAiPillSelectedEvent writeWithAiPillSelectedEvent = new WriteWithAiPillSelectedEvent();
        writeWithAiPillSelectedEvent.A00 = eaw;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c4h5.ARf(writeWithAiPillSelectedEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void A03(Boolean bool, Integer num) {
        GalleryHdUnselectLoggingEvent galleryHdUnselectLoggingEvent;
        boolean zBooleanValue = bool.booleanValue();
        C24750yX.A0F(num);
        int iIntValue = num.intValue();
        if (zBooleanValue) {
            GalleryHdSelectLoggingEvent galleryHdSelectLoggingEvent = new GalleryHdSelectLoggingEvent();
            galleryHdSelectLoggingEvent.A00 = iIntValue;
            galleryHdUnselectLoggingEvent = galleryHdSelectLoggingEvent;
        } else {
            GalleryHdUnselectLoggingEvent galleryHdUnselectLoggingEvent2 = new GalleryHdUnselectLoggingEvent();
            galleryHdUnselectLoggingEvent2.A00 = iIntValue;
            galleryHdUnselectLoggingEvent = galleryHdUnselectLoggingEvent2;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC167517se.A02((C137236bs) this.A00, galleryHdUnselectLoggingEvent);
        C273418w c273418w = AbstractC131636Hp.A00;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:311:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:396:0x02e9 A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:429:0x03bd  */
    /* JADX WARN: Removed duplicated region for block: B:546:0x00cd A[SYNTHETIC] */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        State stateA00;
        C185578o2 c185578o2;
        AbstractC186988qx abstractC186988qx;
        int i;
        String str;
        CallModel callModel;
        Capabilities capabilities;
        C74D c74d;
        int i2;
        C142566lf c142566lf;
        C142566lf c142566lfA00;
        boolean z;
        C21j c21j;
        HT1 ht1A00;
        int i3;
        int count;
        HeterogeneousMap heterogeneousMapA02;
        CommunityRoleParticipantMetadata communityRoleParticipantMetadata;
        int count2;
        Object next;
        String str2;
        String string;
        HT1 ht1A002;
        int i4;
        String str3;
        HT1 ht1A003;
        int i5;
        Object[] objArr;
        String string2;
        Capabilities capabilities2;
        int count3;
        int i6;
        switch (this.f442$t) {
            case 0:
                A02((EAW) obj);
                break;
            case 1:
                int iA01 = AnonymousClass001.A01(obj);
                int iA012 = AnonymousClass001.A01(obj2);
                C176398Lm c176398Lm = (C176398Lm) this.A00;
                AudioAttributesCompat audioAttributesCompat = C176398Lm.A0J;
                c176398Lm.A03.AMZ("RtcAudioHandler", "Media Player Error what: %d, extra: %d", Integer.valueOf(iA01), Integer.valueOf(iA012));
                return true;
            case 2:
                String str4 = (String) obj;
                C80023nd c80023nd = (C80023nd) obj2;
                C24750yX.A0G(str4, 0);
                C24750yX.A0G(c80023nd, 1);
                AbstractC186988qx abstractC186988qx2 = c80023nd.A00;
                if (abstractC186988qx2 == null || (stateA00 = C8QV.A00(abstractC186988qx2)) == null) {
                    C185578o2 c185578o22 = (C185578o2) this.A00;
                    if (str4.equals(c185578o22.A04)) {
                        AbstractC78323kT.A01("active_notification_with_null_rsys_state", str4, null, C17700kr.A00, null, true);
                        C185578o2.A00(null, c185578o22, null);
                        break;
                    }
                } else {
                    if (!stateA00.isActive && ((str = (c185578o2 = (C185578o2) this.A00).A04) == null || !str4.equals(str))) {
                        if (c185578o2.A02 == null && (callModel = (CallModel) c80023nd.A00(CallModel.class)) != null && callModel.inCallState == 2) {
                            c185578o2.A04 = str4;
                            c185578o2 = (C185578o2) this.A00;
                            C185578o2.A01(abstractC186988qx2, c185578o2, false, false);
                        }
                        abstractC186988qx = c185578o2.A02;
                        if (abstractC186988qx == null) {
                        }
                        i = stateA00.callState;
                        if (i != 4) {
                        }
                        return A01(stateA00, abstractC186988qx2, c185578o2, str4);
                    }
                    c185578o2 = (C185578o2) this.A00;
                    C185578o2.A01(abstractC186988qx2, c185578o2, false, false);
                    abstractC186988qx = c185578o2.A02;
                    if (abstractC186988qx == null && !C24750yX.areEqual(C8QV.A00(abstractC186988qx).localCallId, str4)) {
                        return A00(stateA00, abstractC186988qx2, abstractC186988qx, c185578o2, str4);
                    }
                    i = stateA00.callState;
                    if (i != 4 || i == 0) {
                        return A01(stateA00, abstractC186988qx2, c185578o2, str4);
                    }
                }
                break;
            case 3:
                A03((Boolean) obj, (Integer) obj2);
                return C0Es.A00;
            default:
                C186348pq c186348pq = (C186348pq) obj;
                HeterogeneousMap heterogeneousMapA022 = (HeterogeneousMap) obj2;
                C1516473q c1516473q = ((C145496qn) this.A00).A03;
                if (c186348pq == null) {
                    c186348pq = new C186348pq(null, null, C112255Nq.A01, 62);
                }
                if (heterogeneousMapA022 == null) {
                    Parcelable.Creator creator = HeterogeneousMap.CREATOR;
                    heterogeneousMapA022 = C35811gf.A02();
                }
                C24750yX.A0G(c186348pq, 0);
                C24750yX.A0G(heterogeneousMapA022, 1);
                C5O7 c5o7 = (C5O7) ((C112255Nq) c186348pq.A02).A00.A04;
                if (c5o7 != null) {
                    C112415Ol c112415Ol = c5o7.A06;
                    InterfaceC165077nI interfaceC165077nI = c112415Ol != null ? c112415Ol.A04 : null;
                    InterfaceC162797jO interfaceC162797jO = c5o7.A04;
                    ECS ecs = (ECS) interfaceC162797jO;
                    if (ecs.mResultSet.getCount() > 0) {
                        C60X c60x = (C60X) c186348pq.A05;
                        ImmutableList immutableList = c60x.A04;
                        C24750yX.A0C(immutableList);
                        C6D5 c6d5 = (C6D5) c1516473q.A03.A00.get();
                        FbUserSession fbUserSession = c1516473q.A01;
                        C5W0 c5w0A06 = c6d5.A06(c5o7.A02, ecs.mResultSet.getInteger(0, 1));
                        Capabilities capabilities3 = (Capabilities) c186348pq.A00;
                        if (capabilities3 == null) {
                            throw AnonymousClass001.A0O();
                        }
                        InterfaceC161547hI interfaceC161547hI = (InterfaceC161547hI) c186348pq.A03;
                        C1516373p c1516373p = c1516473q.A06;
                        int integer = ecs.mResultSet.getInteger(0, 1);
                        c1516373p.A01.A00.get();
                        if ((integer == 1 || integer == 13 || integer == 15) && !capabilities3.A00(21)) {
                            boolean zA00 = capabilities3.A00(219);
                            Iterator<E> it = immutableList.iterator();
                            while (it.hasNext()) {
                                C5W0 c5w0 = (C5W0) it.next();
                                if (c5w0 != null && (capabilities = c5w0.A04) != null) {
                                    if (capabilities.A00(64) && ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72339781981113235L) && c5w0.A01() == C2LD.A06 && zA00) {
                                        C206249qN c206249qN = (C206249qN) AbstractC272018e.A05(67549);
                                        c74d = new C74D();
                                        c74d.A01 = 10012;
                                        c74d.A0B = ((Resources) c206249qN.A00.A00.get()).getString(2132025908);
                                        i2 = 800;
                                        c74d.A06 = i2;
                                        c142566lf = new C142566lf(c74d);
                                    } else if (capabilities.A00(64) && ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72340980275288300L) && c5w0.A01() == C2LD.A07 && zA00) {
                                        c1516373p.A04.A00.get();
                                        z = false;
                                        if (interfaceC165077nI != null && integer == 204) {
                                            count3 = interfaceC165077nI.getCount();
                                            i6 = 0;
                                            while (true) {
                                                if (i6 < count3) {
                                                    z = true;
                                                } else if (!C24750yX.areEqual(String.valueOf(interfaceC165077nI.BCz(i6)), ((FbUserSessionImpl) fbUserSession).A02)) {
                                                    i6++;
                                                }
                                            }
                                        }
                                        if (z) {
                                            c74d = new C74D();
                                            c74d.A01 = 10022;
                                            ht1A00 = C1516373p.A00(c1516373p);
                                            i3 = 2132030421;
                                        } else {
                                            if (C65p.A00(integer) || !capabilities3.A00(21) || (!immutableList.isEmpty() && ((capabilities2 = ((C5W0) immutableList.get(0)).A04) == null || !capabilities2.A00(1)))) {
                                                c142566lf = null;
                                                if (((MobileConfigUnsafeContext) C1CO.A08()).AcD(C1DO.A0A, 36322250660203270L)) {
                                                    String string3 = ecs.mResultSet.getString(0, 121);
                                                    if (string3 != null) {
                                                        c21j = (C21j) C21j.A00.get(string3);
                                                        if (c21j != null) {
                                                            AtomicBoolean atomicBoolean = c1516373p.A05;
                                                            if (!atomicBoolean.get()) {
                                                                ((C135256Vv) c1516373p.A02.A00.get()).A02(c21j, ecs.mResultSet.getNullableLong(0, 5));
                                                                atomicBoolean.set(true);
                                                            }
                                                            c74d = new C74D();
                                                            c74d.A02(AbstractC210239zY.A01(fbUserSession, C1516373p.A00(c1516373p), c21j));
                                                            c74d.A0B = AbstractC210239zY.A00(fbUserSession, C1516373p.A00(c1516373p), c21j);
                                                            c74d.A09 = new C9IB(0, 3, 10);
                                                            c74d.A05 = C01892.messenger_qps_messenger_warning_qp_36_alpha;
                                                            i2 = 900;
                                                        }
                                                    }
                                                    switch (integer) {
                                                        case MapboxConstants.ANIMATION_DURATION_SHORT /* 150 */:
                                                        case 151:
                                                        case 152:
                                                        case 153:
                                                        case 154:
                                                        case 155:
                                                            if (((c5w0A06 == null || (heterogeneousMapA02 = c5w0A06.A02()) == null || (communityRoleParticipantMetadata = (CommunityRoleParticipantMetadata) heterogeneousMapA02.A00(CommunityRoleParticipantMetadata.A01)) == null) ? null : communityRoleParticipantMetadata.A00) == EnumC182658ij.A02 && capabilities3.A00(133)) {
                                                                if (interfaceC165077nI != null && (count = interfaceC165077nI.getCount() - 1) >= 0) {
                                                                    int i7 = 0;
                                                                    while (true) {
                                                                        int iAzs = interfaceC165077nI.Azs(i7);
                                                                        boolean zBV5 = interfaceC165077nI.BV5(i7);
                                                                        boolean zBcD = interfaceC165077nI.BcD(i7);
                                                                        if (iAzs != 0 || zBV5 || zBcD) {
                                                                            if (i7 != count) {
                                                                                i7++;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                c74d = new C74D();
                                                                c74d.A02(C1516373p.A00(c1516373p).getString(2132034153));
                                                                ht1A00 = C1516373p.A00(c1516373p);
                                                                i3 = 2132034152;
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            if (integer != 152 || !capabilities3.A00(223)) {
                                                                c1516373p.A00.A00.get();
                                                                if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343690399459470L)) {
                                                                    if (interfaceC165077nI != null && (count2 = interfaceC165077nI.getCount() - 1) >= 0) {
                                                                        for (int i8 = 0; !C24750yX.areEqual(String.valueOf(interfaceC165077nI.BCz(i8)), ((FbUserSessionImpl) fbUserSession).A02); i8++) {
                                                                            if (i8 != count2) {
                                                                            }
                                                                        }
                                                                        break;
                                                                    }
                                                                    c74d = new C74D();
                                                                    String string4 = C1516373p.A00(c1516373p).getString(2132026122);
                                                                    C24750yX.A0C(string4);
                                                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string4);
                                                                    RelativeSizeSpan relativeSizeSpan = new RelativeSizeSpan(0.89f);
                                                                    int length = string4.length();
                                                                    spannableStringBuilder.setSpan(relativeSizeSpan, 0, length, 33);
                                                                    spannableStringBuilder.setSpan(new C1931999m(), 0, length, 33);
                                                                    c74d.A0B = spannableStringBuilder;
                                                                    c74d.A09 = C1516373p.A01(interfaceC162797jO, c1516373p, false);
                                                                    c74d.A00 = 3;
                                                                    c142566lf = new C142566lf(c74d);
                                                                    break;
                                                                }
                                                            } else {
                                                                Iterator<E> it2 = immutableList.iterator();
                                                                while (true) {
                                                                    if (it2.hasNext()) {
                                                                        next = it2.next();
                                                                        CommunityRoleParticipantMetadata communityRoleParticipantMetadata2 = (CommunityRoleParticipantMetadata) ((C5W0) next).A02().A00(CommunityRoleParticipantMetadata.A01);
                                                                        if ((communityRoleParticipantMetadata2 != null ? communityRoleParticipantMetadata2.A00 : null) == EnumC182658ij.A02) {
                                                                        }
                                                                    } else {
                                                                        next = null;
                                                                    }
                                                                }
                                                                C5W0 c5w02 = (C5W0) next;
                                                                if (c5w02 != null && (str2 = c5w02.A07) != null && str2.length() != 0) {
                                                                    c74d = new C74D();
                                                                    string = C1516373p.A00(c1516373p).getString(2132034224, str2);
                                                                    c74d.A0B = string;
                                                                    c74d.A00 = 3;
                                                                    c142566lf = new C142566lf(c74d);
                                                                }
                                                            }
                                                            break;
                                                    }
                                                } else {
                                                    C51012Nm c51012NmA00 = AbstractC182758it.A00(fbUserSession, (C50962Nh) C1C7.A02(null, fbUserSession, 68548), ecs.mResultSet.getNullableLong(0, 5));
                                                    if (c51012NmA00 != null) {
                                                        c21j = c51012NmA00.A04;
                                                        if (c21j != null) {
                                                        }
                                                    }
                                                    switch (integer) {
                                                    }
                                                }
                                            } else {
                                                boolean z2 = integer == 2 || immutableList.size() > 1;
                                                c74d = new C74D();
                                                c74d.A01 = z2 ? 10 : 4;
                                                if (z2) {
                                                    boolean zA002 = ((C1YA) c1516373p.A03.A00.get()).A00();
                                                    ht1A002 = C1516373p.A00(c1516373p);
                                                    i4 = 2132026291;
                                                    if (zA002) {
                                                        i4 = 2132026292;
                                                    }
                                                } else if (immutableList.isEmpty() || (str3 = ((C5W0) immutableList.get(0)).A07) == null || AbstractC18130li.A0Q(str3)) {
                                                    boolean zA003 = ((C1YA) c1516373p.A03.A00.get()).A00();
                                                    ht1A002 = C1516373p.A00(c1516373p);
                                                    i4 = 2132026287;
                                                    if (zA003) {
                                                        i4 = 2132026286;
                                                    }
                                                } else {
                                                    if (((C1YA) c1516373p.A03.A00.get()).A00()) {
                                                        ht1A003 = C1516373p.A00(c1516373p);
                                                        i5 = 2132026285;
                                                    } else if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313274177887116L)) {
                                                        ht1A003 = C1516373p.A00(c1516373p);
                                                        i5 = 2132026279;
                                                    } else if (C18M.A00(289).equals(ecs.mResultSet.getString(0, 3))) {
                                                        String string5 = ecs.mResultSet.getString(0, 114);
                                                        if (string5 == null || string5.length() == 0) {
                                                            ht1A003 = C1516373p.A00(c1516373p);
                                                            i5 = 2132026284;
                                                        } else {
                                                            ht1A003 = C1516373p.A00(c1516373p);
                                                            i5 = 2132026283;
                                                            objArr = new Object[]{((C5W0) immutableList.get(0)).A07, string5};
                                                            string2 = ht1A003.getString(i5, objArr);
                                                            C24750yX.A0F(string2);
                                                            c74d.A0B = string2;
                                                            c74d.A09 = C1516373p.A01(interfaceC162797jO, c1516373p, z2);
                                                            c74d.A0E = 0L;
                                                            c74d.A04(C6FS.A0i.actionName);
                                                            c74d.A03(C1516373p.A00(c1516373p).getString(2132025931));
                                                            c74d.A0F = 0L;
                                                            c74d.A06((z2 ? C6FS.A1C : C6FS.A0K).actionName);
                                                            c74d.A05(C1516373p.A00(c1516373p).getString(z2 ? 2132026295 : 2132025699));
                                                            i2 = 800;
                                                            if (z2) {
                                                                i2 = 50;
                                                            }
                                                        }
                                                    } else {
                                                        ht1A003 = C1516373p.A00(c1516373p);
                                                        i5 = 2132026282;
                                                    }
                                                    objArr = new Object[]{((C5W0) immutableList.get(0)).A07};
                                                    string2 = ht1A003.getString(i5, objArr);
                                                    C24750yX.A0F(string2);
                                                    c74d.A0B = string2;
                                                    c74d.A09 = C1516373p.A01(interfaceC162797jO, c1516373p, z2);
                                                    c74d.A0E = 0L;
                                                    c74d.A04(C6FS.A0i.actionName);
                                                    c74d.A03(C1516373p.A00(c1516373p).getString(2132025931));
                                                    c74d.A0F = 0L;
                                                    c74d.A06((z2 ? C6FS.A1C : C6FS.A0K).actionName);
                                                    c74d.A05(C1516373p.A00(c1516373p).getString(z2 ? 2132026295 : 2132025699));
                                                    i2 = 800;
                                                    if (z2) {
                                                    }
                                                }
                                                string2 = ht1A002.getString(i4);
                                                C24750yX.A0F(string2);
                                                c74d.A0B = string2;
                                                c74d.A09 = C1516373p.A01(interfaceC162797jO, c1516373p, z2);
                                                c74d.A0E = 0L;
                                                c74d.A04(C6FS.A0i.actionName);
                                                c74d.A03(C1516373p.A00(c1516373p).getString(2132025931));
                                                c74d.A0F = 0L;
                                                c74d.A06((z2 ? C6FS.A1C : C6FS.A0K).actionName);
                                                c74d.A05(C1516373p.A00(c1516373p).getString(z2 ? 2132026295 : 2132025699));
                                                i2 = 800;
                                                if (z2) {
                                                }
                                            }
                                            c74d.A06 = i2;
                                            c142566lf = new C142566lf(c74d);
                                        }
                                        string = ht1A00.getString(i3);
                                        c74d.A0B = string;
                                        c74d.A00 = 3;
                                        c142566lf = new C142566lf(c74d);
                                    }
                                }
                            }
                            c1516373p.A04.A00.get();
                            z = false;
                            if (interfaceC165077nI != null) {
                                count3 = interfaceC165077nI.getCount();
                                i6 = 0;
                                while (true) {
                                    if (i6 < count3) {
                                    }
                                    i6++;
                                }
                            }
                            if (z) {
                            }
                            string = ht1A00.getString(i3);
                            c74d.A0B = string;
                            c74d.A00 = 3;
                            c142566lf = new C142566lf(c74d);
                        } else {
                            c1516373p.A04.A00.get();
                            z = false;
                            if (interfaceC165077nI != null) {
                            }
                            if (z) {
                            }
                            string = ht1A00.getString(i3);
                            c74d.A0B = string;
                            c74d.A00 = 3;
                            c142566lf = new C142566lf(c74d);
                        }
                        if (!c1516473q.A07 && (c142566lfA00 = C1516473q.A00(interfaceC161547hI, c1516473q, 3)) != null && (c142566lf == null || c142566lfA00.A06 <= c142566lf.A06)) {
                            c142566lf = c142566lfA00;
                        }
                        C142566lf c142566lfA002 = C1516473q.A00(interfaceC161547hI, c1516473q, 1);
                        C03R c03rA02 = C1516273o.A02(c1516473q.A00, fbUserSession, c1516473q.A04, interfaceC162797jO, capabilities3, c1516473q.A05, heterogeneousMapA022, c5w0A06, immutableList, ecs.mResultSet.getInteger(0, 1));
                        if (c142566lfA002 == null) {
                            if (c03rA02 == null) {
                                c03rA02 = C1516473q.A08;
                            }
                        } else if (c03rA02 == null) {
                            c03rA02 = C18N.A17(8, c142566lfA002);
                        } else if (c142566lfA002.A06 <= ((C142566lf) c03rA02.second).A06) {
                            c03rA02 = C18N.A17(8, c142566lfA002);
                        }
                        int iIntValue = ((Number) c03rA02.first).intValue();
                        C142566lf c142566lf2 = (C142566lf) c03rA02.second;
                        MigComposerColorTheme migComposerColorTheme = (MigComposerColorTheme) c186348pq.A01;
                        C60X c60x2 = new C60X(c142566lf2, c60x.A02, c60x.A03, immutableList, new HashSet(c60x.A05), iIntValue);
                        if (c142566lf == null) {
                            c142566lf = InterfaceC187508ru.A00;
                        }
                        return new C186358pr(migComposerColorTheme, c142566lf, capabilities3, (C130886Ds) c186348pq.A04, c60x2, 96);
                    }
                }
                return new C186358pr((MigComposerColorTheme) c186348pq.A01, null, null, null, (C60X) c186348pq.A05, 124);
        }
        return C0Es.A00;
    }
}
