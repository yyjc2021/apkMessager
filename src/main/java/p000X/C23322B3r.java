package p000X;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import com.mapbox.mapboxsdk.style.layers.Property;

/* renamed from: X.B3r, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23322B3r extends C62082rd {
    public static final String __redex_internal_original_name = "CommunityMessagingAdminOnboardingFragment";
    public FbUserSession A00;
    public LithoView A01;
    public final C273418w A03 = AbstractC22354AkF.A0V(this);
    public final C0M4 A06 = C273318u.A02(this, 147945);
    public final C0M4 A07 = AbstractC165607oQ.A0M();
    public final C0M4 A02 = C27791Ba.A01(this, 131678);
    public final C273418w A05 = C273518x.A00(49307);
    public final C273418w A04 = C273518x.A00(16437);

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A00 = C18P.A0L(this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1975702491);
        LithoView lithoViewA0Q = AbstractC22360AkL.A0Q(this);
        this.A01 = lithoViewA0Q;
        C0DX.A08(1389079054, iA02);
        return lithoViewA0Q;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        FragmentActivity activity;
        Intent intent;
        String str;
        Uri.Builder builderBuildUpon;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        FragmentActivity activity2 = getActivity();
        if (activity2 == null || activity2.getIntent() == null || (activity = getActivity()) == null || (intent = activity.getIntent()) == null || intent.getExtras() == null) {
            return;
        }
        FragmentActivity activity3 = getActivity();
        Intent intent2 = activity3 != null ? activity3.getIntent() : null;
        Uri data = null;
        if (intent2 != null) {
            String stringExtra = intent2.getStringExtra("group_id");
            String stringExtra2 = intent2.getStringExtra("community_id");
            String stringExtra3 = intent2.getStringExtra(Property.SYMBOL_Z_ORDER_SOURCE);
            String strA00 = AbstractC76793hO.A00(7);
            String stringExtra4 = intent2.getStringExtra(strA00);
            if (stringExtra == null || stringExtra.length() == 0 || stringExtra2 == null || stringExtra2.length() == 0) {
                C273418w.A0G(this.A05);
                data = C18Q.A07(AbstractC93724aA.A00(MapboxConstants.ANIMATION_DURATION_SHORT)).getData();
            } else {
                C273418w.A0G(this.A05);
                Uri.Builder builderBuildUpon2 = AbstractC93734aB.A0H(AbstractC93724aA.A00(MapboxConstants.ANIMATION_DURATION_SHORT)).buildUpon();
                builderBuildUpon2.appendQueryParameter("group_id", stringExtra);
                builderBuildUpon2.appendQueryParameter("community_id", stringExtra2);
                builderBuildUpon2.appendQueryParameter(AbstractC76793hO.A00(441), "true");
                Uri data2 = new Intent("android.intent.action.VIEW", builderBuildUpon2.build()).getData();
                if (data2 == null) {
                    throw AnonymousClass001.A0O();
                }
                String string = data2.toString();
                Uri uriA04 = null;
                try {
                    uriA04 = C0C4.A04(string);
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
                if (uriA04 != null && (builderBuildUpon = uriA04.buildUpon()) != null) {
                    builderBuildUpon.appendQueryParameter(Property.SYMBOL_Z_ORDER_SOURCE, stringExtra3);
                    builderBuildUpon.appendQueryParameter(strA00, stringExtra4);
                    data = builderBuildUpon.build();
                }
            }
        }
        DFI dfiA01 = DFI.A01(data, this, 52);
        this.A06.get();
        if (this.A00 == null) {
            str = "fbUserSession";
        } else {
            LithoView lithoView = this.A01;
            str = "lithoView";
            if (lithoView != null) {
                C41681s6 c41681s6A0O = AbstractC22352AkD.A0O(lithoView);
                MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(this.A03);
                C24750yX.A0C(this.A07.get());
                C28260DSg c28260DSgA00 = C28260DSg.A00(this, 25);
                boolean zA1Z = AbstractC22357AkI.A1Z(migColorSchemeA0o);
                CAZ cazA00 = CAZ.A00(COA.A0Q, null);
                String strA0P = c41681s6A0O.A0P(2132020337);
                String strA0P2 = c41681s6A0O.A0P(2132020335);
                String strA0P3 = c41681s6A0O.A0P(2132020334);
                EnumC34131dQ enumC34131dQ = EnumC34131dQ.A70;
                String strA0P4 = c41681s6A0O.A0P(2132020339);
                String strA0P5 = c41681s6A0O.A0P(2132020338);
                EnumC34131dQ enumC34131dQ2 = EnumC34131dQ.A37;
                String strA0P6 = c41681s6A0O.A0P(2132020341);
                String strA0P7 = c41681s6A0O.A0P(2132020340);
                EnumC34131dQ enumC34131dQ3 = EnumC34131dQ.A28;
                C29V c29v = C29V.A09;
                C29T c29t = C29T.A0D;
                ImmutableList immutableListM413of = ImmutableList.m413of((Object) new BSR(enumC34131dQ, c29v, c29t, strA0P2, strA0P3, null), (Object) new BSR(enumC34131dQ2, c29v, c29t, strA0P4, strA0P5, null), (Object) new BSR(enumC34131dQ3, c29v, c29t, strA0P6, strA0P7, null));
                C24750yX.A0C(immutableListM413of);
                BT7 bt7 = new BT7(DFH.A01(dfiA01, 102), null, c41681s6A0O.A0P(2132020336), null);
                C26u c26uA01 = C26D.A01(c41681s6A0O, null, 0);
                C93934aX c93934aXA0l = AbstractC22354AkF.A0l(c41681s6A0O, migColorSchemeA0o);
                c93934aXA0l.A2V(c28260DSgA00);
                c93934aXA0l.A2a(false);
                AbstractC22355AkG.A1E(c26uA01, c93934aXA0l);
                C26T c26tA0X = AbstractC165607oQ.A0X(c26uA01, new C25014Bp5(null, CJ9.A02, new BW5(bt7, cazA00, null, null, strA0P, immutableListM413of, zA1Z, zA1Z), null, migColorSchemeA0o, false));
                LithoView lithoView2 = this.A01;
                if (lithoView2 != null) {
                    lithoView2.A11(c26tA0X);
                    return;
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
