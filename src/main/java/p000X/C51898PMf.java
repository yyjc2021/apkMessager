package p000X;

import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* renamed from: X.PMf */
/* loaded from: classes10.dex */
public final class C51898PMf extends AbstractC55230Rcw {
    public final /* synthetic */ C55223Rcn A00;

    public C51898PMf(C55223Rcn c55223Rcn) {
        this.A00 = c55223Rcn;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.A00.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        Set setEntrySet = this.A00.A02.entrySet();
        if (setEntrySet == null) {
            throw null;
        }
        try {
            return setEntrySet.contains(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.A00.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new RXE(this.A00);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        if (!contains(obj)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        entry.getClass();
        AbstractC51893PMa abstractC51893PMa = this.A00.A03;
        Object key = entry.getKey();
        Map map = abstractC51893PMa.A01;
        Object objRemove = null;
        if (map == null) {
            throw null;
        }
        try {
            objRemove = map.remove(key);
        } catch (ClassCastException | NullPointerException unused) {
        }
        Collection collection = (Collection) objRemove;
        if (collection == null) {
            return true;
        }
        int size = collection.size();
        collection.clear();
        abstractC51893PMa.A00 -= size;
        return true;
    }

    @Override // p000X.AbstractC55230Rcw, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        try {
            if (collection != null) {
                return AbstractC53270Q9w.A00(collection, this);
            }
            throw null;
        } catch (UnsupportedOperationException unused) {
            Iterator it = collection.iterator();
            boolean zRemove = false;
            while (it.hasNext()) {
                zRemove |= remove(it.next());
            }
            return zRemove;
        }
    }

    @Override // p000X.AbstractC55230Rcw, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        int i;
        try {
            if (collection != null) {
                return super.retainAll(collection);
            }
            throw null;
        } catch (UnsupportedOperationException unused) {
            int size = collection.size();
            if (size >= 3) {
                i = size < 1073741824 ? (int) ((size / 0.75f) + 1.0f) : Integer.MAX_VALUE;
            } else {
                if (size < 0) {
                    StringBuilder sbA0l = AnonymousClass001.A0l("expectedSize".length() + 40);
                    sbA0l.append("expectedSize");
                    sbA0l.append(" cannot be negative but was: ");
                    sbA0l.append(size);
                    throw C18O.A0R(sbA0l);
                }
                i = size + 1;
            }
            HashSet hashSet = new HashSet(i);
            for (Object obj : collection) {
                if (contains(obj) && (obj instanceof Map.Entry)) {
                    hashSet.add(((Map.Entry) obj).getKey());
                }
            }
            AbstractC51893PMa abstractC51893PMa = this.A00.A03;
            Set c51897PMe = ((AbstractC54599RDg) abstractC51893PMa).A01;
            if (c51897PMe == null) {
                c51897PMe = new C51897PMe(abstractC51893PMa, abstractC51893PMa.A01);
                ((AbstractC54599RDg) abstractC51893PMa).A01 = c51897PMe;
            }
            return c51897PMe.retainAll(hashSet);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.A00.size();
    }

    public C51898PMf() {
    }
}
