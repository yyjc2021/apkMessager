package p000X;

import android.content.Context;
import com.facebook.games.nativetos.GamingLoginNativeToSFragment;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function0;

/* loaded from: classes6.dex */
public final class CD0 extends AbstractC41993JtO {
    public L02 A00;

    @Override // p000X.AbstractC41993JtO
    public void A07(C118825ig c118825ig) {
        Context context = c118825ig.A00;
        C24750yX.A0C(context);
        C27614Cyd c27614Cyd = (C27614Cyd) C28231Dh.A01(context, 82423);
        Function0 function0 = c27614Cyd.A0A;
        WeakReference weakReference = c27614Cyd.A07;
        C62082rd c62082rd = weakReference != null ? (C62082rd) weakReference.get() : null;
        if (c62082rd instanceof GamingLoginNativeToSFragment) {
            GamingLoginNativeToSFragment gamingLoginNativeToSFragment = (GamingLoginNativeToSFragment) c62082rd;
            E9G e9g = gamingLoginNativeToSFragment.A09;
            if (e9g != null) {
                e9g.CKG();
            }
            GamingLoginNativeToSFragment.A03(gamingLoginNativeToSFragment);
            return;
        }
        if (c62082rd instanceof B4T) {
            ((B4T) c62082rd).A1X();
        } else if (function0 != null) {
            function0.invoke();
        } else if (c62082rd == null) {
            throw AnonymousClass001.A0O();
        }
    }
}
