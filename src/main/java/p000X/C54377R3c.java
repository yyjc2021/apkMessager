package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;

/* renamed from: X.R3c, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54377R3c implements CallerContextable {
    public static final CallerContext A06 = CallerContext.A09(C54377R3c.class, "nearby_places");
    public static final C48173MvG A07 = new C48173MvG(C0RG.A0C, null, 1200.0f, 900000, 15000, false, false);
    public static final String __redex_internal_original_name = "NearbyPlacesLoader";
    public Context A00;
    public FbUserSession A01;
    public C0M4 A02;
    public InterfaceC44275Ktw A03;
    public InterfaceC55678Rmf A04;
    public QNA A05;

    public void A00(String str, String str2) {
        FbUserSession fbUserSession = this.A01;
        C0M4 c0m4 = this.A02;
        ((C5LB) c0m4.get()).A02();
        C45197LWs c45197LWs = (C45197LWs) AbstractC272018e.A05(132855);
        c45197LWs.A05(A07, A06.A0G(), MJh.A0p);
        ((C5LB) c0m4.get()).A04(new C37818Hy0(fbUserSession, this, str, str2, 3), c45197LWs, EnumC52150Pda.GET_LOCATION);
    }
}
