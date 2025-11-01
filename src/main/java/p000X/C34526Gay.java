package p000X;

import android.widget.CompoundButton;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.Gay */
/* loaded from: classes7.dex */
public final class C34526Gay implements CompoundButton.OnCheckedChangeListener {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C30463EOn A01;

    public C34526Gay(C30463EOn c30463EOn, int i) {
        this.A01 = c30463EOn;
        this.A00 = i;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        C30463EOn c30463EOn = this.A01;
        FbUserSession fbUserSession = c30463EOn.A00;
        C32687FWd[] c32687FWdArr = c30463EOn.A06;
        int i = this.A00;
        String str = c32687FWdArr[i].A00;
        long j = c30463EOn.A03.A02;
        String strValueOf = String.valueOf(j);
        Integer num = z ? C0RG.A01 : C0RG.A00;
        GEV.A00(fbUserSession, str, strValueOf, num == C0RG.A01 ? "RESUME_MESSAGES" : "STOP_MESSAGES");
        c30463EOn.A02.A00(c30463EOn.A05, num, C18O.A0c(c32687FWdArr[i].A00), strValueOf, j);
    }
}
