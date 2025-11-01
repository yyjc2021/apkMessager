package p000X;

import android.graphics.Color;
import android.graphics.PointF;
import java.io.EOFException;
import java.util.ArrayList;

/* renamed from: X.5Mw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC112055Mw {
    public static final C111905Mh A00 = C111905Mh.A00("x", "y");

    public static float A00(C7BF c7bf) throws EOFException {
        Integer numA0E = c7bf.A0E();
        int iIntValue = numA0E.intValue();
        if (iIntValue == 6) {
            return (float) c7bf.A0B();
        }
        if (iIntValue != 0) {
            throw AbstractC10760Rg.A04("Unknown value for token of type ", AbstractC52911PvZ.A00(numA0E));
        }
        c7bf.A0I();
        float fA0B = (float) c7bf.A0B();
        while (c7bf.A0Q()) {
            c7bf.A0N();
        }
        c7bf.A0K();
        return fA0B;
    }

    public static int A01(C7BF c7bf) throws EOFException {
        c7bf.A0I();
        int iA0B = (int) (c7bf.A0B() * 255.0d);
        int iA0B2 = (int) (c7bf.A0B() * 255.0d);
        int iA0B3 = (int) (c7bf.A0B() * 255.0d);
        while (c7bf.A0Q()) {
            c7bf.A0N();
        }
        c7bf.A0K();
        return Color.argb(255, iA0B, iA0B2, iA0B3);
    }

    public static PointF A02(C7BF c7bf, float f) throws EOFException {
        float fA0B;
        float fA0B2;
        int iIntValue = c7bf.A0E().intValue();
        if (iIntValue == 6) {
            fA0B = (float) c7bf.A0B();
            fA0B2 = (float) c7bf.A0B();
            while (c7bf.A0Q()) {
                c7bf.A0N();
            }
        } else if (iIntValue == 0) {
            c7bf.A0I();
            fA0B = (float) c7bf.A0B();
            fA0B2 = (float) c7bf.A0B();
            while (c7bf.A0E() != C0RG.A01) {
                c7bf.A0N();
            }
            c7bf.A0K();
        } else {
            if (iIntValue != 2) {
                throw AbstractC10760Rg.A04("Unknown point starts with ", AbstractC52911PvZ.A00(c7bf.A0E()));
            }
            c7bf.A0J();
            fA0B = 0.0f;
            fA0B2 = 0.0f;
            while (c7bf.A0Q()) {
                int iA0D = c7bf.A0D(A00);
                if (iA0D == 0) {
                    fA0B = A00(c7bf);
                } else if (iA0D != 1) {
                    c7bf.A0M();
                    c7bf.A0N();
                } else {
                    fA0B2 = A00(c7bf);
                }
            }
            c7bf.A0L();
        }
        return new PointF(fA0B * f, fA0B2 * f);
    }

    public static ArrayList A03(C7BF c7bf, float f) {
        ArrayList arrayList = new ArrayList();
        c7bf.A0I();
        while (c7bf.A0E() == C0RG.A00) {
            c7bf.A0I();
            arrayList.add(A02(c7bf, f));
            c7bf.A0K();
        }
        c7bf.A0K();
        return arrayList;
    }
}
