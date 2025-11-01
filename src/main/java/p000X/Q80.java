package p000X;

import com.facebook.video.heroplayer.ipc.AudioFocusLossSettings;

/* loaded from: classes10.dex */
public abstract class Q80 {
    public static final C132016Je A00(InterfaceC165187nV interfaceC165187nV, C53475QIz c53475QIz, String str, int i, int i2, boolean z) {
        String str2 = c53475QIz.A00;
        if (str2.length() <= 0) {
            str2 = c53475QIz.A01;
            if (str2.length() == 0) {
                str2 = "";
            }
        }
        C131986Jb c131986JbA01 = C131986Jb.A01(C0C4.A04(str2), c53475QIz.A02, C05A.A0E());
        int i3 = C6J3.AUDIO_VIDEO.mValue;
        C103414sZ c103414sZ = new C103414sZ();
        Integer num = C0RG.A00;
        C132016Je c132016JeA02 = AbstractC132006Jd.A02(new AudioFocusLossSettings(), c103414sZ, c131986JbA01, num, str, AnonymousClass001.A0t(), AnonymousClass001.A0t(), AnonymousClass001.A0t(), i2, i, i3, z, true, true);
        c132016JeA02.A0M = interfaceC165187nV;
        return c132016JeA02;
    }
}
