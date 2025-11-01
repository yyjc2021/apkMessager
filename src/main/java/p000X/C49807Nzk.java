package p000X;

import com.facebook.webview.BasicWebViewDoNotUse;

/* renamed from: X.Nzk */
/* loaded from: classes9.dex */
public final class C49807Nzk implements AnonymousClass119 {
    public final /* synthetic */ C0NH A00;
    public final /* synthetic */ BasicWebViewDoNotUse A01;

    public C49807Nzk(C0NH c0nh, BasicWebViewDoNotUse basicWebViewDoNotUse) {
        this.A01 = basicWebViewDoNotUse;
        this.A00 = c0nh;
    }

    @Override // p000X.AnonymousClass119
    public void CqO(String str) {
        CqP(AnonymousClass001.A0Y(this), str, null);
    }

    @Override // p000X.AnonymousClass119
    public void CqP(String str, String str2, Throwable th) {
        this.A00.softReport(str, str2, th);
    }
}
