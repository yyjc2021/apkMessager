package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.Mvq, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48201Mvq {
    public C47979MrU A00;
    public C48291Myi A01;
    public Integer A02;
    public String A03;
    public final C0M4 A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final NH0 A08;
    public final C45008LJq A09;
    public final InterfaceC12750aj A0A;
    public final FbUserSession A0B;

    public C48201Mvq(FbUserSession fbUserSession, C45008LJq c45008LJq) {
        C24750yX.A0G(fbUserSession, 1);
        this.A0B = fbUserSession;
        Context contextA0B = AbstractC93734aB.A0B(c45008LJq);
        this.A05 = C273318u.A01(contextA0B, 114841);
        this.A06 = C273318u.A00(115335);
        this.A07 = AbstractC44813L6s.A0G();
        C27801Bb c27801BbA0U = ECF.A0U(contextA0B, 132801);
        this.A04 = C27791Ba.A00(contextA0B, 132803);
        C44818L6z c44818L6z = new C44818L6z(contextA0B, 39);
        this.A0A = c44818L6z;
        this.A08 = ((C47838Mp9) c27801BbA0U.get()).A00;
        this.A09 = c45008LJq;
        c45008LJq.setVisibility(8);
        NP2 np2 = (NP2) c44818L6z.get();
        ViewOnClickListenerC48816NbT viewOnClickListenerC48816NbT = new ViewOnClickListenerC48816NbT(np2, this, 38);
        View view = c45008LJq.A01;
        if (view != null) {
            view.setOnClickListener(viewOnClickListenerC48816NbT);
        }
        View view2 = c45008LJq.A02;
        if (view2 != null) {
            view2.setOnClickListener(viewOnClickListenerC48816NbT);
        }
        ViewOnClickListenerC48816NbT viewOnClickListenerC48816NbT2 = new ViewOnClickListenerC48816NbT(np2, this, 39);
        View view3 = c45008LJq.A00;
        if (view3 != null) {
            view3.setOnClickListener(viewOnClickListenerC48816NbT2);
        }
    }
}
