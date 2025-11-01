package p000X;

import kotlin.jvm.functions.Function2;

/* renamed from: X.U4f, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C60019U4f extends C0RQ implements Function2 {
    public static final C60019U4f A00 = new C60019U4f();

    public C60019U4f() {
        super(2);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        C58572TUr c58572TUr = (C58572TUr) obj2;
        C59567Tsa c59567Tsa = ((C58572TUr) obj).A05;
        TS6 ts6 = T9h.A0b;
        C59940U1e c59940U1e = C59940U1e.A00;
        Object objA04 = c59567Tsa.A03.A04(ts6);
        if (objA04 == null) {
            objA04 = c59940U1e.invoke();
        }
        float fA00 = C18N.A00(objA04);
        C59567Tsa c59567Tsa2 = c58572TUr.A05;
        C59941U1f c59941U1f = C59941U1f.A00;
        Object objA042 = c59567Tsa2.A03.A04(ts6);
        if (objA042 == null) {
            objA042 = c59941U1f.invoke();
        }
        return Integer.valueOf(Float.compare(fA00, C18N.A00(objA042)));
    }
}
