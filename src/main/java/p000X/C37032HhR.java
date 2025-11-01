package p000X;

import android.content.ContextWrapper;
import android.view.inputmethod.InputMethodManager;

/* renamed from: X.HhR, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37032HhR extends ContextWrapper {
    public boolean A00;

    @Override // android.content.ContextWrapper, android.content.Context
    public String getSystemServiceName(Class cls) {
        C24750yX.A0G(cls, 0);
        if (this.A00 && cls.equals(InputMethodManager.class)) {
            return null;
        }
        return super.getSystemServiceName(cls);
    }
}
