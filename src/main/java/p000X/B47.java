package p000X;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.util.concurrent.ListenableFuture;
import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public final class B47 extends C62082rd {
    public static final String __redex_internal_original_name = "ImmersiveProfileSeeMoreFragment";
    public FbUserSession A00;
    public String A01;
    public String A02;
    public String A03;
    public final C0K4 A04;

    public B47() {
        C22590Ao9 c22590Ao9 = new C22590Ao9(this, 30);
        C0K4 c0k4A00 = C22590Ao9.A00(C0RG.A0C, new C22590Ao9(this, 32), 33);
        this.A04 = AbstractC22352AkD.A0C(new C22590Ao9(c0k4A00, 34), c22590Ao9, new C22490AmU(30, c0k4A00, (Object) null), AbstractC93734aB.A1G(C23134Axl.class));
    }

    public static void A01(C27751D2m c27751D2m, C23134Axl c23134Axl, ListenableFuture listenableFuture, int i) {
        C1E6.A0E(new C28534DcO(c23134Axl, 61), C2AA.A02(new C28510Dc0((Function1) new C22404Al4(c27751D2m, i), 14), listenableFuture, c27751D2m.A00), c23134Axl.A02);
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A00 = C18P.A0L(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x011a  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        String str;
        Resources resourcesA05;
        int i;
        FbUserSession fbUserSession;
        int iA02 = C0DX.A02(1189463916);
        String str2 = this.A02;
        if (str2 == null) {
            str = "entryPoint";
        } else {
            str = "otherUserId";
            if (str2.equals("SEE_MORE_MUTUAL_FRIENDS_PAGE")) {
                C23134Axl c23134Axl = (C23134Axl) this.A04.getValue();
                requireContext();
                String str3 = this.A03;
                if (str3 != null) {
                    C23134Axl.A00(c23134Axl, true);
                    C27751D2m c27751D2m = (C27751D2m) C273418w.A0D(c23134Axl.A01);
                    FbUserSession fbUserSession2 = c23134Axl.A00;
                    C24750yX.A0G(fbUserSession2, 0);
                    GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                    graphQlQueryParamSetA0U.A06("userID", str3);
                    graphQlQueryParamSetA0U.A05("profile_image_size", Integer.valueOf((AbstractC84813wv.A00() * 40) / 160));
                    A01(c27751D2m, c23134Axl, AbstractC93744aC.A0T(fbUserSession2, C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(BIR.class, null, "ImmersiveProfileMutualFriendsQuery", null, "fbandroid", null, -212679931, 0, 2710228852L, 2710228852L, false, true))), 12);
                    resourcesA05 = AbstractC93744aC.A05(this);
                    i = 2132023773;
                    this.A01 = resourcesA05.getString(i);
                    fbUserSession = this.A00;
                    if (fbUserSession != null) {
                        S83 s83A00 = AbstractC57484SoH.A00(fbUserSession, this, __redex_internal_original_name, AbstractC58461THe.A01(C22595AoE.A00(this, 19), -2060095268, true));
                        C0DX.A08(1448765723, iA02);
                        return s83A00;
                    }
                    str = "fbUserSession";
                }
            } else {
                boolean zEquals = str2.equals("SEE_MORE_MUTUAL_GROUP_CHATS_PAGE");
                C23134Axl c23134Axl2 = (C23134Axl) this.A04.getValue();
                requireContext();
                String str4 = this.A03;
                if (zEquals) {
                    if (str4 != null) {
                        C23134Axl.A00(c23134Axl2, true);
                        C27751D2m c27751D2m2 = (C27751D2m) C273418w.A0D(c23134Axl2.A01);
                        FbUserSession fbUserSession3 = c23134Axl2.A00;
                        C24750yX.A0G(fbUserSession3, 0);
                        C64352vo c64352vo = new C64352vo(74);
                        c64352vo.A08("userID", str4);
                        A01(c27751D2m2, c23134Axl2, AbstractC93744aC.A0T(fbUserSession3, C84793wt.A00(c64352vo)), 11);
                        resourcesA05 = AbstractC93744aC.A05(this);
                        i = 2132023772;
                        this.A01 = resourcesA05.getString(i);
                        fbUserSession = this.A00;
                        if (fbUserSession != null) {
                        }
                    }
                } else if (str4 != null) {
                    C23134Axl.A00(c23134Axl2, true);
                    C27751D2m c27751D2m3 = (C27751D2m) C273418w.A0D(c23134Axl2.A01);
                    FbUserSession fbUserSession4 = c23134Axl2.A00;
                    C24750yX.A0G(fbUserSession4, 0);
                    C64352vo c64352vo2 = new C64352vo(73);
                    c64352vo2.A08("userID", str4);
                    A01(c27751D2m3, c23134Axl2, AbstractC93744aC.A0T(fbUserSession4, C84793wt.A00(c64352vo2)), 10);
                    resourcesA05 = AbstractC93744aC.A05(this);
                    i = 2132023771;
                    this.A01 = resourcesA05.getString(i);
                    fbUserSession = this.A00;
                    if (fbUserSession != null) {
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public void setArguments(Bundle bundle) {
        String string;
        super.setArguments(bundle);
        String string2 = bundle != null ? bundle.getString("userId") : null;
        if (string2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.A03 = string2;
        if (bundle == null || (string = bundle.getString("entry_point")) == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.A02 = string;
    }
}
