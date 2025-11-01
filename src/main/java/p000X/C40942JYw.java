package p000X;

import java.util.List;
import kotlin.jvm.functions.Function2;

/* renamed from: X.JYw, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40942JYw {
    public final String A00;
    public final List A01;
    public final Function2 A02;

    public C40942JYw(String str, List list, Function2 function2) {
        C24750yX.A0G(list, 2);
        this.A00 = str;
        this.A01 = list;
        this.A02 = function2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40942JYw) {
                C40942JYw c40942JYw = (C40942JYw) obj;
                if (!C24750yX.areEqual(this.A00, c40942JYw.A00) || !C24750yX.areEqual(this.A01, c40942JYw.A01) || !C24750yX.areEqual(this.A02, c40942JYw.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A02, AnonymousClass002.A03(this.A01, AbstractC93734aB.A03(this.A00)));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Entry(name=");
        sbA0k.append(this.A00);
        sbA0k.append(", data=");
        sbA0k.append(this.A01);
        sbA0k.append(", updateFunction=");
        return AnonymousClass001.A0a(this.A02, sbA0k);
    }
}
