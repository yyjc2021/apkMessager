package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;

/* renamed from: X.JsQ */
/* loaded from: classes8.dex */
public final class C41955JsQ {
    public static final CallerContext A07 = CallerContext.A0B("TransportationModeBottomSheetController");
    public double A00;
    public double A01;
    public Context A02;
    public String A04;
    public String A05;
    public final C0M4 A06 = C271818c.A00(101253);
    public JB9 A03 = null;

    public static C40599JKq A00(FbUserSession fbUserSession, SY2 sy2, C41681s6 c41681s6, C41955JsQ c41955JsQ, String str, String str2) {
        I1E i1eA00 = JCF.A00(c41681s6);
        i1eA00.A0s(str);
        AbstractC42040JuP.A0E(sy2, i1eA00, JCI.A00(c41681s6));
        i1eA00.A02 = new ViewOnClickListenerC42238Jzv(fbUserSession, c41955JsQ, str2, 0);
        return new C40599JKq(i1eA00);
    }

    public static void A01(C41955JsQ c41955JsQ, String str) {
        String str2 = str;
        GPg gPg = (GPg) c41955JsQ.A06.get();
        Context context = c41955JsQ.A02;
        double d = c41955JsQ.A00;
        double d2 = c41955JsQ.A01;
        String str3 = c41955JsQ.A04;
        String str4 = c41955JsQ.A05;
        GPg.A01(context, gPg, str3, str2, d, d2);
        JLK jlk = (JLK) gPg.A00.get();
        if (str == null || str.isEmpty()) {
            str2 = "-";
        }
        C0M4 c0m4 = gPg.A01;
        String strA00 = AbstractC47170Mda.A00(((C99214kJ) ((C41584Jk0) c0m4.get()).A00.get()).A03());
        c0m4.get();
        String strName = C41584Jk0.A01.name();
        C0M4 c0m42 = jlk.A00;
        C18N.A0V(c0m42).markerStart(19152670);
        C18N.A0V(c0m42).markerAnnotate(19152670, "mode", str2);
        C18N.A0V(c0m42).markerAnnotate(19152670, "location_services", strA00);
        C18N.A0V(c0m42).markerAnnotate(19152670, "location_history", strName);
        C18N.A0V(c0m42).markerAnnotate(19152670, "surface", str4);
        C18N.A0V(c0m42).markerEnd(19152670, (short) 2);
    }
}
