package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.7TI, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C7TI {
    public ThreadKey A00;
    public boolean A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C7TI c7ti = (C7TI) obj;
                if (!this.A00.equals(c7ti.A00) || this.A01 != c7ti.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93744aC.A03(this.A00, Boolean.valueOf(this.A01));
    }
}
