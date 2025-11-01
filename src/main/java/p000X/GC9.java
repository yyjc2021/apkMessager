package p000X;

import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.base.Objects;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GC9 {
    public GLD A00;
    public String A01;

    public static GC9 A00(MediaResource mediaResource) {
        if (mediaResource == null) {
            throw AnonymousClass001.A0L("MediaResource cannot be null");
        }
        String str = mediaResource.A10;
        if (str == null) {
            str = "";
        }
        GLD gldA01 = GLD.A01(mediaResource);
        GC9 gc9 = new GC9();
        gc9.A00 = gldA01;
        gc9.A01 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return gc9;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                GC9 gc9 = (GC9) obj;
                if (!Objects.equal(this.A00, gc9.A00) || !Objects.equal(this.A01, gc9.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93744aC.A03(this.A00, this.A01);
    }
}
