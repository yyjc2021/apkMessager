package p000X;

import com.facebook.advancedcryptotransportmedia.mca.MailboxAdvancedCryptoTransportMediaJNI;
import com.facebook.msys.mca.MailboxFeature;
import java.util.List;

/* renamed from: X.66h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1290766h extends MailboxFeature {
    public static L7B A00 = new L7B() { // from class: X.66i
        @Override // p000X.L7B
        public List A01() {
            return MailboxAdvancedCryptoTransportMediaJNI.getHeaderFields();
        }
    };
}
