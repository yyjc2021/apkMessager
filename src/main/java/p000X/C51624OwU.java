package p000X;

import android.app.ActivityManager;
import android.graphics.Rect;
import android.location.Location;
import android.os.Build;
import android.os.SystemClock;
import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.OwU */
/* loaded from: classes10.dex */
public final class C51624OwU extends OGP {
    public static final String __redex_internal_original_name = "MapConfig$ConfigUpdateDispatchable";
    public long A00;
    public InterfaceC50548OXz A01;

    @Override // p000X.OGP
    public void A00() {
        AbstractC85703yw.A0A.release();
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01ee  */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.InputStream, java.lang.String] */
    @Override // p000X.OGP, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() throws JSONException, IOException {
        InputStream inputStreamOpenStream;
        long j;
        int i;
        Rect[] rectArr;
        String[] strArr;
        C53550QNp[][] c53550QNpArr;
        long j2 = this.A00;
        this.A00 = 1 + j2;
        if (j2 == 0 && !AbstractC85703yw.A0A.tryAcquire()) {
            return;
        }
        boolean z = AbstractC85703yw.A07;
        JSONObject jSONObject = null;
        InterfaceC50548OXz interfaceC50548OXz = this.A01;
        String str = "";
        ?? string = str;
        if (interfaceC50548OXz != null) {
            if (Build.VERSION.SDK_INT >= 29) {
                ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
                ActivityManager.getMyMemoryState(runningAppProcessInfo);
                string = str;
                if (runningAppProcessInfo.importance == 100) {
                    string = str;
                    if (AbstractC85703yw.A02.checkSelfPermission(AnonymousClass000.A00(13)) == 0) {
                        string = str;
                        if (AbstractC85703yw.A02.checkSelfPermission(AnonymousClass000.A00(38)) == 0) {
                            Location locationAhh = interfaceC50548OXz.Ahh("MapConfig");
                            string = str;
                            if (locationAhh != null) {
                                StringBuilder sbA0n = AnonymousClass001.A0n("");
                                sbA0n.append("&latitude=");
                                sbA0n.append(locationAhh.getLatitude());
                                sbA0n.append("&longitude=");
                                sbA0n.append(locationAhh.getLongitude());
                                string = sbA0n.toString();
                            }
                        }
                    }
                }
            }
        }
        try {
            try {
                try {
                    byte[] bArr = new byte[512];
                    try {
                        inputStreamOpenStream = new URL(AbstractC85703yw.A01(AbstractC10760Rg.A0k(AbstractC85703yw.A0F, AbstractC85703yw.A0E, string))).openStream();
                        int i2 = 0;
                        while (true) {
                            try {
                                int i3 = inputStreamOpenStream.read(bArr, i2, bArr.length - i2);
                                if (i3 == -1) {
                                    break;
                                }
                                i2 += i3;
                                if (i2 >= bArr.length) {
                                    byte[] bArr2 = new byte[bArr.length << 1];
                                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                                    bArr = bArr2;
                                }
                            } catch (IOException e) {
                                e = e;
                                Log.e("MapConfig", "Unable to download config", e);
                                if (inputStreamOpenStream != null) {
                                    inputStreamOpenStream.close();
                                    if (jSONObject != null) {
                                    }
                                }
                                this.A00 = 0L;
                                AbstractC85703yw.A07 = false;
                                AbstractC85703yw.A0A.release();
                            } catch (Exception e2) {
                                e = e2;
                                C53996QlE.A09.A04(e);
                                if (inputStreamOpenStream != null) {
                                    inputStreamOpenStream.close();
                                    if (jSONObject != null) {
                                    }
                                    this.A00 = 0L;
                                    AbstractC85703yw.A07 = false;
                                    AbstractC85703yw.A0A.release();
                                }
                                j = this.A00;
                                if (j < 3) {
                                }
                                this.A00 = 0L;
                                AbstractC85703yw.A07 = false;
                                AbstractC85703yw.A0A.release();
                            }
                        }
                        jSONObject = C18N.A18(new String(bArr, 0, i2)).getJSONArray("data").getJSONObject(0);
                    } catch (IOException e3) {
                        throw C18N.A0r("Exception while loading map config", e3);
                    }
                } catch (Exception e4) {
                    e = e4;
                    inputStreamOpenStream = null;
                } catch (Throwable th) {
                    throw th;
                }
            } catch (IOException e5) {
                e = e5;
                inputStreamOpenStream = null;
            }
            try {
                inputStreamOpenStream.close();
            } catch (IOException unused) {
            }
            if (jSONObject != null) {
                String strOptString = jSONObject.optString("base_url", AbstractC85703yw.A0D.A01);
                String strOptString2 = jSONObject.optString("static_base_url", AbstractC85703yw.A0D.A03);
                try {
                    JSONObject jSONObject2 = jSONObject.getJSONObject("osm_config");
                    i = jSONObject2.getInt("zoom_threshold");
                    JSONArray jSONArray = jSONObject2.getJSONArray("rectangles");
                    int length = jSONArray.length();
                    rectArr = new Rect[length];
                    int i4 = 1 << i;
                    for (int i5 = 0; i5 < length; i5++) {
                        JSONObject jSONObject3 = jSONArray.getJSONObject(i5);
                        double d = i4;
                        rectArr[i5] = new Rect((int) (d * C53938QjL.A01(jSONObject3.getDouble("west"))), (int) (d * C53938QjL.A00(jSONObject3.getDouble("north"))), (int) (d * C53938QjL.A01(jSONObject3.getDouble("east"))), (int) (d * C53938QjL.A00(jSONObject3.getDouble("south"))));
                    }
                } catch (JSONException unused2) {
                    i = AbstractC85703yw.A0D.A00;
                    rectArr = AbstractC85703yw.A0D.A04;
                }
                try {
                    JSONArray jSONArray2 = jSONObject.getJSONArray("url_override_config");
                    int length2 = jSONArray2.length();
                    strArr = new String[length2];
                    c53550QNpArr = new C53550QNp[length2][];
                    for (int i6 = 0; i6 < length2; i6++) {
                        JSONObject jSONObject4 = jSONArray2.getJSONObject(i6);
                        strArr[i6] = jSONObject4.getString("base_url");
                        JSONArray jSONArray3 = jSONObject4.getJSONArray("rectangles");
                        int length3 = jSONArray3.length();
                        c53550QNpArr[i6] = new C53550QNp[length3];
                        for (int i7 = 0; i7 < length3; i7++) {
                            C53550QNp c53550QNp = new C53550QNp();
                            JSONObject jSONObject5 = jSONArray3.getJSONObject(i7);
                            c53550QNp.A01 = C53938QjL.A01(jSONObject5.getDouble("west"));
                            c53550QNp.A03 = C53938QjL.A00(jSONObject5.getDouble("north"));
                            c53550QNp.A02 = C53938QjL.A01(jSONObject5.getDouble("east"));
                            c53550QNp.A00 = C53938QjL.A00(jSONObject5.getDouble("south"));
                            c53550QNpArr[i6][i7] = c53550QNp;
                        }
                    }
                } catch (JSONException unused3) {
                    strArr = AbstractC85703yw.A0D.A05;
                    c53550QNpArr = AbstractC85703yw.A0D.A06;
                }
                AbstractC85703yw.A0D = new C85713yx(strOptString, strOptString2, rectArr, strArr, c53550QNpArr, i);
                AbstractC85703yw.A00 = SystemClock.uptimeMillis();
                NOh.A02.post(new C51625OwV());
            } else {
                j = this.A00;
                if (j < 3) {
                    String strA00 = AbstractC76793hO.A00(312);
                    int i8 = NOh.A00;
                    NOh.A00 = i8 - 1;
                    super.A00 = i8 << 32;
                    this.A02 = strA00;
                    super.A01 = SystemClock.uptimeMillis() + (j * 1000);
                    NOh.A00().A4v(this);
                    return;
                }
            }
            this.A00 = 0L;
            AbstractC85703yw.A07 = false;
            AbstractC85703yw.A0A.release();
        } finally {
        }
    }
}
