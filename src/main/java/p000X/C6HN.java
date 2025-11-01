package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;
import com.google.common.base.Function;

/* renamed from: X.6HN, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6HN implements Function {
    public static final C6HN A00 = new C6HN();

    @Override // com.google.common.base.Function
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        InterfaceC22329Ajq interfaceC22329Ajq = (InterfaceC22329Ajq) obj;
        if (!(interfaceC22329Ajq instanceof C181488gO)) {
            return interfaceC22329Ajq.toString();
        }
        C181488gO c181488gO = (C181488gO) interfaceC22329Ajq;
        return c181488gO == null ? StrictModeDI.empty : AbstractC10760Rg.A0a("RowMessageItem{message=", C4IA.A02(c181488gO.A03), '}');
    }
}
