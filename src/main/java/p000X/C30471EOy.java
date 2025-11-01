package p000X;

import android.content.Context;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.widget.tokenizedtypeahead.TokenizedAutoCompleteTextView;

/* renamed from: X.EOy */
/* loaded from: classes7.dex */
public final class C30471EOy extends AbstractC89334Eq {

    /* renamed from: $t */
    public final int f1704$t;
    public final Object A00;

    public C30471EOy(Object obj, int i) {
        this.f1704$t = i;
        this.A00 = obj;
    }

    @Override // p000X.AbstractC89334Eq
    public void A06(RecyclerView recyclerView, int i) {
        C33881FxW c33881FxW;
        C34229GDq c34229GDq;
        TokenizedAutoCompleteTextView tokenizedAutoCompleteTextView;
        switch (this.f1704$t) {
            case 1:
                if (i == 0) {
                    C30604EVu c30604EVu = (C30604EVu) this.A00;
                    int i2 = C30604EVu.A0e;
                    GLJ glj = c30604EVu.A08;
                    String str = "impressionItemAccumulator";
                    if (glj != null) {
                        C4GG c4ggA0e = C18N.A0e(glj.A02());
                        while (c4ggA0e.hasNext()) {
                            C30244EEs.A00(c30604EVu, c4ggA0e);
                        }
                        GLJ glj2 = c30604EVu.A08;
                        if (glj2 != null) {
                            glj2.A0B.clear();
                            C34558GbV c34558GbV = c30604EVu.A05;
                            if (c34558GbV != null) {
                                C23116AxS c23116AxS = c34558GbV.A0N;
                                if (c23116AxS != null) {
                                    c23116AxS.A02();
                                    return;
                                }
                                return;
                            }
                            str = "viewDataModel";
                        }
                    }
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                return;
            case 2:
            case 4:
            default:
                return;
            case 3:
                if (i != 0) {
                    EVh.A02((EVh) this.A00);
                    return;
                }
                return;
            case 5:
                if (i != 0) {
                    F2j.A07((F2j) this.A00);
                    return;
                }
                return;
            case 6:
                if (i != 0) {
                    F2m f2m = (F2m) this.A00;
                    if (f2m.A0e) {
                        JD8.A00(f2m.A0E, "omnipicker_search_bar_tag");
                        return;
                    }
                    return;
                }
                return;
            case 7:
                if (i == 0 || (tokenizedAutoCompleteTextView = (c34229GDq = ((C30607EVz) this.A00).A0K).A0N) == null) {
                    return;
                }
                AbstractC22359AkK.A1A(tokenizedAutoCompleteTextView, c34229GDq.A04);
                return;
            case 8:
                ((EVt) this.A00).A00 = recyclerView.computeVerticalScrollOffset();
                return;
            case 9:
                C24750yX.A0G(recyclerView, 0);
                if (i != 0) {
                    AbstractC22363AkO.A11(recyclerView);
                    recyclerView.setDescendantFocusability(131072);
                    recyclerView.requestFocus();
                }
                C30230EEb c30230EEb = (C30230EEb) this.A00;
                if (c30230EEb.A0I && i == 1 && ECH.A0R(c30230EEb.A0Q).A0E(c30230EEb.A0P) && (c33881FxW = c30230EEb.A0A) != null) {
                    C30229EEa c30229EEa = c33881FxW.A00;
                    C41321rL c41321rLA0R = ECH.A0R(c30229EEa.A16);
                    FbUserSession fbUserSession = c30229EEa.A05;
                    if (fbUserSession == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    if (c41321rLA0R.A0E(fbUserSession)) {
                        C34206GCk c34206GCk = c30229EEa.A1E;
                        Context contextRequireContext = c30229EEa.requireContext();
                        FbUserSession fbUserSession2 = c30229EEa.A05;
                        if (fbUserSession2 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        C5TV c5tv = c30229EEa.A0A;
                        if (c5tv == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        c34206GCk.A00(contextRequireContext, fbUserSession2, c5tv, 2);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override // p000X.AbstractC89334Eq
    public void A07(RecyclerView recyclerView, int i, int i2) {
        LinearLayoutManager linearLayoutManager;
        C33881FxW c33881FxW;
        HSX hsxA1Z;
        switch (this.f1704$t) {
            case 0:
                C24750yX.A0G(recyclerView, 0);
                AbstractC882949k abstractC882949k = recyclerView.A0K;
                if (!(abstractC882949k instanceof LinearLayoutManager) || (linearLayoutManager = (LinearLayoutManager) abstractC882949k) == null) {
                    return;
                }
                C667430c c667430c = (C667430c) this.A00;
                EnumC35341fo enumC35341fo = C667430c.A0R;
                C44481xR c44481xR = c667430c.A06;
                if (c44481xR == null) {
                    C24750yX.A0O("sectionTree");
                    throw C0RU.createAndThrow();
                }
                c44481xR.A0O(linearLayoutManager.A1r(), linearLayoutManager.A1t(), linearLayoutManager.A1q(), linearLayoutManager.A1s(), 0);
                return;
            case 2:
                if (i2 != 0) {
                    EE4 ee4 = (EE4) this.A00;
                    if (ee4.A03 != null) {
                        AbstractC882949k abstractC882949k2 = recyclerView.A0K;
                        if (abstractC882949k2 instanceof LinearLayoutManager) {
                            ((LinearLayoutManager) abstractC882949k2).A1r();
                        }
                        ee4.A03.A00.A00 = -1;
                    }
                }
                EE4 ee42 = (EE4) this.A00;
                boolean z = !AbstractC22354AkF.A1Z(recyclerView);
                boolean z2 = !recyclerView.canScrollVertically(1);
                if (z == ee42.A07 && z2 == ee42.A06) {
                    return;
                }
                ee42.A07 = z;
                ee42.A06 = z2;
                InterfaceC36282HMi interfaceC36282HMi = ee42.A04;
                if (interfaceC36282HMi != null) {
                    interfaceC36282HMi.CS4();
                    return;
                }
                return;
            case 4:
                boolean z3 = !AbstractC22354AkF.A1Z(recyclerView);
                EVZ evz = (EVZ) this.A00;
                if (z3 != evz.A07) {
                    evz.A07 = z3;
                    C33745Fuu c33745Fuu = evz.A04;
                    if (c33745Fuu != null) {
                        c33745Fuu.A00.A00();
                        return;
                    }
                    return;
                }
                return;
            case 9:
                C24750yX.A0G(recyclerView, 0);
                boolean zA1Z = AbstractC22354AkF.A1Z(recyclerView);
                boolean z4 = !zA1Z;
                AbstractC882949k abstractC882949k3 = recyclerView.A0K;
                if (abstractC882949k3 instanceof LinearLayoutManager) {
                    int iA1t = ((LinearLayoutManager) abstractC882949k3).A1t();
                    C30230EEb c30230EEb = (C30230EEb) this.A00;
                    if (c30230EEb.A01 != iA1t) {
                        c30230EEb.A01 = iA1t;
                        G65 g65 = c30230EEb.A0B;
                        if (g65 != null && (c33881FxW = c30230EEb.A0A) != null) {
                            C30229EEa c30229EEa = c33881FxW.A00;
                            if (c30229EEa.A05 != null) {
                                C30229EEa.A02(c30229EEa);
                                if (c30229EEa.A05 == null) {
                                    throw AnonymousClass001.A0O();
                                }
                                boolean zA1X = C18N.A1X(C1CO.A03(), 72342165686067545L);
                                boolean zA1X2 = C18N.A1X(C1CO.A03(), 72342165686460766L);
                                if (zA1X && zA1X2 && (hsxA1Z = c30229EEa.A1Z()) != null) {
                                    hsxA1Z.CBN(g65.A05, iA1t);
                                }
                            }
                        }
                    }
                }
                C30230EEb c30230EEb2 = (C30230EEb) this.A00;
                G8S g8s = c30230EEb2.A09;
                if (g8s == null || c30230EEb2.A0L == z4) {
                    return;
                }
                c30230EEb2.A0L = z4;
                g8s.A00(!zA1Z ? C30230EEb.A0V : C30230EEb.A0W);
                return;
            default:
                return;
        }
    }
}
