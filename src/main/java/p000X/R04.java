package p000X;

import androidx.media3.common.Timeline;
import com.facebook.video.heroplayer.setting.HeroPlayerSetting;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class R04 implements InterfaceC55609RlW {
    public C116065d4 A00;
    public HeroPlayerSetting A01;

    @Override // p000X.InterfaceC55609RlW
    public final InterfaceC132646Lr[] AM3(Timeline timeline, C132726Lz c132726Lz, C5Jz c5Jz, C133456Ow[] c133456OwArr) {
        int length = c133456OwArr.length;
        InterfaceC132646Lr[] interfaceC132646LrArr = new InterfaceC132646Lr[length];
        for (int i = 0; i < length; i++) {
            C133456Ow c133456Ow = c133456OwArr[i];
            if (c133456Ow != null && c133456Ow.A01.length != 0) {
                C6M3 c6m3 = c133456Ow.A00;
                int[] iArr = c133456Ow.A01;
                HeroPlayerSetting heroPlayerSetting = this.A01;
                C116065d4 c116065d4 = this.A00;
                C51829P5i c51829P5i = new C51829P5i(c6m3, iArr);
                c51829P5i.A01 = 0;
                c51829P5i.A05 = false;
                c51829P5i.A04 = AnonymousClass001.A0t();
                c51829P5i.A00 = 0;
                c51829P5i.A03 = heroPlayerSetting;
                c51829P5i.A02 = c116065d4;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                interfaceC132646LrArr[i] = c51829P5i;
            }
        }
        return interfaceC132646LrArr;
    }
}
