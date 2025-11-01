package p000X;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.fbui.widget.glyph.GlyphView;
import com.facebook.messaging.montage.model.MontageBucket;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.messaging.montage.model.MontageUser;
import com.facebook.messaging.montage.widget.tile.MontageTileView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbFrameLayout;
import com.facebook.user.model.UserKey;
import com.facebook.widget.text.BetterTextView;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class EOO extends BaseAdapter {
    public int A00;
    public int A01;
    public Context A02;
    public FbUserSession A03;
    public MontageBucket A04;
    public C34013G0d A05;
    public boolean A06;

    @Override // android.widget.Adapter
    public int getCount() {
        MontageBucket montageBucket = this.A04;
        if (montageBucket == null) {
            return 0;
        }
        ImmutableList immutableList = montageBucket.A03;
        if (immutableList != null) {
            int size = immutableList.size();
            if (Integer.valueOf(size) != null && this.A06) {
                return size + 1;
            }
        }
        ImmutableList immutableList2 = montageBucket.A03;
        if (immutableList2 != null) {
            return immutableList2.size();
        }
        return 0;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        ImmutableList immutableList;
        int iA00;
        MontageBucket montageBucket = this.A04;
        if (montageBucket != null) {
            immutableList = montageBucket.A03;
            iA00 = montageBucket.A00();
        } else {
            immutableList = null;
            iA00 = 0;
        }
        if (i >= iA00 || immutableList == null) {
            return null;
        }
        return immutableList.get(i);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        ImmutableList immutableList;
        int iA00;
        MontageBucket montageBucket = this.A04;
        if (montageBucket != null) {
            immutableList = montageBucket.A03;
            iA00 = montageBucket.A00();
        } else {
            immutableList = null;
            iA00 = 0;
        }
        if (i >= iA00 || immutableList == null || ECF.A0s(immutableList, i).A0G == null) {
            return 0L;
        }
        return ECF.A0s(immutableList, i).A0G.hashCode();
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i) {
        MontageBucket montageBucket = this.A04;
        return i < (montageBucket == null ? 0 : montageBucket.A00()) ? 0 : 1;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        String str;
        C24750yX.A0G(viewGroup, 2);
        if (getItemViewType(i) != 0) {
            if (view != null) {
                return view;
            }
            View viewA0C = ECF.A0C(ECH.A06(viewGroup), viewGroup, C01932._name_removed__res_0x7f1e04b1);
            C45761zk c45761zkA0O = AbstractC93754aD.A0O();
            C273418w c273418wA01 = C273318u.A01(this.A02, 66203);
            FbUserSession fbUserSession = this.A03;
            C24750yX.A0K(viewA0C, "null cannot be cast to non-null type com.facebook.resources.ui.FbFrameLayout");
            FbFrameLayout fbFrameLayout = (FbFrameLayout) viewA0C;
            MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(c273418wA01);
            C34013G0d c34013G0d = this.A05;
            C24750yX.A0G(fbUserSession, 1);
            AbstractC93764aE.A0k(2, fbFrameLayout, c45761zkA0O, migColorSchemeA0o);
            C24750yX.A0G(c34013G0d, 6);
            C32782Fbe c32782Fbe = new C32782Fbe();
            c32782Fbe.A01 = fbUserSession;
            c32782Fbe.A04 = fbFrameLayout;
            c32782Fbe.A03 = fbFrameLayout;
            View viewFindViewById = fbFrameLayout.findViewById(R.id._name_removed__res_0x7f0b11cb);
            C24750yX.A0C(viewFindViewById);
            GlyphView glyphView = (GlyphView) viewFindViewById;
            c32782Fbe.A02 = glyphView;
            View viewFindViewById2 = fbFrameLayout.findViewById(R.id._name_removed__res_0x7f0b1195);
            C24750yX.A0C(viewFindViewById2);
            c32782Fbe.A00 = viewFindViewById2;
            View viewFindViewById3 = fbFrameLayout.findViewById(R.id._name_removed__res_0x7f0b00b5);
            C24750yX.A0C(viewFindViewById3);
            BetterTextView betterTextView = (BetterTextView) viewFindViewById3;
            c32782Fbe.A05 = betterTextView;
            glyphView.setImageDrawable(AbstractC22356AkH.A09(EnumC34131dQ.A7I, c45761zkA0O, migColorSchemeA0o));
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(1);
            gradientDrawable.setColor(migColorSchemeA0o.AbE());
            glyphView.setBackground(gradientDrawable);
            AbstractC22355AkG.A16(betterTextView, migColorSchemeA0o);
            glyphView.A00(migColorSchemeA0o.B7P());
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setColor(migColorSchemeA0o.BCJ());
            gradientDrawable2.setCornerRadius(fbFrameLayout.getContext().getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19000d));
            viewFindViewById2.setBackground(gradientDrawable2);
            ViewOnClickListenerC34510Gai viewOnClickListenerC34510GaiA00 = ViewOnClickListenerC34510Gai.A00(c34013G0d, 89);
            c32782Fbe.A02.setOnClickListener(viewOnClickListenerC34510GaiA00);
            c32782Fbe.A00.setOnClickListener(viewOnClickListenerC34510GaiA00);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            FbFrameLayout fbFrameLayout2 = c32782Fbe.A03;
            fbFrameLayout2.getLayoutParams().width = this.A01;
            fbFrameLayout2.getLayoutParams().height = this.A00;
            fbFrameLayout.setTag(c32782Fbe);
            return viewA0C;
        }
        if (view == null) {
            view = ECH.A06(viewGroup).inflate(C01932._name_removed__res_0x7f1e04b8, viewGroup, false);
            C24750yX.A0K(view, "null cannot be cast to non-null type com.facebook.resources.ui.FbFrameLayout");
            FbFrameLayout fbFrameLayout3 = (FbFrameLayout) view;
            C34013G0d c34013G0d2 = this.A05;
            C18P.A1J(fbFrameLayout3, c34013G0d2);
            C32783Fbf c32783Fbf = new C32783Fbf();
            c32783Fbf.A04 = fbFrameLayout3;
            c32783Fbf.A00 = i;
            c32783Fbf.A01 = c34013G0d2;
            c32783Fbf.A03 = fbFrameLayout3;
            c32783Fbf.A05 = (BetterTextView) AbstractC165617oR.A0B(fbFrameLayout3, R.id._name_removed__res_0x7f0b1876);
            MontageTileView montageTileView = (MontageTileView) AbstractC165617oR.A0B(fbFrameLayout3, R.id._name_removed__res_0x7f0b16f5);
            c32783Fbf.A02 = montageTileView;
            float dimensionPixelSize = c32783Fbf.A03.getContext().getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19000d);
            C127185yz c127185yz = new C127185yz();
            c127185yz.A00(dimensionPixelSize);
            C64S.A05(AbstractC1282962h.A00(c127185yz), AbstractC1282962h.A01(c127185yz, true), montageTileView.A00);
            ViewOnClickListenerC34510Gai.A01(montageTileView, c32783Fbf, 92);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            FbFrameLayout fbFrameLayout4 = c32783Fbf.A03;
            fbFrameLayout4.getLayoutParams().width = this.A01;
            fbFrameLayout4.getLayoutParams().height = this.A00;
            fbFrameLayout3.setTag(c32783Fbf);
        }
        C32783Fbf c32783Fbf2 = (C32783Fbf) view.getTag();
        MontageBucket montageBucket = this.A04;
        ImmutableList immutableList = montageBucket != null ? montageBucket.A03 : null;
        if (c32783Fbf2 == null || immutableList == null) {
            return view;
        }
        if (i >= (montageBucket == null ? 0 : montageBucket.A00())) {
            return view;
        }
        MontageCard montageCardA0s = ECF.A0s(immutableList, i);
        MontageTileView montageTileView2 = c32783Fbf2.A02;
        FbUserSession fbUserSession2 = this.A03;
        C24750yX.A0F(montageCardA0s);
        montageTileView2.A0U(fbUserSession2, montageCardA0s, false, true);
        BetterTextView betterTextView2 = c32783Fbf2.A05;
        ImmutableList immutableList2 = montageCardA0s.A0D;
        C24750yX.A0C(immutableList2);
        String str2 = ((FbUserSessionImpl) this.A03).A00;
        int size = immutableList2.size();
        Iterator<E> it = immutableList2.iterator();
        while (it.hasNext()) {
            UserKey userKey = ((MontageUser) it.next()).A01;
            if (userKey != null && (str = userKey.f3830id) != null && str2.equals(str)) {
                size--;
            }
        }
        betterTextView2.setText(StringFormatUtil.formatStrLocaleSafe("%d", Integer.valueOf(size)));
        return view;
    }
}
