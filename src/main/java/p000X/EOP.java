package p000X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.montage.forked.viewer.model.ViewerInfo;
import com.facebook.messaging.montage.forked.viewer.overlays.slider.model.FbSliderVoteModel;
import com.facebook.messaging.montage.forked.viewer.overlays.slider.model.FbSliderVotesModel;
import com.facebook.messaging.montage.model.MontageBucket;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.messaging.montage.model.MontageUser;
import com.facebook.messaging.montage.model.cards.MontageFeedbackOverlay;
import com.facebook.messaging.montage.model.cards.MontageFeedbackPoll;
import com.facebook.messaging.montage.model.cards.MontageFeedbackPollOption;
import com.facebook.messaging.montage.model.cards.MontageSliderSticker;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.text.BetterTextView;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.ImmutableSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class EOP extends BaseAdapter {
    public Context A00;
    public FbUserSession A01;
    public C0M4 A02;
    public C273418w A03;
    public MontageBucket A04;
    public GCB A05;
    public List A06;
    public boolean A07;

    @Override // android.widget.Adapter
    public int getCount() {
        ImmutableList immutableList;
        ImmutableList immutableList2;
        MontageBucket montageBucket = this.A04;
        if (montageBucket != null && (immutableList2 = montageBucket.A03) != null) {
            int size = immutableList2.size();
            if (Integer.valueOf(size) != null && this.A07) {
                return size + 1;
            }
        }
        MontageBucket montageBucket2 = this.A04;
        if (montageBucket2 == null || (immutableList = montageBucket2.A03) == null) {
            return 0;
        }
        return immutableList.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        MontageBucket montageBucket;
        ImmutableList immutableList;
        if (getItemViewType(i) != 0 || (montageBucket = this.A04) == null || (immutableList = montageBucket.A03) == null) {
            return null;
        }
        return immutableList.get(i);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        MontageBucket montageBucket;
        ImmutableList immutableList;
        MontageCard montageCardA0s;
        String str;
        ImmutableList immutableList2;
        MontageBucket montageBucket2 = this.A04;
        int size = 0;
        if ((montageBucket2 != null ? montageBucket2.A03 : null) != null && montageBucket2 != null && (immutableList2 = montageBucket2.A03) != null) {
            size = immutableList2.size();
        }
        if (i >= size || (montageBucket = this.A04) == null || (immutableList = montageBucket.A03) == null || (montageCardA0s = ECF.A0s(immutableList, i)) == null || (str = montageCardA0s.A0G) == null) {
            return -1L;
        }
        return str.hashCode();
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i) {
        ImmutableList immutableList;
        MontageBucket montageBucket = this.A04;
        int size = 0;
        if ((montageBucket != null ? montageBucket.A03 : null) != null && montageBucket != null && (immutableList = montageBucket.A03) != null) {
            size = immutableList.size();
        }
        return i < size ? 0 : 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x02f0  */
    @Override // android.widget.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View getView(int i, View view, ViewGroup viewGroup) {
        MontageBucket montageBucket;
        ImmutableList immutableList;
        FbSliderVotesModel fbSliderVotesModel;
        View viewInflate = view;
        C24750yX.A0G(viewGroup, 2);
        if (getItemViewType(i) == 0) {
            FbUserSession fbUserSession = this.A01;
            if (view == null) {
                Context context = viewGroup.getContext();
                viewInflate = LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e04b4, viewGroup, false);
                C24750yX.A0K(viewInflate, "null cannot be cast to non-null type com.facebook.ui.compat.fbrelativelayout.FbRelativeLayout");
                C24750yX.A0C(context);
                C33188FlP c33188FlP = (C33188FlP) C273418w.A0D(this.A03);
                GCB gcb = this.A05;
                AbstractC93764aE.A0k(1, viewInflate, c33188FlP, gcb);
                G4R g4r = new G4R();
                g4r.A00 = context;
                RecyclerView recyclerView = (RecyclerView) AbstractC07540Bh.A02(viewInflate, R.id._name_removed__res_0x7f0b1865);
                g4r.A01 = recyclerView;
                g4r.A03 = c33188FlP;
                LinearLayoutManager linearLayoutManager = new LinearLayoutManager(recyclerView.getContext(), 1, false);
                linearLayoutManager.A0j();
                recyclerView.A1G(linearLayoutManager);
                g4r.A00 = g4r.A00;
                g4r.A04 = gcb;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                viewInflate.setTag(g4r);
            }
            G4R g4r2 = (G4R) viewInflate.getTag();
            List list = this.A06;
            if (list != null && (montageBucket = this.A04) != null && (immutableList = montageBucket.A03) != null && g4r2 != null) {
                Collection collection = (Collection) list.get(i);
                C4G6 c4g6A04 = ECF.A0s(immutableList, i).A04();
                ImmutableList immutableListA03 = ECF.A0s(immutableList, i).A03();
                C24750yX.A0G(fbUserSession, 0);
                C131236Fl c131236Fl = new C131236Fl();
                c131236Fl.A01(c4g6A04);
                Comparator comparator = G4R.A05;
                Preconditions.checkNotNull(comparator);
                c131236Fl.A00 = comparator;
                Context context2 = g4r2.A00;
                if (collection == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                ImmutableMultimap immutableMultimapA00 = c131236Fl.A00();
                if (immutableListA03 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                GCB gcb2 = g4r2.A04;
                C18O.A1M(context2, 2, immutableMultimapA00);
                C24750yX.A0G(gcb2, 6);
                C30466EOq c30466EOq = new C30466EOq();
                c30466EOq.A02 = fbUserSession;
                c30466EOq.A01 = context2;
                c30466EOq.A05 = C273518x.A00(65608);
                c30466EOq.A03 = AbstractC22354AkF.A0U(context2);
                c30466EOq.A04 = C273318u.A01(context2, 100180);
                c30466EOq.A0A = AnonymousClass001.A0v(collection);
                c30466EOq.A09 = AnonymousClass001.A0t();
                c30466EOq.A0B = AnonymousClass001.A0t();
                Map mapEmptyMap = Collections.emptyMap();
                C24750yX.A0C(mapEmptyMap);
                c30466EOq.A0C = mapEmptyMap;
                c30466EOq.A0D = Collections.emptyMap();
                c30466EOq.A08 = immutableMultimapA00;
                c30466EOq.A07 = immutableListA03;
                c30466EOq.A06 = gcb2;
                List list2 = c30466EOq.A09;
                list2.clear();
                List<MontageUser> list3 = c30466EOq.A0A;
                if (list3.isEmpty()) {
                    GIV.A00(null, list2, 9);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    g4r2.A02 = c30466EOq;
                    RecyclerView recyclerView2 = g4r2.A01;
                    recyclerView2.A19(c30466EOq);
                    recyclerView2.setVisibility(0);
                } else {
                    ImmutableList immutableList2 = c30466EOq.A07;
                    if (immutableList2 != null) {
                        C4GG c4ggA0e = C18N.A0e(immutableList2);
                        while (c4ggA0e.hasNext()) {
                            MontageFeedbackOverlay montageFeedbackOverlay = (MontageFeedbackOverlay) c4ggA0e.next();
                            MontageFeedbackPoll montageFeedbackPoll = montageFeedbackOverlay.A05;
                            if (montageFeedbackPoll != null) {
                                ImmutableList immutableList3 = montageFeedbackPoll.A03;
                                ArrayList arrayListA0t = AnonymousClass001.A0t();
                                c30466EOq.A0B = arrayListA0t;
                                arrayListA0t.addAll(immutableList3);
                                HashMap mapA0w = AnonymousClass001.A0w();
                                for (MontageFeedbackPollOption montageFeedbackPollOption : c30466EOq.A0B) {
                                    ImmutableSet immutableSet = montageFeedbackPollOption.A03;
                                    if (immutableSet != null) {
                                        C4GG c4ggA0e2 = C18N.A0e(immutableSet);
                                        while (c4ggA0e2.hasNext()) {
                                            Object next = c4ggA0e2.next();
                                            String str = montageFeedbackPollOption.A04;
                                            if (str == null) {
                                                throw AnonymousClass001.A0P("Required value was null.");
                                            }
                                            mapA0w.put(next, str);
                                        }
                                    }
                                }
                                c30466EOq.A0C = mapA0w;
                            }
                            MontageSliderSticker montageSliderSticker = montageFeedbackOverlay.A0C;
                            if (montageSliderSticker != null && (fbSliderVotesModel = montageSliderSticker.A01) != null) {
                                ImmutableList immutableList4 = fbSliderVotesModel.A00;
                                if (!immutableList4.isEmpty()) {
                                    c30466EOq.A0D = AnonymousClass001.A0w();
                                    C4GG c4ggA0e3 = C18N.A0e(immutableList4);
                                    while (c4ggA0e3.hasNext()) {
                                        FbSliderVoteModel fbSliderVoteModel = (FbSliderVoteModel) c4ggA0e3.next();
                                        ViewerInfo viewerInfo = fbSliderVoteModel.A01;
                                        if (viewerInfo != null) {
                                            Map map = c30466EOq.A0D;
                                            C24750yX.A0B(map);
                                            C18N.A1N(viewerInfo.A00, map, (int) fbSliderVoteModel.A00);
                                        }
                                    }
                                }
                            }
                        }
                        if (!c30466EOq.A0C.isEmpty()) {
                            GIV.A00(null, list2, 3);
                            GIV.A00(null, list2, 5);
                            for (MontageUser montageUser : list3) {
                                Map map2 = c30466EOq.A0C;
                                String str2 = montageUser.A02;
                                if (map2.containsKey(str2) || c30466EOq.A0C.containsKey(montageUser.A01.f3830id)) {
                                    String strA0c = AnonymousClass001.A0c(str2, c30466EOq.A0C);
                                    GIV giv = new GIV();
                                    giv.A00 = 4;
                                    giv.A01 = montageUser;
                                    giv.A02 = strA0c;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    list2.add(giv);
                                }
                            }
                            GIV.A00(null, list2, 10);
                        }
                    }
                    String str3 = ((FbUserSessionImpl) c30466EOq.A02).A00;
                    int i2 = 0;
                    if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                        Iterator it = list3.iterator();
                        while (it.hasNext()) {
                            if (!str3.equals(((MontageUser) it.next()).A01.f3830id) && (i2 = i2 + 1) < 0) {
                                AbstractC16250gj.A1K();
                                throw C0RU.createAndThrow();
                            }
                        }
                    }
                    c30466EOq.A00 = i2;
                    if (i2 != 0) {
                        GIV.A00(null, list2, 0);
                        for (MontageUser montageUser2 : list3) {
                            if (!str3.equals(montageUser2.A01.f3830id)) {
                                GIV.A00(montageUser2, list2, 1);
                            }
                        }
                    }
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    g4r2.A02 = c30466EOq;
                    RecyclerView recyclerView22 = g4r2.A01;
                    recyclerView22.A19(c30466EOq);
                    recyclerView22.setVisibility(0);
                }
            }
        } else if (view == null) {
            View viewA0C = ECF.A0C(ECH.A06(viewGroup), viewGroup, C01932._name_removed__res_0x7f1e04b2);
            C24750yX.A0K(viewA0C, AbstractC22351AkC.A00(27));
            MigColorScheme migColorScheme = (MigColorScheme) ECG.A0s(this.A02);
            GCB gcb3 = this.A05;
            AbstractC22360AkL.A0x(1, 2, viewA0C, migColorScheme, gcb3);
            FXJ fxj = new FXJ();
            BetterTextView betterTextView = (BetterTextView) viewA0C.findViewById(R.id._name_removed__res_0x7f0b07c1);
            fxj.A02 = betterTextView;
            BetterTextView betterTextView2 = (BetterTextView) viewA0C.findViewById(R.id._name_removed__res_0x7f0b07bc);
            fxj.A01 = betterTextView2;
            BetterTextView betterTextView3 = (BetterTextView) viewA0C.findViewById(R.id._name_removed__res_0x7f0b0edc);
            fxj.A00 = betterTextView3;
            if (betterTextView == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            if (betterTextView2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            if (betterTextView3 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            AbstractC22355AkG.A16(betterTextView, migColorScheme);
            ECG.A1B(betterTextView2, migColorScheme);
            betterTextView3.setTextColor(migColorScheme.AwF());
            ViewOnClickListenerC34510Gai viewOnClickListenerC34510GaiA00 = ViewOnClickListenerC34510Gai.A00(gcb3, 88);
            BetterTextView betterTextView4 = fxj.A01;
            if (betterTextView4 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            BetterTextView betterTextView5 = fxj.A00;
            if (betterTextView5 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            betterTextView4.setOnClickListener(viewOnClickListenerC34510GaiA00);
            betterTextView5.setOnClickListener(viewOnClickListenerC34510GaiA00);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            viewA0C.setTag(fxj);
            return viewA0C;
        }
        return viewInflate;
    }
}
