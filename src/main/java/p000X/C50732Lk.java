package p000X;

import android.text.TextUtils;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.smartcapture.logging.DefaultSmartCaptureLogger;
import com.facebook.storage.trash.fbapps.FbTrashManager;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.2Lk */
/* loaded from: classes2.dex */
public final class C50732Lk extends C47D implements InterfaceC89724Gl, InterfaceC883849v {
    public final C273418w A00;
    public final C273418w A01;
    public final C2O5 A02;
    public final C32411Zu A03;
    public final C273418w A04;

    public C50732Lk() {
        C32411Zu c32411Zu = (C32411Zu) AbstractC272018e.A05(67165);
        this.A03 = c32411Zu;
        this.A02 = c32411Zu.A01("user_scope");
        this.A00 = C273518x.A00(131851);
        this.A04 = C273518x.A00(131128);
        this.A01 = C273318u.A00(66216);
    }

    public static final LightweightQuickPerformanceLogger A00(C50732Lk c50732Lk) {
        return (LightweightQuickPerformanceLogger) c50732Lk.A04.A00.get();
    }

    @Override // p000X.C47D
    public long A03(InterfaceC75953eE interfaceC75953eE, C37591jn c37591jn, String str) {
        C24750yX.A0G(str, 1);
        try {
            A00(this).markerStart(38469645);
            long jCgz = interfaceC75953eE.Cgz(c37591jn, str);
            if (A00(this).isMarkerOn(38469645, true)) {
                A00(this).markerAnnotate(38469645, DefaultSmartCaptureLogger.ANNOTATION_KEY_FEATURE, String.valueOf(((C63422tx) c37591jn).A01));
                LightweightQuickPerformanceLogger lightweightQuickPerformanceLoggerA00 = A00(this);
                C1S3 c1s3 = (C1S3) ((C63422tx) c37591jn).A00;
                lightweightQuickPerformanceLoggerA00.markerAnnotate(38469645, "isUserScoped", c1s3.A02);
                A00(this).markerAnnotate(38469645, "keepDataBetweenSessions", c1s3.A03);
                A00(this).markerAnnotate(38469645, "hasUserIdentifierInPath", c1s3.A00);
                A00(this).markerAnnotate(38469645, "keepDataOnAccountRemoval", c1s3.A04);
                A00(this).markerAnnotate(38469645, "resultCode", jCgz);
            }
            A00(this).markerEnd(38469645, (short) 2);
            return jCgz;
        } catch (Throwable th) {
            if (A00(this).isMarkerOn(38469645, true)) {
                A00(this).markerAnnotate(38469645, DefaultSmartCaptureLogger.ANNOTATION_KEY_FEATURE, String.valueOf(((C63422tx) c37591jn).A01));
                LightweightQuickPerformanceLogger lightweightQuickPerformanceLoggerA002 = A00(this);
                C1S3 c1s32 = (C1S3) ((C63422tx) c37591jn).A00;
                lightweightQuickPerformanceLoggerA002.markerAnnotate(38469645, "isUserScoped", c1s32.A02);
                A00(this).markerAnnotate(38469645, "keepDataBetweenSessions", c1s32.A03);
                A00(this).markerAnnotate(38469645, "hasUserIdentifierInPath", c1s32.A00);
                A00(this).markerAnnotate(38469645, "keepDataOnAccountRemoval", c1s32.A04);
                A00(this).markerAnnotate(38469645, "resultCode", 0L);
            }
            A00(this).markerEnd(38469645, (short) 2);
            throw th;
        }
    }

    @Override // p000X.C47D
    public long A04(C32471a2 c32471a2) {
        String strA00 = AbstractC93724aA.A00(450);
        try {
            A00(this).markerStart(38469646);
            long jA04 = super.A04(c32471a2);
            if (c32471a2 != null) {
                A00(this).markerAnnotate(38469646, "isSpecificUser", true);
                A00(this).markerAnnotate(38469646, "isSpecificUserToKeep", true);
            }
            A00(this).markerAnnotate(38469646, strA00, jA04);
            A00(this).markerEnd(38469646, (short) 2);
            ((FbTrashManager) C273418w.A0D(this.A00)).A00();
            return jA04;
        } catch (Throwable th) {
            if (c32471a2 != null) {
                A00(this).markerAnnotate(38469646, "isSpecificUser", true);
                A00(this).markerAnnotate(38469646, "isSpecificUserToKeep", true);
            }
            A00(this).markerAnnotate(38469646, strA00, -1L);
            A00(this).markerEnd(38469646, (short) 2);
            throw th;
        }
    }

