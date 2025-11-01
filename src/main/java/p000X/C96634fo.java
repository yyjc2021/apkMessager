package p000X;

import java.util.LinkedList;

/* renamed from: X.4fo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C96634fo extends LinkedList<Runnable> {
    public InterfaceC162167iI mFixer;

    @Override // java.util.LinkedList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.Deque, java.util.Queue
    public /* bridge */ /* synthetic */ boolean add(Object obj) {
        InterfaceC162167iI interfaceC162167iI;
        Runnable runnable = (Runnable) obj;
        if (runnable == null || (interfaceC162167iI = this.mFixer) == null) {
            return true;
        }
        interfaceC162167iI.CkQ(runnable);
        return true;
    }
}
