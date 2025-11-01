package p000X;

import java.util.Comparator;

/* renamed from: X.2Th, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C52272Th implements Comparator {
    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        Runnable runnable = (Runnable) obj;
        Runnable runnable2 = (Runnable) obj2;
        return (runnable2 instanceof C74763bj ? ((C74763bj) runnable2).A00 : C0RG.A01).intValue() - (runnable instanceof C74763bj ? ((C74763bj) runnable).A00 : C0RG.A01).intValue();
    }
}
