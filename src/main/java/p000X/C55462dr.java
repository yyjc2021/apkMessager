package p000X;

import com.facebook.memcontext.mca.MailboxMEMContextJNI;
import com.facebook.msys.mca.MailboxFeature;
import java.util.List;

/* renamed from: X.2dr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C55462dr extends MailboxFeature {
    public static L7B A00 = new L7B() { // from class: X.2ds
        @Override // p000X.L7B
        public List A01() {
            return MailboxMEMContextJNI.getHeaderFields();
        }
    };
}
