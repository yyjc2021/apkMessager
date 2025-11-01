package p000X;

import com.facebook.proxygen.ByteEventLogger;

/* renamed from: X.Tiy, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59137Tiy implements ByteEventLogger {
    public volatile AnonymousClass145 A00;

    @Override // com.facebook.proxygen.ByteEventLogger
    public void onBytesReceived(String str, long j) {
        if (this.A00 != null) {
            int i = (int) j;
            this.A00.A00(i);
            boolean zStartsWith = str.startsWith("PUBLISH_");
            AnonymousClass145 anonymousClass145 = this.A00;
            if (zStartsWith) {
                anonymousClass145.A03("PUBLISH", str.substring(8), i);
            } else {
                anonymousClass145.A03(str, "", i);
            }
        }
    }

    @Override // com.facebook.proxygen.ByteEventLogger
    public void onBytesSent(String str, long j) {
        if (this.A00 != null) {
            int i = (int) j;
            this.A00.A01(i);
            this.A00.A02(str, i);
        }
    }
}
