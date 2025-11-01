package p000X;

import com.facebook.video.common.playerorigin.PlayerOrigin;

/* renamed from: X.9Mq */
/* loaded from: classes5.dex */
public final class C196219Mq extends C1H4 {
    public C6J9 A00;
    public AbstractC1521779z A01;
    public static final C208479vP A03 = new C208479vP();
    public static final PlayerOrigin A02 = new PlayerOrigin(EnumC131616Hn.A1E, "music_sticker_xma");

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        AbstractC188128tk abstractC188128tk = (AbstractC188128tk) C2J4.A00(c479229a, AZY.A00, new Object[0]);
        C88Z c88zA05 = C88Y.A05(c479229a.A06);
        C6J9 c6j9 = this.A00;
        c88zA05.A2Q(c6j9.A01);
        c88zA05.A0p(1.0f);
        c88zA05.A0Y(0.0f);
        c88zA05.A0a(1.0f);
        c88zA05.A2T(abstractC188128tk);
        c88zA05.A2S(A02);
        c88zA05.A2V(true);
        C88Y c88y = c88zA05.A01;
        c88y.A0W = true;
        c88y.A0V = true;
        c88zA05.A2R(C6I3.A0I);
        c88zA05.A2P(1.0f);
        c88zA05.A2U(c6j9);
        c88y.A0H = this.A01;
        return c88zA05.A2N();
    }
}
