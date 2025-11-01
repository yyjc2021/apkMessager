package p000X;

import java.util.UUID;

/* renamed from: X.2JA, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2JA {
    public UUID A00;
    public UUID A01;
    public boolean A02;

    public C2JA() {
        UUID uuidA00 = AbstractC066106z.A00();
        C24750yX.A0C(uuidA00);
        this.A01 = uuidA00;
        UUID uuidA002 = AbstractC066106z.A00();
        C24750yX.A0C(uuidA002);
        this.A00 = uuidA002;
    }

    public final void A00() {
        if (this.A02) {
            this.A01 = AbstractC066106z.A00();
            this.A02 = false;
        }
    }
}
