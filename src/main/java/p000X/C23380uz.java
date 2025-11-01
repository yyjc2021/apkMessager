package p000X;

import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.io.IOException;

/* renamed from: X.0uz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C23380uz extends AbstractC20870qh {
    public final /* synthetic */ C23400v1 A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23380uz(InterfaceC20860qg interfaceC20860qg, C23400v1 c23400v1) {
        super(interfaceC20860qg);
        this.A00 = c23400v1;
    }

    @Override // p000X.AbstractC20870qh
    public boolean A00(C0GZ c0gz) {
        String str = c0gz.A00;
        if (str != null) {
            C23400v1 c23400v1 = this.A00;
            if (!c23400v1.A01.contains(str)) {
                try {
                    String strA00 = c23400v1.A00(AbstractC10760Rg.A0k(c0gz.A00, InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR, c0gz.A01));
                    int iIndexOf = strA00.indexOf(61);
                    if (iIndexOf != -1) {
                        c0gz.A00 = strA00.substring(0, iIndexOf);
                        c0gz.A01 = AnonymousClass001.A0W(iIndexOf, strA00);
                        return true;
                    }
                } catch (IOException e) {
                    AbstractC23000uN.A00().C3q("ReportSanitize", e, null);
                    return false;
                }
            }
        }
        return false;
    }
}
