package p000X;

import com.facebook.video.heroplayer.setting.HeroPlayerSetting;
import java.util.concurrent.atomic.AtomicReference;
import redex.C$StoreFenceHelper;

/* renamed from: X.OzQ, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51728OzQ extends AbstractC152207Ac {
    public final /* synthetic */ HeroPlayerSetting A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ AtomicReference A02;

    public C51728OzQ(HeroPlayerSetting heroPlayerSetting, String str, AtomicReference atomicReference) {
        this.A01 = str;
        this.A00 = heroPlayerSetting;
        this.A02 = atomicReference;
    }

    @Override // p000X.AbstractC152207Ac
    public InterfaceC165157nS A01(InterfaceC55897Rrz interfaceC55897Rrz, InterfaceC161377h1 interfaceC161377h1, C139526g2 c139526g2, String str, int i, int i2) {
        String str2 = this.A01;
        HeroPlayerSetting heroPlayerSetting = this.A00;
        AtomicReference atomicReference = this.A02;
        C18O.A1N(str2, 2, atomicReference);
        C54244Qyw c54244Qyw = new C54244Qyw();
        c54244Qyw.A05 = interfaceC55897Rrz;
        c54244Qyw.A09 = str2;
        c54244Qyw.A00 = i2;
        c54244Qyw.A07 = heroPlayerSetting;
        c54244Qyw.A0B = atomicReference;
        c54244Qyw.A06 = c139526g2;
        c54244Qyw.A01 = heroPlayerSetting.predictiveDashReadTimeoutMs;
        c54244Qyw.A0A = AnonymousClass001.A0w();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new C139696gJ(c54244Qyw);
    }

    @Override // p000X.AbstractC152207Ac
    public String A02() {
        return "LocalSocketProxyDataSource";
    }
}
