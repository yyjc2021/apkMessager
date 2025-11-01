package com.facebook.messaging.aibot.digest.p023ui.composer;

import android.content.Context;
import android.util.AttributeSet;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.viewer.reaction.MontageViewerReactionsComposerView;
import com.facebook.orca.R;
import com.facebook.resources.p103ui.FbFrameLayout;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC165647oU;
import p000X.AbstractC22364AkP;
import p000X.AbstractC93744aC;
import p000X.C072509z;
import p000X.C0DX;
import p000X.C0K8;
import p000X.C0R7;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C1071651o;
import p000X.C18170lm;
import p000X.C22518Amw;
import p000X.C22620Aog;
import p000X.C23932BRj;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C28152DOc;
import p000X.C28153DOd;
import p000X.C30033E5w;
import p000X.C35866H5e;
import p000X.C43961wV;
import p000X.C4D0;
import p000X.CYX;
import p000X.DW7;
import p000X.DWB;
import p000X.HU6;
import p000X.InterfaceC23460v8;
import p000X.InterfaceC44536KyI;

/* loaded from: classes6.dex */
public final class MetaAiDigestComposerLayout extends FbFrameLayout {
    public static final /* synthetic */ C0K8[] A0N = {new C072509z(MetaAiDigestComposerLayout.class, "loggedInUserKey", "getLoggedInUserKey()Lcom/facebook/user/model/UserKey;"), new C0R7(MetaAiDigestComposerLayout.class, "composerState", "getComposerState()Lcom/facebook/messaging/aibot/digest/ui/composer/MetaAiDigestComposerLayout$ComposerState;", 0)};
    public FbUserSession A00;
    public CYX A01;
    public C22518Amw A02;
    public InterfaceC44536KyI A03;
    public HU6 A04;
    public C43961wV A05;
    public C43961wV A06;
    public C43961wV A07;
    public C43961wV A08;
    public C43961wV A09;
    public C43961wV A0A;
    public C43961wV A0B;
    public String A0C;
    public C4D0 A0D;
    public final C273418w A0E;
    public final C273418w A0F;
    public final C273418w A0G;
    public final C273418w A0H;
    public final C1071651o A0I;
    public final C28153DOd A0J;
    public final C28152DOc A0K;
    public final DWB A0L;
    public final InterfaceC23460v8 A0M;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MetaAiDigestComposerLayout(Context context) {
        this(context, null);
        C24750yX.A0G(context, 1);
    }

    public static final C23932BRj A00(MetaAiDigestComposerLayout metaAiDigestComposerLayout) {
        return (C23932BRj) metaAiDigestComposerLayout.A0M.BMe(A0N[1]);
    }

    public static final void A01(C23932BRj c23932BRj, MetaAiDigestComposerLayout metaAiDigestComposerLayout) {
        metaAiDigestComposerLayout.A0M.D61(c23932BRj, A0N[1]);
    }

    public static final void A02(MetaAiDigestComposerLayout metaAiDigestComposerLayout, String str, boolean z) {
        C43961wV c43961wV = metaAiDigestComposerLayout.A07;
        if (z) {
            if (c43961wV != null) {
                c43961wV.A04();
                C43961wV c43961wV2 = metaAiDigestComposerLayout.A07;
                if (c43961wV2 != null) {
                    MontageViewerReactionsComposerView montageViewerReactionsComposerView = (MontageViewerReactionsComposerView) AbstractC93744aC.A09(c43961wV2);
                    montageViewerReactionsComposerView.A0W(((C22620Aog) C273418w.A0D(metaAiDigestComposerLayout.A0G)).A01(), C18170lm.A00);
                    montageViewerReactionsComposerView.A0U();
                    montageViewerReactionsComposerView.A02.A01 = metaAiDigestComposerLayout.A0K;
                    montageViewerReactionsComposerView.A0V(str);
                    return;
                }
            }
        } else if (c43961wV != null) {
            c43961wV.A03();
            return;
        }
        C24750yX.A0O("montageViewerReactionsComposerViewStubHolder");
        throw C0RU.createAndThrow();
    }

    @NeverInline
    public final void A03() {
        A01(new C23932BRj("", 0.0f, true, false, false, false, true), this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        HU6 hu6;
        int iA06 = C0DX.A06(-1173614358);
        super.onDetachedFromWindow();
        InterfaceC44536KyI interfaceC44536KyI = this.A03;
        if (interfaceC44536KyI != null && (hu6 = this.A04) != null) {
            hu6.A05(interfaceC44536KyI);
        }
        this.A04 = null;
        this.A03 = null;
        C0DX.A0C(602825297, iA06);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        int iA06 = C0DX.A06(-1304355897);
        super.onFinishInflate();
        this.A07 = AbstractC22364AkP.A0a(this, R.id._name_removed__res_0x7f0b06c7);
        this.A06 = AbstractC22364AkP.A0a(this, R.id._name_removed__res_0x7f0b1274);
        this.A05 = AbstractC22364AkP.A0a(this, R.id._name_removed__res_0x7f0b06c6);
        C43961wV c43961wVA0a = AbstractC22364AkP.A0a(this, R.id._name_removed__res_0x7f0b06cb);
        this.A0A = c43961wVA0a;
        c43961wVA0a.A03 = this.A0L;
        this.A0B = AbstractC22364AkP.A0a(this, R.id._name_removed__res_0x7f0b06cc);
        this.A08 = AbstractC22364AkP.A0a(this, R.id._name_removed__res_0x7f0b06c9);
        this.A09 = AbstractC22364AkP.A0a(this, R.id._name_removed__res_0x7f0b06ca);
        C43961wV c43961wV = this.A08;
        if (c43961wV == null) {
            C24750yX.A0O("reactionOverlayViewStubHolder");
            throw C0RU.createAndThrow();
        }
        c43961wV.A02 = new C35866H5e(this, 0);
        A02(this, A00(this).A01, true);
        this.A03 = new DW7(this, 0);
        HU6 hu6 = new HU6(this);
        this.A04 = hu6;
        hu6.A04(this.A03);
        C0DX.A0C(-1413151400, iA06);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MetaAiDigestComposerLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        this.A0G = C273318u.A00(82488);
        this.A0E = C273318u.A00(82696);
        this.A0H = C273318u.A00(32913);
        this.A0F = C273318u.A00(66272);
        this.A0I = new C1071651o(C0RG.A00);
        this.A0L = new DWB(this);
        this.A0J = new C28153DOd(this);
        this.A0K = new C28152DOc(this);
        this.A0M = new C30033E5w(this, new C23932BRj("", 0.0f, true, false, false, false, true));
    }

    public /* synthetic */ MetaAiDigestComposerLayout(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i));
    }
}
