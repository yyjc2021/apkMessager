package p000X;

import android.content.res.Resources;
import java.util.Arrays;

/* renamed from: X.0NK, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0NK {
    public final Resources.Theme A00;
    public final Resources A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C0NK c0nk = (C0NK) obj;
                if (!this.A01.equals(c0nk.A01) || !C0FU.A00(this.A00, c0nk.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A01, this.A00});
    }

    public C0NK(Resources.Theme theme, Resources resources) {
        this.A01 = resources;
        this.A00 = theme;
    }
}
