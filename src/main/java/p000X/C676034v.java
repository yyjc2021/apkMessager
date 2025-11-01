package p000X;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;

/* renamed from: X.34v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C676034v extends C4I6 {
    public static final C676034v A01 = new C676034v();
    public static final int[] A04 = {15335435, 34420479, 23592980, 61680819};
    public static final String[] A02 = {"APP_START", "NAVIGATION_EVENT", "SCROLL", "VIDEO_RENDER"};
    public static final boolean[] A03 = {true, false, false, false};
    public static C0MK[] A00 = {A00(), A00(), A00(), A00()};

    public static C0MK A00() {
        return new C0MK(new ArrayList(), new ArrayList(), new ArrayList());
    }

    public static void A01(Iterator it) {
        ((Function0) it.next()).invoke();
    }

    @Override // p000X.InterfaceC09520Lc
    public AnonymousClass055 getListenerMarkers() {
        return new AnonymousClass055(Arrays.copyOf(A04, 4), null);
    }

    @Override // p000X.InterfaceC09520Lc
    public String getName() {
        return "ig_executor_app_start_listener";
    }

    @Override // p000X.C4I6, p000X.InterfaceC09520Lc
    public void onMarkerStart(InterfaceC09780Mr interfaceC09780Mr) {
        C24750yX.A0G(interfaceC09780Mr, 0);
        int markerId = interfaceC09780Mr.getMarkerId();
        if (markerId == 23592980) {
            A03[1] = true;
            Iterator it = ((Iterable) A00[1].first).iterator();
            while (it.hasNext()) {
                A01(it);
            }
            return;
        }
        if (markerId == 34420479) {
            A03[2] = true;
            Iterator it2 = ((Iterable) A00[2].first).iterator();
            while (it2.hasNext()) {
                A01(it2);
            }
            return;
        }
        if (markerId == 61680819) {
            A03[3] = true;
            Iterator it3 = ((Iterable) A00[3].first).iterator();
            while (it3.hasNext()) {
                A01(it3);
            }
        }
    }

    @Override // p000X.InterfaceC09520Lc
    public void onMarkerStop(InterfaceC09780Mr interfaceC09780Mr) {
        C24750yX.A0G(interfaceC09780Mr, 0);
        switch (interfaceC09780Mr.getMarkerId()) {
            case 15335435:
                A03[0] = false;
                Iterator it = ((Iterable) A00[0].second).iterator();
                while (it.hasNext()) {
                    A01(it);
                }
                break;
            case 23592980:
                A03[1] = false;
                Iterator it2 = ((Iterable) A00[1].second).iterator();
                while (it2.hasNext()) {
                    A01(it2);
                }
                break;
            case 34420479:
                A03[2] = false;
                Iterator it3 = ((Iterable) A00[2].second).iterator();
                while (it3.hasNext()) {
                    A01(it3);
                }
                break;
            case 61680819:
                A03[3] = false;
                Iterator it4 = ((Iterable) A00[3].second).iterator();
                while (it4.hasNext()) {
                    A01(it4);
                }
                break;
        }
    }
}
