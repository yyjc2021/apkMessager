package p000X;

import android.view.MotionEvent;
import android.view.View;

/* renamed from: X.Dbt */
/* loaded from: classes6.dex */
public final class C28503Dbt implements InterfaceC44473KxF {
    public final C22546AnQ A00;
    public final String A01;
    public final /* synthetic */ C196529Nv A02;

    public C28503Dbt(C196529Nv c196529Nv, C22546AnQ c22546AnQ, String str) {
        C24750yX.A0J(str, c22546AnQ);
        this.A02 = c196529Nv;
        this.A01 = str;
        this.A00 = c22546AnQ;
    }

    @Override // p000X.InterfaceC44473KxF
    public void BnJ(View view, int i) {
        C24750yX.A0G(view, 0);
        C22546AnQ c22546AnQ = this.A00;
        String str = this.A01;
        C22545AnP c22545AnP = c22546AnQ.A00;
        Integer numValueOf = Integer.valueOf(i);
        c22545AnP.A00 = view;
        c22545AnP.A02 = str;
        c22545AnP.A01 = numValueOf;
        c22545AnP.A01();
    }

    @Override // p000X.InterfaceC44473KxF
    public boolean CaS(MotionEvent motionEvent, View view, int i) {
        C24750yX.A0G(motionEvent, 2);
        C22546AnQ c22546AnQ = this.A00;
        String str = this.A01;
        C22545AnP c22545AnP = c22546AnQ.A00;
        Integer numValueOf = Integer.valueOf(i);
        c22545AnP.A00 = view;
        c22545AnP.A02 = str;
        c22545AnP.A01 = numValueOf;
        return c22546AnQ.onTouchEvent(motionEvent);
    }
}