    @Override // p000X.C47D
    public Map A05() throws IOException {
        C37591jn c37591jnA00;
        HashMap mapA0w = AnonymousClass001.A0w();
        Iterator itA10 = AnonymousClass001.A10(this.A02.A00());
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            String strA0j = AnonymousClass001.A0j(entryA13);
            JSONObject jSONObject = (JSONObject) entryA13.getValue();
            if (!TextUtils.isEmpty(strA0j) && (c37591jnA00 = C37591jn.A00(jSONObject)) != null) {
                mapA0w.put(strA0j, c37591jnA00);
            }
        }
        int[] iArrA04 = C1S2.A04();
        int i = 0;
        do {
            int i2 = iArrA04[i];
            String strA03 = C1S2.A03(i2);
            C1S3 c1s3A02 = C1S2.A02(i2);
            if (c1s3A02 != null && strA03 != null && c1s3A02.A02) {
                Iterator itA12 = AnonymousClass001.A12(this.A03.A08.A04("__scope__", i2));
                while (itA12.hasNext()) {
                    Map.Entry entryA132 = AnonymousClass001.A13(itA12);
                    String strA00 = C1SX.A00((File) entryA132.getKey());
                    if (!mapA0w.containsKey(strA00)) {
                        String strA0i = entryA132.getValue() == null ? "__unknown__" : AnonymousClass001.A0i(entryA132);
                        mapA0w.put(strA00, new C37591jn(C47D.A02(new C32471a2(strA0i, strA0i), c1s3A02), c1s3A02, strA03, ((File) entryA132.getKey()).lastModified()));
                    }
                }
            }
            i++;
        } while (i < 222);
        return mapA0w;
    }

    @Override // p000X.C47D
    public void A06(String str) {
        this.A03.A05(AnonymousClass001.A0G(str));
        C2O5 c2o5 = this.A02;
        C24750yX.A0G(str, 0);
        c2o5.A00.Co2(str);
    }

    @Override // p000X.InterfaceC883849v
    public /* bridge */ /* synthetic */ void CJJ(C1S5 c1s5, C4KT c4kt, File file) {
        C1S3 c1s3 = (C1S3) c4kt;
        C24750yX.A0G(c1s5, 0);
        C24750yX.A0G(c1s3, 1);
        C24750yX.A0G(file, 2);
        try {
            A00(this).markerStart(38469637);
            if (A00(this).isMarkerOn(38469637, true)) {
                A00(this).markerAnnotate(38469637, DefaultSmartCaptureLogger.ANNOTATION_KEY_FEATURE, c1s5.A03);
                A00(this).markerAnnotate(38469637, "plugin", "user_scope");
            }
            if (c1s3.A02) {
                if (c1s5.A01 == null) {
                    ((C0NX) C273418w.A0D(this.A01)).ACl("User scope config must be passed a storage scope/user session", 43259776).report();
                }
                this.A03.A03(C0RG.A00).execute(new Runnable() { // from class: X.2SS
                    public static final String __redex_internal_original_name = "DefaultUserScopePluginController$1";
                    public final /* synthetic */ C1S5 A00;
                    public final /* synthetic */ C50732Lk A01;
                    public final /* synthetic */ C1S3 A02;
                    public final /* synthetic */ File A03;

                    public C2SS(C1S5 c1s52, C50732Lk this, C1S3 c1s32, File file2) {
                        c50732Lk = this;
                        c1s3 = c1s32;
                        c1s5 = c1s52;
                        file = file2;
                    }

                    @Override // java.lang.Runnable
                    public void run() throws IOException {
                        C50732Lk c50732Lk = c50732Lk;
                        C1S3 c1s32 = c1s3;
                        C1S5 c1s52 = c1s5;
                        C32471a2 c32471a2A02 = c1s52.A01;
                        if (c32471a2A02 == null) {
                            c32471a2A02 = c50732Lk.A03.A02();
                        }
                        C32471a2 c32471a2A022 = C47D.A02(c32471a2A02, c1s32);
                        File file2 = file;
                        C37591jn c37591jn = new C37591jn(c32471a2A022, c1s32, c1s52.A03, System.currentTimeMillis());
                        try {
                            c50732Lk.A02.A02(C1SX.A00(file2), c37591jn.DF8());
                        } catch (JSONException unused) {
                        }
                    }
                });
            }
        } finally {
            A00(this).markerEnd(38469637, (short) 2);
        }
    }

    @Override // p000X.InterfaceC89724Gl
    public int CgI() {
        return 100;
    }

    @Override // p000X.InterfaceC89724Gl
    public /* bridge */ /* synthetic */ String Cgc(C1S5 c1s5, C4KT c4kt) {
        C1S3 c1s3 = (C1S3) c4kt;
        if (!c1s3.A00) {
            return null;
        }
        C32471a2 c32471a2A02 = c1s5.A01;
        if (c32471a2A02 == null) {
            c32471a2A02 = this.A03.A02();
        }
        return C47D.A02(c32471a2A02, c1s3).A01;
    }
}
