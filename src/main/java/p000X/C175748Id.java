package p000X;

import android.graphics.Rect;
import androidx.window.sidecar.SidecarDeviceState;
import androidx.window.sidecar.SidecarDisplayFeature;
import androidx.window.sidecar.SidecarWindowLayoutInfo;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.8Id, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C175748Id {
    public static final C175758Ie A01 = new C175758Ie();
    public final Integer A00;

    public C175748Id(Integer num) {
        C24750yX.A0G(num, 1);
        this.A00 = num;
    }

    public static final boolean A00(SidecarDeviceState sidecarDeviceState, SidecarDeviceState sidecarDeviceState2) {
        if (!C24750yX.areEqual(sidecarDeviceState, sidecarDeviceState2)) {
            if (sidecarDeviceState != null) {
                C175758Ie c175758Ie = A01;
                if (c175758Ie.A02(sidecarDeviceState) == c175758Ie.A02(sidecarDeviceState2)) {
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v2, types: [X.0kr] */
    public final C1920993o A01(SidecarDeviceState sidecarDeviceState, SidecarWindowLayoutInfo sidecarWindowLayoutInfo) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ?? A0t;
        C208859wD c208859wD;
        C208849wC c208849wC;
        if (sidecarWindowLayoutInfo == null) {
            A0t = C17700kr.A00;
        } else {
            SidecarDeviceState sidecarDeviceState2 = new SidecarDeviceState();
            C175758Ie c175758Ie = A01;
            C175758Ie.A01(sidecarDeviceState2, c175758Ie.A02(sidecarDeviceState));
            List<SidecarDisplayFeature> listA00 = C175758Ie.A00(sidecarWindowLayoutInfo);
            C24750yX.A0G(listA00, 0);
            A0t = AnonymousClass001.A0t();
            for (SidecarDisplayFeature sidecarDisplayFeature : listA00) {
                C24750yX.A0G(sidecarDisplayFeature, 0);
                Integer num = this.A00;
                C21100A8h c21100A8h = C21100A8h.A00;
                int iA0A = AbstractC165627oS.A0A(num, c21100A8h, 2);
                S93 s93 = new S93();
                s93.A02 = sidecarDisplayFeature;
                s93.A03 = "SidecarAdapter";
                s93.A01 = num;
                s93.A00 = c21100A8h;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                SidecarDisplayFeature sidecarDisplayFeature2 = (SidecarDisplayFeature) s93.A00("Type must be either TYPE_FOLD or TYPE_HINGE", C21765Aa2.A00).A00("Feature bounds must not be 0", C21766Aa3.A00).A00("TYPE_FOLD must have 0 area", C21767Aa4.A00).A00("Feature be pinned to either left or top", C21768Aa5.A00).A01();
                if (sidecarDisplayFeature2 != null) {
                    int type = sidecarDisplayFeature2.getType();
                    if (type == 1) {
                        c208859wD = C208859wD.A01;
                    } else if (type == 2) {
                        c208859wD = C208859wD.A02;
                    }
                    int iA02 = c175758Ie.A02(sidecarDeviceState2);
                    if (iA02 != 0 && iA02 != 1) {
                        if (iA02 == 2) {
                            c208849wC = C208849wC.A02;
                        } else if (iA02 == iA0A || iA02 != 4) {
                            c208849wC = C208849wC.A01;
                        }
                        Rect rect = sidecarDisplayFeature.getRect();
                        C24750yX.A0C(rect);
                        A0t.add(new C21101A8i(new C40811qQ(rect), c208849wC, c208859wD));
                    }
                }
            }
        }
        return new C1920993o(A0t);
    }

    public final boolean A02(SidecarWindowLayoutInfo sidecarWindowLayoutInfo, SidecarWindowLayoutInfo sidecarWindowLayoutInfo2) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (C24750yX.areEqual(sidecarWindowLayoutInfo, sidecarWindowLayoutInfo2)) {
            return true;
        }
        if (sidecarWindowLayoutInfo != null && sidecarWindowLayoutInfo2 != null) {
            List listA00 = C175758Ie.A00(sidecarWindowLayoutInfo);
            List listA002 = C175758Ie.A00(sidecarWindowLayoutInfo2);
            if (listA00 == listA002) {
                return true;
            }
            if (listA00 != null && listA002 != null && listA00.size() == listA002.size()) {
                int size = listA00.size();
                for (int i = 0; i < size; i++) {
                    SidecarDisplayFeature sidecarDisplayFeature = (SidecarDisplayFeature) listA00.get(i);
                    SidecarDisplayFeature sidecarDisplayFeature2 = (SidecarDisplayFeature) listA002.get(i);
                    if (C24750yX.areEqual(sidecarDisplayFeature, sidecarDisplayFeature2) || (sidecarDisplayFeature != null && sidecarDisplayFeature2 != null && sidecarDisplayFeature.getType() == sidecarDisplayFeature2.getType() && C24750yX.areEqual(sidecarDisplayFeature.getRect(), sidecarDisplayFeature2.getRect()))) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public C175748Id() {
        this(C0RG.A0C);
    }
}
