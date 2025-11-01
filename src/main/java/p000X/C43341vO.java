package p000X;

import android.content.Context;
import android.os.Looper;
import android.view.Window;
import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.Constants;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.1vO */
/* loaded from: classes2.dex */
public final class C43341vO {
    public Integer A00;
    public Window A01;
    public Integer A02;
    public final Context A03;
    public final C273418w A04;
    public final Map A05;

    public C43341vO(Context context) {
        C24750yX.A0G(context, 1);
        this.A03 = context;
        this.A05 = new LinkedHashMap();
        this.A04 = C273318u.A00(67512);
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x00a6 A[PHI: r3
      0x00a6: PHI (r3v1 java.lang.Number) = (r3v0 java.lang.Number), (r3v0 java.lang.Number), (r3v5 java.lang.Number) binds: [B:48:0x0013, B:57:0x003b, B:59:0x0043] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(FbUserSession fbUserSession, C43341vO c43341vO) {
        Number number;
        Window window = c43341vO.A01;
        if (window != null) {
            Map map = c43341vO.A05;
            Iterator it = map.keySet().iterator();
            Number number2 = null;
            if (it.hasNext()) {
                Object next = it.next();
                if (it.hasNext()) {
                    int iOrdinal = ((EnumC185118nD) next).ordinal();
                    do {
                        Object next2 = it.next();
                        int iOrdinal2 = ((EnumC185118nD) next2).ordinal();
                        if (iOrdinal < iOrdinal2) {
                            next = next2;
                            iOrdinal = iOrdinal2;
                        }
                    } while (it.hasNext());
                }
                if (next == null || (number2 = (Number) map.get(next)) == null) {
                    number = c43341vO.A00;
                    if (number != null) {
                    }
                } else {
                    number = number2;
                }
                c43341vO.A04.A00.get();
                int iIntValue = number.intValue();
                C43411vV.A02(window, iIntValue);
                boolean zA01 = C0BV.A01(iIntValue);
                int iIntValue2 = Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED;
                if (zA01) {
                    iIntValue2 = 0;
                }
                Integer num = c43341vO.A02;
                if (num != null) {
                    iIntValue2 = num.intValue();
                }
                int i = iIntValue2 | Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED;
                if (zA01) {
                    i = iIntValue2 & (-8193);
                }
                c43341vO.A01(Integer.valueOf(i));
            }
            C43421vW c43421vW = (C43421vW) C272118f.A01(81961);
            C24750yX.A0G(fbUserSession, 0);
            c43421vW.A00.A00.get();
            if (C43331vN.A00(fbUserSession)) {
                boolean zAreEqual = C24750yX.areEqual(Looper.myLooper(), Looper.getMainLooper());
                LiveData liveData = (LiveData) c43421vW.A01.getValue();
                if (zAreEqual) {
                    liveData.setValue(number2);
                } else {
                    liveData.postValue(number2);
                }
            }
        }
    }

    private final void A01(Integer num) {
        Window window;
        if (C24750yX.areEqual(this.A02, num)) {
            return;
        }
        this.A02 = num;
        if (num == null || (window = this.A01) == null) {
            return;
        }
        this.A04.A00.get();
        AbstractC43371vR.A00(window, num.intValue());
    }

    public final void A02(Window window, FbUserSession fbUserSession, int i, int i2) {
        C24750yX.A0G(fbUserSession, 0);
        this.A01 = window;
        boolean z = !C0BV.A01(i);
        boolean z2 = !C0BV.A01(i2);
        int i3 = z ? 8448 : 256;
        if (z2) {
            i3 |= 16;
        }
        A01(Integer.valueOf(i3));
        this.A04.A00.get();
        AbstractC43401vU.A03(window, i2);
        this.A00 = Integer.valueOf(i);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) C273318u.A05(this.A03, 65552);
        FbUserSession fbUserSession2 = C19p.A07;
        A00(C1BN.A06(interfaceC90234Iy), this);
    }

    public final void A03(Window window, FbUserSession fbUserSession, MigColorScheme migColorScheme) {
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(migColorScheme, 2);
        A02(window, fbUserSession, migColorScheme.BHB(), migColorScheme.BHB());
    }
}
