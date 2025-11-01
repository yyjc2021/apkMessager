package p000X;

import java.util.List;

/* renamed from: X.6lw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C142726lw extends C0JW implements InterfaceC21909AcT {
    public final List A00;

    public C142726lw(List list) {
        this.A00 = list;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C142726lw) && C24750yX.areEqual(this.A00, ((C142726lw) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("RichResponseXmaCustomTemplateProps(sectionProps=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
