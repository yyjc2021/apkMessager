package p000X;

import android.app.RemoteInput;
import android.os.Build;
import java.util.Iterator;

/* renamed from: X.63q */
/* loaded from: classes4.dex */
public abstract class AbstractC1285163q {
    public static RemoteInput A00(C125745vv c125745vv) {
        RemoteInput.Builder builderAddExtras = new RemoteInput.Builder(c125745vv.A03).setLabel(c125745vv.A02).setChoices(c125745vv.A06).setAllowFreeFormInput(c125745vv.A05).addExtras(c125745vv.A01);
        Iterator it = c125745vv.A04.iterator();
        while (it.hasNext()) {
            builderAddExtras.setAllowDataType(AnonymousClass001.A0h(it), true);
        }
        if (Build.VERSION.SDK_INT >= 29) {
            AbstractC1285263r.A01(builderAddExtras, c125745vv.A00);
        }
        return builderAddExtras.build();
    }
}
