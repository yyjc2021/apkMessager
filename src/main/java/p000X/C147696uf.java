package p000X;

import android.content.Context;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import java.util.Set;
import kotlin.jvm.functions.Function0;

/* renamed from: X.6uf */
/* loaded from: classes4.dex */
public final class C147696uf implements DefaultLifecycleObserver {
    public Function0 A00;
    public final C273418w A01;
    public final Context A02;
    public final AbstractC63362tn A03;

    public C147696uf(Context context) {
        C24750yX.A0G(context, 1);
        this.A02 = context;
        this.A01 = C273318u.A01(context, 65552);
        this.A03 = new AbstractC63362tn() { // from class: X.6ug
            {
                super("sticker_collection");
            }

            @Override // p000X.AbstractC63362tn
            public void A01(Set set) {
                Function0 function0 = this.A00.A00;
                if (function0 != null) {
                    function0.invoke();
                }
            }
        };
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* synthetic */ void onDestroy(LifecycleOwner lifecycleOwner) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onPause(LifecycleOwner lifecycleOwner) {
        FbUserSession fbUserSession = C19p.A07;
        AbstractC45281yp.A01(this.A03, (C4GJ) AbstractC29061Hl.A06(C1BN.A06((InterfaceC90234Iy) this.A01.A00.get()), 16585));
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onResume(LifecycleOwner lifecycleOwner) {
        FbUserSession fbUserSession = C19p.A07;
        AbstractC45281yp.A00(this.A03, (C4GJ) AbstractC29061Hl.A06(C1BN.A06((InterfaceC90234Iy) this.A01.A00.get()), 16585));
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* synthetic */ void onStart(LifecycleOwner lifecycleOwner) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* synthetic */ void onStop(LifecycleOwner lifecycleOwner) {
    }
}
