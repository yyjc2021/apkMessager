package com.facebook.messaging.internalprefs.fxpf;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbLinearLayout;
import com.facebook.resources.p103ui.FbTextView;
import fxcache.model.FxCalAccountInternalOnlyDONOTUSE;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36437HSs;
import p000X.AbstractC36440HSv;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C0M4;
import p000X.C18M;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C4KO;
import p000X.K09;

/* loaded from: classes8.dex */
public final class FXPFLinkageCacheDebugFragment extends FbFragmentActivity {
    public final FXPFLinkageCacheDebugFragment A03 = this;
    public final CallerContext A01 = CallerContext.A0B("FXPFLinkageCacheDebugFragment");
    public final C273418w A02 = C273518x.A00(67719);
    public final LinearLayout.LayoutParams A04 = new LinearLayout.LayoutParams(-1, -2);
    public final LinearLayout.LayoutParams A00 = new LinearLayout.LayoutParams(-2, -2);

    private final FbLinearLayout A1A(String str, String str2) {
        FXPFLinkageCacheDebugFragment fXPFLinkageCacheDebugFragment = this.A03;
        C24750yX.A0K(fXPFLinkageCacheDebugFragment, "null cannot be cast to non-null type android.content.Context");
        FbLinearLayout fbLinearLayout = new FbLinearLayout(fXPFLinkageCacheDebugFragment);
        fbLinearLayout.setOrientation(0);
        fbLinearLayout.setLayoutParams(this.A04);
        LinearLayout.LayoutParams layoutParams = this.A00;
        fbLinearLayout.addView(AbstractC36440HSv.A0R(fXPFLinkageCacheDebugFragment, layoutParams, str));
        fbLinearLayout.addView(AbstractC36440HSv.A0R(fXPFLinkageCacheDebugFragment, layoutParams, str2));
        return fbLinearLayout;
    }

    private final FbLinearLayout A1B(String str, List list) {
        FXPFLinkageCacheDebugFragment fXPFLinkageCacheDebugFragment = this.A03;
        C24750yX.A0K(fXPFLinkageCacheDebugFragment, "null cannot be cast to non-null type android.content.Context");
        FbLinearLayout fbLinearLayout = new FbLinearLayout(fXPFLinkageCacheDebugFragment);
        fbLinearLayout.setOrientation(1);
        FbTextView fbTextViewA0R = AbstractC36440HSv.A0R(fXPFLinkageCacheDebugFragment, this.A00, str);
        fbTextViewA0R.setTypeface(null, 1);
        fbLinearLayout.addView(fbTextViewA0R);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            FxCalAccountInternalOnlyDONOTUSE fxCalAccountInternalOnlyDONOTUSE = (FxCalAccountInternalOnlyDONOTUSE) it.next();
            fbLinearLayout.addView(A1A("Account Id: ", fxCalAccountInternalOnlyDONOTUSE.A00));
            String str2 = fxCalAccountInternalOnlyDONOTUSE.A06;
            String str3 = "NULL";
            if (str2 == null) {
                str2 = "NULL";
            }
            fbLinearLayout.addView(A1A("Username: ", str2));
            String str4 = fxCalAccountInternalOnlyDONOTUSE.A04;
            if (str4 != null) {
                str3 = str4;
            }
            fbLinearLayout.addView(A1A("ObId: ", str3));
            C24750yX.A0K(fXPFLinkageCacheDebugFragment, "null cannot be cast to non-null type android.content.Context");
            View view = new View(fXPFLinkageCacheDebugFragment);
            AbstractC36437HSs.A1J(view, -1, 4);
            view.setBackgroundResource(C01872._name_removed__res_0x7f180188);
            fbLinearLayout.addView(view);
        }
        return fbLinearLayout;
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        setContentView(C01932._name_removed__res_0x7f1e0676);
        Toolbar toolbar = (Toolbar) A2e(R.id._name_removed__res_0x7f0b1731);
        toolbar.A0S(getTitle().toString());
        toolbar.A0P(K09.A00(this, 58));
        this.A04.setMargins(32, 8, 4, 8);
        LinearLayout.LayoutParams layoutParams = this.A00;
        layoutParams.setMargins(16, 0, 4, 0);
        ViewGroup viewGroup = (ViewGroup) A2e(R.id._name_removed__res_0x7f0b0581);
        viewGroup.removeAllViews();
        C0M4 c0m4 = this.A02.A00;
        List listA0I = ((C4KO) c0m4.get()).A0I(this.A01, C18M.A00(506));
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (Object obj : listA0I) {
            if (C24750yX.areEqual(((FxCalAccountInternalOnlyDONOTUSE) obj).A01, "FACEBOOK")) {
                arrayListA0t.add(obj);
            }
        }
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        for (Object obj2 : listA0I) {
            if (C24750yX.areEqual(((FxCalAccountInternalOnlyDONOTUSE) obj2).A01, "INSTAGRAM")) {
                arrayListA0t2.add(obj2);
            }
        }
        String strA0v = AbstractC93744aC.A0v("Data of %d FB accounts and %d IG accounts", Arrays.copyOf(AnonymousClass001.A1a(AbstractC36437HSs.A0y(arrayListA0t), arrayListA0t2.size()), 2));
        TextView textViewA0m = AbstractC36435HSq.A0m(this, R.id._name_removed__res_0x7f0b09bc);
        textViewA0m.setText(strA0v);
        textViewA0m.setLayoutParams(layoutParams);
        viewGroup.addView(A1B("FB Accounts", arrayListA0t));
        viewGroup.addView(A1B("IG Accounts", arrayListA0t2));
        TextView textViewA0m2 = AbstractC36435HSq.A0m(this, R.id._name_removed__res_0x7f0b0c4f);
        String str = DateFormat.getDateTimeInstance().format(new Date(((C4KO) c0m4.get()).A0F().A00));
        C24750yX.A0C(str);
        textViewA0m2.setText(str);
        textViewA0m2.setLayoutParams(layoutParams);
    }
}
