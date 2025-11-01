package com.facebook.messaging.sounds.notification;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import com.facebook.inject.FbInjector;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.google.common.collect.ImmutableList;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC114715aP;
import p000X.AbstractC114765aV;
import p000X.AbstractC11850Vz;
import p000X.AbstractC16250gj;
import p000X.AbstractC18130li;
import p000X.AbstractC38271lA;
import p000X.AbstractC76793hO;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C09J;
import p000X.C0GM;
import p000X.C0M4;
import p000X.C114775aW;
import p000X.C18170lm;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18P;
import p000X.C1DM;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C28051Cd;
import p000X.C48c;
import p000X.C78833lS;

/* loaded from: classes4.dex */
public final class NotificationSoundInitializer {
    public final ContentResolver A00;
    public final Context A01;
    public final C273418w A02 = C18N.A0L();
    public final C273418w A03;
    public final C273418w A04;

    public NotificationSoundInitializer() {
        Context contextA00 = FbInjector.A00();
        this.A01 = contextA00;
        this.A03 = C273518x.A00(68226);
        this.A04 = C273318u.A00(68802);
        this.A00 = contextA00.getContentResolver();
    }

    /* JADX WARN: Removed duplicated region for block: B:184:0x0188 A[Catch: IOException -> 0x01af, TRY_LEAVE, TryCatch #3 {IOException -> 0x01af, blocks: (B:182:0x0183, B:184:0x0188, B:191:0x01a6, B:193:0x01ab), top: B:217:0x0183 }] */
    /* JADX WARN: Removed duplicated region for block: B:205:0x01c6 A[Catch: IOException -> 0x01ca, TRY_LEAVE, TryCatch #0 {IOException -> 0x01ca, blocks: (B:203:0x01c1, B:205:0x01c6), top: B:215:0x01c1 }] */
    /* JADX WARN: Removed duplicated region for block: B:215:0x01c1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A00() {
        Set set;
        StringBuilder sbA0k;
        String str;
        OutputStream outputStream;
        Throwable th;
        InputStream inputStreamOpenInputStream;
        if (Build.VERSION.SDK_INT >= 29) {
            C0M4 c0m4 = this.A02.A00;
            FbSharedPreferences fbSharedPreferencesA0R = C18N.A0R(c0m4);
            C28051Cd c28051Cd = C1DM.A3b;
            if (fbSharedPreferencesA0R.Atr(c28051Cd, 0) < 1) {
                C18P.A0v();
                ContentResolver contentResolver = this.A00;
                Uri uri = AbstractC114715aP.A00;
                Cursor cursorA01 = C09J.A01(contentResolver, uri, AbstractC114715aP.A01, null, new String[]{"_display_name"}, new String[]{"Notifications/Messenger/"}, -1581625168);
                if (cursorA01 != null) {
                    try {
                        HashSet hashSetA0x = AnonymousClass001.A0x();
                        int columnIndex = cursorA01.getColumnIndex("_display_name");
                        while (cursorA01.moveToNext()) {
                            hashSetA0x.add(cursorA01.getString(columnIndex));
                        }
                        cursorA01.close();
                        set = hashSetA0x;
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            C0GM.A00(cursorA01, th2);
                            throw th3;
                        }
                    }
                } else {
                    set = C18170lm.A00;
                }
                boolean z = true;
                C273418w.A0G(this.A04);
                ArrayList arrayListA1E = AbstractC16250gj.A1E(AbstractC76793hO.A00(83));
                ImmutableList immutableList = AbstractC114765aV.A00;
                C24750yX.A0C(immutableList);
                AbstractC11850Vz.A05(immutableList, arrayListA1E);
                Iterator it = arrayListA1E.iterator();
                while (it.hasNext()) {
                    String strA0h = AnonymousClass001.A0h(it);
                    C78833lS c78833lSA0B = ((C114775aW) C273418w.A0D(this.A03)).A0B(strA0h);
                    if (c78833lSA0B == null) {
                        sbA0k = AnonymousClass001.A0k();
                        str = "Unable to fetch soundDescriptor for ";
                    } else {
                        Context context = this.A01;
                        Uri uriA01 = c78833lSA0B.A01(context);
                        if (uriA01 == null) {
                            sbA0k = AnonymousClass001.A0k();
                            str = "Unable to fetch soundUri for ";
                        } else {
                            int i = c78833lSA0B.A00;
                            if (i == 0) {
                                sbA0k = AnonymousClass001.A0k();
                                sbA0k.append("nameResId for ");
                                sbA0k.append(strA0h);
                                strA0h = " was 0";
                                C18960nH.A0E("NotificationSoundInitializer", AnonymousClass001.A0e(strA0h, sbA0k));
                            } else {
                                String strA0k = AbstractC93744aC.A0k(context.getResources(), i);
                                if (!(set instanceof Collection) || !set.isEmpty()) {
                                    Iterator it2 = set.iterator();
                                    while (it2.hasNext()) {
                                        if (AbstractC18130li.A0V(AnonymousClass001.A0h(it2), strA0k, false)) {
                                            break;
                                        }
                                    }
                                }
                                ContentValues contentValuesA0A = AbstractC93734aB.A0A();
                                contentValuesA0A.put("_display_name", strA0k);
                                contentValuesA0A.put("mime_type", "audio/m4a");
                                contentValuesA0A.put("is_ringtone", (Boolean) false);
                                contentValuesA0A.put("is_notification", (Boolean) true);
                                contentValuesA0A.put("is_alarm", (Boolean) false);
                                contentValuesA0A.put("is_music", (Boolean) false);
                                contentValuesA0A.put("relative_path", "Notifications/Messenger/");
                                Uri uriInsert = contentResolver.insert(uri, contentValuesA0A);
                                if (uriInsert != null) {
                                    InputStream inputStream = null;
                                    outputStreamOpenOutputStream = null;
                                    OutputStream outputStreamOpenOutputStream = null;
                                    try {
                                        inputStreamOpenInputStream = contentResolver.openInputStream(uriA01);
                                    } catch (IOException e) {
                                        e = e;
                                        outputStream = null;
                                    }
                                    try {
                                        outputStreamOpenOutputStream = contentResolver.openOutputStream(uriInsert);
                                    } catch (IOException e2) {
                                        e = e2;
                                        outputStream = outputStreamOpenOutputStream;
                                        inputStream = inputStreamOpenInputStream;
                                        try {
                                            StringBuilder sbA0k2 = AnonymousClass001.A0k();
                                            AnonymousClass001.A1F("Error copying sounds to system for ", strA0k, " uri: ", sbA0k2);
                                            C18960nH.A0H("NotificationSoundInitializer", AnonymousClass001.A0b(uriA01, sbA0k2), e);
                                            if (inputStream != null) {
                                                inputStream.close();
                                            }
                                            if (outputStream != null) {
                                                outputStream.close();
                                            }
                                            z = false;
                                        } catch (Throwable th4) {
                                            th = th4;
                                            if (inputStream != null) {
                                                try {
                                                    inputStream.close();
                                                } catch (IOException e3) {
                                                    C18960nH.A0H("NotificationSoundInitializer", "Error closing files when writing sounds to system", e3);
                                                    throw th;
                                                }
                                            }
                                            if (outputStream != null) {
                                                outputStream.close();
                                                throw th;
                                            }
                                            throw th;
                                        }
                                    } catch (Throwable th5) {
                                        th = th5;
                                        outputStream = outputStreamOpenOutputStream;
                                        inputStream = inputStreamOpenInputStream;
                                        if (inputStream != null) {
                                        }
                                        if (outputStream != null) {
                                        }
                                        throw th;
                                    }
                                    if (inputStreamOpenInputStream == null || outputStreamOpenOutputStream == null) {
                                        StringBuilder sbA0k3 = AnonymousClass001.A0k();
                                        sbA0k3.append("Error copying from ");
                                        sbA0k3.append(inputStreamOpenInputStream);
                                        sbA0k3.append(" to ");
                                        sbA0k3.append(outputStreamOpenOutputStream);
                                        AnonymousClass001.A1F(" for ", strA0k, " uri: ", sbA0k3);
                                        C18960nH.A0E("NotificationSoundInitializer", AnonymousClass001.A0b(uriA01, sbA0k3));
                                        if (inputStreamOpenInputStream != null) {
                                            try {
                                                inputStreamOpenInputStream.close();
                                                if (outputStreamOpenOutputStream != null) {
                                                    outputStreamOpenOutputStream.close();
                                                }
                                            } catch (IOException e4) {
                                                C18960nH.A0H("NotificationSoundInitializer", "Error closing files when writing sounds to system", e4);
                                            }
                                        } else if (outputStreamOpenOutputStream != null) {
                                        }
                                    } else {
                                        AbstractC38271lA.A00(inputStreamOpenInputStream, outputStreamOpenOutputStream);
                                        try {
                                            inputStreamOpenInputStream.close();
                                            outputStreamOpenOutputStream.close();
                                        } catch (IOException e5) {
                                            C18960nH.A0H("NotificationSoundInitializer", "Error closing files when writing sounds to system", e5);
                                        }
                                    }
                                }
                                z = false;
                            }
                        }
                    }
                    sbA0k.append(str);
                    C18960nH.A0E("NotificationSoundInitializer", AnonymousClass001.A0e(strA0h, sbA0k));
                }
                if (!z) {
                    C18960nH.A0E("NotificationSoundInitializer", "failed to upload all known sounds to system");
                    return;
                }
                C48c c48cA0U = C18P.A0U(c0m4);
                c48cA0U.Ck8(c28051Cd, 1);
                c48cA0U.commit();
            }
        }
    }
}
