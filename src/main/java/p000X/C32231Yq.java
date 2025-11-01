package p000X;

import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* renamed from: X.1Yq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C32231Yq {
    public Bundle A01;
    public boolean A02;
    public boolean A03;
    public final InterfaceC09720Mh A05;
    public final Function0 A07;
    public final C32241Yr A06 = new C32241Yr();
    public final Map A04 = new LinkedHashMap();
    public boolean A00 = true;

    public C32231Yq(InterfaceC09720Mh interfaceC09720Mh, Function0 function0) {
        this.A05 = interfaceC09720Mh;
        this.A07 = function0;
    }

    public final Bundle A00(String str) {
        Bundle bundle;
        if (!this.A03) {
            throw AnonymousClass001.A0P("You can 'consumeRestoredStateForKey' only after the corresponding component has moved to the 'CREATED' state");
        }
        Bundle bundle2 = this.A01;
        if (bundle2 == null) {
            return null;
        }
        if (bundle2.containsKey(str)) {
            bundle = bundle2.getBundle(str);
            if (bundle == null) {
                AbstractC52910PvY.A00(str);
                throw C0RU.createAndThrow();
            }
        } else {
            bundle = null;
        }
        bundle2.remove(str);
        if (bundle2.isEmpty()) {
            this.A01 = null;
        }
        return bundle;
    }

    public final C0RI A01() {
        C0RI c0ri;
        synchronized (this.A06) {
            Iterator it = this.A04.entrySet().iterator();
            do {
                c0ri = null;
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entryA13 = AnonymousClass001.A13(it);
                String strA0j = AnonymousClass001.A0j(entryA13);
                C0RI c0ri2 = (C0RI) entryA13.getValue();
                if (C24750yX.areEqual(strA0j, "androidx.lifecycle.internal.SavedStateHandlesProvider")) {
                    c0ri = c0ri2;
                }
            } while (c0ri == null);
        }
        return c0ri;
    }

    public final void A02() {
        InterfaceC09720Mh interfaceC09720Mh = this.A05;
        if (interfaceC09720Mh.getLifecycle().getCurrentState() != Lifecycle.State.INITIALIZED) {
            throw AnonymousClass001.A0P("Restarter must be created only during owner's initialization stage");
        }
        if (this.A02) {
            throw AnonymousClass001.A0P("SavedStateRegistry was already attached.");
        }
        this.A07.invoke();
        interfaceC09720Mh.getLifecycle().addObserver(new LifecycleEventObserver() { // from class: X.2tR
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                boolean z;
                C32231Yq c32231Yq = this.A00;
                C24750yX.A0G(event, 2);
                if (event == Lifecycle.Event.ON_START) {
                    z = true;
                } else if (event != Lifecycle.Event.ON_STOP) {
                    return;
                } else {
                    z = false;
                }
                c32231Yq.A00 = z;
            }
        });
        this.A02 = true;
    }

    public final void A03(Bundle bundle) {
        if (!this.A02) {
            A02();
        }
        InterfaceC09720Mh interfaceC09720Mh = this.A05;
        if (interfaceC09720Mh.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("performRestore cannot be called when owner is ");
            throw AnonymousClass001.A0P(AnonymousClass001.A0b(interfaceC09720Mh.getLifecycle().getCurrentState(), sbA0k));
        }
        if (this.A03) {
            throw AnonymousClass001.A0P("SavedStateRegistry was already restored.");
        }
        Bundle bundle2 = null;
        if (bundle != null && bundle.containsKey("androidx.lifecycle.BundlableSavedStateRegistry.key") && (bundle2 = bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key")) == null) {
            AbstractC52910PvY.A00("androidx.lifecycle.BundlableSavedStateRegistry.key");
            throw C0RU.createAndThrow();
        }
        this.A01 = bundle2;
        this.A03 = true;
    }

    public final void A04(Bundle bundle) {
        Bundle bundleA00 = AbstractC071909t.A00((C03R[]) Arrays.copyOf(new C03R[0], 0));
        C24750yX.A0G(bundleA00, 0);
        Bundle bundle2 = this.A01;
        if (bundle2 != null) {
            bundleA00.putAll(bundle2);
        }
        synchronized (this.A06) {
            for (Map.Entry entry : this.A04.entrySet()) {
                String str = (String) entry.getKey();
                Bundle bundleSaveState = ((C0RI) entry.getValue()).saveState();
                C24750yX.A0G(str, 1);
                C24750yX.A0G(bundleSaveState, 2);
                bundleA00.putBundle(str, bundleSaveState);
            }
        }
        if (bundleA00.isEmpty()) {
            return;
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundleA00);
    }

    public final void A05(C0RI c0ri, String str) {
        synchronized (this.A06) {
            Map map = this.A04;
            if (map.containsKey(str)) {
                throw AnonymousClass001.A0L("SavedStateProvider with the given key is already registered");
            }
            map.put(str, c0ri);
        }
    }

    public final void A06(String str) {
        synchronized (this.A06) {
            this.A04.remove(str);
        }
    }

    public final boolean A07() {
        return this.A00;
    }
}
