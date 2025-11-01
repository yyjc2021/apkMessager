package p000X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.interstitial.triggers.InterstitialTriggerContext;
import java.lang.ref.WeakReference;

/* renamed from: X.22h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class RunnableC463922h implements Runnable {
    public static final String __redex_internal_original_name = "InboxQpInterstitialInserter$TriggerInterstitialRunnable";
    public final WeakReference A00;
    public final FbUserSession A01;
    public final WeakReference A02;

    public RunnableC463922h(FbUserSession fbUserSession, C62082rd c62082rd, InterfaceC88714Bo interfaceC88714Bo) {
        this.A01 = fbUserSession;
        this.A00 = new WeakReference(interfaceC88714Bo);
        this.A02 = new WeakReference(c62082rd);
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context;
        Fragment fragment;
        C0X0 c0x0;
        InterfaceC88714Bo interfaceC88714Bo = (InterfaceC88714Bo) this.A00.get();
        if (interfaceC88714Bo == null || !interfaceC88714Bo.BXp()) {
            return;
        }
        WeakReference weakReference = this.A02;
        Fragment fragment2 = (Fragment) weakReference.get();
        if (fragment2 == null || (context = fragment2.getContext()) == null || (fragment = (Fragment) weakReference.get()) == null || (c0x0 = fragment.mFragmentManager) == null) {
            return;
        }
        ((C119645kW) C272118f.A01(68137)).A02(context, c0x0, this.A01, new InterfaceC21941Ad0() { // from class: X.5kX
            @Override // p000X.InterfaceC21941Ad0
            public final boolean D8j() {
                InterfaceC88714Bo interfaceC88714Bo2 = (InterfaceC88714Bo) this.A00.A00.get();
                return interfaceC88714Bo2 != null && interfaceC88714Bo2.BXp();
            }
        }, new InterstitialTrigger(new InterstitialTrigger(21, (String) null), new InterstitialTriggerContext()));
    }
}
