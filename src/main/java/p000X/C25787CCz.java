package p000X;

import java.util.List;

/* renamed from: X.CCz, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25787CCz extends AbstractC41993JtO {
    public L02 A00;

    @Override // p000X.AbstractC41993JtO
    public void A07(C118825ig c118825ig) {
        C28294DTo c28294DTo;
        L02 l02 = this.A00;
        List listA00 = JG7.A00(l02, 36);
        C24750yX.A0C(listA00);
        String string = l02.getString(40);
        String string2 = l02.getString(38);
        String string3 = l02.getString(41);
        String string4 = l02.getString(44);
        String string5 = l02.getString(46);
        String string6 = l02.getString(45);
        if (string == null || string2 == null || (c28294DTo = (C28294DTo) AbstractC42032JuC.A01(c118825ig).A00(C28294DTo.class)) == null) {
            return;
        }
        c28294DTo.A01.DJM(string, string2, string3, listA00);
        if (string4 == null || string5 == null || string6 == null) {
            return;
        }
        c28294DTo.A00.DJL(string4, string5, string6);
    }
}
