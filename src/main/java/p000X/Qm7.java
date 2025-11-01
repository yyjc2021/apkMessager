package p000X;

import android.content.pm.PackageManager;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class Qm7 {
    public static int A06;
    public static boolean A07;
    public static boolean A08;
    public static volatile boolean A09;
    public PackageManager A00;
    public CameraManager A01;
    public C53768Qag A02;
    public C53786QbC A03;
    public Map A04;
    public volatile C52535Pp2[] A05;

    private int A00(int i) {
        if (this.A05 == null) {
            A02(this);
        }
        if (this.A05 != null && this.A05.length != 0) {
            for (int i2 = 0; i2 < this.A05.length; i2++) {
                if (this.A05[i2].A00 == i) {
                    return i2;
                }
            }
        }
        return -1;
    }

    public static C52535Pp2 A01(Qm7 qm7, int i) {
        if (qm7.A05 == null) {
            A02(qm7);
        }
        int iA00 = qm7.A00(i);
        if (iA00 == -1) {
            throw AnonymousClass001.A0L("Camera facing did not resolve to a camera info instance");
        }
        C52535Pp2[] c52535Pp2Arr = qm7.A05;
        C06D.A02(c52535Pp2Arr);
        return c52535Pp2Arr[iA00];
    }

    public static void A02(Qm7 qm7) {
        if (qm7.A05 == null) {
            C53786QbC c53786QbC = qm7.A03;
            if (c53786QbC.A09()) {
                A03(qm7);
                return;
            }
            try {
                c53786QbC.A01(new P3R(1), new RYD(qm7, 18)).get();
            } catch (InterruptedException | ExecutionException e) {
                AbstractC54007Qlg.A02("CameraInventory", AbstractC10760Rg.A1C("failed to load camera infos: ", e));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.Pp2[]] */
    public static void A03(Qm7 qm7) {
        CameraManager cameraManager = qm7.A01;
        C06D.A02(cameraManager);
        String[] cameraIdList = cameraManager.getCameraIdList();
        int length = cameraIdList.length;
        HashMap mapA0w = AnonymousClass001.A0w();
        int i = 0;
        int i2 = 0;
        ?? r13 = 0;
        boolean z = false;
        while (i2 < length) {
            String str = cameraIdList[i2];
            Number number = (Number) cameraManager.getCameraCharacteristics(str).get(CameraCharacteristics.LENS_FACING);
            number.getClass();
            int iIntValue = number.intValue();
            int i3 = iIntValue == 1 ? 0 : 1;
            Map map = qm7.A04;
            Integer numValueOf = Integer.valueOf(i3);
            if (map.containsKey(numValueOf) || !mapA0w.containsKey(numValueOf)) {
                String strA0c = AnonymousClass001.A0c(numValueOf, qm7.A04);
                if (strA0c != null) {
                    str = strA0c;
                }
                C52535Pp2 c52535Pp2 = new C52535Pp2();
                c52535Pp2.A00 = i3;
                c52535Pp2.A02 = str;
                c52535Pp2.A01 = iIntValue;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                mapA0w.put(numValueOf, c52535Pp2);
            }
            if (i3 != 0) {
                z = true;
                if (r13 != 0) {
                    break;
                }
                i2++;
                r13 = r13;
            } else {
                r13 = 1;
                r13 = 1;
                if (z) {
                    break;
                }
                i2++;
                r13 = r13;
            }
        }
        ?? r3 = new C52535Pp2[mapA0w.size()];
        Iterator itA10 = AnonymousClass001.A10(mapA0w);
        while (itA10.hasNext()) {
            r3[i] = C18P.A0g(itA10);
            i++;
        }
        A08 = z;
        A07 = r13;
        ?? A1N = AnonymousClass001.A1N(r13);
        int i4 = A1N;
        if (z) {
            i4 = A1N + 1;
        }
        A06 = i4;
        qm7.A05 = r3;
        A09 = true;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [boolean, int] */
    public static boolean A04(Qm7 qm7) {
        if (A09) {
            return true;
        }
        PackageManager packageManager = qm7.A00;
        if (packageManager == null) {
            AbstractC54007Qlg.A02("CameraInventory", "failed to load camera feature. PackageManager is null");
            return false;
        }
        if (packageManager.hasSystemFeature("android.hardware.camera")) {
            A07 = true;
        }
        if (packageManager.hasSystemFeature("android.hardware.camera.front")) {
            A08 = true;
        }
        ?? A1N = AnonymousClass001.A1N(A07 ? 1 : 0);
        int i = A1N;
        if (A08) {
            i = A1N + 1;
        }
        A06 = i;
        A09 = true;
        return true;
    }

    public int A05(int i, int i2, int i3) {
        if (i3 == -1) {
            return 0;
        }
        try {
            int i4 = ((i3 + 45) / 90) * 90;
            return A01(this, i).A01 == 0 ? ((i2 - i4) + HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH) % HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH : (i2 + i4) % HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH;
        } catch (CameraAccessException e) {
            AbstractC54007Qlg.A02("CameraInventory", AbstractC10760Rg.A1C("Failed to get info to calculate media rotation: ", e));
            return 0;
        }
    }

    public int A06(String str) {
        if (this.A05 == null) {
            A02(this);
        }
        C52535Pp2[] c52535Pp2Arr = this.A05;
        C06D.A02(c52535Pp2Arr);
        int length = c52535Pp2Arr.length;
        for (int i = 0; i < length; i++) {
            C52535Pp2 c52535Pp2 = this.A05[i];
            if (c52535Pp2.A02.equals(str)) {
                return c52535Pp2.A00;
            }
        }
        AbstractC54007Qlg.A02("CameraInventory", AbstractC10760Rg.A0Z("Failed to find camera facing for id: ", str));
        return 0;
    }

    public String A07(int i) {
        try {
            return A01(this, i).A02;
        } catch (CameraAccessException e) {
            throw C18N.A0r(AbstractC165597oP.A00(328), e);
        }
    }

    public boolean A08(int i) {
        if (A04(this)) {
            return i != 1 ? A08 : A07;
        }
        if (this.A05 == null) {
            A02(this);
        }
        if (this.A05 != null) {
            return A00(i == 1 ? 0 : 1) != -1;
        }
        AbstractC54007Qlg.A02("CameraInventory", "Failed to detect camera, cameraInfos was null");
        return false;
    }
}
