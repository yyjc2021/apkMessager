package com.google.common.collect;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p000X.AbstractC22353AkE;
import p000X.AbstractC29311Iu;
import p000X.AbstractC50880OgH;
import p000X.AnonymousClass001;
import p000X.C4G6;
import p000X.C4LH;
import p000X.C52557PpQ;
import p000X.C55015RXc;
import p000X.C55229Rcu;
import p000X.PNZ;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public class LinkedListMultimap extends AbstractC50880OgH implements C4LH, Serializable {
    public static final long serialVersionUID = 0;
    public transient int A00;
    public transient int A01;
    public transient PNZ A02;
    public transient PNZ A03;
    public transient Map A04;

    public LinkedListMultimap(C4G6 multimap) {
        this.A04 = new CompactHashMap(multimap.keySet().size());
        Cjy(multimap);
    }

    public static PNZ A00(PNZ pnz, LinkedListMultimap linkedListMultimap, Object obj, Object obj2) {
        PNZ pnz2 = new PNZ();
        pnz2.A04 = obj;
        pnz2.A05 = obj2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (linkedListMultimap.A02 != null) {
            if (pnz == null) {
                PNZ pnz3 = linkedListMultimap.A03;
                pnz3.getClass();
                pnz3.A00 = pnz2;
                pnz2.A02 = linkedListMultimap.A03;
                linkedListMultimap.A03 = pnz2;
                C52557PpQ c52557PpQ = (C52557PpQ) linkedListMultimap.A04.get(obj);
                if (c52557PpQ != null) {
                    c52557PpQ.A00++;
                    PNZ pnz4 = c52557PpQ.A02;
                    pnz4.A01 = pnz2;
                    pnz2.A03 = pnz4;
                    c52557PpQ.A02 = pnz2;
                }
            } else {
                C52557PpQ c52557PpQ2 = (C52557PpQ) linkedListMultimap.A04.get(obj);
                c52557PpQ2.getClass();
                c52557PpQ2.A00++;
                pnz2.A02 = pnz.A02;
                pnz2.A03 = pnz.A03;
                pnz2.A00 = pnz;
                pnz2.A01 = pnz;
                PNZ pnz5 = pnz.A03;
                if (pnz5 == null) {
                    c52557PpQ2.A01 = pnz2;
                } else {
                    pnz5.A01 = pnz2;
                }
                PNZ pnz6 = pnz.A02;
                if (pnz6 == null) {
                    linkedListMultimap.A02 = pnz2;
                } else {
                    pnz6.A00 = pnz2;
                }
                pnz.A02 = pnz2;
                pnz.A03 = pnz2;
            }
            linkedListMultimap.A01++;
            return pnz2;
        }
        linkedListMultimap.A03 = pnz2;
        linkedListMultimap.A02 = pnz2;
        Map map = linkedListMultimap.A04;
        C52557PpQ c52557PpQ3 = new C52557PpQ();
        c52557PpQ3.A01 = pnz2;
        c52557PpQ3.A02 = pnz2;
        pnz2.A03 = null;
        pnz2.A01 = null;
        c52557PpQ3.A00 = 1;
        map.put(obj, c52557PpQ3);
        linkedListMultimap.A00++;
        linkedListMultimap.A01++;
        return pnz2;
    }

    public static void A01(PNZ pnz, LinkedListMultimap linkedListMultimap) {
        PNZ pnz2 = pnz.A02;
        PNZ pnz3 = pnz.A00;
        if (pnz2 != null) {
            pnz2.A00 = pnz3;
        } else {
            linkedListMultimap.A02 = pnz3;
        }
        PNZ pnz4 = pnz.A00;
        if (pnz4 != null) {
            pnz4.A02 = pnz2;
        } else {
            linkedListMultimap.A03 = pnz2;
        }
        if (pnz.A03 == null && pnz.A01 == null) {
            C52557PpQ c52557PpQ = (C52557PpQ) linkedListMultimap.A04.remove(pnz.A04);
            c52557PpQ.getClass();
            c52557PpQ.A00 = 0;
            linkedListMultimap.A00++;
        } else {
            C52557PpQ c52557PpQ2 = (C52557PpQ) linkedListMultimap.A04.get(pnz.A04);
            c52557PpQ2.getClass();
            c52557PpQ2.A00--;
            PNZ pnz5 = pnz.A03;
            PNZ pnz6 = pnz.A01;
            if (pnz5 == null) {
                pnz6.getClass();
                c52557PpQ2.A01 = pnz6;
            } else {
                pnz5.A01 = pnz6;
            }
            PNZ pnz7 = pnz.A01;
            PNZ pnz8 = pnz.A03;
            if (pnz7 == null) {
                pnz8.getClass();
                c52557PpQ2.A02 = pnz8;
            } else {
                pnz7.A03 = pnz8;
            }
        }
        linkedListMultimap.A01--;
    }

    private void readObject(ObjectInputStream stream) throws ClassNotFoundException, IOException {
        stream.defaultReadObject();
        this.A04 = new CompactLinkedHashMap();
        int i = stream.readInt();
        for (int i2 = 0; i2 < i; i2++) {
            Cjv(stream.readObject(), stream.readObject());
        }
    }

    private void writeObject(ObjectOutputStream stream) throws IOException {
        stream.defaultWriteObject();
        stream.writeInt(this.A01);
        Iterator itA10 = AbstractC22353AkE.A10(super.AS3());
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            stream.writeObject(entryA13.getKey());
            stream.writeObject(entryA13.getValue());
        }
    }

    @Override // p000X.AbstractC50880OgH, p000X.C4G6
    public /* bridge */ /* synthetic */ Collection AS3() {
        return super.AS3();
    }

    @Override // p000X.C4G6
    public /* bridge */ /* synthetic */ Collection AWR(final Object key) {
        return new C55229Rcu(this, key);
    }

    @Override // p000X.C4LH
    /* renamed from: AWT */
    public List AWR(final Object key) {
        return new C55229Rcu(this, key);
    }

    @Override // p000X.C4G6
    /* renamed from: CoC */
    public List CoB(Object key) {
        C55015RXc c55015RXc = new C55015RXc(this, key);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        AbstractC29311Iu.A04(arrayListA0t, c55015RXc);
        List listUnmodifiableList = Collections.unmodifiableList(arrayListA0t);
        AbstractC29311Iu.A03(new C55015RXc(this, key));
        return listUnmodifiableList;
    }

    @Override // p000X.C4G6
    public /* bridge */ /* synthetic */ Collection CqK(Iterable key, Object values) {
        C55015RXc c55015RXc = new C55015RXc(this, values);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        AbstractC29311Iu.A04(arrayListA0t, c55015RXc);
        List listUnmodifiableList = Collections.unmodifiableList(arrayListA0t);
        C55015RXc c55015RXc2 = new C55015RXc(this, values);
        Iterator it = key.iterator();
        while (c55015RXc2.hasNext() && it.hasNext()) {
            c55015RXc2.next();
            c55015RXc2.set(it.next());
        }
        while (c55015RXc2.hasNext()) {
            c55015RXc2.next();
            c55015RXc2.remove();
        }
        while (it.hasNext()) {
            c55015RXc2.add(it.next());
        }
        return listUnmodifiableList;
    }

    @Override // p000X.C4G6
    public void clear() {
        this.A02 = null;
        this.A03 = null;
        this.A04.clear();
        this.A01 = 0;
        this.A00++;
    }

    @Override // p000X.C4G6
    public boolean containsKey(Object key) {
        return this.A04.containsKey(key);
    }

    @Override // p000X.AbstractC50880OgH, p000X.C4G6
    public boolean containsValue(Object value) {
        return ((List) super.values()).contains(value);
    }

    @Override // p000X.C4G6
    public int size() {
        return this.A01;
    }

    @Override // p000X.AbstractC50880OgH, p000X.C4G6
    public /* bridge */ /* synthetic */ Collection values() {
        return super.values();
    }

    public LinkedListMultimap() {
        this.A04 = new CompactHashMap(12);
    }
}
