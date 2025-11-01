package p000X;

import android.content.Context;
import kotlin.jvm.functions.Function0;

/* renamed from: X.8rq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC187468rq {
    public final int A00;

    public AbstractC187468rq(int i) {
        this.A00 = i;
    }

    public int A00(Context context) {
        C9WD c9wd = (C9WD) this;
        int i = ((AbstractC187468rq) c9wd).A00;
        if (i == 0) {
            return 0;
        }
        C125365vF c125365vF = (C125365vF) C273418w.A0D(c9wd.A00);
        Function0 function0 = c9wd.A02;
        C24750yX.A0G(function0, 2);
        int i2 = AbstractC165617oR.A0A(context).uiMode & 48;
        return (!((i2 == 16 || i2 != 32) ? c125365vF.A01 : c125365vF.A00).containsKey(Integer.valueOf(i)) || AbstractC165627oS.A1a(function0)) ? c125365vF.A00(context, i) : context.getColor(i);
    }
}
