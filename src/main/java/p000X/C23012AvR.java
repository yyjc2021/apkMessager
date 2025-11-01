package p000X;

import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;

/* renamed from: X.AvR, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23012AvR extends ContentObserver {
    public int A00;
    public final C4D0 A01;
    public final /* synthetic */ C27350CtC A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23012AvR(Handler handler, C27350CtC c27350CtC, C4D0 c4d0) {
        super(handler);
        this.A02 = c27350CtC;
        this.A01 = c4d0;
        this.A00 = -1;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z, Uri uri) {
        String path;
        if (uri == null || (path = uri.getPath()) == null || !AbstractC22354AkF.A1a(path, "system/volume_voice")) {
            return;
        }
        C22416AlG.A0D(this.A02, this, this.A01, 19);
    }
}
