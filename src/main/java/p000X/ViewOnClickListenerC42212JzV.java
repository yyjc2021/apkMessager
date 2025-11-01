package p000X;

import android.view.View;
import java.util.Map;

/* renamed from: X.JzV, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class ViewOnClickListenerC42212JzV implements View.OnClickListener {
    public final /* synthetic */ C41696Jly A00;

    public ViewOnClickListenerC42212JzV(C41696Jly c41696Jly) {
        this.A00 = c41696Jly;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x002d A[PHI: r1
      0x002d: PHI (r1v2 int) = (r1v1 int), (r1v3 int), (r1v4 int) binds: [B:12:0x0022, B:16:0x0028, B:18:0x002c] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onClick(View view) {
        int i;
        int iA05 = C0DX.A05(1485301231);
        C41696Jly c41696Jly = this.A00;
        Map map = C41696Jly.A07;
        C41860Jqg c41860Jqg = c41696Jly.A05;
        if (c41860Jqg == null) {
            i = -931251222;
        } else {
            if (c41860Jqg.A07) {
                if (c41696Jly.A06) {
                    int i2 = c41860Jqg.A01;
                    int i3 = 1;
                    if (i2 == 0) {
                        c41860Jqg.A01 = i3;
                    } else if (i2 != 1) {
                        i3 = 3;
                        if (i2 != 2) {
                            if (i2 == 3) {
                                i3 = 0;
                                c41860Jqg.A01 = i3;
                            }
                        }
                    } else {
                        c41860Jqg.A01 = 2;
                    }
                }
                i = 1081386129;
            } else {
                c41860Jqg.A07 = true;
            }
            C41860Jqg.A00(c41860Jqg);
            i = 1081386129;
        }
        C0DX.A0B(i, iA05);
    }
}
