package p000X;

import android.database.Cursor;
import android.net.Uri;
import com.facebook.common.util.ExifOrientation;
import com.facebook.messaging.media.loader.LocalMediaLoaderParams;
import java.io.Closeable;
import java.util.Iterator;

/* loaded from: classes7.dex */
public abstract class HG6 implements Iterator, Closeable {
    public Cursor A00;
    public LocalMediaLoaderParams A01;
    public C5VN A02;
    public C5VS A03;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.A00.close();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        Cursor cursor = this.A00;
        return (cursor.isClosed() || cursor.isLast() || cursor.isAfterLast()) ? false : true;
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Object next() {
        int i;
        Cursor cursor = this.A00;
        cursor.moveToNext();
        long j = cursor.getLong(0);
        long j2 = cursor.getLong(5);
        if (j2 <= 0) {
            j2 = cursor.getLong(4) * 1000;
        }
        long j3 = cursor.getLong(4) * 1000;
        String string = cursor.getString(1);
        if (string != null) {
            try {
                Uri uriA04 = C0C4.A04(string);
                if (uriA04 != null && cursor.getString(2) != null) {
                    String string2 = cursor.getString(3);
                    if (string2 == null || string2.startsWith("*/")) {
                        string2 = this.A02.A0B(uriA04);
                    }
                    long j4 = cursor.getLong(9);
                    C5VS c5vs = this.A03;
                    c5vs.A09(this.A01.A02);
                    c5vs.A06 = j2;
                    c5vs.A05 = j3;
                    c5vs.A09 = j;
                    c5vs.A0x = string2;
                    c5vs.A07 = j4;
                    c5vs.A03(Uri.fromFile(AnonymousClass001.A0G(string)));
                    if (this instanceof F0s) {
                        c5vs.A02();
                        int i2 = cursor.getInt(6);
                        ExifOrientation exifOrientation = ExifOrientation.A04;
                        ExifOrientation exifOrientationA02 = C0RE.A02(exifOrientation, i2);
                        i = cursor.getInt(7);
                        int i3 = cursor.getInt(8);
                        if (exifOrientationA02 == ExifOrientation.A0A) {
                            exifOrientationA02 = exifOrientation;
                        }
                        c5vs.A04(exifOrientationA02);
                        if (exifOrientationA02 == exifOrientation || exifOrientationA02 == ExifOrientation.A05) {
                            c5vs.A04 = i;
                            c5vs.A00 = i3;
                            return AbstractC93734aB.A0p(c5vs);
                        }
                        c5vs.A04 = i3;
                    } else {
                        c5vs.A07(C5VO.A0I);
                        c5vs.A08 = cursor.getLong(6);
                        c5vs.A04 = cursor.getInt(7);
                        i = cursor.getInt(8);
                    }
                    c5vs.A00 = i;
                    return AbstractC93734aB.A0p(c5vs);
                }
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
        }
        return null;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw AnonymousClass001.A0q("Cannot remove local media with this iterator.");
    }
}
