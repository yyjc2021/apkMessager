package p000X;

import com.encryptedbackups.statemanager.model.WrongRecoveryCodeException;
import com.facebook.proxygen.TraceFieldType;

/* renamed from: X.AzK, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23226AzK extends C3K0 {
    public final void A06(CP8 cp8, CLS cls) {
        String strA00;
        C23227AzL c23227AzL;
        Exception exc;
        C24750yX.A0G(cls, 1);
        if (!(cp8 instanceof C93844aN)) {
            boolean z = cp8 instanceof C23227AzL;
            if (z) {
                Exception exc2 = ((C23227AzL) cp8).A00;
                if ((exc2 instanceof WrongRecoveryCodeException) && (cls == CLS.A04 || cls == CLS.A06 || cls == CLS.A07)) {
                    this.A02.markerAnnotate(1021646192, this.A01, TraceFieldType.ErrorCode, String.valueOf(exc2));
                }
            }
            if (!z || (c23227AzL = (C23227AzL) cp8) == null || (exc = c23227AzL.A00) == null || (strA00 = exc.toString()) == null) {
                strA00 = C18M.A00(709);
            }
            A04(strA00);
            return;
        }
        A00();
    }
}
