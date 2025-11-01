package p000X;

import java.util.List;

/* renamed from: X.8sp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC187938sp extends C44n {
    public final String A00;
    public final List A01 = AnonymousClass001.A0t();

    public AbstractC187938sp(String str) {
        this.A00 = str;
    }

    @Override // p000X.C44n
    public Iterable A00() {
        return AbstractC88604Ay.A00(AbstractC53412Zr.A01(new C187268rU(this, 0), this.A01));
    }

    @Override // p000X.C44n
    public String A01() {
        List<C44n> list = this.A01;
        if (list.isEmpty()) {
            return "";
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("(");
        boolean z = true;
        for (C44n c44n : list) {
            if (!z) {
                sbA0k.append(" ");
                sbA0k.append(this.A00);
                sbA0k.append(" ");
            }
            sbA0k.append(c44n.A01());
            z = false;
        }
        return AnonymousClass001.A0e(")", sbA0k);
    }

    @Override // p000X.C44n
    public String[] A02() {
        return (String[]) AbstractC53412Zr.A0E(A00());
    }

    public void A03(C44n c44n) {
        this.A01.add(c44n);
    }
}
