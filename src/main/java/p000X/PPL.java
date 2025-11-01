package p000X;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class PPL extends AbstractC55217Rch<String> implements InterfaceC56203Ry4, RandomAccess {

    @Deprecated
    public static final InterfaceC56203Ry4 A01;
    public static final PPL A02;
    public List A00;

    static {
        PPL ppl = new PPL(false);
        ppl.A00 = Collections.emptyList();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A02 = ppl;
        A01 = ppl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PPL() {
        super(true);
        ArrayList arrayListA0u = AnonymousClass001.A0u(10);
        this.A00 = arrayListA0u;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static String A00(Object o) {
        if (o instanceof String) {
            return (String) o;
        }
        if (!(o instanceof RKR)) {
            return new String((byte[]) o, AbstractC53353QDj.A04);
        }
        RKR rkr = (RKR) o;
        Charset charset = AbstractC53353QDj.A04;
        if (rkr.A02() == 0) {
            return "";
        }
        PPP ppp = (PPP) rkr;
        return AbstractC50863Ofy.A0v(charset, ppp.bytes, ppp.A05(), ppp.A02());
    }

    @Override // p000X.InterfaceC56203Ry4
    public void A4x(RKR element) {
        A01();
        this.A00.add(element);
        ((AbstractList) this).modCount++;
    }

    @Override // p000X.InterfaceC56203Ry4
    public Object B8U(int index) {
        return this.A00.get(index);
    }

    @Override // p000X.InterfaceC56203Ry4
    public List BLn() {
        return Collections.unmodifiableList(this.A00);
    }

    @Override // p000X.InterfaceC56203Ry4
    public InterfaceC56203Ry4 BLv() {
        return super.A00 ? new C55218Rci(this) : this;
    }

    @Override // p000X.Ry8
    public /* bridge */ /* synthetic */ Ry8 Bkn(int capacity) {
        if (capacity < size()) {
            throw AbstractC50863Ofy.A0f();
        }
        ArrayList arrayListA0u = AnonymousClass001.A0u(capacity);
        arrayListA0u.addAll(this.A00);
        PPL ppl = new PPL(true);
        ppl.A00 = arrayListA0u;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ppl;
    }

    @Override // java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ void add(int index, Object element) {
        A01();
        this.A00.add(index, element);
        ((AbstractList) this).modCount++;
    }

    @Override // p000X.AbstractC55217Rch, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection c) {
        return addAll(size(), c);
    }

    @Override // p000X.AbstractC55217Rch, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        A01();
        this.A00.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ Object get(int index) {
        String str;
        int iA01;
        List list = this.A00;
        Object obj = list.get(index);
        if (obj instanceof String) {
            return obj;
        }
        if (obj instanceof RKR) {
            RKR rkr = (RKR) obj;
            Charset charset = AbstractC53353QDj.A04;
            if (rkr.A02() == 0) {
                str = "";
            } else {
                PPP ppp = (PPP) rkr;
                str = AbstractC50863Ofy.A0v(charset, ppp.bytes, ppp.A05(), ppp.A02());
            }
            PPP ppp2 = (PPP) rkr;
            int iA05 = ppp2.A05();
            iA01 = AbstractC53647QUr.A00.A01(ppp2.bytes, iA05, ppp2.A02() + iA05);
        } else {
            byte[] bArr = (byte[]) obj;
            str = new String(bArr, AbstractC53353QDj.A04);
            iA01 = AbstractC53647QUr.A00.A01(bArr, 0, bArr.length);
        }
        if (iA01 == 0) {
            list.set(index, str);
        }
        return str;
    }

    @Override // java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ Object remove(int index) {
        A01();
        Object objRemove = this.A00.remove(index);
        ((AbstractList) this).modCount++;
        return A00(objRemove);
    }

    @Override // java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ Object set(int index, Object s) {
        A01();
        return A00(this.A00.set(index, s));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.A00.size();
    }

    @Override // p000X.AbstractC55217Rch, java.util.AbstractList, java.util.List
    public boolean addAll(int index, Collection c) {
        A01();
        if (c instanceof InterfaceC56203Ry4) {
            c = ((InterfaceC56203Ry4) c).BLn();
        }
        boolean zAddAll = this.A00.addAll(index, c);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }
}
