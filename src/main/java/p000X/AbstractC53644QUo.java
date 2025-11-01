package p000X;

import java.security.GeneralSecurityException;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.QUo */
/* loaded from: classes10.dex */
public abstract class AbstractC53644QUo {
    public static final CopyOnWriteArrayList A00 = AbstractC50863Ofy.A16();

    public static NL7 A00(String keyUri) throws GeneralSecurityException {
        Iterator it = A00.iterator();
        while (it.hasNext()) {
            NL7 nl7 = (NL7) it.next();
            if (keyUri.toLowerCase(Locale.US).startsWith("android-keystore://")) {
                return nl7;
            }
        }
        throw AbstractC44810L6p.A0w(AbstractC10760Rg.A0Z("No KMS client does support: ", keyUri));
    }
}
