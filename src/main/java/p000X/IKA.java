package p000X;

import java.util.Locale;

/* loaded from: classes8.dex */
public final class IKA extends C1H4 {
    public boolean A00;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        Object objA0M = c41681s6A0N.A0M(C41968Jsf.class);
        if (objA0M == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        Object objA0M2 = c41681s6A0N.A0M(C41870Jqq.class);
        if (objA0M2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C28u c28u = C28u.CENTER;
        C29Y c29y = C29X.A02;
        C29X c29xA01 = C61692qy.A01(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(C0RG.A00, c28u, 1)), C0RG.A08, "language_picker", 2);
        boolean z = this.A00;
        C36486HVd c36486HVd = new C36486HVd(3, objA0M2, objA0M, c479229a);
        Integer num = C0RG.A1G;
        if (!z) {
            c36486HVd = null;
        }
        C29X c29xA012 = C61692qy.A01(c29xA01, num, c36486HVd, 2);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
        Locale locale = AbstractC165617oR.A0A(AbstractC480329m.A00(c2h4A0V)).getLocales().get(0);
        C24750yX.A0F(locale);
        String displayName = locale.getDisplayName();
        C24750yX.A0C(displayName);
        return AbstractC22354AkF.A0b(new C38555IPw(S2E.A2o, null, EnumC65342xb.TEXT_START, displayName, C0RG.A0j, AbstractC165627oS.A0F(), AbstractC165627oS.A0B()), c41681s6A0N, c2h4A0V, c29xA012);
    }
}
