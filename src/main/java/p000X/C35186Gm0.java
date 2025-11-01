package p000X;

import android.content.Context;
import com.google.common.collect.ImmutableMap;

/* renamed from: X.Gm0 */
/* loaded from: classes7.dex */
public final class C35186Gm0 implements InterfaceC36390HQp {
    public C1Ae A00;
    public ImmutableMap A01;

    @Override // p000X.InterfaceC36390HQp
    public void ATO(GAB gab, ImmutableMap immutableMap) {
        this.A01 = immutableMap;
        gab.A00();
    }

    @Override // p000X.InterfaceC36390HQp
    public String AjE() {
        Context context = (Context) AbstractC93744aC.A0f(this.A00, 66026);
        String strA1A = AbstractC165607oQ.A1A(this.A01, "date_name");
        String string = (strA1A == null || strA1A.length() == 0) ? context.getString(2132023105) : C18O.A0f(context, strA1A, 2132023104);
        C24750yX.A0C(string);
        return string;
    }

    @Override // p000X.InterfaceC36390HQp
    public C58472je B9P() {
        C58472je c58472jeA0H = AbstractC22352AkD.A0H(90);
        String strA1A = AbstractC165607oQ.A1A(this.A01, "date_name");
        if (strA1A != null) {
            c58472jeA0H.A0A("date_name", strA1A);
        }
        return c58472jeA0H;
    }

    @Override // p000X.InterfaceC36390HQp
    public String B9Q() {
        Context context = (Context) AbstractC93744aC.A0f(this.A00, 66026);
        String strA1A = AbstractC165607oQ.A1A(this.A01, "sharer_name");
        String string = (strA1A == null || strA1A.length() == 0) ? context.getString(2132023107) : C18O.A0f(context, strA1A, 2132023106);
        C24750yX.A0C(string);
        return string;
    }

    @Override // p000X.InterfaceC36390HQp
    public String B9R() {
        return "DATING";
    }
}
