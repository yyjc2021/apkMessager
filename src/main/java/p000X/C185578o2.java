package p000X;

import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.service.notification.StatusBarNotification;
import com.facebook.rsys.audio.gen.AudioStream;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.call.gen.CallParticipant;
import com.facebook.rsys.camera.gen.CameraModel;
import com.facebook.rsys.ended.gen.EndedModel;
import com.facebook.rsys.screenshare.gen.ScreenShareModel;
import com.facebook.rsys.state.gen.State;
import com.facebook.rtc.notification.RtcNotificationForegroundService;
import com.facebook.rtc.notification.metaai.MetaAiNotificationForegroundService;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.8o2 */
/* loaded from: classes5.dex */
public final class C185578o2 {
    public int A00;
    public int A01;
    public AbstractC186988qx A02;
    public BinderC185818oc A03;
    public String A04;
    public HashSet A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public final Context A09;
    public final C187338rb A0A;
    public final ServiceConnectionC1927597d A0B;
    public final C185608o7 A0C;
    public final InterfaceC22261Aih A0D;
    public final AnonymousClass988 A0E;
    public final C10E A0F;
    public final AnonymousClass473 A0G;
    public final Map A0H;
    public final Map A0I;
    public final Map A0J;
    public final AtomicBoolean A0K;
    public final C0K4 A0L;
    public final C0K4 A0M;
    public final Function0 A0N;
    public final Function0 A0O;
    public final Function0 A0P;
    public final Function2 A0Q;
    public final boolean A0R;

