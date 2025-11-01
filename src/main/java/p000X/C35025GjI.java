package p000X;

import android.content.Context;
import android.text.method.LinkMovementMethod;
import android.widget.FrameLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.montageads.models.SingleMontageAd;
import com.facebook.widget.text.BetterTextView;
import com.google.common.base.Preconditions;
import java.util.AbstractCollection;
import java.util.ArrayList;

/* renamed from: X.GjI, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35025GjI implements HQX {
    public int A00;
    public int A01;
    public Context A02;
    public FrameLayout A03;
    public FbUserSession A04;
    public GDI A05;
    public C34107G5o A06;
    public SingleMontageAd A07;
    public C125665vm A08;
    public G5U A09;
    public InterfaceC77103i2 A0A;
    public BetterTextView A0B;
    public BetterTextView A0C;

    @Override // p000X.HQX
    public void BrI() {
    }

    @Override // p000X.HQX
    public void Brn(C62082rd c62082rd, SingleMontageAd singleMontageAd, int i) {
        this.A07 = singleMontageAd;
        this.A01 = i;
        this.A00 = ECH.A0H(singleMontageAd, i).A01;
        FbUserSession fbUserSession = this.A04;
        BetterTextView betterTextView = this.A0C;
        betterTextView.setText(this.A07.A09);
        betterTextView.setTextColor(this.A00);
        betterTextView.setGravity(3);
        C125665vm c125665vm = this.A08;
        Object obj = betterTextView.A00;
        if (obj == c125665vm) {
            betterTextView.A00 = null;
        } else if (obj instanceof ArrayList) {
            ((AbstractCollection) obj).remove(c125665vm);
        }
        G5U g5uA03 = ((GQL) C28231Dh.A01(this.A02, 101258)).A03(this.A03, fbUserSession, this.A07, this.A01);
        this.A09 = g5uA03;
        Preconditions.checkNotNull(g5uA03);
        G5U g5u = this.A09;
        C125665vm c125665vm2 = g5u.A06;
        this.A08 = c125665vm2;
        if (c125665vm2 != null) {
            betterTextView.setMovementMethod(LinkMovementMethod.getInstance());
            C125665vm c125665vm3 = this.A08;
            Object obj2 = betterTextView.A00;
            if (obj2 == null) {
                betterTextView.A00 = c125665vm3;
            } else if (obj2 instanceof ArrayList) {
                ((AbstractCollection) obj2).add(c125665vm3);
            } else {
                ArrayList arrayListA15 = ECG.A15(obj2);
                arrayListA15.add(c125665vm3);
                betterTextView.A00 = arrayListA15;
            }
            c125665vm3.A0G = this.A05;
            c125665vm3.A0H = this.A06;
            c125665vm3.A0C = betterTextView;
            betterTextView.setHighlightColor(0);
            c125665vm3.A0O = false;
            c125665vm3.A01 = betterTextView.getLineHeight();
            C125665vm c125665vm4 = this.A08;
            c125665vm4.A0B = this.A0B;
            c125665vm4.A04(false);
        } else {
            if (g5u.A02 == 1) {
                betterTextView.setGravity(1);
            }
            betterTextView.setY(this.A09.A03);
            betterTextView.setText(this.A0A.BjF(-1, this.A07.A09));
            if (this.A09.A00 < 0 || !this.A07.A0F) {
                this.A0B.setVisibility(8);
            } else {
                BetterTextView betterTextView2 = this.A0B;
                betterTextView2.setVisibility(0);
                betterTextView2.setTextColor(this.A00);
                betterTextView2.setText(this.A02.getResources().getString(2132026972));
                betterTextView2.setY(this.A09.A00);
            }
        }
        if (this.A09.A03 == -1) {
            betterTextView.setText((CharSequence) null);
        }
        betterTextView.setTextSize(0, this.A09.A04);
        C34107G5o c34107G5o = this.A06;
        c34107G5o.A01 = false;
        C34107G5o.A00(c34107G5o);
    }

    @Override // p000X.HQX
    public void CG1() {
        C125665vm c125665vm = this.A09.A06;
        if (this.A07 == null || c125665vm == null) {
            return;
        }
        c125665vm.A04(false);
        C34107G5o c34107G5o = this.A06;
        c34107G5o.A01 = false;
        C34107G5o.A00(c34107G5o);
    }

    @Override // p000X.HQX
    public void CKL(boolean z) {
    }
}
