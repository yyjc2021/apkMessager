package p000X;

import android.content.Context;
import com.facebook.fbservice.service.OperationResult;

/* renamed from: X.Gfw */
/* loaded from: classes7.dex */
public final class C34822Gfw implements C4G0 {
    public Context A00;
    public C1UK A01;
    public C34894Gh9 A02;

    @Override // p000X.C4G0
    public OperationResult BQf(C1NL c1nl) throws Exception {
        if (!C18M.A00(484).equals(c1nl.A06)) {
            throw new Exception("Unknown contact point acquisition operation type");
        }
        this.A01.A08(this.A02, c1nl.A00.getParcelable("messenger_gmail_confirmation_param_key"));
        return OperationResult.A00;
    }
}
