package p000X;

import android.net.Uri;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.Set;

/* loaded from: classes7.dex */
public final class GDY {
    public static volatile Uri A05;
    public final int A00;
    public final Uri A01;
    public final ImmutableList A02;
    public final String A03;
    public final Set A04;

    public GDY(Uri uri, ImmutableList immutableList, String str, Set set, int i) {
        C2N6.A07(str, "albumName");
        this.A03 = str;
        this.A00 = i;
        this.A01 = uri;
        C2N6.A07(immutableList, "parentFolderIndices");
        this.A02 = immutableList;
        this.A04 = Collections.unmodifiableSet(set);
    }

    public Uri A00() {
        if (this.A04.contains("albumThumbnail")) {
            return this.A01;
        }
        if (A05 == null) {
            synchronized (this) {
                if (A05 == null) {
                    Uri uri = Uri.EMPTY;
                    C24750yX.A0D(uri);
                    A05 = uri;
                }
            }
        }
        return A05;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof GDY) {
                GDY gdy = (GDY) obj;
                if (!C24750yX.areEqual(this.A03, gdy.A03) || this.A00 != gdy.A00 || !C24750yX.areEqual(A00(), gdy.A00()) || !C24750yX.areEqual(this.A02, gdy.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, C2N6.A04(A00(), (C2N6.A03(this.A03) * 31) + this.A00));
    }
}
