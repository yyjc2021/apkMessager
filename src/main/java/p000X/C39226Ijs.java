package p000X;

import android.content.Context;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.widget.CustomLinearLayout;
import com.facebook.widget.text.BetterTextView;
import com.facebook.widget.tiles.ThreadTileView;

/* renamed from: X.Ijs, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39226Ijs extends CustomLinearLayout implements InterfaceC44319Kue {
    public Context A00;
    public ViewGroup A01;
    public FbDraweeView A02;
    public C0M4 A03;
    public EnumC46592MHa A04;
    public C6UO A05;
    public BetterTextView A06;
    public BetterTextView A07;
    public BetterTextView A08;
    public BetterTextView A09;
    public BetterTextView A0A;
    public ThreadTileView A0B;

    @Override // p000X.InterfaceC44319Kue
    public void D0p(InterfaceC44458Kx0 interfaceC44458Kx0) {
        FbUserSession fbUserSessionA0N = AbstractC22358AkJ.A0N(this.A00);
        K08.A00(this.A07, fbUserSessionA0N, interfaceC44458Kx0, this, 17);
        K08.A00(this.A08, fbUserSessionA0N, interfaceC44458Kx0, this, 18);
    }
}
