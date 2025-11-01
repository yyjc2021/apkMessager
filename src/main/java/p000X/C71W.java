package p000X;

import android.content.Context;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.LinkedHashSet;
import java.util.Set;

/* renamed from: X.71W, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C71W {
    public String A00;
    public final C273418w A01;
    public final ThreadKey A02;
    public final Set A03;
    public final Context A04;

    public C71W(Context context, ThreadKey threadKey) {
        C24750yX.A0G(threadKey, 1);
        C24750yX.A0G(context, 2);
        this.A02 = threadKey;
        this.A04 = context;
        this.A00 = "";
        this.A01 = C273318u.A00(69205);
        this.A03 = new LinkedHashSet();
    }
}
