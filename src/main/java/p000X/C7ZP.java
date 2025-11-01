package p000X;

import android.net.Uri;
import com.facebook.proxygen.TraceFieldType;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.7ZP, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C7ZP {
    public int A00;
    public int A01;
    public Uri A02;
    public Set A03 = AnonymousClass001.A0x();

    public void A00(Uri uri) {
        this.A02 = uri;
        if (uri == null) {
            C2N6.A07(uri, TraceFieldType.Uri);
            throw C0RU.createAndThrow();
        }
        if (this.A03.contains(TraceFieldType.Uri)) {
            return;
        }
        HashSet hashSetA0y = C18N.A0y(this.A03);
        this.A03 = hashSetA0y;
        hashSetA0y.add(TraceFieldType.Uri);
    }
}
