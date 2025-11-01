package com.facebook.rsys.odin.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165647oU;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C1RM;
import p000X.C51284OpR;
import p000X.InterfaceC881448s;

/* loaded from: classes10.dex */
public class PredictionResult {
    public static InterfaceC881448s CONVERTER = C51284OpR.A00(25);
    public static long sMcfTypeId;
    public final String errorMessage;
    public final boolean success;
    public final float value;

    public PredictionResult(boolean z, float f, String str) {
        AbstractC165607oQ.A1W(z);
        C1RM.A00(Float.valueOf(f));
        C1RM.A00(str);
        this.success = z;
        this.value = f;
        this.errorMessage = str;
    }

    public static native PredictionResult createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof PredictionResult) {
                PredictionResult predictionResult = (PredictionResult) obj;
                if (this.success != predictionResult.success || this.value != predictionResult.value || !this.errorMessage.equals(predictionResult.errorMessage)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.errorMessage, C18N.A01((527 + (this.success ? 1 : 0)) * 31, this.value));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("PredictionResult{success=");
        sbA0k.append(this.success);
        sbA0k.append(",value=");
        sbA0k.append(this.value);
        sbA0k.append(",errorMessage=");
        return AbstractC165647oU.A0b(this.errorMessage, sbA0k);
    }
}
