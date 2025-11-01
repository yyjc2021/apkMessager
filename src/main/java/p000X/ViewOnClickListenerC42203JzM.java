package p000X;

import android.view.View;

/* renamed from: X.JzM, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class ViewOnClickListenerC42203JzM implements View.OnClickListener {
    public final /* synthetic */ J6I A00;

    public ViewOnClickListenerC42203JzM(J6I j6i) {
        this.A00 = j6i;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int iA05 = C0DX.A05(-372375146);
        InterfaceC44613KzX interfaceC44613KzX = this.A00.A05;
        if (interfaceC44613KzX != null) {
            interfaceC44613KzX.BPs("MEDIA_VIEWER");
        }
        C0DX.A0B(2131954135, iA05);
    }
}
