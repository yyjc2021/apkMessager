package p000X;

import android.content.Intent;
import android.view.View;
import java.util.List;

/* renamed from: X.JzG, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class ViewOnClickListenerC42197JzG implements View.OnClickListener {
    public final /* synthetic */ C37593HtR A00;

    public ViewOnClickListenerC42197JzG(C37593HtR c37593HtR) {
        this.A00 = c37593HtR;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Intent intent;
        InterfaceC44522Ky4 interfaceC44522Ky4;
        int iA05 = C0DX.A05(1285240705);
        C37593HtR c37593HtR = this.A00;
        List list = C44C.A0J;
        JM4 jm4 = c37593HtR.A04;
        if (jm4 != null && (intent = c37593HtR.A00) != null && (interfaceC44522Ky4 = jm4.A00.A07) != null) {
            interfaceC44522Ky4.C49(intent);
        }
        C0DX.A0B(61864688, iA05);
    }
}