    /* JADX WARN: Removed duplicated region for block: B:25:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ C185578o2(Context context, InterfaceC22261Aih interfaceC22261Aih, AnonymousClass988 anonymousClass988, AnonymousClass473 anonymousClass473, int i) {
        boolean z;
        anonymousClass988 = (i & 8) != 0 ? new C8o3(context, interfaceC22261Aih) : anonymousClass988;
        C070909i c070909iA05 = C09a.A00().A05();
        C8o5 c8o5 = C8o5.A00;
        C185598o6 c185598o6 = C185598o6.A00;
        if (Build.VERSION.SDK_INT >= 34) {
            z = context.getApplicationInfo().targetSdkVersion >= 34;
        }
        C185608o7 c185608o7 = new C185608o7();
        C24750yX.A0G(context, 1);
        C24750yX.A0G(interfaceC22261Aih, 2);
        C24750yX.A0G(anonymousClass988, 4);
        C24750yX.A0G(c8o5, 6);
        C24750yX.A0G(c185598o6, 7);
        this.A09 = context;
        this.A0D = interfaceC22261Aih;
        this.A0G = anonymousClass473;
        this.A0E = anonymousClass988;
        this.A0F = c070909iA05;
        this.A0N = c8o5;
        this.A0P = c185598o6;
        this.A0R = z;
        this.A0C = c185608o7;
        this.A0K = new AtomicBoolean(false);
        this.A05 = z ? AbstractC23750vr.A05(4) : new HashSet();
        this.A0I = new LinkedHashMap();
        this.A0M = AnonymousClass016.A01(new C186638qM(this, 47));
        this.A0J = new LinkedHashMap();
        this.A0H = new LinkedHashMap();
        this.A0L = AnonymousClass016.A00(C0RG.A0C, new C186638qM(this, 45));
        this.A0O = new C186638qM(this, 46);
        this.A0B = new ServiceConnectionC1927597d(this, 1);
        this.A0Q = new C186598qI(this, 2);
        this.A0A = new C187338rb(this, 1);
    }

    public static final void A00(AbstractC186988qx abstractC186988qx, C185578o2 c185578o2, String str) {
        CallModel callModelA01;
        EndedModel endedModel;
        if (c185578o2.A03 != null) {
            C78333kU c78333kU = C78333kU.A00;
            c78333kU.A04("RtcNotificationController", "Call ended, stopping foreground service", null);
            InterfaceC22261Aih interfaceC22261Aih = c185578o2.A0D;
            if (AbstractC165627oS.A1a(interfaceC22261Aih.AnK().A03)) {
                Object systemService = c185578o2.A09.getApplicationContext().getSystemService("notification");
                C24750yX.A0K(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
                C09U c09uA00 = C09T.A00(((NotificationManager) systemService).getActiveNotifications());
                while (c09uA00.hasNext()) {
                    c78333kU.A04("RtcNotificationController", AbstractC10760Rg.A0V("Active notification: ", ((StatusBarNotification) c09uA00.next()).getId()), null);
                }
            }
            if (str != null) {
                int[] iArrA0S = AbstractC33121bL.A0S();
                int i = 0;
                do {
                    int i2 = iArrA0S[i];
                    AnonymousClass473 anonymousClass473 = c185578o2.A0G;
                    if (abstractC186988qx != null) {
                        callModelA01 = AbstractC186988qx.A01(abstractC186988qx);
                        endedModel = (EndedModel) AbstractC186988qx.A04(EndedModel.CONVERTER, abstractC186988qx);
                    } else {
                        callModelA01 = null;
                        endedModel = null;
                    }
                    if (i2 == 0) {
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("Call ID ");
                        sbA0k.append(str);
                        sbA0k.append(" | Call notification dismissed with reason: ");
                        c78333kU.A04("CallNotificationLogger", AnonymousClass001.A0b(endedModel != null ? Integer.valueOf(endedModel.reason) : null, sbA0k), null);
                        AbstractC78323kT.A00(EnumC78313kS.A0q, null, str, callModelA01 != null ? callModelA01.sharedCallId : null, null);
                    } else {
                        if (i2 != 1) {
                            throw C18O.A0T("No implementation bound to key: %s", AnonymousClass001.A1Z(i2));
                        }
                        String str2 = callModelA01 != null ? callModelA01.sharedCallId : null;
                        C186958qt c186958qt = (C186958qt) C1C7.A02(null, anonymousClass473, 66841);
                        int iHashCode = str.hashCode();
                        if (C186958qt.A09(c186958qt, Integer.valueOf(iHashCode), 16252930)) {
                            C273418w.A0C(c186958qt.A07).markerPoint(16252930, iHashCode, "notif_removed");
                            C186958qt.A07(c186958qt, str, str2, iHashCode);
                            C186958qt.A06(c186958qt, "Call ended, stopping foreground service", iHashCode);
                        }
                    }
                    i++;
                } while (i < 2);
            }
            if (interfaceC22261Aih.AnK().A0C) {
                ((Handler) c185578o2.A0M.getValue()).post(new RunnableC28662Del(c185578o2));
                c185578o2.A06 = false;
                c185578o2.A0E.A00 = false;
                AbstractC186988qx abstractC186988qx2 = c185578o2.A02;
                if (abstractC186988qx2 != null) {
                    A01(abstractC186988qx2, c185578o2, false, true);
                }
            }
            c185578o2.A02 = null;
            A02(c185578o2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:231:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x027f  */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.3kU] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(AbstractC186988qx abstractC186988qx, C185578o2 c185578o2, boolean z, boolean z2) {
        int i;
        ScreenShareModel screenShareModel;
        Iterator it;
        int i2;
        boolean z3;
        boolean zAdd;
        int i3;
        String str;
        Object next;
        int i4;
        Object objA00;
        int i5;
        InterfaceC22261Aih interfaceC22261Aih = c185578o2.A0D;
        interfaceC22261Aih.AnK();
        BinderC185818oc binderC185818oc = c185578o2.A03;
        InterfaceC881448s interfaceC881448s = State.CONVERTER;
        C24750yX.A0D(interfaceC881448s);
        State state = (State) abstractC186988qx.A06(interfaceC881448s);
        if (state == null) {
            C24750yX.A0F(state);
        }
        if ((!state.isActive && !C24750yX.areEqual(state.localCallId, c185578o2.A04)) || ((i = state.callState) != 1 && i != 2 && i != 3)) {
            if (!C24750yX.areEqual(c185578o2.A04, state.localCallId) && ((i5 = state.callState) == 4 || i5 == 0)) {
                C78333kU.A00.A06("RtcNotificationController", AbstractC10760Rg.A0x("Rsys model update for ended call with localCallId: ", state.localCallId, " | active localCallId: ", c185578o2.A04), null);
            }
            A00(abstractC186988qx, c185578o2, state.localCallId);
            return;
        }
        AbstractC186988qx abstractC186988qx2 = c185578o2.A02;
        c185578o2.A02 = abstractC186988qx;
        String str2 = state.localCallId;
        if (str2 != null) {
            InterfaceC881448s interfaceC881448s2 = CallModel.CONVERTER;
            C24750yX.A0D(interfaceC881448s2);
            CallModel callModel = (CallModel) abstractC186988qx.A05(interfaceC881448s2);
            if (callModel != null) {
                InterfaceC881448s interfaceC881448s3 = CameraModel.CONVERTER;
                C24750yX.A0D(interfaceC881448s3);
                CameraModel cameraModel = (CameraModel) abstractC186988qx.A05(interfaceC881448s3);
                ?? r6 = 0;
                r6 = 0;
                ScreenShareModel screenShareModel2 = null;
                try {
                    InterfaceC881448s interfaceC881448s4 = ScreenShareModel.CONVERTER;
                    C24750yX.A0D(interfaceC881448s4);
                    screenShareModel = (ScreenShareModel) abstractC186988qx.A05(interfaceC881448s4);
                    if (abstractC186988qx2 != null) {
                        try {
                            InterfaceC881448s interfaceC881448s5 = ScreenShareModel.CONVERTER;
                            C24750yX.A0D(interfaceC881448s5);
                            r6 = (ScreenShareModel) abstractC186988qx2.A05(interfaceC881448s5);
                            screenShareModel2 = r6;
                        } catch (UnsatisfiedLinkError unused) {
                            C78333kU.A00.A04("RtcNotificationController", "Screenshare feature is missing", r6);
                            screenShareModel2 = r6;
                            int i6 = 0;
                            if (c185578o2.A07 != C8R2.A0K(callModel)) {
                            }
                            ArrayList arrayList = callModel.remoteParticipants;
                            C24750yX.A0B(arrayList);
                            it = arrayList.iterator();
                            boolean z4 = false;
                            while (it.hasNext()) {
                            }
                            i2 = callModel.selfParticipant.userProfile.userProfileState;
                            if (c185578o2.A01 == i2) {
                            }
                            c185578o2.A01 = i2;
                            boolean zEquals = str2.equals(c185578o2.A04);
                            c185578o2.A07 = C8R2.A0K(callModel);
                            c185578o2.A04 = str2;
                            if (c185578o2.A0R) {
                            }
                            if (binderC185818oc == null) {
                            }
                            c185578o2.A00 = callModel.inCallState;
                        }
                    }
                } catch (UnsatisfiedLinkError unused2) {
                    screenShareModel = null;
                }
                int i62 = 0;
                boolean z5 = c185578o2.A07 != C8R2.A0K(callModel);
                ArrayList arrayList2 = callModel.remoteParticipants;
                C24750yX.A0B(arrayList2);
                it = arrayList2.iterator();
                boolean z42 = false;
                while (it.hasNext()) {
                    CallParticipant callParticipant = (CallParticipant) it.next();
                    Map map = c185578o2.A0I;
                    Object obj = map.get(callParticipant.userId);
                    if (obj == null || !obj.equals(callParticipant.userProfile)) {
                        map.put(callParticipant.userId, callParticipant.userProfile);
                        z42 = true;
                    }
                }
                i2 = callModel.selfParticipant.userProfile.userProfileState;
                if (c185578o2.A01 == i2) {
                    z3 = i2 == 3;
                }
                c185578o2.A01 = i2;
                boolean zEquals2 = str2.equals(c185578o2.A04);
                c185578o2.A07 = C8R2.A0K(callModel);
                c185578o2.A04 = str2;
                if (c185578o2.A0R) {
                    zAdd = false;
                } else {
                    if (c185578o2.A04(cameraModel)) {
                        C78333kU.A00.A03("RtcNotificationController", "Adding camera permission to FG Service");
                        zAdd = c185578o2.A05.add(64);
                    } else {
                        zAdd = false;
                    }
                    if (c185578o2.A03(callModel)) {
                        C78333kU.A00.A03("RtcNotificationController", "Adding microphone permission to FG Service");
                        if (!zAdd) {
                            zAdd = false;
                            if (c185578o2.A05.add(128)) {
                                zAdd = true;
                            }
                        }
                    }
                    if (c185578o2.A05(screenShareModel2, screenShareModel)) {
                        C78333kU.A00.A03("RtcNotificationController", "Removing media projection permission from FG Service");
                        zAdd = zAdd || c185578o2.A05.remove(32);
                    }
                }
                if (binderC185818oc == null) {
                    int i7 = callModel.inCallState;
                    if (interfaceC22261Aih.B1D() == null || i7 != 2 || (objA00 = ((C80023nd) AbstractC79973nY.A01(null, str2, false).AqB().invoke()).A00(AbstractC191518zv.class)) == null || !(objA00 instanceof C184798mc)) {
                        if (callModel.inCallState == 2) {
                            InterfaceC881448s interfaceC881448s6 = State.CONVERTER;
                            C24750yX.A0D(interfaceC881448s6);
                            if (((State) abstractC186988qx.A06(interfaceC881448s6)).localCallId == null) {
                                throw AnonymousClass001.A0O();
                            }
                        }
                        int i8 = state.callState;
                        int i9 = callModel.inCallState;
                        if ((i8 == 2 && ((i9 != (i4 = c185578o2.A00) && i4 == 2) || (i9 != i4 && i9 == 7))) || z5 || z42 || z3 || z || z2 || !zEquals2 || zAdd) {
                            C78333kU.A00.A04("RtcNotificationController", (c185578o2.A00 == 7 || i9 != 7) ? z5 ? "Video state updated, updating ongoing notification" : z42 ? "Remote participant user profile updated" : z3 ? "Self participant user profile updated" : z ? "Initial update after service bound, starting foreground notification" : z2 ? "App-requested force updating ongoing notification for custom actions" : !zEquals2 ? "localCallId changed" : "Updating ongoing notification" : "Call connected, updating to ongoing notification", null);
                            InterfaceC881448s interfaceC881448s7 = CallModel.CONVERTER;
                            C24750yX.A0D(interfaceC881448s7);
                            int iAsq = (((CallModel) abstractC186988qx.A06(interfaceC881448s7)).inCallState == 2 || (c185578o2.A06 && interfaceC22261Aih.AnK().A0C)) ? interfaceC22261Aih.Asq() : interfaceC22261Aih.B3K();
                            interfaceC22261Aih.AnK();
                            RtcNotificationForegroundService rtcNotificationForegroundService = binderC185818oc.A00;
                            if (rtcNotificationForegroundService != null) {
                                Context context = c185578o2.A09;
                                AnonymousClass988 anonymousClass988 = c185578o2.A0E;
                                AnonymousClass473 anonymousClass473 = c185578o2.A0G;
                                boolean z6 = iAsq == interfaceC22261Aih.Asq();
                                C185538nx c185538nxAnK = interfaceC22261Aih.AnK();
                                Iterator it2 = c185578o2.A05.iterator();
                                if (it2.hasNext()) {
                                    next = it2.next();
                                    while (it2.hasNext()) {
                                        next = Integer.valueOf(AnonymousClass001.A01(next) | C18P.A08(it2));
                                    }
                                } else {
                                    next = null;
                                }
                                rtcNotificationForegroundService.A03(context, abstractC186988qx, anonymousClass988, c185538nxAnK, anonymousClass473, (Integer) next, str2, iAsq, z6, z2);
                            }
                        } else if ((state.isActive || C24750yX.areEqual(state.localCallId, c185578o2.A04)) && (((i3 = state.callState) == 1 || i3 == 2 || i3 == 3) && binderC185818oc == null && !c185578o2.A08)) {
                            C78333kU c78333kU = C78333kU.A00;
                            c78333kU.A04("RtcNotificationController", "Call started, starting foreground service", null);
                            int[] iArrA0S = AbstractC33121bL.A0S();
                            do {
                                int i10 = iArrA0S[i62];
                                AnonymousClass473 anonymousClass4732 = c185578o2.A0G;
                                if (i10 == 0) {
                                    c78333kU.A04("CallNotificationLogger", AbstractC10760Rg.A0k("Call ID ", str2, " | Call foreground service started"), null);
                                    AbstractC78323kT.A00(EnumC78313kS.A0p, null, str2, callModel.sharedCallId, null);
                                } else {
                                    if (i10 != 1) {
                                        throw C18O.A0T("No implementation bound to key: %s", AnonymousClass001.A1Z(i10));
                                    }
                                    C191158zE c191158zE = (C191158zE) C1C7.A02(null, anonymousClass4732, 67478);
                                    C186958qt c186958qt = (C186958qt) C1C7.A02(null, anonymousClass4732, 66841);
                                    CallModel callModel2 = (CallModel) ((C80023nd) AbstractC79973nY.A01(null, str2, false).AqB().invoke()).A00(CallModel.class);
                                    if (callModel2 == null || (str = callModel2.sharedCallId) == null) {
                                        str = str2;
                                    }
                                    c191158zE.A04(str, 55);
                                    int iHashCode = str2.hashCode();
                                    if (C186958qt.A09(c186958qt, Integer.valueOf(iHashCode), 16252930)) {
                                        C273418w.A0C(c186958qt.A07).markerPoint(16252930, iHashCode, "notif_service_started");
                                        C273418w.A0C(c186958qt.A07).markerAnnotate(16252930, iHashCode, "local_call_id", str2);
                                        C273418w.A0C(c186958qt.A07).markerAnnotate(16252930, iHashCode, "server_info_data", str);
                                    }
                                }
                                i62++;
                            } while (i62 < 2);
                            C10E c10e = c185578o2.A0F;
                            AnonymousClass988 anonymousClass9882 = c185578o2.A0E;
                            Context context2 = c185578o2.A09;
                            c10e.A0C(context2.getApplicationContext(), new Intent(context2, (Class<?>) (anonymousClass9882 instanceof C8o3 ? RtcNotificationForegroundService.class : MetaAiNotificationForegroundService.class)), c185578o2.A0B, 1);
                            c185578o2.A08 = true;
                        } else {
                            C78333kU.A00.A04("RtcNotificationController", "Skipping notification update for model round", null);
                        }
                    }
                }
                c185578o2.A00 = callModel.inCallState;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A02(C185578o2 c185578o2) {
        AnonymousClass119 anonymousClass119Ami;
        String str;
        BinderC185818oc binderC185818oc;
        c185578o2.A07 = false;
        c185578o2.A08 = false;
        c185578o2.A0K.set(false);
        c185578o2.A05 = c185578o2.A0R ? AbstractC23750vr.A05(4) : AnonymousClass001.A0x();
        c185578o2.A0I.clear();
        if (c185578o2.A03 != null) {
            try {
                c185578o2.A09.unbindService(c185578o2.A0B);
            } catch (IllegalArgumentException e) {
                e = e;
                anonymousClass119Ami = c185578o2.A0D.Ami();
                str = "unbindService threw exception for unregistered service";
                anonymousClass119Ami.CqP("RtcNotificationController", str, e);
                C78333kU.A00.A05("RtcNotificationController", str, e);
                binderC185818oc = c185578o2.A03;
                if (binderC185818oc != null) {
                }
                c185578o2.A03 = null;
            } catch (NullPointerException e2) {
                e = e2;
                anonymousClass119Ami = c185578o2.A0D.Ami();
                str = "unbindService threw NPE";
                anonymousClass119Ami.CqP("RtcNotificationController", str, e);
                C78333kU.A00.A05("RtcNotificationController", str, e);
                binderC185818oc = c185578o2.A03;
                if (binderC185818oc != null) {
                }
                c185578o2.A03 = null;
            }
            binderC185818oc = c185578o2.A03;
            if (binderC185818oc != null) {
                binderC185818oc.A00 = null;
            }
            c185578o2.A03 = null;
        }
    }

    private final boolean A03(CallModel callModel) {
        if (this.A05.contains(128)) {
            return false;
        }
        ArrayList arrayList = callModel.selfParticipant.mediaState.audioStreams;
        C24750yX.A0B(arrayList);
        if ((arrayList instanceof Collection) && arrayList.isEmpty()) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            int i = ((AudioStream) it.next()).streamState;
            if (i == 3 || i == 2) {
                return true;
            }
        }
        return false;
    }

    @NeverInline
    private final boolean A04(CameraModel cameraModel) {
        return (this.A05.contains(64) || cameraModel == null || !cameraModel.cameraOn) ? false : true;
    }

    private final boolean A05(ScreenShareModel screenShareModel, ScreenShareModel screenShareModel2) {
        if (this.A05.contains(32)) {
            return (C24750yX.areEqual(screenShareModel2 != null ? Integer.valueOf(screenShareModel2.screenShareState) : null, screenShareModel != null ? Integer.valueOf(screenShareModel.screenShareState) : null) || screenShareModel2 == null || screenShareModel2.screenShareState != 0) ? false : true;
        }
        return false;
    }

    public final void A06(String str, String str2) {
        String str3;
        C24750yX.A0G(str, 0);
        int i = 0;
        C80113nm c80113nmA01 = AbstractC79973nY.A01(null, str, false);
        InterfaceC22261Aih interfaceC22261Aih = this.A0D;
        Function1 function1AXr = interfaceC22261Aih.AXr();
        if (interfaceC22261Aih.AnK().A0C) {
            ((Handler) this.A0M.getValue()).post(new RunnableC28663Dem(this));
        }
        C78333kU c78333kU = C78333kU.A00;
        StringBuilder sb = new StringBuilder();
        sb.append("Starting call tracking for: ");
        sb.append(str);
        sb.append(" | has custom subscriptions: ");
        sb.append(function1AXr != null);
        c78333kU.A04("RtcNotificationController", sb.toString(), null);
        int[] iArrA0S = AbstractC33121bL.A0S();
        do {
            int i2 = iArrA0S[i];
            AnonymousClass473 anonymousClass473 = this.A0G;
            CallModel callModel = (CallModel) ((C80023nd) c80113nmA01.AqB().invoke()).A00(CallModel.class);
            if (i2 == 0) {
                c78333kU.A04("CallNotificationLogger", AbstractC10760Rg.A0k("Call ID ", str, " | Call notification tracked"), null);
                AbstractC78323kT.A00(EnumC78313kS.A0r, null, str, callModel != null ? callModel.sharedCallId : null, null);
            } else {
                if (i2 != 1) {
                    throw C18O.A0T("No implementation bound to key: %s", AnonymousClass001.A1Z(i2));
                }
                String str4 = str2;
                C191158zE c191158zE = (C191158zE) C1C7.A02(null, anonymousClass473, 67478);
                CallModel callModel2 = (CallModel) ((C80023nd) AbstractC79973nY.A01(null, str, false).AqB().invoke()).A00(CallModel.class);
                if (callModel2 != null && (str3 = callModel2.sharedCallId) != null) {
                    str4 = str3;
                } else if (str2 == null) {
                    str4 = str;
                }
                c191158zE.A04(str4, 56);
                C186958qt c186958qt = (C186958qt) C1C7.A02(null, anonymousClass473, 66841);
                int iHashCode = str.hashCode();
                if (C186958qt.A09(c186958qt, Integer.valueOf(iHashCode), 16252930)) {
                    C273418w.A0C(c186958qt.A07).markerPoint(16252930, iHashCode, "notification_track_call");
                    C273418w.A0C(c186958qt.A07).markerAnnotate(16252930, iHashCode, "local_call_id", str);
                    C273418w.A0C(c186958qt.A07).markerAnnotate(16252930, iHashCode, "server_info_data", str4);
                }
            }
            i++;
        } while (i < 2);
        Map map = this.A0J;
        String str5 = c80113nmA01.A04;
        map.put(str5, c80113nmA01.A01(new C186818qf(str, this, 1), true));
        if (function1AXr != null) {
            this.A0H.put(str5, c80113nmA01.A01(new C22477AmH(28, this, function1AXr), true));
        }
    }
}
