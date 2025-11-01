package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.DEr, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class ViewOnClickListenerC27918DEr implements View.OnClickListener {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C143036mS A02;
    public final /* synthetic */ CKV A03;
    public final /* synthetic */ String A04;

    public ViewOnClickListenerC27918DEr(Context context, FbUserSession fbUserSession, C143036mS c143036mS, CKV ckv, String str) {
        this.A02 = c143036mS;
        this.A01 = fbUserSession;
        this.A00 = context;
        this.A04 = str;
        this.A03 = ckv;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int iA05 = C0DX.A05(247989873);
        C143036mS c143036mS = this.A02;
        FbUserSession fbUserSession = this.A01;
        C143036mS.A0C(this.A00, fbUserSession, c143036mS, this.A03, this.A04, true);
        C0DX.A0B(-1887699887, iA05);
    }
}
