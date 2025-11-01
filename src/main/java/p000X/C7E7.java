package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import com.google.common.collect.ImmutableList;

/* renamed from: X.7E7, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C7E7 extends C44n {
    public ImmutableList A00;
    public String A01;

    @Override // p000X.C44n
    public Iterable A00() {
        return AbstractC88604Ay.A00(AbstractC53412Zr.A01(new ECW(this, 1), this.A00));
    }

    @Override // p000X.C44n
    public String A01() {
        ImmutableList immutableList = this.A00;
        if (immutableList.isEmpty()) {
            return "";
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(StringFormatUtil.formatStrLocaleSafe("%1$s = CASE ", this.A01));
        C4GG it = immutableList.iterator();
        while (it.hasNext()) {
            sbA0k.append(((C44n) it.next()).A01());
            sbA0k.append(" ");
        }
        return AnonymousClass001.A0e("END", sbA0k);
    }

    @Override // p000X.C44n
    public String[] A02() {
        throw C0RU.createAndThrow();
    }
}
