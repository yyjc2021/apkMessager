package p000X;

import java.util.List;

/* renamed from: X.9qu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C206549qu {
    public final List A00;

    public C206549qu(InterfaceC21905AcP... interfaceC21905AcPArr) {
        List listA0C = AbstractC061004r.A0C(interfaceC21905AcPArr);
        this.A00 = listA0C;
        if (listA0C.isEmpty()) {
            throw AnonymousClass001.A0P("Expect at least 1 provider");
        }
    }
}
