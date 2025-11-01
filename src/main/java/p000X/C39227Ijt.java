package p000X;

import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.fbui.widget.facepile.FacepileView;
import com.facebook.widget.CustomLinearLayout;
import com.facebook.widget.text.BetterTextView;
import com.facebook.widget.text.textwithentitiesview.TextWithEntitiesView;
import com.facebook.widget.tiles.ThreadTileView;

/* renamed from: X.Ijt, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39227Ijt extends CustomLinearLayout implements InterfaceC44319Kue, CallerContextable {
    public static final CallerContext A0D = CallerContext.A06(C39227Ijt.class);
    public static final String __redex_internal_original_name = "PaymentAwarenessViewV3";
    public ViewGroup A00;
    public ViewGroup A01;
    public FbDraweeView A02;
    public FacepileView A03;
    public EnumC46592MHa A04;
    public C6UO A05;
    public AbstractC46369Lyd A06;
    public AbstractC46369Lyd A07;
    public BetterTextView A08;
    public BetterTextView A09;
    public BetterTextView A0A;
    public TextWithEntitiesView A0B;
    public ThreadTileView A0C;

    @Override // p000X.InterfaceC44319Kue
    public void D0p(InterfaceC44458Kx0 interfaceC44458Kx0) {
        FbUserSession fbUserSessionA0I = AbstractC36439HSu.A0I(this);
        K08.A00(this.A06, fbUserSessionA0I, interfaceC44458Kx0, this, 19);
        K08.A00(this.A07, fbUserSessionA0I, interfaceC44458Kx0, this, 20);
        K0A.A02(this.A08, fbUserSessionA0I, this, 61);
    }
}
