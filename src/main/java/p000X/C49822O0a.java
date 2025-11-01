package p000X;

import java.util.List;

/* renamed from: X.O0a, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49822O0a implements InterfaceC50484OUw {
    public final /* synthetic */ NFD A00;
    public final /* synthetic */ List A01;

    public C49822O0a(NFD nfd, List list) {
        this.A00 = nfd;
        this.A01 = list;
    }

    @Override // p000X.InterfaceC50484OUw
    public void onFailure(Throwable th) {
        this.A01.add(th);
    }
}
