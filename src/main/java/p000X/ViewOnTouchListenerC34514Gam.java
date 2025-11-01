package p000X;

import android.os.Vibrator;
import android.view.MotionEvent;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.resources.p103ui.FbFrameLayout;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: X.Gam, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class ViewOnTouchListenerC34514Gam implements View.OnTouchListener {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C58462jc A01;
    public final /* synthetic */ C0M4 A02;
    public final /* synthetic */ C273418w A03;
    public final /* synthetic */ C273418w A04;
    public final /* synthetic */ C273418w A05;
    public final /* synthetic */ C273418w A06;
    public final /* synthetic */ C273418w A07;
    public final /* synthetic */ C273418w A08;
    public final /* synthetic */ C41681s6 A09;
    public final /* synthetic */ EH0 A0A;
    public final /* synthetic */ InterfaceC36408HRi A0B;
    public final /* synthetic */ C33194FlV A0C;
    public final /* synthetic */ EKN A0D;
    public final /* synthetic */ HashMap A0E;

    public ViewOnTouchListenerC34514Gam(FbUserSession fbUserSession, C58462jc c58462jc, C0M4 c0m4, C273418w c273418w, C273418w c273418w2, C273418w c273418w3, C273418w c273418w4, C273418w c273418w5, C273418w c273418w6, C41681s6 c41681s6, EH0 eh0, InterfaceC36408HRi interfaceC36408HRi, C33194FlV c33194FlV, EKN ekn, HashMap map) {
        this.A03 = c273418w;
        this.A0D = ekn;
        this.A00 = fbUserSession;
        this.A09 = c41681s6;
        this.A0B = interfaceC36408HRi;
        this.A01 = c58462jc;
        this.A02 = c0m4;
        this.A0E = map;
        this.A04 = c273418w2;
        this.A06 = c273418w3;
        this.A05 = c273418w4;
        this.A07 = c273418w5;
        this.A0C = c33194FlV;
        this.A0A = eh0;
        this.A08 = c273418w6;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        C30281EGj c30281EGj;
        C30281EGj c30281EGj2;
        View view2 = view;
        boolean zA0Q = C24750yX.A0Q(0, view2, motionEvent);
        FbFrameLayout fbFrameLayout = (FbFrameLayout) view2;
        do {
            Object parent = view2.getParent();
            if (!(parent instanceof View)) {
                break;
            }
            view2 = (View) parent;
        } while (view2 != null);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != zA0Q) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        return false;
                    }
                }
            }
            C32058EyI.A0A.set(((InterfaceC17960lN) C273418w.A0D(this.A03)).now());
            C32058EyI.A07.set(false);
            C32058EyI.A08.set(0);
            return false;
        }
        EKN ekn = this.A0D;
        C30300EHf c30300EHf = ekn.A01;
        if (c30300EHf != null && (c30281EGj2 = c30300EHf.A00) != null) {
            C30281EGj.A00(c30281EGj2).A02(EnumC30323EIe.A0e);
        }
        AtomicBoolean atomicBoolean = C32058EyI.A07;
        if (!atomicBoolean.get()) {
            atomicBoolean.set(true);
            C32058EyI.A0B.set(C273418w.A00(this.A03));
        }
        AtomicInteger atomicInteger = C32058EyI.A08;
        if (atomicInteger.get() < 1000) {
            C0M4 c0m4 = this.A03.A00;
            if (C18P.A0F(c0m4) - C32058EyI.A0B.get() >= atomicInteger.get() * 200) {
                atomicInteger.getAndIncrement();
                FbUserSession fbUserSession = this.A00;
                C41681s6 c41681s6 = this.A09;
                String str = ((EIG) this.A0B).A01.A0G;
                if (str == null) {
                    str = "";
                }
                String strA0m = this.A01.A0m();
                if (strA0m == null) {
                    strA0m = "";
                }
                String strA00 = ((GCA) this.A02.get()).A00();
                C34648Gd0 c34648Gd0 = (C34648Gd0) C273418w.A0D(this.A04);
                Object obj = this.A0E.get("TAP");
                if (obj == null) {
                    throw AnonymousClass001.A0O();
                }
                C58462jc c58462jc = (C58462jc) obj;
                InterfaceC17960lN interfaceC17960lN = (InterfaceC17960lN) c0m4.get();
                FZL fzl = (FZL) C273418w.A0D(this.A06);
                G2K g2k = (G2K) C273418w.A0D(this.A05);
                Object objA0D = C273418w.A0D(this.A07);
                G0V g0v = new G0V(this.A0A, this.A0C);
                Vibrator vibrator = (Vibrator) C273418w.A0D(this.A08);
                AbstractC22363AkO.A0u(3, strA0m, strA00, c34648Gd0, fbFrameLayout);
                AbstractC22360AkL.A1Q(c58462jc, interfaceC17960lN);
                AbstractC93764aE.A15(fzl, g2k, objA0D);
                C24750yX.A0G(vibrator, 14);
                long jNow = interfaceC17960lN.now();
                AtomicLong atomicLong = C32058EyI.A0A;
                if (jNow - atomicLong.get() >= 100) {
                    atomicLong.set(jNow);
                    C32058EyI.A09.getAndIncrement();
                    C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(g2k.A02), "stories_interactive_feedback");
                    if (c62112rgA0A.isSampled()) {
                        GCA gca = (GCA) AbstractC29061Hl.A06(C273418w.A05(g2k.A01), 101145);
                        try {
                            c62112rgA0A.A5q(EnumC30349EJg.A0B, "action");
                            c62112rgA0A.A7f("tray_session_id", gca.A01());
                            c62112rgA0A.A7f("viewer_session_id", gca.A00());
                            ECH.A1G(c62112rgA0A, Property.SYMBOL_Z_ORDER_SOURCE, "viewer", str);
                            c62112rgA0A.A6X("reaction_sticker_id", C18O.A0c(strA0m));
                            Locale locale = Locale.getDefault();
                            C24750yX.A0C(locale);
                            String upperCase = "tap".toUpperCase(locale);
                            C24750yX.A0C(upperCase);
                            c62112rgA0A.A5q(FNQ.valueOf(upperCase), "interaction_type");
                            c62112rgA0A.A6X("duration_ms", 200L);
                            c62112rgA0A.Beo();
                        } catch (Exception e) {
                            C0NH c0nhA06 = C273418w.A06(g2k.A00);
                            String message = e.getMessage();
                            if (message == null) {
                                message = "";
                            }
                            c0nhA06.DBI("ReactionStickerInteractedEventLogger", message);
                        }
                    }
                    if (c30300EHf != null && (c30281EGj = c30300EHf.A00) != null) {
                        C30281EGj.A00(c30281EGj).A02(EnumC30323EIe.A0e);
                    }
                    String strA0m2 = c58462jc.A0m();
                    String strA0t = c58462jc.A0t(-1934345189);
                    C27366CtV c27366CtV = new C27366CtV(vibrator, fbUserSession, c58462jc, c41681s6, g0v, fzl, ekn, fbFrameLayout, strA0m, str, strA00);
                    CallerContext callerContext = C34648Gd0.A04;
                    C23878BPf c23878BPf = new C23878BPf(c27366CtV, 0);
                    C32729FaE c32729FaE = c34648Gd0.A02;
                    C37855Hyu c37855Hyu = c32729FaE.A01;
                    c37855Hyu.A05();
                    JYK jyk = c32729FaE.A04;
                    jyk.A03 = "story_feedback";
                    if (strA0m2 == null) {
                        strA0m2 = "";
                    }
                    jyk.A01 = strA0m2;
                    if (strA0t == null) {
                        strA0t = "";
                    }
                    jyk.A02 = strA0t;
                    ((AbstractC41776JnM) c37855Hyu).A01 = callerContext;
                    c32729FaE.A03 = c23878BPf;
                    C55J c55jA00 = jyk.A00();
                    C37855Hyu c37855Hyu2 = c32729FaE.A01;
                    InterfaceC163537kc[] interfaceC163537kcArr = {new K96(c55jA00)};
                    C08060Dl c08060Dl = new C08060Dl(1);
                    Collections.addAll(c08060Dl, interfaceC163537kcArr);
                    c37855Hyu2.A01 = c08060Dl;
                    ((AbstractC41776JnM) c37855Hyu2).A02 = c55jA00.A06(fbUserSession);
                    ((AbstractC41776JnM) c37855Hyu2).A00 = c32729FaE.A00;
                    C37852Hyr c37852HyrA04 = c37855Hyu2.A04();
                    C24750yX.A0C(c37852HyrA04);
                    HWN hwn = new HWN(c34648Gd0.A01.A01());
                    hwn.A05(c37852HyrA04);
                    hwn.A02();
                    return true;
                }
            }
        }
        return true;
    }
}
