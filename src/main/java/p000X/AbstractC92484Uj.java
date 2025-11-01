package p000X;

import android.net.Uri;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.4Uj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC92484Uj {
    public static final C28051Cd A00(ThreadKey threadKey) {
        return C18O.A0K(C4VE.A02.A06(String.valueOf(threadKey.A05)), AbstractC10760Rg.A0N(Uri.encode(threadKey.toString()), '/'));
    }

    public static final C28051Cd A01(ThreadKey threadKey, int i) {
        return C18O.A0K(C4VE.A01.A06(String.valueOf(threadKey.A05)).A06(AbstractC10760Rg.A0N(Uri.encode(threadKey.toString()), '/')), AbstractC10760Rg.A08('/', i));
    }
}
