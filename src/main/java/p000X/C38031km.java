package p000X;

import java.io.Serializable;

/* renamed from: X.1km, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C38031km implements C49I, Serializable {
    public static final long serialVersionUID = 2;
    public final transient ConcurrentMapC38041kn A00;
    public final int _initialEntries;
    public final int _maxEntries;

    public C38031km(int i, int i2) {
        this._initialEntries = i;
        this._maxEntries = i2;
        boolean z = i >= 0;
        int i3 = ConcurrentMapC38041kn.A04;
        if (!z) {
            throw new IllegalArgumentException();
        }
        long j = i2;
        if (j < 0) {
            throw new IllegalArgumentException();
        }
        this.A00 = new ConcurrentMapC38041kn(j, 4, i);
    }

    public Object readResolve() {
        return new C38031km(this._initialEntries, this._maxEntries);
    }
}
