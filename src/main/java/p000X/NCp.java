package p000X;

import com.google.common.util.concurrent.SettableFuture;
import java.io.File;
import java.util.Collections;

/* loaded from: classes9.dex */
public final class NCp {
    public final C273418w A00 = ECF.A0Y();
    public final C104034tl A01 = (C104034tl) C272118f.A01(49403);

    public static final SettableFuture A00(NCp nCp, File file, String str) {
        C104054tn c104054tn = nCp.A01.A00;
        C24750yX.A0C(c104054tn);
        SettableFuture settableFutureA0f = C18N.A0f();
        if (str == null) {
            settableFutureA0f.set(null);
            return settableFutureA0f;
        }
        String strA00 = C53W.A00(str);
        if (strA00 == null) {
            settableFutureA0f.setException(new C52312PkR(null, null, AbstractC10760Rg.A0Z("Unable to extract mime type for ", str), Collections.emptyMap(), 0, 0L, false, false));
            return settableFutureA0f;
        }
        C273418w.A0E(nCp.A00).execute(new OFN(c104054tn, settableFutureA0f, file, strA00, str));
        return settableFutureA0f;
    }
}
