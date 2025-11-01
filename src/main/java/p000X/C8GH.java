package p000X;

import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.model.art.BaseItem;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebook.orca.R;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.state.gen.State;
import com.google.common.base.Optional;
import com.google.common.collect.ImmutableMap;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* renamed from: X.8GH */
/* loaded from: classes5.dex */
public final class C8GH extends AbstractC191338zW {
    public long A00;
    public String A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public final Context A05;
    public final FbUserSession A06;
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
    public final C273418w A0U;
    public final C273418w A0V;
    public final C273418w A0W;
    public final C273418w A0X;
    public final C273418w A0Y;
    public final C273418w A0Z;
    public final C273418w A0a;
    public final C273418w A0b;
    public final C273418w A0c;
    public final C273418w A0d;
    public final C273418w A0e;
    public final C273418w A0f;
    public final InterfaceC22214Ahr A0g;
    public final AbstractC201249gl A0h;
    public final C8GK A0i;
    public final C8GM A0j;
    public final C8GL A0k;
    public final C8GJ A0l;
    public final C8GO A0m;
    public final AbstractC191298zS A0n;
    public final C4I1 A0o;
    public final C191368zZ A0p;
    public final C0K4 A0q;
    public final C0K4 A0r;
    public final C273418w A0s;
    public final C273418w A0t;
    public final ScheduledExecutorService A0u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:15:0x01e6  */
    /* JADX WARN: Type inference failed for: r0v99, types: [X.8GO] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C8GH(Context context, FbUserSession fbUserSession, String str) {
        boolean z;
        super(str);
        C24750yX.A0G(str, 1);
        this.A05 = context;
        this.A06 = fbUserSession;
        this.A0N = C273518x.A00(65663);
        this.A0H = C273518x.A00(66450);
        this.A09 = C273318u.A01(context, 68444);
        this.A0E = AbstractC29061Hl.A00(context, fbUserSession, 66419);
        this.A0J = C273318u.A01(context, 67059);
        this.A0K = C273318u.A01(context, 66431);
        this.A0V = AbstractC29061Hl.A00(context, fbUserSession, 66124);
        this.A0S = AbstractC29061Hl.A00(context, fbUserSession, 66477);
        this.A0O = AbstractC29061Hl.A00(context, fbUserSession, 65971);
        this.A0L = AbstractC29061Hl.A00(context, fbUserSession, 66075);
        this.A07 = AbstractC29061Hl.A00(context, fbUserSession, 66071);
        this.A0a = AbstractC29061Hl.A00(context, fbUserSession, 68218);
        this.A0s = AbstractC29061Hl.A00(context, fbUserSession, 68165);
        this.A0A = C273318u.A01(context, 69391);
        this.A0M = AbstractC29061Hl.A00(context, fbUserSession, 68135);
        this.A0I = AbstractC29061Hl.A00(context, fbUserSession, 67687);
        this.A0Z = C273318u.A01(context, 69159);
        this.A0R = C273518x.A00(131091);
        this.A0e = C273318u.A01(context, 68628);
        this.A0f = C273318u.A01(context, 68627);
        this.A0X = AbstractC29061Hl.A00(context, fbUserSession, 68146);
        this.A0C = C273318u.A00(67833);
        this.A0d = AbstractC29061Hl.A00(context, fbUserSession, 68187);
        this.A0W = C273318u.A00(67280);
        this.A0Y = C273318u.A01(context, 66519);
        this.A0Q = C273518x.A00(98454);
        this.A08 = C273318u.A01(context, 67573);
        this.A0r = AnonymousClass016.A01(new C186548qD(this, 29));
        this.A0T = C273318u.A01(context, 69531);
        this.A0c = AbstractC29061Hl.A00(context, fbUserSession, 66443);
        this.A0t = AbstractC29061Hl.A00(context, fbUserSession, 65713);
        this.A0D = AbstractC29061Hl.A02(fbUserSession, 66039);
        this.A0B = AbstractC29061Hl.A00(context, fbUserSession, 66475);
        this.A0u = (ScheduledExecutorService) C272118f.A01(16426);
        this.A0q = AnonymousClass016.A01(new C186548qD(this, 28));
        this.A0U = AbstractC29061Hl.A00(context, fbUserSession, 66483);
        this.A0G = C273518x.A00(67468);
        this.A0F = C273518x.A00(67467);
        this.A0b = C273318u.A01(context, 66867);
        this.A0P = C273518x.A00(131912);
        this.A0n = new C191408zd(this, 11);
        this.A0l = new C8GJ(this);
        this.A0o = new C191368zZ(this, 4);
        this.A0g = new C1916791i(this, 13);
        this.A0h = new C1916491f(this, 3);
        this.A0i = new C8GK(this);
        this.A0k = new C8GL(this);
        this.A0j = new C8GM(this);
        this.A01 = "";
        if (((C8GN) this.A0M.A00.get()).A03()) {
            C273418w.A0G(this.A0C);
            C1BN.A0A();
            z = C18N.A1X(C1CO.A08(), 36313570531810664L);
        }
        this.A04 = z;
        this.A0p = new C191368zZ(this, 5);
        this.A0m = new InterfaceC21946Ad5() { // from class: X.8GO
            /* JADX WARN: Removed duplicated region for block: B:6:0x0009  */
            @Override // p000X.InterfaceC21946Ad5
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void CUF(boolean z2) {
                boolean z3;
                C8GH c8gh = this.A00;
                if (c8gh.A04) {
                    z3 = z2;
                }
                c8gh.A04 = z3;
            }
        };
    }

    public static final C8GR A00(C8GH c8gh) {
        return (C8GR) c8gh.A0s.A00.get();
    }

    public static final C175818Im A01(C8GH c8gh) {
        if (!Optional.fromNullable(((C8r3) c8gh).A01).isPresent()) {
            return new C175818Im();
        }
        InterfaceC22324Ajl interfaceC22324Ajl = (InterfaceC22324Ajl) Optional.fromNullable(((C8r3) c8gh).A01).get();
        C175818Im c175818Im = new C175818Im();
        c175818Im.A0A = new HashSet();
        C2N6.A06(interfaceC22324Ajl);
        if (interfaceC22324Ajl instanceof C175828In) {
            C175828In c175828In = (C175828In) interfaceC22324Ajl;
            c175818Im.A00 = c175828In.A00;
            c175818Im.A04 = c175828In.A04;
            c175818Im.A01 = c175828In.A01;
            c175818Im.A08 = c175828In.A08;
            c175818Im.A02 = c175828In.A02;
            c175818Im.A03 = c175828In.A03;
            c175818Im.A06 = c175828In.A06;
            c175818Im.A0B = c175828In.A0B;
            c175818Im.A0C = c175828In.A0C;
            c175818Im.A0D = c175828In.A0D;
            c175818Im.A0E = c175828In.A0E;
            c175818Im.A0F = c175828In.A0F;
            c175818Im.A0G = c175828In.A0G;
            c175818Im.A09 = c175828In.A09;
            c175818Im.A0H = c175828In.A0H;
            c175818Im.A0I = c175828In.A0I;
            c175818Im.A07 = c175828In.A07;
            c175818Im.A0J = c175828In.A0J;
            c175818Im.A05 = c175828In.A05;
            c175818Im.A0A = new HashSet(c175828In.A0A);
        } else {
            C175828In c175828In2 = (C175828In) interfaceC22324Ajl;
            c175818Im.A00 = c175828In2.A00;
            c175818Im.A04 = c175828In2.A04;
            c175818Im.A01 = c175828In2.A01;
            c175818Im.A00(interfaceC22324Ajl.AdK());
            c175818Im.A02 = c175828In2.A02;
            c175818Im.A03 = c175828In2.A03;
            c175818Im.A06 = c175828In2.A06;
            c175818Im.A0B = c175828In2.A0B;
            c175818Im.A0C = c175828In2.A0C;
            c175818Im.A0D = c175828In2.A0D;
            c175818Im.A0E = c175828In2.A0E;
            c175818Im.A0F = c175828In2.A0F;
            c175818Im.A0G = c175828In2.A0G;
            String str = c175828In2.A09;
            c175818Im.A09 = str;
            C2N6.A07(str, "selfProfileURL");
            c175818Im.A0H = c175828In2.A0H;
            c175818Im.A0I = c175828In2.A0I;
            c175818Im.A07 = c175828In2.A07;
            c175818Im.A0J = c175828In2.A0J;
            Rect rectBOl = interfaceC22324Ajl.BOl();
            c175818Im.A05 = rectBOl;
            if (rectBOl == null) {
                C2N6.A07(rectBOl, "windowInsetsPadding");
                throw C0RU.createAndThrow();
            }
            if (!c175818Im.A0A.contains("windowInsetsPadding")) {
                HashSet hashSetA0y = C18N.A0y(c175818Im.A0A);
                c175818Im.A0A = hashSetA0y;
                hashSetA0y.add("windowInsetsPadding");
                return c175818Im;
            }
        }
        return c175818Im;
    }

    public static final C49W A02(C8GH c8gh) {
        return (C49W) c8gh.A0t.A00.get();
    }

    public static final void A03(Context context, C8GH c8gh) {
        c8gh.A02 = false;
        c8gh.A0n.A04(-1, ((C40531pn) A02(c8gh)).A00);
        c8gh.A0h.A00();
        C175818Im c175818ImA01 = A01(c8gh);
        A00(c8gh);
        c175818ImA01.A0F = context.getResources().getBoolean(R.bool._name_removed__res_0x7f050006);
        c175818ImA01.A00 = 0.0f;
        c8gh.A0a(new C175828In(c175818ImA01));
    }

    public static final void A04(EffectItem effectItem, C8GH c8gh, Integer num, Integer num2, String str) {
        C0M4 c0m4 = c8gh.A0L.A00;
        AbstractC165607oQ.A0l(c0m4).A0I(C8JC.A06);
        C8HY c8hy = (C8HY) C273418w.A0D(c8gh.A0I);
        C2N6.A07(num, "effectTrigger");
        c8hy.A01(((Fragment) C8r3.A0N(c8gh)).requireContext(), new A26(effectItem, num, num2, str, null));
        C8I3 c8i3 = (str == null || str.length() == 0) ? ((BaseItem) effectItem).A04 : C8I3.EFFECT;
        C8JB c8jbA0l = AbstractC165607oQ.A0l(c0m4);
        C24750yX.A0F(c8i3);
        c8jbA0l.A0J(c8i3);
    }

    public static final void A05(C8GH c8gh) {
        int i = ((C40531pn) A02(c8gh)).A0O ? 7 : 3;
        AbstractC191478zr abstractC191478zr = (AbstractC191478zr) ((C80023nd) ((AbstractC191338zW) c8gh).A00.AqB().invoke()).A00(AbstractC191478zr.class);
        ThreadKey threadKey = abstractC191478zr != null ? abstractC191478zr.A00 : null;
        C175818Im c175818ImA01 = A01(c8gh);
        c175818ImA01.A02 = i;
        c175818ImA01.A0H = ((Boolean) c8gh.A0Q.A00.get()).booleanValue();
        c175818ImA01.A07 = threadKey;
        c175818ImA01.A0I = i == 3;
        c8gh.A0a(new C175828In(c175818ImA01));
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:91:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A06(C8GH c8gh, boolean z) {
        DialogInterfaceC37358Hog dialogInterfaceC37358Hog;
        C8p4 c8p4;
        String str;
        C80113nm c80113nm;
        if (C8r3.A0S(c8gh)) {
            C4IH c4ih = (C4IH) C272118f.A01(67605);
            FbUserSession fbUserSession = c8gh.A06;
            if (((C5TT) C273418w.A0D(c4ih.A00)).A04("screen_capture_video_call")) {
                C272118f.A01(68360);
                if (C18N.A1X(C1CO.A05(fbUserSession), 72342431974368028L)) {
                    C8G2 c8g2 = (C8G2) C8r3.A0N(c8gh);
                    DialogInterfaceC37358Hog dialogInterfaceC37358Hog2 = c8g2.A05;
                    if (dialogInterfaceC37358Hog2 != null && dialogInterfaceC37358Hog2.isShowing() && (dialogInterfaceC37358Hog = c8g2.A05) != null) {
                        dialogInterfaceC37358Hog.dismiss();
                    }
                    Context context = c8g2.getContext();
                    if (context != null) {
                        C199959cp c199959cp = (C199959cp) AbstractC272018e.A07(context, 66867);
                        FbUserSession fbUserSession2 = c8g2.A08;
                        if (fbUserSession2 == null) {
                            C18N.A1A();
                            throw C0RU.createAndThrow();
                        }
                        ((C8p4) C273418w.A0D(c199959cp.A01)).A03(fbUserSession2, "system_screen_capture_blocked");
                        if (!c8g2.A0S) {
                            Handler handler = c8g2.A01;
                            if (handler == null) {
                                throw AnonymousClass001.A0O();
                            }
                            handler.post(new ASA(context, c8g2));
                        }
                    }
                }
            }
        }
        C199959cp c199959cp2 = (C199959cp) C273418w.A0D(c8gh.A0b);
        FbUserSession fbUserSession3 = c8gh.A06;
        if (!z) {
            if (C18N.A1X(AbstractC93734aB.A0o(fbUserSession3, 0), 72342431974105881L)) {
                c8p4 = (C8p4) C273418w.A0D(c199959cp2.A01);
                str = "system_screen_recording_saved";
            }
            c80113nm = ((AbstractC191338zW) c8gh).A00;
            if (AbstractC185248nT.A01(c80113nm)) {
                return;
            }
            c80113nm.A00.invoke(C185318na.A00);
            return;
        }
        C24750yX.A0G(fbUserSession3, 0);
        c8p4 = (C8p4) C273418w.A0D(c199959cp2.A01);
        str = "system_screenshot_taken";
        c8p4.A03(fbUserSession3, str);
        c80113nm = ((AbstractC191338zW) c8gh).A00;
        if (AbstractC185248nT.A01(c80113nm)) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0d(Context context) {
        boolean z;
        A03(context, this);
        if (((C8GN) C273418w.A0D(this.A0M)).A03()) {
            C273418w.A0G(this.A0C);
            C1BN.A0A();
            z = C18N.A1X(C1CO.A08(), 36313570531810664L);
        }
        this.A04 = z;
        C8N9 c8n9 = (C8N9) C273418w.A0D(this.A0D);
        Set set = c8n9.A02;
        for (Object obj : set) {
            C24750yX.A0G(obj, 0);
            set.remove(obj);
        }
        c8n9.A00(false, null, null);
    }

    public void A0e(Context context, boolean z, boolean z2) {
        C80113nm c80113nm = ((AbstractC191338zW) this).A00;
        State stateA0j = AbstractC165637oT.A0j(c80113nm);
        CallModel callModelA0i = AbstractC165637oT.A0i(c80113nm);
        if (!C8r3.A0S(this)) {
            AbstractC78323kT.A00(EnumC78313kS.A02, null, stateA0j != null ? stateA0j.localCallId : null, callModelA0i != null ? callModelA0i.sharedCallId : null, C18O.A0x("abort_reason", "view not present"));
            return;
        }
        if (callModelA0i != null) {
            C273418w.A0G(this.A0W);
            ((C40531pn) AbstractC29061Hl.A04(context, this.A06, 65715)).A0A = Long.valueOf(C98r.A00(callModelA0i, A02(this), C8oM.A00(this.A0Y)).BKY());
        }
        if (((C40531pn) A02(this)).A0Q) {
            C8JM.A09((C8JM) C273418w.A0D(this.A0d), "room_ringback_accepted", null, "notification");
            C78343kV.A03.A05("VideoChatLinksAnalyticsLogger", "Event: %s.", "room_ringback_accepted");
        }
        C0M4 c0m4 = this.A0O.A00;
        ((C191188zH) ((InterfaceC22288Aj8) c0m4.get())).BfQ("ACCEPT_CALL", ImmutableMap.m424of((Object) "tag_incomingCallSurface", (Object) "INCOMING_CALL_NOTIFICATION"));
        ((InterfaceC22288Aj8) c0m4.get()).BhU("call_accepted_from_notification");
        boolean z3 = (!((C40531pn) A02(this)).A0V || z || z2) ? false : true;
        FbUserSession fbUserSession = this.A06;
        C40531pn c40531pn = (C40531pn) AbstractC29061Hl.A04(context, fbUserSession, 65715);
        if (!z3) {
            c40531pn.A07(C0RG.A01);
        }
        ((C1929998q) C273418w.A0D(this.A09)).A01(((C62082rd) C8r3.A0N(this)).A1Q(), fbUserSession, z ? AnonymousClass993.A06 : AnonymousClass993.A0B, z3);
    }

    public void A0f(EffectItem effectItem, Integer num, Integer num2, String str) {
        C24750yX.A0G(num, 1);
        if (str == null) {
            A04(effectItem, this, num, num2, null);
        } else {
            this.A0u.schedule(new AVL((C201139gT) C273318u.A05(this.A05, 69106), effectItem, this, num, num2, str), 1000L, TimeUnit.MILLISECONDS);
        }
    }
}
