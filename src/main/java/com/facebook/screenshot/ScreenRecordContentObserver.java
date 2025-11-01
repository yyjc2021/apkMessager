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
import p000X.AbstractC272018e;
import p000X.AbstractC29281Ij;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C09J;
import p000X.C09K;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C271818c;
import p000X.C272118f;
import p000X.C8GH;
import p000X.C8GM;
import p000X.C91I;
import p000X.InterfaceC17960lN;
import p000X.L77;
import p000X.OYU;

/* loaded from: classes4.dex */
public final class ScreenRecordContentObserver extends ContentObserver {
    public static final String[] A09 = {"_display_name", "_id", "_data"};
    public C0M4 A00;
    public C0M4 A01;
    public C91I A02;
    public boolean A03;
    public String A04;
    public final Context A05;
    public final InterfaceC17960lN A06;
    public final OYU A07;
    public final Set A08;

    public ScreenRecordContentObserver() {
        super((Handler) AbstractC272018e.A05(16418));
        this.A08 = new HashSet();
        this.A04 = null;
        this.A03 = false;
        InterfaceC17960lN interfaceC17960lN = (InterfaceC17960lN) C272118f.A01(131160);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        OYU oyu = (OYU) C272118f.A01(131229);
        this.A00 = new C271818c(65777);
        this.A01 = new C271818c(131233);
        this.A06 = interfaceC17960lN;
        this.A05 = contextA00;
        this.A07 = oyu;
    }

    @Override // android.database.ContentObserver
    public boolean deliverSelfNotifications() {
        return false;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z, Uri uri) {
        OYU oyu;
        String strA0u;
        OYU oyu2;
        String strA0Z;
        if (uri == null || uri == Uri.EMPTY) {
            oyu = this.A07;
            strA0u = "Empty uri received.";
        } else {
            Context context = this.A05;
            FbUserSession fbUserSessionA0N = AbstractC93754aD.A0N(context);
            this.A01.get();
            if (C18N.A1X(AbstractC93734aB.A0o(fbUserSessionA0N, 0), 72341890808291201L)) {
                if (uri.toString().equals(this.A04)) {
                    return;
                } else {
                    this.A04 = uri.toString();
                }
            }
            String string = uri.toString();
            Uri uri2 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
            if (string.startsWith(uri2.toString())) {
                if (((L77) this.A00.get()).A09(AbstractC105624xc.A00(context, new String[]{"android.permission.READ_EXTERNAL_STORAGE"}))) {
                    long seconds = TimeUnit.MILLISECONDS.toSeconds(this.A06.now());
                    Cursor cursorA01 = null;
                    try {
                        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%s > %s AND %s < %s AND %s LIKE %s", "date_added", Long.valueOf(seconds - 10), "date_added", Long.valueOf(seconds + 10), "_display_name", "'%screen%'");
                        if (Build.VERSION.SDK_INT >= 30) {
                            Bundle bundleA0G = C18N.A0G();
                            bundleA0G.putString("android:query-arg-sql-selection", strLocaleSafe);
                            bundleA0G.putStringArray("android:query-arg-sql-selection-args", null);
                            bundleA0G.putStringArray("android:query-arg-sort-columns", new String[]{"datetaken"});
                            bundleA0G.putInt("android:query-arg-sort-direction", 1);
                            bundleA0G.putInt("android:query-arg-limit", 1);
                            try {
                                ContentResolver contentResolver = context.getContentResolver();
                                String[] strArr = A09;
                                C09K.A00(C0RG.A01, uri.getAuthority(), -179345910);
                                cursorA01 = contentResolver.query(uri, strArr, bundleA0G, null);
                            } catch (IllegalArgumentException e) {
                                this.A07.C4M(AbstractC93744aC.A0u("Content resolver threw: ", e));
                                return;
                            }
                        } else {
                            cursorA01 = C09J.A01(context.getContentResolver(), uri, strLocaleSafe, "date_added DESC", A09, null, 1720024961);
                        }
                        if (cursorA01 == null || !cursorA01.moveToFirst()) {
                            this.A07.C4M(AbstractC93744aC.A0u("Content resolver cursor was null or empty: ", uri));
                            if (cursorA01 == null) {
                                return;
                            }
                        } else if (this.A02 != null) {
                            String string2 = cursorA01.getString(cursorA01.getColumnIndex("_data"));
                            if (AbstractC29281Ij.A0A(string2)) {
                                oyu2 = this.A07;
                                strA0Z = "Path is null or empty";
                            } else {
                                Long lValueOf = Long.valueOf(cursorA01.getLong(cursorA01.getColumnIndex("_id")));
                                if (this.A08.add(lValueOf)) {
                                    C91I c91i = this.A02;
                                    if (c91i != null) {
                                        C24750yX.A0G(string2, 0);
                                        Iterator it = c91i.A06.iterator();
                                        while (it.hasNext()) {
                                            C8GH.A06(((C8GM) it.next()).A00, false);
                                        }
                                    }
                                    this.A07.CYR(uri.toString(), string2);
                                } else {
                                    oyu2 = this.A07;
                                    strA0Z = AnonymousClass001.A0Z(lValueOf, "Duplicate screen recording detected. ID: ", AnonymousClass001.A0k());
                                }
                            }
                            oyu2.C4M(strA0Z);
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
            oyu = this.A07;
            strA0u = AbstractC93744aC.A0u("Content URI does not start with: ", uri2);
        }
        oyu.C4M(strA0u);
    }
}
