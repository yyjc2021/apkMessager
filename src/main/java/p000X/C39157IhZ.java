package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoPlayerParams;

/* renamed from: X.IhZ */
/* loaded from: classes8.dex */
public final class C39157IhZ extends AbstractC36482HUz {
    public View A00;
    public C6J2 A01;
    public C56522SCd A02;
    public C6IX A03;
    public Integer A04;
    public boolean A05;
    public boolean A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C115585c8 A0A;

    public C39157IhZ(Context context, int i) {
        super(context, null, 0);
        this.A07 = C273518x.A00(98397);
        this.A08 = C27791Ba.A00(context, 147526);
        this.A09 = C273518x.A00(66885);
        this.A04 = C0RG.A00;
        C115585c8 c115585c8A00 = AbstractC203929mD.A00();
        C24750yX.A0C(c115585c8A00);
        this.A0A = c115585c8A00;
        A0D(i);
        this.A00 = AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b034e);
        FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(context);
        A0g(C39140IhC.A00(this, 60), new C39141IhD(fbUserSessionA08, this, 15), new C39141IhD(fbUserSessionA08, this, 14), new C39141IhD(fbUserSessionA08, this, 16), new C39141IhD(fbUserSessionA08, this, 17), new C39141IhD(fbUserSessionA08, this, 18));
    }

    private final void A00(C6J9 c6j9) {
        boolean z = false;
        this.A0D = false;
        this.A04 = C0RG.A00;
        this.A03 = null;
        C56522SCd c56522SCdA01 = HVB.A01(c6j9);
        this.A02 = c56522SCdA01;
        if (this.A01 == null) {
            this.A01 = c56522SCdA01 != null ? c56522SCdA01.A0W() : null;
        }
        if (c6j9 != null) {
            VideoPlayerParams videoPlayerParams = c6j9.A03;
            if (!videoPlayerParams.A1i && !videoPlayerParams.A1M) {
                z = true;
            }
        }
        this.A05 = z;
    }

    private final void A01(C6J9 c6j9) {
        int i;
        Drawable drawable;
        VideoPlayerParams videoPlayerParams;
        if (c6j9 == null || (videoPlayerParams = c6j9.A03) == null) {
            i = C01892.fbui_play_circle;
            drawable = getContext().getDrawable(i);
        } else if (videoPlayerParams.A0Z != null) {
            i = C01892.icon_360;
            drawable = getContext().getDrawable(i);
        } else {
            if (videoPlayerParams.A1K) {
                drawable = null;
            }
            i = C01892.fbui_play_circle;
            drawable = getContext().getDrawable(i);
        }
        View view = this.A00;
        if (view != null) {
            view.setBackground(drawable);
        }
        if (!HVB.A04(c6j9) || view == null) {
            return;
        }
        AbstractC165607oQ.A1E(getContext(), view, 2132018782);
    }

    @Override // p000X.AbstractC36482HUz
    public void A0O() {
        this.A06 = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x0073 A[PHI: r4
      0x0073: PHI (r4v1 int) = (r4v0 int), (r4v0 int), (r4v0 int), (r4v0 int), (r4v0 int), (r4v2 int) binds: [B:109:0x0065, B:111:0x0069, B:152:0x00ee, B:132:0x00a1, B:115:0x0071, B:145:0x00c1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x007f  */
    @Override // p000X.AbstractC36482HUz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0X(C6J9 c6j9) {
        C6IX c6ixA06;
        int i;
        C6J2 c6j2;
        View view;
        FbUserSession fbUserSessionA0H = AbstractC36439HSu.A0H(this);
        if (c6j9 == null || !c6j9.A03.A2C) {
            this.A06 = false;
        } else {
            this.A06 = true;
            PlayerOrigin playerOrigin = ((AbstractC36482HUz) this).A03;
            if (playerOrigin == null) {
                throw AnonymousClass001.A0O();
            }
            C167227rv c167227rv = ((AbstractC36482HUz) this).A04;
            if (c167227rv == null || (c6ixA06 = c167227rv.A06()) == null) {
                c6ixA06 = ((C131276Fw) C273418w.A0D(this.A09)).A07(playerOrigin, c6j9.A03()).A06();
            }
            int iIntValue = this.A04.intValue();
            if (iIntValue == 0) {
                if (c6ixA06 == null) {
                    C18960nH.A0F("SinglePlayIconPlugin", "GrootPlayerState is null");
                    View view2 = this.A00;
                    if (view2 != null) {
                        view2.getVisibility();
                    }
                    hashCode();
                    if (view2 != null) {
                        view2.setVisibility(0);
                    }
                }
                i = 4;
                if (c6ixA06 == C6IX.A03 || c6ixA06 == C6IX.A08 || (c6ixA06 == C6IX.A07 && this.A05)) {
                    view = this.A00;
                    if (view != null) {
                        view.getVisibility();
                    }
                    hashCode();
                    if (view != null) {
                        view.setVisibility(i);
                    }
                } else if (c6ixA06 == C6IX.A0A) {
                    PlayerOrigin playerOrigin2 = ((AbstractC36482HUz) this).A03;
                    if (C24750yX.areEqual(playerOrigin2 != null ? playerOrigin2.A00 : null, PlayerOrigin.A08.A00) && this.A0M == C6I3.A0F) {
                    }
                } else {
                    C56522SCd c56522SCd = this.A02;
                    if (c56522SCd == null || !c56522SCd.A0V(-1433294616) || ((c6j2 = this.A01) != C6J2.LIVE_STOPPED && c6j2 != C6J2.SEAL_STARTED && c6j2 != C6J2.VOD_READY)) {
                        C6J9 c6j9A0E = A0E();
                        if (c6j9A0E != null) {
                            c6j9A0E.A02("AutoplayStateManager");
                            AbstractC165617oR.A19(this.A08, fbUserSessionA0H, 0);
                            ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72340271605551798L);
                        }
                        if (c6ixA06 != C6IX.A04 || !this.A0A.A0C()) {
                            View view3 = this.A00;
                            if (view3 != null) {
                                view3.getVisibility();
                            }
                            hashCode();
                            if (view3 != null) {
                                view3.setVisibility(0);
                            }
                        }
                    }
                    view = this.A00;
                    if (view != null) {
                    }
                    hashCode();
                    if (view != null) {
                    }
                }
            } else if (iIntValue != 1) {
                throw C18N.A16();
            }
            C24750yX.A0G(fbUserSessionA0H, 0);
            i = 4;
            view = this.A00;
            if (view != null) {
            }
            hashCode();
            if (view != null) {
            }
        }
        A00(c6j9);
        A01(c6j9);
    }

    @Override // p000X.AbstractC36482HUz
    public void A0d(C6J9 c6j9, boolean z) {
        C24750yX.A0G(c6j9, 0);
        if (z) {
            C24750yX.A0B(c6j9.A01);
            A00(c6j9);
        }
        FbUserSession fbUserSession = c6j9.A01;
        C24750yX.A0B(fbUserSession);
        A01(c6j9);
        L6R l6r = ((AbstractC36482HUz) this).A07;
        if (l6r == null || l6r.ADY()) {
            return;
        }
        L6Q l6q = ((AbstractC36482HUz) this).A08;
        A0i(fbUserSession, null, l6q != null ? l6q.B6L() : null);
    }

    public final void A0i(FbUserSession fbUserSession, EnumC105054wK enumC105054wK, C6IX c6ix) {
        int i;
        boolean zA1V;
        C6J2 c6j2;
        C24750yX.A0G(fbUserSession, 0);
        C0M4 c0m4 = this.A08.A00;
        c0m4.get();
        if (((AbstractC90794Lp) C273418w.A0D(this.A07)).A0U()) {
            i = 4;
        } else {
            if (c6ix == null) {
                return;
            }
            int iIntValue = this.A04.intValue();
            if (iIntValue == 0) {
                i = 4;
                if (!c6ix.A00() && (c6ix != C6IX.A07 || !this.A05)) {
                    if (c6ix == C6IX.A0A) {
                        PlayerOrigin playerOrigin = ((AbstractC36482HUz) this).A03;
                        if (!C24750yX.areEqual(playerOrigin != null ? playerOrigin.A00 : null, PlayerOrigin.A08.A00) || this.A0M != C6I3.A0F) {
                            return;
                        }
                    } else {
                        C56522SCd c56522SCd = this.A02;
                        if (c56522SCd == null || !c56522SCd.A0V(-1433294616) || ((c6j2 = this.A01) != C6J2.LIVE_STOPPED && c6j2 != C6J2.SEAL_STARTED && c6j2 != C6J2.VOD_READY)) {
                            C6J9 c6j9A0E = A0E();
                            if (c6j9A0E != null) {
                                c6j9A0E.A02("AutoplayStateManager");
                                c0m4.get();
                                ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72340271605551798L);
                            }
                            C115585c8 c115585c8 = this.A0A;
                            if (c115585c8.A2V) {
                                zA1V = c115585c8.A2U;
                            } else {
                                zA1V = C18N.A1V(C1DO.A09, c115585c8.A4q, 36312995028211997L);
                                c115585c8.A2U = zA1V;
                                c115585c8.A2V = true;
                            }
                            if (!zA1V || ((c6ix != C6IX.A02 && c6ix != C6IX.A06) || enumC105054wK != EnumC105054wK.A1u)) {
                                if (c6ix != C6IX.A04 || !this.A06 || !c115585c8.A0C()) {
                                    View view = this.A00;
                                    if (view != null) {
                                        view.getVisibility();
                                    }
                                    hashCode();
                                    if (view != null) {
                                        view.setVisibility(0);
                                        return;
                                    }
                                    return;
                                }
                            }
                        }
                    }
                }
            } else if (iIntValue != 1) {
                throw C18N.A16();
            }
            i = 4;
        }
        View view2 = this.A00;
        if (view2 != null) {
            view2.getVisibility();
        }
        hashCode();
        if (view2 != null) {
            view2.setVisibility(i);
        }
    }

    @Override // p000X.AbstractC36482HUz, p000X.InterfaceC162907ja
    public void Cqg(C6G2 c6g2) {
        String string;
        C24750yX.A0G(c6g2, 0);
        super.Cqg(c6g2);
        c6g2.A05("SinglePlayIconPlugin", "PlayIconState", 1 - this.A04.intValue() != 0 ? "DEFAULT" : "HIDE");
        C6IX c6ix = this.A03;
        if (c6ix == null || (string = c6ix.toString()) == null) {
            string = "";
        }
        c6g2.A05("SinglePlayIconPlugin", "LastPlaybackState", string);
    }
}
