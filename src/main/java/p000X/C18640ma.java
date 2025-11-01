package p000X;

import android.app.Application;
import android.content.Context;
import androidx.lifecycle.AtomicReference$$ExternalSyntheticBackportWithForwarding0;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.0ma */
/* loaded from: classes.dex */
public final class C18640ma {
    public final AtomicReference A00 = new AtomicReference();

    public Object A00(Context context, InterfaceC18630mZ interfaceC18630mZ) {
        AtomicReference atomicReference = this.A00;
        Object obj = atomicReference.get();
        if (obj != null) {
            return obj;
        }
        if (!(context instanceof Application)) {
            context = context.getApplicationContext();
        }
        Object objCreate = interfaceC18630mZ.create(context);
        if (AtomicReference$$ExternalSyntheticBackportWithForwarding0.m44m(atomicReference, null, objCreate)) {
            return objCreate;
        }
        Object obj2 = atomicReference.get();
        AnonymousClass066.A00(obj2);
        return obj2;
    }

    @NeverInline
    public Object A01(InterfaceC18620mY interfaceC18620mY) {
        AtomicReference atomicReference = this.A00;
        Object obj = atomicReference.get();
        if (obj != null) {
            return obj;
        }
        Object objAJB = interfaceC18620mY.AJB();
        if (AtomicReference$$ExternalSyntheticBackportWithForwarding0.m44m(atomicReference, null, objAJB)) {
            return objAJB;
        }
        Object obj2 = atomicReference.get();
        AnonymousClass066.A00(obj2);
        return obj2;
    }
}
