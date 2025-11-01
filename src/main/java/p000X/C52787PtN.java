package p000X;

import java.util.Iterator;

/* renamed from: X.PtN, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52787PtN {
    public PfR A00;
    public C54044Qmv A01;
    public C53778Qax A02;
    public InterfaceC55941Rss A03;
    public Iterator A04;
    public boolean A05;

    public final void A00(PfR pfR, int i) {
        Iterator it;
        this.A00 = pfR;
        C53778Qax c53778QaxA07 = this.A01.A07(pfR, i);
        this.A02 = c53778QaxA07;
        if (c53778QaxA07 == null) {
            throw AnonymousClass001.A0L("Requested Track is not available");
        }
        Iterator itA1E = AbstractC50864Ofz.A1E(c53778QaxA07.A05);
        this.A04 = itA1E;
        InterfaceC55941Rss interfaceC55941Rss = null;
        if (itA1E != null && itA1E.hasNext() && (it = this.A04) != null) {
            interfaceC55941Rss = (InterfaceC55941Rss) it.next();
        }
        this.A03 = interfaceC55941Rss;
    }
}
