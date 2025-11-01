package p000X;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import com.facebook.messaging.media.loader.LocalMediaLoaderParams;
import com.google.common.collect.RegularImmutableSet;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public abstract class FdF {
    public ContentResolver A00;

    public Iterator A00(LocalMediaLoaderParams localMediaLoaderParams) {
        C5VN c5vn;
        HG6 f0s;
        boolean z = this instanceof C32160F0v;
        if (!z ? localMediaLoaderParams.A05 || localMediaLoaderParams.A04 : localMediaLoaderParams.A06) {
            ContentResolver contentResolver = this.A00;
            Uri uri = z ? AbstractC33589Fs7.A00 : AbstractC33588Fs6.A00;
            String[] strArr = z ? AbstractC33589Fs7.A01 : AbstractC33588Fs6.A01;
            String str = localMediaLoaderParams.A03;
            Cursor cursorA01 = C09J.A01(contentResolver, uri, str == null ? null : AbstractC10760Rg.A0Z("bucket_id", " = ?"), AbstractC10760Rg.A0x(AbstractC10760Rg.A15("case ifnull(", "datetaken", ", 0) when 0 then ", "date_modified", "*1000 else ", "datetaken", " end"), " DESC, ", "_data", " DESC"), strArr, str == null ? null : new String[]{str}, 680589448);
            if (cursorA01 != null) {
                try {
                    if (z) {
                        AbstractC272018e.A0F((C4MP) AbstractC272018e.A09(((C32160F0v) this).A00, 501));
                        c5vn = (C5VN) C272118f.A01(49287);
                        f0s = new F0t();
                        f0s.A03 = C5VS.A00();
                    } else {
                        AbstractC272018e.A0F((C4MP) AbstractC272018e.A09(((F0u) this).A00, 500));
                        c5vn = (C5VN) C272118f.A01(49287);
                        f0s = new F0s();
                        f0s.A03 = C5VS.A00();
                    }
                    f0s.A00 = cursorA01;
                    f0s.A01 = localMediaLoaderParams;
                    f0s.A02 = c5vn;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return f0s;
                } finally {
                    AbstractC272018e.A0D();
                }
            }
        }
        return RegularImmutableSet.A05.iterator();
    }
}
