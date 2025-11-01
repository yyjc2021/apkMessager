package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;

/* renamed from: X.799, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class AnonymousClass799 implements InterfaceC164507mI {
    public final int A00;
    public final Bundle A01;
    public final Class A02;

    public AnonymousClass799(C147526uN c147526uN) {
        Class cls = c147526uN.A03;
        if (cls == null) {
            throw AnonymousClass001.A0O();
        }
        Bundle bundle = c147526uN.A01;
        bundle = bundle == null ? Bundle.EMPTY : bundle;
        if (bundle == null) {
            C24750yX.A0F(bundle);
        }
        int i = c147526uN.A00;
        C24750yX.A0G(bundle, 2);
        this.A02 = cls;
        this.A01 = bundle;
        this.A00 = i;
    }

    public void A00(Bundle bundle) {
        C147536uP c147536uP = (C147536uP) this;
        Fragment fragment = (Fragment) c147536uP.A00.get();
        if (fragment != null) {
            Context context = fragment.getContext();
            Class cls = c147536uP.A02;
            if (context == null) {
                C18960nH.A0P("ActivityLauncher", "Unable to launch %s: invalid context", cls);
                return;
            }
            Intent intentA0E = C18N.A0E(context, cls);
            intentA0E.putExtras(((AnonymousClass799) c147536uP).A01);
            intentA0E.putExtras(bundle);
            AbstractC10200Or.A09(context, intentA0E);
        }
    }

    @Override // p000X.InterfaceC164507mI
    public int BAI() {
        return this.A00;
    }

    @Override // p000X.InterfaceC164507mI
    public void BdM(C137236bs c137236bs) {
        Bundle bundle = Bundle.EMPTY;
        C24750yX.A0D(bundle);
        BdN(bundle, c137236bs);
    }

    @Override // p000X.InterfaceC164507mI
    public void BdN(Bundle bundle, C137236bs c137236bs) {
        C147536uP c147536uP = (C147536uP) this;
        C24750yX.A0G(bundle, 1);
        Fragment fragment = (Fragment) c147536uP.A00.get();
        if (fragment != null) {
            Context context = fragment.getContext();
            Class cls = c147536uP.A02;
            if (context == null) {
                C18960nH.A0P("ActivityLauncher", "Unable to launch %s: invalid context", cls);
                return;
            }
            Intent intentA0E = C18N.A0E(context, cls);
            intentA0E.putExtras(((AnonymousClass799) c147536uP).A01);
            intentA0E.putExtras(bundle);
            AbstractC10200Or.A04(intentA0E, fragment, ((AnonymousClass799) c147536uP).A00);
        }
    }

    @Override // p000X.InterfaceC164507mI
    public void C6l(Fragment fragment, C137236bs c137236bs) {
    }
}
