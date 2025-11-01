package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import java.io.FileOutputStream;
import java.io.OutputStream;

/* renamed from: X.9Uv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C197779Uv extends C38161kz {
    public Context applicationContext;
    public boolean shouldBroadcastOnCommit;

    @Override // p000X.C38161kz, p000X.C4CW
    public void AH3() {
        if (this.applicationContext == null || !this.shouldBroadcastOnCommit) {
            return;
        }
        Intent intentA08 = AnonymousClass001.A08("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
        intentA08.setData(Uri.fromFile(this));
        this.applicationContext.sendBroadcast(intentA08);
    }

    @Override // p000X.C38161kz, p000X.C4CW
    public OutputStream BP7() {
        return new FileOutputStream(this);
    }
}
