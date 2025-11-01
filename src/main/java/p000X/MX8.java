package p000X;

import com.google.common.base.Optional;

/* loaded from: classes9.dex */
public final class MX8 {
    public Optional A00;
    public Optional A01;
    public Optional A02;

    public final String A00() {
        if (this.A00.isPresent()) {
            throw C18N.A0k();
        }
        Object obj = this.A02.get();
        C24750yX.A0C(obj);
        return (String) obj;
    }
}
