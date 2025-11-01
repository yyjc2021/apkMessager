package p000X;

import android.content.Context;
import com.google.common.util.concurrent.SettableFuture;
import java.util.Collections;
import java.util.concurrent.Executor;

/* renamed from: X.NDw */
/* loaded from: classes9.dex */
public final class C48641NDw {
    public final C48181MvR A01 = (C48181MvR) C272118f.A01(132517);
    public final C104034tl A08 = (C104034tl) C272118f.A01(49403);
    public final C0M4 A05 = C271818c.A00(81950);
    public final C48336MzW A07 = (C48336MzW) C272118f.A01(132537);
    public final C0M4 A02 = AbstractC44811L6q.A0D();
    public final C0M4 A06 = C271818c.A00(132518);
    public final Context A00 = (Context) AbstractC272018e.A07(AbstractC272018e.A00(), 66026);
    public final C0M4 A03 = C271918d.A00(132515);
    public final C0M4 A04 = C271918d.A00(132516);

    public static SettableFuture A00(C48641NDw c48641NDw, String str) {
        C104054tn c104054tn = c48641NDw.A08.A00;
        SettableFuture settableFutureA0f = C18N.A0f();
        if (str == null) {
            settableFutureA0f.set(null);
            return settableFutureA0f;
        }
        String strA00 = C53W.A00(str);
        if (strA00 != null) {
            ((Executor) c48641NDw.A02.get()).execute(new OFM(c48641NDw, c104054tn, settableFutureA0f, str, strA00));
            return settableFutureA0f;
        }
        String strA0Z = AbstractC10760Rg.A0Z("Unable to extract mime type for ", str);
        C24750yX.A0G(strA0Z, 1);
        settableFutureA0f.setException(new C52312PkR(null, null, strA0Z, Collections.emptyMap(), 0, 0L, false, false));
        return settableFutureA0f;
    }
}
