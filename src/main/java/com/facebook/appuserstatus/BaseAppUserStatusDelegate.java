package com.facebook.appuserstatus;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import com.facebook.secure.content.delegate.SameKeyContentProviderDelegate;
import com.google.common.base.Preconditions;
import java.io.IOException;
import p000X.AbstractC10760Rg;
import p000X.AbstractC272018e;
import p000X.AbstractC38141kx;
import p000X.AnonymousClass001;
import p000X.C0LV;
import p000X.C0M4;
import p000X.C0Z3;
import p000X.C19200nf;
import p000X.C272118f;
import p000X.C3DC;
import p000X.C47P;
import p000X.C5H5;
import p000X.InterfaceC12750aj;

/* loaded from: classes.dex */
public abstract class BaseAppUserStatusDelegate extends SameKeyContentProviderDelegate {
    public InterfaceC12750aj A00;
    public final C0M4 A01;
    public final C0M4 A02;

    @Override // com.facebook.secure.content.base.AbstractContentProviderDelegate
    public void A0b() {
        this.A00 = new C19200nf(this, 0);
    }

    public abstract String A0h();

    public abstract boolean A0i();

    public abstract boolean A0j();

    public abstract boolean A0k();

    public abstract boolean A0l();

    @Override // com.facebook.secure.content.base.AbstractContentProviderDelegate
    public int A0U(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        throw AnonymousClass001.A0T("update should not be called on this content provider");
    }

