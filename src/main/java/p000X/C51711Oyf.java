package p000X;

import com.facebook.native_bridge.NativeDataPromise;
import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.Oyf, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51711Oyf extends AbstractC58797Tcp {
    public final FbSharedPreferences A00;
    public final C28051Cd A01;

    public C51711Oyf(FbSharedPreferences fbSharedPreferences, C28051Cd c28051Cd) {
        C18P.A1I(c28051Cd, fbSharedPreferences);
        this.A01 = c28051Cd;
        this.A00 = fbSharedPreferences;
    }

    @Override // p000X.AbstractC58797Tcp
    public void A00(String str, NativeDataPromise nativeDataPromise) {
        C24750yX.A0I(str, nativeDataPromise);
        String strBGH = this.A00.BGH(C18O.A0K(this.A01, str));
        if (strBGH != null) {
            nativeDataPromise.setValue(strBGH);
        } else {
            nativeDataPromise.setException("Key missing in shared preferences");
        }
    }

    @Override // p000X.AbstractC58797Tcp
    public void A01(String str, NativeDataPromise nativeDataPromise) {
        boolean zA0V = C24750yX.A0V(str, nativeDataPromise);
        C48c c48cEdit = this.A00.edit();
        c48cEdit.Co4(C18O.A0K(this.A01, str));
        c48cEdit.commit();
        nativeDataPromise.setValue(Boolean.valueOf(zA0V));
    }

    @Override // p000X.AbstractC58797Tcp
    public void A02(String str, String str2, NativeDataPromise nativeDataPromise) {
        boolean zA0V = C24750yX.A0V(str, str2);
        C48c c48cEdit = this.A00.edit();
        c48cEdit.CkF(C18O.A0K(this.A01, str), str2);
        c48cEdit.commit();
        if (nativeDataPromise != null) {
            nativeDataPromise.setValue(Boolean.valueOf(zA0V));
        }
    }
}
