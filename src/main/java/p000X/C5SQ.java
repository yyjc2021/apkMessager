package p000X;

import android.content.Context;

/* renamed from: X.5SQ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5SQ {
    public final C5SR A00;

    public C5SQ(Context context, String str) {
        if (!str.equals("All")) {
            throw C18P.A0h(str);
        }
        this.A00 = new C5SR(context);
    }
}
