package p000X;

import android.app.Activity;
import android.app.PendingIntent;
import android.app.PictureInPictureParams;
import android.app.RemoteAction;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Pair;
import android.util.Rational;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.analytics.perf.events.events.CallScreenPictureInPictureEnter;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.rsys.audio.gen.AudioModel;
import com.facebook.rsys.audio.gen.AudioOutputRoute;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.callcontext.gen.CallContext;
import com.facebook.rsys.state.gen.State;
import com.facebook.rtc.views.omnigrid.GridLayoutConfigForLayoutInput;
import com.facebook.rtc.views.omnigrid.GridLayoutInput;
import com.facebook.rtc.views.omnigrid.GridSelfViewLocation;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebook.user.model.User;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.8Fx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C175248Fx extends AbstractC36456HTr {
    public Activity A00;
    public Rational A01;
    public Rational A02;
    public C201089gN A03;
    public AudioOutputRoute A04;
    public boolean A05;
    public boolean A06;
    public Rational A07;
    public boolean A08;
    public boolean A09;
    public final Context A0A;
    public final FbUserSession A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final C273418w A0E;
    public final C273418w A0F;
    public final C273418w A0G;
    public final C273418w A0H;
    public final C273418w A0I;
    public final C273418w A0J;
    public final C273418w A0K;
    public final C273418w A0L;
    public final C273418w A0M;
    public final C273418w A0N;
    public final C273418w A0O;
    public final C273418w A0P;
    public final C273418w A0Q;
    public final C273418w A0R;
    public final C273418w A0S;
    public final C273418w A0T;
    public final C0K4 A0U;
    public final C4BO A0V;
    public final AbstractC89654Ge A0W;
    public final C175258Fy A0X;
    public final AbstractC191298zS A0Y;
    public volatile boolean A0Z;
    public static final Rational A0c = new Rational(9, 16);
    public static final Rational A0d = new Rational(16, 9);
    public static final Rational A0b = new Rational(100, 239);
    public static final Rational A0a = new Rational(239, 100);

    public C175248Fx(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(fbUserSession, 2);
        this.A0A = context;
        this.A0B = fbUserSession;
        this.A0G = AbstractC29061Hl.A00(context, fbUserSession, 65713);
        this.A0C = AbstractC29061Hl.A00(context, fbUserSession, 68177);
        this.A0O = AbstractC29061Hl.A00(context, fbUserSession, 68132);
        this.A0P = C273518x.A00(66852);
        this.A0Q = AbstractC29061Hl.A00(context, fbUserSession, 65971);
        this.A0T = AbstractC29061Hl.A00(context, fbUserSession, 66479);
        this.A0D = AbstractC29061Hl.A00(context, fbUserSession, 66475);
        this.A0N = AbstractC29061Hl.A00(context, fbUserSession, 66070);
        this.A0R = AbstractC29061Hl.A00(context, fbUserSession, 68457);
        this.A0F = AbstractC29061Hl.A00(context, fbUserSession, 66419);
        this.A0S = AbstractC29061Hl.A02(fbUserSession, 67152);
        this.A0L = C273518x.A00(65727);
        this.A0U = AnonymousClass016.A01(new C186548qD(this, 27));
        this.A0E = C273318u.A01(context, 67836);
        this.A0H = AbstractC29061Hl.A00(context, fbUserSession, 68174);
        this.A0I = AbstractC29061Hl.A00(context, fbUserSession, 66451);
        this.A0K = C273518x.A00(81999);
        this.A0J = C273518x.A00(66450);
        this.A0M = C273518x.A00(65728);
        AudioOutputRoute audioOutputRoute = AudioOutputRoute.UNKNOWN;
        C24750yX.A0D(audioOutputRoute);
        this.A04 = audioOutputRoute;
        this.A0Y = new C191408zd(this, 10);
        this.A0W = new C191448zo(this, 4);
        this.A0X = new C175258Fy(this);
        this.A0V = new C188478uY(this, 13);
    }

    /* JADX WARN: Removed duplicated region for block: B:139:0x0303 A[PHI: r0
      0x0303: PHI (r0v1 android.util.Rational) = (r0v0 android.util.Rational), (r0v12 android.util.Rational) binds: [B:123:0x02ab, B:138:0x0301] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x021a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final PictureInPictureParams A00(int i) throws Resources.NotFoundException {
        Rational rationalA01;
        List list;
        PendingIntent pendingIntentA00;
        C78353kW c78353kW;
        Object[] objArr;
        String str;
        String str2;
        RemoteAction remoteAction;
        PendingIntent pendingIntentA002;
        PendingIntent pendingIntentA003;
        PendingIntent pendingIntentA004;
        C80023nd c80023ndA0u;
        PictureInPictureParams.Builder builder = new PictureInPictureParams.Builder();
        Activity activity = this.A00;
        if (activity != null) {
            C190048xJ c190048xJ = (C190048xJ) this.A0U.getValue();
            if (((C40611px) c190048xJ.A07.A00.get()).A0H()) {
                list = C190048xJ.A0D;
            } else if (((C189598wT) C273418w.A0D(c190048xJ.A02)).A03() || AbstractC165637oT.A0m(c190048xJ.A03).A0V) {
                list = C190048xJ.A0C;
            } else {
                AudioModel audioModel = (AudioModel) AbstractC186988qx.A04(AudioModel.CONVERTER, AbstractC165637oT.A0k(c190048xJ.A01));
                AudioOutputRoute audioOutputRoute = audioModel != null ? audioModel.activeAudioOutputRoute : null;
                list = (C24750yX.areEqual(audioOutputRoute, AudioOutputRoute.EARPIECE) || C24750yX.areEqual(audioOutputRoute, AudioOutputRoute.SPEAKER)) ? C190048xJ.A0A : C190048xJ.A0B;
            }
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int iOrdinal = ((EnumC190128xR) it.next()).ordinal();
                if (iOrdinal == 0) {
                    C45761zk c45761zkA0D = AbstractC165617oR.A0D(c190048xJ.A06);
                    C0M4 c0m4 = c190048xJ.A01.A00;
                    CallModel callModelA00 = AbstractC186988qx.A00(c0m4);
                    Icon iconCreateWithResource = Icon.createWithResource(activity, c45761zkA0D.A04((callModelA00 == null || C8R2.A0F(callModelA00)) ? EnumC34131dQ.A55 : EnumC34131dQ.A57));
                    C24750yX.A0C(iconCreateWithResource);
                    Resources resources = activity.getResources();
                    CallModel callModelA002 = AbstractC186988qx.A00(c0m4);
                    if (callModelA002 != null) {
                        int i2 = C8R2.A0F(callModelA002) ? 2132028969 : 2132028970;
                        String strA0k = AbstractC93744aC.A0k(resources, i2);
                        Map map = (Map) c190048xJ.A08.getValue();
                        if (map == null) {
                            pendingIntentA00 = C190048xJ.A00(activity, c190048xJ, "RTC_PIP_TOGGLE_MUTE_MIC_ACTION");
                            if (pendingIntentA00 == null) {
                                c78353kW = C78343kV.A03;
                                objArr = new Object[0];
                                str = "PictureInPictureRemoteActionsController";
                                str2 = "Pending intent null for mic action";
                                c78353kW.A09(str, str2, objArr);
                            } else {
                                remoteAction = new RemoteAction(iconCreateWithResource, activity.getResources().getString(2132030482), strA0k, pendingIntentA00);
                                arrayListA0t.add(remoteAction);
                            }
                        } else {
                            EnumC190128xR enumC190128xR = EnumC190128xR.A03;
                            Object objA00 = map.get(enumC190128xR);
                            if (objA00 == null) {
                                objA00 = C190048xJ.A00(activity, c190048xJ, "RTC_PIP_TOGGLE_MUTE_MIC_ACTION");
                                map.put(enumC190128xR, objA00);
                            }
                            pendingIntentA00 = (PendingIntent) objA00;
                            if (pendingIntentA00 == null) {
                            }
                            remoteAction = new RemoteAction(iconCreateWithResource, activity.getResources().getString(2132030482), strA0k, pendingIntentA00);
                            arrayListA0t.add(remoteAction);
                        }
                    }
                } else if (iOrdinal == 3) {
                    Icon iconCreateWithResource2 = Icon.createWithResource(activity, AbstractC165617oR.A0D(c190048xJ.A06).A04(EnumC34131dQ.A5Z));
                    C24750yX.A0C(iconCreateWithResource2);
                    Map map2 = (Map) c190048xJ.A08.getValue();
                    if (map2 == null) {
                        pendingIntentA002 = C190048xJ.A00(activity, c190048xJ, "RTC_PIP_END_CALL_ACTION");
                        if (pendingIntentA002 == null) {
                            c78353kW = C78343kV.A03;
                            objArr = new Object[0];
                            str = "PictureInPictureRemoteActionsController";
                            str2 = "Pending intent null for end call action";
                            c78353kW.A09(str, str2, objArr);
                        } else {
                            remoteAction = new RemoteAction(iconCreateWithResource2, activity.getResources().getString(2132030480), activity.getResources().getString(2132030481), pendingIntentA002);
                            arrayListA0t.add(remoteAction);
                        }
                    } else {
                        EnumC190128xR enumC190128xR2 = EnumC190128xR.A02;
                        Object objA002 = map2.get(enumC190128xR2);
                        if (objA002 == null) {
                            objA002 = C190048xJ.A00(activity, c190048xJ, "RTC_PIP_END_CALL_ACTION");
                            map2.put(enumC190128xR2, objA002);
                        }
                        pendingIntentA002 = (PendingIntent) objA002;
                        if (pendingIntentA002 == null) {
                        }
                        remoteAction = new RemoteAction(iconCreateWithResource2, activity.getResources().getString(2132030480), activity.getResources().getString(2132030481), pendingIntentA002);
                        arrayListA0t.add(remoteAction);
                    }
                } else if (iOrdinal != 1) {
                    if (iOrdinal != 2) {
                        throw C18N.A16();
                    }
                    AudioModel audioModel2 = (AudioModel) AbstractC186988qx.A04(AudioModel.CONVERTER, AbstractC165637oT.A0k(c190048xJ.A01));
                    boolean zAreEqual = C24750yX.areEqual(audioModel2 != null ? audioModel2.activeAudioOutputRoute : null, AudioOutputRoute.SPEAKER);
                    Icon iconCreateWithResource3 = Icon.createWithResource(activity, AbstractC165617oR.A0D(c190048xJ.A06).A04(zAreEqual ? EnumC34131dQ.A0q : EnumC34131dQ.A0p));
                    C24750yX.A0C(iconCreateWithResource3);
                    String strA0k2 = AbstractC93744aC.A0k(activity.getResources(), zAreEqual ? 2132033354 : 2132033353);
                    Map map3 = (Map) c190048xJ.A08.getValue();
                    if (map3 == null) {
                        pendingIntentA003 = C190048xJ.A00(activity, c190048xJ, "RTC_PIP_TOGGLE_SPEAKER_ACTION");
                        if (pendingIntentA003 == null) {
                            c78353kW = C78343kV.A03;
                            objArr = new Object[0];
                            str = "PictureInPictureRemoteActionsController";
                            str2 = "Pending intent null for speaker action";
                            c78353kW.A09(str, str2, objArr);
                        } else {
                            remoteAction = new RemoteAction(iconCreateWithResource3, activity.getResources().getString(2132030483), strA0k2, pendingIntentA003);
                            arrayListA0t.add(remoteAction);
                        }
                    } else {
                        EnumC190128xR enumC190128xR3 = EnumC190128xR.A04;
                        Object objA003 = map3.get(enumC190128xR3);
                        if (objA003 == null) {
                            objA003 = C190048xJ.A00(activity, c190048xJ, "RTC_PIP_TOGGLE_SPEAKER_ACTION");
                            map3.put(enumC190128xR3, objA003);
                        }
                        pendingIntentA003 = (PendingIntent) objA003;
                        if (pendingIntentA003 == null) {
                        }
                        remoteAction = new RemoteAction(iconCreateWithResource3, activity.getResources().getString(2132030483), strA0k2, pendingIntentA003);
                        arrayListA0t.add(remoteAction);
                    }
                } else if (AbstractC165637oT.A0m(c190048xJ.A03).A0G) {
                    C45761zk c45761zkA0D2 = AbstractC165617oR.A0D(c190048xJ.A06);
                    C0M4 c0m42 = c190048xJ.A01.A00;
                    CallModel callModelA003 = AbstractC186988qx.A00(c0m42);
                    Icon iconCreateWithResource4 = Icon.createWithResource(activity, c45761zkA0D2.A04((callModelA003 == null || C8R2.A0H(callModelA003)) ? EnumC34131dQ.A1U : EnumC34131dQ.A1V));
                    C24750yX.A0C(iconCreateWithResource4);
                    Resources resources2 = activity.getResources();
                    CallModel callModelA004 = AbstractC186988qx.A00(c0m42);
                    if (callModelA004 != null) {
                        int i3 = C8R2.A0H(callModelA004) ? 2132035207 : 2132035205;
                        String strA0k3 = AbstractC93744aC.A0k(resources2, i3);
                        Map map4 = (Map) c190048xJ.A08.getValue();
                        if (map4 == null) {
                            pendingIntentA004 = C190048xJ.A00(activity, c190048xJ, "RTC_PIP_TOGGLE_CAMERA_ACTION");
                            if (pendingIntentA004 == null) {
                                c78353kW = C78343kV.A03;
                                objArr = new Object[0];
                                str = "PictureInPictureRemoteActionsController";
                                str2 = "Pending intent null for camera action";
                                c78353kW.A09(str, str2, objArr);
                            } else {
                                remoteAction = new RemoteAction(iconCreateWithResource4, activity.getResources().getString(2132030484), strA0k3, pendingIntentA004);
                                C80113nm c80113nmA00 = AbstractC79973nY.A00();
                                remoteAction.setEnabled(!((c80113nmA00 != null || (c80023ndA0u = AbstractC165607oQ.A0u(c80113nmA00)) == null) ? false : C8JG.A00(c80023ndA0u).A00()));
                                arrayListA0t.add(remoteAction);
                            }
                        } else {
                            EnumC190128xR enumC190128xR4 = EnumC190128xR.A05;
                            Object objA004 = map4.get(enumC190128xR4);
                            if (objA004 == null) {
                                objA004 = C190048xJ.A00(activity, c190048xJ, "RTC_PIP_TOGGLE_CAMERA_ACTION");
                                map4.put(enumC190128xR4, objA004);
                            }
                            pendingIntentA004 = (PendingIntent) objA004;
                            if (pendingIntentA004 == null) {
                            }
                            remoteAction = new RemoteAction(iconCreateWithResource4, activity.getResources().getString(2132030484), strA0k3, pendingIntentA004);
                            C80113nm c80113nmA002 = AbstractC79973nY.A00();
                            if (c80113nmA002 != null) {
                                remoteAction.setEnabled(!((c80113nmA002 != null || (c80023ndA0u = AbstractC165607oQ.A0u(c80113nmA002)) == null) ? false : C8JG.A00(c80023ndA0u).A00()));
                                arrayListA0t.add(remoteAction);
                            }
                        }
                    }
                }
            }
            builder.setActions(arrayListA0t);
        }
        Rational rational = this.A07;
        Rational rationalA012 = this.A02;
        Rational rational2 = null;
        if (rationalA012 != null) {
            rationalA01 = A01(rationalA012);
            if (rational == null || Math.abs(rationalA01.doubleValue() - rational.doubleValue()) > 0.01d) {
                this.A07 = rationalA01;
                rational2 = rationalA01;
            }
        } else {
            if (this.A0Z || !C18N.A1X(C1CO.A08(), 36324398143133219L)) {
                rationalA012 = ((C40601pw) this.A0O.A00.get()).A01();
                if (rationalA012 != null) {
                }
            } else {
                AbstractC165607oQ.A1T(C78343kV.A03, "PictureInPictureActivityController", "skipping calculatePiPAspectRation - MarloGridNative so not loaded yet");
            }
            Rational rational3 = this.A01;
            if (rational3 != null) {
                this.A01 = null;
                rational2 = rational3;
            } else {
                rationalA01 = (i == 1 || i != 2) ? A0c : A0d;
                rational2 = rationalA01;
            }
        }
        C78353kW c78353kW2 = C78343kV.A03;
        StringBuilder sb = new StringBuilder();
        sb.append("Configuring PiP aspect ratio to ");
        sb.append(rational2);
        c78353kW2.A07("PictureInPictureActivityController", sb.toString(), new Object[0]);
        if (rational2 != null) {
            builder.setAspectRatio(rational2);
        }
        PictureInPictureParams pictureInPictureParamsBuild = builder.build();
        C24750yX.A0C(pictureInPictureParamsBuild);
        return pictureInPictureParamsBuild;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Rational A01(Rational rational) {
        AbstractC186988qx abstractC186988qxA01 = ((C40561pr) this.A0C.A00.get()).A01();
        InterfaceC881448s interfaceC881448s = CallModel.CONVERTER;
        C24750yX.A0D(interfaceC881448s);
        if (C8R2.A08((CallModel) abstractC186988qxA01.A05(interfaceC881448s)).size() == 2) {
            C273418w.A0G(this.A0P);
            if (!C18N.A1X(C1CO.A0A(this.A0B), 36317277088002257L)) {
                Rational rational2 = A0b;
                if (rational.compareTo(rational2) >= 0) {
                    rational2 = A0a;
                    if (rational.compareTo(rational2) > 0) {
                    }
                }
                return rational2;
            }
            if (!(!C8R2.A0H(r3))) {
                return rational.getNumerator() < rational.getDenominator() ? new Rational(rational.getNumerator() * 2, rational.getDenominator()) : A0a;
            }
        }
        return rational;
    }

    public static final void A02(C175248Fx c175248Fx) {
        Activity activity;
        if (c175248Fx.A08 || (activity = c175248Fx.A00) == null || !activity.isInPictureInPictureMode()) {
            return;
        }
        C78343kV.A03.A07("PictureInPictureActivityController", "Updating PiP params", C18N.A1Z());
        Activity activity2 = c175248Fx.A00;
        if (activity2 != null) {
            try {
                Rational rational = c175248Fx.A07;
                activity2.setPictureInPictureParams(c175248Fx.A00(AbstractC165617oR.A0A(activity2).orientation));
                Rational rational2 = c175248Fx.A07;
                if (Build.VERSION.SDK_INT == 31 && !C24750yX.areEqual(rational2, rational)) {
                    View decorView = activity2.getWindow().getDecorView();
                    C24750yX.A0C(decorView);
                    ViewGroup.LayoutParams layoutParams = decorView.getLayoutParams();
                    if (!(layoutParams instanceof WindowManager.LayoutParams) || layoutParams == null) {
                        C273418w.A06(c175248Fx.A0L).DBI("PictureInPictureActivityController", "Failed to update picture-in-picture params");
                    } else {
                        activity2.getWindowManager().updateViewLayout(decorView, decorView.getLayoutParams());
                    }
                }
            } catch (IllegalStateException e) {
                C273418w.A06(c175248Fx.A0L).softReport("PictureInPictureActivityController", "Failed to update picture-in-picture params", e);
            }
        }
        c175248Fx.A02 = null;
    }

    private final void A03(Exception exc) {
        InterfaceC22250AiV interfaceC22250AiV;
        this.A08 = false;
        C78343kV.A03.A05("PictureInPictureActivityController", AbstractC10760Rg.A0Z("Failed to enter picture-in-picture mode: ", exc != null ? AbstractC22810u3.A00(exc) : null), new Object[0]);
        if (AbstractC165637oT.A1Y(this.A0G) && this.A03 == null && ((interfaceC22250AiV = ((C8QT) C273418w.A0D(this.A0I)).A01) == null || !interfaceC22250AiV.Bch())) {
            this.A03 = ((C8GQ) C273418w.A0D(this.A0H)).A01(this.A0B, exc, "PictureInPictureActivityController_pause_camera_error_pip");
        }
        this.A07 = null;
        C174278Bu.A00(this.A0J).markerEnd(887570397, (short) 3);
        C273418w.A0G(this.A0K);
    }

    private final boolean A04(Activity activity) {
        CallContext callContext;
        String str;
        C0M4 c0m4 = this.A0O.A00;
        if (((C40601pw) c0m4.get()).A05()) {
            C78343kV.A03.A07("PictureInPictureActivityController", "PictureInPictureSharedState.isInPictureInPictureMode == true, not calling activity.enterPictureInPictureMode", new Object[0]);
            return true;
        }
        AbstractC186988qx abstractC186988qxA01 = ((C40561pr) this.A0C.A00.get()).A01();
        InterfaceC881448s interfaceC881448s = CallModel.CONVERTER;
        C24750yX.A0D(interfaceC881448s);
        CallModel callModel = (CallModel) abstractC186988qxA01.A05(interfaceC881448s);
        C174278Bu c174278Bu = (C174278Bu) this.A0J.A00.get();
        boolean zA0K = C8R2.A0K(callModel);
        QuickPerformanceLogger quickPerformanceLogger = c174278Bu.A00;
        quickPerformanceLogger.markerStart(887570397, false);
        quickPerformanceLogger.markerPoint(887570397, "start_enter_pip");
        quickPerformanceLogger.markerAnnotate(887570397, "is_video_call", zA0K);
        C0M4 c0m42 = this.A0K.A00;
        c0m42.get();
        try {
            this.A08 = true;
            int i = activity.getResources().getConfiguration().orientation;
            PictureInPictureParams pictureInPictureParamsA00 = A00(i);
            C78353kW c78353kW = C78343kV.A03;
            c78353kW.A07("PictureInPictureActivityController", "Entering PiP mode", new Object[0]);
            c0m42.get();
            c0m42.get();
            C03S.A01(new C03R("orientation", String.valueOf(i)));
            this.A0E.A00.get();
            if (callModel != null && (callContext = callModel.callContext) != null && (str = callContext.selfActorId) != null && str.length() != 0) {
                User user = (User) C273318u.A05(this.A0A, 66265);
                Context applicationContext = activity.getApplicationContext();
                if (user != null) {
                    AbstractC165607oQ.A1G(applicationContext, applicationContext.getResources().getString(2132019546, user.A0a.displayName), 1);
                }
            }
            if (!activity.enterPictureInPictureMode(pictureInPictureParamsA00)) {
                A03(null);
                return false;
            }
            C40601pw c40601pw = (C40601pw) c0m4.get();
            c40601pw.A03.A00.get();
            if (c40601pw.A00 != 0) {
                C273418w.A06(c40601pw.A04).DBR(C18M.A00(826), "Should not be in PiP before entering PiP");
            }
            c40601pw.A00 = 1;
            C40601pw.A00(c40601pw);
            c78353kW.A07("PictureInPictureActivityController", "Entered PiP mode (enterPictureInPictureMode returns)", new Object[0]);
            c0m42.get();
            return true;
        } catch (IllegalStateException | NullPointerException e) {
            A03(e);
            return false;
        }
    }

    public static final boolean A05(Activity activity, C175248Fx c175248Fx) {
        C0M4 c0m4 = c175248Fx.A0C.A00;
        AbstractC186988qx abstractC186988qxA01 = ((C40561pr) c0m4.get()).A01();
        InterfaceC881448s interfaceC881448s = State.CONVERTER;
        C24750yX.A0D(interfaceC881448s);
        State state = (State) abstractC186988qxA01.A06(interfaceC881448s);
        AbstractC186988qx abstractC186988qxA012 = ((C40561pr) c0m4.get()).A01();
        InterfaceC881448s interfaceC881448s2 = CallModel.CONVERTER;
        C24750yX.A0D(interfaceC881448s2);
        CallModel callModel = (CallModel) abstractC186988qxA012.A05(interfaceC881448s2);
        if (!state.isActive || state.callState == 4) {
            return false;
        }
        if (callModel != null && callModel.inCallState == 2) {
            return false;
        }
        C0M4 c0m42 = c175248Fx.A0T.A00;
        if (((C40611px) c0m42.get()).A0I()) {
            c0m42.get();
        }
        if (((C49W) c175248Fx.A0G.A00.get()).BZS() || ((C8I7) c175248Fx.A0D.A00.get()).A07 || ((C33877FxR) c175248Fx.A0N.A00.get()).A00 || ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36316632842448159L)) {
            return false;
        }
        return c175248Fx.A04(activity);
    }

    @Override // p000X.HTe, p000X.C4GX
    public void Bnp(Activity activity) {
        C24750yX.A0G(activity, 0);
        this.A00 = activity;
        if (!this.A0Z && ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36324398143133219L)) {
            ((AbstractC89874Hd) this.A0M.A00.get()).execute(new Runnable() { // from class: X.8GD
                public static final String __redex_internal_original_name = "PictureInPictureActivityController$preloadMarloGrid$1";

                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC190028xH.A00(new GridLayoutInput(C17700kr.A00, new GridLayoutConfigForLayoutInput(0, 0, 0, 0, 0, 0, 0, 0, false, false, false, false, false, GridSelfViewLocation.TOP_RIGHT, null), SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE));
                    C175248Fx c175248Fx = this.A00;
                    c175248Fx.A0Z = true;
                    C175248Fx.A02(c175248Fx);
                }
            });
        }
        C40601pw c40601pw = (C40601pw) this.A0O.A00.get();
        boolean zIsInPictureInPictureMode = activity.isInPictureInPictureMode();
        int i = c40601pw.A00;
        if (zIsInPictureInPictureMode || i != 0) {
            c40601pw.A04(zIsInPictureInPictureMode);
        }
    }

    @Override // p000X.AbstractC36456HTr, p000X.C49N
    public void BrL(Activity activity) {
        C24750yX.A0G(activity, 0);
        Intent intent = activity.getIntent();
        if (intent == null || !intent.getBooleanExtra("SHOULD_LAUNCH_IN_PICTURE_IN_PICTURE", false)) {
            return;
        }
        intent.removeExtra("SHOULD_LAUNCH_IN_PICTURE_IN_PICTURE");
        A04(activity);
    }

    @Override // p000X.HTe, p000X.C4GX
    public void C03(Activity activity) {
        AbstractC165617oR.A0P(this.A0O).A04(false);
        this.A00 = null;
        this.A02 = null;
        this.A08 = false;
        this.A07 = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0079  */
    @Override // p000X.AbstractC36456HTr, p000X.C49N
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CK5(Activity activity, boolean z) {
        InterfaceC22250AiV interfaceC22250AiV;
        C24750yX.A0G(activity, 0);
        C78343kV.A03.A07("PictureInPictureActivityController", AbstractC10760Rg.A1D("onPictureInPictureModeChanged to ", z), new Object[0]);
        CallModel callModelA00 = AbstractC186988qx.A00(this.A0C.A00);
        if (callModelA00 != null) {
            String str = callModelA00.inCallState == 4 ? "outgoing_ringing" : "connected";
            if (this.A09) {
                C273418w.A0G(this.A0P);
                if (C18N.A1X(C1CO.A0B(this.A0B, 0), 36317277087346894L)) {
                    AbstractC165637oT.A0n().A02(AbstractC165627oS.A0l(this.A0Q).A01, new AGJ(C18O.A0x("callstate", str), "BUTTON_"), "PIP_DISMISSED", "CALL_UI");
                }
                if (C8R2.A0H(callModelA00) && ((interfaceC22250AiV = ((C8QT) C273418w.A0D(this.A0I)).A01) == null || !interfaceC22250AiV.Bch())) {
                    Context applicationContext = activity.getApplicationContext();
                    AbstractC165607oQ.A1G(applicationContext, applicationContext.getText(2132030479), 1);
                }
                if (z) {
                    C273418w.A0G(this.A0P);
                    if (C18N.A1X(C1CO.A0B(this.A0B, 0), 36317277087346894L)) {
                        C191188zH.A03(AbstractC165627oS.A0l(this.A0Q), "CALL_UI", "PIP_SHOWN", C18O.A0x("callstate", str));
                    }
                }
            } else if (!z) {
                C273418w.A0G(this.A0P);
                if (C18N.A1X(C1CO.A0B(this.A0B, 0), 36317277087346894L)) {
                    AbstractC165637oT.A0n().A02(AbstractC165627oS.A0l(this.A0Q).A01, new AGJ(C18O.A0x("callstate", str), "BUTTON_"), "PIP_EXPAND_TO_FULLSCREEN", "CALL_UI");
                }
            }
            AbstractC165627oS.A0v(this.A0F).A02 = new Pair(Boolean.valueOf(z), z ? null : Long.valueOf(System.currentTimeMillis()));
            this.A08 = false;
            QuickPerformanceLogger quickPerformanceLogger = ((C174278Bu) C273418w.A0D(this.A0J)).A00;
            if (z) {
                quickPerformanceLogger.markerPoint(887570397, "complete_enter_pip");
                C273418w.A0G(this.A0K);
                C191188zH.A03(AbstractC165627oS.A0l(this.A0Q), "CALL_UI", "PIP_SHOWN", null);
                ((C8LJ) C273418w.A0D(this.A0R)).A00(true);
                C185128nE c185128nE = (C185128nE) C273418w.A0D(this.A0S);
                C62112rg c62112rgA00 = C1NF.A00((C1NF) AbstractC93754aD.A0K(), C1OD.A04, "room_pip_impression");
                if (c62112rgA00.isSampled()) {
                    C9BV c9bv = new C9BV();
                    String strA00 = C185128nE.A01(c185128nE).A00();
                    if (strA00 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    c9bv.A07("tray_session_id", C185128nE.A02(c9bv, c185128nE, strA00));
                    c62112rgA00.A7h(c9bv, "session_ids");
                    c62112rgA00.A5q(EnumC32506FNa.MESSENGER, "surface");
                    c62112rgA00.A5q(FOQ.A04, "sheet_type");
                    c62112rgA00.A5q(FOP.A03, Property.SYMBOL_Z_ORDER_SOURCE);
                    c62112rgA00.A5q(EnumC32517FNt.EMPTY_LOBBY_PIP, "creation_version");
                    c62112rgA00.Beo();
                }
                if (this.A02 != null) {
                    A02(this);
                }
            } else {
                quickPerformanceLogger.markerPoint(887570397, "exit_pip");
                quickPerformanceLogger.markerEnd(887570397, (short) 2);
                C191188zH.A03(AbstractC165627oS.A0l(this.A0Q), "CALL_UI", "PIP_HIDDEN", null);
                ((C8LJ) C273418w.A0D(this.A0R)).A00(false);
                this.A02 = null;
                this.A07 = null;
            }
            AbstractC165617oR.A0P(this.A0O).A04(z);
        }
    }

    @Override // p000X.HTe, p000X.C4GX
    public void CQZ(Activity activity) {
        C201089gN c201089gN = this.A03;
        if (c201089gN != null) {
            c201089gN.A00(null, "PictureInPictureActivityController_pause_camera_error_pip", false);
        }
        this.A03 = null;
    }

    @Override // p000X.HTe, p000X.C4GX
    public void CVj(Activity activity) {
        ((C49W) this.A0G.A00.get()).A7U(this.A0Y);
        C0M4 c0m4 = this.A0C.A00;
        C40561pr c40561pr = (C40561pr) c0m4.get();
        C0M4 c0m42 = this.A0R.A00;
        C4BO c4bo = ((C8LJ) c0m42.get()).A05;
        C18170lm c18170lm = C18170lm.A00;
        c40561pr.A03(c4bo, c18170lm);
        ((C40561pr) c0m4.get()).A03(this.A0V, c18170lm);
        ((C40611px) this.A0T.A00.get()).A0C(this.A0W);
        C8LJ c8lj = (C8LJ) c0m42.get();
        C0M4 c0m43 = this.A0O.A00;
        c8lj.A00(((C40601pw) c0m43.get()).A05());
        ((C40601pw) c0m43.get()).A02 = this.A0X;
        A02(this);
        this.A09 = false;
    }

    @Override // p000X.HTe, p000X.C4GX
    public void CWu(Activity activity) {
        C24750yX.A0G(activity, 0);
        this.A09 = true;
        AbstractC165627oS.A0j(this.A0T).A0D(this.A0W);
        C0M4 c0m4 = this.A0R.A00;
        ((C8LJ) c0m4.get()).A00(false);
        AbstractC165617oR.A0V(this.A0G).CpX(this.A0Y);
        C0M4 c0m42 = this.A0C.A00;
        ((C40561pr) c0m42.get()).A02(((C8LJ) c0m4.get()).A05);
        ((C40561pr) c0m42.get()).A02(this.A0V);
        AbstractC165617oR.A0P(this.A0O).A02 = null;
        DisplayMetrics displayMetricsA08 = C18O.A08(activity);
        this.A01 = A01(new Rational(displayMetricsA08.widthPixels, displayMetricsA08.heightPixels));
        A02(this);
    }

    @Override // p000X.AbstractC36456HTr, p000X.C49N
    public void Cd3(Activity activity) {
        AbstractC191478zr abstractC191478zr;
        ThreadKey threadKey;
        C24750yX.A0G(activity, 0);
        boolean zA05 = A05(activity, this);
        C80113nm c80113nmA00 = AbstractC79973nY.A00();
        if (c80113nmA00 == null || (abstractC191478zr = (AbstractC191478zr) ((C80023nd) c80113nmA00.AqB().invoke()).A00(AbstractC191478zr.class)) == null || (threadKey = abstractC191478zr.A00) == null) {
            return;
        }
        C25W.A01(null, new CallScreenPictureInPictureEnter(threadKey, threadKey.A0z().hashCode(), zA05));
    }
}
