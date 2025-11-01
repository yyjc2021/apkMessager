package p000X;

import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraExtensionCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.os.Build;
import android.util.Size;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: X.P3d, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51798P3d extends QYE {
    public int A00;
    public Boolean A01;
    public final CameraExtensionCharacteristics A02;
    public final QYE A03;
    public final List A04;
    public final Map A06 = AnonymousClass001.A0w();
    public final Map A0A = AnonymousClass001.A0w();
    public final Map A09 = AnonymousClass001.A0w();
    public final Map A08 = AnonymousClass001.A0w();
    public final Map A07 = AnonymousClass001.A0w();
    public final Map A05 = AnonymousClass001.A0w();

    public C51798P3d(CameraExtensionCharacteristics cameraExtensionCharacteristics, QYE qye) {
        this.A00 = -1;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        this.A04 = arrayListA0t;
        this.A01 = null;
        this.A03 = qye;
        this.A02 = cameraExtensionCharacteristics;
        AnonymousClass001.A1J(arrayListA0t, -1);
        this.A00 = -1;
    }

    private List A00(CameraExtensionCharacteristics cameraExtensionCharacteristics, C53392QFd c53392QFd, int i, int i2, int i3) {
        List listEmptyList;
        HashSet hashSetA0y;
        if (cameraExtensionCharacteristics == null) {
            return Collections.emptyList();
        }
        List<Size> extensionSupportedSizes = i == 1 ? cameraExtensionCharacteristics.getExtensionSupportedSizes(i3, i2) : cameraExtensionCharacteristics.getExtensionSupportedSizes(i3, SurfaceTexture.class);
        if (extensionSupportedSizes == null || extensionSupportedSizes.isEmpty()) {
            listEmptyList = Collections.emptyList();
        } else {
            int size = extensionSupportedSizes.size();
            ArrayList arrayListA0u = AnonymousClass001.A0u(size);
            for (int i4 = 0; i4 < size; i4++) {
                arrayListA0u.add(new C53992Qki(extensionSupportedSizes.get(i4).getWidth(), extensionSupportedSizes.get(i4).getHeight()));
            }
            listEmptyList = Collections.unmodifiableList(arrayListA0u);
        }
        List listA13 = AbstractC50863Ofy.A13(c53392QFd, this.A03);
        if (listA13.size() < listEmptyList.size()) {
            hashSetA0y = C18N.A0y(listA13);
            listA13 = listEmptyList;
        } else {
            hashSetA0y = C18N.A0y(listEmptyList);
        }
        int size2 = listA13.size();
        int size3 = hashSetA0y.size();
        ArrayList arrayListA0u2 = AnonymousClass001.A0u(size3);
        for (int i5 = 0; i5 < size2; i5++) {
            Object obj = listA13.get(i5);
            if (hashSetA0y.contains(obj)) {
                arrayListA0u2.add(obj);
                if (arrayListA0u2.size() == size3) {
                    return arrayListA0u2;
                }
            }
        }
        return arrayListA0u2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0049, code lost:
    
        if (r0.contains(r1) != false) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00eb  */
    @Override // p000X.QYE
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A02(C53392QFd c53392QFd) {
        Map map;
        int i;
        Integer numValueOf;
        CameraExtensionCharacteristics cameraExtensionCharacteristics;
        int i2;
        C53392QFd c53392QFd2;
        int i3;
        int i4 = this.A00;
        if (-1 != i4) {
            int i5 = c53392QFd.A00;
            if (i5 == 41) {
                return this.A04;
            }
            if (i5 != 52) {
                i3 = 1;
                i3 = 1;
                if (i5 != 71) {
                    if (i5 == 84) {
                        return Boolean.TRUE;
                    }
                    if (i5 != 89) {
                        if (i5 == 49) {
                            map = this.A08;
                            if (!AbstractC50863Ofy.A1U(map, i4)) {
                                i = this.A00;
                                numValueOf = Integer.valueOf(i);
                                cameraExtensionCharacteristics = this.A02;
                                c53392QFd2 = QYE.A12;
                                i2 = 256;
                                map.put(numValueOf, A00(cameraExtensionCharacteristics, c53392QFd2, i3, i2, i));
                            }
                        } else if (i5 == 50) {
                            map = this.A0A;
                            if (!AbstractC50863Ofy.A1U(map, i4)) {
                                i = this.A00;
                                numValueOf = Integer.valueOf(i);
                                cameraExtensionCharacteristics = this.A02;
                                c53392QFd2 = QYE.A16;
                                i3 = 0;
                                i2 = 0;
                                map.put(numValueOf, A00(cameraExtensionCharacteristics, c53392QFd2, i3, i2, i));
                            }
                        } else {
                            if (i5 == 92) {
                                Boolean bool = this.A01;
                                if (bool != null) {
                                    return bool;
                                }
                                Boolean boolValueOf = Build.VERSION.SDK_INT >= 35 ? Boolean.valueOf(AbstractC165607oQ.A1b(A00(this.A02, QYE.A1B, 1, 4101, i4))) : Boolean.FALSE;
                                this.A01 = boolValueOf;
                                return boolValueOf;
                            }
                            if (i5 != 93) {
                                switch (i5) {
                                    case 79:
                                    case 80:
                                    case 81:
                                        CaptureRequest.Key key = CaptureRequest.CONTROL_AF_MODE;
                                        Set set = (Set) AbstractC93744aC.A0h(this.A05, i4);
                                        if (set != null) {
                                            break;
                                        }
                                        break;
                                    default:
                                        return this.A03.A02(c53392QFd);
                                }
                            } else {
                                map = this.A07;
                                if (!AbstractC50863Ofy.A1U(map, i4) && Build.VERSION.SDK_INT >= 35) {
                                    i = this.A00;
                                    numValueOf = Integer.valueOf(i);
                                    cameraExtensionCharacteristics = this.A02;
                                    c53392QFd2 = QYE.A1B;
                                    i2 = 4101;
                                    map.put(numValueOf, A00(cameraExtensionCharacteristics, c53392QFd2, i3, i2, i));
                                }
                            }
                        }
                    }
                    return Boolean.FALSE;
                }
                map = this.A06;
                if (!AbstractC50863Ofy.A1U(map, i4)) {
                    Map map2 = this.A09;
                    if (!AbstractC50863Ofy.A1U(map2, this.A00)) {
                        int i6 = this.A00;
                        map2.put(Integer.valueOf(i6), A00(this.A02, QYE.A0v, 1, 35, i6));
                    }
                    List list = (List) AbstractC93744aC.A0h(map2, this.A00);
                    list.getClass();
                    if (!list.isEmpty()) {
                        boolean z = AbstractC50864Ofz.A1a(QYE.A0i, this.A03);
                        C18N.A1M(Boolean.valueOf(z), map, this.A00);
                    }
                }
            } else {
                map = this.A09;
                if (!AbstractC50863Ofy.A1U(map, i4)) {
                    i = this.A00;
                    numValueOf = Integer.valueOf(i);
                    cameraExtensionCharacteristics = this.A02;
                    i2 = 35;
                    c53392QFd2 = QYE.A0v;
                    i3 = 1;
                    map.put(numValueOf, A00(cameraExtensionCharacteristics, c53392QFd2, i3, i2, i));
                }
            }
            return AbstractC93744aC.A0h(map, this.A00);
        }
        return this.A03.A02(c53392QFd);
    }

    public void A03(int i) {
        this.A00 = i;
        if (i != -1) {
            Map map = this.A05;
            Integer numValueOf = Integer.valueOf(i);
            if (map.containsKey(numValueOf)) {
                return;
            }
            map.put(numValueOf, this.A02.getAvailableCaptureRequestKeys(i));
        }
    }
}
