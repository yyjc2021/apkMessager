package p000X;

import android.util.SparseArray;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.R4a, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54399R4a implements InterfaceC55931Rsh {
    public int A00 = 3;

    public C54399R4a() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.InterfaceC55931Rsh
    public void AFX() {
    }

    @Override // p000X.InterfaceC55931Rsh
    public C2D2 AbX(int i, int i2, int i3) {
        return null;
    }

    @Override // p000X.InterfaceC55931Rsh
    public void Cin(Function0 function0, int i, int i2) {
    }

    @Override // p000X.InterfaceC55931Rsh
    public void Cio(InterfaceC56121RwM interfaceC56121RwM, InterfaceC55966RtO interfaceC55966RtO, C52640Pqm c52640Pqm, Function0 function0, int i) {
        C24750yX.A0G(interfaceC55966RtO, 1);
        int i2 = this.A00;
        int i3 = 1;
        if (1 <= i2) {
            while (true) {
                int frameCount = (i + i3) % interfaceC56121RwM.getFrameCount();
                int iA06 = C18N.A06(interfaceC56121RwM) + frameCount;
                SparseArray sparseArray = c52640Pqm.A01;
                synchronized (sparseArray) {
                    if (sparseArray.get(iA06) == null && !interfaceC55966RtO.AI0(frameCount)) {
                        RWP rwp = new RWP(interfaceC56121RwM, interfaceC55966RtO, c52640Pqm, frameCount, iA06);
                        sparseArray.put(iA06, rwp);
                        c52640Pqm.A04.execute(rwp);
                    }
                }
                if (i3 == i2) {
                    break;
                } else {
                    i3++;
                }
            }
        }
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // p000X.InterfaceC55931Rsh
    public void onStop() {
    }
}
