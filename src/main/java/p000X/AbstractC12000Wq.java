package p000X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0Wq */
/* loaded from: classes.dex */
public abstract class AbstractC12000Wq {
    public static final void A00(Fragment fragment, String str) {
        C0LP c0lp = (C0LP) fragment.getParentFragmentManager().A0X.remove(str);
        if (c0lp != null) {
            c0lp.A00.removeObserver(c0lp.A01);
        }
    }

    @NeverInline
    public static final void A01(Fragment fragment, String str, final Function2 function2) {
        fragment.getParentFragmentManager().A1M(new InterfaceC11980Wo() { // from class: X.0Wp
            @Override // p000X.InterfaceC11980Wo
            public final void C6n(String str2, Bundle bundle) {
                function2.invoke(str2, bundle);
            }
        }, fragment, str);
    }
}
