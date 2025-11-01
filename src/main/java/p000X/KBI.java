package p000X;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.facebook.common.dextricks.Constants;
import java.io.IOException;

/* loaded from: classes8.dex */
public abstract class KBI implements InterfaceC44572Kys {
    public long A00;
    public long A01;
    public ContentResolver A02;
    public Uri A03;
    public KBN A04;
    public String A05;
    public String A06;

    /* JADX WARN: Removed duplicated region for block: B:20:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004f A[RETURN] */
    @Override // p000X.InterfaceC44572Kys
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Bitmap AVf() throws Throwable {
        Uri uriWithAppendedId;
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor;
        KBN kbn = this.A04;
        long j = this.A01;
        try {
            uriWithAppendedId = kbn.A03;
            if (ContentUris.parseId(uriWithAppendedId) != j) {
                C18960nH.A02(KBN.class, "id mismatch");
            }
        } catch (NumberFormatException unused) {
            uriWithAppendedId = ContentUris.withAppendedId(kbn.A03, j);
        }
        if (uriWithAppendedId == null) {
            return null;
        }
        ContentResolver contentResolver = this.A02;
        ParcelFileDescriptor parcelFileDescriptor = null;
        bitmapA00 = null;
        Bitmap bitmapA00 = null;
        try {
            try {
                parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(uriWithAppendedId, "r");
            } catch (IOException e) {
                e = e;
                parcelFileDescriptorOpenFileDescriptor = null;
            } catch (Throwable th) {
                th = th;
                C42002Jta.A03(parcelFileDescriptor);
                throw th;
            }
            try {
                bitmapA00 = C42002Jta.A00(contentResolver, uriWithAppendedId, parcelFileDescriptorOpenFileDescriptor, -1, Constants.LOAD_RESULT_NEED_REOPTIMIZATION);
            } catch (IOException e2) {
                e = e2;
                AbstractC19000nL.A01(C42002Jta.class, "Error making bitmap from URI", e);
                C42002Jta.A03(parcelFileDescriptorOpenFileDescriptor);
                if (bitmapA00 == null) {
                }
            }
            C42002Jta.A03(parcelFileDescriptorOpenFileDescriptor);
            return bitmapA00 == null ? C42002Jta.A01(bitmapA00, ((IYC) this).A00) : bitmapA00;
        } catch (Throwable th2) {
            th = th2;
            parcelFileDescriptor = parcelFileDescriptorOpenFileDescriptor;
            C42002Jta.A03(parcelFileDescriptor);
            throw th;
        }
    }

    @Override // p000X.InterfaceC44572Kys
    public String AiZ() {
        return this.A05;
    }

    @Override // p000X.InterfaceC44572Kys
    public long Aij() {
        return this.A00;
    }

    @Override // p000X.InterfaceC44572Kys
    public String BJz() {
        return this.A06;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof IYC)) {
            return false;
        }
        return this.A03.equals(((KBI) obj).A03);
    }

    public int hashCode() {
        return this.A03.hashCode();
    }

    public String toString() {
        return this.A03.toString();
    }
}
