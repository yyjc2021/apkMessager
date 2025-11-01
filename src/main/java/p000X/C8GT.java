package p000X;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.media.projection.MediaProjectionManager;
import android.os.PowerManager;
import android.text.style.StyleSpan;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.rtc.incall.activity.InCallActivity;
import com.facebook.messaging.rtc.links.api.VideoChatLink;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.call.gen.CallParticipant;
import com.facebook.rsys.screenshare.gen.ScreenShareModel;
import com.facebook.rsys.state.gen.State;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.8GT */
/* loaded from: classes5.dex */
public final class C8GT {
    public C4EB A00;
    public C206089q3 A01;
    public final FbUserSession A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final C273418w A0E;
    public final C273418w A0F;
    public final C273418w A0G;
    public final C273418w A0H;
    public final C4BO A0I;
    public final Context A0J;

    public C8GT(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A02 = fbUserSession;
        this.A03 = AbstractC29061Hl.A02(fbUserSession, 68165);
        this.A0D = AbstractC29061Hl.A02(fbUserSession, 65713);
        this.A05 = AbstractC29061Hl.A02(fbUserSession, 68177);
        this.A0C = AbstractC29061Hl.A02(fbUserSession, 66074);
        this.A0B = C273318u.A00(132608);
        this.A07 = AbstractC29061Hl.A02(fbUserSession, 66475);
        this.A06 = AbstractC29061Hl.A02(fbUserSession, 68155);
        this.A09 = AbstractC29061Hl.A02(fbUserSession, 69039);
        this.A0E = AbstractC29061Hl.A02(fbUserSession, 66444);
        this.A0G = AbstractC29061Hl.A02(fbUserSession, 66479);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A0J = contextA00;
        this.A0A = C27791Ba.A00(contextA00, 65621);
        this.A0H = AbstractC29061Hl.A02(fbUserSession, 68443);
        this.A0F = AbstractC29061Hl.A02(fbUserSession, 69079);
        this.A08 = C273518x.A00(65617);
        this.A04 = C273518x.A00(16424);
        this.A0I = new C188478uY(this, 14);
    }

    public static final void A00(C8QY c8qy, C8GT c8gt, String str) {
        C8Pz c8Pz = (C8Pz) ((InterfaceC22282Aj2) C273418w.A0D(c8gt.A0E));
        C8p4 c8p4A00 = C8Pz.A00(c8Pz);
        FbUserSession fbUserSession = c8Pz.A04;
        AGE age = new AGE();
        age.A00 = "main_activity";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c8p4A00.A02(fbUserSession, age, "tap_start_screen_sharing", "SCREEN_SHARING");
        C8Pz.A01(c8Pz, "click_entry_point", "footer_popup_item", null, null, -1L);
        if (c8qy.A02()) {
            c8qy.A01(new AGC(c8gt, str));
        } else {
            c8gt.A03(str);
        }
    }

