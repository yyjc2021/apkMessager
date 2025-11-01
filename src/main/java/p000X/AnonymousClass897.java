package p000X;

import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoPlayerParams;

/* renamed from: X.897, reason: invalid class name */
/* loaded from: classes5.dex */
public final class AnonymousClass897 {
    public PlayerOrigin A00 = PlayerOrigin.A0m;
    public C6J9 A01;
    public final C115545c3 A02;
    public final C167327sI A03;
    public final C6G0 A04;

    public AnonymousClass897(C115545c3 c115545c3, C167327sI c167327sI, C6G0 c6g0) {
        this.A03 = c167327sI;
        this.A02 = c115545c3;
        this.A04 = c6g0;
    }

    public final void A00(String str) throws NumberFormatException {
        VideoPlayerParams videoPlayerParams;
        C24750yX.A0G(str, 0);
        C6J9 c6j9 = this.A01;
        if (c6j9 == null || (videoPlayerParams = c6j9.A03) == null) {
            return;
        }
        String strA03 = c6j9.A03();
        C115545c3 c115545c3 = this.A02;
        EnumC51121OkR enumC51121OkR = EnumC51121OkR.A0I;
        EnumC51000OiK enumC51000OiK = EnumC51000OiK.A0J;
        C167327sI c167327sI = this.A03;
        c115545c3.A0q(this.A00, videoPlayerParams, enumC51000OiK, enumC51121OkR, strA03, str, String.valueOf(c167327sI.A13()), c167327sI.A19(), null, c167327sI.Ahp(), c167327sI.A12(), c167327sI.A11());
        this.A04.A03(enumC51000OiK, enumC51121OkR, strA03, str);
    }
}
