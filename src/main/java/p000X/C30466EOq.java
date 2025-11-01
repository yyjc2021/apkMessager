package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.SeekBar;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbui.widget.glyph.GlyphView;
import com.facebook.messaging.montage.forked.viewer.footer.AnimatedReactionBar;
import com.facebook.messaging.montage.model.MontageUser;
import com.facebook.messaging.montage.model.cards.MontageFeedbackPollOption;
import com.facebook.messaging.montage.viewer.reaction.MontageReactionBadgeUserTileView;
import com.facebook.messaging.montage.viewer.seensheet.MontageSeenSheetPollVoterView;
import com.facebook.messaging.montage.viewer.seensheet.MontageSeenSheetViewerItemView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.user.model.UserKey;
import com.facebook.widget.text.BetterTextView;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.EOq, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30466EOq extends C4K7 {
    public int A00;
    public Context A01;
    public FbUserSession A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public GCB A06;
    public ImmutableList A07;
    public C4G6 A08;
    public List A09;
    public List A0A;
    public List A0B;
    public Map A0C;
    public Map A0D;

    @Override // p000X.C4K7
    public void Bro(C44C c44c, int i) throws Resources.NotFoundException {
        C24750yX.A0G(c44c, 0);
        int i2 = c44c.A01;
        if (i2 == 1) {
            MontageUser montageUser = ((GIV) this.A09.get(i)).A01;
            EP9 ep9 = (EP9) c44c;
            if (montageUser != null) {
                Collection collectionAWR = this.A08.AWR(montageUser.A01);
                C24750yX.A0C(collectionAWR);
                FbUserSession fbUserSession = this.A02;
                C24750yX.A0G(fbUserSession, 0);
                ep9.A01 = montageUser;
                View view = ep9.A0I;
                C24750yX.A0K(view, "null cannot be cast to non-null type com.facebook.messaging.montage.viewer.seensheet.MontageSeenSheetViewerItemView");
                MontageSeenSheetViewerItemView montageSeenSheetViewerItemView = (MontageSeenSheetViewerItemView) view;
                C46M c46m = ep9.A03;
                UserKey userKey = montageUser.A01;
                boolean zBcN = c46m.BcN(userKey);
                montageSeenSheetViewerItemView.A01 = montageUser;
                String strA03 = ((C30293EGx) C273418w.A0D(montageSeenSheetViewerItemView.A05)).A03(fbUserSession, montageUser);
                BetterTextView betterTextView = montageSeenSheetViewerItemView.A03;
                if (betterTextView != null) {
                    if (strA03 == null || strA03.length() == 0) {
                        strA03 = montageSeenSheetViewerItemView.getResources().getString(2132027322);
                    }
                    betterTextView.setText(strA03);
                }
                MontageReactionBadgeUserTileView montageReactionBadgeUserTileView = montageSeenSheetViewerItemView.A02;
                if (montageReactionBadgeUserTileView != null) {
                    montageReactionBadgeUserTileView.A03(zBcN ? C53512a1.A04(userKey, EnumC51172Oe.A01) : C53512a1.A02(userKey));
                }
                AnimatedReactionBar animatedReactionBar = montageSeenSheetViewerItemView.A00;
                if (animatedReactionBar != null) {
                    animatedReactionBar.A0F(((C34660GdE) C273418w.A0D(montageSeenSheetViewerItemView.A04)).A00(C18N.A0c(), AbstractC33190FlR.A00(collectionAWR)));
                    return;
                }
                return;
            }
            return;
        }
        if (i2 == 4) {
            MontageUser montageUser2 = ((GIV) this.A09.get(i)).A01;
            String str = ((GIV) this.A09.get(i)).A02;
            EP8 ep8 = (EP8) c44c;
            FbUserSession fbUserSession2 = this.A02;
            C24750yX.A0G(fbUserSession2, 0);
            if (montageUser2 != null) {
                ep8.A01 = montageUser2;
                View view2 = ep8.A0I;
                C24750yX.A0K(view2, "null cannot be cast to non-null type com.facebook.messaging.montage.viewer.seensheet.MontageSeenSheetPollVoterView");
                MontageSeenSheetPollVoterView montageSeenSheetPollVoterView = (MontageSeenSheetPollVoterView) view2;
                C46M c46m2 = ep8.A03;
                UserKey userKey2 = montageUser2.A01;
                boolean zBcN2 = c46m2.BcN(userKey2);
                if (str == null) {
                    str = "";
                }
                montageSeenSheetPollVoterView.A01 = montageUser2;
                String strA032 = ((C30293EGx) C273418w.A0D(montageSeenSheetPollVoterView.A05)).A03(fbUserSession2, montageUser2);
                BetterTextView betterTextView2 = montageSeenSheetPollVoterView.A03;
                if (betterTextView2 != null) {
                    if (strA032 == null || strA032.length() == 0) {
                        strA032 = montageSeenSheetPollVoterView.getResources().getString(2132027322);
                    }
                    betterTextView2.setText(strA032);
                }
                BetterTextView betterTextView3 = montageSeenSheetPollVoterView.A04;
                if (betterTextView3 != null) {
                    betterTextView3.setText(str);
                }
                MontageReactionBadgeUserTileView montageReactionBadgeUserTileView2 = montageSeenSheetPollVoterView.A02;
                if (montageReactionBadgeUserTileView2 != null) {
                    montageReactionBadgeUserTileView2.A03(zBcN2 ? C53512a1.A04(userKey2, EnumC51172Oe.A01) : C53512a1.A02(userKey2));
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C4K7
    public C44C Byn(ViewGroup viewGroup, int i) {
        int size;
        BetterTextView betterTextView;
        Context context;
        int i2;
        EP7 ep7;
        EP7 ep72;
        String strA14;
        EP7 ep73;
        C24750yX.A0G(viewGroup, 0);
        C18P.A11(viewGroup, AbstractC165627oS.A0o(this.A03));
        if (i == 0) {
            View viewInflate = LayoutInflater.from(this.A01).inflate(C01932._name_removed__res_0x7f1e04b9, viewGroup, false);
            List list = C44C.A0J;
            C24750yX.A0F(viewInflate);
            MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(this.A03);
            size = this.A00;
            C18P.A1I(viewInflate, migColorSchemeA0o);
            EP7 ep74 = new EP7(viewInflate);
            ep74.A00 = AbstractC93734aB.A0B(viewInflate);
            betterTextView = (BetterTextView) viewInflate.findViewById(R.id._name_removed__res_0x7f0b1876);
            ep74.A01 = betterTextView;
            C18P.A11(viewInflate, migColorSchemeA0o);
            ep7 = ep74;
            if (betterTextView != null) {
                ECG.A1B(betterTextView, migColorSchemeA0o);
                context = ep74.A00;
                i2 = 2132027400;
                ep73 = ep74;
                strA14 = AbstractC165627oS.A14(context, Integer.valueOf(size), i2);
                ep72 = ep73;
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return ep7;
        }
        if (i == 1) {
            List list2 = C44C.A0J;
            FbUserSession fbUserSession = this.A02;
            Context context2 = this.A01;
            C24750yX.A0G(context2, 0);
            View viewInflate2 = LayoutInflater.from(context2).inflate(C01932._name_removed__res_0x7f1e04ba, viewGroup, false);
            C24750yX.A0K(viewInflate2, "null cannot be cast to non-null type com.facebook.messaging.montage.viewer.seensheet.MontageSeenSheetViewerItemView");
            MontageSeenSheetViewerItemView montageSeenSheetViewerItemView = (MontageSeenSheetViewerItemView) viewInflate2;
            C46M c46m = (C46M) C273418w.A0D(this.A05);
            MigColorScheme migColorSchemeA0o2 = AbstractC165627oS.A0o(this.A03);
            C34640Gcq c34640Gcq = (C34640Gcq) C273418w.A0D(this.A04);
            if (c34640Gcq.A00() != null && C0RG.A00 != c34640Gcq.A00()) {
                c34640Gcq.A00();
            }
            GCB gcb = this.A06;
            C18Q.A0J(1, fbUserSession, montageSeenSheetViewerItemView, c46m, migColorSchemeA0o2);
            EP9 ep9 = new EP9(montageSeenSheetViewerItemView);
            ep9.A00 = fbUserSession;
            ep9.A03 = c46m;
            ep9.A02 = gcb;
            MontageReactionBadgeUserTileView montageReactionBadgeUserTileView = montageSeenSheetViewerItemView.A02;
            if (montageReactionBadgeUserTileView != null) {
                montageReactionBadgeUserTileView.A01(migColorSchemeA0o2.AlR());
            }
            BetterTextView betterTextView2 = montageSeenSheetViewerItemView.A03;
            if (betterTextView2 != null) {
                AbstractC22355AkG.A16(betterTextView2, migColorSchemeA0o2);
            }
            ViewOnClickListenerC34510Gai.A01(montageSeenSheetViewerItemView, ep9, 93);
            ep7 = ep9;
        } else if (i == 3) {
            View viewInflate3 = LayoutInflater.from(this.A01).inflate(C01932._name_removed__res_0x7f1e04b5, viewGroup, false);
            List list3 = C44C.A0J;
            C24750yX.A0F(viewInflate3);
            MigColorScheme migColorSchemeA0o3 = AbstractC165627oS.A0o(this.A03);
            List list4 = this.A0B;
            C24750yX.A0H(viewInflate3, 1, migColorSchemeA0o3);
            EPA epa = new EPA(viewInflate3);
            BetterTextView betterTextView3 = (BetterTextView) AbstractC07540Bh.A02(viewInflate3, R.id._name_removed__res_0x7f0b11d2);
            epa.A04 = betterTextView3;
            BetterTextView betterTextView4 = (BetterTextView) AbstractC07540Bh.A02(viewInflate3, R.id._name_removed__res_0x7f0b11cd);
            epa.A03 = betterTextView4;
            BetterTextView betterTextView5 = (BetterTextView) AbstractC07540Bh.A02(viewInflate3, R.id._name_removed__res_0x7f0b11cc);
            epa.A02 = betterTextView5;
            BetterTextView betterTextView6 = (BetterTextView) AbstractC07540Bh.A02(viewInflate3, R.id._name_removed__res_0x7f0b11d4);
            epa.A06 = betterTextView6;
            BetterTextView betterTextView7 = (BetterTextView) AbstractC07540Bh.A02(viewInflate3, R.id._name_removed__res_0x7f0b11d3);
            epa.A05 = betterTextView7;
            epa.A00 = (SeekBar) AbstractC07540Bh.A02(viewInflate3, R.id._name_removed__res_0x7f0b11ce);
            epa.A01 = (SeekBar) AbstractC07540Bh.A02(viewInflate3, R.id._name_removed__res_0x7f0b11d5);
            ECG.A1B(betterTextView3, migColorSchemeA0o3);
            ECG.A1B(betterTextView5, migColorSchemeA0o3);
            AbstractC22355AkG.A16(betterTextView4, migColorSchemeA0o3);
            ECG.A1B(betterTextView7, migColorSchemeA0o3);
            AbstractC22355AkG.A16(betterTextView6, migColorSchemeA0o3);
            ep7 = epa;
            if (list4 != null) {
                int i3 = ((MontageFeedbackPollOption) list4.get(0)).A02;
                int i4 = ((MontageFeedbackPollOption) list4.get(1)).A02;
                SeekBar seekBar = epa.A00;
                int i5 = i3 + i4;
                seekBar.setMax(i5);
                SeekBar seekBar2 = epa.A01;
                seekBar2.setMax(i5);
                seekBar.setProgress(i3);
                seekBar2.setProgress(i4);
                epa.A02.setText(((MontageFeedbackPollOption) list4.get(0)).A04);
                epa.A05.setText(((MontageFeedbackPollOption) list4.get(1)).A04);
                epa.A03.setText(String.valueOf(i3));
                betterTextView = epa.A06;
                strA14 = String.valueOf(i4);
                ep72 = epa;
            }
        } else if (i == 4) {
            List list5 = C44C.A0J;
            FbUserSession fbUserSession2 = this.A02;
            Context context3 = this.A01;
            C24750yX.A0G(context3, 0);
            View viewInflate4 = LayoutInflater.from(context3).inflate(C01932._name_removed__res_0x7f1e04b7, viewGroup, false);
            C24750yX.A0K(viewInflate4, "null cannot be cast to non-null type com.facebook.messaging.montage.viewer.seensheet.MontageSeenSheetPollVoterView");
            MontageSeenSheetPollVoterView montageSeenSheetPollVoterView = (MontageSeenSheetPollVoterView) viewInflate4;
            C46M c46m2 = (C46M) C273418w.A0D(this.A05);
            MigColorScheme migColorSchemeA0o4 = AbstractC165627oS.A0o(this.A03);
            C34640Gcq c34640Gcq2 = (C34640Gcq) C273418w.A0D(this.A04);
            boolean z = false;
            if (c34640Gcq2.A00() != null && C0RG.A00 != c34640Gcq2.A00() && C0RG.A01 != c34640Gcq2.A00()) {
                z = true;
            }
            GCB gcb2 = this.A06;
            AbstractC93764aE.A0j(1, fbUserSession2, montageSeenSheetPollVoterView, c46m2);
            C24750yX.A0G(migColorSchemeA0o4, 4);
            EP8 ep8 = new EP8(montageSeenSheetPollVoterView);
            ep8.A00 = fbUserSession2;
            ep8.A03 = c46m2;
            ep8.A02 = gcb2;
            GlyphView glyphView = montageSeenSheetPollVoterView.A00;
            MontageReactionBadgeUserTileView montageReactionBadgeUserTileView2 = montageSeenSheetPollVoterView.A02;
            if (montageReactionBadgeUserTileView2 != null) {
                montageReactionBadgeUserTileView2.A01(migColorSchemeA0o4.BHB());
            }
            BetterTextView betterTextView8 = montageSeenSheetPollVoterView.A03;
            if (betterTextView8 != null) {
                AbstractC22355AkG.A16(betterTextView8, migColorSchemeA0o4);
            }
            BetterTextView betterTextView9 = montageSeenSheetPollVoterView.A04;
            if (betterTextView9 != null) {
                ECG.A1B(betterTextView9, migColorSchemeA0o4);
            }
            GlyphView glyphView2 = montageSeenSheetPollVoterView.A00;
            if (glyphView2 != null) {
                glyphView2.A00(migColorSchemeA0o4.B7P());
            }
            if (glyphView != null && z) {
                glyphView.setVisibility(0);
            }
            ViewOnClickListenerC34510Gai.A01(montageSeenSheetPollVoterView, ep8, 90);
            ep7 = ep8;
            if (glyphView != null) {
                ViewOnClickListenerC34510Gai.A01(glyphView, ep8, 91);
                ep7 = ep8;
            }
        } else {
            if (i != 5) {
                if (i != 9) {
                    if (i != 10) {
                        throw C18O.A0V("unknown view type: ", i);
                    }
                    View viewInflate5 = LayoutInflater.from(this.A01).inflate(C01932._name_removed__res_0x7f1e04b3, viewGroup, false);
                    List list6 = C44C.A0J;
                    C24750yX.A0F(viewInflate5);
                    MigColorScheme migColorSchemeA0o5 = AbstractC165627oS.A0o(this.A03);
                    C24750yX.A0H(viewInflate5, 1, migColorSchemeA0o5);
                    EP0 ep0 = new EP0(viewInflate5);
                    AbstractC165617oR.A11(viewInflate5, migColorSchemeA0o5.Aw9());
                    return ep0;
                }
                View viewInflate6 = LayoutInflater.from(this.A01).inflate(C01932._name_removed__res_0x7f1e04bb, viewGroup, false);
                List list7 = C44C.A0J;
                C24750yX.A0F(viewInflate6);
                MigColorScheme migColorSchemeA0o6 = AbstractC165627oS.A0o(this.A03);
                C24750yX.A0H(viewInflate6, 1, migColorSchemeA0o6);
                EP1 ep1 = new EP1(viewInflate6);
                TextView textViewA0C = ECI.A0C(viewInflate6, R.id._name_removed__res_0x7f0b18ea);
                TextView textViewA0C2 = ECI.A0C(viewInflate6, R.id._name_removed__res_0x7f0b18e9);
                C18P.A11(viewInflate6, migColorSchemeA0o6);
                ECG.A1B(textViewA0C, migColorSchemeA0o6);
                ECG.A1B(textViewA0C2, migColorSchemeA0o6);
                return ep1;
            }
            View viewInflate7 = LayoutInflater.from(this.A01).inflate(C01932._name_removed__res_0x7f1e04b6, viewGroup, false);
            List list8 = C44C.A0J;
            C24750yX.A0F(viewInflate7);
            MigColorScheme migColorSchemeA0o7 = AbstractC165627oS.A0o(this.A03);
            Map map = this.A0C;
            size = map != null ? map.size() : 0;
            C24750yX.A0H(viewInflate7, 1, migColorSchemeA0o7);
            EP6 ep6 = new EP6(viewInflate7);
            betterTextView = (BetterTextView) viewInflate7.findViewById(R.id._name_removed__res_0x7f0b1884);
            ep6.A01 = betterTextView;
            ep6.A00 = AbstractC93734aB.A0B(viewInflate7);
            C18P.A11(viewInflate7, migColorSchemeA0o7);
            ep7 = ep6;
            if (betterTextView != null) {
                ECG.A1B(betterTextView, migColorSchemeA0o7);
                context = ep6.A00;
                i2 = 2132027398;
                ep73 = ep6;
                strA14 = AbstractC165627oS.A14(context, Integer.valueOf(size), i2);
                ep72 = ep73;
            }
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ep7;
        betterTextView.setText(strA14);
        ep7 = ep72;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ep7;
    }

    @Override // p000X.C4K7
    public int getItemCount() {
        return this.A09.size();
    }

    @Override // p000X.C4K7
    public int getItemViewType(int i) {
        return ((GIV) this.A09.get(i)).A00;
    }
}
