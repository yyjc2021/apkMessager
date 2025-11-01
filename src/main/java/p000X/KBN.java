package p000X;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.database.Cursor;
import android.net.Uri;
import com.google.common.base.Preconditions;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public abstract class KBN implements InterfaceC44553KyZ {
    public static final Pattern A08 = Pattern.compile("(.*)/\\d+");
    public int A00;
    public ContentResolver A01;
    public Cursor A02;
    public Uri A03;
    public C17340kF A04;
    public String A05;
    public boolean A06;
    public Uri A07;

    private Cursor A00() {
        synchronized (this) {
            Cursor cursor = this.A02;
            if (cursor == null) {
                return null;
            }
            if (this.A06) {
                cursor.requery();
                this.A06 = false;
            }
            return this.A02;
        }
    }

    private IYC A01(Cursor cursor) {
        Uri uriWithAppendedId;
        long j = cursor.getLong(0);
        String string = cursor.getString(1);
        long j2 = cursor.getLong(2);
        if (j2 == 0) {
            j2 = cursor.getLong(7) * 1000;
        }
        cursor.getLong(3);
        int i = cursor.getInt(4);
        String string2 = cursor.getString(5);
        cursor.getString(6);
        if (string2 == null || string2.length() == 0) {
            string2 = string;
        }
        ContentResolver contentResolver = this.A01;
        cursor.getPosition();
        try {
            uriWithAppendedId = this.A03;
            if (ContentUris.parseId(uriWithAppendedId) != j) {
                C18960nH.A02(KBN.class, "id mismatch");
            }
        } catch (NumberFormatException unused) {
            uriWithAppendedId = ContentUris.withAppendedId(this.A03, j);
        }
        IYC iyc = new IYC();
        iyc.A04 = this;
        iyc.A02 = contentResolver;
        iyc.A01 = j;
        iyc.A03 = uriWithAppendedId;
        iyc.A05 = string;
        ((KBI) iyc).A00 = j2;
        iyc.A06 = string2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        iyc.A00 = i;
        return iyc;
    }

    @Override // p000X.InterfaceC44553KyZ
    public InterfaceC44572Kys AsJ(int i) {
        C17340kF c17340kF = this.A04;
        Integer numValueOf = Integer.valueOf(i);
        KBI kbiA01 = (KBI) c17340kF.A03(numValueOf);
        if (kbiA01 == null) {
            Cursor cursorA00 = A00();
            if (cursorA00 != null) {
                synchronized (this) {
                    kbiA01 = cursorA00.moveToPosition(i) ? A01(cursorA00) : null;
                    c17340kF.A05(numValueOf, kbiA01);
                }
                return kbiA01;
            }
        }
        return kbiA01;
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x0065  */
    @Override // p000X.InterfaceC44553KyZ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public InterfaceC44572Kys AsO(Uri uri) {
        boolean z;
        Uri uri2 = this.A03;
        String scheme = uri2.getScheme();
        Preconditions.checkNotNull(scheme);
        String scheme2 = uri.getScheme();
        if (scheme == scheme2 || scheme.equals(scheme2)) {
            String host = uri2.getHost();
            Preconditions.checkNotNull(host);
            String host2 = uri.getHost();
            if (host == host2 || host.equals(host2)) {
                String authority = uri2.getAuthority();
                Preconditions.checkNotNull(authority);
                String authority2 = uri.getAuthority();
                if (authority == authority2 || authority.equals(authority2)) {
                    String path = uri2.getPath();
                    Preconditions.checkNotNull(path);
                    Object path2 = uri.getPath();
                    Matcher matcher = A08.matcher(path2);
                    if (matcher.matches()) {
                        path2 = matcher.group(1);
                    }
                    z = path == path2 || path.equals(path2);
                }
            }
        }
        InterfaceC44572Kys interfaceC44572KysA01 = null;
        if (z) {
            int i = 0;
            try {
                long id = ContentUris.parseId(uri);
                Cursor cursorA00 = A00();
                if (cursorA00 != null) {
                    synchronized (this) {
                        cursorA00.moveToPosition(-1);
                        while (true) {
                            if (!cursorA00.moveToNext()) {
                                break;
                            }
                            if (cursorA00.getLong(0) == id) {
                                C17340kF c17340kF = this.A04;
                                Integer numValueOf = Integer.valueOf(i);
                                interfaceC44572KysA01 = (KBI) c17340kF.A03(numValueOf);
                                if (interfaceC44572KysA01 == null) {
                                    interfaceC44572KysA01 = A01(cursorA00);
                                    c17340kF.A05(numValueOf, interfaceC44572KysA01);
                                }
                            } else {
                                i++;
                            }
                        }
                    }
                    return interfaceC44572KysA01;
                }
            } catch (NumberFormatException unused) {
                return null;
            }
        }
        return null;
    }

    @Override // p000X.InterfaceC44553KyZ
    public void close() {
        try {
            Cursor cursor = this.A02;
            if (cursor != null) {
                cursor.deactivate();
                this.A06 = true;
            }
        } catch (IllegalStateException e) {
            C18960nH.A05(KBN.class, "Caught exception while deactivating cursor.", e);
        }
        this.A01 = null;
        Cursor cursor2 = this.A02;
        if (cursor2 != null) {
            cursor2.close();
            this.A02 = null;
        }
    }

    @Override // p000X.InterfaceC44553KyZ
    public int getCount() {
        int count;
        Cursor cursorA00 = A00();
        if (cursorA00 == null) {
            return 0;
        }
        synchronized (this) {
            count = cursorA00.getCount();
        }
        return count;
    }
}
