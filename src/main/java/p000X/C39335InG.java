package p000X;

import com.google.common.base.Preconditions;
import com.google.common.collect.StandardTable;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: Add missing generic type declarations: [R, C, V] */
/* renamed from: X.InG, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39335InG<C, R, V> extends StandardTable<R, C, V>.TableSet<Map.Entry<R, Map<C, V>>> {
    public final /* synthetic */ C39334InF A00;
    public final /* synthetic */ StandardTable A01;

    public C39335InG(final C39334InF this$1) {
        this.A00 = this$1;
        this.A01 = this$1.A00;
    }

    public void clear() {
        this.A01.backingMap.clear();
    }

    public boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            if (entry.getKey() != null && (entry.getValue() instanceof Map)) {
                Set setEntrySet = this.A00.A00.backingMap.entrySet();
                Preconditions.checkNotNull(setEntrySet);
                try {
                    if (setEntrySet.contains(entry)) {
                        return true;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                }
            }
        }
        return false;
    }

    public boolean isEmpty() {
        return this.A01.backingMap.isEmpty();
    }

    public Iterator iterator() {
        return new POh(new KJ7(this, 17), this.A00.A00.backingMap.keySet().iterator());
    }

    public boolean remove(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return entry.getKey() != null && (entry.getValue() instanceof Map) && this.A00.A00.backingMap.entrySet().remove(entry);
    }

    public int size() {
        return this.A00.A00.backingMap.size();
    }
}
