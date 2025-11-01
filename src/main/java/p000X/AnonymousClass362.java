package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.362, reason: invalid class name */
/* loaded from: classes2.dex */
public final class AnonymousClass362 extends C4HG {
    @Override // p000X.C4HG
    public /* bridge */ /* synthetic */ C1GB A00(C41681s6 c41681s6, C3d3 c3d3, Object obj) {
        InterfaceC89574Fu interfaceC89574Fu = (InterfaceC89574Fu) obj;
        C18P.A1I(interfaceC89574Fu, c3d3);
        CharSequence text = interfaceC89574Fu.getText();
        boolean z = ((C52992Xz) c3d3).A04;
        C24750yX.A0G(text, 1);
        C33B c33b = new C33B();
        c33b.A00 = text;
        c33b.A01 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c33b;
    }
}
