package p000X;

import android.content.Context;
import android.content.SharedPreferences;
import java.io.IOException;
import java.security.GeneralSecurityException;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public abstract class JI1 {
    /* JADX WARN: Removed duplicated region for block: B:48:0x0044 A[Catch: all -> 0x007b, TryCatch #2 {, blocks: (B:37:0x0004, B:39:0x0008, B:40:0x000e, B:46:0x003c, B:48:0x0044, B:50:0x004a, B:52:0x005a, B:53:0x005d, B:54:0x0060, B:56:0x0077, B:42:0x0027, B:44:0x0032), top: B:62:0x0004, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x005a A[Catch: all -> 0x007b, TryCatch #2 {, blocks: (B:37:0x0004, B:39:0x0008, B:40:0x000e, B:46:0x003c, B:48:0x0044, B:50:0x004a, B:52:0x005a, B:53:0x005d, B:54:0x0060, B:56:0x0077, B:42:0x0027, B:44:0x0032), top: B:62:0x0004, inners: #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C41601JkH A00(Context context) {
        C41601JkH c41601JkH;
        C39705ItX c39705ItX;
        String str;
        SharedPreferences sharedPreferencesA00;
        String string;
        synchronized (C41601JkH.A03) {
            c41601JkH = C41601JkH.A02;
            if (c41601JkH == null) {
                SharedPreferences sharedPreferences = context.getSharedPreferences("acdc-shared-pref", 0);
                try {
                    C46921MWk c46921MWkA00 = AbstractC41556JjY.A00(context);
                    c39705ItX = C39705ItX.A00;
                    str = "DeviceRecordStore";
                    AbstractC42362K4q.A02(c39705ItX, c46921MWkA00, "Creating encrypted storage with master key=", "DeviceRecordStore", AnonymousClass001.A0k());
                    sharedPreferencesA00 = SharedPreferencesC54106QpJ.A00(context, c46921MWkA00, "acdc-shared-pref-encrypted");
                } catch (IOException e) {
                    c39705ItX = C39705ItX.A00;
                    str = "DeviceRecordStore";
                    c39705ItX.mo5w("DeviceRecordStore", "IOException occurred while creating encrypted storage, using unencrypted storage", e);
                    sharedPreferencesA00 = sharedPreferences;
                    if (!sharedPreferencesA00.contains("acdc-device-uuid-map")) {
                        c39705ItX.mo3i(str, "Migrating from unencrypted storage to encrypted storage");
                        SharedPreferences.Editor editorEdit = sharedPreferencesA00.edit();
                        string = sharedPreferences.getString("acdc-device-uuid-map", null);
                        if (string != null) {
                        }
                        editorEdit.apply();
                    }
                    c41601JkH = new C41601JkH();
                    c41601JkH.A00 = sharedPreferencesA00;
                    c41601JkH.A01 = AnonymousClass016.A01(new HZH(c41601JkH, 18));
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C41601JkH.A02 = c41601JkH;
                    return c41601JkH;
                } catch (GeneralSecurityException e2) {
                    c39705ItX = C39705ItX.A00;
                    str = "DeviceRecordStore";
                    c39705ItX.mo5w("DeviceRecordStore", "Could not create encrypted storage, using unencrypted storage", e2);
                    sharedPreferencesA00 = sharedPreferences;
                    if (!sharedPreferencesA00.contains("acdc-device-uuid-map")) {
                    }
                    c41601JkH = new C41601JkH();
                    c41601JkH.A00 = sharedPreferencesA00;
                    c41601JkH.A01 = AnonymousClass016.A01(new HZH(c41601JkH, 18));
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C41601JkH.A02 = c41601JkH;
                    return c41601JkH;
                }
                if (!sharedPreferencesA00.contains("acdc-device-uuid-map") && sharedPreferences.contains("acdc-device-uuid-map")) {
                    c39705ItX.mo3i(str, "Migrating from unencrypted storage to encrypted storage");
                    SharedPreferences.Editor editorEdit2 = sharedPreferencesA00.edit();
                    string = sharedPreferences.getString("acdc-device-uuid-map", null);
                    if (string != null) {
                        editorEdit2.putString("acdc-device-uuid-map", string);
                    }
                    editorEdit2.apply();
                }
                c41601JkH = new C41601JkH();
                c41601JkH.A00 = sharedPreferencesA00;
                c41601JkH.A01 = AnonymousClass016.A01(new HZH(c41601JkH, 18));
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C41601JkH.A02 = c41601JkH;
            }
        }
        return c41601JkH;
    }
}
