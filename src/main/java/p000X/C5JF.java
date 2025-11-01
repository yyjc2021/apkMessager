package p000X;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.push.registration.RegistrarHelperReceiver;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.base.Platform;
import com.mapbox.mapboxsdk.location.LocationComponentOptions;
import java.util.HashMap;

/* renamed from: X.5JF */
/* loaded from: classes4.dex */
public final class C5JF {
    public final C4G1 A01;
    public final C32171Yi A02;
    public final Context A03;
    public final EnumC32161Yh A05;
    public final C5J9 A06 = (C5J9) C272118f.A01(49267);
    public final C0M4 A04 = new C271818c(131160);
    public final C5JG A00 = (C5JG) C272118f.A01(49270);

    public C5JF(Context context, C4G1 c4g1, EnumC32161Yh enumC32161Yh, C32171Yi c32171Yi) {
        this.A03 = context;
        this.A02 = c32171Yi;
        this.A05 = enumC32161Yh;
        this.A01 = c4g1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static int A00(C5JF c5jf, String str, long j, boolean z) {
        C2R7 c2r7A00;
        C32171Yi c32171Yi = c5jf.A02;
        String strA04 = c32171Yi.A04();
        int i = (AbstractC29281Ij.A0A(strA04) ? 1 : 0) | (z ? 0 : 16);
        boolean zA0D = c32171Yi.A0D();
        int i2 = i | (zA0D ? 0 : 256);
        if (i2 != 0) {
            C5J9 c5j9 = c5jf.A06;
            String strName = c5jf.A05.name();
            HashMap mapA0w = AnonymousClass001.A0w();
            mapA0w.put("service_type", strName);
            Object[] objArr = ConstantsKt.CAMERA_ID_FRONT;
            if (z) {
                objArr = ConstantsKt.CAMERA_ID_BACK;
            }
            mapA0w.put("unexpired", objArr);
            Object[] objArr2 = ConstantsKt.CAMERA_ID_FRONT;
            if (zA0D) {
                objArr2 = ConstantsKt.CAMERA_ID_BACK;
            }
            mapA0w.put("reg_to_fb", objArr2);
            mapA0w.put("ms_expired", String.valueOf(j));
            mapA0w.put(C18M.A00(56), str);
            boolean zStringIsNullOrEmpty = Platform.stringIsNullOrEmpty(strA04);
            String strA00 = C18M.A00(2026);
            if (zStringIsNullOrEmpty) {
                mapA0w.put("has_reg_id", ConstantsKt.CAMERA_ID_FRONT);
                c2r7A00 = C5PW.A00(strA00, "fail", null, null, mapA0w);
            } else {
                mapA0w.put("has_reg_id", ConstantsKt.CAMERA_ID_BACK);
                c2r7A00 = C5PW.A00(strA00, "fail", "registration_id", strA04, mapA0w);
            }
            C1BN.A0B();
            C5J9.A00(c2r7A00, c5j9);
        }
        return i2;
    }

    private PendingIntent A01(EnumC32161Yh enumC32161Yh) {
        Context context = this.A03;
        Intent intentA0E = C18N.A0E(context, RegistrarHelperReceiver.class);
        intentA0E.setAction("com.facebook.push.registration.ACTION_TOKEN_REQUEST_RETRY");
        intentA0E.putExtra("serviceType", enumC32161Yh.name());
        C072409y c072409y = new C072409y();
        AbstractC93754aD.A15(context, intentA0E, c072409y);
        c072409y.A0B();
        return c072409y.A02(context, -1, 134217728);
    }

    public int A02(String str, long j, long j2) {
        long jA03 = A03(j, j2);
        return A00(this, str, jA03, jA03 <= ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36592292434739965L) * 60000);
    }

    public long A03(long j, long j2) {
        long jNow = ((InterfaceC17960lN) this.A04.get()).now();
        C32171Yi c32171Yi = this.A02;
        long jA01 = c32171Yi.A01();
        long jAxM = ((FbSharedPreferences) c32171Yi.A01.get()).AxM(c32171Yi.A02.A06, 0L);
        long j3 = (jNow - jA01) - (j * 1000);
        return jAxM != 0 ? Math.max(j3, (jNow - jAxM) - (j2 * 1000)) : j3;
    }

    public void A04() {
        AbstractC93744aC.A17(this.A03);
        C5JG c5jg = this.A00;
        c5jg.A00.A01(A01(this.A05));
    }

    public void A05() {
        C5JG c5jg = this.A00;
        C28051Cd c28051Cd = this.A01.A00;
        C1BN.A0B();
        C48c c48cA0V = C18P.A0V(c5jg.A01);
        c48cA0V.CkB(c28051Cd, LocationComponentOptions.STALE_STATE_DELAY_MS);
        c48cA0V.commit();
    }

    public void A06() {
        long jElapsedRealtime = SystemClock.elapsedRealtime() + 10800000;
        AbstractC93744aC.A17(this.A03);
        this.A00.A00(A01(this.A05), jElapsedRealtime);
    }

    public void A07() {
        AbstractC93744aC.A17(this.A03);
        this.A00.A01(A01(this.A05), this.A01.A00);
    }

    public void A08(String str, String str2) {
        String strName = this.A05.name();
        String strA04 = this.A02.A04();
        C5JG c5jg = this.A00;
        String strValueOf = String.valueOf(C18N.A0Q(c5jg.A01).AxM(this.A01.A00, LocationComponentOptions.STALE_STATE_DELAY_MS));
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(2027));
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("service_type", strName);
            c62112rgA0A.A7f("status", str);
            c62112rgA0A.A69(ECE.A00(52), Integer.valueOf(Integer.parseInt(strValueOf)));
            c62112rgA0A.A7f(C18M.A00(33), "registration_id");
            c62112rgA0A.A7f("pigeon_reserved_keyword_obj_id", strA04);
            if (str2 != null) {
                c62112rgA0A.A7f("reason", str2);
            }
            c62112rgA0A.Beo();
        }
    }
}
