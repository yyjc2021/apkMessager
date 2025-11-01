package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.messaging.rtc.incall.impl.expression.ExpressionListControl;

/* renamed from: X.9R8 */
/* loaded from: classes5.dex */
public final class C9R8 extends AD0 {
    @Override // p000X.InterfaceC22286Aj6
    public String B1W() {
        return "ExpressionListDrawer";
    }

    @Override // p000X.InterfaceC22286Aj6
    public View B1r(Context context) {
        C24750yX.A0G(context, 0);
        return new ExpressionListControl(context, null, 0);
    }

    @Override // p000X.InterfaceC22286Aj6
    public int getType() {
        return 34;
    }
}
