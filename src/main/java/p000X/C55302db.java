package p000X;

import android.content.Context;
import java.lang.reflect.InvocationTargetException;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.2db, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C55302db implements InterfaceC89094Dl {
    public static boolean isValid(Context context) {
        return C55312dc.A00();
    }

    @Override // p000X.InterfaceC89094Dl
    public C48K AJc(C47B c47b, C1MI c1mi) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        final C55312dc c55312dc;
        final int iA01;
        final int[] iArrAcF = c47b.AcF(c1mi);
        int length = iArrAcF.length;
        if (length < 2 || (iA01 = (c55312dc = new C55312dc()).A01()) == -1) {
            return null;
        }
        if (length == 4) {
            c55312dc.A04(iA01, 1, 1, iArrAcF[0]);
            c55312dc.A04(iA01, 3, 1, iArrAcF[1]);
            c55312dc.A04(iA01, 1, 0, iArrAcF[2]);
            c55312dc.A04(iA01, 3, 0, iArrAcF[3]);
        } else {
            if (length != 2) {
                return null;
            }
            c55312dc.A04(iA01, 1, 0, iArrAcF[0]);
            c55312dc.A04(iA01, 3, 0, iArrAcF[1]);
        }
        final int i = c1mi.A00;
        return new AbstractC80253o0(c55312dc, iArrAcF, i, iA01) { // from class: X.1Vs
            public final int A00;
            public final C55312dc A01;

            {
                super(i, iArrAcF);
                this.A01 = c55312dc;
                this.A00 = iA01;
            }

            @Override // p000X.C48K
            public void A05() {
                this.A01.A02(this.A00);
            }

            @Override // p000X.C48K
            public boolean A06() {
                this.A01.A03(this.A00, this.A05);
                return true;
            }
        };
    }

    @Override // p000X.InterfaceC89094Dl
    public int B5t() {
        return 10;
    }

    @Override // p000X.InterfaceC89094Dl
    public int B5u() {
        return 4;
    }

    public String toString() throws JSONException {
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        try {
            jSONObjectA15.put("name", "mediatek");
            jSONObjectA15.put("framework", "PowerHalMgr");
            jSONObjectA15.put("extra", "");
            jSONObjectA15.put("access", C55312dc.A02.A04());
            return jSONObjectA15.toString();
        } catch (Exception unused) {
            return "";
        }
    }
}
