package p000X;

/* renamed from: X.0mT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C18570mT implements AnonymousClass119 {

    /* renamed from: $t */
    public final int f10$t;
    public final Object A00;

    public C18570mT(Object obj, int i) {
        this.f10$t = i;
        this.A00 = obj;
    }

    @Override // p000X.AnonymousClass119
    public void CqO(String str) {
        C18960nH.A0G(this.f10$t != 0 ? "SecurePendingIntent" : "KeepaliveManager-SecurePendingIntent", str);
    }

    @Override // p000X.AnonymousClass119
    public void CqP(String str, String str2, Throwable th) {
        if (this.f10$t != 0) {
            C18960nH.A0J(String.format("tag: %s, file: %s, category: %s", "SecurePendingIntent", "FbnsRegistrarRetry", str), str2, th);
        } else {
            C18960nH.A0P("%s-%s", "KeepaliveManager-SecurePendingIntent", th == null ? new Object[]{str, str2} : new Object[]{str, str2, th});
        }
    }
}
