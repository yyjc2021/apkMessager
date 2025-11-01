package p000X;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import java.util.Iterator;

/* loaded from: classes8.dex */
public final class Kq6 extends AbstractC37439Hqf {
    public static final String __redex_internal_original_name = "MUnifiedLauncherDebugFragment";

    public Kq6(int i) {
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        C24750yX.A0G(view, 0);
        C41795Jni c41795Jni = new C41795Jni("Unified Launcher Tools", AnonymousClass001.A0t(), C18N.A10(), null, null, 0);
        Iterator it = AbstractC16250gj.A1H(AbstractC37439Hqf.A0A(null, new JRA("Launch linking flow", new C21742AZd(this, 22))), AbstractC37439Hqf.A0A(null, new JRA("Launch identity flow", new C21742AZd(this, 23))), AbstractC37439Hqf.A0A(null, new JRA("Launch account center", new C21742AZd(this, 24)))).iterator();
        while (it.hasNext()) {
            c41795Jni.A01((C41795Jni) it.next());
        }
        A0D(C24750yX.A07(c41795Jni));
    }

    public Kq6() {
    }
}
