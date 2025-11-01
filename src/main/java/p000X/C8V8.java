package p000X;

import com.google.common.collect.ImmutableList;
import java.util.Iterator;

/* renamed from: X.8V8, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8V8 implements InterfaceC182638if {
    public C200169dS A00;
    public ImmutableList A01;
    public ImmutableList A02;
    public boolean A03;
    public boolean A04;
    public static final ImmutableList A06 = ImmutableList.m412of((Object) CKU.A05, (Object) CKU.A04);
    public static final ImmutableList A05 = ImmutableList.m416of((Object) CKU.A0F, (Object) CKU.A08, (Object) CKU.A06, (Object) CKU.A0B, (Object) CKU.A07, (Object) CKU.A03);

    public final C200169dS A00(CKU cku) {
        C24750yX.A0G(cku, 0);
        C200169dS c200169dS = this.A00;
        Object obj = null;
        if (c200169dS != null && c200169dS.A00 == cku) {
            return null;
        }
        Iterator<E> it = this.A01.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (cku == ((C200169dS) next).A00) {
                obj = next;
                break;
            }
        }
        return (C200169dS) obj;
    }

    @Override // p000X.InterfaceC182638if
    public ImmutableList AnY() {
        ImmutableList.Builder builder = ImmutableList.builder();
        C4GG c4ggA0e = C18N.A0e(this.A02);
        while (c4ggA0e.hasNext()) {
            CKU cku = (CKU) c4ggA0e.next();
            C24750yX.A0F(cku);
            C200169dS c200169dSA00 = A00(cku);
            if (c200169dSA00 != null) {
                builder.add((Object) c200169dSA00.A02);
            }
        }
        return C1C4.A01(builder);
    }

    @Override // p000X.InterfaceC182638if
    public CharSequence Axk() {
        C200169dS c200169dS = this.A00;
        if (c200169dS != null) {
            return c200169dS.A02;
        }
        return null;
    }
}
