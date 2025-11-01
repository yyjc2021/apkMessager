package com.facebook.profilo.provider.class_load;

import com.facebook.profilo.core.ProvidersRegistry;
import com.facebook.profilo.core.TraceEvents;
import com.facebook.profilo.logger.MultiBufferLogger;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
import p000X.AbstractC24870yj;
import p000X.AnonymousClass001;
import p000X.C054100n;
import p000X.C0DX;
import p000X.C18450mG;
import p000X.InterfaceC16460iL;
import redex.C$StoreFenceHelper;

/* loaded from: classes.dex */
public final class ClassLoadProvider extends AbstractC24870yj {
    public static final int A01 = ProvidersRegistry.A00.A02("class_load");
    public InterfaceC16460iL A00;

    @NeverInline
    public ClassLoadProvider() {
        super(null, null);
        MultiBufferLogger logger = getLogger();
        C054100n c054100n = new C054100n();
        c054100n.A00 = logger;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c054100n;
    }

    @Override // p000X.AbstractC24870yj
    public int getSupportedProviders() {
        return A01;
    }

    @Override // p000X.AbstractC24870yj
    public void disable() {
        int iA03 = C0DX.A03(-1042262447);
        C18450mG c18450mGA00 = C18450mG.A00();
        if (c18450mGA00 != null) {
            InterfaceC16460iL interfaceC16460iL = this.A00;
            synchronized (c18450mGA00) {
                AtomicReference atomicReference = c18450mGA00.A00;
                ArrayList arrayListA0u = AnonymousClass001.A0u(((ArrayList) atomicReference.get()).size() - 1);
                Iterator it = ((ArrayList) atomicReference.get()).iterator();
                while (it.hasNext()) {
                    InterfaceC16460iL interfaceC16460iL2 = (InterfaceC16460iL) it.next();
                    if (interfaceC16460iL2 != interfaceC16460iL) {
                        arrayListA0u.add(interfaceC16460iL2);
                    }
                }
                atomicReference.set(arrayListA0u);
                if (((ArrayList) atomicReference.get()).isEmpty()) {
                    c18450mGA00.A02();
                }
            }
        }
        C0DX.A09(-1174448314, iA03);
    }

    @Override // p000X.AbstractC24870yj
    public void enable() {
        int iA03 = C0DX.A03(849025068);
        C18450mG c18450mGA00 = C18450mG.A00();
        if (c18450mGA00 != null) {
            c18450mGA00.A04(this.A00);
        }
        C0DX.A09(-1867853427, iA03);
    }

    @Override // p000X.AbstractC24870yj
    public int getTracingProviders() {
        boolean z;
        C18450mG c18450mGA00 = C18450mG.A00();
        int i = A01;
        if (!TraceEvents.isEnabled(i) || c18450mGA00 == null) {
            return 0;
        }
        synchronized (c18450mGA00) {
            z = c18450mGA00.A01;
        }
        if (z) {
            return i;
        }
        return 0;
    }
}
