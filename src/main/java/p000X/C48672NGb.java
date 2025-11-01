package p000X;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.hardware.Camera;
import android.media.CamcorderProfile;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import com.google.common.base.Preconditions;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* renamed from: X.NGb */
/* loaded from: classes9.dex */
public final class C48672NGb {
    public int A00;
    public int A01;
    public int A02;
    public Camera.Size A03;
    public Camera A04;
    public EnumC46550MFa A05;
    public C0NH A06;
    public C47129Mcp A07;
    public C48695NKx A08;
    public C93824aL A09;
    public TriState A0A;
    public HTL A0B;
    public InterfaceC76673fl A0C;
    public FbSharedPreferences A0D;
    public C133746Pz A0E;
    public Executor A0F;

    public static final Camera.Size A00(EnumC46550MFa enumC46550MFa, Integer num, List list, int i, int i2) {
        AbstractC22360AkL.A1O(num, enumC46550MFa);
        if (list == null) {
            return null;
        }
        boolean zA1W = C18O.A1W(enumC46550MFa, EnumC46550MFa.A03);
        float f = i2 / i;
        int i3 = Integer.MAX_VALUE;
        int i4 = Integer.MAX_VALUE;
        if (!zA1W) {
            i4 = 0;
            i3 = 0;
        }
        Iterator it = list.iterator();
        Camera.Size size = null;
        Camera.Size size2 = null;
        while (it.hasNext()) {
            Camera.Size size3 = (Camera.Size) it.next();
            int i5 = size3.height;
            int i6 = size3.width;
            float f2 = i5 / i6;
            int i7 = i5 * i6;
            boolean z = !zA1W ? i7 <= i4 : i7 >= i4;
            boolean zA1Z = ECH.A1Z((Math.abs(f2 - f) > 0.01f ? 1 : (Math.abs(f2 - f) == 0.01f ? 0 : -1)));
            if (z && zA1Z) {
                i4 = i7;
                size = size3;
            }
            if (zA1W) {
                if (i7 < i3) {
                    i3 = i7;
                    size2 = size3;
                }
            } else if (i7 > i3) {
                i3 = i7;
                size2 = size3;
            }
        }
        if (size != null) {
            return size;
        }
        if (size2 == null) {
            return null;
        }
        C18960nH.A0F("CameraUtils", "Can not find a size that respects the desired proportions");
        return size2;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:137:0x004f A[PHI: r1
      0x004f: PHI (r1v6 int) = (r1v5 int), (r1v29 int), (r1v30 int), (r1v31 int) binds: [B:130:0x0038, B:132:0x003f, B:134:0x0046, B:136:0x004d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:156:0x00ef  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A01(C48672NGb c48672NGb, C48017MsA c48017MsA) throws IOException, MLU {
        int i;
        boolean z;
        List<String> supportedFocusModes;
        try {
            int i2 = c48672NGb.A01;
            C0R8 c0r8 = C0R8.$redex_init_class;
            Camera cameraOpen = Camera.open(i2);
            if (AbstractC09080Ik.A03()) {
                AbstractC09080Ik.A02(cameraOpen);
            }
            Preconditions.checkNotNull(cameraOpen);
            c48672NGb.A04 = cameraOpen;
            Camera.Parameters parameters = cameraOpen.getParameters();
            List<String> supportedFocusModes2 = parameters.getSupportedFocusModes();
            String strA00 = AbstractC50862Ofx.A00(214);
            if (supportedFocusModes2 != null && supportedFocusModes2.indexOf(strA00) >= 0) {
                parameters.setFocusMode(strA00);
            }
            int i3 = c48672NGb.A01;
            int i4 = 1;
            if (!CamcorderProfile.hasProfile(i3, 1)) {
                i4 = 6;
                if (!CamcorderProfile.hasProfile(i3, 6)) {
                    i4 = 5;
                    if (!CamcorderProfile.hasProfile(i3, 5)) {
                        i4 = 4;
                        if (CamcorderProfile.hasProfile(i3, 4)) {
                            CamcorderProfile camcorderProfile = CamcorderProfile.get(i3, i4);
                            if (camcorderProfile != null) {
                                List<Camera.Size> supportedPreviewSizes = parameters.getSupportedPreviewSizes();
                                int i5 = camcorderProfile.videoFrameWidth;
                                int i6 = camcorderProfile.videoFrameHeight;
                                Integer num = C0RG.A00;
                                Camera.Size sizeA00 = A00(c48672NGb.A05, num, supportedPreviewSizes, i5, i6);
                                c48672NGb.A03 = sizeA00;
                                if (sizeA00 == null) {
                                    C18960nH.A03(C48672NGb.class, "Camera preview size is null!");
                                    throw new MLU("Camera preview size is null!");
                                }
                                parameters.setPreviewSize(sizeA00.width, sizeA00.height);
                                List<Camera.Size> supportedPictureSizes = parameters.getSupportedPictureSizes();
                                Camera.Size size = c48672NGb.A03;
                                int i7 = size.width;
                                int i8 = size.height;
                                C24750yX.A0G(num, 3);
                                Camera.Size sizeA002 = A00(EnumC46550MFa.A02, num, supportedPictureSizes, i7, i8);
                                if (sizeA002 == null) {
                                    C18960nH.A03(C48672NGb.class, "Camera picture size is null!");
                                    throw new MLU("Camera picture size is null!");
                                }
                                parameters.setPictureSize(sizeA002.width, sizeA002.height);
                                try {
                                    c48672NGb.A04.setParameters(parameters);
                                    if (c48672NGb.A04 != null) {
                                        FbUserSession fbUserSessionA0F = ECI.A0F(c48672NGb.A0C);
                                        HTL htl = c48672NGb.A0B;
                                        Camera camera = c48672NGb.A04;
                                        boolean zA04 = c48672NGb.A04();
                                        AbstractC272018e.A0F(htl);
                                        try {
                                            C48695NKx c48695NKx = new C48695NKx();
                                            c48695NKx.A01 = 0;
                                            c48695NKx.A03 = new Rect(0, 0, 0, 0);
                                            c48695NKx.A05 = fbUserSessionA0F;
                                            C0NH c0nhA0D = C18O.A0D();
                                            C47129Mcp c47129Mcp = (C47129Mcp) AbstractC272018e.A05(132747);
                                            c48695NKx.A02 = new Matrix();
                                            c48695NKx.A04 = camera;
                                            c48695NKx.A06 = c0nhA0D;
                                            c48695NKx.A07 = c47129Mcp;
                                            Camera.Parameters parameters2 = camera.getParameters();
                                            if (parameters2 != null) {
                                                if (parameters2.getMaxNumFocusAreas() <= 0 || (supportedFocusModes = parameters2.getSupportedFocusModes()) == null) {
                                                    z = false;
                                                    c48695NKx.A0A = z;
                                                    c48695NKx.A0D = C18O.A1T(parameters2.getMaxNumMeteringAreas());
                                                } else {
                                                    int iIndexOf = supportedFocusModes.indexOf("auto");
                                                    z = true;
                                                    if (iIndexOf < 0) {
                                                    }
                                                    c48695NKx.A0A = z;
                                                    c48695NKx.A0D = C18O.A1T(parameters2.getMaxNumMeteringAreas());
                                                }
                                            }
                                            c48695NKx.A0E = zA04;
                                            C48695NKx.A01(c48695NKx);
                                            c48695NKx.A0B = true;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            AbstractC272018e.A0D();
                                            c48672NGb.A08 = c48695NKx;
                                            int i9 = parameters.getPreviewSize().width;
                                            int i10 = parameters.getPreviewSize().height;
                                            Rect rect = c48695NKx.A03;
                                            if (rect.width() != i9 || rect.height() != i10) {
                                                Rect rect2 = new Rect(0, 0, i9, i10);
                                                Rect rect3 = c48695NKx.A03;
                                                if (!rect3.equals(rect2)) {
                                                    rect3.set(rect2);
                                                    C48695NKx.A01(c48695NKx);
                                                }
                                            }
                                        } catch (Throwable th) {
                                            AbstractC272018e.A0D();
                                            throw th;
                                        }
                                    }
                                    c48672NGb.A03();
                                    List<int[]> supportedPreviewFpsRange = parameters.getSupportedPreviewFpsRange();
                                    EnumC46550MFa enumC46550MFa = c48672NGb.A05;
                                    C24750yX.A0G(enumC46550MFa, 1);
                                    int[] iArr = null;
                                    if (supportedPreviewFpsRange != null && !supportedPreviewFpsRange.isEmpty()) {
                                        boolean zA1W = C18O.A1W(enumC46550MFa, EnumC46550MFa.A03);
                                        int i11 = Integer.MAX_VALUE;
                                        for (int[] iArr2 : supportedPreviewFpsRange) {
                                            if (iArr != null) {
                                                if (zA1W) {
                                                    if (iArr2[0] < iArr[0]) {
                                                    }
                                                } else if (iArr2[1] >= 30000 && (i = iArr2[0]) < i11) {
                                                    iArr = iArr2;
                                                    i11 = i;
                                                }
                                            }
                                            iArr = iArr2;
                                        }
                                        if (iArr != null) {
                                            int i12 = iArr[0];
                                            parameters.setPreviewFpsRange(i12, i12);
                                        }
                                    }
                                    try {
                                        c48672NGb.A04.setPreviewTexture(c48017MsA.A00);
                                        try {
                                            C0R8.A01(c48672NGb.A04);
                                            return;
                                        } catch (RuntimeException unused) {
                                            c48672NGb.A0F.execute(new RunnableC49987O7h(c48672NGb));
                                            return;
                                        }
                                    } catch (IOException e) {
                                        c48672NGb.A06.DBI(AbstractC36434HSp.A00(239), "error setting the camera to the preview texture. Maybe because the phone isn't ics or above, maybe camera is already in use");
                                        throw new MLU(e.getMessage());
                                    }
                                } catch (RuntimeException e2) {
                                    c48672NGb.A06.softReport("QuickCamCameraManager", e2.getMessage(), e2);
                                    throw new MLU(e2.getMessage());
                                }
                            }
                        }
                    }
                }
            }
            throw AnonymousClass001.A0T("Couldn't find valid camcorder profile");
        } catch (RuntimeException e3) {
            c48672NGb.A06.softReport("QuickCamCameraManager", e3.getMessage(), e3);
            throw new MLU(e3.getMessage());
        }
    }

    public float A02() {
        int i;
        Camera.Size size = this.A03;
        if (size == null || (i = size.height) == 0) {
            return -1.0f;
        }
        float f = size.width / i;
        int iA00 = this.A09.A00();
        return (iA00 == 0 || iA00 == 2) ? 1.0f / f : f;
    }

    public void A03() {
        int rotation = this.A09.A02.getDefaultDisplay().getRotation();
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        Camera.getCameraInfo(this.A01, cameraInfo);
        int i = rotation * 90;
        int i2 = cameraInfo.facing;
        int i3 = cameraInfo.orientation;
        int i4 = (i2 == 1 ? 360 - ((i3 + i) % HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH) : (i3 - i) + HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH) % HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH;
        Camera camera = this.A04;
        if (camera != null) {
            camera.setDisplayOrientation(i4);
        }
        C48695NKx c48695NKx = this.A08;
        if (c48695NKx != null) {
            c48695NKx.A00 = i4;
            C48695NKx.A01(c48695NKx);
        }
    }

    public boolean A04() {
        TriState triState = this.A0A;
        if (triState != TriState.UNSET) {
            return triState == TriState.YES;
        }
        int i = this.A01;
        return i == this.A02 && i > 0;
    }
}
