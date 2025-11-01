package p000X;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.KOi, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42860KOi implements InterfaceC44494Kxb {
    public final C40937JYr A00;
    public final boolean A01;

    public C42860KOi(C40937JYr c40937JYr) {
        this.A00 = c40937JYr;
        List list = c40937JYr.A01;
        boolean z = false;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (it.next() instanceof C155057Ma) {
                    z = true;
                    break;
                }
            }
        }
        this.A01 = z;
    }

    @Override // p000X.InterfaceC44494Kxb
    public String AgR() {
        return "markdown";
    }

    @Override // p000X.InterfaceC44494Kxb
    public boolean Ar2() {
        return this.A01;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C42860KOi) && C24750yX.areEqual(this.A00, ((C42860KOi) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("GenAiMarkdownSectionContent(richTextParams=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
