package p000X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.montage.composer.MontageComposerFragment;
import com.google.common.collect.ImmutableList;

/* renamed from: X.JXf, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40902JXf {
    public final /* synthetic */ C42016Jtr A00;

    public C40902JXf(C42016Jtr c42016Jtr) {
        this.A00 = c42016Jtr;
    }

    public void A00() {
        C41975Jt3 c41975Jt3 = this.A00.A09;
        C42349K4c.A07(new KCW(c41975Jt3), c41975Jt3.A00, C0RG.A0u);
    }

    public void A01() {
        C41975Jt3 c41975Jt3 = this.A00.A09;
        C42349K4c c42349K4c = c41975Jt3.A00;
        String strA00 = ECE.A00(45);
        CallerContext callerContext = C42349K4c.A1j;
        c42349K4c.A1c = strA00;
        KDA kda = c42349K4c.A1L;
        kda.A0R.A01(true);
        c42349K4c.A1X = kda.A0L.A01 ? EnumC113715Vc.A04 : EnumC113715Vc.A03;
        if (c42349K4c.A1G.A03() instanceof C37791HxX) {
            KD6 kd6 = c42349K4c.A1L.A0P;
            if (kd6.A0D && !kd6.A0C.isEmpty()) {
                MontageComposerFragment montageComposerFragment = c42349K4c.A1D;
                ImmutableList immutableListA00 = C41975Jt3.A00(c41975Jt3);
                InterfaceC44588Kz8 interfaceC44588Kz8 = montageComposerFragment.A07;
                if (interfaceC44588Kz8 != null) {
                    interfaceC44588Kz8.CGI(immutableListA00);
                    return;
                }
                return;
            }
        }
        kda.A0U.A02(false);
    }
}
