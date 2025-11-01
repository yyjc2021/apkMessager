package p000X;

/* renamed from: X.Mdm, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C47180Mdm {
    public C47180Mdm() {
        L8G l8g = (L8G) ECI.A0u(131324);
        String strA00 = AbstractC76793hO.A00(352);
        C3lQ c3lQA09 = l8g.A09(strA00);
        if (c3lQA09 == null) {
            C18960nH.A0D(L8G.class, "Invalid sound type! %s", strA00);
        } else if (c3lQA09 instanceof M1P) {
            ((M1P) c3lQA09).A02.A00();
        }
    }
}
