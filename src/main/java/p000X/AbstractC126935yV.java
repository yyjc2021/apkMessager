package p000X;

import java.util.Collection;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* renamed from: X.5yV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC126935yV {
    public static final Object A00(Collection collection, InterfaceC09350Kg interfaceC09350Kg) {
        if (collection.isEmpty()) {
            return C17700kr.A00;
        }
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = C126945yW.A01;
        return new C126945yW((C4BV[]) collection.toArray(new C4BV[0])).A00(interfaceC09350Kg);
    }
}
