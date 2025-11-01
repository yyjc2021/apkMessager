package p000X;

import android.view.View;
import com.facebook.common.callercontext.CallerContext;

/* renamed from: X.HTp */
/* loaded from: classes8.dex */
public final class ViewOnClickListenerC36454HTp implements View.OnClickListener {

    /* renamed from: $t */
    public final int f2114$t;
    public final Object A00;

    public ViewOnClickListenerC36454HTp(Object obj, int i) {
        this.f2114$t = i;
        this.A00 = obj;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int iA05;
        int i;
        DialogC39082Ift dialogC39082Ift;
        if (this.f2114$t != 0) {
            iA05 = C0DX.A05(-474916198);
            KD9 kd9 = (KD9) this.A00;
            Integer num = KD9.A0c;
            C42349K4c c42349K4c = kd9.A0K.A00;
            CallerContext callerContext = C42349K4c.A1j;
            c42349K4c.A1L.A06(c42349K4c.A06);
            i = -1055393448;
        } else {
            iA05 = C0DX.A05(763186924);
            JWQ jwq = ((C6WN) this.A00).A01;
            if (jwq != null && (dialogC39082Ift = jwq.A01) != null) {
                dialogC39082Ift.dismiss();
            }
            i = 1269590030;
        }
        C0DX.A0B(i, iA05);
    }
}
