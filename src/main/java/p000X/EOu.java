package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.forked.viewer.footer.AnimatedReactionBar;
import com.facebook.messaging.montage.forked.viewer.model.ReactionStickerModel;
import com.facebook.messaging.montage.model.MontageUser;
import com.facebook.messaging.montage.model.cards.MontageFeedbackOverlay;
import com.facebook.messaging.montage.model.cards.MontageFeedbackPoll;
import com.facebook.messaging.montage.model.cards.MontageFeedbackPollOption;
import com.facebook.messaging.montage.model.cards.MontageReactionSticker;
import com.facebook.messaging.montage.viewer.reaction.MontageReactionBadgeUserTileView;
import com.facebook.messaging.montage.viewer.seensheet.MontageSeenByListItemView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.user.model.UserKey;
import com.facebook.widget.CustomLinearLayout;
import com.facebook.widget.text.BetterTextView;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class EOu extends C4K7 {
    public int A00;
    public Context A01;
    public FbUserSession A02;
    public C0M4 A03;
    public C273418w A04;
    public C30293EGx A05;
    public GCB A06;
    public MigColorScheme A07;
    public C4G6 A08;
    public List A09;
    public List A0A;
    public List A0B;
    public Map A0C;
    public Map A0D;
    public boolean A0E;
    public List A0F;

    public static final void A00(EOu eOu) {
        ImmutableSet immutableSet;
        List list = eOu.A09;
        list.clear();
        GIV.A00(null, list, 0);
        List<MontageFeedbackOverlay> list2 = eOu.A0A;
        if (list2 != null) {
            eOu.A0C = AnonymousClass001.A0w();
            eOu.A0D = AnonymousClass001.A0w();
            eOu.A0F = AnonymousClass001.A0t();
            for (MontageFeedbackOverlay montageFeedbackOverlay : list2) {
                MontageFeedbackPoll montageFeedbackPoll = montageFeedbackOverlay.A05;
                MontageReactionSticker montageReactionSticker = montageFeedbackOverlay.A09;
                if (montageFeedbackPoll != null && !C24750yX.areEqual(montageFeedbackPoll.A06, "FIVE_OPTION_STAR_RATING")) {
                    GIV.A00(null, list, 3);
                    eOu.A0E = montageFeedbackPoll.A09;
                    ImmutableList immutableList = montageFeedbackPoll.A03;
                    C4GG c4ggA0e = C18N.A0e(immutableList);
                    while (c4ggA0e.hasNext()) {
                        MontageFeedbackPollOption montageFeedbackPollOption = (MontageFeedbackPollOption) c4ggA0e.next();
                        ImmutableSet immutableSet2 = montageFeedbackPollOption.A03;
                        if (C0DB.A00(immutableSet2) && immutableSet2 != null) {
                            C4GG c4ggA0e2 = C18N.A0e(immutableSet2);
                            while (c4ggA0e2.hasNext()) {
                                Object next = c4ggA0e2.next();
                                Map map = eOu.A0C;
                                C24750yX.A0B(map);
                                map.put(next, montageFeedbackPollOption.A04);
                            }
                        }
                    }
                    List list3 = eOu.A0F;
                    if (list3 != null) {
                        list3.addAll(immutableList);
                    }
                } else if (montageReactionSticker != null && (immutableSet = montageReactionSticker.A02) != null && !immutableSet.isEmpty()) {
                    C4GG c4ggA0e3 = C18N.A0e(immutableSet);
                    while (c4ggA0e3.hasNext()) {
                        Object next2 = c4ggA0e3.next();
                        Map map2 = eOu.A0D;
                        C24750yX.A0B(map2);
                        map2.put(next2, montageReactionSticker.A04);
                    }
                }
            }
        }
        Iterator it = eOu.A0B.iterator();
        while (it.hasNext()) {
            GIV.A00((MontageUser) it.next(), eOu.A09, 1);
        }
        if (eOu.A00 > 0) {
            GIV.A00(null, list, 2);
        }
    }

    @Override // p000X.C4K7
    public void Bro(C44C c44c, int i) throws Resources.NotFoundException {
        ImmutableList immutableListM410of;
        C24750yX.A0G(c44c, 0);
        int i2 = c44c.A01;
        if (i2 == 0) {
            ((EPF) c44c).A00.setText(String.valueOf(this.A0B.size()));
            return;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                int i3 = this.A00;
                BetterTextView betterTextView = ((EPE) c44c).A00;
                betterTextView.setText(AbstractC22360AkL.A0r(betterTextView.getResources(), i3, R.plurals._name_removed__res_0x7f12008d));
                return;
            }
            if (i2 == 3) {
                EPD epd = (EPD) c44c;
                List<MontageFeedbackPollOption> list = this.A0F;
                if (list == null) {
                    throw AnonymousClass001.A0O();
                }
                CustomLinearLayout customLinearLayout = epd.A00;
                customLinearLayout.removeAllViews();
                EOu eOu = epd.A01;
                MigColorScheme migColorScheme = eOu.A07;
                AbstractC165617oR.A11(customLinearLayout, migColorScheme.AlR());
                for (MontageFeedbackPollOption montageFeedbackPollOption : list) {
                    FFZ ffz = new FFZ(AbstractC93734aB.A0B(customLinearLayout), null, 0);
                    ffz.A0E(C01932._name_removed__res_0x7f1e04ae);
                    ffz.A01 = AbstractC93764aE.A0P(ffz, R.id._name_removed__res_0x7f0b1883);
                    ffz.A00 = AbstractC93764aE.A0P(ffz, R.id._name_removed__res_0x7f0b1009);
                    boolean z = eOu.A0E;
                    C24750yX.A0G(montageFeedbackPollOption, 0);
                    BetterTextView betterTextView2 = ffz.A01;
                    if (betterTextView2 != null) {
                        betterTextView2.setText(String.valueOf(z ? montageFeedbackPollOption.A01 : montageFeedbackPollOption.A02));
                    }
                    BetterTextView betterTextView3 = ffz.A00;
                    if (betterTextView3 != null) {
                        betterTextView3.setText(ffz.getResources().getQuantityString(R.plurals._name_removed__res_0x7f120089, montageFeedbackPollOption.A02, montageFeedbackPollOption.A04));
                    }
                    TextView textView = (TextView) AbstractC07540Bh.A02(ffz, R.id._name_removed__res_0x7f0b1883);
                    TextView textView2 = (TextView) AbstractC07540Bh.A02(ffz, R.id._name_removed__res_0x7f0b1009);
                    AbstractC22355AkG.A16(textView, migColorScheme);
                    AbstractC22355AkG.A16(textView2, migColorScheme);
                    customLinearLayout.addView(ffz);
                }
                return;
            }
            return;
        }
        MontageUser montageUser = ((GIV) this.A09.get(i)).A01;
        EPB epb = (EPB) c44c;
        if (montageUser != null) {
            View view = epb.A0I;
            C24750yX.A0K(view, "null cannot be cast to non-null type com.facebook.messaging.montage.viewer.seensheet.MontageSeenByListItemView");
            MontageSeenByListItemView montageSeenByListItemView = (MontageSeenByListItemView) view;
            UserKey userKey = montageUser.A01;
            C24750yX.A0C(userKey);
            String str = userKey.f3830id;
            if (str != null) {
                EOu eOu2 = epb.A00;
                FbUserSession fbUserSession = eOu2.A02;
                boolean zBcN = ((C46M) C273418w.A0D(eOu2.A04)).BcN(userKey);
                String strA0t = AbstractC93744aC.A0t(str, eOu2.A0C);
                String strA0t2 = AbstractC93744aC.A0t(str, eOu2.A0D);
                C4G6 c4g6 = eOu2.A08;
                Collection collectionAWR = c4g6 != null ? c4g6.AWR(userKey) : null;
                C24750yX.A0G(fbUserSession, 0);
                montageSeenByListItemView.A04 = montageUser;
                boolean z2 = zBcN && (strA0t2 == null || strA0t2.length() == 0);
                C30293EGx c30293EGx = (C30293EGx) C273418w.A0D(montageSeenByListItemView.A09);
                String strA03 = c30293EGx != null ? c30293EGx.A03(fbUserSession, montageUser) : null;
                if (montageSeenByListItemView.A01 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                if (montageSeenByListItemView.A05 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                if (strA03 == null || strA03.length() == 0) {
                    strA03 = montageSeenByListItemView.getResources().getString(2132027322);
                }
                C24750yX.A0F(strA03);
                TextView textView3 = montageSeenByListItemView.A01;
                if (textView3 != null) {
                    textView3.setText(strA03);
                }
                MontageReactionBadgeUserTileView montageReactionBadgeUserTileView = montageSeenByListItemView.A05;
                if (montageReactionBadgeUserTileView != null) {
                    montageReactionBadgeUserTileView.A03(z2 ? C53512a1.A04(userKey, EnumC51172Oe.A01) : C53512a1.A02(userKey));
                }
                TextView textView4 = montageSeenByListItemView.A02;
                if (textView4 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                if (montageSeenByListItemView.A03 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                if (montageSeenByListItemView.A00 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                if (strA0t != null) {
                    textView4.setText(strA0t);
                    TextView textView5 = montageSeenByListItemView.A02;
                    if (textView5 != null) {
                        textView5.setVisibility(0);
                    }
                } else {
                    textView4.setVisibility(8);
                }
                AnimatedReactionBar animatedReactionBar = montageSeenByListItemView.A03;
                if (animatedReactionBar != null) {
                    C34660GdE c34660GdE = (C34660GdE) C273418w.A0D(montageSeenByListItemView.A08);
                    if (strA0t2 == null || strA0t2.length() == 0) {
                        immutableListM410of = ImmutableList.m410of();
                    } else {
                        ReactionStickerModel reactionStickerModel = new ReactionStickerModel();
                        ECF.A1W("");
                        reactionStickerModel.A00 = "";
                        reactionStickerModel.A01 = strA0t2;
                        reactionStickerModel.A02 = "";
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        immutableListM410of = ImmutableList.m411of((Object) reactionStickerModel);
                    }
                    C24750yX.A0C(immutableListM410of);
                    animatedReactionBar.A0F(c34660GdE.A00(immutableListM410of, AbstractC33190FlR.A00(collectionAWR)));
                }
                View view2 = montageSeenByListItemView.A00;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
            }
        }
    }

    @Override // p000X.C4K7
    public C44C Byn(ViewGroup viewGroup, int i) {
        C24750yX.A0G(viewGroup, 0);
        LayoutInflater layoutInflaterA06 = ECH.A06(viewGroup);
        if (i == 0) {
            List list = C44C.A0J;
            return new EPF(AbstractC22353AkE.A0F(layoutInflaterA06, viewGroup, C01932._name_removed__res_0x7f1e04ab, false), this, this.A07);
        }
        if (i == 1) {
            List list2 = C44C.A0J;
            View viewInflate = LayoutInflater.from(this.A01).inflate(C01932._name_removed__res_0x7f1e04ac, viewGroup, false);
            C24750yX.A0K(viewInflate, "null cannot be cast to non-null type com.facebook.messaging.montage.viewer.seensheet.MontageSeenByListItemView");
            return new EPB((MontageSeenByListItemView) viewInflate, this, this.A07);
        }
        if (i == 2) {
            List list3 = C44C.A0J;
            return new EPE(AbstractC22353AkE.A0F(layoutInflaterA06, viewGroup, C01932._name_removed__res_0x7f1e04f6, false), this, this.A07);
        }
        if (i != 3) {
            throw C18O.A0V("Unknown view type: ", i);
        }
        List list4 = C44C.A0J;
        return new EPD(AbstractC22353AkE.A0F(layoutInflaterA06, viewGroup, C01932._name_removed__res_0x7f1e04ad, false), this);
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
