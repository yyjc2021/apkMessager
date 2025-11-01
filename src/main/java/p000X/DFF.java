package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebook.quicksilver.views.loading.QuicksilverCardlessLoadingView;

/* loaded from: classes6.dex */
public final class DFF implements View.OnClickListener {

    /* renamed from: $t */
    public final int f1186$t = 1;
    public long A00;
    public final Object A01;
    public final Object A02;

    public DFF(C0Js c0Js, QuicksilverCardlessLoadingView quicksilverCardlessLoadingView) {
        this.A02 = quicksilverCardlessLoadingView;
        C24750yX.A0G(c0Js, 1);
        this.A01 = c0Js;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int iA05;
        int i;
        InterfaceC50540OXo interfaceC50540OXo;
        if (this.f1186$t != 0) {
            iA05 = C0DX.A05(1036968319);
            C0Js c0Js = (C0Js) this.A01;
            if (c0Js.now() - this.A00 > 1000 && (interfaceC50540OXo = ((QuicksilverCardlessLoadingView) this.A02).A09) != null) {
                interfaceC50540OXo.CKI();
            }
            this.A00 = c0Js.now();
            i = -367180938;
        } else {
            iA05 = C0DX.A05(1890399446);
            UserFlowLogger userFlowLoggerA0O = AbstractC93744aC.A0O(AbstractC26646ChF.A00);
            long j = this.A00;
            userFlowLoggerA0O.flowMarkPoint(j, "deletion_more_click");
            C272118f.A01(67967);
            if (C18N.A1X(C1CO.A08(), 36324140445095149L) && C18N.A1X(C1CO.A08(), 36324140445357294L)) {
                AbstractC35411fv.A03((Context) this.A01, true);
            } else {
                Intent intentA0D = AbstractC93734aB.A0D(Uri.parse(AbstractC76793hO.A00(473)));
                intentA0D.setPackage("com.facebook.orca");
                intentA0D.putExtra("user_flow_id", j);
                C18O.A0M().A0B((Context) this.A01, intentA0D);
            }
            i = -1164000216;
        }
        C0DX.A0B(i, iA05);
    }

    public DFF(Context context, FbUserSession fbUserSession, long j) {
        this.A00 = j;
        this.A02 = fbUserSession;
        this.A01 = context;
    }
}
