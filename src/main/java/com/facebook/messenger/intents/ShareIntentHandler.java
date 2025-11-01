package com.facebook.messenger.intents;

import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Patterns;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.messaging.analytics.perf.MessagingPerformanceLogger;
import com.facebook.messaging.sharing.ShareLauncherActivity;
import com.facebook.platform.common.activity.PlatformWrapperActivity;
import com.google.common.base.Platform;
import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.regex.Matcher;
import p000X.AbstractC10190Oq;
import p000X.AbstractC10760Rg;
import p000X.AbstractC29281Ij;
import p000X.AbstractC76803hP;
import p000X.AnonymousClass000;
import p000X.AnonymousClass001;
import p000X.C06I;
import p000X.C070909i;
import p000X.C09J;
import p000X.C0M4;
import p000X.C18960nH;
import p000X.C18M;
import p000X.C18N;
import p000X.C18P;
import p000X.C1BN;
import p000X.C1CO;
import p000X.C1DO;
import p000X.C1WL;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C272118f;
import p000X.C41804Jnv;
import p000X.C48025MsI;
import p000X.ECE;
import p000X.GUU;
import p000X.MjZ;
import p000X.N0A;

/* loaded from: classes9.dex */
public class ShareIntentHandler extends FbFragmentActivity {
    public N0A A00;
    public C0M4 A01;
    public C06I A02;
    public C48025MsI A03;
    public final C0M4 A05 = C271818c.A00(66918);
    public final C0M4 A04 = C271818c.A00(67820);

