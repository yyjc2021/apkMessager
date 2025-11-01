package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import java.util.HashMap;

/* renamed from: X.NoB, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49434NoB implements InterfaceC44250KtX {
    public C0M4 A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public InterfaceC76673fl A05;

    public void A00(Context context, EnumC46640MIw enumC46640MIw, FbUserSession fbUserSession, String str, String str2, String str3, String str4) {
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("location", str);
        mapA0w.put("entry_point", str4);
        mapA0w.put("content_id", str3);
        C0M4 c0m4 = this.A01;
        ((NG4) c0m4.get()).A04 = new C52792Wy(mapA0w);
        ((NG4) c0m4.get()).A01 = str3;
        ((NG4) c0m4.get()).A02 = str2;
        ((NG4) c0m4.get()).A03 = C18O.A0e();
        C0M4 c0m42 = this.A00;
        ((DialogInterfaceOnDismissListenerC42105JvY) c0m42.get()).A00(context, enumC46640MIw, this);
        EZI ezi = new EZI(23);
        ezi.A0A("location", str);
        NG4.A00(ezi, this.A03, c0m4, str2);
        ezi.A0A("content_id", str3);
        ezi.A0A("entry_point", str4);
        ezi.A0A(C18M.A00(8), null);
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A01(ezi, "input");
        C84803wu c84803wu = new C84803wu(C45871Llb.class, "IXTContentTriggerMutation", null, "input", "fbandroid", -2056325259, 96, 3307612005L, 3307612005L, false, true);
        ((C84783ws) c84803wu).A00 = graphQlQueryParamSetA0U;
        C1F6 c1f6 = new C1F6();
        ECG.A1R(c1f6, 109250890);
        ECG.A1R(c1f6, -338181066);
        ECG.A1R(c1f6, 1735518709);
        c1f6.build();
        C99824lL c99824lL = new C99824lL(c84803wu);
        c99824lL.A00 = C1CL.A02(fbUserSession);
        ((NG4) c0m4.get()).A01(EnumC46650MKc.FETCHING_START);
        C5LB c5lbA0b = AbstractC36439HSu.A0b(this.A04);
        this.A02.get();
        c5lbA0b.A04(new C188778v3(new C46068LpK(context, fbUserSession, (DialogInterfaceOnDismissListenerC42105JvY) c0m42.get(), (NG4) c0m4.get(), this), 0), C1O9.A02(fbUserSession).A04(c99824lL), "FETCH_IXT_CONTENT_NT_ACTION");
    }

    @Override // p000X.InterfaceC44250KtX
    public void BQC() {
        AbstractC36439HSu.A0b(this.A04).A06("FETCH_IXT_CONTENT_NT_ACTION");
    }
}
