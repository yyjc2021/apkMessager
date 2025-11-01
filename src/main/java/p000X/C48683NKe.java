package p000X;

import android.content.Context;
import java.io.File;
import org.apache.http.client.methods.HttpGet;
import redex.C$StoreFenceHelper;

/* renamed from: X.NKe, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48683NKe {
    public final C273418w A01 = C273518x.A00(16900);
    public final C273418w A00 = ECF.A0Z();

    public static final MQ7 A00(Context context, C48683NKe c48683NKe, String str) {
        try {
            try {
                C09370Kj c09370Kj = (C09370Kj) ((C60192oE) C273418w.A0D(c48683NKe.A01)).A01(AbstractC85523yc.A00("MediaFileDownloader", new C50273OJk(context, c48683NKe, str), new HttpGet(str)).A00());
                if (c09370Kj != null) {
                    MQ7 mq7 = new MQ7();
                    mq7.A01 = str;
                    mq7.A00 = c09370Kj;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return mq7;
                }
            } catch (Exception unused) {
            }
            return null;
        } catch (IllegalArgumentException e) {
            C18960nH.A0J("MediaFileDownloader", "Tried to download invalid URL for IAB report", e);
            return null;
        }
    }

    public static final C09370Kj A01(Context context, String str) {
        String lastPathSegment = C0C4.A04(str).getLastPathSegment();
        if (lastPathSegment == null) {
            return null;
        }
        C0MD c0md = new C0MD();
        String strA0e = AbstractC44811L6q.A0e(context.getCacheDir());
        C0PK c0pkA00 = C0P9.A02.A00(context);
        c0md.A05 = new File(strA0e, lastPathSegment);
        c0md.A01 = c0pkA00;
        c0md.A06 = true;
        return c0md.A0A();
    }
}
