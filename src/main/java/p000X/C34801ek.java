package p000X;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.1ek */
/* loaded from: classes2.dex */
public final class C34801ek {
    public static final boolean A00(AnonymousClass473 anonymousClass473) {
        C24750yX.A0G(anonymousClass473, 0);
        return ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72340211476140510L);
    }

    @NeverInline
    public boolean A01(AnonymousClass473 anonymousClass473) {
        return A00(anonymousClass473) && C18N.A1X(C1CO.A03(), 72340211478237680L);
    }

    @NeverInline
    public boolean A02(AnonymousClass473 anonymousClass473) {
        return C18N.A1X(C1CO.A05(anonymousClass473), 72340211479155193L);
    }

    public boolean A03(AnonymousClass473 anonymousClass473) {
        C24750yX.A0G(anonymousClass473, 0);
        return A00(anonymousClass473) && C18N.A1X(C1CO.A03(), 72340211487871541L);
    }

    public boolean A04(AnonymousClass473 anonymousClass473) {
        if (!A00(anonymousClass473)) {
            return false;
        }
        if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72340211487085099L) || A01(anonymousClass473)) {
            return true;
        }
        if (A00(anonymousClass473) && C18N.A1X(C1CO.A03(), 72340211478499827L)) {
            return true;
        }
        return A00(anonymousClass473) && C18N.A1X(C1CO.A03(), 72340211484594715L);
    }

    public boolean A05(AnonymousClass473 anonymousClass473, String str) {
        C24750yX.A0G(anonymousClass473, 0);
        return A00(anonymousClass473) && C18N.A1X(C1CO.A03(), 72340211488133687L) && C24750yX.areEqual(str, "1457244518874274");
    }
}