    @Override // com.facebook.secure.content.base.AbstractContentProviderDelegate
    public int A0V(Uri uri, String str, String[] strArr) {
        throw AnonymousClass001.A0T("delete should not be called on this content provider");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x007b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0089 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0093 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v21, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v2, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v3, types: [int] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v2, types: [int] */
    @Override // com.facebook.secure.content.base.AbstractContentProviderDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Cursor A0X(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        int i;
        int i2;
        int i3;
        boolean z;
        boolean zA0l;
        int i4;
        boolean zA0i;
        ?? r9;
        ?? r7;
        ?? r1;
        ?? A0j;
        ?? A0K;
        ?? A00;
        boolean z2;
        boolean zA0k;
        MatrixCursor matrixCursor = new MatrixCursor(new String[]{"li", "push_receiver", "oli", "switch_account_available", "is_showing_message_notifications", "is_chat_heads_enabled", "is_admin_logged_in", "is_business_inbox_enabled"});
        C3DC.A00(((C0LV) this).A00.getContext());
        try {
            AbstractC38141kx abstractC38141kxA0G = ((C47P) this.A01.get()).A0F(str).A0G("userId");
            Preconditions.checkNotNull(abstractC38141kxA0G);
            A0K = abstractC38141kxA0G.A0K();
            A00 = InterfaceC12750aj.A00(this.A00);
        } catch (IOException unused) {
            i = 0;
            i2 = 0;
            i3 = 0;
            z = false;
            zA0l = false;
            i4 = 0;
        }
        if (A0K != 0) {
            if (A0K.equals(A00)) {
                try {
                    zA0k = A0k();
                } catch (IOException unused2) {
                    i = 0;
                    i2 = 0;
                    i3 = 0;
                    z2 = false;
                }
                try {
                    i4 = 1;
                    zA0l = A0l();
                    z = zA0k;
                } catch (IOException unused3) {
                    i = 0;
                    i2 = 0;
                    i3 = 0;
                    z2 = zA0k;
                    zA0l = false;
                    i4 = 1;
                    z = z2;
                    zA0i = false;
                    A0j = 0;
                    r1 = zA0i;
                    r7 = zA0l;
                    r9 = z;
                    matrixCursor.addRow(new Object[]{Integer.valueOf(i4), Integer.valueOf(i3), Integer.valueOf(i2), Integer.valueOf((int) r1), Integer.valueOf((int) r7), Integer.valueOf((int) r9), Integer.valueOf(i), Integer.valueOf((int) A0j)});
                    return matrixCursor;
                }
            } else {
                z = false;
                zA0l = false;
                i4 = 0;
            }
            if (A0K != 0) {
                try {
                    i3 = A0K.equals(((C5H5) this.A02.get()).A00()) ? 1 : 0;
                } catch (IOException unused4) {
                    i = 0;
                    i2 = 0;
                    i3 = 0;
                    zA0l = zA0l;
                    z = z;
                    zA0i = false;
                    A0j = 0;
                    r1 = zA0i;
                    r7 = zA0l;
                    r9 = z;
                    matrixCursor.addRow(new Object[]{Integer.valueOf(i4), Integer.valueOf(i3), Integer.valueOf(i2), Integer.valueOf((int) r1), Integer.valueOf((int) r7), Integer.valueOf((int) r9), Integer.valueOf(i), Integer.valueOf((int) A0j)});
                    return matrixCursor;
                }
                if (A00 == 0) {
                    try {
                        i2 = A00.equals(A0K) ? 0 : 1;
                        if (i2 == 0) {
                            try {
                                zA0i = A0i();
                            } catch (IOException unused5) {
                                i = 0;
                                zA0l = zA0l;
                                z = z;
                                zA0i = false;
                                A0j = 0;
                                r1 = zA0i;
                                r7 = zA0l;
                                r9 = z;
                                matrixCursor.addRow(new Object[]{Integer.valueOf(i4), Integer.valueOf(i3), Integer.valueOf(i2), Integer.valueOf((int) r1), Integer.valueOf((int) r7), Integer.valueOf((int) r9), Integer.valueOf(i), Integer.valueOf((int) A0j)});
                                return matrixCursor;
                            }
                        } else {
                            zA0i = false;
                        }
                    } catch (IOException unused6) {
                        i = 0;
                        i2 = 0;
                        zA0l = zA0l;
                        z = z;
                        zA0i = false;
                        A0j = 0;
                        r1 = zA0i;
                        r7 = zA0l;
                        r9 = z;
                        matrixCursor.addRow(new Object[]{Integer.valueOf(i4), Integer.valueOf(i3), Integer.valueOf(i2), Integer.valueOf((int) r1), Integer.valueOf((int) r7), Integer.valueOf((int) r9), Integer.valueOf(i), Integer.valueOf((int) A0j)});
                        return matrixCursor;
                    }
                    if (A0K == 0) {
                        try {
                            if (A0h() != null) {
                                if (!A0h().equals(A0K)) {
                                    i = i4 != 0 ? 1 : 0;
                                    try {
                                        A0j = A0j();
                                        r1 = zA0i;
                                        r7 = zA0l;
                                        r9 = z;
                                    } catch (IOException unused7) {
                                    }
                                }
                            }
                        } catch (IOException unused8) {
                        }
                    } else {
                        i = 0;
                        A0j = 0;
                        r1 = zA0i;
                        r7 = zA0l;
                        r9 = z;
                    }
                } else {
                    if (i2 == 0) {
                    }
                    if (A0K == 0) {
                    }
                }
            } else {
                if (A00 == 0) {
                }
            }
        }
        matrixCursor.addRow(new Object[]{Integer.valueOf(i4), Integer.valueOf(i3), Integer.valueOf(i2), Integer.valueOf((int) r1), Integer.valueOf((int) r7), Integer.valueOf((int) r9), Integer.valueOf(i), Integer.valueOf((int) A0j)});
        return matrixCursor;
    }

    @Override // com.facebook.secure.content.base.AbstractContentProviderDelegate
    public Uri A0Y(Uri uri, ContentValues contentValues) {
        throw AnonymousClass001.A0T("insert should not be called on this content provider");
    }

    @Override // com.facebook.secure.content.base.AbstractContentProviderDelegate
    public String A0a(Uri uri) {
        return AbstractC10760Rg.A0Z("vnd.android.cursor.dir/", "content://com.facebook.orca.notify.MessengerLoggedInUserProvider/logged_in_user");
    }

    public BaseAppUserStatusDelegate(C0Z3 c0z3) {
        super(c0z3);
        this.A01 = C272118f.A00(98421);
        this.A02 = AbstractC272018e.A02(49260);
    }
}
