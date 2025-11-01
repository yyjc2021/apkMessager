package p000X;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import java.io.File;

/* renamed from: X.7Sw, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C7Sw {
    public Context A00;
    public C273418w A01;

    /* JADX WARN: Removed duplicated region for block: B:24:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C09370Kj A00(MediaResource mediaResource) throws Throwable {
        String path;
        Cursor cursorA01;
        Uri uri = mediaResource.A0G;
        if (uri == null || (path = uri.getPath()) == null) {
            return null;
        }
        if (GGQ.A01(uri) != C0RG.A01) {
            String string = null;
            string = null;
            string = null;
            string = null;
            Cursor cursor = null;
            if (GGQ.A01(uri) == C0RG.A00) {
                try {
                    cursorA01 = C09J.A01(this.A00.getApplicationContext().getContentResolver(), uri, null, null, null, null, -1585158259);
                } catch (SecurityException unused) {
                    cursorA01 = null;
                } catch (Throwable th) {
                    th = th;
                }
                if (cursorA01 != null) {
                    try {
                        cursorA01.moveToFirst();
                        string = cursorA01.getString(0);
                    } catch (SecurityException unused2) {
                        if (cursorA01 != null) {
                            cursorA01.close();
                        }
                        if (string != null) {
                        }
                        C0MD c0md = new C0MD();
                        File fileA0G = AnonymousClass001.A0G(path);
                        C0P9 c0p9 = C0P9.A02;
                        Context applicationContext = this.A00.getApplicationContext();
                        C24750yX.A0C(applicationContext);
                        C0PK c0pkA00 = c0p9.A00(applicationContext);
                        c0md.A05 = fileA0G;
                        c0md.A01 = c0pkA00;
                        c0md.A06 = true;
                        return c0md.A0A();
                    } catch (Throwable th2) {
                        th = th2;
                        cursor = cursorA01;
                        if (cursor != null) {
                            cursor.close();
                        }
                        throw th;
                    }
                    cursorA01.close();
                }
            }
            if (string != null) {
                path = string;
            }
        }
        C0MD c0md2 = new C0MD();
        File fileA0G2 = AnonymousClass001.A0G(path);
        C0P9 c0p92 = C0P9.A02;
        Context applicationContext2 = this.A00.getApplicationContext();
        C24750yX.A0C(applicationContext2);
        C0PK c0pkA002 = c0p92.A00(applicationContext2);
        c0md2.A05 = fileA0G2;
        c0md2.A01 = c0pkA002;
        c0md2.A06 = true;
        return c0md2.A0A();
    }
}
