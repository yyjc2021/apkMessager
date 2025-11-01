package com.facebook.messaging.rtc.incall.activity;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.messaging.analytics.perf.events.events.CallScreenPictureInPictureEnter;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebook.messaging.rtc.incall.activity.InCallActivity;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.callcontext.gen.CallContext;
import com.facebook.rsys.state.gen.State;
import com.facebook.secure.strictmodedi.StrictModeDI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import p000X.A14;
import p000X.AbstractC08940Hq;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165597oP;
import p000X.AbstractC185198nO;
import p000X.AbstractC186988qx;
import p000X.AbstractC191338zW;
import p000X.AbstractC191478zr;
import p000X.AbstractC191518zv;
import p000X.AbstractC272018e;
import p000X.AbstractC29061Hl;
import p000X.AbstractC63092tJ;
import p000X.AbstractC76803hP;
import p000X.AbstractC78323kT;
import p000X.AbstractC79973nY;
import p000X.AnonymousClass000;
import p000X.AnonymousClass001;
import p000X.AnonymousClass016;
import p000X.AnonymousClass994;
import p000X.B6B;
import p000X.C09Z;
import p000X.C0A7;
import p000X.C0DX;
import p000X.C0K4;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C16320gt;
import p000X.C174138Be;
import p000X.C175208Ft;
import p000X.C175218Fu;
import p000X.C175228Fv;
import p000X.C175248Fx;
import p000X.C176878Pi;
import p000X.C184798mc;
import p000X.C185008n0;
import p000X.C186958qt;
import p000X.C18M;
import p000X.C18N;
import p000X.C191188zH;
import p000X.C193599Br;
import p000X.C193609Bs;
import p000X.C19p;
import p000X.C1C7;
import p000X.C1CO;
import p000X.C1WL;
import p000X.C1ZZ;
import p000X.C201479hG;
import p000X.C24750yX;
import p000X.C25W;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C27791Ba;
import p000X.C28231Dh;
import p000X.C30041Ly;
import p000X.C37220Hkc;
import p000X.C40531pn;
import p000X.C40611px;
import p000X.C41161r5;
import p000X.C41753Jmy;
import p000X.C49W;
import p000X.C4GX;
import p000X.C4MB;
import p000X.C4MC;
import p000X.C4Z1;
import p000X.C62082rd;
import p000X.C78343kV;
import p000X.C78353kW;
import p000X.C80023nd;
import p000X.C80113nm;
import p000X.C8BY;
import p000X.C8G2;
import p000X.C8GB;
import p000X.C8GC;
import p000X.C8GH;
import p000X.C8GR;
import p000X.C8HU;
import p000X.C8JB;
import p000X.C8JC;
import p000X.C8JK;
import p000X.C8JL;
import p000X.C8JM;
import p000X.C8LI;
import p000X.C8PQ;
import p000X.C8QN;
import p000X.C8QV;
import p000X.C8oM;
import p000X.C92164Sp;
import p000X.C9UX;
import p000X.EnumC39896Iwf;
import p000X.InterfaceC21888Ac7;
import p000X.InterfaceC21960AdJ;
import p000X.InterfaceC22020AeI;
import p000X.InterfaceC22095Afd;
import p000X.InterfaceC22204Ahd;
import p000X.InterfaceC22214Ahr;
import p000X.InterfaceC22286Aj6;
import p000X.InterfaceC22288Aj8;
import p000X.InterfaceC30093E8f;
import p000X.InterfaceC44420KwO;
import p000X.InterfaceC44421KwP;
import p000X.InterfaceC466923q;
import p000X.InterfaceC75383cx;
import p000X.InterfaceC75773db;
import p000X.InterfaceC76673fl;
import p000X.InterfaceC83873v4;
import p000X.InterfaceC90164Io;
import p000X.RunnableC50070OBi;
import redex.C$StoreFenceHelper;

/* loaded from: classes3.dex */
public final class InCallActivity extends FbFragmentActivity implements InterfaceC22020AeI, InterfaceC83873v4, InterfaceC75773db, InterfaceC22095Afd, InterfaceC21960AdJ, InterfaceC30093E8f, C4Z1, InterfaceC466923q, C1ZZ, InterfaceC75383cx, InterfaceC21888Ac7 {
    public C09Z A00;
    public FbUserSession A01;
    public C41161r5 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C92164Sp A05;
    public C175218Fu A06;
    public B6B A07;
    public C175228Fv A08;
    public Function0 A09;
    public LayoutInflater A0A;
    public C0M4 A0B;
    public C0M4 A0C;
    public C0M4 A0D;
    public C0M4 A0E;
    public C0M4 A0F;
    public C0M4 A0G;
    public C0M4 A0H;
    public C0M4 A0I;
    public C0M4 A0J;
    public C0M4 A0K;
    public C0M4 A0L;
    public C0M4 A0M;
    public C0M4 A0N;
    public C175248Fx A0O;
    public boolean A0P;
    public final C273418w A0T;
    public final C0K4 A0V;
    public final C0K4 A0W;
    public final Function1 A0Y;
    public final C175208Ft A0Z;
    public final C273418w A0Q = C273518x.A00(68083);
    public final C273418w A0U = C273518x.A00(67820);
    public final C273418w A0S = C273518x.A00(66919);
    public final C273418w A0R = C273518x.A00(16567);
    public final C0K4 A0X = AnonymousClass016.A01(new C4MB(this, 18));

    public InCallActivity() {
        Integer num = C0RG.A0C;
        this.A0W = AnonymousClass016.A00(num, new C4MB(this, 17));
        this.A0V = AnonymousClass016.A00(num, new C4MB(this, 16));
        this.A0Z = new C175208Ft(this);
        this.A0Y = new C4MC(this, 4);
        this.A0T = C273518x.A00(131091);
    }

    private final void A1A() {
        State stateA00;
        Function0 function0 = this.A09;
        if (function0 != null) {
            function0.invoke();
        }
        String stringExtra = getIntent().getStringExtra("LOCAL_CALL_ID");
        if (stringExtra == null) {
            A1C(getIntent(), "restart_store_subscription");
            return;
        }
        C80113nm c80113nmA01 = AbstractC79973nY.A01(null, stringExtra, false);
        AbstractC186988qx abstractC186988qx = ((C80023nd) c80113nmA01.getState()).A00;
        if (abstractC186988qx == null || (stateA00 = C8QV.A00(abstractC186988qx)) == null || stateA00.callState == 0) {
            this.A09 = c80113nmA01.A01(new C4MC(this, 3), true);
        }
    }

