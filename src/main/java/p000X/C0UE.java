package p000X;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;

/* renamed from: X.0UE */
/* loaded from: classes.dex */
public final class C0UE implements C0UD {
    public final ContentInfo A00;

    @Override // p000X.C0UD
    public ClipData Aew() {
        return this.A00.getClip();
    }

    @Override // p000X.C0UD
    public int BEo() {
        return this.A00.getSource();
    }

    @Override // p000X.C0UD
    public ContentInfo BP1() {
        return this.A00;
    }

    @Override // p000X.C0UD
    public Bundle getExtras() {
        return this.A00.getExtras();
    }

    @Override // p000X.C0UD
    public int getFlags() {
        return this.A00.getFlags();
    }

    @Override // p000X.C0UD
    public Uri getLinkUri() {
        return this.A00.getLinkUri();
    }

    public C0UE(ContentInfo contentInfo) {
        C06D.A02(contentInfo);
        this.A00 = contentInfo;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ContentInfoCompat{");
        sbA0k.append(this.A00);
        return AnonymousClass001.A0e("}", sbA0k);
    }
}
