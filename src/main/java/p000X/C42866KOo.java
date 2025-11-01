package p000X;

import java.util.List;

/* renamed from: X.KOo */
/* loaded from: classes8.dex */
public final class C42866KOo implements InterfaceC44494Kxb {
    public final List A00;
    public final List A01;
    public final C41767JnC A02;
    public final String A03;
    public final String A04;
    public final boolean A05;

    /* JADX WARN: Removed duplicated region for block: B:15:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C42866KOo(C41767JnC c41767JnC, String str, String str2, List list, List list2) {
        boolean z;
        C24750yX.A0G(str2, 4);
        this.A03 = str;
        this.A02 = c41767JnC;
        this.A01 = list;
        this.A04 = str2;
        this.A00 = list2;
        if (c41767JnC == null) {
            z = list2 != null;
        }
        this.A05 = z;
    }

    @Override // p000X.InterfaceC44494Kxb
    public String AgR() {
        return AbstractC93724aA.A00(200);
    }

    @Override // p000X.InterfaceC44494Kxb
    public boolean Ar2() {
        return this.A05;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C42866KOo) {
                C42866KOo c42866KOo = (C42866KOo) obj;
                if (!C24750yX.areEqual(this.A03, c42866KOo.A03) || !C24750yX.areEqual(this.A02, c42866KOo.A02) || !C24750yX.areEqual(this.A01, c42866KOo.A01) || !C24750yX.areEqual(this.A04, c42866KOo.A04) || !C24750yX.areEqual(this.A00, c42866KOo.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass001.A04(this.A04, AnonymousClass002.A03(this.A01, ((C18P.A05(this.A03) * 31) + AnonymousClass001.A00(this.A02)) * 31)) + AbstractC93734aB.A02(this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("SearchResultSectionContent(queryUrl=");
        sbA0k.append(this.A03);
        sbA0k.append(", queryFavIcon=");
        sbA0k.append(this.A02);
        sbA0k.append(", sources=");
        sbA0k.append(this.A01);
        sbA0k.append(AbstractC22351AkC.A00(217));
        sbA0k.append(this.A04);
        sbA0k.append(AbstractC22351AkC.A00(206));
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
