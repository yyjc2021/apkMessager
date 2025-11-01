package p000X;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.util.AndroidRuntimeException;

/* renamed from: X.Cuu */
/* loaded from: classes6.dex */
public final class C27427Cuu {
    public final C273418w A00 = AbstractC22354AkF.A09();

    public final void A00(Context context) {
        Intent intentA08 = AnonymousClass001.A08(AnonymousClass000.A00(12));
        intentA08.addCategory(AbstractC93724aA.A00(11));
        intentA08.setFlags(268435456);
        try {
            ((C10E) ((C06I) C273418w.A0D(this.A00)).A07.get()).A0B(context, intentA08);
        } catch (RuntimeException e) {
            if (!(e instanceof AndroidRuntimeException) && !(e instanceof ActivityNotFoundException)) {
                throw e;
            }
        }
    }
}
