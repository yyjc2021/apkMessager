package p000X;

import android.content.Context;
import android.util.SparseArray;
import com.google.common.base.Preconditions;
import org.json.JSONArray;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.1LF, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1LF extends C4Ki {
    public int A00;
    public boolean A01;
    public int A02;
    public static final C48K A04 = C1L8.A00;
    public static final SparseArray A03 = new SparseArray();

    @Override // p000X.C4Ki
    public int A00() {
        return 5;
    }

    @Override // p000X.C4Ki
    public C48K A01(C1MI c1mi, int i) {
        boolean z;
        if (!this.A01 || c1mi == null) {
            return A04;
        }
        int i2 = c1mi.A02;
        if (i2 != -1) {
            boolean zA1P = AnonymousClass001.A1P(i2 & 1, 1);
            z = (i2 & 2) == 2;
            z = zA1P;
        } else {
            z = false;
        }
        int i3 = this.A02;
        C34G c34g = new C34G();
        c34g.A01 = AnonymousClass001.A0t();
        c34g.A02 = AnonymousClass001.A0x();
        c34g.A00 = i3;
        c34g.A03 = z;
        c34g.A04 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A03.put(i, c34g);
        return c34g;
    }

    @Override // p000X.C4Ki
    public C1MI A02(JSONObject jSONObject, int i) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("boostedThreads");
        Preconditions.checkNotNull(jSONArrayOptJSONArray);
        int iOptInt = jSONArrayOptJSONArray.optInt(0);
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("enabledCoreConfigs");
        Preconditions.checkNotNull(jSONArrayOptJSONArray2);
        jSONArrayOptJSONArray2.optInt(0);
        C1MI c1mi = new C1MI();
        c1mi.A02 = iOptInt;
        return c1mi;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0011  */
    @Override // p000X.C4Ki
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A04(Context context) {
        boolean z;
        int i;
        C29591Ka c29591Ka = C1KY.A00().A08;
        if (c29591Ka.A01()) {
            z = c29591Ka.A07;
        }
        this.A01 = z;
        this.A00 = c29591Ka.A02;
        if (z) {
            int i2 = c29591Ka.A00;
            i = 0;
            for (int i3 = 0; i3 < i2; i3++) {
                i |= 1 << (c29591Ka.A01 + i3);
            }
        } else {
            i = -1;
        }
        this.A02 = i;
    }
}
