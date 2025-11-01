package p000X;

import com.facebook.messaging.montage.composer.canvas.CanvasEditorView;
import redex.C$StoreFenceHelper;

/* renamed from: X.JDm, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC40417JDm {
    /* JADX WARN: Removed duplicated region for block: B:30:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006d A[PHI: r12 r13
      0x006d: PHI (r12v3 int) = (r12v1 int), (r12v0 int) binds: [B:37:0x0049, B:33:0x0041] A[DONT_GENERATE, DONT_INLINE]
      0x006d: PHI (r13v3 int) = (r13v1 int), (r13v0 int) binds: [B:37:0x0049, B:33:0x0041] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C40310J9f A00(CanvasEditorView canvasEditorView, C5VV c5vv, int i, int i2, int i3, int i4) {
        int i5;
        double d;
        double d2;
        double d3;
        double d4;
        int width = canvasEditorView.getWidth();
        int height = canvasEditorView.getHeight();
        int i6 = i3;
        if (i4 == 1) {
            i6 = 0;
            if (i3 != 0) {
                i6 = 3;
                if (i3 != 1) {
                    if (i3 == 2) {
                        i6 = 2;
                    } else {
                        if (i3 != 3) {
                            throw AnonymousClass001.A0L("Invalid rotation.");
                        }
                        i6 = 1;
                    }
                }
            }
        }
        C5VV c5vv2 = C5VV.A03;
        if (c5vv == c5vv2) {
            i5 = 1;
            if (i6 != 0) {
                if (i6 == 1) {
                    i5 = 0;
                } else if (i6 != 2) {
                    if (i6 != 3) {
                        throw AnonymousClass001.A0L("Invalid rotation.");
                    }
                    i5 = 0;
                }
            }
        } else if (c5vv == C5VV.A04 && i6 == 0) {
            i5 = 1;
            if (i2 <= i) {
            }
        } else {
            i5 = i6;
        }
        if (i4 == 1 || i4 == 2) {
            if (i3 != 0 && i3 != 2) {
                i2 = i;
                i = i2;
            }
            if (c5vv == c5vv2) {
                d = i2;
                d2 = width / d;
                d3 = height;
                d4 = i;
            } else {
                d = i;
                d2 = width / d;
                d3 = height;
                d4 = i2;
            }
        }
        double dMin = Math.min(d2, d3 / d4);
        int i7 = (int) (d4 * dMin);
        int i8 = new int[]{(int) (dMin * d), i7}[0];
        C40310J9f c40310J9f = new C40310J9f();
        c40310J9f.A02 = i8;
        c40310J9f.A00 = i7;
        c40310J9f.A01 = i5;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c40310J9f;
    }
}
