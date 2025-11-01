package p000X;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
import redex.C$StoreFenceHelper;

/* renamed from: X.PRi, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51993PRi extends AbstractC55219Rcj<String> implements InterfaceC56204Ry5, RandomAccess {

    @Deprecated
    public static final InterfaceC56204Ry5 A01;
    public static final C51993PRi A02;
    public List A00;

    static {
        C51993PRi c51993PRi = new C51993PRi(false);
        c51993PRi.A00 = Collections.emptyList();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A02 = c51993PRi;
        A01 = c51993PRi;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C51993PRi() {
        super(true);
        ArrayList arrayListA0u = AnonymousClass001.A0u(10);
        this.A00 = arrayListA0u;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static String A00(Object o) {
        if (o instanceof String) {
            return (String) o;
        }
        if (!(o instanceof RKS)) {
            return new String((byte[]) o, AbstractC53354QDk.A04);
        }
        RKS rks = (RKS) o;
        Charset charset = AbstractC53354QDk.A04;
        if (rks.A02() == 0) {
            return "";
        }
        C51997PRm c51997PRm = (C51997PRm) rks;
        return AbstractC50863Ofy.A0v(charset, c51997PRm.bytes, c51997PRm.A05(), c51997PRm.A02());
    }

    @Override // p000X.InterfaceC56204Ry5
    public void A4y(RKS element) {
        A01();
        this.A00.add(element);
        ((AbstractList) this).modCount++;
    }

    @Override // p000X.InterfaceC56204Ry5
    public Object B8U(int index) {
        return this.A00.get(index);
    }

    @Override // p000X.InterfaceC56204Ry5
    public List BLn() {
        return Collections.unmodifiableList(this.A00);
    }

    @Override // p000X.InterfaceC56204Ry5
    public InterfaceC56204Ry5 BLw() {
        return super.A00 ? new C55220Rck(this) : this;
    }

    @Override // p000X.Ry9
    public /* bridge */ /* synthetic */ Ry9 Bko(int capacity) {
        if (capacity < size()) {
            throw AbstractC50863Ofy.A0f();
        }
        ArrayList arrayListA0u = AnonymousClass001.A0u(capacity);
        arrayListA0u.addAll(this.A00);
        C51993PRi c51993PRi = new C51993PRi(true);
        c51993PRi.A00 = arrayListA0u;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c51993PRi;
    }

    @Override // java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ void add(int index, Object element) {
        A01();
        this.A00.add(index, element);
        ((AbstractList) this).modCount++;
    }

    @Override // p000X.AbstractC55219Rcj, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection c) {
        return addAll(size(), c);
    }

    @Override // p000X.AbstractC55219Rcj, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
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
        if (obj instanceof RKS) {
            RKS rks = (RKS) obj;
            Charset charset = AbstractC53354QDk.A04;
            if (rks.A02() == 0) {
                str = "";
            } else {
                C51997PRm c51997PRm = (C51997PRm) rks;
                str = AbstractC50863Ofy.A0v(charset, c51997PRm.bytes, c51997PRm.A05(), c51997PRm.A02());
            }
            C51997PRm c51997PRm2 = (C51997PRm) rks;
            int iA05 = c51997PRm2.A05();
            iA01 = AbstractC53649QUt.A00.A01(c51997PRm2.bytes, iA05, c51997PRm2.A02() + iA05);
        } else {
            byte[] bArr = (byte[]) obj;
            str = new String(bArr, AbstractC53354QDk.A04);
            iA01 = AbstractC53649QUt.A00.A01(bArr, 0, bArr.length);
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

    @Override // p000X.AbstractC55219Rcj, java.util.AbstractList, java.util.List
    public boolean addAll(int index, Collection c) {
        A01();
        if (c instanceof InterfaceC56204Ry5) {
            c = ((InterfaceC56204Ry5) c).BLn();
        }
        boolean zAddAll = this.A00.addAll(index, c);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }
}
