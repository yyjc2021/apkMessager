package p000X;

import android.content.pm.PackageManager;
import android.hardware.Camera;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import java.util.concurrent.ExecutionException;

/* renamed from: X.QkP, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53984QkP {
    public static int A03 = -1;
    public static volatile boolean A04;
    public static volatile boolean A05;
    public static volatile Camera.CameraInfo[] A06;
    public static volatile boolean A07;
    public PackageManager A00;
    public C53768Qag A01;
    public C53786QbC A02;

    /* JADX WARN: Removed duplicated region for block: B:13:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int A00(C53984QkP c53984QkP, int i) throws ExecutionException, InterruptedException {
        int i2;
        boolean z;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        boolean z2;
        if (A06 == null) {
            Boolean boolValueOf3 = null;
            A06 = null;
            c53984QkP.A01();
            Camera.CameraInfo[] cameraInfoArr = A06;
            if (cameraInfoArr != null) {
                boolean zA1R = AbstractC93754aD.A1R(i);
                i2 = 0;
                while (i2 < cameraInfoArr.length) {
                    if (cameraInfoArr[i2].facing != zA1R) {
                        i2++;
                    } else if (i2 == -1) {
                        if (i == 0) {
                            z = A04;
                        } else if (i == 1) {
                            z = A05;
                        }
                        if (z) {
                            PackageManager packageManager = c53984QkP.A00;
                            if (packageManager != null) {
                                boolValueOf = Boolean.valueOf(packageManager.hasSystemFeature(AbstractC165597oP.A00(47)));
                                boolValueOf2 = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.camera"));
                                boolValueOf3 = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.camera.front"));
                            } else {
                                boolValueOf = null;
                                boolValueOf2 = null;
                            }
                            StringBuilder sbA0o = AnonymousClass001.A0o("Camera 1 API - Could not get CameraInfo for CameraFacing id: ");
                            sbA0o.append(i);
                            sbA0o.append(" Number Of Cameras: ");
                            sbA0o.append(A03);
                            sbA0o.append(" ANY: ");
                            sbA0o.append(boolValueOf);
                            sbA0o.append(" BACK: ");
                            sbA0o.append(boolValueOf2);
                            sbA0o.append(" FRONT: ");
                            sbA0o.append(boolValueOf3);
                            Camera.CameraInfo[] cameraInfoArr2 = A06;
                            if (cameraInfoArr2 != null) {
                                sbA0o.append(" Camera Info size: ");
                                sbA0o.append(cameraInfoArr2.length);
                                sbA0o.append(" Camera ids: ");
                                for (Camera.CameraInfo cameraInfo : cameraInfoArr2) {
                                    sbA0o.append(cameraInfo.facing);
                                    sbA0o.append(" ");
                                }
                            } else {
                                sbA0o.append(" Camera Info NULL");
                            }
                            AbstractC54007Qlg.A02("CameraInventory", sbA0o.toString());
                            return -1;
                        }
                    }
                }
                i2 = -1;
                if (i == 0) {
                }
                if (z) {
                }
            } else {
                i2 = -1;
                if (i == 0) {
                }
                if (z) {
                }
            }
        } else {
            Camera.CameraInfo[] cameraInfoArr3 = A06;
            if (cameraInfoArr3 != null) {
                boolean zA1R2 = AbstractC93754aD.A1R(i);
                i2 = 0;
                while (i2 < cameraInfoArr3.length) {
                    if (cameraInfoArr3[i2].facing != zA1R2) {
                        i2++;
                    } else if (i2 == -1) {
                        if (i == 0) {
                            z2 = A04;
                        } else if (i == 1) {
                            z2 = A05;
                        }
                        if (z2) {
                        }
                    }
                }
                i2 = -1;
                if (i == 0) {
                }
                if (z2) {
                }
            } else {
                i2 = -1;
                if (i == 0) {
                }
                if (z2) {
                }
            }
        }
        return i2;
    }

    private void A01() throws ExecutionException, InterruptedException {
        if (A06 == null) {
            C53786QbC c53786QbC = this.A02;
            if (c53786QbC.A09()) {
                A02();
                return;
            }
            try {
                c53786QbC.A01(new P3R(1), new RYD(this, 10)).get();
            } catch (InterruptedException | ExecutionException e) {
                AbstractC54007Qlg.A02("CameraInventory", AbstractC10760Rg.A1C("failed to load camera infos: ", e));
            }
        }
    }

    public static void A02() {
        if (A06 == null) {
            int numberOfCameras = Camera.getNumberOfCameras();
            Camera.CameraInfo[] cameraInfoArr = new Camera.CameraInfo[numberOfCameras];
            boolean z = false;
            boolean z2 = false;
            for (int i = 0; i < numberOfCameras; i++) {
                Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
                Camera.getCameraInfo(i, cameraInfo);
                cameraInfoArr[i] = cameraInfo;
                int i2 = cameraInfo.facing;
                if (i2 == 0) {
                    z2 = true;
                } else if (i2 == 1) {
                    z = true;
                }
            }
            A06 = cameraInfoArr;
            A05 = z;
            A04 = z2;
            A03 = 0;
            if (A04) {
                A03++;
            }
            if (A05) {
                A03++;
            }
            A07 = true;
        }
    }

    public static boolean A03(C53984QkP c53984QkP) {
        if (A07) {
            return true;
        }
        PackageManager packageManager = c53984QkP.A00;
        if (packageManager == null) {
            AbstractC54007Qlg.A02("CameraInventory", "failed to load camera feature. PackageManager is null");
            return false;
        }
        if (packageManager.hasSystemFeature("android.hardware.camera")) {
            A04 = true;
        }
        if (packageManager.hasSystemFeature("android.hardware.camera.front")) {
            A05 = true;
        }
        A03 = 0;
        if (A04) {
            A03++;
        }
        if (A05) {
            A03++;
        }
        A07 = true;
        return true;
    }

    public int A04(int i) throws ExecutionException, InterruptedException {
        int iA00 = A00(this, i);
        if (iA00 == -1) {
            throw AbstractC50864Ofz.A11("Could not load CameraInfo for CameraFacing: ", i);
        }
        Camera.CameraInfo[] cameraInfoArr = A06;
        C06D.A02(cameraInfoArr);
        Camera.CameraInfo cameraInfo = cameraInfoArr[iA00];
        if (cameraInfo != null) {
            return cameraInfo.orientation;
        }
        return 0;
    }

    public int A05(int i, int i2) {
        if (A06 == null) {
            if (AbstractC36437HSs.A15() != Thread.currentThread()) {
                AbstractC54007Qlg.A02("CameraInventory", "Loading camera info on the UI thread");
            }
            A01();
        }
        if (i2 != -1) {
            int iA00 = A00(this, i);
            Camera.CameraInfo[] cameraInfoArr = A06;
            C06D.A02(cameraInfoArr);
            if (iA00 < cameraInfoArr.length) {
                Camera.CameraInfo cameraInfo = A06[iA00];
                int i3 = ((i2 + 45) / 90) * 90;
                int i4 = cameraInfo.facing;
                int i5 = cameraInfo.orientation;
                int i6 = i5 + i3;
                if (i4 == 1) {
                    i6 = (i5 - i3) + HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH;
                }
                return i6 % HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH;
            }
            AbstractC54007Qlg.A02("CameraInventory", AbstractC10760Rg.A0V("No CameraInfo found for camera id: ", iA00));
        }
        return 0;
    }
}
