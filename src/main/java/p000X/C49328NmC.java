package p000X;

import android.os.Parcelable;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.fbservice.service.OperationResult;

/* renamed from: X.NmC */
/* loaded from: classes9.dex */
public final class C49328NmC implements C4G0, CallerContextable {
    public static final CallerContext A01 = CallerContext.A06(C49328NmC.class);
    public static final String __redex_internal_original_name = "UpsellPromoServiceHandler";
    public final C54401R4c A00 = (C54401R4c) AbstractC272018e.A05(148543);

    @Override // p000X.C4G0
    public OperationResult BQf(C1NL c1nl) {
        if (!C18M.A00(618).equals(c1nl.A06)) {
            throw AnonymousClass001.A0T("Unknown type");
        }
        Parcelable parcelable = c1nl.A00.getParcelable("zeroBuyPromoParams");
        C54401R4c c54401R4c = this.A00;
        return OperationResult.A05(AbstractC44812L6r.A0W().A05(A01, c54401R4c, AbstractC44812L6r.A0T(), parcelable));
    }
}
