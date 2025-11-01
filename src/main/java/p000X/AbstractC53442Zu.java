package p000X;

import android.content.Context;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.List;

/* renamed from: X.2Zu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC53442Zu {
    public static final Path A00(Context context, float f, float f2, float f3, float f4) {
        C24750yX.A0G(context, 0);
        int iA00 = C0CS.A00(context, f2);
        float f5 = (f * 0.5f) / f2;
        float f6 = f2 / 2.0f;
        List<C190468y2> listA1H = AbstractC16250gj.A1H(new C190468y2(f5, (((f3 / 2.0f) + f4) - f6) / f2, AbstractC53522a2.A00(), 1), new C190468y2(f5, (((0.0f / 2.0f) + 0.0f) - f6) / f2, ((C53532a3) C272118f.A01(65555)).A01() ? 45.0f : 315.0f, 1));
        float f7 = iA00;
        float f8 = f7 / 2.0f;
        RectF rectF = new RectF(0.0f, 0.0f, f7, f7);
        Path path = new Path();
        Path.Direction direction = Path.Direction.CW;
        path.addOval(rectF, direction);
        path.close();
        for (C190468y2 c190468y2 : listA1H) {
            path.op(path, C18Q.A08(direction, new RectF(0.0f, 0.0f, f7, f7), c190468y2.A00, c190468y2.A02 * 2.0f * f8, c190468y2.A01 * 2.0f * f8), Path.Op.DIFFERENCE);
        }
        path.close();
        return path;
    }

    public static final Path A01(Context context, float f, float f2, float f3, float f4, int i, boolean z) {
        C24750yX.A0G(context, 0);
        int iA00 = C0CS.A00(context, f2);
        if (i == 0) {
            if (z) {
                return AbstractC53542a4.A00((f * 0.5f) / f2, (((f3 / 2.0f) + f4) - (f2 / 2.0f)) / f2, AbstractC53522a2.A00(), iA00);
            }
            float f5 = iA00;
            RectF rectF = new RectF(0.0f, 0.0f, f5, f5);
            Path path = new Path();
            path.addOval(rectF, Path.Direction.CW);
            path.close();
            return path;
        }
        if (z) {
            return AbstractC53542a4.A01((f * 0.5f) / f2, (((f3 / 2.0f) + f4) - (f2 / 2.0f)) / f2, AbstractC53522a2.A00(), iA00, i);
        }
        int iA002 = C0CS.A00(context, f2);
        Path path2 = new Path();
        float f6 = iA002;
        RectF rectF2 = new RectF(0.0f, 0.0f, f6, f6);
        float f7 = i;
        path2.addRoundRect(rectF2, f7, f7, Path.Direction.CW);
        path2.close();
        return path2;
    }
}
