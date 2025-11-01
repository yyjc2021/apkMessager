package p000X;

import java.io.IOException;

/* renamed from: X.4Qd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C91754Qd extends GEB {
    public C0NH A00;
    public C4ZI A01;
    public AbstractC38141kx A02;

    @Override // p000X.GEB
    public Object A00() {
        return this.A01.CjH(this.A02);
    }

    @Override // p000X.GEB
    public void A03(byte[] bArr) {
        try {
            this.A02 = C37991kY.A00().A0G(bArr);
        } catch (AbstractC79203mA | IOException e) {
            this.A00.softReport("json_parse_error", e);
        }
    }

    @Override // p000X.GEB
    public boolean A04() {
        return this.A01.BXC(this.A02);
    }
}
