package p000X;

import java.io.IOException;

/* renamed from: X.Ptz, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52820Ptz {
    public C4XP A00;
    public Object A01;
    public boolean A02;

    public void A00(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, QK1 qk1) throws IOException {
        this.A02 = true;
        if (c4mk.A0b()) {
            Object obj = this.A01;
            c4mk.A0Y(obj == null ? null : String.valueOf(obj));
            return;
        }
        AnonymousClass447 anonymousClass447 = qk1.A01;
        if (anonymousClass447 != null) {
            c4mk.A0y(anonymousClass447);
            qk1.A03.A0D(c4mk, abstractC90784Lo, this.A01);
        }
    }

    public boolean A01(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, QK1 qk1) throws C91924Qw {
        Object obj = this.A01;
        if (obj == null) {
            return false;
        }
        if (!this.A02 && !qk1.A04) {
            return false;
        }
        if (c4mk.A0b()) {
            String.valueOf(obj);
            throw new C91924Qw(c4mk, AbstractC76793hO.A00(324));
        }
        qk1.A03.A0D(c4mk, abstractC90784Lo, obj);
        return true;
    }
}
