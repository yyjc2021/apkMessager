package p000X;

import android.widget.SeekBar;
import com.facebook.auth.usersession.FbUserSession;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.K1a, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42269K1a implements SeekBar.OnSeekBarChangeListener {
    public int A00;
    public boolean A01;
    public final /* synthetic */ C38817IaW A02;

    public C42269K1a(C38817IaW c38817IaW) {
        this.A02 = c38817IaW;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        C6IC c6icA04;
        if (z) {
            C38817IaW c38817IaW = this.A02;
            if (AbstractC36440HSv.A1Y(c38817IaW)) {
                int iA02 = (int) ((C38817IaW.A02(c38817IaW) * i) / C38817IaW.A01(c38817IaW));
                int i2 = c38817IaW.A00;
                if (i2 != -1) {
                    iA02 += i2;
                }
                if (C38817IaW.A04(c38817IaW) != null && (c6icA04 = C38817IaW.A04(c38817IaW)) != null) {
                    int i3 = this.A00;
                    EnumC105054wK enumC105054wK = EnumC105054wK.A2g;
                    boolean z2 = this.A01;
                    c6icA04.A0A(new C6JV(enumC105054wK, iA02, -1, i3, z2, z2));
                }
                JU0 ju0A03 = C38817IaW.A03(c38817IaW);
                String strA00 = iA02 < 0 ? "" : AbstractC203959mG.A00(TimeUnit.MILLISECONDS.toSeconds(iA02) * 1000);
                ju0A03.A03 = strA00;
                C2N6.A07(strA00, "timeElapsedText");
                ju0A03.A00 = iA02;
                c38817IaW.A0a(new C42600KDu(ju0A03));
            }
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
        C38817IaW c38817IaW = this.A02;
        L6R l6rA05 = C38817IaW.A05(c38817IaW);
        L6Q l6qB5z = l6rA05 != null ? l6rA05.B5z() : null;
        AnonymousClass899 anonymousClass899A06 = C38817IaW.A06(c38817IaW);
        if (l6qB5z != null || anonymousClass899A06 != null) {
            this.A01 = C38817IaW.A09(c38817IaW);
            this.A00 = C38817IaW.A00(c38817IaW);
            C6IC c6icA04 = C38817IaW.A04(c38817IaW);
            if (c6icA04 != null) {
                Integer num = C0RG.A00;
                C24750yX.A0G(num, 1);
                C39126Igy c39126Igy = new C39126Igy();
                c39126Igy.A00 = -1;
                c39126Igy.A01 = num;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c6icA04.A0A(c39126Igy);
                if (this.A01) {
                    AbstractC36448HTg.A02(EnumC105054wK.A2M, c6icA04);
                }
            }
        }
        C118295hQ c118295hQ = (C118295hQ) C273418w.A0D(c38817IaW.A03);
        FbUserSession fbUserSession = C19p.A07;
        C118295hQ.A00(C273418w.A04(c118295hQ.A03), c118295hQ, "cowatch_scrubbed");
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
        C6IC c6icA04;
        C24750yX.A0G(seekBar, 0);
        C38817IaW c38817IaW = this.A02;
        if (AbstractC36440HSv.A1Y(c38817IaW)) {
            int iA02 = (int) ((C38817IaW.A02(c38817IaW) * seekBar.getProgress()) / seekBar.getMax());
            int i = c38817IaW.A00;
            if (i != -1) {
                iA02 += i;
            }
            C6IC c6icA042 = C38817IaW.A04(c38817IaW);
            if (c6icA042 != null) {
                Integer num = C0RG.A0C;
                C24750yX.A0G(num, 1);
                C39126Igy c39126Igy = new C39126Igy();
                c39126Igy.A00 = -1;
                c39126Igy.A01 = num;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c6icA042.A0A(c39126Igy);
                if (!this.A01 || (c6icA04 = C38817IaW.A04(c38817IaW)) == null) {
                    return;
                }
                AbstractC36448HTg.A03(EnumC105054wK.A2M, c6icA04, iA02);
            }
        }
    }
}
