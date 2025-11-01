package p000X;

import com.facebook.acra.criticaldata.CriticalAppData;
import java.util.Arrays;

/* renamed from: X.QbX, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53801QbX {
    public static final void A00(Exception exc, String str, String str2, Object... objArr) {
        NF4.A03.A00(CriticalAppData.DEVICE_ID, "retry", str, str2, exc, Arrays.copyOf(objArr, objArr.length));
    }

    public static final void A01(String str, String str2, Object... objArr) {
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        C24750yX.A0G(objArrCopyOf, 4);
        NF4.A03.A00(CriticalAppData.DEVICE_ID, "retry", str, str2, null, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
    }

    public static final void A02(String str, String str2, Object... objArr) {
        C24750yX.A0J(str2, objArr);
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        C24750yX.A0G(objArrCopyOf, 4);
        NF4.A03.A00(CriticalAppData.DEVICE_ID, "player", str, str2, null, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
    }
}
