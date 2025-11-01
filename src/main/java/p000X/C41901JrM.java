package p000X;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.JrM, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41901JrM {
    public final InterfaceC44494Kxb A00;

    public C41901JrM(InterfaceC44494Kxb interfaceC44494Kxb) {
        C24750yX.A0G(interfaceC44494Kxb, 1);
        this.A00 = interfaceC44494Kxb;
    }

    public static InterfaceC44494Kxb A00(Iterator it) {
        return ((C41901JrM) it.next()).A00;
    }

    public static List A01(InterfaceC44494Kxb interfaceC44494Kxb) {
        List listSingletonList = Collections.singletonList(new C41901JrM(interfaceC44494Kxb));
        C24750yX.A0C(listSingletonList);
        return listSingletonList;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C41901JrM) && C24750yX.areEqual(this.A00, ((C41901JrM) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("RichResponseSectionModel(content=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
