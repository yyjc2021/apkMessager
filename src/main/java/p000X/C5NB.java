package p000X;

import android.graphics.Path;
import android.graphics.PointF;
import java.util.List;

/* renamed from: X.5NB, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C5NB {
    public static final PointF A00 = new PointF();

    public static int A00(float f, float f2) {
        int i = (int) f;
        int i2 = (int) f2;
        int i3 = i / i2;
        int i4 = i % i2;
        if (!C18O.A1S(i ^ i2) && i4 != 0) {
            i3--;
        }
        return i - (i2 * i3);
    }

    public static void A01(Path path, C5NH c5nh) {
        path.reset();
        PointF pointF = c5nh.A00;
        path.moveTo(pointF.x, pointF.y);
        PointF pointF2 = A00;
        pointF2.set(pointF.x, pointF.y);
        int i = 0;
        while (true) {
            List list = c5nh.A02;
            if (i >= list.size()) {
                break;
            }
            C5NG c5ng = (C5NG) list.get(i);
            PointF pointF3 = c5ng.A00;
            PointF pointF4 = c5ng.A01;
            PointF pointF5 = c5ng.A02;
            if (pointF3.equals(pointF2) && pointF4.equals(pointF5)) {
                path.lineTo(pointF5.x, pointF5.y);
            } else {
                path.cubicTo(pointF3.x, pointF3.y, pointF4.x, pointF4.y, pointF5.x, pointF5.y);
            }
            pointF2.set(pointF5.x, pointF5.y);
            i++;
        }
        if (c5nh.A01) {
            path.close();
        }
    }

    public static void A02(InterfaceC165247nc interfaceC165247nc, C127275z8 c127275z8, C127275z8 c127275z82, List list, int i) {
        if (c127275z8.A01(interfaceC165247nc.getName(), i)) {
            String name = interfaceC165247nc.getName();
            C127275z8 c127275z83 = new C127275z8(c127275z82);
            c127275z83.A01.add(name);
            C127275z8 c127275z84 = new C127275z8(c127275z83);
            c127275z84.A00 = interfaceC165247nc;
            list.add(c127275z84);
        }
    }
}
