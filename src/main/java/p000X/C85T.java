package p000X;

import com.google.common.collect.ImmutableList;

/* renamed from: X.85T, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C85T implements InterfaceC182638if {
    public C85S A00;
    public boolean A01;

    public final String A00() {
        ImmutableList immutableListA0x = AbstractC165607oQ.A0x(this.A00, C194309Ew.class, -542637258, -181161831);
        if (immutableListA0x.size() != 1 || AbstractC165607oQ.A0G(immutableListA0x, 0).A0t(-838105677) == null) {
            return null;
        }
        return AbstractC165607oQ.A0G(immutableListA0x, 0).A0t(-838105677);
    }

    @Override // p000X.InterfaceC182638if
    public ImmutableList AnY() {
        HT4 ht4A0J = C18N.A0J(this.A00, C194299Ev.class, -352182680, 1390744644);
        if (ht4A0J != null) {
            ImmutableList immutableListA0x = AbstractC165607oQ.A0x(ht4A0J, C194279Et.class, 549074779, -255963579);
            if (!immutableListA0x.isEmpty()) {
                String strA0k = ((HT4) AbstractC12100Xa.A0U(immutableListA0x)).A0k();
                ImmutableList immutableListM410of = strA0k == null ? ImmutableList.m410of() : ImmutableList.m411of((Object) strA0k);
                C24750yX.A0F(immutableListM410of);
                return immutableListM410of;
            }
        }
        return C18N.A0c();
    }

    @Override // p000X.InterfaceC182638if
    public CharSequence Axk() {
        HT4 ht4;
        String strA0k;
        HT4 ht4A0J = C18N.A0J(this.A00, C194299Ev.class, -352182680, 1390744644);
        if (ht4A0J == null || (ht4 = (HT4) ht4A0J.A0Q(C194289Eu.class, -1800624606)) == null || (strA0k = ht4.A0k()) == null || strA0k.length() == 0) {
            return null;
        }
        return strA0k;
    }
}
