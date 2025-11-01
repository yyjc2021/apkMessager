package p000X;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;

/* renamed from: X.0UF, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0UF implements C0UD {
    public int A00;
    public int A01;
    public ClipData A02;
    public Uri A03;
    public Bundle A04;

    @Override // p000X.C0UD
    public ClipData Aew() {
        return this.A02;
    }

    @Override // p000X.C0UD
    public int BEo() {
        return this.A01;
    }

    @Override // p000X.C0UD
    public ContentInfo BP1() {
        return null;
    }

    @Override // p000X.C0UD
    public Bundle getExtras() {
        return this.A04;
    }

    @Override // p000X.C0UD
    public int getFlags() {
        return this.A00;
    }

    @Override // p000X.C0UD
    public Uri getLinkUri() {
        return this.A03;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ContentInfoCompat{clip=");
        sbA0k.append(this.A02.getDescription());
        sbA0k.append(", source=");
        int i = this.A01;
        sbA0k.append(i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? String.valueOf(i) : "SOURCE_PROCESS_TEXT" : "SOURCE_AUTOFILL" : "SOURCE_DRAG_AND_DROP" : "SOURCE_INPUT_METHOD" : "SOURCE_CLIPBOARD" : "SOURCE_APP");
        sbA0k.append(", flags=");
        int i2 = this.A00;
        sbA0k.append((i2 & 1) != 0 ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(i2));
        Uri uri = this.A03;
        sbA0k.append(uri == null ? "" : AbstractC10760Rg.A0i(", hasLinkUri(", ")", uri.toString().length()));
        sbA0k.append(this.A04 != null ? ", hasExtras" : "");
        return AnonymousClass001.A0e("}", sbA0k);
    }
}
