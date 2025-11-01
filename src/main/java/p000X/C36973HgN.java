package p000X;

import java.util.List;

/* renamed from: X.HgN, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36973HgN implements InterfaceC44547KyT {
    public final String A00;
    public final String A01;
    public final Throwable A02;

    public C36973HgN(String str, String str2, Throwable th) {
        this.A02 = th;
        this.A01 = str;
        this.A00 = str2;
    }

    @Override // p000X.InterfaceC44547KyT
    public List Aby() {
        return null;
    }

    @Override // p000X.InterfaceC44547KyT
    public String An7() {
        return this.A01;
    }

    @Override // p000X.InterfaceC44547KyT
    public String AxA() {
        return this.A00;
    }

    @Override // p000X.InterfaceC44547KyT
    public Throwable B1Y() {
        return this.A02;
    }
}
