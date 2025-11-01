package p000X;

import com.facebook.presence.note.music.player.NotesMusicGrootComponent$Companion;
import com.facebook.video.common.playerorigin.PlayerOrigin;

/* renamed from: X.9OB */
/* loaded from: classes5.dex */
public final class C9OB extends C1H4 {
    public static final NotesMusicGrootComponent$Companion A05 = new NotesMusicGrootComponent$Companion();
    public final PlayerOrigin A00;
    public final C6J9 A01;
    public final AbstractC1521779z A02;
    public final boolean A03;
    public final boolean A04;

    public C9OB(PlayerOrigin playerOrigin, C6J9 c6j9, AbstractC1521779z abstractC1521779z, boolean z, boolean z2) {
        C24750yX.A0G(playerOrigin, 2);
        this.A01 = c6j9;
        this.A00 = playerOrigin;
        this.A04 = z;
        this.A03 = z2;
        this.A02 = abstractC1521779z;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C6IX c6ixA06;
        C167327sI c167327sIA04;
        C24750yX.A0G(c479229a, 0);
        C9V6 c9v6 = new C9V6(1);
        boolean z = this.A04;
        c9v6.A04(EnumC105054wK.A09, z);
        if (z) {
            C131276Fw c131276FwA0z = AbstractC165627oS.A0z();
            String strA03 = this.A01.A03();
            C4GG c4ggA0e = C18N.A0e(c131276FwA0z.A0B());
            while (c4ggA0e.hasNext()) {
                C167227rv c167227rv = (C167227rv) c4ggA0e.next();
                if (!strA03.equals(c167227rv.BNI()) && (c6ixA06 = c167227rv.A06()) != null && c6ixA06.A00() && (c167327sIA04 = c167227rv.A04()) != null && !c167327sIA04.A1Y.get()) {
                    PlayerOrigin playerOriginB6J = c167327sIA04.B6J();
                    if (playerOriginB6J != null) {
                        String str = playerOriginB6J.A01;
                        if ("multimedia_post".equals(str) || "fb_shorts_native_in_feed_unit".equals(str) || "fb_shorts_native_watch_in_feed_unit".equals(str)) {
                        }
                    }
                    c167327sIA04.Cgd(EnumC105054wK.A22);
                }
            }
        }
        c9v6.A06 = this.A03;
        C88Z c88zA05 = C88Y.A05(c479229a.A06);
        C6J9 c6j9 = this.A01;
        c88zA05.A2Q(c6j9.A01);
        c88zA05.A0p(1.0f);
        c88zA05.A0Y(0.0f);
        c88zA05.A0a(1.0f);
        c88zA05.A2T(c9v6);
        c88zA05.A2S(this.A00);
        c88zA05.A2V(true);
        C88Y c88y = c88zA05.A01;
        c88y.A0W = true;
        c88y.A0V = true;
        c88zA05.A2R(C6I3.A0I);
        c88zA05.A2P(1.0f);
        c88zA05.A2U(c6j9);
        c88y.A01 = c6j9.A03.A09;
        c88y.A0H = this.A02;
        return c88zA05.A2N();
    }
}
