package p000X;

import android.content.Context;
import android.net.Uri;
import java.net.URL;

/* renamed from: X.RAm, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54551RAm implements InterfaceC56077RvR {
    public final InterfaceC56077RvR A00;

    public C54551RAm(Context context, boolean z) {
        C24750yX.A0G(context, 1);
        this.A00 = new C54552RAn(context, false, z);
    }

    @Override // p000X.InterfaceC56077RvR
    public C53733QZw AT2(Uri uri) {
        C24750yX.A0G(uri, 0);
        AbstractC53794QbQ.A01("DefaultVideoMetadataExtractor.extract");
        C53733QZw c53733QZwAT2 = this.A00.AT2(uri);
        AbstractC53794QbQ.A00();
        return c53733QZwAT2;
    }

    @Override // p000X.InterfaceC56077RvR
    public C53733QZw AT3(URL url) {
        C24750yX.A0G(url, 0);
        AbstractC53794QbQ.A01("DefaultVideoMetadataExtractor.extract");
        C53733QZw c53733QZwAT3 = this.A00.AT3(url);
        AbstractC53794QbQ.A00();
        return c53733QZwAT3;
    }
}
