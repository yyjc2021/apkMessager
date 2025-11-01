package p000X;

import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Handler;
import android.provider.MediaStore;

/* renamed from: X.HhU */
/* loaded from: classes8.dex */
public final class C37035HhU extends ContentObserver {
    public String A00;
    public final Context A01;
    public final InterfaceC44268Ktp A02;

    public C37035HhU(Context context, Handler handler, InterfaceC44268Ktp interfaceC44268Ktp) {
        super(handler);
        this.A01 = context;
        this.A02 = interfaceC44268Ktp;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z, Uri uri) {
        if (uri != null) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append(MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
            if (!AbstractC22352AkD.A0y(AnonymousClass001.A0e("/[0-9]+", sbA0k)).A08(C24750yX.A03(uri))) {
                StringBuilder sbA0k2 = AnonymousClass001.A0k();
                sbA0k2.append(MediaStore.Images.Media.INTERNAL_CONTENT_URI);
                if (!AbstractC22352AkD.A0y(AnonymousClass001.A0e("/[0-9]+", sbA0k2)).A08(C24750yX.A03(uri))) {
                    return;
                }
            }
            Cursor cursorA01 = C09J.A01(this.A01.getContentResolver(), uri, null, null, new String[]{"_display_name", "_data"}, null, -2055566017);
            if (cursorA01 != null) {
                if (cursorA01.moveToFirst()) {
                    String string = cursorA01.getString(cursorA01.getColumnIndex("_display_name"));
                    String string2 = cursorA01.getString(cursorA01.getColumnIndex("_data"));
                    C24750yX.A0C(string2);
                    if (!string.equals(this.A00) && AbstractC18130li.A0V(C24750yX.A04(string2), "screenshot", false)) {
                        this.A00 = string;
                        this.A02.CRn();
                    }
                }
                cursorA01.close();
            }
        }
    }
}
