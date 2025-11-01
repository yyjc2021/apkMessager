package p000X;

import android.app.Dialog;
import android.content.Context;
import android.os.Handler;
import com.facebook.inject.FbInjector;

/* loaded from: classes9.dex */
public final class N19 {
    public C48677NGu A00;
    public final C0M4 A08;
    public final C0M4 A0G;
    public volatile C37430HqV A0H;
    public final Handler A01 = AnonymousClass001.A09();
    public final C0M4 A0E = C271818c.A00(16960);
    public final C0M4 A09 = C271918d.A00(132423);
    public final C0M4 A0C = C271818c.A00(132418);
    public final C0M4 A0A = C271918d.A00(132417);
    public final C0M4 A02 = C271818c.A00(282);
    public final C0M4 A0F = C271918d.A00(131143);
    public final C0M4 A03 = C271818c.A00(65933);
    public final C0M4 A0B = C271818c.A00(132447);
    public final C0M4 A07 = C271818c.A00(131191);
    public final C0M4 A06 = C271818c.A00(132461);
    public final C0M4 A0D = C271818c.A00(132456);
    public final C0M4 A05 = C271818c.A00(132455);
    public final C0M4 A04 = C271918d.A00(132416);

    public N19() {
        AbstractC272018e.A00();
        this.A08 = C271918d.A00(399);
        this.A0G = ECF.A0U((Context) AbstractC272018e.A07(FbInjector.A00(), 66026), 49494);
    }

    public void A00(Context context) {
        Dialog dialog;
        C0X0 c0x0A00 = AbstractC47094McC.A00(context);
        if (c0x0A00 != null && C0A8.A01(c0x0A00) && this.A0H != null && (dialog = this.A0H.mDialog) != null && dialog.isShowing()) {
            this.A0H.A0z();
        }
        this.A0H = null;
    }
}
