package p000X;

import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.SavedStateHandleSupport;
import androidx.lifecycle.ViewModelProvider;

/* renamed from: X.Pux, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52877Pux {
    public Bundle A00;
    public Bundle A01;
    public Lifecycle.State A02;
    public Lifecycle.State A03;
    public LifecycleRegistry A04;
    public ViewModelProvider.Factory A05;
    public C54193Qy1 A06;
    public AbstractC53780Qb1 A07;
    public InterfaceC55523Rjo A08;
    public C52360Ply A09;
    public AnonymousClass076 A0A;
    public String A0B;
    public C0K4 A0C;
    public C0K4 A0D;
    public boolean A0E;

    public final Bundle A00() {
        Bundle bundle = this.A00;
        if (bundle == null) {
            return null;
        }
        Bundle bundleA0O = AbstractC50865Og0.A0O(0);
        bundleA0O.putAll(bundle);
        return bundleA0O;
    }

    public final void A01() {
        if (!this.A0E) {
            AnonymousClass076 anonymousClass076 = this.A0A;
            anonymousClass076.A00();
            this.A0E = true;
            if (this.A08 != null) {
                SavedStateHandleSupport.enableSavedStateHandles(this.A06);
            }
            anonymousClass076.A01(this.A01);
        }
        Lifecycle.State state = this.A02;
        int iOrdinal = state.ordinal();
        Lifecycle.State state2 = this.A03;
        int iOrdinal2 = state2.ordinal();
        LifecycleRegistry lifecycleRegistry = this.A04;
        if (iOrdinal < iOrdinal2) {
            lifecycleRegistry.setCurrentState(state);
        } else {
            lifecycleRegistry.setCurrentState(state2);
        }
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(AbstractC50865Og0.A0r(this.A06));
        sbA0k.append(AbstractC10760Rg.A0O(this.A0B, '(', ')'));
        sbA0k.append(" destination=");
        sbA0k.append(this.A07);
        return C24750yX.A03(sbA0k);
    }
}
