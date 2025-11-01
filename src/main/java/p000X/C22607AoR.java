package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.stash.core.Stash;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: X.AoR */
/* loaded from: classes6.dex */
public final class C22607AoR {
    public FbUserSession A00;
    public C0K4 A01;

    public final Long A00(ThreadKey threadKey) throws IOException {
        Long lValueOf;
        if (!((Stash) this.A01.getValue()).hasKey(AbstractC93744aC.A0n(threadKey))) {
            return null;
        }
        try {
            InputStream inputStream = ((Stash) this.A01.getValue()).read(AbstractC93744aC.A0n(threadKey));
            if (inputStream != null) {
                try {
                    byte[] bArrA01 = AbstractC267816n.A01(inputStream);
                    long j = 0;
                    int i = 0;
                    do {
                        j |= (bArrA01[i] & 255) << (i * 8);
                        i++;
                    } while (i < 8);
                    lValueOf = Long.valueOf(j);
                } finally {
                }
            } else {
                lValueOf = null;
            }
            if (inputStream != null) {
                inputStream.close();
            }
            return lValueOf;
        } catch (IOException e) {
            C18960nH.A0H(AbstractC93724aA.A00(582), AbstractC10760Rg.A0Z("Failed to read timestamp for thread: ", AbstractC93744aC.A0n(threadKey)), e);
            return null;
        }
    }
}
