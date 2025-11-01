package p000X;

import com.facebook.mobileconfig.troubleshooting.MobileConfigResponseCallback;

/* renamed from: X.TgM, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58989TgM implements MobileConfigResponseCallback {
    public String A00;
    public boolean A01;
    public boolean A02;

    @Override // com.facebook.mobileconfig.troubleshooting.MobileConfigResponseCallback
    public synchronized void onResponse(boolean z, String str) {
        this.A01 = true;
        this.A02 = z;
        this.A00 = str;
        notifyAll();
    }
}
