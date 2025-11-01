package p000X;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.KOj, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42861KOj implements InterfaceC44494Kxb {
    public final List A00;
    public final boolean A01;

    public C42861KOj(List list) {
        this.A00 = list;
        boolean z = false;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (C41901JrM.A00(it).Ar2()) {
                    z = true;
                    break;
                }
            }
        }
        this.A01 = z;
    }

    @Override // p000X.InterfaceC44494Kxb
    public String AgR() {
        return "h_scroll";
    }

    @Override // p000X.InterfaceC44494Kxb
    public boolean Ar2() {
        return this.A01;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C42861KOj) && C24750yX.areEqual(this.A00, ((C42861KOj) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("HScrollSectionContent(items=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
