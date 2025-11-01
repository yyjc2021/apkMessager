package p000X;

import android.view.View;
import java.util.Map;

/* renamed from: X.JzW, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class ViewOnClickListenerC42213JzW implements View.OnClickListener {
    public final /* synthetic */ C41633Jko A00;

    public ViewOnClickListenerC42213JzW(C41633Jko c41633Jko) {
        this.A00 = c41633Jko;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i;
        int iA05 = C0DX.A05(-1401430956);
        C41633Jko c41633Jko = this.A00;
        Map map = C41633Jko.A09;
        C40809JTk c40809JTk = c41633Jko.A06;
        if (c40809JTk == null) {
            i = -1631708268;
        } else {
            int i2 = 1;
            if (c40809JTk.A05) {
                int i3 = c40809JTk.A00;
                if (i3 == 0) {
                    c40809JTk.A00 = i2;
                } else if (i3 == 1) {
                    c40809JTk.A00 = 2;
                } else if (i3 == 2) {
                    i2 = 0;
                    c40809JTk.A00 = i2;
                }
            } else {
                c40809JTk.A05 = true;
            }
            C40809JTk.A00(c40809JTk);
            i = -83300073;
        }
        C0DX.A0B(i, iA05);
    }
}
