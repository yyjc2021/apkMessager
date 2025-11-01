package p000X;

/* renamed from: X.7bv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C158477bv implements InterfaceC164427m9 {
    public long A00;
    public long A01;
    public C114045Wp A02;
    public String A03;

    @Override // p000X.InterfaceC164427m9
    public /* bridge */ /* synthetic */ C114045Wp BAi() {
        return this.A02;
    }

    @Override // p000X.InterfaceC164427m9
    public long BEF() {
        long j = this.A00;
        if (j >= 0) {
            return j;
        }
        long length = this.A02.A00.length();
        this.A00 = length;
        return length;
    }

    @Override // p000X.InterfaceC164427m9
    public String getId() {
        return this.A03;
    }

    @Override // p000X.InterfaceC164427m9
    public long getTimestamp() {
        long j = this.A01;
        if (j >= 0) {
            return j;
        }
        long jLastModified = this.A02.A00.lastModified();
        this.A01 = jLastModified;
        return jLastModified;
    }
}
