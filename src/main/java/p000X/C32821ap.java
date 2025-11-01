package p000X;

import java.util.Iterator;

/* renamed from: X.1ap, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C32821ap implements Iterator {
    public int A00 = 0;
    public final /* synthetic */ C1Ct A01;

    public C32821ap(C1Ct c1Ct) {
        this.A01 = c1Ct;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.A00 < 4;
    }

    @Override // java.util.Iterator
    public Object next() {
        String str;
        int i = this.A00;
        this.A00 = i + 1;
        if (i == 0) {
            return this.A01.A0B;
        }
        if (i == 1) {
            C1FR c1fr = ((C1FN) this.A01.A05.get()).A00;
            C1FR.A00(c1fr);
            AbstractC63072tH abstractC63072tH = (AbstractC63072tH) c1fr.A01.get();
            if (abstractC63072tH != null) {
                return abstractC63072tH.A03;
            }
            return null;
        }
        if (i == 2) {
            C1FR c1fr2 = ((C1FN) this.A01.A05.get()).A00;
            C1FR.A00(c1fr2);
            AbstractC63072tH abstractC63072tH2 = (AbstractC63072tH) c1fr2.A01.get();
            if (abstractC63072tH2 != null) {
                return abstractC63072tH2.A04;
            }
            return null;
        }
        if (i != 3) {
            throw new IllegalStateException();
        }
        C1FR c1fr3 = ((C1FN) this.A01.A05.get()).A00;
        Object obj = null;
        C1FR.A00(c1fr3);
        if (c1fr3.A01.get() != null) {
            obj = AbstractC63072tH.A05.get();
            str = obj == null ? "FRSC English strings not loaded" : "No FRSC language pack loader";
            return obj;
        }
        C18960nH.A0G("FrscLanguagePackLoader", str);
        return obj;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw AnonymousClass001.A0p();
    }
}