    /* JADX WARN: Removed duplicated region for block: B:35:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01fd A[Catch: SecurityException -> 0x0229, TryCatch #2 {SecurityException -> 0x0229, blocks: (B:70:0x01b5, B:72:0x01bd, B:74:0x01ca, B:76:0x01d6, B:78:0x01f2, B:81:0x0225, B:80:0x01fd), top: B:88:0x01b5 }] */
    @Override // com.facebook.base.activity.FbFragmentActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A31(Bundle bundle) {
        ComponentName callingActivity;
        String string;
        String strA0Z;
        String str;
        super.A31(bundle);
        String strA00 = C18M.A00(844);
        AbstractC10190Oq.A00(this, strA00);
        if (bundle == null || bundle.isEmpty()) {
            Intent intent = getIntent();
            if (intent.getExtras() == null) {
                finish();
                return;
            }
            getCallingPackage();
            String stringExtra = intent.getStringExtra("com.facebook.platform.extra.APPLICATION_ID");
            if (!Platform.stringIsNullOrEmpty(stringExtra) && (callingActivity = getCallingActivity()) != null) {
                String type = intent.getType();
                String action = intent.getAction();
                Bundle bundleA0G = C18N.A0G();
                boolean zEquals = "android.intent.action.SEND".equals(action);
                if (!zEquals || !"text/plain".equals(type)) {
                    String strA002 = AnonymousClass000.A00(1);
                    if (zEquals) {
                        Preconditions.checkNotNull(type);
                        if (type.startsWith("image/")) {
                            Parcelable parcelableExtra = intent.getParcelableExtra(strA002);
                            if (parcelableExtra instanceof Uri) {
                                bundleA0G.putString("PHOTOS", this.A00.A00((Uri) parcelableExtra, A2g(), strA00).toString());
                            }
                        } else if (AnonymousClass000.A00(109).equals(action)) {
                            if (intent.getParcelableArrayListExtra(strA002) != null) {
                                ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra(strA002);
                                ArrayList<String> arrayListA0t = AnonymousClass001.A0t();
                                int size = parcelableArrayListExtra.size();
                                for (int i = 0; i < size; i++) {
                                    Parcelable parcelable = (Parcelable) parcelableArrayListExtra.get(i);
                                    if (parcelable instanceof Uri) {
                                        C18N.A1L(this.A00.A00((Uri) parcelable, A2g(), strA00), arrayListA0t);
                                    }
                                }
                                bundleA0G.putStringArrayList("PHOTOS", arrayListA0t);
                            }
                        } else if (zEquals) {
                            Preconditions.checkNotNull(type);
                            if (type.startsWith("video/")) {
                                Parcelable parcelableExtra2 = intent.getParcelableExtra(strA002);
                                if (parcelableExtra2 instanceof Uri) {
                                    A2g();
                                    Uri uri = (Uri) parcelableExtra2;
                                    ContentResolver contentResolver = getContentResolver();
                                    C18P.A1I(uri, contentResolver);
                                    if (AnonymousClass001.A1Q(uri, "file")) {
                                        string = uri.getPath();
                                    } else {
                                        string = null;
                                        try {
                                            Cursor cursorA01 = C09J.A01(contentResolver, uri, null, null, new String[]{"_data"}, null, -568930908);
                                            if (cursorA01 != null) {
                                                try {
                                                    int columnIndexOrThrow = cursorA01.getColumnIndexOrThrow("_data");
                                                    cursorA01.moveToFirst();
                                                    string = cursorA01.getString(columnIndexOrThrow);
                                                } catch (Exception unused) {
                                                } catch (Throwable th) {
                                                    cursorA01.close();
                                                    throw th;
                                                }
                                                cursorA01.close();
                                            }
                                        } catch (Exception unused2) {
                                        }
                                    }
                                    if (string != null) {
                                        strA0Z = AbstractC10760Rg.A0Z("file://", string);
                                        str = "VIDEO";
                                    }
                                }
                            }
                        }
                    }
                    Intent intentA0E = C18N.A0E(this, PlatformWrapperActivity.class);
                    intentA0E.putExtra("com.facebook.platform.protocol.PROTOCOL_VERSION", (Serializable) MjZ.A00.get(0)).putExtra("com.facebook.platform.protocol.PROTOCOL_ACTION", ECE.A00(461)).putExtra("com.facebook.platform.extra.APPLICATION_ID", stringExtra).putExtra("com.facebook.platform.protocol.BRIDGE_ARGS", C18N.A0G()).putExtra("com.facebook.platform.protocol.METHOD_ARGS", bundleA0G).putExtra("calling_package_key", callingActivity.getPackageName());
                    intentA0E.setPackage(getPackageName());
                    this.A02.A06().A0A(this, intentA0E, 1);
                    return;
                }
                String stringExtra2 = intent.getStringExtra("android.intent.extra.TEXT");
                strA0Z = null;
                if (stringExtra2 != null) {
                    Matcher matcher = Patterns.WEB_URL.matcher(stringExtra2);
                    if (matcher.find()) {
                        strA0Z = matcher.group();
                    }
                }
                str = "link";
                bundleA0G.putString(str, strA0Z);
                Intent intentA0E2 = C18N.A0E(this, PlatformWrapperActivity.class);
                intentA0E2.putExtra("com.facebook.platform.protocol.PROTOCOL_VERSION", (Serializable) MjZ.A00.get(0)).putExtra("com.facebook.platform.protocol.PROTOCOL_ACTION", ECE.A00(461)).putExtra("com.facebook.platform.extra.APPLICATION_ID", stringExtra).putExtra("com.facebook.platform.protocol.BRIDGE_ARGS", C18N.A0G()).putExtra("com.facebook.platform.protocol.METHOD_ARGS", bundleA0G).putExtra("calling_package_key", callingActivity.getPackageName());
                intentA0E2.setPackage(getPackageName());
                this.A02.A06().A0A(this, intentA0E2, 1);
                return;
            }
            ComponentName callingActivity2 = getCallingActivity();
            if (callingActivity2 != null) {
                intent.putExtra("calling_package_key", callingActivity2.getPackageName());
            } else {
                intent.removeExtra("calling_package_key");
            }
            try {
                if (AnonymousClass001.A1W("android.intent.action.SEND", intent) && "text/plain".equals(intent.getType()) && AbstractC29281Ij.A09(intent.getStringExtra("android.intent.extra.TEXT"))) {
                    C0M4 c0m4 = this.A01;
                    Preconditions.checkNotNull(c0m4);
                    c0m4.get();
                    C1BN.A0A();
                    if (C18N.A1V(C1DO.A0A, C1CO.A08(), 36311255543253970L) && intent.hasExtra(AnonymousClass000.A00(1))) {
                    }
                } else {
                    C070909i c070909iA06 = this.A02.A06();
                    Intent intentA0E3 = C18N.A0E(this, ShareLauncherActivity.class);
                    intentA0E3.setAction(intent.getAction());
                    intentA0E3.setType(intent.getType());
                    intentA0E3.putExtras(intent.getExtras());
                    intentA0E3.addFlags(1);
                    c070909iA06.A0B(this, intentA0E3);
                }
                finish();
            } catch (SecurityException e) {
                C18960nH.A0J(strA00, ECE.A00(378), e);
                C41804Jnv c41804Jnv = new C41804Jnv(this);
                c41804Jnv.A02(2132032737);
                c41804Jnv.A05(null, 2132021612);
                c41804Jnv.A01.A06 = new GUU(this, 13);
                c41804Jnv.A00().show();
            }
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A32(Bundle bundle) {
        this.A02 = (C06I) C272118f.A01(3);
        this.A00 = (N0A) C272118f.A01(101176);
        this.A03 = (C48025MsI) C272118f.A01(101123);
        this.A01 = C271918d.A00(148139);
        if (getIntent().getStringExtra(ECE.A00(135)) != null) {
            MessagingPerformanceLogger messagingPerformanceLogger = (MessagingPerformanceLogger) this.A05.get();
            A2g();
            messagingPerformanceLogger.A0O();
            ((C1WL) this.A04.get()).A01("ui_idle_bg");
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        if (i != 1) {
            super.onActivityResult(i, i2, intent);
            return;
        }
        if (i2 != -1) {
            setResult(0, AbstractC76803hP.A03().putExtras(intent.getExtras()));
        } else {
            setResult(-1);
        }
        finish();
    }
}
