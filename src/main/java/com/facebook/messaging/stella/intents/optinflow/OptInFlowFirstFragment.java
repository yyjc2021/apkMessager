package com.facebook.messaging.stella.intents.optinflow;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.navigation.fragment.NavHostFragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.util.StringLocaleUtil;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import com.facebook.user.model.User;
import p000X.AbstractC1286864n;
import p000X.AbstractC165607oQ;
import p000X.AbstractC272018e;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.AnonymousClass466;
import p000X.C0C4;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C0WA;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C53F;
import p000X.C53G;
import p000X.C53V;
import p000X.C62082rd;
import p000X.ECF;
import p000X.HTF;
import p000X.InterfaceC76673fl;
import p000X.ViewOnClickListenerC34509Gah;
import p000X.ViewOnClickListenerC54169QxZ;

/* loaded from: classes7.dex */
public final class OptInFlowFirstFragment extends C62082rd {
    public static final CallerContext A02 = CallerContext.A0B("OptInFlowFirstFragment");
    public FbUserSession A00;
    public String A01 = "";

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A00 = C18P.A0L(this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1813117736);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e0545, viewGroup, false);
        C0DX.A08(-1156837946, iA02);
        return viewInflate;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        NavHostFragment navHostFragment;
        CharSequence charSequenceA00;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        Context context = getContext();
        context.getClass();
        InterfaceC76673fl interfaceC76673fl = ((AnonymousClass466) AbstractC272018e.A07(context, 67062)).A00.A00.A00;
        String str = ((User) AbstractC272018e.A09(interfaceC76673fl, 66265)).A0a.displayName;
        if (str == null) {
            throw AnonymousClass001.A0O();
        }
        this.A01 = str;
        FragmentActivity activity = getActivity();
        Intent intent = activity != null ? activity.getIntent() : null;
        int intExtra = intent != null ? intent.getIntExtra("content_variant", 0) : 0;
        Context context2 = getContext();
        if (context2 != null) {
            TextView textViewA0D = ECF.A0D(view, R.id._name_removed__res_0x7f0b0ff1);
            if (textViewA0D != null) {
                textViewA0D.setText(StringLocaleUtil.A00(C18N.A0t(context2, 2132029612), "Messenger", this.A01));
            }
            TextView textViewA0D2 = ECF.A0D(view, R.id._name_removed__res_0x7f0b0fed);
            if (textViewA0D2 != null) {
                if (intExtra == 0) {
                    charSequenceA00 = C0WA.A00(AbstractC93744aC.A05(this), new String[]{"Messenger", this.A01}, 2132029588);
                } else {
                    if (this.A00 == null) {
                        C18N.A1A();
                        throw C0RU.createAndThrow();
                    }
                    String strA0k = C18O.A0k(C1CO.A03(), 72904346840334697L);
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append((Object) C0WA.A00(AbstractC93744aC.A05(this), new String[]{"Messenger", strA0k}, 2132029589));
                    sbA0k.append("\n\n");
                    charSequenceA00 = AnonymousClass001.A0b(C0WA.A00(AbstractC93744aC.A05(this), new String[]{"Messenger", strA0k}, 2132029590), sbA0k);
                }
                textViewA0D2.setText(charSequenceA00);
            }
        }
        Fragment fragmentA0X = requireActivity().BH4().A0X(R.id._name_removed__res_0x7f0b0f4a);
        if ((fragmentA0X instanceof NavHostFragment) && (navHostFragment = (NavHostFragment) fragmentA0X) != null) {
            Object value = navHostFragment.A03.getValue();
            View viewFindViewById = view.findViewById(R.id._name_removed__res_0x7f0b0559);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(new ViewOnClickListenerC54169QxZ(value, 10));
            }
            View viewFindViewById2 = view.findViewById(R.id._name_removed__res_0x7f0b03de);
            if (viewFindViewById2 != null && activity != null) {
                ViewOnClickListenerC34509Gah.A02(viewFindViewById2, activity, 8);
            }
        }
        C53G c53gA0E = AbstractC165607oQ.A0E();
        c53gA0E.A04(C01903.messenger_icon);
        ((HTF) c53gA0E).A05 = C53V.A05;
        C53F c53f = new C53F(c53gA0E);
        View viewFindViewById3 = view.findViewById(R.id._name_removed__res_0x7f0b1806);
        if (viewFindViewById3 != null) {
            String strA06 = ((User) AbstractC272018e.A09(interfaceC76673fl, 66265)).A1W;
            if (strA06 == null && (strA06 = ((User) AbstractC272018e.A09(interfaceC76673fl, 66265)).A06()) == null) {
                strA06 = "";
            }
            Uri uriA04 = null;
            try {
                uriA04 = C0C4.A04(strA06);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
            AbstractC1286864n.A01(uriA04, viewFindViewById3, c53f, A02);
        }
    }
}
