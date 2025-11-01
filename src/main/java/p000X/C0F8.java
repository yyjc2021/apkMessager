package p000X;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.facebook.tigon.tigonhuc.HucClient;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;

/* renamed from: X.0F8, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0F8 implements InterfaceC13230bV {
    public static final C0F8 A02 = new C0F8();
    public File A00;
    public final Random A01 = new Random();

    public synchronized void A01(Context context, File file, String str, String str2, int i, boolean z) {
        AnonymousClass021 anonymousClass021;
        this.A00 = file;
        try {
            C19540oE c19540oEA00 = C19540oE.A00();
            synchronized (c19540oEA00) {
                try {
                    anonymousClass021 = c19540oEA00.A01;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (anonymousClass021 == null) {
                A00(str2, str, "BBAPINull", null);
            } else if (z || this.A01.nextInt(HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS) < 0) {
                AnonymousClass001.A0F(file, "javamp").exists();
                if (C20050pB.A09()) {
                    int i2 = Build.VERSION.SDK_INT;
                    String[] strArr = new String[(i2 >= 30 ? 2 : 0) + 2];
                    strArr[0] = "is_fad_v2";
                    strArr[1] = Boolean.toString(z);
                    if (i2 >= 30) {
                        strArr[2] = "exit_info_reason";
                        strArr[3] = Integer.toString(i);
                    }
                    HashMap mapA00 = AnonymousClass020.A00(context, str, str2, strArr);
                    C18960nH.A0O("lacrima", "Blackbox persistent traces: ", mapA00);
                    if (!mapA00.isEmpty()) {
                        HashMap mapA0w = AnonymousClass001.A0w();
                        Iterator itA10 = AnonymousClass001.A10(mapA00);
                        while (itA10.hasNext()) {
                            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                            long jLongValue = ((Long) entryA13.getKey()).longValue();
                            String strA0i = AnonymousClass001.A0i(entryA13);
                            if (jLongValue == 30539777) {
                                mapA0w.put("blackbox_fnrel_trace_id", strA0i);
                            } else {
                                mapA0w.put("black_box_trace", strA0i);
                            }
                        }
                        C19540oE c19540oEA002 = C19540oE.A00();
                        synchronized (c19540oEA002) {
                            try {
                                c19540oEA002.A02 = mapA0w;
                            } finally {
                            }
                        }
                    }
                } else {
                    A00(str2, str, "BBNoSO", null);
                }
            }
        } catch (IllegalStateException | UnsatisfiedLinkError e) {
            A00(str2, str, "BBCollectErr", e);
            C18960nH.A0I("lacrima", "Black box collection failed", e);
        }
    }

    @Override // p000X.InterfaceC13230bV
    public synchronized void Chi(C19700oY c19700oY, EnumC20320pd enumC20320pd) {
        Map map;
        C19540oE c19540oEA00 = C19540oE.A00();
        synchronized (c19540oEA00) {
            map = c19540oEA00.A02;
        }
        if (map != null) {
            Iterator itA12 = AnonymousClass001.A12(map);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                c19700oY.A0C(AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13));
            }
        } else {
            File file = this.A00;
            if (file != null) {
                File fileA0F = AnonymousClass001.A0F(file, "blackbox_trace_id.txt");
                if (fileA0F.exists()) {
                    try {
                        BufferedReader bufferedReaderA0E = AnonymousClass001.A0E(fileA0F);
                        try {
                            String line = bufferedReaderA0E.readLine();
                            if (!TextUtils.isEmpty(line)) {
                                c19700oY.A0A(AbstractC19630oQ.A4z, line);
                            }
                            bufferedReaderA0E.close();
                        } catch (Throwable th) {
                            try {
                                bufferedReaderA0E.close();
                            } catch (Throwable th2) {
                                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                            }
                            throw th;
                        }
                    } catch (IOException unused) {
                    }
                }
            }
        }
    }

    public static void A00(Object obj, Object obj2, String str, Throwable th) {
        HashMap map = new HashMap();
        map.put("BBType", obj);
        map.put("PreviousSessionId", obj2);
        AbstractC23000uN.A00().C3q(str, th, map);
    }

    @Override // p000X.InterfaceC13230bV
    public Integer B1V() {
        return C0RG.A02;
    }

    @Override // p000X.InterfaceC13230bV
    public /* synthetic */ boolean BRP(Integer num) {
        return false;
    }
}
