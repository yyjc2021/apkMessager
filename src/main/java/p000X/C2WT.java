package p000X;

import android.content.Context;

/* renamed from: X.2WT, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2WT {
    public final C2WY A00;

    public C2WT(Context context, String str) {
        if (!str.equals("All")) {
            throw C18P.A0h(str);
        }
        this.A00 = new C2WY(context);
    }
}
