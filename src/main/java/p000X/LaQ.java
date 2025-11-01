package p000X;

import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes9.dex */
public final class LaQ extends LaR implements OZO {
    public ViewGroup A00;
    public AbstractC48709NLw A01;

    /* JADX WARN: Removed duplicated region for block: B:23:0x002d  */
    @Override // p000X.OZO
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public BTN Avt() {
        boolean zA1Z;
        Object obj = this.A03;
        if (C24750yX.areEqual(obj.getClass(), View.class)) {
            View view = (View) obj;
            zA1Z = (view.getBackground() == null && view.getForeground() == null) ? false : C18P.A1Z(this.A08);
        }
        return new BTN(4, LaR.A00.A00((View) obj), zA1Z);
    }
}
