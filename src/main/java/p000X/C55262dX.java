package p000X;

import android.content.Context;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.2dX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C55262dX implements InterfaceC89094Dl {
    public static boolean A00;

    private int A00(C55272dY c55272dY, int[] iArr, int i) {
        if (i != 3) {
            try {
                int length = iArr.length;
                if (length == 4) {
                    if (A00) {
                        return c55272dY.A03(iArr[0], iArr[1], iArr[2], iArr[3]);
                    }
                } else if (length == 2) {
                    return c55272dY.A02(iArr[0], iArr[1]);
                }
            } catch (UnsatisfiedLinkError unused) {
                return A00(c55272dY, iArr, i + 1);
            }
        }
        return -1;
    }

    public static boolean A01(Context context) {
        boolean zA01 = C55272dY.A01();
        if (!zA01) {
            return zA01;
        }
        A00 = C55272dY.A00();
        return zA01;
    }

    @Override // p000X.InterfaceC89094Dl
    public C48K AJc(C47B c47b, C1MI c1mi) {
        C55272dY c55272dY;
        int iA00;
        int[] iArrAcF = c47b.AcF(c1mi);
        if (iArrAcF.length < 2 || (iA00 = A00((c55272dY = new C55272dY()), iArrAcF, 0)) < 0) {
            return null;
        }
        C34D c34d = new C34D(c1mi.A00, iArrAcF);
        c34d.A01 = c55272dY;
        c34d.A00 = iA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c34d;
    }

    @Override // p000X.InterfaceC89094Dl
    public int B5t() {
        return 5;
    }

    @Override // p000X.InterfaceC89094Dl
    public int B5u() {
        return 4;
    }

    public String toString() throws JSONException {
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        try {
            jSONObjectA15.put("name", "mediatek");
            jSONObjectA15.put("framework", "PerfService");
            jSONObjectA15.put("extra", A00 ? "BL" : "");
            jSONObjectA15.put("access", C55272dY.A02.A04());
            return jSONObjectA15.toString();
        } catch (Exception unused) {
            return "";
        }
    }
}
