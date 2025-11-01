package p000X;

import android.os.Bundle;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import com.facebook.messaging.encryptedbackups.passkey.vdapi.EbPasskeyRestoreApi;
import java.util.Iterator;

/* loaded from: classes9.dex */
public final class LE5 implements DefaultLifecycleObserver, LifecycleObserver {

    /* renamed from: $t */
    public final int f2692$t;
    public final Object A00;

    public LE5(Object obj, int i) {
        this.f2692$t = i;
        this.A00 = obj;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onCreate(LifecycleOwner lifecycleOwner) {
        EnumC46564MFr enumC46564MFrValueOf;
        switch (this.f2692$t) {
            case 0:
                C48180MvQ c48180MvQ = (C48180MvQ) this.A00;
                Bundle bundle = c48180MvQ.A00.mArguments;
                if (bundle == null) {
                    throw AnonymousClass001.A0P("Arguments should not be null!");
                }
                String string = bundle.getString("cds_platform");
                if (string == null || (enumC46564MFrValueOf = EnumC46564MFr.valueOf(string)) == null) {
                    throw AnonymousClass001.A0P("Platform is missing from the bundle. Please check that 'cds_platform' field is set.");
                }
                c48180MvQ.A05 = enumC46564MFrValueOf;
                C03R c03rA00 = C48180MvQ.A00(bundle, c48180MvQ, enumC46564MFrValueOf);
                InterfaceC50492OVf interfaceC50492OVf = (InterfaceC50492OVf) c03rA00.first;
                C48881Ncc c48881Ncc = (C48881Ncc) c03rA00.second;
                c48180MvQ.A04 = interfaceC50492OVf;
                LifecycleRegistry lifecycleRegistry = c48881Ncc.A00;
                c48180MvQ.A01 = lifecycleRegistry;
                if (lifecycleRegistry == null) {
                    C24750yX.A0O("lifecycle");
                    throw C0RU.createAndThrow();
                }
                lifecycleRegistry.setCurrentState(Lifecycle.State.CREATED);
                return;
            case 1:
            default:
                return;
            case 2:
                C40295J8q c40295J8qA00 = C41753Jmy.A00((C41753Jmy) AbstractC272018e.A05(114839));
                c40295J8qA00.A02.A02(c40295J8qA00.A03);
                return;
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onDestroy(LifecycleOwner lifecycleOwner) {
        switch (this.f2692$t) {
            case 0:
                Iterator itA0u = C18O.A0u(((C48180MvQ) this.A00).A06);
                while (itA0u.hasNext()) {
                    ((C48881Ncc) AbstractC22353AkE.A12(itA0u).second).A00.setCurrentState(Lifecycle.State.DESTROYED);
                }
                break;
            case 3:
                ((EbPasskeyRestoreApi) this.A00).A03 = null;
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003b  */
    @Override // androidx.lifecycle.DefaultLifecycleObserver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onPause(LifecycleOwner lifecycleOwner) {
        boolean z;
        switch (this.f2692$t) {
            case 0:
                LifecycleRegistry lifecycleRegistry = ((C48180MvQ) this.A00).A01;
                if (lifecycleRegistry == null) {
                    C24750yX.A0O("lifecycle");
                    throw C0RU.createAndThrow();
                }
                lifecycleRegistry.setCurrentState(Lifecycle.State.STARTED);
                return;
            case 1:
                LLK llk = (LLK) this.A00;
                AbstractC44812L6r.A1O(llk);
                LVK lvkBKL = llk.BKL();
                if (llk.A0P() != null) {
                    llk.A0P();
                    C1BN.A0A();
                    z = C18N.A1X(C1CO.A08(), 36310576965616236L);
                }
                LLK.A0F(llk, lvkBKL, !z);
                return;
            case 2:
            case 3:
            default:
                return;
            case 4:
                HYL.A04(((C46818MRi) this.A00).A01).A09();
                return;
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onResume(LifecycleOwner lifecycleOwner) {
        String str;
        switch (this.f2692$t) {
            case 0:
                LifecycleRegistry lifecycleRegistry = ((C48180MvQ) this.A00).A01;
                if (lifecycleRegistry != null) {
                    lifecycleRegistry.setCurrentState(Lifecycle.State.RESUMED);
                    return;
                } else {
                    str = "lifecycle";
                    break;
                }
            case 1:
                LVK lvkBKL = ((LLK) this.A00).BKL();
                if (lvkBKL != null) {
                    LVJ lvj = (LVJ) lvkBKL;
                    M1G m1g = lvj.A02;
                    if (m1g != null) {
                        m1g.onResume();
                        M1G m1g2 = lvj.A02;
                        if (m1g2 != null) {
                            m1g2.resumeTimers();
                            return;
                        }
                    }
                    str = "webView";
                    break;
                } else {
                    return;
                }
            case 2:
                C40295J8q c40295J8qA00 = C41753Jmy.A00((C41753Jmy) AbstractC272018e.A05(114839));
                c40295J8qA00.A02.A02(c40295J8qA00.A03);
                return;
            case 3:
                return;
            default:
                HYL.A04(((C46818MRi) this.A00).A01).A0A();
                return;
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onStart(LifecycleOwner lifecycleOwner) {
        if (this.f2692$t == 0) {
            Iterator itA0u = C18O.A0u(((C48180MvQ) this.A00).A06);
            while (itA0u.hasNext()) {
                ((C48881Ncc) ((C03R) itA0u.next()).second).A00.setCurrentState(Lifecycle.State.STARTED);
            }
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onStop(LifecycleOwner lifecycleOwner) {
        if (this.f2692$t == 0) {
            Iterator itA0u = C18O.A0u(((C48180MvQ) this.A00).A06);
            while (itA0u.hasNext()) {
                ((C48881Ncc) AbstractC22353AkE.A12(itA0u).second).A00.setCurrentState(Lifecycle.State.CREATED);
            }
        }
    }
}
