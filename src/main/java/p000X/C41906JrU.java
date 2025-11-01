package p000X;

import com.meta.metaai.imagine.service.model.ImagineError;

/* renamed from: X.JrU, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41906JrU {
    public final C40966JZv A00;
    public final ImagineError A01;
    public final Integer A02;
    public final boolean A03;

    public C41906JrU(C40966JZv c40966JZv, ImagineError imagineError, Integer num, boolean z) {
        this.A00 = c40966JZv;
        this.A02 = num;
        this.A01 = imagineError;
        this.A03 = z;
    }

    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "SUCCESS";
            case 2:
                return "ERROR";
            case 3:
                return "EDITING";
            default:
                return "GENERATING";
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C41906JrU) {
                C41906JrU c41906JrU = (C41906JrU) obj;
                if (!C24750yX.areEqual(this.A00, c41906JrU.A00) || this.A02 != c41906JrU.A02 || !C24750yX.areEqual(this.A01, c41906JrU.A01) || this.A03 != c41906JrU.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA00 = AnonymousClass001.A00(this.A00) * 31;
        Integer num = this.A02;
        return AbstractC93734aB.A00((AbstractC36440HSv.A0A(num, A00(num), iA00) + AbstractC93734aB.A02(this.A01)) * 31, this.A03);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ImagineCanvasGeneratedMediaWithStatus(image=");
        sbA0k.append(this.A00);
        sbA0k.append(", status=");
        sbA0k.append(A00(this.A02));
        sbA0k.append(", error=");
        sbA0k.append(this.A01);
        sbA0k.append(", hideWhileGenerating=");
        return AbstractC36440HSv.A0i(sbA0k, this.A03);
    }

    public C41906JrU() {
        this(null, null, C0RG.A00, true);
    }
}
