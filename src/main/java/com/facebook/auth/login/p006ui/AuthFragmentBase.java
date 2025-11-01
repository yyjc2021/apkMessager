package com.facebook.auth.login.p006ui;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.facebook.base.fragment.AbstractNavigableFragment;
import p000X.AbstractC10760Rg;
import p000X.AbstractC22359AkK;
import p000X.AbstractC36439HSu;
import p000X.AbstractC93724aA;
import p000X.AnonymousClass001;
import p000X.C0M4;
import p000X.C0RU;
import p000X.C18N;
import p000X.ORK;

/* loaded from: classes9.dex */
public abstract class AuthFragmentBase extends AbstractNavigableFragment implements ORK {
    public Class A00;
    public final C0M4 A01 = AbstractC36439HSu.A0Q();

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        if (bundle != null) {
            try {
                this.A00 = Class.forName(bundle.getString("viewClassName"));
            } catch (Exception unused) {
                this.A00 = null;
            }
        }
    }

    public View A1a(Class cls) {
        try {
            Class cls2 = this.A00;
            if (cls2 == null) {
                A1b();
                throw C0RU.createAndThrow();
            }
            View view = (View) cls2.getConstructor(Context.class, cls).newInstance(getContext(), this);
            AbstractC22359AkK.A19(view);
            return view;
        } catch (Exception e) {
            String strA00 = AbstractC93724aA.A00(873);
            Class cls3 = this.A00;
            throw C18N.A0r(AbstractC10760Rg.A0Z(strA00, cls3 != null ? cls3.getName() : "<unknown class>"), e);
        }
    }

    public void A1b() {
        requireParentFragment();
        throw AnonymousClass001.A0R("getConfiguration");
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        requireParentFragment();
        throw AnonymousClass001.A0R("isFirstAuthFragment");
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        Class cls = this.A00;
        if (cls != null) {
            bundle.putString("viewClassName", cls.getCanonicalName());
        }
    }
}
