package p000X;

import android.content.Context;
import android.net.Uri;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.Matrix;
import java.io.File;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RBT implements InterfaceC55825RqL {
    @Override // p000X.InterfaceC55825RqL
    public InterfaceC56029Rua AJH(Context context, EGLContext eGLContext, EGLDisplay eGLDisplay, EGLSurface eGLSurface, C8DN c8dn, InterfaceC55907Rs9 interfaceC55907Rs9, C53733QZw c53733QZw, C53734QZx c53734QZx, C54044Qmv c54044Qmv, QSX qsx, Integer num) {
        C53733QZw c53733QZwA04;
        C24750yX.A0G(num, 3);
        RBQ rbq = new RBQ();
        if (interfaceC55907Rs9 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        rbq.A08 = interfaceC55907Rs9;
        rbq.A06 = QTA.A00();
        rbq.A0E = num;
        float[] fArr = new float[16];
        rbq.A0K = fArr;
        float[] fArr2 = new float[16];
        rbq.A0H = fArr2;
        float[] fArr3 = new float[16];
        rbq.A0J = fArr3;
        float[] fArr4 = new float[16];
        rbq.A0I = fArr4;
        C8DF c8df = new C8DF();
        c8df.A01 = null;
        float[] fArr5 = C8DF.A06;
        c8df.A04 = fArr5;
        c8df.A05 = fArr5;
        c8df.A03 = fArr5;
        rbq.A0A = c8df;
        rbq.A01 = -12345;
        rbq.A0C = c53734QZx;
        rbq.A03 = eGLContext;
        rbq.A04 = eGLDisplay;
        rbq.A05 = eGLSurface;
        boolean z = c53734QZx.A0N;
        rbq.A0G = z;
        if (z) {
            List listA0t = c53734QZx.A0J;
            if (listA0t == null) {
                listA0t = AnonymousClass001.A0t();
                c53734QZx.A0J = listA0t;
            }
            if (listA0t.isEmpty()) {
                ArrayList arrayListA0v = AnonymousClass001.A0v(listA0t);
                arrayListA0v.add(new RA5(false));
                c53734QZx.A0J = arrayListA0v;
            }
        }
        List list = rbq.A0C.A0J;
        if (list == null) {
            list = C17700kr.A00;
        }
        rbq.A0F = list;
        rbq.A0D = qsx;
        rbq.A0B = c53733QZw;
        if (c53733QZw == null && c54044Qmv != null) {
            HashMap mapA0E = c54044Qmv.A0E(PfR.A05);
            if (mapA0E == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            C52857Pud c52857Pud = AbstractC50864Ofz.A0e(((C53778Qax) ((Map.Entry) C18N.A0o(AnonymousClass001.A10(mapA0E))).getValue()).A04, 0).A04;
            URL url = c52857Pud.A02;
            if (url != null) {
                c53733QZwA04 = AbstractC54083QoE.A03(context, AbstractC93734aB.A0F(String.valueOf(url)), false);
            } else {
                File file = c52857Pud.A01;
                AbstractC54086QoK.A08(file);
                c53733QZwA04 = AbstractC54083QoE.A04(context, Uri.fromFile(file).toString(), false);
            }
            rbq.A0B = c53733QZwA04;
        }
        Matrix.setIdentityM(fArr, 0);
        Matrix.setIdentityM(fArr3, 0);
        QTA.A01(c53734QZx, fArr2, fArr4);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return rbq;
    }

    @Override // p000X.InterfaceC55825RqL
    public boolean BRb() {
        return false;
    }
}
