package p000X;

import android.content.ContentResolver;
import android.content.Context;
import android.content.UriMatcher;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* renamed from: X.2oY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C60362oY extends ContentObserver {
    public final ContentResolver A00;
    public final Context A01;
    public final List A02;
    public final UriMatcher A03;

    public C60362oY(ContentResolver contentResolver, Context context, Handler handler) {
        super(handler);
        this.A02 = new LinkedList();
        UriMatcher uriMatcher = new UriMatcher(-1);
        this.A03 = uriMatcher;
        this.A01 = context;
        this.A00 = contentResolver;
        String str = AbstractC60162oB.A01;
        context.getPackageName();
        uriMatcher.addURI(str, AbstractC10760Rg.A0x(context.getPackageName(), "/", "sessions", "/#"), 1);
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z, Uri uri) throws NumberFormatException {
        String lastPathSegment;
        if (uri != null && this.A03.match(uri) == 1 && (lastPathSegment = uri.getLastPathSegment()) != null && lastPathSegment.length() != 0) {
            try {
                long j = Long.parseLong(lastPathSegment);
                if (j != -1) {
                    List list = this.A02;
                    synchronized (list) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            ((InterfaceC75903e2) it.next()).CTg(j);
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
    }
}
