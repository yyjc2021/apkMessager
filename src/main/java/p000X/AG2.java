package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import java.util.Arrays;

/* loaded from: classes5.dex */
public final class AG2 implements InterfaceC22218Ahv {
    public static String A00(String str, Object[] objArr, int i) {
        Object[] objArrCopyOf = Arrays.copyOf(objArr, i);
        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe(str, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        C24750yX.A0C(strLocaleSafe);
        return strLocaleSafe;
    }

    @Override // p000X.InterfaceC22218Ahv
    public void AMZ(String str, String str2, Object... objArr) {
        C24750yX.A0G(str2, 1);
        C78333kU.A00.A03(str, A00(str2, objArr, objArr.length));
    }

    @Override // p000X.InterfaceC22218Ahv
    public void AMa(Throwable th, Object... objArr) {
        C78333kU.A00.A04("RtcAudioHandler", A00("Error setting up media player for %s RtcTone", objArr, 1), th);
    }

    @Override // p000X.InterfaceC22218Ahv
    public void AS6(String str, String str2, Object... objArr) {
        C24750yX.A0G(str2, 1);
        C78333kU.A00.A05(str, A00(str2, objArr, objArr.length), null);
    }

    @Override // p000X.InterfaceC22218Ahv
    public void AS7(String str, String str2, Throwable th, Object... objArr) {
        C24750yX.A0G(str2, 2);
        C78333kU.A00.A05(str, A00(str2, objArr, 0), th);
    }

    @Override // p000X.InterfaceC22218Ahv
    public void DLT(String str, String str2, Object... objArr) {
        C78333kU.A00.A06(str, A00(str2, objArr, objArr.length), null);
    }
}
