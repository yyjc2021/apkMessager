package p000X;

import android.net.Uri;
import com.facebook.common.util.ExifOrientation;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.base.Objects;
import dalvik.annotation.optimization.NeverInline;
import java.util.Arrays;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GLD {
    public int A00;
    public int A01;
    public long A02;
    public long A03;
    public long A04;
    public Uri A05;
    public Uri A06;
    public ExifOrientation A07;
    public C5VO A08;
    public String A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;

    public static GLD A00(MediaResource mediaResource) {
        Uri uri = mediaResource.A0G;
        C5VO c5vo = mediaResource.A0R;
        String str = mediaResource.A0p;
        ExifOrientation exifOrientation = mediaResource.A0H;
        Uri uri2 = mediaResource.A0E;
        boolean z = mediaResource.A18;
        int i = mediaResource.A02;
        int i2 = mediaResource.A01;
        long j = mediaResource.A07;
        long j2 = mediaResource.A06;
        long j3 = mediaResource.A05;
        boolean z2 = mediaResource.A16;
        boolean z3 = mediaResource.A19;
        GLD gld = new GLD();
        gld.A06 = uri;
        gld.A08 = c5vo;
        gld.A09 = str;
        gld.A07 = exifOrientation;
        gld.A05 = uri2;
        gld.A0C = z;
        gld.A01 = i;
        gld.A00 = i2;
        gld.A04 = j;
        gld.A03 = j2;
        gld.A02 = j3;
        gld.A0A = z2;
        gld.A0B = z3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return gld;
    }

    @NeverInline
    public static GLD A01(MediaResource mediaResource) {
        while (mediaResource.A0S != null) {
            mediaResource = mediaResource.A0S;
        }
        return A00(mediaResource);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                GLD gld = (GLD) obj;
                if (!Objects.equal(this.A06, gld.A06) || !Objects.equal(this.A08, gld.A08) || !Objects.equal(this.A09, gld.A09) || !Objects.equal(this.A07, gld.A07) || !Objects.equal(this.A05, gld.A05) || !AbstractC93744aC.A1Y(Boolean.valueOf(this.A0C), gld.A0C) || !Objects.equal(Integer.valueOf(this.A01), Integer.valueOf(gld.A01)) || !Objects.equal(Integer.valueOf(this.A00), Integer.valueOf(gld.A00)) || !Objects.equal(Long.valueOf(this.A04), Long.valueOf(gld.A04)) || !Objects.equal(Long.valueOf(this.A03), Long.valueOf(gld.A03)) || !Objects.equal(Long.valueOf(this.A02), Long.valueOf(gld.A02)) || !AbstractC93744aC.A1Y(Boolean.valueOf(this.A0A), gld.A0A) || !AbstractC93744aC.A1Y(Boolean.valueOf(this.A0B), gld.A0B)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A06, this.A08, this.A09, this.A07, this.A05, Boolean.valueOf(this.A0C), Integer.valueOf(this.A01), Integer.valueOf(this.A00), Long.valueOf(this.A04), Long.valueOf(this.A03), Long.valueOf(this.A02), Boolean.valueOf(this.A0A), Boolean.valueOf(this.A0B)});
    }
}
