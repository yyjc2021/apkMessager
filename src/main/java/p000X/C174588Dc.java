package p000X;

import android.opengl.Matrix;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.8Dc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C174588Dc {
    public boolean A00;
    public final List A02;
    public final List A03;
    public final float[] A05;
    public final C174348Cb A06;
    public final float[] A04 = new float[16];
    public final C8DF A01 = new C8DF();

    public C174588Dc(C174348Cb c174348Cb, List list) {
        float[] fArr = new float[16];
        this.A05 = fArr;
        this.A06 = c174348Cb;
        ArrayList arrayList = new ArrayList();
        this.A02 = arrayList;
        arrayList.clear();
        if (list != null) {
            for (Object obj : list) {
                if (obj != null) {
                    arrayList.add(obj);
                }
            }
        }
        this.A03 = new ArrayList();
        this.A00 = false;
        Matrix.setIdentityM(fArr, 0);
        float[] fArr2 = this.A04;
        Matrix.setIdentityM(fArr2, 0);
        Matrix.scaleM(fArr2, 0, 1.0f, -1.0f, 1.0f);
    }

    public void A00() {
        Iterator it = this.A02.iterator();
        while (it.hasNext()) {
            ((InterfaceC22239AiJ) it.next()).release();
        }
    }
}
