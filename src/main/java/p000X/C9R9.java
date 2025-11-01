package p000X;

import android.content.Context;
import android.view.View;

/* renamed from: X.9R9 */
/* loaded from: classes5.dex */
public final class C9R9 extends AD0 {
    @Override // p000X.InterfaceC22286Aj6
    public String B1W() {
        return "Roster";
    }

    @Override // p000X.InterfaceC22286Aj6
    public View B1r(Context context) {
        C24750yX.A0G(context, 0);
        C9A4 c9a4 = new C9A4(context);
        ((C176308Kz) c9a4.A06).A0K = "ROSTER_TYPE_DRAWER";
        c9a4.A07.A00.A08 = "ROSTER_TYPE_DRAWER";
        return c9a4;
    }

    @Override // p000X.InterfaceC22286Aj6
    public int getType() {
        return 2;
    }
}