    private final void A1B(Intent intent) {
        if (this.A06 == null) {
            throw AnonymousClass001.A0O();
        }
        if (this.A01 == null) {
            BMU();
        }
        Bundle extras = intent.getExtras();
        if (extras == null) {
            extras = C18N.A0G();
            intent.putExtras(extras);
        }
        boolean z = extras.getBoolean("END_CALL");
        boolean z2 = extras.getBoolean("AUTO_ACCEPT");
        boolean z3 = extras.getBoolean("ACCEPT_WITHOUT_VIDEO");
        boolean z4 = extras.getBoolean("ACCEPT_WITHOUT_UI");
        String string = extras.getString("LOCAL_CALL_ID");
        String string2 = extras.getString("INTENT_SOURCE");
        boolean z5 = extras.getBoolean("STOP_SCREEN_SHARING");
        if (string == null && C18N.A1X(C1CO.A08(), 36318952124594932L)) {
            throw AnonymousClass001.A0P("localCallId == null when creating instance of RootCallFragment");
        }
        C8G2 c8g2 = new C8G2();
        Bundle bundle = new Bundle();
        bundle.putBoolean("autoEndCall", z);
        bundle.putBoolean("autoAcceptCall", z2);
        bundle.putBoolean("acceptWithoutVideo", z3);
        bundle.putBoolean("acceptWithoutUi", z4);
        bundle.putBoolean("stopScreenSharing", z5);
        bundle.putString("localCallId", string);
        bundle.putString("answerSource", string2);
        c8g2.setArguments(bundle);
        this.A07 = c8g2;
        C78343kV.A03.A05("InCallActivity", AbstractC10760Rg.A0Z("Creating new call screen with local call ID: ", intent.getStringExtra("LOCAL_CALL_ID")), new Object[0]);
        if (!BH4().A1S() && !BH4().A0B) {
            C0A7 c0a7 = new C0A7(BH4());
            c0a7.A0S(c8g2, "voip_webrtc_incall_fragment", R.id.content);
            c0a7.A06();
        }
        A1A();
        C0K4 c0k4 = this.A0V;
        C8PQ c8pq = (C8PQ) c0k4.getValue();
        C175208Ft c175208Ft = this.A0Z;
        C24750yX.A0G(c175208Ft, 0);
        c8pq.A01.remove(c175208Ft);
        ((C8PQ) c0k4.getValue()).A01(c175208Ft);
    }

