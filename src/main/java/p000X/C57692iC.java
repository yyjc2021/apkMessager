package p000X;

import android.content.Context;
import android.widget.ProgressBar;

/* renamed from: X.2iC */
/* loaded from: classes2.dex */
public final class C57692iC extends AbstractC63432tz {
    public C57692iC() {
        super("IndeterminateProgress");
    }

    public static C57702iD A05(C41681s6 c41681s6) {
        C57692iC c57692iC = new C57692iC();
        C57702iD c57702iD = new C57702iD(c57692iC, c41681s6, 0, 0);
        c57702iD.A01 = c57692iC;
        c57702iD.A00 = c41681s6;
        return c57702iD;
    }

    @Override // p000X.C1GB
    public EnumC472725y getMountType() {
        return EnumC472725y.VIEW;
    }

    @Override // p000X.C1GB
    public Object onCreateMountContent(Context context) {
        C24750yX.A0G(context, 0);
        return new ProgressBar(context);
    }
}
