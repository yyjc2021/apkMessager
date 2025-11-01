package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.9Uo */
/* loaded from: classes5.dex */
public final class C9Uo extends HU3 {
    public float A00;
    public float A01;
    public int A02;
    public int A03;
    public int A04;
    public Context A05;
    public Drawable A06;
    public View A07;
    public FbUserSession A08;
    public InterfaceC76573fZ A09;
    public C205929pn A0A;
    public C113475Ty A0B;
    public InterfaceC22346Ak7 A0C;
    public String A0D;
    public boolean A0E;
    public boolean A0F;

    public final void A00(C55J c55j) {
        if (c55j != null) {
            try {
                C6QO c6qoA07 = c55j.A07();
                c6qoA07.A8E(true);
                c6qoA07.CqC();
                c6qoA07.ChI();
                c6qoA07.setCallback(this.A07);
                int i = this.A02;
                c6qoA07.setBounds(0, 0, i, i);
                this.A09 = c6qoA07;
            } catch (C79373mT e) {
                AbstractC19000nL.A05("FaceConfig", e, "Failed to create keyframes drawable for reaction");
            }
        }
    }

    @Override // p000X.HU3, p000X.InterfaceC164477mF
    public void CVW(C113475Ty c113475Ty) {
        if (this.A0F) {
            C205929pn c205929pn = this.A0A;
            if (C273418w.A0C(c205929pn.A00).isMarkerOn(5505181)) {
                C273418w.A0C(c205929pn.A00).markerEnd(5505181, (short) 2);
            }
        }
    }

    @Override // p000X.HU3, p000X.InterfaceC164477mF
    public void CVa(C113475Ty c113475Ty) {
        Drawable drawable;
        C24750yX.A0G(c113475Ty, 0);
        float f = this.A03;
        float f2 = this.A04;
        float f3 = (float) c113475Ty.A09.A00;
        this.A01 = f + (f2 * f3);
        this.A00 = f3;
        int iMin = (int) Math.min((int) (255.0d * r5), 255.0d);
        Object obj = this.A09;
        if ((obj instanceof Drawable) && (drawable = (Drawable) obj) != null) {
            drawable.setAlpha(iMin);
        }
        this.A07.invalidate();
    }
}
