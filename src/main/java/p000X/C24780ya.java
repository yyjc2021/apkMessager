package p000X;

import com.facebook.profilo.core.TraceEvents;
import com.facebook.profilo.provider.constants.ExternalProvider;
import com.facebook.profilo.provider.constants.ExternalProviders;
import com.facebook.systrace.Systrace;
import com.facebook.systrace.TraceDirect;
import java.io.FileOutputStream;
import java.io.IOException;

/* renamed from: X.0ya, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C24780ya implements InterfaceC24810yd {
    @Override // p000X.InterfaceC24810yd
    public void AV7(C0zE c0zE, String str, long j) throws IOException {
        if (Systrace.A0F(j)) {
            String[] strArr = c0zE.A01;
            int i = c0zE.A00;
            ExternalProvider externalProvider = ExternalProviders.A07;
            if (!TraceEvents.isEnabled(externalProvider.A01)) {
                Systrace.A00();
                if (Systrace.A0F(j)) {
                    if (TraceDirect.checkNative()) {
                        TraceDirect.nativeBeginSectionWithArgs(str, strArr, i);
                        return;
                    }
                    FileOutputStream fileOutputStream = AbstractC20550q5.A00;
                    C20680qL c20680qLA00 = C20680qL.A00(str, 'B');
                    c20680qLA00.A04(strArr, i);
                    AnonymousClass001.A1A(c20680qLA00);
                    return;
                }
                return;
            }
            int iA01 = externalProvider.A00().A01(7, 21, -1591418627, 0, 0L);
            externalProvider.A00().A02(1, 83, iA01, str);
            for (int i2 = 1; i2 < i; i2 += 2) {
                String str2 = strArr[i2 - 1];
                String str3 = strArr[i2];
                if (str2 != null && str3 != null) {
                    externalProvider.A00().A02(1, 57, externalProvider.A00().A02(1, 56, iA01, str2), str3);
                }
            }
        }
    }
}
