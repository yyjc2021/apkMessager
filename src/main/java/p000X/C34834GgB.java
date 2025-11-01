package p000X;

import android.os.Parcelable;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.messaging.phoneconfirmation.protocol.RequestConfirmationCodeParams;
import com.google.common.base.Preconditions;

/* renamed from: X.GgB */
/* loaded from: classes7.dex */
public final class C34834GgB implements C4G0, CallerContextable {
    public static final CallerContext A05 = CallerContext.A06(C34834GgB.class);
    public static final String __redex_internal_original_name = "PhoneConfirmationServiceHandler";
    public final C0M4 A03 = C271818c.A00(65733);
    public final C0M4 A02 = C271918d.A00(100878);
    public final C0M4 A01 = C271818c.A00(100879);
    public final C0M4 A04 = C271918d.A00(100877);
    public final C0M4 A00 = C271818c.A00(100880);

    @Override // p000X.C4G0
    public OperationResult BQf(C1NL c1nl) {
        Parcelable parcelable;
        C1UK c1uk;
        C0M4 c0m4;
        String str = c1nl.A06;
        if (C18M.A00(561).equals(str)) {
            parcelable = c1nl.A00.getParcelable("requestConfirmationCodeParams");
            Preconditions.checkNotNull(parcelable);
            boolean z = ((RequestConfirmationCodeParams) parcelable).A0B;
            c1uk = (C1UK) this.A03.get();
            c0m4 = z ? this.A01 : this.A02;
        } else {
            if (C18M.A00(382).equals(str)) {
                ((C1UK) this.A03.get()).A06(A05, (InterfaceC93664a3) this.A04.get(), c1nl.A00.getParcelable("confirm_phone_params"));
                return OperationResult.A00;
            }
            if (!C18M.A00(486).equals(str)) {
                throw AbstractC10760Rg.A04("Invalid operation type ", str);
            }
            parcelable = c1nl.A00.getParcelable("checkConfirmationCodeParams");
            c1uk = (C1UK) this.A03.get();
            c0m4 = this.A00;
        }
        return OperationResult.A05(c1uk.A06(A05, (InterfaceC93664a3) c0m4.get(), parcelable));
    }
}
