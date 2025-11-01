package p000X;

import com.google.common.base.Preconditions;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: X.7MR */
/* loaded from: classes4.dex */
public final class C7MR extends AbstractC50880OgH implements C4LH {
    public InterfaceC163327kG A00;
    public C4G6 A01;

    @Override // p000X.AbstractC50880OgH
    public InterfaceC83833ut A09() {
        return this.A01.Bd1();
    }

    @Override // p000X.AbstractC50880OgH
    public Collection A0A() {
        return new C50894OgW(this);
    }

    @Override // p000X.AbstractC50880OgH
    public Collection A0B() {
        Collection collectionAS3 = this.A01.AS3();
        InterfaceC163327kG interfaceC163327kG = this.A00;
        Preconditions.checkNotNull(interfaceC163327kG);
        return new C36721iF(new C54617RDz(interfaceC163327kG, 4), collectionAS3);
    }

    @Override // p000X.AbstractC50880OgH
    public Iterator A0C() {
        Iterator it = this.A01.AS3().iterator();
        InterfaceC163327kG interfaceC163327kG = this.A00;
        Preconditions.checkNotNull(interfaceC163327kG);
        return new C62842ss(new C51006OiQ(interfaceC163327kG, 2), it, 0);
    }

    @Override // p000X.AbstractC50880OgH
    public Map A0E() {
        return new C1284363e(new InterfaceC163327kG() { // from class: X.O4P
            @Override // p000X.InterfaceC163327kG
            public final Object DFl(Object obj, Object obj2) {
                InterfaceC163327kG interfaceC163327kG = this.A00.A00;
                Preconditions.checkNotNull(interfaceC163327kG);
                return AbstractC29301Ir.A04(new O46(obj, interfaceC163327kG, 9), (List) ((Collection) obj2));
            }
        }, this.A01.AA8());
    }

    @Override // p000X.AbstractC50880OgH
    public Set A0F() {
        return this.A01.keySet();
    }

    @Override // p000X.C4G6
    /* renamed from: AWT */
    public List AWR(Object key) {
        List list = (List) this.A01.AWR(key);
        InterfaceC163327kG interfaceC163327kG = this.A00;
        Preconditions.checkNotNull(interfaceC163327kG);
        return AbstractC29301Ir.A04(new O46(key, interfaceC163327kG, 9), list);
    }

    @Override // p000X.AbstractC50880OgH, p000X.C4G6
    public void Cjv(Object key, Object value) {
        throw AnonymousClass001.A0p();
    }

    @Override // p000X.AbstractC50880OgH, p000X.C4G6
    public void Cjx(Iterable key, Object values) {
        throw AnonymousClass001.A0p();
    }

    @Override // p000X.C4G6
    /* renamed from: CoC */
    public List CoB(Object key) {
        List list = (List) this.A01.CoB(key);
        InterfaceC163327kG interfaceC163327kG = this.A00;
        Preconditions.checkNotNull(interfaceC163327kG);
        return AbstractC29301Ir.A04(new O46(key, interfaceC163327kG, 9), list);
    }

    @Override // p000X.C4G6
    public /* bridge */ /* synthetic */ Collection CqK(Iterable key, Object values) {
        throw AnonymousClass001.A0p();
    }

    @Override // p000X.C4G6
    public void clear() {
        this.A01.clear();
    }

    @Override // p000X.C4G6
    public boolean containsKey(Object key) {
        return this.A01.containsKey(key);
    }

    @Override // p000X.AbstractC50880OgH, p000X.C4G6
    public boolean isEmpty() {
        return this.A01.isEmpty();
    }

    @Override // p000X.AbstractC50880OgH, p000X.C4G6
    public boolean remove(Object key, Object value) {
        return AWR(key).remove(value);
    }

    @Override // p000X.C4G6
    public int size() {
        return this.A01.size();
    }
}
