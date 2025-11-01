package p000X;

import android.net.Uri;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.xapp.messaging.gallery.model.GalleryMediaItem;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.AnF, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22535AnF {
    public int A00;
    public int A01;
    public int A02;
    public long A03;
    public long A04;
    public long A05;
    public Uri A06;
    public Integer A07;
    public String A08;
    public String A09;
    public Set A0A;
    public boolean A0B;

    public C22535AnF(EBJ ebj) {
        this.A0A = AnonymousClass001.A0x();
        if (ebj instanceof GalleryMediaItem) {
            GalleryMediaItem galleryMediaItem = (GalleryMediaItem) ebj;
            this.A08 = galleryMediaItem.A08;
            this.A03 = galleryMediaItem.A03;
            this.A04 = galleryMediaItem.A04;
            this.A05 = galleryMediaItem.A05;
            this.A00 = galleryMediaItem.A00;
            this.A0B = galleryMediaItem.A0B;
            this.A07 = galleryMediaItem.A07;
            this.A09 = galleryMediaItem.A09;
            this.A01 = galleryMediaItem.A01;
            this.A06 = galleryMediaItem.A06;
            this.A02 = galleryMediaItem.A02;
            this.A0A = new HashSet(galleryMediaItem.A0A);
            return;
        }
        GalleryMediaItem galleryMediaItem2 = (GalleryMediaItem) ebj;
        String str = galleryMediaItem2.A08;
        this.A08 = str;
        C2N6.A07(str, "bucketDisplayName");
        this.A03 = galleryMediaItem2.A03;
        this.A04 = galleryMediaItem2.A04;
        this.A05 = galleryMediaItem2.A05;
        this.A00 = galleryMediaItem2.A00;
        this.A0B = galleryMediaItem2.A0B;
        A01(ebj.Aul());
        String str2 = galleryMediaItem2.A09;
        this.A09 = str2;
        C2N6.A07(str2, "mimeType");
        this.A01 = galleryMediaItem2.A01;
        A00(galleryMediaItem2.A06);
        this.A02 = galleryMediaItem2.A02;
    }

    public void A00(Uri uri) {
        this.A06 = uri;
        if (uri != null) {
            return;
        }
        C2N6.A07(uri, TraceFieldType.Uri);
        throw C0RU.createAndThrow();
    }

    public void A01(Integer num) {
        this.A07 = num;
        if (num == null) {
            C2N6.A07(num, "itemType");
            throw C0RU.createAndThrow();
        }
        if (this.A0A.contains("itemType")) {
            return;
        }
        HashSet hashSet = new HashSet(this.A0A);
        this.A0A = hashSet;
        hashSet.add("itemType");
    }

    public C22535AnF() {
        this.A0A = AnonymousClass001.A0x();
        this.A08 = "";
        this.A09 = "";
        this.A01 = -1;
    }
}
