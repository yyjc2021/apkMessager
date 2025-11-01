package com.facebook.flexlayout;

import com.facebook.flexlayout.layoutoutput.MeasureOutput;
import p000X.AnonymousClass001;
import p000X.C22741Aqp;
import p000X.C22745Aqu;
import p000X.C22746Aqv;
import p000X.C37001Hgq;
import p000X.C49632Go;
import p000X.HTZ;
import p000X.InterfaceC44614KzY;
import p000X.InterfaceC89304El;

/* loaded from: classes6.dex */
public abstract class FlexLayoutNativeMeasureCallback {
    public final float baselineNative(int i, float f, float f2) {
        throw AnonymousClass001.A0T("Baseline function isn't defined!");
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0139  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final MeasureOutput measureNative(int i, float f, float f2, float f3, float f4, float f5, float f6) {
        HTZ htz;
        InterfaceC44614KzY c37001Hgq;
        float width;
        int height;
        float f7 = f2;
        C22745Aqu c22745Aqu = (C22745Aqu) this;
        C22746Aqv c22746Aqv = c22745Aqu.A01[i].A00;
        InterfaceC89304El interfaceC89304El = c22746Aqv.A01;
        if (interfaceC89304El instanceof HTZ) {
            htz = (HTZ) interfaceC89304El;
            if (htz.A05 != 13320) {
                htz = null;
            }
        }
        boolean z = htz != null;
        HTZ htzA03 = C22741Aqp.A03(interfaceC89304El);
        float[] fArr = null;
        if (!z && htzA03 != null) {
            float fA01 = C22741Aqp.A01(htzA03, 61);
            float fA012 = C22741Aqp.A01(htzA03, 57);
            float fA013 = C22741Aqp.A01(htzA03, 58);
            float fA014 = C22741Aqp.A01(htzA03, 55);
            float fA015 = C22741Aqp.A01(htzA03, 59);
            float fA016 = C22741Aqp.A01(htzA03, 56);
            if (!Float.isNaN(fA01) || !Float.isNaN(fA012) || !Float.isNaN(fA013) || !Float.isNaN(fA014) || !Float.isNaN(fA015) || !Float.isNaN(fA016)) {
                fArr = new float[]{fA01, fA012, fA013, fA014, fA015, fA016};
            }
        }
        if (fArr == null) {
            if (Float.isNaN(f7)) {
                f7 = f5;
            }
            c37001Hgq = interfaceC89304El.AD9(c22746Aqv.A00, C22746Aqv.A00(f, f7), C22746Aqv.A00(f3, f4));
            width = c37001Hgq.getWidth();
            height = c37001Hgq.getHeight();
        } else {
            boolean z2 = c22746Aqv.A02;
            if (!z2) {
                float f8 = fArr[5];
                if (Float.isNaN(f8)) {
                    f8 = fArr[1];
                    if (Float.isNaN(f8)) {
                        f8 = 0.0f;
                    }
                }
                int iRound = Math.round(f8);
                if (z2) {
                    float f9 = fArr[5];
                    if (Float.isNaN(f9)) {
                        f9 = fArr[2];
                        if (Float.isNaN(f9)) {
                            f9 = 0.0f;
                        }
                    }
                    int iRound2 = iRound + Math.round(f9);
                    float f10 = fArr[0];
                    if (Float.isNaN(f10)) {
                        f10 = 0.0f;
                    }
                    int iRound3 = Math.round(f10);
                    float f11 = fArr[3];
                    if (Float.isNaN(f11)) {
                        f11 = 0.0f;
                    }
                    int iRound4 = iRound3 + Math.round(f11);
                    C49632Go c49632Go = c22746Aqv.A00;
                    float f12 = iRound2;
                    int iA00 = C22746Aqv.A00(f - f12, f2 - f12);
                    float f13 = iRound4;
                    c37001Hgq = new C37001Hgq(interfaceC89304El.AD9(c49632Go, iA00, C22746Aqv.A00(f3 - f13, f4 - f13)), fArr, z2);
                    width = c37001Hgq.getWidth();
                    height = c37001Hgq.getHeight();
                }
            }
        }
        MeasureOutput measureOutput = new MeasureOutput(width, height, Float.NaN, c37001Hgq);
        c22745Aqu.A00.measureResults[i] = measureOutput.measureResult;
        return measureOutput;
    }
}
