package p000X;

import android.content.Context;
import android.content.SharedPreferences;
import java.io.IOException;
import java.security.GeneralSecurityException;
import redex.C$StoreFenceHelper;

/* renamed from: X.JHz, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC40532JHz {
    /* JADX WARN: Removed duplicated region for block: B:19:0x004b A[Catch: all -> 0x015e, TryCatch #6 {all -> 0x015e, blocks: (B:8:0x000b, B:10:0x000f, B:11:0x0015, B:17:0x0043, B:19:0x004b, B:21:0x0051, B:23:0x005d, B:24:0x0068, B:26:0x007e, B:13:0x002e, B:15:0x0039, B:57:0x0102, B:59:0x0106, B:61:0x0125), top: B:87:0x000b, outer: #3, inners: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005d A[Catch: all -> 0x015e, TryCatch #6 {all -> 0x015e, blocks: (B:8:0x000b, B:10:0x000f, B:11:0x0015, B:17:0x0043, B:19:0x004b, B:21:0x0051, B:23:0x005d, B:24:0x0068, B:26:0x007e, B:13:0x002e, B:15:0x0039, B:57:0x0102, B:59:0x0106, B:61:0x0125), top: B:87:0x000b, outer: #3, inners: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c4 A[Catch: all -> 0x0161, TryCatch #0 {all -> 0x0161, blocks: (B:30:0x0084, B:32:0x0088, B:33:0x008e, B:39:0x00bc, B:41:0x00c4, B:47:0x00d8, B:49:0x00e8, B:50:0x00eb, B:52:0x00f3, B:53:0x00f6, B:54:0x00f9, B:43:0x00ca, B:45:0x00d2, B:35:0x00a7, B:37:0x00b2, B:64:0x0129, B:66:0x012d), top: B:82:0x0084, outer: #3, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e8 A[Catch: all -> 0x0161, TryCatch #0 {all -> 0x0161, blocks: (B:30:0x0084, B:32:0x0088, B:33:0x008e, B:39:0x00bc, B:41:0x00c4, B:47:0x00d8, B:49:0x00e8, B:50:0x00eb, B:52:0x00f3, B:53:0x00f6, B:54:0x00f9, B:43:0x00ca, B:45:0x00d2, B:35:0x00a7, B:37:0x00b2, B:64:0x0129, B:66:0x012d), top: B:82:0x0084, outer: #3, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00f3 A[Catch: all -> 0x0161, TryCatch #0 {all -> 0x0161, blocks: (B:30:0x0084, B:32:0x0088, B:33:0x008e, B:39:0x00bc, B:41:0x00c4, B:47:0x00d8, B:49:0x00e8, B:50:0x00eb, B:52:0x00f3, B:53:0x00f6, B:54:0x00f9, B:43:0x00ca, B:45:0x00d2, B:35:0x00a7, B:37:0x00b2, B:64:0x0129, B:66:0x012d), top: B:82:0x0084, outer: #3, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0102 A[Catch: all -> 0x015e, TRY_ENTER, TryCatch #6 {all -> 0x015e, blocks: (B:8:0x000b, B:10:0x000f, B:11:0x0015, B:17:0x0043, B:19:0x004b, B:21:0x0051, B:23:0x005d, B:24:0x0068, B:26:0x007e, B:13:0x002e, B:15:0x0039, B:57:0x0102, B:59:0x0106, B:61:0x0125), top: B:87:0x000b, outer: #3, inners: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0084 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C41798Jnl A00(Context context) {
        C41798Jnl c41798Jnl;
        C41713JmJ c41713JmJ;
        Object obj;
        C41905JrR c41905JrR;
        C41713JmJ c41713JmJ2;
        C41905JrR c41905JrR2;
        C39705ItX c39705ItX;
        String str;
        SharedPreferences sharedPreferencesA00;
        String string;
        String string2;
        C39705ItX c39705ItX2;
        String str2;
        SharedPreferences sharedPreferencesA002;
        String string3;
        synchronized (C41798Jnl.A06) {
            c41798Jnl = C41798Jnl.A05;
            if (c41798Jnl == null) {
                Object obj2 = C41713JmJ.A04;
                synchronized (obj2) {
                    try {
                        c41713JmJ = C41713JmJ.A02;
                        if (c41713JmJ == null) {
                            SharedPreferences sharedPreferences = context.getSharedPreferences("acdc-shared-pref", 0);
                            try {
                                C46921MWk c46921MWkA00 = AbstractC41556JjY.A00(context);
                                c39705ItX2 = C39705ItX.A00;
                                str2 = "AppRecordStore";
                                AbstractC42362K4q.A02(c39705ItX2, c46921MWkA00, "Creating encrypted storage with master key=", "AppRecordStore", AnonymousClass001.A0k());
                                sharedPreferencesA002 = SharedPreferencesC54106QpJ.A00(context, c46921MWkA00, "acdc-shared-pref-encrypted");
                            } catch (IOException e) {
                                c39705ItX2 = C39705ItX.A00;
                                str2 = "AppRecordStore";
                                c39705ItX2.mo5w("AppRecordStore", "IOException occurred while creating encrypted storage, using unencrypted storage", e);
                                sharedPreferencesA002 = sharedPreferences;
                                if (!sharedPreferencesA002.contains("acdc-app-private-key")) {
                                    c39705ItX2.mo3i(str2, "Migrating from unencrypted storage to encrypted storage");
                                    string3 = sharedPreferences.getString("acdc-app-private-key", null);
                                    if (string3 != null) {
                                    }
                                }
                                c41713JmJ = new C41713JmJ();
                                c41713JmJ.A00 = sharedPreferencesA002;
                                c41713JmJ.A01 = AnonymousClass016.A01(new HZH(c41713JmJ, 17));
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                C41713JmJ.A02 = c41713JmJ;
                                obj = C41905JrR.A05;
                                synchronized (obj) {
                                }
                            } catch (GeneralSecurityException e2) {
                                c39705ItX2 = C39705ItX.A00;
                                str2 = "AppRecordStore";
                                c39705ItX2.mo5w("AppRecordStore", "Could not create encrypted storage, using unencrypted storage", e2);
                                sharedPreferencesA002 = sharedPreferences;
                                if (!sharedPreferencesA002.contains("acdc-app-private-key")) {
                                }
                                c41713JmJ = new C41713JmJ();
                                c41713JmJ.A00 = sharedPreferencesA002;
                                c41713JmJ.A01 = AnonymousClass016.A01(new HZH(c41713JmJ, 17));
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                C41713JmJ.A02 = c41713JmJ;
                                obj = C41905JrR.A05;
                                synchronized (obj) {
                                }
                            }
                            if (!sharedPreferencesA002.contains("acdc-app-private-key") && sharedPreferences.contains("acdc-app-private-key")) {
                                c39705ItX2.mo3i(str2, "Migrating from unencrypted storage to encrypted storage");
                                string3 = sharedPreferences.getString("acdc-app-private-key", null);
                                if (string3 != null) {
                                    sharedPreferencesA002.edit().putString("acdc-app-private-key", string3).apply();
                                }
                            }
                            c41713JmJ = new C41713JmJ();
                            c41713JmJ.A00 = sharedPreferencesA002;
                            c41713JmJ.A01 = AnonymousClass016.A01(new HZH(c41713JmJ, 17));
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            C41713JmJ.A02 = c41713JmJ;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                obj = C41905JrR.A05;
                synchronized (obj) {
                    try {
                        c41905JrR = C41905JrR.A03;
                        if (c41905JrR == null) {
                            SharedPreferences sharedPreferences2 = context.getSharedPreferences("acdc-shared-pref", 0);
                            try {
                                try {
                                    C46921MWk c46921MWkA002 = AbstractC41556JjY.A00(context);
                                    c39705ItX = C39705ItX.A00;
                                    str = "ManifestRecordStore";
                                    AbstractC42362K4q.A02(c39705ItX, c46921MWkA002, "Creating encrypted storage with master key=", "ManifestRecordStore", AnonymousClass001.A0k());
                                    sharedPreferencesA00 = SharedPreferencesC54106QpJ.A00(context, c46921MWkA002, "acdc-shared-pref-encrypted");
                                } catch (IOException e3) {
                                    c39705ItX = C39705ItX.A00;
                                    str = "ManifestRecordStore";
                                    c39705ItX.mo5w("ManifestRecordStore", "IOException occurred while creating encrypted storage, using unencrypted storage", e3);
                                    sharedPreferencesA00 = sharedPreferences2;
                                    if (!sharedPreferencesA00.contains("acdc-constellation-manifest-file")) {
                                    }
                                    c39705ItX.mo3i(str, "Migrating from unencrypted storage to encrypted storage");
                                    SharedPreferences.Editor editorEdit = sharedPreferencesA00.edit();
                                    string = sharedPreferences2.getString("acdc-constellation-manifest-file", null);
                                    if (string != null) {
                                    }
                                    string2 = sharedPreferences2.getString("acdc-constellation-manifest-authority-public-key", null);
                                    if (string2 != null) {
                                    }
                                    editorEdit.apply();
                                    c41905JrR = new C41905JrR(sharedPreferencesA00);
                                    C41905JrR.A03 = c41905JrR;
                                    synchronized (obj2) {
                                    }
                                }
                            } catch (GeneralSecurityException e4) {
                                c39705ItX = C39705ItX.A00;
                                str = "ManifestRecordStore";
                                c39705ItX.mo5w("ManifestRecordStore", "Could not create encrypted storage, using unencrypted storage", e4);
                                sharedPreferencesA00 = sharedPreferences2;
                                if (!sharedPreferencesA00.contains("acdc-constellation-manifest-file")) {
                                    c39705ItX.mo3i(str, "Migrating from unencrypted storage to encrypted storage");
                                    SharedPreferences.Editor editorEdit2 = sharedPreferencesA00.edit();
                                    string = sharedPreferences2.getString("acdc-constellation-manifest-file", null);
                                    if (string != null) {
                                    }
                                    string2 = sharedPreferences2.getString("acdc-constellation-manifest-authority-public-key", null);
                                    if (string2 != null) {
                                    }
                                    editorEdit2.apply();
                                    c41905JrR = new C41905JrR(sharedPreferencesA00);
                                    C41905JrR.A03 = c41905JrR;
                                    synchronized (obj2) {
                                    }
                                }
                                c39705ItX.mo3i(str, "Migrating from unencrypted storage to encrypted storage");
                                SharedPreferences.Editor editorEdit22 = sharedPreferencesA00.edit();
                                string = sharedPreferences2.getString("acdc-constellation-manifest-file", null);
                                if (string != null) {
                                }
                                string2 = sharedPreferences2.getString("acdc-constellation-manifest-authority-public-key", null);
                                if (string2 != null) {
                                }
                                editorEdit22.apply();
                                c41905JrR = new C41905JrR(sharedPreferencesA00);
                                C41905JrR.A03 = c41905JrR;
                                synchronized (obj2) {
                                }
                            }
                            if ((!sharedPreferencesA00.contains("acdc-constellation-manifest-file") && sharedPreferences2.contains("acdc-constellation-manifest-file")) || (!sharedPreferencesA00.contains("acdc-constellation-manifest-authority-public-key") && sharedPreferences2.contains("acdc-constellation-manifest-authority-public-key"))) {
                                c39705ItX.mo3i(str, "Migrating from unencrypted storage to encrypted storage");
                                SharedPreferences.Editor editorEdit222 = sharedPreferencesA00.edit();
                                string = sharedPreferences2.getString("acdc-constellation-manifest-file", null);
                                if (string != null) {
                                    editorEdit222.putString("acdc-constellation-manifest-file", string);
                                }
                                string2 = sharedPreferences2.getString("acdc-constellation-manifest-authority-public-key", null);
                                if (string2 != null) {
                                    editorEdit222.putString("acdc-constellation-manifest-authority-public-key", string2);
                                }
                                editorEdit222.apply();
                            }
                            c41905JrR = new C41905JrR(sharedPreferencesA00);
                            C41905JrR.A03 = c41905JrR;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                synchronized (obj2) {
                    c41713JmJ2 = C41713JmJ.A03;
                    if (c41713JmJ2 == null) {
                        SharedPreferences sharedPreferences3 = context.getSharedPreferences("acdc-shared-pref", 0);
                        AbstractC22357AkI.A1P(sharedPreferences3);
                        c41713JmJ2 = new C41713JmJ();
                        c41713JmJ2.A00 = sharedPreferences3;
                        c41713JmJ2.A01 = AnonymousClass016.A01(new HZH(c41713JmJ2, 17));
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        C41713JmJ.A03 = c41713JmJ2;
                    }
                }
                synchronized (obj) {
                    c41905JrR2 = C41905JrR.A04;
                    if (c41905JrR2 == null) {
                        SharedPreferences sharedPreferences4 = context.getSharedPreferences("acdc-shared-pref", 0);
                        C24750yX.A0F(sharedPreferences4);
                        c41905JrR2 = new C41905JrR(sharedPreferences4);
                        C41905JrR.A04 = c41905JrR2;
                    }
                }
                C41601JkH c41601JkHA00 = JI1.A00(context);
                AbstractC22363AkO.A1U(c41713JmJ, c41905JrR, c41713JmJ2, c41905JrR2);
                C24750yX.A0G(c41601JkHA00, 5);
                c41798Jnl = new C41798Jnl();
                c41798Jnl.A00 = c41713JmJ;
                c41798Jnl.A04 = c41905JrR;
                c41798Jnl.A01 = c41713JmJ2;
                c41798Jnl.A03 = c41905JrR2;
                c41798Jnl.A02 = c41601JkHA00;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C41798Jnl.A05 = c41798Jnl;
            }
        }
        return c41798Jnl;
    }
}
