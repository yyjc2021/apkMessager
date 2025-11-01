package p000X;

import com.facebook.video.heroplayer.setting.HeroPlayerSetting;
import java.io.IOException;
import java.util.Collections;

/* renamed from: X.R9b, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54514R9b implements InterfaceC55814RqA {
    public final /* synthetic */ C116755eB A00;

    public C54514R9b(C116755eB c116755eB) {
        this.A00 = c116755eB;
    }

    @Override // p000X.InterfaceC55814RqA
    public /* bridge */ /* synthetic */ void CUb(Object obj) {
        String strA01;
        C6NL c6nl = (C6NL) obj;
        C116755eB c116755eB = this.A00;
        if (c6nl != null) {
            if (((c6nl.A0P.size() <= 0 || C6NL.A01(c6nl, 0).isEmpty() || AbstractC50863Ofy.A0a(C6NL.A01(c6nl, 0), 0).A0B.isEmpty()) && (!(c6nl.A0W && c116755eB.A0V.enableUsingASRCaptions) && C116755eB.A01(c6nl) == null)) || !c116755eB.A06.A07().A01.get(2)) {
                return;
            }
            HeroPlayerSetting heroPlayerSetting = c116755eB.A0V;
            if (heroPlayerSetting.disableLiveCaptioningOnPlayerInit) {
                return;
            }
            C6LC c6lc = new C6LC(c116755eB.A06.A07());
            c6lc.A07(2, false);
            if (c6nl.A0W && heroPlayerSetting.enableUsingASRCaptions && (strA01 = C116755eB.A01(c6nl)) != null && !"default".equals(strA01)) {
                c6lc.A09(strA01);
                c116755eB.A0S.CxC(new C132066Jk(strA01, Collections.singletonList(strA01), true));
            }
            c116755eB.A06.A08(c6lc);
        }
    }

    @Override // p000X.InterfaceC55814RqA
    public void CUc(IOException iOException) {
    }
}
