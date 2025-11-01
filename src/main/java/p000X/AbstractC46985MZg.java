package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.tagging.model.TaggingProfile;
import com.facebook.user.model.Name;
import com.google.common.base.Platform;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutionException;

/* renamed from: X.MZg, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC46985MZg {
    public String A01() {
        return this instanceof C46440M1d ? "uberbar" : this instanceof C46439M1c ? "offline_hashtags" : "bootstrap";
    }

    public List A02(MWB mwb) throws NumberFormatException {
        if (!(this instanceof C46440M1d)) {
            if (this instanceof C46439M1c) {
                C46439M1c c46439M1c = (C46439M1c) this;
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                AbstractC93764aE.A0i();
                String string = mwb.A03.toString();
                C0M4 c0m4 = c46439M1c.A01;
                String strTrim = string.toLowerCase((Locale) c0m4.get()).trim();
                MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
                if (mobileConfigUnsafeContext.Ac4(36312784552924912L)) {
                    strTrim = strTrim.replace(" ", "");
                }
                if (AbstractC22358AkJ.A06(strTrim) < C18N.A03(mobileConfigUnsafeContext, 36594259529697376L)) {
                    return arrayListA0t;
                }
                for (MRV mrv : c46439M1c.A02) {
                    String str = mrv.A01;
                    String lowerCase = str.toLowerCase((Locale) c0m4.get());
                    if (lowerCase.startsWith("#")) {
                        lowerCase = lowerCase.substring(1);
                    }
                    if (lowerCase.startsWith(strTrim)) {
                        ImmutableList immutableListM410of = ImmutableList.m410of();
                        long j = Long.parseLong(mrv.A00);
                        arrayListA0t.add(new TaggingProfile(null, null, TaggingProfile.Type.HASHTAG, new Name(str), immutableListM410of, null, null, "offline_hashtags", null, null, null, null, null, N6P.A01(C0RG.A0D), null, 0.0d, j, false, false, false, false, false, false));
                    }
                }
                return arrayListA0t;
            }
            if (!(this instanceof C46438M1b)) {
                return ImmutableList.m410of();
            }
            C46438M1b c46438M1b = (C46438M1b) this;
            CharSequence charSequence = mwb.A03;
            String str2 = mwb.A05;
            if (str2 != null) {
                C0M4 c0m42 = c46438M1b.A01;
                if (!AnonymousClass001.A1U(c0m42.get()) || str2.startsWith("@")) {
                    if (!AnonymousClass001.A1U(c0m42.get())) {
                        InterfaceC90234Iy interfaceC90234Iy = c46438M1b.A00;
                        FbUserSession fbUserSession = C19p.A07;
                        C1C7.A03(c46438M1b.A02, C1BN.A06(interfaceC90234Iy), 196677);
                        charSequence.toString();
                        throw AnonymousClass001.A0P("BootstrapSuggestionResolver not implemented.");
                    }
                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                    ImmutableList.Builder builder = ImmutableList.builder();
                    Iterator it = arrayListA0t2.iterator();
                    while (it.hasNext()) {
                        it.next();
                    }
                    ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) TaggingProfile.A01(mwb, builder.build()));
                    if (!mwb.A09) {
                        return immutableListCopyOf;
                    }
                    ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                    Iterator<E> it2 = immutableListCopyOf.iterator();
                    while (it2.hasNext()) {
                        TaggingProfile taggingProfile = (TaggingProfile) it2.next();
                        if (taggingProfile.A0K) {
                            arrayListA0t3.add(taggingProfile);
                        }
                    }
                    return ImmutableList.copyOf((Collection) arrayListA0t3);
                }
            }
            return AnonymousClass001.A0t();
        }
        C46440M1d c46440M1d = (C46440M1d) this;
        CharSequence charSequence2 = mwb.A03;
        String str3 = mwb.A05;
        boolean z = mwb.A0B;
        boolean z2 = mwb.A0E;
        boolean z3 = mwb.A0C;
        boolean z4 = mwb.A0A;
        boolean z5 = mwb.A08;
        if (!charSequence2.toString().isEmpty() && !Platform.stringIsNullOrEmpty(str3) && str3.startsWith("@")) {
            ImmutableList.Builder builder2 = ImmutableList.builder();
            if (z) {
                builder2.add((Object) EnumC46580MGj.A0A);
            }
            if (z2) {
                builder2.add((Object) EnumC46580MGj.A06);
            }
            if (z3) {
                builder2.add((Object) EnumC46580MGj.A04);
            }
            if (z4) {
                builder2.add((Object) EnumC46580MGj.A03);
            }
            ImmutableList immutableListBuild = builder2.build();
            if (!immutableListBuild.isEmpty()) {
                List listA02 = c46440M1d.A04.A02(mwb);
                if (!listA02.isEmpty()) {
                    return listA02;
                }
                FbUserSession fbUserSessionA0N = AbstractC22358AkJ.A0N(ECF.A0A(c46440M1d.A03));
                String lowerCase2 = charSequence2.toString().toLowerCase(c46440M1d.A02.A04());
                Iterator it3 = listA02.iterator();
                int i = 0;
                while (it3.hasNext()) {
                    if (AbstractC47389MhK.A00((TaggingProfile) it3.next(), lowerCase2, -1, -1, false)) {
                        i++;
                    }
                }
                if (i < 5) {
                    AbstractC272018e.A09(c46440M1d.A03, 66026);
                    C1OB c1obA02 = C1O9.A02(fbUserSessionA0N);
                    if (!immutableListBuild.isEmpty()) {
                        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                        graphQlQueryParamSetA0U.A06("query", charSequence2.toString());
                        graphQlQueryParamSetA0U.A05("first", 5);
                        graphQlQueryParamSetA0U.A06("context", C18M.A00(1809));
                        graphQlQueryParamSetA0U.A07(AbstractC165597oP.A00(221), C46440M1d.A00(immutableListBuild));
                        graphQlQueryParamSetA0U.A04(C18M.A00(206), false);
                        graphQlQueryParamSetA0U.A04("disable_batch_mention", Boolean.valueOf(z5));
                        Context context = c46440M1d.A00;
                        graphQlQueryParamSetA0U.A05(Property.ICON_TEXT_FIT_HEIGHT, Integer.valueOf(context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190015)));
                        graphQlQueryParamSetA0U.A05(Property.ICON_TEXT_FIT_WIDTH, Integer.valueOf(AbstractC36437HSs.A09(context, C01882._name_removed__res_0x7f190015)));
                        C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C45900Lm6.class, null, "MentionsSuggestionQuery", null, "fbandroid", null, 1548885289, 0, 4041428925L, 4041428925L, false, true));
                        AbstractC93754aD.A1B(c84793wtA0F, false);
                        ImmutableList immutableListM410of2 = ImmutableList.m410of();
                        try {
                            AbstractC93734aB.A1N(c84793wtA0F, 504658830243196L);
                            Object obj = ((AbstractC1519679d) c1obA02.A06(c84793wtA0F).get()).A03;
                            if (obj == null) {
                                return immutableListM410of2;
                            }
                            C45900Lm6 c45900Lm6 = (C45900Lm6) obj;
                            if (c45900Lm6.A0w() == null) {
                                return immutableListM410of2;
                            }
                            return c46440M1d.A05.A02("uberbar", N6P.A01(C0RG.A02), c45900Lm6.A0w().A0w());
                        } catch (InterruptedException | ExecutionException unused) {
                            return immutableListM410of2;
                        }
                    }
                }
                return ImmutableList.m410of();
            }
        }
        return Collections.emptyList();
    }

    public void A03(Xgj xgj, MWB mwb) {
        if (!(this instanceof C46440M1d)) {
            if (this instanceof C46438M1b) {
                C46438M1b c46438M1b = (C46438M1b) this;
                CharSequence charSequence = mwb.A03;
                String str = mwb.A05;
                if (str == null || !str.startsWith("@")) {
                    return;
                }
                if (!AnonymousClass001.A1U(c46438M1b.A01.get())) {
                    InterfaceC90234Iy interfaceC90234Iy = c46438M1b.A00;
                    FbUserSession fbUserSession = C19p.A07;
                    C1C7.A03(c46438M1b.A02, C1BN.A06(interfaceC90234Iy), 196677);
                }
                charSequence.toString();
                throw AnonymousClass001.A0P("BootstrapSuggestionResolver not implemented.");
            }
            return;
        }
        C46440M1d c46440M1d = (C46440M1d) this;
        CharSequence charSequence2 = mwb.A03;
        String str2 = mwb.A05;
        boolean z = mwb.A0B;
        boolean z2 = mwb.A0E;
        boolean z3 = mwb.A0C;
        boolean z4 = mwb.A0A;
        if (charSequence2 == null || charSequence2.toString().isEmpty() || Platform.stringIsNullOrEmpty(str2) || !str2.startsWith("@")) {
            return;
        }
        ImmutableList.Builder builder = ImmutableList.builder();
        if (z) {
            builder.add((Object) EnumC46580MGj.A0A);
        }
        if (z2) {
            builder.add((Object) EnumC46580MGj.A06);
        }
        if (z3) {
            builder.add((Object) EnumC46580MGj.A04);
        }
        if (z4) {
            builder.add((Object) EnumC46580MGj.A03);
        }
        if (builder.build().isEmpty()) {
            return;
        }
        AbstractC93744aC.A17(ECF.A0A(c46440M1d.A03));
        C46438M1b c46438M1b2 = c46440M1d.A04;
        if (!AnonymousClass001.A1U(c46438M1b2.A01.get())) {
            C1C7.A03(c46438M1b2.A02, C1BN.A06(c46438M1b2.A00), 196677);
        }
        charSequence2.toString();
        throw AnonymousClass001.A0P("BootstrapSuggestionResolver not implemented.");
    }

    public boolean A04() {
        return (this instanceof C46440M1d) || (this instanceof C46438M1b);
    }
}
