package com.facebook.screenshot;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.provider.MediaStore;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.inject.FbInjector;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import p000X.AbstractC105624xc;
import p000X.AbstractC10760Rg;
import p000X.AbstractC272018e;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C09J;
import p000X.C09K;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C18N;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273518x;
import p000X.InterfaceC17960lN;
import p000X.L77;
import p000X.L8T;
import p000X.OYU;

/* loaded from: classes4.dex */
public final class ScreenshotContentObserver extends ContentObserver {
    public static final String[] A0B = {"_display_name", "_id", "_data"};
    public L8T A00;
    public String A01;
    public boolean A02;
    public String A03;
    public final Context A04;
    public final C0M4 A05;
    public final C0M4 A06;
    public final Set A07;
    public final InterfaceC17960lN A08;
    public final OYU A09;
    public final Set A0A;

    public ScreenshotContentObserver() {
        super((Handler) AbstractC272018e.A05(16418));
        this.A0A = new HashSet();
        this.A07 = new HashSet();
        this.A01 = "";
        InterfaceC17960lN interfaceC17960lN = (InterfaceC17960lN) C272118f.A01(131160);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        OYU oyu = (OYU) C272118f.A01(131229);
        this.A05 = C273518x.A00(65777);
        this.A06 = C273518x.A00(131233);
        this.A08 = interfaceC17960lN;
        this.A04 = contextA00;
        this.A09 = oyu;
    }

    @Override // android.database.ContentObserver
    public boolean deliverSelfNotifications() {
        return false;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z, Uri uri) {
        OYU oyu;
        String strA0Z;
        OYU oyu2;
        String strA0W;
        if (uri == null || uri == Uri.EMPTY) {
            oyu = this.A09;
            strA0Z = "Empty uri received.";
        } else {
            Context context = this.A04;
            FbUserSession fbUserSessionA0M = AbstractC93754aD.A0M(context);
            C0M4 c0m4 = this.A06;
            c0m4.get();
            if (C18N.A1X(C1CO.A05(fbUserSessionA0M), 72341890808291201L)) {
                if (C24750yX.areEqual(uri.toString(), this.A03)) {
                    return;
                } else {
                    this.A03 = uri.toString();
                }
            }
            String strA03 = C24750yX.A03(uri);
            Uri uri2 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
            Cursor cursorA01 = null;
            if (strA03.startsWith(C24750yX.A03(uri2))) {
                if (!C18N.A1X(C1CO.A04(c0m4), 72341890808225664L) || ((L77) this.A05.get()).A09(AbstractC105624xc.A00(context, new String[]{"android.permission.READ_EXTERNAL_STORAGE"}))) {
                    long seconds = TimeUnit.MILLISECONDS.toSeconds(this.A08.now());
                    try {
                        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%s > %s AND %s < %s AND %s LIKE %s", "date_added", Long.valueOf(seconds - 10), "date_added", Long.valueOf(seconds + 10), "_display_name", "'%screenshot%'");
                        String str = this.A01;
                        if (str.length() != 0) {
                            strLocaleSafe = AbstractC10760Rg.A0Z(strLocaleSafe, StringFormatUtil.formatStrLocaleSafe(" AND %s LIKE %s", "_data", AbstractC10760Rg.A0k("'%", str, "/%'")));
                        }
                        if (Build.VERSION.SDK_INT >= 30) {
                            Bundle bundleA0G = C18N.A0G();
                            bundleA0G.putString("android:query-arg-sql-selection", strLocaleSafe);
                            bundleA0G.putStringArray("android:query-arg-sql-selection-args", null);
                            bundleA0G.putStringArray("android:query-arg-sort-columns", new String[]{"datetaken"});
                            bundleA0G.putInt("android:query-arg-sort-direction", 1);
                            bundleA0G.putInt("android:query-arg-limit", 1);
                            try {
                                ContentResolver contentResolver = context.getContentResolver();
                                String[] strArr = A0B;
                                C09K.A00(C0RG.A01, uri.getAuthority(), 714892800);
                                cursorA01 = contentResolver.query(uri, strArr, bundleA0G, null);
                            } catch (IllegalArgumentException e) {
                                this.A09.C4M(AnonymousClass001.A0Z(e, "Content resolver threw: ", AnonymousClass001.A0k()));
                                return;
                            }
                        } else {
                            cursorA01 = C09J.A01(context.getContentResolver(), uri, strLocaleSafe, "date_added DESC LIMIT 1", A0B, null, -339746333);
                        }
                        if (cursorA01 == null || !cursorA01.moveToFirst()) {
                            this.A09.C4M(AnonymousClass001.A0Z(uri, "Content resolver cursor was null or empty: ", AnonymousClass001.A0k()));
                            if (cursorA01 == null) {
                                return;
                            }
                        } else if (this.A00 != null || !this.A07.isEmpty()) {
                            String string = cursorA01.getString(cursorA01.getColumnIndex("_data"));
                            if (string == null || string.length() == 0) {
                                oyu2 = this.A09;
                                strA0W = "Path is null or empty";
                            } else {
                                long j = cursorA01.getLong(cursorA01.getColumnIndex("_id"));
                                if (this.A0A.add(Long.valueOf(j))) {
                                    L8T l8t = this.A00;
                                    if (l8t != null) {
                                        l8t.A02();
                                    }
                                    Iterator it = this.A07.iterator();
                                    while (it.hasNext()) {
                                        ((L8T) it.next()).A02();
                                    }
                                    this.A09.CYR(uri.toString(), string);
                                } else {
                                    oyu2 = this.A09;
                                    strA0W = AbstractC10760Rg.A0W("Duplicate screenshot detected. ID: ", j);
                                }
                            }
                            oyu2.C4M(strA0W);
                        }
                        return;
                    } finally {
                        if (cursorA01 != null) {
                            cursorA01.close();
                        }
                    }
                }
                return;
            }
            oyu = this.A09;
            strA0Z = AnonymousClass001.A0Z(uri2, "Content URI does not start with: ", AnonymousClass001.A0k());
        }
        oyu.C4M(strA0Z);
    }
}
