package p000X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;

/* renamed from: X.2v1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C63932v1 implements LifecycleEventObserver, LifecycleObserver {

    /* renamed from: $t */
    public final int f255$t;
    public final Object A00;

    public C63932v1(Object obj, int i) {
        this.f255$t = i;
        this.A00 = obj;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) throws Throwable {
        LifecycleRegistry lifecycleRegistry;
        Lifecycle.State state;
        int i;
        int i2;
        if (this.f255$t == 0) {
            C24750yX.A0G(event, 1);
            int iOrdinal = event.ordinal();
            if (iOrdinal == 1) {
                ((C144576p3) this.A00).A03 = false;
                return;
            } else {
                if (iOrdinal == 4) {
                    C144576p3 c144576p3 = (C144576p3) this.A00;
                    c144576p3.A03 = true;
                    c144576p3.A04 = true;
                    return;
                }
                return;
            }
        }
        C02M.A05(AbstractC10760Rg.A0Z("ThreadLifecycleAdapter.observer#", event != null ? event.name() : null), -60783604);
        if (event != null) {
            int iOrdinal2 = event.ordinal();
            if (iOrdinal2 == 0) {
                lifecycleRegistry = ((C134266Sa) this.A00).A03;
                state = Lifecycle.State.CREATED;
            } else if (iOrdinal2 == 1) {
                C134266Sa c134266Sa = (C134266Sa) this.A00;
                C02M.A05("ThreadLifecycleAdapter.onPageVisible", 1373905550);
                try {
                    if (c134266Sa.A00) {
                        throw C18N.A0k();
                    }
                    c134266Sa.A00 = true;
                    if (c134266Sa.A01) {
                        C134266Sa.A01(c134266Sa);
                    }
                    i2 = 431569805;
                    C02M.A00(i2);
                } catch (Throwable th) {
                    th = th;
                    i = -817341;
                    C02M.A00(i);
                    throw th;
                }
            } else if (iOrdinal2 == 4) {
                C134266Sa c134266Sa2 = (C134266Sa) this.A00;
                C02M.A05("ThreadLifecycleAdapter.onPageInvisible", -1595208018);
                try {
                    if (!c134266Sa2.A00) {
                        throw C18N.A0k();
                    }
                    c134266Sa2.A00 = false;
                    if (c134266Sa2.A01) {
                        C134266Sa.A00(c134266Sa2);
                    }
                    i2 = -1128298019;
                    C02M.A00(i2);
                } catch (Throwable th2) {
                    th = th2;
                    i = -1804225691;
                    C02M.A00(i);
                    throw th;
                }
            } else if (iOrdinal2 == 5) {
                lifecycleRegistry = ((C134266Sa) this.A00).A03;
                state = Lifecycle.State.DESTROYED;
            }
            lifecycleRegistry.setCurrentState(state);
        }
        C02M.A00(-301769314);
    }
}
