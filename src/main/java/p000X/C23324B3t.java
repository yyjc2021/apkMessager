package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.io.Serializable;

/* renamed from: X.B3t */
/* loaded from: classes6.dex */
public final class C23324B3t extends C62082rd {
    public static final String __redex_internal_original_name = "MediaManagerGalleryFragment";
    public FbUserSession A00;
    public C27606CyT A01;
    public D9E A02;
    public MigColorScheme A03;
    public LithoView A04;
    public C462521q A05;
    public final C0K4 A06;
    public final C0K4 A07;

    public C23324B3t() {
        Integer num = C0RG.A0C;
        this.A07 = AnonymousClass016.A00(num, new C22386Akm(this, 5));
        this.A06 = AnonymousClass016.A00(num, new C22386Akm(this, 2));
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        String str;
        Context contextRequireContext = requireContext();
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        this.A00 = fbUserSessionA0L;
        if (fbUserSessionA0L == null) {
            str = "fbUserSession";
        } else {
            this.A02 = (D9E) C1C7.A05(fbUserSessionA0L, 82455);
            this.A03 = AbstractC93754aD.A0Y(contextRequireContext);
            this.A01 = (C27606CyT) C272118f.A01(82306);
            this.A05 = (C462521q) C272118f.A01(66081);
            Bundle bundle2 = this.mArguments;
            Serializable serializable = bundle2 != null ? bundle2.getSerializable("sort_order_key") : null;
            C24750yX.A0K(serializable, "null cannot be cast to non-null type com.facebook.messaging.storagemanagement.mediamanager.model.MediaManagerSortOrder");
            Bundle bundle3 = this.mArguments;
            Long lValueOf = bundle3 != null ? Long.valueOf(bundle3.getLong("size_threshold_key", 0L)) : null;
            Bundle bundle4 = this.mArguments;
            Long lValueOf2 = bundle4 != null ? Long.valueOf(bundle4.getLong("thread_pk_key", -1L)) : null;
            Bundle bundle5 = this.mArguments;
            String string = bundle5 != null ? bundle5.getString("thread_name_key", null) : null;
            D9E d9e = this.A02;
            if (d9e != null) {
                C24750yX.A0G(serializable, 0);
                C273418w.A0G(d9e.A0B);
                d9e.A0I = C18N.A1X(C1CO.A0B(d9e.A06, 0), 36323852683662089L);
                AbstractC22357AkI.A0G(d9e.A07).A00(d9e.A01, serializable);
                d9e.A0C = lValueOf;
                d9e.A0D = lValueOf2;
                d9e.A0E = string;
                d9e.A04(null);
                return;
            }
            str = "viewData";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1201569276);
        Context contextRequireContext = requireContext();
        FbUserSession fbUserSession = this.A00;
        String str = "fbUserSession";
        if (fbUserSession != null) {
            MigColorScheme migColorScheme = this.A03;
            if (migColorScheme == null) {
                str = "colorScheme";
            } else {
                D9E d9e = this.A02;
                if (d9e == null) {
                    str = "viewData";
                } else {
                    C27622Cyn c27622Cyn = (C27622Cyn) this.A07.getValue();
                    E8B e8b = (E8B) this.A06.getValue();
                    if (this.A05 == null) {
                        str = "storageManagementGating";
                    } else if (this.A00 != null) {
                        C27096Con c27096Con = C18N.A1X(C1CO.A08(), 36323852683662089L) ? new C27096Con(new C22386Akm(this, 3), 20) : null;
                        C18P.A1K(c27622Cyn, e8b);
                        C24640Bj3 c24640Bj3 = new C24640Bj3();
                        c24640Bj3.A00 = fbUserSession;
                        c24640Bj3.A05 = migColorScheme;
                        c24640Bj3.A04 = d9e;
                        c24640Bj3.A03 = c27622Cyn;
                        c24640Bj3.A02 = e8b;
                        c24640Bj3.A01 = c27096Con;
                        LithoView lithoViewA0M = AbstractC22364AkP.A0M(contextRequireContext, this, c24640Bj3);
                        this.A04 = lithoViewA0M;
                        C0DX.A08(-1237346855, iA02);
                        return lithoViewA0M;
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        D9E d9e = this.A02;
        if (d9e == null) {
            AbstractC22352AkD.A11();
            throw C0RU.createAndThrow();
        }
        DGL.A00(getViewLifecycleOwner(), d9e.A02, C29975E3q.A01(this, 38), 112);
    }
}
