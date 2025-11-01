package p000X;

import com.facebook.common.time.RealtimeSinceBootClock;
import java.util.Map;

/* loaded from: classes6.dex */
public final class DIX implements InterfaceC44428KwW {
    public final C0Js A00;
    public final /* synthetic */ C118825ig A01;
    public final /* synthetic */ HTZ A02;
    public final /* synthetic */ InterfaceC44543KyP A03;

    public DIX(C118825ig c118825ig, HTZ htz, InterfaceC44543KyP interfaceC44543KyP) {
        this.A02 = htz;
        this.A01 = c118825ig;
        this.A03 = interfaceC44543KyP;
        RealtimeSinceBootClock realtimeSinceBootClock = RealtimeSinceBootClock.A00;
        C24750yX.A0C(realtimeSinceBootClock);
        this.A00 = realtimeSinceBootClock;
    }

    @Override // p000X.InterfaceC44428KwW
    public void C8s(C111815Ly c111815Ly, Integer num) {
        String str;
        boolean zA0V = C24750yX.A0V(c111815Ly, num);
        int[] iArr = AbstractC22786Ard.A00;
        int iIntValue = num.intValue();
        if (iIntValue == zA0V) {
            str = "ImageRequested";
        } else if (iIntValue == 4) {
            str = "ImageFailed";
        } else if (iIntValue != 3) {
            return;
        } else {
            str = "ImageFinalRendered";
        }
        HTZ htz = this.A02;
        C118825ig c118825ig = this.A01;
        InterfaceC44543KyP interfaceC44543KyP = this.A03;
        long jNow = this.A00.now();
        Map mapA0x = C18O.A0x(str, c111815Ly);
        C36443HSz c36443HSzA0k = AbstractC22355AkG.A0k(str);
        c36443HSzA0k.A03(Long.valueOf(jNow));
        c36443HSzA0k.A04(mapA0x, 2);
        AbstractC22353AkE.A1S(htz, c118825ig, c36443HSzA0k, interfaceC44543KyP);
    }

    @Override // p000X.InterfaceC44428KwW
    public void C90(C111815Ly c111815Ly, Integer num) {
        String str;
        boolean zA0V = C24750yX.A0V(c111815Ly, num);
        int[] iArr = AbstractC22786Ard.A00;
        int iIntValue = num.intValue();
        if (iIntValue == zA0V) {
            str = "ViewAppeared";
        } else if (iIntValue != 2) {
            return;
        } else {
            str = "ViewDisappeared";
        }
        HTZ htz = this.A02;
        C118825ig c118825ig = this.A01;
        InterfaceC44543KyP interfaceC44543KyP = this.A03;
        long jNow = this.A00.now();
        Map mapA0x = C18O.A0x(str, c111815Ly);
        C36443HSz c36443HSzA0k = AbstractC22355AkG.A0k(str);
        c36443HSzA0k.A03(Long.valueOf(jNow));
        c36443HSzA0k.A04(mapA0x, 2);
        AbstractC22353AkE.A1S(htz, c118825ig, c36443HSzA0k, interfaceC44543KyP);
    }
}
