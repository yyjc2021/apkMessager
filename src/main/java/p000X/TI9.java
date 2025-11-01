package p000X;

import com.facebook.messenger.nulltransport.NullTransport;
import com.facebook.msys.mca.Mailbox;
import com.facebook.simplejni.NativeHolder;

/* loaded from: classes11.dex */
public final class TI9 {
    private final NativeHolder initNativeHolder(Mailbox mailbox, String str) {
        return NullTransport.initNativeHolder(mailbox, str);
    }
}
