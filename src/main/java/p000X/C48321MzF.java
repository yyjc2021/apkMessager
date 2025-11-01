package p000X;

import com.google.common.util.concurrent.SettableFuture;
import java.io.File;

/* renamed from: X.MzF */
/* loaded from: classes9.dex */
public final class C48321MzF {
    public final C273418w A00 = ECF.A0Y();
    public final C273418w A01 = C273518x.A00(49403);

    public final SettableFuture A00(File file, String str) {
        C104054tn c104054tn = ((C104034tl) C273418w.A0D(this.A01)).A00;
        C24750yX.A0C(c104054tn);
        SettableFuture settableFutureA0f = C18N.A0f();
        C273418w.A0E(this.A00).execute(new OF1(c104054tn, settableFutureA0f, file, str));
        return settableFutureA0f;
    }
}
