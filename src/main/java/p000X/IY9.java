package p000X;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.common.util.StringLocaleUtil;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.messaging.business.commerce.model.retail.Receipt;
import com.facebook.messaging.business.common.activity.BusinessActivity;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import com.facebook.resources.p103ui.FbButton;
import com.facebook.widget.text.BetterTextView;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IY9 extends AbstractC37746Hwm implements CallerContextable {
    public static final CallerContext A0Z = CallerContext.A06(IY9.class);
    public static final String __redex_internal_original_name = "ReceiptDetailsFragment";
    public int A00;
    public View A01;
    public LinearLayout A02;
    public LinearLayout A03;
    public FbUserSession A04;
    public C0Js A05;
    public FbDraweeView A06;
    public C58462jc A07;
    public Receipt A08;
    public C40898JXb A09;
    public C41674JlY A0A;
    public J39 A0B;
    public JVB A0C;
    public C5LB A0D;
    public C43961wV A0E;
    public BetterTextView A0F;
    public BetterTextView A0G;
    public BetterTextView A0H;
    public BetterTextView A0I;
    public BetterTextView A0J;
    public BetterTextView A0K;
    public BetterTextView A0L;
    public BetterTextView A0M;
    public BetterTextView A0N;
    public BetterTextView A0O;
    public BetterTextView A0P;
    public ImmutableList A0Q;
    public String A0R;
    public boolean A0S;
    public View A0T;
    public FrameLayout A0U;
    public ProgressBar A0V;
    public FbButton A0W;
    public BetterTextView A0X;
    public final C1D3 A0Y = AbstractC36440HSv.A0J();

    public static Intent A02(Context context, String str) {
        Preconditions.checkNotNull(context);
        Preconditions.checkArgument(!TextUtils.isEmpty(str));
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("receipt_id", str);
        Intent intentA0E = C18N.A0E(context, BusinessActivity.class);
        Preconditions.checkNotNull(context);
        intentA0E.putExtra("fragment_name", __redex_internal_original_name);
        intentA0E.putExtra("fragment_params", (Parcelable) bundleA0G);
        return intentA0E;
    }

    public static void A03(C38015I4i c38015I4i, IY9 iy9) {
        C58462jc c58462jcA0K;
        if (c38015I4i == null || (c58462jcA0K = C18N.A0K(c38015I4i, -1625150076, -1363569435)) == null) {
            return;
        }
        iy9.A07 = (C58462jc) c58462jcA0K.A0S(C58462jc.class, -1121199273);
        ImmutableList immutableListA1H = c58462jcA0K.A1H();
        if (immutableListA1H.isEmpty()) {
            return;
        }
        iy9.A0Q = immutableListA1H;
        iy9.A00 -= immutableListA1H.size();
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x00fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A04(IY9 iy9) {
        iy9.A0S = true;
        ImmutableList immutableList = iy9.A0Q;
        if (immutableList != null) {
            C4GG it = immutableList.iterator();
            while (it.hasNext()) {
                Object obj = (L0U) it.next();
                View viewInflate = View.inflate(iy9.getContext(), C01932._name_removed__res_0x7f1e056f, null);
                FbDraweeView fbDraweeView = (FbDraweeView) viewInflate.requireViewById(R.id._name_removed__res_0x7f0b04c7);
                TextView textViewA0B = AbstractC165607oQ.A0B(viewInflate, R.id._name_removed__res_0x7f0b04ca);
                TextView textViewA0B2 = AbstractC165607oQ.A0B(viewInflate, R.id._name_removed__res_0x7f0b04c8);
                TextView textViewA0B3 = AbstractC165607oQ.A0B(viewInflate, R.id._name_removed__res_0x7f0b04c9);
                TextView textViewA0B4 = AbstractC165607oQ.A0B(viewInflate, R.id._name_removed__res_0x7f0b04cc);
                TextView textViewA0B5 = AbstractC165607oQ.A0B(viewInflate, R.id._name_removed__res_0x7f0b04cb);
                HT4 ht4 = (HT4) obj;
                String strA0t = ht4.A0t(-877823861);
                if (TextUtils.isEmpty(strA0t)) {
                    fbDraweeView.setVisibility(8);
                } else {
                    Uri uriA04 = null;
                    try {
                        uriA04 = C0C4.A04(strA0t);
                    } catch (SecurityException | UnsupportedOperationException unused) {
                    }
                    fbDraweeView.A08(uriA04, A0Z);
                    fbDraweeView.setVisibility(0);
                }
                String strA0l = ht4.A0l();
                textViewA0B.setVisibility(TextUtils.isEmpty(strA0l) ? 8 : 0);
                textViewA0B.setText(strA0l);
                String strA0t2 = ht4.A0t(-1110335448);
                textViewA0B2.setVisibility(TextUtils.isEmpty(strA0t2) ? 8 : 0);
                textViewA0B2.setText(strA0t2);
                String strA0t3 = ht4.A0t(1582230244);
                textViewA0B3.setVisibility(TextUtils.isEmpty(strA0t3) ? 8 : 0);
                textViewA0B3.setText(strA0t3);
                Enum enumA0h = ht4.A0h(EnumC39972Ixt.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -891183257);
                if (enumA0h == null || !enumA0h.equals(EnumC39972Ixt.CANCELED)) {
                    String strA0t4 = ht4.A0t(179637073);
                    textViewA0B5.setVisibility(TextUtils.isEmpty(strA0t4) ? 8 : 0);
                    textViewA0B4.setVisibility(8);
                    textViewA0B5.setText(strA0t4);
                    iy9.A0S = false;
                } else {
                    String strA0t5 = ht4.A0t(179637073);
                    if (!TextUtils.isEmpty(strA0t5)) {
                        textViewA0B4.setVisibility(0);
                        AbstractC36436HSr.A14(AbstractC93744aC.A05(iy9), textViewA0B4, 2132020271);
                        textViewA0B5.setVisibility(0);
                        textViewA0B5.setText(StringLocaleUtil.A00(AbstractC93744aC.A05(iy9).getString(2132020270), strA0t5));
                    }
                }
                iy9.A02.addView(viewInflate);
            }
            C58462jc c58462jc = iy9.A07;
            if (c58462jc == null || !AbstractC22353AkE.A1Y(c58462jc)) {
                iy9.A0W.setVisibility(8);
                iy9.A0V.setVisibility(8);
            } else {
                AbstractC36438HSt.A13(iy9.getContext(), iy9.A0W, Integer.valueOf(iy9.A00), 2132020272);
                iy9.A0W.setVisibility(0);
            }
        }
    }

    public static void A05(IY9 iy9, Integer num) {
        int iIntValue = num.intValue();
        FbButton fbButton = iy9.A0W;
        if (iIntValue != 0) {
            fbButton.setVisibility(4);
            iy9.A0V.setVisibility(0);
        } else {
            fbButton.setVisibility(0);
            iy9.A0V.setVisibility(4);
        }
    }

    public static void A06(IY9 iy9, Integer num) {
        int iIntValue = num.intValue();
        int i = 0;
        if (iIntValue != 0) {
            FrameLayout frameLayout = iy9.A0U;
            if (iIntValue != 1) {
                frameLayout.setVisibility(8);
                iy9.A0X.setVisibility(0);
                iy9.A0T.setVisibility(8);
                return;
            } else {
                frameLayout.setVisibility(0);
                i = 4;
                iy9.A0X.setVisibility(4);
            }
        } else {
            iy9.A0U.setVisibility(8);
            iy9.A0X.setVisibility(8);
        }
        iy9.A0T.setVisibility(i);
    }

    public static void A07(IY9 iy9, String str, String str2, boolean z) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        View viewA0C = ECF.A0C(LayoutInflater.from(iy9.getContext()), iy9.A03, C01932._name_removed__res_0x7f1e0562);
        TextView textViewA0B = AbstractC165607oQ.A0B(viewA0C, R.id._name_removed__res_0x7f0b04cd);
        TextView textViewA0D = ECF.A0D(viewA0C, R.id._name_removed__res_0x7f0b04dd);
        if (textViewA0B != null && textViewA0D != null) {
            textViewA0B.setText(str);
            textViewA0D.setText(str2);
            if (z) {
                textViewA0B.setTextAppearance(iy9.getContext(), C01942._name_removed__res_0x7f1f070c);
                textViewA0D.setTextAppearance(iy9.getContext(), C01942._name_removed__res_0x7f1f070c);
            }
        }
        iy9.A03.addView(viewA0C);
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A04 = ECJ.A09(this);
        this.A0A = (C41674JlY) AbstractC272018e.A05(115130);
        this.A0D = (C5LB) AbstractC272018e.A05(49277);
        this.A09 = (C40898JXb) AbstractC272018e.A05(115646);
        this.A05 = (C0Js) C272118f.A01(65750);
    }

    @Override // androidx.fragment.app.Fragment, p000X.C0LR
    public Context getContext() {
        Context context = super.getContext();
        Preconditions.checkNotNull(context);
        return context;
    }

    @Override // androidx.fragment.app.Fragment
    public boolean onContextItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != R.id._name_removed__res_0x7f0b05ca) {
            return false;
        }
        String str = this.A0I.getText() == null ? new String() : this.A0I.getText().toString();
        ClipboardManager clipboardManager = (ClipboardManager) requireActivity().getSystemService("clipboard");
        if (clipboardManager != null) {
            clipboardManager.setPrimaryClip(ClipData.newPlainText(getContext().getString(2132020281), str));
        }
        C18Q.A0L(getContext(), this.A0I, C01872._name_removed__res_0x7f180225);
        return true;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment, android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        super.onCreateContextMenu(contextMenu, view, contextMenuInfo);
        requireActivity().getMenuInflater().inflate(R.menu._name_removed__res_0x7f0f0007, contextMenu);
        C18Q.A0L(getContext(), this.A0I, C01872._name_removed__res_0x7f1800d4);
        MenuItem menuItemFindItem = contextMenu.findItem(R.id._name_removed__res_0x7f0b05cb);
        if (menuItemFindItem != null) {
            menuItemFindItem.setVisible(false);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1784721990);
        if (bundle != null && TextUtils.isEmpty(this.A0R)) {
            this.A0R = bundle.getString("receipt_id");
        }
        View viewA0C = ECF.A0C(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e0563);
        C0DX.A08(-2016051760, iA02);
        return viewA0C;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(1965783322);
        C5LB c5lb = this.A0D;
        Preconditions.checkNotNull(c5lb);
        c5lb.A02();
        super.onDestroyView();
        C0DX.A08(-363477788, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putString("receipt_id", this.A0R);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        Context context = getContext();
        J39 j39 = new J39();
        Preconditions.checkNotNull(context);
        j39.A00 = context;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0B = j39;
        this.A0T = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b04de);
        this.A01 = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b04c0);
        this.A06 = (FbDraweeView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b04d8);
        this.A02 = (LinearLayout) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b04c6);
        this.A0W = (FbButton) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b04ce);
        this.A0V = (ProgressBar) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b04d0);
        this.A0U = (FrameLayout) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b04bd);
        this.A0K = AbstractC37746Hwm.A01(this, R.id._name_removed__res_0x7f0b04d6);
        this.A0J = AbstractC37746Hwm.A01(this, R.id._name_removed__res_0x7f0b04d5);
        this.A0N = AbstractC37746Hwm.A01(this, R.id._name_removed__res_0x7f0b04da);
        this.A0O = AbstractC37746Hwm.A01(this, R.id._name_removed__res_0x7f0b04c2);
        this.A0F = AbstractC37746Hwm.A01(this, R.id._name_removed__res_0x7f0b04c3);
        this.A0G = AbstractC37746Hwm.A01(this, R.id._name_removed__res_0x7f0b04c4);
        this.A0H = AbstractC37746Hwm.A01(this, R.id._name_removed__res_0x7f0b04c5);
        this.A0L = AbstractC37746Hwm.A01(this, R.id._name_removed__res_0x7f0b04d7);
        this.A0M = AbstractC37746Hwm.A01(this, R.id._name_removed__res_0x7f0b04d9);
        this.A0P = AbstractC37746Hwm.A01(this, R.id._name_removed__res_0x7f0b04dc);
        this.A03 = (LinearLayout) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b04db);
        this.A0I = AbstractC37746Hwm.A01(this, R.id._name_removed__res_0x7f0b04d3);
        this.A0X = AbstractC37746Hwm.A01(this, R.id._name_removed__res_0x7f0b033b);
        this.A0E = AbstractC93754aD.A0e(this.mView, R.id._name_removed__res_0x7f0b04d2);
        K09.A01(this.A0W, this, 35);
        this.A0I.setOnCreateContextMenuListener(this);
        String str = this.A0R;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C0Js c0Js = this.A05;
        Preconditions.checkNotNull(c0Js);
        long jNow = c0Js.now();
        A06(this, C0RG.A01);
        C5LB c5lb = this.A0D;
        Preconditions.checkNotNull(c5lb);
        c5lb.A08(new C188778v3(new KJH(this, 0, jNow), 0), EnumC39724Itt.ORDER_DETAILS, new CallableC43210Kas(str, this, 2));
    }
}
