package p000X;

import android.content.Context;
import android.media.AudioManager;
import java.util.concurrent.ExecutorService;
import redex.C$StoreFenceHelper;

/* renamed from: X.9ls, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC203719ls {
    public static final C201509hJ A00(Context context, C174278Bu c174278Bu, AbstractC201729hk abstractC201729hk, InterfaceC22175Ah3 interfaceC22175Ah3, InterfaceC22218Ahv interfaceC22218Ahv, C174248Br c174248Br, Integer num, ExecutorService executorService, InterfaceC09530Lf interfaceC09530Lf) {
        AbstractC93764aE.A13(context, c174248Br, interfaceC22218Ahv);
        C24750yX.A0G(num, 4);
        AbstractC165637oT.A1O(abstractC201729hk, interfaceC09530Lf);
        Object systemService = context.getSystemService("audio");
        C24750yX.A0K(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        AudioManager audioManager = (AudioManager) systemService;
        C174298Bw c174298Bw = new C174298Bw(context, audioManager, c174278Bu, abstractC201729hk, interfaceC22175Ah3, interfaceC22218Ahv, interfaceC09530Lf);
        C8C3 c8c3 = new C8C3(context, audioManager, c174278Bu, new C8C1(null, c174298Bw, interfaceC22175Ah3, interfaceC22218Ahv), abstractC201729hk, interfaceC22175Ah3, interfaceC22218Ahv, new C174328Bz(audioManager, null), c174248Br, executorService, interfaceC09530Lf);
        C176418Lo c176418Lo = new C176418Lo(audioManager, null, interfaceC22218Ahv, new AG3());
        C201509hJ c201509hJ = new C201509hJ();
        c201509hJ.A00 = c8c3;
        c201509hJ.A02 = c176418Lo;
        c201509hJ.A01 = interfaceC22218Ahv;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c201509hJ;
    }
}