    public static final void A1C(Intent intent, String str) {
        State stateA00;
        C80113nm c80113nmA00 = AbstractC79973nY.A00();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(str);
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        if (c80113nmA00 != null) {
            arrayListA0t.add("has_active_call");
            AbstractC186988qx abstractC186988qx = ((C80023nd) c80113nmA00.getState()).A00;
            linkedHashMapA10.put(C18M.A00(337), String.valueOf((abstractC186988qx == null || (stateA00 = C8QV.A00(abstractC186988qx)) == null) ? -1 : stateA00.callState));
            linkedHashMapA10.put("local_call_id", c80113nmA00.A04);
        }
        Bundle extras = intent.getExtras();
        if (extras == null) {
            extras = C18N.A0G();
            intent.putExtras(extras);
        }
        Iterator<String> it = extras.keySet().iterator();
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            String strA0Z = AbstractC10760Rg.A0Z("IntentKey:  ", strA0h);
            Object obj = extras.get(strA0h);
            if (obj == null) {
                obj = StrictModeDI.empty;
            }
            linkedHashMapA10.put(strA0Z, String.valueOf(obj));
        }
        AbstractC78323kT.A01(AbstractC165597oP.A00(587), c80113nmA00 != null ? c80113nmA00.A04 : null, null, arrayListA0t, linkedHashMapA10, true);
    }

    public static final boolean A1D(Intent intent, InCallActivity inCallActivity, B6B b6b, String str) {
        if (C24750yX.areEqual(str, ((C8G2) b6b).A11.getValue())) {
            return false;
        }
        C78343kV.A03.A05("InCallActivity", "Local call ID changed. Recreating CallScreen.", new Object[0]);
        Bundle bundleA0G = b6b.mArguments;
        if (bundleA0G == null) {
            bundleA0G = C18N.A0G();
            b6b.setArguments(bundleA0G);
        }
        bundleA0G.putBoolean("replaced_due_to_local_call_id_change", true);
        inCallActivity.AO3();
        inCallActivity.A1B(intent);
        C0M4 c0m4 = inCallActivity.A0D;
        if (c0m4 == null) {
            throw AnonymousClass001.A0O();
        }
        ((C186958qt) c0m4.get()).A0A();
        return true;
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A2n() {
        super.A2n();
        C78353kW c78353kW = C78343kV.A03;
        c78353kW.A05("InCallActivity", "Call activity destroy", new Object[0]);
        if (!this.A0P) {
            c78353kW.A05("InCallActivity", "onDestroy skipped because onActivityCreate not called", new Object[0]);
            return;
        }
        C8PQ c8pq = (C8PQ) this.A0V.getValue();
        C175208Ft c175208Ft = this.A0Z;
        C24750yX.A0G(c175208Ft, 0);
        c8pq.A01.remove(c175208Ft);
        C0M4 c0m4 = this.A0G;
        if (c0m4 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        Object obj = c0m4.get();
        C24750yX.A0C(obj);
        Co8((C4GX) obj);
        C0M4 c0m42 = this.A0F;
        if (c0m42 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        Object obj2 = c0m42.get();
        C24750yX.A0C(obj2);
        Co8((C4GX) obj2);
        C0M4 c0m43 = this.A0N;
        if (c0m43 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (((C174138Be) c0m43.get()).A01()) {
            C175248Fx c175248Fx = this.A0O;
            if (c175248Fx == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            Co8(c175248Fx);
        }
        C0M4 c0m44 = this.A0H;
        if (c0m44 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        ((C176878Pi) c0m44.get()).A00(this);
        C8GC c8gc = (C8GC) C28231Dh.A01(this, 66487);
        BMU();
        Iterator it = c8gc.A00.iterator();
        if (it.hasNext()) {
            it.next();
            throw AnonymousClass001.A0R("tearDownLogging");
        }
        ((InterfaceC22288Aj8) AbstractC29061Hl.A06(BMU(), 65971)).ARU("CALL_UI_FINISHED");
        C41161r5 c41161r5 = this.A02;
        if (c41161r5 != null) {
            c41161r5.A06();
        }
        this.A02 = null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:278:0x0170, code lost:
    
        if (((com.facebook.rsys.state.gen.State) r0).callState == 2) goto L264;
     */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0123 A[PHI: r4
      0x0123: PHI (r4v1 java.lang.String) = (r4v0 java.lang.String), (r4v5 java.lang.String) binds: [B:243:0x00c0, B:252:0x010f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:266:0x013c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0173  */
    @Override // com.facebook.base.activity.FbFragmentActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A30(Intent intent) {
        String str;
        C0M4 c0m4;
        Integer num;
        C24750yX.A0G(intent, 0);
        C0M4 c0m42 = this.A0D;
        if (c0m42 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C186958qt c186958qt = (C186958qt) c0m42.get();
        C8oM.A01(C186958qt.A01(c186958qt)).BKZ(((C40531pn) ((C49W) c186958qt.A03.get())).A0A).Bir("InCallActivity_newIntent");
        super.A30(intent);
        B6B b6b = this.A07;
        if (b6b == null) {
            C78343kV.A03.A06("InCallActivity", "Expecting the incall fragment to be valid", new Object[0]);
            C0M4 c0m43 = this.A0D;
            if (c0m43 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            AbstractC76803hP.A0V(c0m43, "Expecting the incall fragment to be valid");
            return;
        }
        ((C8GB) this.A0W.getValue()).A01(intent, false);
        List listA0B = BH4().A0U.A0B();
        C24750yX.A0C(listA0B);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listA0B) {
            if (!(obj instanceof B6B) && !(obj instanceof C193609Bs)) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            C0A7 c0a7 = new C0A7(BH4());
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                c0a7.A0L((Fragment) it.next());
            }
            c0a7.A06();
        }
        Bundle extras = intent.getExtras();
        if (extras == null) {
            extras = C18N.A0G();
            intent.putExtras(extras);
        }
        String string = extras.getString("LOCAL_CALL_ID");
        if (string == null) {
            C78353kW c78353kW = C78343kV.A03;
            c78353kW.A06("InCallActivity", "Intent bundle extras:", new Object[0]);
            Iterator<String> it2 = extras.keySet().iterator();
            while (it2.hasNext()) {
                String strA0h = AnonymousClass001.A0h(it2);
                StringBuilder sbA0n = AnonymousClass001.A0n(strA0h);
                sbA0n.append(" : ");
                c78353kW.A06("InCallActivity", AnonymousClass001.A0b(extras.get(strA0h), sbA0n), new Object[0]);
            }
            A1C(intent, "onActivityNewIntent");
            C80113nm c80113nmA00 = AbstractC79973nY.A00();
            string = c80113nmA00 != null ? c80113nmA00.A04 : null;
            c78353kW.A06("InCallActivity", AbstractC10760Rg.A0Z("active localCallId == ", string), new Object[0]);
            extras.putString("LOCAL_CALL_ID", string);
            if (string == null) {
                str = "Finishing activity on new intent because localCallId is null";
                c78353kW.A08("InCallActivity", "Finishing activity on new intent because localCallId is null", new Object[0]);
                c0m4 = this.A0D;
                if (c0m4 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
            } else {
                final C8G2 c8g2 = (C8G2) b6b;
                if (c8g2.getContext() != null) {
                    Fragment fragment = c8g2.A07;
                    if (!(fragment instanceof AnonymousClass994) && !(fragment instanceof C193599Br)) {
                    }
                    if (A1D(intent, this, b6b, string)) {
                        String action = intent.getAction();
                        if (action == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        if (!"com.facebook.rtc.fbwebrtc.intent.action.HOSTED_FRAGMENT_SHOW_UI".equals(action) || !extras.getBoolean("SHOW_VIDEO_REQUEST", false)) {
                            Context context = c8g2.getContext();
                            if (context != null) {
                                Bundle bundle = c8g2.mArguments;
                                if (bundle == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                bundle.putBoolean("autoEndCall", extras.getBoolean("END_CALL", false));
                                bundle.putBoolean("autoAcceptCall", extras.getBoolean("AUTO_ACCEPT", false));
                                bundle.putBoolean("acceptWithoutVideo", extras.getBoolean("ACCEPT_WITHOUT_VIDEO", false));
                                bundle.putBoolean("acceptWithoutUi", extras.getBoolean("ACCEPT_WITHOUT_UI", false));
                                String string2 = extras.getString("LOCAL_CALL_ID");
                                if (string2 != null) {
                                    bundle.putString("localCallId", string2);
                                } else if (C18N.A1X((InterfaceC90164Io) C273418w.A0D(c8g2.A0r), 36318952124594932L)) {
                                    throw AnonymousClass001.A0P("RootCallFragment started without local_call_id in args.");
                                }
                                bundle.putString("answerSource", extras.getString("INTENT_SOURCE"));
                                bundle.putBoolean("stopScreenSharing", extras.getBoolean("STOP_SCREEN_SHARING", false));
                                if (c8g2.A01 != null) {
                                    C8G2.A02(c8g2);
                                }
                                C8GH c8gh = c8g2.A0E;
                                if (c8gh != null) {
                                    c8gh.A0d(context);
                                    if (extras.getBoolean("SHOW_EXPRESSION_UI")) {
                                        C8GH c8gh2 = c8g2.A0E;
                                        if (c8gh2 != null) {
                                            ((C8JB) C273418w.A0D(c8gh2.A0L)).A0I(C8JC.A06);
                                        }
                                    }
                                    String string3 = extras.getString(AbstractC165597oP.A00(276));
                                    final String string4 = extras.getString(AbstractC165597oP.A00(309));
                                    String string5 = extras.getString(AbstractC165597oP.A00(310));
                                    String string6 = extras.getString("EFFECT_ENTRY_POINT");
                                    if (string3 != null && string5 != null) {
                                        FbUserSession fbUserSession = c8g2.A08;
                                        String str2 = "fbUserSession";
                                        Integer num2 = null;
                                        if (fbUserSession != null) {
                                            final C8HU c8hu = (C8HU) C1C7.A02(null, fbUserSession, 66018);
                                            EffectItem effectItemA04 = c8hu.A04(string3);
                                            if (string5.equals("CAMERA")) {
                                                num = C0RG.A00;
                                            } else if (string5.equals("VIDEO_TOGGLE")) {
                                                num = C0RG.A01;
                                            } else if (string5.equals("EFFECT_ACTIVITY_INITIATOR")) {
                                                num = C0RG.A0C;
                                            } else if (string5.equals("EFFECT_ACTIVITY_REMOTE")) {
                                                num = C0RG.A0N;
                                            } else if (string5.equals("REAPPLY")) {
                                                num = C0RG.A0Y;
                                            } else if (string5.equals("COPLAY_GAME")) {
                                                num = C0RG.A0j;
                                            } else if (string5.equals(AbstractC165597oP.A00(71))) {
                                                num = C0RG.A0u;
                                            } else if (string5.equals("END_CALL")) {
                                                num = C0RG.A15;
                                            } else if (string5.equals("PEER_ACTION")) {
                                                num = C0RG.A1G;
                                            } else if (string5.equals("ECONOMY_MODE")) {
                                                num = C0RG.A1O;
                                            } else if (string5.equals("NON_LAYERING")) {
                                                num = C0RG.A02;
                                            } else if (string5.equals("VIDEOMAIL_FINISH")) {
                                                num = C0RG.A03;
                                            } else if (string5.equals("ASSISTANT")) {
                                                num = C0RG.A04;
                                            } else if (string5.equals("AUTO_REMOVE")) {
                                                num = C0RG.A05;
                                            } else if (string5.equals("PERSISTED")) {
                                                num = C0RG.A06;
                                            } else if (string5.equals(AbstractC165597oP.A00(388))) {
                                                num = C0RG.A07;
                                            } else if (string5.equals("START_AVATAR_MODE")) {
                                                num = C0RG.A08;
                                            } else {
                                                if (!string5.equals("END_AVATAR_MODE")) {
                                                    throw AnonymousClass001.A0L(string5);
                                                }
                                                num = C0RG.A09;
                                            }
                                            if (string6 != null) {
                                                if (string6.equals("EFFECT_TRAY")) {
                                                    num2 = C0RG.A00;
                                                } else if (string6.equals("EFFECT_LINK")) {
                                                    num2 = C0RG.A01;
                                                } else {
                                                    if (!string6.equals("EFFECT_FYP")) {
                                                        throw AnonymousClass001.A0L(string6);
                                                    }
                                                    num2 = C0RG.A0C;
                                                }
                                            }
                                            if (effectItemA04 != null) {
                                                C8GH c8gh3 = c8g2.A0E;
                                                if (c8gh3 == null) {
                                                    str2 = "presenter";
                                                } else {
                                                    c8gh3.A0f(effectItemA04, num, num2, string4);
                                                }
                                            } else {
                                                A14 a14 = (A14) AbstractC272018e.A07(c8g2.requireContext(), 69423);
                                                FbUserSession fbUserSession2 = c8g2.A08;
                                                if (fbUserSession2 != null) {
                                                    final Integer num3 = num;
                                                    final Integer num4 = num2;
                                                    A14.A00(fbUserSession2, new InterfaceC44421KwP() { // from class: X.4WL
                                                        @Override // p000X.InterfaceC44421KwP
                                                        public void CCN(String str3, Throwable th) {
                                                        }

                                                        @Override // p000X.InterfaceC44421KwP
                                                        public void CCq(EffectItem effectItem) {
                                                            C24750yX.A0G(effectItem, 0);
                                                            C8HU c8hu2 = c8hu;
                                                            String str3 = string4;
                                                            c8hu2.A0B(effectItem, !(str3 == null || str3.length() == 0));
                                                            C8GH c8gh4 = c8g2.A0E;
                                                            if (c8gh4 == null) {
                                                                C24750yX.A0O("presenter");
                                                                throw C0RU.createAndThrow();
                                                            }
                                                            c8gh4.A0f(effectItem, num3, num4, str3);
                                                        }
                                                    }, a14, null, string3, string4, true);
                                                }
                                            }
                                        }
                                        C24750yX.A0O(str2);
                                        throw C0RU.createAndThrow();
                                    }
                                }
                                C24750yX.A0O("presenter");
                                throw C0RU.createAndThrow();
                            }
                            C78343kV.A03.A08(AbstractC165597oP.A00(379), "Context is null when resetWithNewParams, returning", new Object[0]);
                        }
                        C0M4 c0m44 = this.A0D;
                        if (c0m44 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        ((C186958qt) c0m44.get()).A0A();
                        return;
                    }
                    return;
                }
                C0M4 c0m45 = this.A0I;
                if (c0m45 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                if (((C40531pn) ((C49W) c0m45.get())).A00 == 0) {
                    C80113nm c80113nmA02 = AbstractC79973nY.A02(string);
                    AbstractC191518zv abstractC191518zvA00 = AbstractC185198nO.A00(c80113nmA02);
                    if ((abstractC191518zvA00 instanceof C185008n0) || (abstractC191518zvA00 instanceof C184798mc)) {
                        Object objA00 = ((C80023nd) c80113nmA02.getState()).A00(State.class);
                        if (objA00 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                    }
                    str = "Finishing activity on new intent because call is not active";
                    C78343kV.A03.A08("InCallActivity", "Finishing activity on new intent because call is not active", new Object[0]);
                    c0m4 = this.A0D;
                    if (c0m4 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                }
                if (A1D(intent, this, b6b, string)) {
                }
            }
        }
        AbstractC76803hP.A0V(c0m4, str);
        finish();
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x00b3  */
    @Override // com.facebook.base.activity.FbFragmentActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A31(Bundle bundle) {
        String str;
        C0M4 c0m4 = this.A0D;
        if (c0m4 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C186958qt c186958qt = (C186958qt) c0m4.get();
        C8oM.A01(C186958qt.A01(c186958qt)).BKZ(((C40531pn) ((C49W) c186958qt.A03.get())).A0A).Bir("InCallActivity_create");
        super.A31(bundle);
        C78353kW c78353kW = C78343kV.A03;
        c78353kW.A05("InCallActivity", "onActivityCreate", new Object[0]);
        C0M4 c0m42 = this.A0E;
        if (c0m42 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        c0m42.get();
        this.A0P = true;
        C0M4 c0m43 = this.A0I;
        if (c0m43 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (((C40531pn) ((C49W) c0m43.get())).A00 == 0) {
            c78353kW.A08("InCallActivity", "Finishing activity because call is not active", new Object[0]);
            finish();
            return;
        }
        setShowWhenLocked(true);
        setTurnScreenOn(true);
        Window window = getWindow();
        if (window == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        window.addFlags(4194432);
        if (getIntent().getStringExtra("LOCAL_CALL_ID") == null) {
            C80113nm c80113nmA00 = AbstractC79973nY.A00();
            if (c80113nmA00 == null || (str = c80113nmA00.A04) == null) {
                A1C(getIntent(), bundle == null ? "activity_cold_start" : "activity_recreate");
                finish();
                return;
            }
            getIntent().putExtra("LOCAL_CALL_ID", str);
        }
        if (bundle != null) {
            Fragment fragmentA0a = BH4().A0a("voip_webrtc_incall_fragment");
            B6B b6b = fragmentA0a instanceof B6B ? (B6B) fragmentA0a : null;
            this.A07 = b6b;
            if (b6b == null) {
                c78353kW.A05("InCallActivity", "Recreated Activity without CallScreen attached", new Object[0]);
                if (C18N.A1X((InterfaceC90164Io) C273418w.A0D(this.A0T), 36321559169746618L)) {
                    A1B(getIntent());
                }
            }
        }
        ((C8GB) this.A0W.getValue()).A01(getIntent(), true);
        C0M4 c0m44 = this.A0H;
        if (c0m44 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C176878Pi c176878Pi = (C176878Pi) c0m44.get();
        C4Z1 c4z1 = c176878Pi.A00;
        if (c4z1 != this) {
            if (c4z1 != null) {
                c4z1.AO3();
            }
            c176878Pi.A00 = this;
        }
        C0M4 c0m45 = this.A0H;
        if (c0m45 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        Iterator it = ((C176878Pi) c0m45.get()).A01.iterator();
        while (it.hasNext()) {
            it.next();
        }
        Iterator it2 = ((C8GC) C28231Dh.A01(this, 66487)).A00.iterator();
        if (it2.hasNext()) {
            it2.next();
            throw AnonymousClass001.A0R("setupLogging");
        }
        View viewFindViewById = findViewById(R.id.content);
        if (viewFindViewById == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.A02 = C41161r5.A02((ViewGroup) viewFindViewById, BH4(), null);
        C0M4 c0m46 = this.A0D;
        if (c0m46 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C186958qt c186958qt2 = (C186958qt) c0m46.get();
        C8oM.A01(C186958qt.A01(c186958qt2)).BKZ(((C40531pn) ((C49W) c186958qt2.A03.get())).A0A).Bip("InCallActivity_create", null);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A34(Bundle bundle) {
        super.A34(bundle);
        FbUserSession fbUserSessionA03 = ((C19p) C272118f.A01(66011)).A03(this);
        this.A01 = fbUserSessionA03;
        this.A0E = C273318u.A00(66848);
        this.A0I = AbstractC29061Hl.A02(fbUserSessionA03, 65713);
        this.A0B = AbstractC29061Hl.A02(fbUserSessionA03, 66419);
        this.A0G = C273318u.A00(67255);
        this.A0F = C273318u.A00(67254);
        this.A06 = (C175218Fu) AbstractC272018e.A05(66428);
        this.A08 = (C175228Fv) AbstractC272018e.A05(68459);
        this.A0K = C273318u.A00(66460);
        this.A0J = C273318u.A01(this, 66426);
        AbstractC272018e.A05(68143);
        this.A0O = new C175248Fx(fbUserSessionA03, this);
        this.A04 = C27791Ba.A00(this, 66480);
        this.A03 = C273318u.A00(114839);
        this.A0M = AbstractC29061Hl.A02(fbUserSessionA03, 68187);
        this.A0D = AbstractC29061Hl.A02(fbUserSessionA03, 66841);
        this.A0L = AbstractC29061Hl.A02(fbUserSessionA03, 66479);
        this.A0H = AbstractC29061Hl.A02(fbUserSessionA03, 68446);
        this.A0N = AbstractC29061Hl.A02(fbUserSessionA03, 68443);
        this.A0C = AbstractC29061Hl.A02(fbUserSessionA03, 66080);
        C0M4 c0m4 = this.A0G;
        if (c0m4 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        Object obj = c0m4.get();
        C24750yX.A0C(obj);
        A5G((C4GX) obj);
        C0M4 c0m42 = this.A0F;
        if (c0m42 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        Object obj2 = c0m42.get();
        C24750yX.A0C(obj2);
        A5G((C4GX) obj2);
        C0M4 c0m43 = this.A0N;
        if (c0m43 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (((C174138Be) c0m43.get()).A01()) {
            C78343kV.A03.A05("InCallActivity", "Picture in Picture mode enabled; registering activity listener", new Object[0]);
            C175248Fx c175248Fx = this.A0O;
            if (c175248Fx == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            A5G(c175248Fx);
        }
    }

    @Override // p000X.C4Z1
    public void AO3() {
        B6B b6b = this.A07;
        if (b6b != null) {
            C0A7 c0a7 = new C0A7(BH4());
            c0a7.A0L(b6b);
            c0a7.A02(true, true);
            BH4().A0s();
            this.A07 = null;
            C0M4 c0m4 = this.A0H;
            if (c0m4 == null) {
                throw AnonymousClass001.A0O();
            }
            Iterator it = ((C176878Pi) c0m4.get()).A01.iterator();
            while (it.hasNext()) {
                it.next();
            }
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, p000X.InterfaceC882149b
    public boolean AOM() {
        return true;
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, p000X.InterfaceC882149b
    public boolean AON() {
        return true;
    }

    @Override // p000X.InterfaceC83873v4
    public Map AYu() {
        HashMap map = new HashMap();
        C0M4 c0m4 = this.A0I;
        if (c0m4 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        map.put("is_meetup", Boolean.valueOf(((C40531pn) ((C49W) c0m4.get())).A0Q));
        C0M4 c0m42 = this.A0I;
        if (c0m42 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        map.put("is_video", Boolean.valueOf(((C40531pn) ((C49W) c0m42.get())).A0V));
        C0M4 c0m43 = this.A0L;
        if (c0m43 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        int iA07 = ((C40611px) c0m43.get()).A07();
        boolean z = true;
        if (iA07 != 1 && iA07 != 2 && iA07 != 3) {
            z = false;
        }
        map.put("in_lobby", Boolean.valueOf(z));
        C0M4 c0m44 = this.A0M;
        if (c0m44 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        map.put("room_fsi", ((C8JM) c0m44.get()).A08.A02());
        C0M4 c0m45 = this.A0B;
        if (c0m45 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (((C8BY) c0m45.get()).A0N.second == null) {
            return map;
        }
        C0M4 c0m46 = this.A0B;
        if (c0m46 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        map.put("pip_last_hidden_timestamp", ((C8BY) c0m46.get()).A0N.second);
        return map;
    }

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        C0M4 c0m4 = this.A0J;
        if (c0m4 == null) {
            throw AnonymousClass001.A0O();
        }
        C8JK c8jk = (C8JK) c0m4.get();
        FbUserSession fbUserSessionBMU = this.A01;
        if (fbUserSessionBMU == null) {
            fbUserSessionBMU = BMU();
        }
        String strA00 = C8JK.A00(fbUserSessionBMU, c8jk);
        c8jk.A01 = strA00;
        return AbstractC10760Rg.A0Z("rtc_incall_fragment_host_activity:", strA00);
    }

    @Override // p000X.InterfaceC75773db
    public Integer AeP() {
        return C0RG.A00;
    }

    @Override // p000X.InterfaceC30093E8f
    public InterfaceC22204Ahd BHO() {
        B6B b6b = this.A07;
        if (b6b != null) {
            return b6b.BHO();
        }
        return null;
    }

    @Override // p000X.InterfaceC21960AdJ
    public FbUserSession BMU() {
        FbUserSession fbUserSession = this.A01;
        if (fbUserSession != null) {
            return fbUserSession;
        }
        throw AnonymousClass001.A0P("getUserSession called before InCallActivity onBeforeSuperOnCreate");
    }

    @Override // p000X.InterfaceC22020AeI
    public void Bsh() {
        if (isFinishing()) {
            return;
        }
        finish();
    }

    @Override // p000X.InterfaceC22095Afd
    public boolean D8i() {
        C0M4 c0m4 = this.A03;
        if (c0m4 == null) {
            throw AnonymousClass001.A0O();
        }
        C41753Jmy c41753Jmy = (C41753Jmy) c0m4.get();
        C41753Jmy.A00(c41753Jmy);
        return C18N.A1X(C1CO.A08(), 36318187620415023L) && C41753Jmy.A00(c41753Jmy).A0B;
    }

    @Override // p000X.InterfaceC22095Afd
    public void DA2(EnumC39896Iwf enumC39896Iwf, final Runnable runnable, final Runnable runnable2) {
        C24750yX.A0G(enumC39896Iwf, 0);
        C24750yX.A0H(runnable, 1, runnable2);
        C92164Sp c92164Sp = new C92164Sp();
        c92164Sp.A00 = enumC39896Iwf;
        c92164Sp.A01 = runnable;
        c92164Sp.A02 = runnable2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A05 = c92164Sp;
        C0M4 c0m4 = this.A03;
        if (c0m4 == null) {
            throw AnonymousClass001.A0O();
        }
        this.A00 = ((C41753Jmy) c0m4.get()).A01(this, new InterfaceC44420KwO() { // from class: X.4WK
            @Override // p000X.InterfaceC44420KwO
            public void Bxh(EnumC39760IuT enumC39760IuT) {
                Runnable runnable3;
                int iOrdinal = enumC39760IuT.ordinal();
                if (iOrdinal == 0) {
                    C0M4 c0m42 = this.A00.A03;
                    if (c0m42 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    C41753Jmy c41753Jmy = (C41753Jmy) c0m42.get();
                    C41753Jmy.A00(c41753Jmy).A00(EnumC40006IyV.CONSENTED);
                    runnable3 = runnable;
                } else {
                    if (iOrdinal != 1) {
                        if (iOrdinal != 2) {
                            throw new C0zg();
                        }
                        InCallActivity inCallActivity = this.A00;
                        inCallActivity.A00 = null;
                        inCallActivity.A05 = null;
                    }
                    C0M4 c0m43 = this.A00.A03;
                    if (c0m43 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    C41753Jmy c41753Jmy2 = (C41753Jmy) c0m43.get();
                    C41753Jmy.A00(c41753Jmy2).A00(EnumC40006IyV.WITHDRAWN);
                    runnable3 = runnable2;
                }
                runnable3.run();
                InCallActivity inCallActivity2 = this.A00;
                inCallActivity2.A00 = null;
                inCallActivity2.A05 = null;
            }

            @Override // p000X.InterfaceC44420KwO
            public void C4B() {
                C09Z c09z = this.A00.A00;
                if (c09z != null) {
                    c09z.A0z();
                }
            }
        }, enumC39896Iwf, true);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity
    public void finish() {
        AbstractC08940Hq.A01(this);
        super.finish();
        C78353kW c78353kW = C78343kV.A03;
        c78353kW.A05("InCallActivity", "Call activity finish", new Object[0]);
        if (!this.A0P) {
            c78353kW.A05("InCallActivity", "finish skipped because onActivityCreate not called", new Object[0]);
            return;
        }
        overridePendingTransition(0, 0);
        C0M4 c0m4 = this.A0H;
        if (c0m4 == null) {
            throw AnonymousClass001.A0O();
        }
        ((C176878Pi) c0m4.get()).A00(this);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        LayoutInflater layoutInflater;
        C24750yX.A0G(str, 0);
        if (!((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A0T.A00.get())).Ac4(36323895632286550L) || !AnonymousClass000.A00(246).equals(str)) {
            return super.getSystemService(str);
        }
        LayoutInflater layoutInflater2 = this.A0A;
        if (layoutInflater2 != null) {
            return layoutInflater2;
        }
        Object systemService = super.getSystemService(str);
        if (!(systemService instanceof LayoutInflater) || (layoutInflater = (LayoutInflater) systemService) == null) {
            return null;
        }
        C37220Hkc c37220Hkc = new C37220Hkc(this, layoutInflater);
        this.A0A = c37220Hkc;
        return c37220Hkc;
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC191478zr abstractC191478zr;
        ThreadKey threadKey;
        Activity activityA1Q;
        Resources resources;
        Configuration configuration;
        CallContext callContext;
        String str;
        AbstractC08940Hq.A00(this);
        if (C8GB.A00((C8GB) this.A0W.getValue())) {
            return;
        }
        C41161r5 c41161r5 = this.A02;
        if (c41161r5 == null || !c41161r5.A07()) {
            B6B b6b = this.A07;
            if (b6b != null) {
                C8G2 c8g2 = (C8G2) b6b;
                if (c8g2.getContext() != null) {
                    C8GH c8gh = c8g2.A0E;
                    if (c8gh == null) {
                        C24750yX.A0O("presenter");
                        throw C0RU.createAndThrow();
                    }
                    C8GR c8grA00 = C8GH.A00(c8gh);
                    if (c8grA00.A03 == 4 || c8grA00.A05 == 4) {
                        C8GR c8grA002 = C8GH.A00(c8gh);
                        InterfaceC22286Aj6 interfaceC22286Aj6 = c8grA002.A08;
                        if (interfaceC22286Aj6 != null && interfaceC22286Aj6.D7q(c8grA002.A0G)) {
                            Iterator it = c8grA002.A0d.iterator();
                            while (it.hasNext()) {
                                ((InterfaceC22214Ahr) it.next()).CSX();
                            }
                            return;
                        } else if (c8grA002.A05 == 4) {
                            c8grA002.Crs("back");
                            return;
                        } else {
                            if (c8grA002.A03 == 4) {
                                Iterator it2 = c8grA002.A0d.iterator();
                                while (it2.hasNext()) {
                                    it2.next();
                                }
                                return;
                            }
                            return;
                        }
                    }
                    C0M4 c0m4 = c8gh.A0L.A00;
                    C8JC c8jc = ((C8JB) c0m4.get()).A02;
                    C8JC c8jc2 = C8JC.A08;
                    if (c8jc != c8jc2) {
                        ((C8JB) c0m4.get()).A0N("ANDROID_BACK");
                        ((C8JB) c0m4.get()).A0I(c8jc2);
                        return;
                    }
                    if (((C40531pn) C8GH.A02(c8gh)).A0Q) {
                        ((C201479hG) C273418w.A0D(c8gh.A0T)).A00();
                        return;
                    }
                    if (((C8LI) C273418w.A0D(c8gh.A0c)).A04()) {
                        C8GH.A02(c8gh);
                        C80113nm c80113nm = ((AbstractC191338zW) c8gh).A00;
                        CallModel callModel = (CallModel) ((C80023nd) c80113nm.getState()).A00(CallModel.class);
                        if ((callModel == null || (callContext = callModel.callContext) == null || (str = callContext.selfActorId) == null || str.length() == 0) && (!c8gh.A0V().isPresent() || (activityA1Q = ((C62082rd) c8gh.A0V().get()).A1Q()) == null || (resources = activityA1Q.getResources()) == null || (configuration = resources.getConfiguration()) == null || configuration.orientation != 2)) {
                            ((C201479hG) C273418w.A0D(c8gh.A0T)).A01(c8gh.A06, c80113nm, C9UX.A00);
                            return;
                        }
                    }
                }
            }
            C0M4 c0m42 = this.A0N;
            if (c0m42 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            if (((C174138Be) c0m42.get()).A01()) {
                C175248Fx c175248Fx = this.A0O;
                if (c175248Fx == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                boolean zA05 = C175248Fx.A05(this, c175248Fx);
                C80113nm c80113nmA00 = AbstractC79973nY.A00();
                if (c80113nmA00 != null && (abstractC191478zr = (AbstractC191478zr) ((C80023nd) c80113nmA00.getState()).A00(AbstractC191478zr.class)) != null && (threadKey = abstractC191478zr.A00) != null) {
                    C25W.A02(new CallScreenPictureInPictureEnter(threadKey, threadKey.A0z().hashCode(), zA05));
                }
                if (zA05) {
                    return;
                }
            }
            super.onBackPressed();
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onMultiWindowModeChanged(boolean z, Configuration configuration) {
        C24750yX.A0G(configuration, 1);
        super.onMultiWindowModeChanged(z, configuration);
        C191188zH.A03((C191188zH) ((InterfaceC22288Aj8) AbstractC29061Hl.A06(BMU(), 65971)), "WINDOW_MODE", z ? "WINDOW_MODE_MULTI_WINDOW" : "WINDOW_MODE_FULLSCREEN", null);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        IllegalStateException illegalStateExceptionA0P;
        int i;
        int iA00 = C0DX.A00(936560202);
        super.onPause();
        C0M4 c0m4 = this.A04;
        if (c0m4 != null) {
            C8JL c8jl = (C8JL) c0m4.get();
            c8jl.A00 = null;
            c8jl.A02 = false;
            C0M4 c0m42 = this.A0J;
            if (c0m42 != null) {
                C8JK c8jk = (C8JK) c0m42.get();
                FbUserSession fbUserSessionBMU = this.A01;
                if (fbUserSessionBMU == null) {
                    fbUserSessionBMU = BMU();
                }
                c8jk.A02 = false;
                c8jk.A01 = null;
                InterfaceC76673fl interfaceC76673fl = c8jk.A03.A00.A00;
                ((C49W) C1C7.A03(interfaceC76673fl, fbUserSessionBMU, 65713)).CpX(c8jk.A06);
                ((C40611px) C1C7.A03(interfaceC76673fl, fbUserSessionBMU, 66479)).A0D(c8jk.A05);
                C0M4 c0m43 = this.A0C;
                if (c0m43 != null) {
                    c0m43.get();
                    C0DX.A07(-2140597604, iA00);
                    return;
                } else {
                    illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                    i = -950807502;
                }
            } else {
                illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                i = -432231406;
            }
        } else {
            illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
            i = -692516307;
        }
        C0DX.A07(i, iA00);
        throw illegalStateExceptionA0P;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onPictureInPictureModeChanged(boolean z) {
        super.onPictureInPictureModeChanged(z);
        if (z) {
            C09Z c09z = this.A00;
            if (c09z != null && c09z.isVisible()) {
                c09z.A0z();
            }
            C8GB.A00((C8GB) this.A0W.getValue());
            return;
        }
        C92164Sp c92164Sp = this.A05;
        if (c92164Sp != null) {
            DA2(c92164Sp.A00, c92164Sp.A01, c92164Sp.A02);
            this.A05 = null;
        }
        Window window = getWindow();
        if (window == null) {
            throw AnonymousClass001.A0O();
        }
        View decorView = window.getDecorView();
        C24750yX.A0C(decorView);
        decorView.postDelayed(new RunnableC50070OBi(decorView, this), 300L);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity
    public void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        C0M4 c0m4 = this.A0K;
        if (c0m4 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        c0m4.get();
        C0M4 c0m42 = this.A0J;
        if (c0m42 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C8JK c8jk = (C8JK) c0m42.get();
        FbUserSession fbUserSessionBMU = this.A01;
        if (fbUserSessionBMU == null) {
            fbUserSessionBMU = BMU();
        }
        if (c8jk.A00 != null) {
            throw AnonymousClass001.A0q("Cannot set more than one analytics activity");
        }
        c8jk.A00 = this;
        C8JK.A02(fbUserSessionBMU, c8jk);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        IllegalStateException illegalStateExceptionA0P;
        int i;
        C80023nd c80023nd;
        AbstractC186988qx abstractC186988qx;
        CallModel callModelA01;
        String str;
        int iA00 = C0DX.A00(-1419069840);
        super.onResume();
        C0M4 c0m4 = this.A0D;
        if (c0m4 != null) {
            C186958qt c186958qt = (C186958qt) c0m4.get();
            C80113nm c80113nmA00 = AbstractC79973nY.A00();
            if (c80113nmA00 != null && (c80023nd = (C80023nd) c80113nmA00.getState()) != null && (abstractC186988qx = c80023nd.A00) != null && (callModelA01 = C8QN.A01(abstractC186988qx)) != null && (str = callModelA01.sharedCallId) != null) {
                int iHashCode = str.hashCode();
                if (C186958qt.A09(c186958qt, Integer.valueOf(iHashCode), 16252930)) {
                    C186958qt.A00(c186958qt).markerPoint(16252930, iHashCode, "call_activity_on_resume");
                }
            }
            C0M4 c0m42 = this.A0J;
            if (c0m42 != null) {
                C8JK c8jk = (C8JK) c0m42.get();
                FbUserSession fbUserSessionBMU = this.A01;
                if (fbUserSessionBMU == null) {
                    fbUserSessionBMU = BMU();
                }
                c8jk.A02 = true;
                C8JK.A02(fbUserSessionBMU, c8jk);
                setShowWhenLocked(true);
                C0M4 c0m43 = this.A04;
                if (c0m43 != null) {
                    C8JL c8jl = (C8JL) c0m43.get();
                    c8jl.A00 = this;
                    c8jl.A02 = true;
                    C0M4 c0m44 = this.A0C;
                    if (c0m44 != null) {
                        c0m44.get();
                        C78343kV.A03.A05("InCallActivity", "onResume", new Object[0]);
                        synchronized (this.A0S.A00.get()) {
                        }
                        ((AbstractC63092tJ) this.A0Q.A00.get()).A0G("join_rtc_call");
                        C1WL c1wl = (C1WL) this.A0U.A00.get();
                        if (this.A01 == null) {
                            BMU();
                        }
                        c1wl.A01("InCallActivity");
                        C0DX.A07(-816296934, iA00);
                        return;
                    }
                    illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                    i = 588693236;
                } else {
                    illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                    i = 362496027;
                }
            } else {
                illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                i = -17896239;
            }
        } else {
            illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
            i = -1124816831;
        }
        C0DX.A07(i, iA00);
        throw illegalStateExceptionA0P;
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        Context applicationContext = getApplicationContext();
        C24750yX.A0C(applicationContext);
        C16320gt.A01(applicationContext);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        int iA00 = C0DX.A00(-65419504);
        Object obj = new Object();
        C0M4 c0m4 = this.A0R.A00;
        ((C30041Ly) c0m4.get()).A03(obj);
        super.onStart();
        ((C30041Ly) c0m4.get()).A02(obj);
        A1A();
        ((C8PQ) this.A0V.getValue()).A01(this.A0Z);
        C0DX.A07(-1411024018, iA00);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        int iA00 = C0DX.A00(1589211518);
        C8PQ c8pq = (C8PQ) this.A0V.getValue();
        C175208Ft c175208Ft = this.A0Z;
        C24750yX.A0G(c175208Ft, 0);
        c8pq.A01.remove(c175208Ft);
        super.onStop();
        Function0 function0 = this.A09;
        if (function0 != null) {
            function0.invoke();
        }
        this.A09 = null;
        C8GB.A00((C8GB) this.A0W.getValue());
        C0DX.A07(-1924248469, iA00);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onUserLeaveHint() {
        AbstractC08940Hq.A03(this);
        super.onUserLeaveHint();
        B6B b6b = this.A07;
        if (b6b != null) {
            C8G2 c8g2 = (C8G2) b6b;
            if (c8g2.getContext() != null) {
                Fragment fragment = c8g2.A07;
                if ((fragment instanceof AnonymousClass994) || (fragment instanceof C193599Br)) {
                    finish();
                }
            }
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
    }
}
