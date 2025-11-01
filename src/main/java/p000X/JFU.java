package p000X;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;

/* loaded from: classes8.dex */
public abstract class JFU {
    public static final Path A00(int i) {
        Path pathA0W = AbstractC36435HSq.A0W();
        pathA0W.moveTo(428.8f, 0.46f);
        pathA0W.cubicTo(261.14f, 4.97f, 138.6f, 20.73f, 91.25f, 43.86f);
        pathA0W.cubicTo(72.16f, 53.19f, 56.36f, 68.21f, 46.07f, 86.78f);
        pathA0W.cubicTo(21.97f, 130.29f, 5.95f, 248.64f, 0.7f, 421.78f);
        pathA0W.cubicTo(-0.61f, 465.2f, 0.02f, 596.23f, 1.73f, 632.78f);
        pathA0W.cubicTo(6.99f, 745.8f, 14.89f, 820.98f, 27.41f, 877.28f);
        pathA0W.cubicTo(39.56f, 931.88f, 56.61f, 958.11f, 91.3f, 975.53f);
        pathA0W.cubicTo(137.19f, 998.59f, 252.85f, 1013.76f, 421.8f, 1018.88f);
        pathA0W.cubicTo(465.21f, 1020.19f, 596.25f, 1019.56f, 632.8f, 1017.86f);
        pathA0W.cubicTo(787.2f, 1010.67f, 886.22f, 996.67f, 926.8f, 976.29f);
        pathA0W.cubicTo(953.18f, 963.05f, 972.33f, 940.81f, 982.71f, 911.36f);
        pathA0W.cubicTo(1001.67f, 857.63f, 1014.35f, 747.7f, 1018.89f, 597.78f);
        pathA0W.cubicTo(1020.2f, 554.37f, 1019.57f, 423.34f, 1017.87f, 386.78f);
        pathA0W.cubicTo(1010.64f, 231.49f, 996.64f, 132.99f, 976.02f, 92.28f);
        pathA0W.cubicTo(965.14f, 70.82f, 948.35f, 54.09f, 926.8f, 43.27f);
        pathA0W.cubicTo(882.93f, 21.25f, 765.77f, 5.93f, 601.8f, 0.78f);
        pathA0W.cubicTo(574.59f, -0.07f, 456.65f, -0.29f, 428.8f, 0.46f);
        pathA0W.close();
        Matrix matrixA0T = AbstractC36435HSq.A0T();
        RectF rectFA0a = AbstractC36435HSq.A0a();
        pathA0W.computeBounds(rectFA0a, true);
        float f = i;
        matrixA0T.setScale(f / rectFA0a.width(), f / rectFA0a.height(), 0.0f, 0.0f);
        pathA0W.transform(matrixA0T);
        return pathA0W;
    }
}
