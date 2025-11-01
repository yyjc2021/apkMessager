package p000X;

import androidx.fragment.app.Fragment;
import kotlin.jvm.functions.Function1;

/* renamed from: X.2Bx */
/* loaded from: classes2.dex */
public final class C48552Bx implements AnonymousClass452 {
    public Function1 A00;
    public boolean A01;

    @Override // p000X.AnonymousClass452
    public void C6p(Fragment fragment, boolean z) {
        if (fragment instanceof C48562By) {
            Function1 function1 = this.A00;
            if (function1 != null) {
                function1.invoke(Boolean.valueOf(z));
            }
            this.A01 = z;
        }
    }
}