    public static final void A01(C8GT c8gt) {
        C4EB c4eb = c8gt.A00;
        if (c4eb != null) {
            c4eb.DGl();
            c8gt.A00 = null;
        }
        AbstractC165617oR.A0M(c8gt.A05).A02(c8gt.A0I);
        C206089q3 c206089q3 = c8gt.A01;
        if (c206089q3 != null) {
            ((C174138Be) C273418w.A0D(c8gt.A0H)).A07.remove(c206089q3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x023d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A02(Context context, C8QY c8qy, String str) {
        Object systemService;
        C21059A0m c21059A0m;
        FbUserSession fbUserSession;
        A6d a6d;
        int i;
        int i2;
        int i3;
        C21059A0m c21059A0m2;
        FbUserSession fbUserSession2;
        int i4;
        Object[] objArr;
        int iA04 = AbstractC93754aD.A04(str, c8qy, 0);
        if (A05(str)) {
            AbstractC165627oS.A0d(this.A03).DAQ(5);
            return;
        }
        C8MN c8mn = (C8MN) C273418w.A0D(this.A0C);
        if (AbstractC165637oT.A0m(c8mn.A08).A0Q && c8mn.A03 && !c8mn.A01.A09) {
            C0M4 c0m4 = this.A0G.A00;
            if (!((C40611px) c0m4.get()).A0F()) {
                c21059A0m2 = (C21059A0m) C273418w.A0D(this.A0B);
                fbUserSession2 = this.A02;
                String strA0t = C18N.A0t(context, 2132032383);
                if (AbstractC165627oS.A0n(c0m4) != null) {
                    VideoChatLink videoChatLinkA0n = AbstractC165627oS.A0n(c0m4);
                    String strA01 = ((C2NL) C272118f.A01(16776)).A01(videoChatLinkA0n != null ? videoChatLinkA0n.A06 : null);
                    if (strA01 != null) {
                        strA0t = strA01;
                    }
                }
                i4 = 2132032384;
                objArr = new Object[]{strA0t};
            }
        } else {
            if (AbstractC165617oR.A0V(this.A0D).BVK()) {
                C0M4 c0m42 = this.A09.A00;
                if (((C201319gs) c0m42.get()).A01() && C8I7.A05(this.A07)) {
                    c21059A0m = (C21059A0m) C273418w.A0D(this.A0B);
                    fbUserSession = this.A02;
                    a6d = new A6d(AbstractC29061Hl.A02(fbUserSession, 65971), new ADD(c8qy, this, str), 4);
                    i = 2132032363;
                    i2 = 2132032362;
                    i3 = 2132032375;
                } else if (C8I7.A05(this.A07)) {
                    c21059A0m = (C21059A0m) C273418w.A0D(this.A0B);
                    fbUserSession = this.A02;
                    a6d = new A6d(AbstractC29061Hl.A02(fbUserSession, 65971), new ADE(c8qy, this, str), 3);
                    i = 2132032371;
                    i2 = 2132032370;
                    i3 = 2132032369;
                } else {
                    if (!((C201319gs) c0m42.get()).A01()) {
                        CallModel callModelA01 = C8QN.A01(AbstractC165637oT.A0k(this.A05));
                        if (callModelA01 == null) {
                            C174138Be c174138Be = (C174138Be) C273418w.A0D(this.A0H);
                            C273418w.A0G(c174138Be.A05);
                            FbUserSession fbUserSession3 = c174138Be.A00;
                            C271918d c271918dA00 = C271918d.A00(68186);
                            if (C18N.A1X(C1CO.A08(), 2342154951951716453L) && !((C8ID) c271918dA00.get()).A00(fbUserSession3) && !C174138Be.A00(c174138Be) && ((C8BV) C273418w.A0D(c174138Be.A02)).A01(fbUserSession3, C0RG.A03)) {
                                Object systemService2 = context.getSystemService("power");
                                C24750yX.A0K(systemService2, "null cannot be cast to non-null type android.os.PowerManager");
                                PowerManager powerManager = (PowerManager) systemService2;
                                systemService = context.getSystemService("activity");
                                if (systemService != null) {
                                    C24750yX.A0K(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
                                    throw C0RU.createAndThrow();
                                }
                                if (!((ActivityManager) systemService).isBackgroundRestricted() || powerManager.isIgnoringBatteryOptimizations(context.getPackageName()) || !C18N.A1X(C1CO.A08(), 36325751057832691L)) {
                                    A00(c8qy, this, str);
                                    return;
                                }
                                C21059A0m c21059A0m3 = (C21059A0m) C273418w.A0D(this.A0B);
                                FbUserSession fbUserSession4 = this.A02;
                                Object objA01 = C272118f.A01(3);
                                String strA0t2 = C18N.A0t(context, 2132032352);
                                C0DK c0dkA0H = AbstractC165637oT.A0H(context);
                                c0dkA0H.A03(context.getString(2132032348));
                                c0dkA0H.A06(new StyleSpan(1), strA0t2, strA0t2, 18);
                                DBT dbt = new DBT(context, objA01, 0);
                                DialogInterfaceC37358Hog dialogInterfaceC37358Hog = c21059A0m3.A00;
                                if (dialogInterfaceC37358Hog != null) {
                                    dialogInterfaceC37358Hog.hide();
                                }
                                C23061AwO c23061AwOA04 = ((C93784aG) C273418w.A0D(c21059A0m3.A01)).A04(context);
                                c23061AwOA04.A0M(2132032351);
                                c23061AwOA04.A0J(c0dkA0H.A00());
                                c23061AwOA04.A0D(dbt, 2132032350);
                                c23061AwOA04.A0B(dbt, 2132032349);
                                c23061AwOA04.A0H(new DialogInterfaceOnDismissListenerC21091A6z(fbUserSession4, c21059A0m3, iA04));
                                DialogInterfaceC37358Hog dialogInterfaceC37358HogA0L = c23061AwOA04.A0L();
                                c21059A0m3.A00 = dialogInterfaceC37358HogA0L;
                                ((InterfaceC22289Aj9) C1C7.A05(fbUserSession4, 68165)).A6M(c21059A0m3.A02);
                                dialogInterfaceC37358HogA0L.show();
                                return;
                            }
                        } else if (callModelA01.selfParticipant.userProfile.contactTypeExact != 7) {
                            ArrayList arrayList = callModelA01.remoteParticipants;
                            C24750yX.A0B(arrayList);
                            if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
                                Iterator it = arrayList.iterator();
                                while (it.hasNext()) {
                                    if (((CallParticipant) it.next()).userProfile.contactTypeExact == 7) {
                                        break;
                                    }
                                }
                                C174138Be c174138Be2 = (C174138Be) C273418w.A0D(this.A0H);
                                C273418w.A0G(c174138Be2.A05);
                                FbUserSession fbUserSession32 = c174138Be2.A00;
                                C271918d c271918dA002 = C271918d.A00(68186);
                                if (C18N.A1X(C1CO.A08(), 2342154951951716453L)) {
                                    Object systemService22 = context.getSystemService("power");
                                    C24750yX.A0K(systemService22, "null cannot be cast to non-null type android.os.PowerManager");
                                    PowerManager powerManager2 = (PowerManager) systemService22;
                                    systemService = context.getSystemService("activity");
                                    if (systemService != null) {
                                    }
                                }
                            }
                        }
                        C21059A0m.A00(context, this.A02, (C21059A0m) C273418w.A0D(this.A0B), null, new Object[0]);
                        return;
                    }
                    c21059A0m = (C21059A0m) C273418w.A0D(this.A0B);
                    fbUserSession = this.A02;
                    a6d = new A6d(AbstractC29061Hl.A02(fbUserSession, 65971), new ADF(c8qy, this, str), 5);
                    i = 2132032374;
                    i2 = 2132032373;
                    i3 = 2132032372;
                }
                Object[] objArr2 = new Object[0];
                DialogInterfaceC37358Hog dialogInterfaceC37358Hog2 = c21059A0m.A00;
                if (dialogInterfaceC37358Hog2 != null) {
                    dialogInterfaceC37358Hog2.hide();
                }
                C23061AwO c23061AwOA042 = ((C93784aG) C273418w.A0D(c21059A0m.A01)).A04(context);
                c23061AwOA042.A0M(i);
                c23061AwOA042.A0J(context.getString(i3, Arrays.copyOf(objArr2, 0)));
                c23061AwOA042.A0D(a6d, i2);
                c23061AwOA042.A0B(a6d, 2132032072);
                c23061AwOA042.A0H(new DDG(fbUserSession, c21059A0m, 5));
                DialogInterfaceC37358Hog dialogInterfaceC37358HogA0L2 = c23061AwOA042.A0L();
                c21059A0m.A00 = dialogInterfaceC37358HogA0L2;
                ((InterfaceC22289Aj9) C1C7.A05(fbUserSession, 68165)).A6M(c21059A0m.A02);
                dialogInterfaceC37358HogA0L2.show();
                return;
            }
            c21059A0m2 = (C21059A0m) C273418w.A0D(this.A0B);
            fbUserSession2 = this.A02;
            i4 = 2132032379;
            objArr = new Object[0];
        }
        C21059A0m.A00(context, fbUserSession2, c21059A0m2, i4, objArr);
    }

    /* JADX WARN: Type inference failed for: r1v6, types: [X.9q3, java.lang.Object] */
    public void A03(final String str) {
        ScreenShareModel screenShareModel;
        ScreenShareModel screenShareModel2;
        final C209509xg c209509xg = (C209509xg) C273418w.A0D(this.A0F);
        C4Z1 c4z1 = ((C176878Pi) C273418w.A0D(c209509xg.A07)).A00;
        B6B b6b = c4z1 != null ? ((InCallActivity) c4z1).A07 : null;
        if (b6b == null) {
            C78343kV.A03.A06("RsysScreenShareLauncher", "In call fragment is null", new Object[0]);
        } else {
            AbstractC186988qx abstractC186988qx = AbstractC165627oS.A0q(str).A00;
            if (abstractC186988qx == null || (screenShareModel2 = (ScreenShareModel) AbstractC186988qx.A04(ScreenShareModel.CONVERTER, abstractC186988qx)) == null || screenShareModel2.screenShareAvailability != 0) {
                C78353kW c78353kW = C78343kV.A03;
                AbstractC186988qx abstractC186988qx2 = AbstractC165627oS.A0q(str).A00;
                c78353kW.A08("RsysScreenShareLauncher", "Screen sharing is not available. Reason: %d", AnonymousClass001.A1Z((abstractC186988qx2 == null || (screenShareModel = (ScreenShareModel) AbstractC186988qx.A04(ScreenShareModel.CONVERTER, abstractC186988qx2)) == null) ? 3 : screenShareModel.screenShareAvailability));
            } else {
                c209509xg.A0D = !AbstractC165637oT.A1Y(c209509xg.A08);
                b6b.A1T(new AbstractC90684La() { // from class: X.9CL
                    /* JADX WARN: Removed duplicated region for block: B:19:0x0039  */
                    @Override // p000X.AbstractC90684La, p000X.C4GK
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public void Bo3(Intent intent, Fragment fragment, int i, int i2) {
                        State state;
                        C24750yX.A0G(fragment, 0);
                        if (i == 1645) {
                            String str2 = str;
                            AbstractC186988qx abstractC186988qx3 = AbstractC165627oS.A0r(str2).A00;
                            if (abstractC186988qx3 == null || (state = (State) AbstractC186988qx.A04(State.CONVERTER, abstractC186988qx3)) == null) {
                                C209509xg c209509xg2 = c209509xg;
                                c209509xg2.A00 = i2;
                                c209509xg2.A02 = intent;
                                if (i2 == -1) {
                                    C209509xg.A00(c209509xg2, str2);
                                } else {
                                    C78343kV.A03.A08("RsysScreenShareLauncher", "User did not give permission for screen sharing", new Object[0]);
                                    C8Pz.A01((C8Pz) ((InterfaceC22282Aj2) C273418w.A0D(c209509xg2.A09)), "session_cancel", null, null, null, -1L);
                                    c209509xg2.A0D = false;
                                }
                                if (!(fragment instanceof C62082rd)) {
                                    return;
                                }
                            } else {
                                int i3 = state.callState;
                                if (Integer.valueOf(i3) == null || ((i3 != 4 && i3 != 3 && i3 != 0) || !(fragment instanceof C62082rd))) {
                                }
                            }
                            ((C62082rd) fragment).A1U(this);
                        }
                    }
                });
                Object systemService = c209509xg.A01.getSystemService("media_projection");
                if (systemService == null) {
                    throw AnonymousClass001.A0O();
                }
                AbstractC10200Or.A05(((MediaProjectionManager) systemService).createScreenCaptureIntent(), b6b, 1645);
            }
        }
        AbstractC165617oR.A0M(this.A05).A03(this.A0I, C18170lm.A00);
        ?? r1 = new Object() { // from class: X.9q3
        };
        ((C174138Be) C273418w.A0D(this.A0H)).A07.add(r1);
        this.A01 = r1;
        AbstractC79973nY.A02(str).A01(new C22481AmL(str, this, 27), true);
        boolean zA1X = C18N.A1X(C1CO.A08(), 36320871975371703L);
        C1Dq c1DqA00 = C1Dq.A00(C273418w.A0D(this.A0A));
        c1DqA00.A05(new C21301AGh(this, str, zA1X), "android.intent.action.SCREEN_OFF");
        if (zA1X) {
            c1DqA00.A04(AbstractC93754aD.A0I(this.A08));
        }
        C28301Dr c28301DrA02 = c1DqA00.A02();
        this.A00 = c28301DrA02;
        c28301DrA02.Cm1();
    }

    @NeverInline
    public void A04(String str, Integer num) {
        C24750yX.A0I(str, num);
        ((C209509xg) C273418w.A0D(this.A0F)).A02(str, num);
        A01(this);
    }

    public boolean A05(String str) {
        C24750yX.A0G(str, 0);
        return C8JG.A00((C80023nd) AbstractC79973nY.A01(null, str, false).AqB().invoke()).A00();
    }
}
