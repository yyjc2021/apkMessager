package p000X;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;
import redex.C$StoreFenceHelper;

/* renamed from: X.0UB, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0UB implements C0UA {
    public final ContentInfo.Builder A00;

    @Override // p000X.C0UA
    public C0UG ACP() {
        C0UE c0ue = new C0UE(this.A00.build());
        C0UG c0ug = new C0UG();
        c0ug.A00 = c0ue;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c0ug;
    }

    @Override // p000X.C0UA
    public void CxL(ClipData clipData) {
        this.A00.setClip(clipData);
    }

    @Override // p000X.C0UA
    public void Cz6(int i) {
        this.A00.setFlags(i);
    }

    @Override // p000X.C0UA
    public void D0e(Uri uri) {
        this.A00.setLinkUri(uri);
    }

    @Override // p000X.C0UA
    public void setExtras(Bundle bundle) {
        this.A00.setExtras(bundle);
    }

    public C0UB(ClipData clipData, int i) {
        this.A00 = new ContentInfo.Builder(clipData, i);
    }

    public C0UB(C0UG c0ug) {
        this.A00 = new ContentInfo.Builder(c0ug.A01());
    }
}
