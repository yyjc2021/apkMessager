package p000X;

import android.content.Context;
import android.content.pm.PackageManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.litho.LithoView;
import com.facebook.orca.R;
import com.facebook.quicksilver.QuicksilverActivity;
import com.facebook.quicksilver.model.QuicksilverIntentExtras;
import java.util.Locale;

/* renamed from: X.Nyp, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49786Nyp implements OYC {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ LT8 A01;

    public C49786Nyp(FbUserSession fbUserSession, LT8 lt8) {
        this.A01 = lt8;
        this.A00 = fbUserSession;
    }

    @Override // p000X.OYC
    public void C7I() {
        String str;
        LT8 lt8 = this.A01;
        NH0 nh0 = lt8.A0E;
        if (nh0 == null || (str = nh0.A0G) == null || str.length() == 0) {
            return;
        }
        C48382N1l c48382N1l = lt8.A0D;
        if (c48382N1l == null) {
            C24750yX.A0O("gameContextInfoFetcher");
            throw C0RU.createAndThrow();
        }
        FbUserSession fbUserSession = this.A00;
        c48382N1l.A01(fbUserSession, new C49783Nym(lt8, 0), str);
        C273418w.A0G(lt8.A0y);
        if (NPR.A04()) {
            C0M4 c0m4 = lt8.A0l.A00;
            ECH.A0d(((C41724JmU) c0m4.get()).A0C).A02();
            C41724JmU.A01(fbUserSession, (C41724JmU) c0m4.get(), null, false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x02eb A[PHI: r16
      0x02eb: PHI (r16v1 boolean) = 
      (r16v0 boolean)
      (r16v0 boolean)
      (r16v5 boolean)
      (r16v5 boolean)
      (r16v5 boolean)
      (r16v5 boolean)
      (r16v5 boolean)
      (r16v5 boolean)
     binds: [B:31:0x0089, B:32:0x008b, B:34:0x00a9, B:36:0x00ad, B:38:0x00b1, B:40:0x00c7, B:42:0x00cd, B:46:0x00e3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008d A[PHI: r16
      0x008d: PHI (r16v5 boolean) = (r16v0 boolean), (r16v6 boolean) binds: [B:32:0x008b, B:29:0x0085] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ef  */
    @Override // p000X.OYC
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void C7K(N3O n3o, String str) {
        boolean z;
        boolean z2;
        Runnable runnable;
        NP2 np2;
        NH0 nh0;
        QuicksilverIntentExtras quicksilverIntentExtras;
        PackageManager packageManager;
        C48215Mw4 c48215Mw4;
        NP2 np22;
        LT8 lt8 = this.A01;
        NP2 np23 = lt8.A08;
        if (np23 != null) {
            np23.A0E(n3o, str);
        }
        NH0 nh02 = lt8.A0E;
        if (nh02 != null && (c48215Mw4 = nh02.A09) != null) {
            NP2 np24 = lt8.A08;
            if (np24 != null) {
                np24.A07();
            }
            int i = c48215Mw4.A06;
            if (i != 0 && (np22 = lt8.A08) != null) {
                np22.A0I("instance_id", String.valueOf(i));
            }
        }
        String strA00 = n3o.A00();
        boolean zEquals = "UNSUPPORTED_BLACKLISTED_CARRIER".equals(strA00);
        boolean zEquals2 = "SUPPORTED".equals(strA00);
        boolean zA1W = C18O.A1W(C273418w.A0D(lt8.A11), C02P.A0Q);
        Context context = lt8.getContext();
        boolean z3 = (context == null || (packageManager = context.getPackageManager()) == null || (packageManager.getLaunchIntentForPackage("com.facebook.katana") == null && packageManager.getLaunchIntentForPackage("com.facebook.wakizashi") == null)) ? false : true;
        if (zA1W && z3) {
            C273418w.A0G(lt8.A0y);
            C1BN.A09();
            z = true;
            if (!C18N.A1X(C1CO.A08(), 36311075154758306L)) {
            }
        } else {
            z = false;
            if (zA1W && z3) {
                C273418w.A0G(lt8.A0y);
                C1BN.A0G(AbstractC272018e.A05(65552));
                if (C18N.A1X(C1CO.A08(), 36311075155544739L) && (nh0 = lt8.A0E) != null && (quicksilverIntentExtras = nh0.A0A) != null) {
                    String str2 = quicksilverIntentExtras.A0M;
                    C273418w.A0G(lt8.A0y);
                    String strA0k = C18O.A0k(ECJ.A0S(), 36874025109029141L);
                    if (str2 != null && str2.length() != 0) {
                        if (strA0k.length() != 0) {
                            Locale locale = Locale.ROOT;
                            if (AbstractC18130li.A0V(AbstractC93734aB.A1B(locale, str2), AbstractC93734aB.A1B(locale, strA0k), false)) {
                            }
                        }
                        z2 = true;
                    }
                }
            } else {
                z2 = false;
            }
        }
        C48215Mw4 c48215Mw42 = n3o.A01;
        if (c48215Mw42 == null) {
            NP2 np25 = lt8.A08;
            if (np25 != null) {
                NP2.A03(np25, n3o, false, zEquals2, zEquals, false, z);
            }
            if (z) {
                LT8.A08(lt8, n3o);
                lt8.A1Y();
            }
            boolean zAreEqual = C24750yX.areEqual(n3o.A02, true);
            boolean zAreEqual2 = C24750yX.areEqual(n3o.A03, true);
            if (!zAreEqual && !zAreEqual2) {
                LT8.A09(lt8, n3o, false);
            }
        } else {
            if (zEquals2) {
                if (!zEquals) {
                    NP2 np26 = lt8.A08;
                    if (np26 != null) {
                        NP2.A03(np26, n3o, true, zEquals2, false, false, z2);
                    }
                    if (z2) {
                        LT8.A08(lt8, n3o);
                        lt8.A1Y();
                    } else {
                        LT8.A0B(lt8, c48215Mw42.A0f);
                    }
                }
            } else if (!zEquals) {
            }
            NP2 np27 = lt8.A08;
            if (np27 != null) {
                NP2.A03(np27, n3o, true, zEquals2, zEquals, false, false);
            }
            Nq5 nq5 = new Nq5(lt8, n3o);
            C0M4 c0m4 = lt8.A1C.A00;
            ((C79Y) c0m4.get()).A06(nq5, "instant_games_interstitial", AbstractC93744aC.A05(lt8).getString(2132031294));
            ((C79Y) c0m4.get()).A05(lt8.mFragmentManager, "instant_games_interstitial");
            if (((C79Y) c0m4.get()).A08("instant_games_interstitial") && (np2 = lt8.A08) != null) {
                np2.A0A(EnumC46668MKu.A09);
            }
        }
        C47970MrL c47970MrL = lt8.A03;
        if (c47970MrL != null) {
            QuicksilverActivity quicksilverActivity = c47970MrL.A01;
            if (quicksilverActivity.A0E.A09 != null) {
                if (quicksilverActivity.findViewById(R.id._name_removed__res_0x7f0b1279) != null) {
                    if (quicksilverActivity.A3G()) {
                        if (quicksilverActivity.findViewById(R.id._name_removed__res_0x7f0b0147) != null) {
                            quicksilverActivity.findViewById(R.id._name_removed__res_0x7f0b0147).setVisibility(0);
                            quicksilverActivity.findViewById(R.id._name_removed__res_0x7f0b08bc).setVisibility(8);
                            quicksilverActivity.A0A = (LithoView) quicksilverActivity.findViewById(R.id._name_removed__res_0x7f0b0147);
                            QuicksilverActivity.A1N(quicksilverActivity, true);
                        }
                        quicksilverActivity.finish();
                    } else {
                        C43961wV c43961wV = quicksilverActivity.A0G;
                        if (c43961wV != null && c43961wV.A05()) {
                            QuicksilverActivity.A1G(quicksilverActivity);
                        }
                    }
                    boolean zA1a = AbstractC22358AkJ.A1a(n3o.A03);
                    Boolean bool = n3o.A02;
                    boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
                    Boolean bool2 = n3o.A04;
                    boolean zBooleanValue2 = bool2 != null ? bool2.booleanValue() : true;
                    if (!zEquals2) {
                        if (zA1a && (runnable = quicksilverActivity.A0H) != null) {
                            DialogC37896Hzm dialogC37896Hzm = quicksilverActivity.A02;
                            if (dialogC37896Hzm != null) {
                                dialogC37896Hzm.dismiss();
                            }
                            quicksilverActivity.A03.A00(new C49357Nmh(quicksilverActivity, runnable), "gaming_player", zBooleanValue2);
                        } else if (zBooleanValue) {
                            QuicksilverActivity.A1I(quicksilverActivity);
                        }
                    }
                    C0M4 c0m42 = quicksilverActivity.A07;
                    String string = (c0m42 == null || c0m42.get() == null) ? null : Long.toString(AbstractC44810L6p.A0Q(quicksilverActivity.A07).A06());
                    if (quicksilverActivity.A05 != null && quicksilverActivity.A3G()) {
                        FbUserSession fbUserSessionA0Z = AbstractC36438HSt.A0Z(quicksilverActivity);
                        if (C18N.A1X(AbstractC93734aB.A0o(fbUserSessionA0Z, 0), 72343166413645443L)) {
                            C41724JmU c41724JmU = (C41724JmU) quicksilverActivity.A05.get();
                            quicksilverActivity.A3H(QuicksilverActivity.A1C(quicksilverActivity), QuicksilverActivity.A1R(quicksilverActivity));
                            C41724JmU.A01(fbUserSessionA0Z, c41724JmU, string, false);
                        }
                    }
                } else {
                    quicksilverActivity.finish();
                }
            }
        }
        if (c48215Mw42 == null || !c48215Mw42.A0v) {
            return;
        }
        C273418w.A0G(lt8.A0y);
        C1BN.A09();
        if (C18N.A1X(C1CO.A08(), 36320429596688748L)) {
            MRI mri = (MRI) C273418w.A0D(lt8.A16);
            FbUserSession fbUserSession = this.A00;
            C22394Aku c22394Aku = new C22394Aku(5, fbUserSession, lt8, n3o);
            C24750yX.A0G(fbUserSession, 0);
            AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
            String str3 = ((FbUserSessionImpl) fbUserSession).A02;
            C06T c06tA02 = anonymousClass067.A02();
            GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA02, str3, "client_subscription_id");
            GraphQlQueryParamSet.A00(c06tA02, graphQlQueryParamSetA0E, "input");
            C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0E, new C85253y2(C45726Lj7.class, "GamingUpdateEventSubscribe", "gaming_update_event_subscribe", -122479101, 3517827839L, 3517827839L));
            LAK lak = (LAK) C1C7.A02(null, fbUserSession, 131277);
            C24750yX.A0F(c84793wtA0F);
            mri.A01 = lak.A00(c84793wtA0F, null, new H8D(c22394Aku, 8));
        }
    }

    @Override // p000X.OYC
    public void C7L(Throwable th) {
        LT8 lt8 = this.A01;
        NP2 np2 = lt8.A08;
        if (np2 != null) {
            String message = th.getMessage();
            if (message == null) {
                message = "No message";
            }
            np2.A0I("error_message", message);
        }
        NP2 np22 = lt8.A08;
        if (np22 != null) {
            np22.A0I("error_type", AnonymousClass001.A0Y(th));
        }
        NP2 np23 = lt8.A08;
        if (np23 != null) {
            np23.A0A(EnumC46668MKu.A0I);
        }
        C273418w.A0G(lt8.A0y);
        C1BN.A09();
        LT8.A09(lt8, C18N.A1X(C1CO.A08(), 36320429597016433L) ? ND4.A00((ND4) C273418w.A0D(lt8.A0q)) : NCS.A00((NCS) C273418w.A0D(lt8.A0p)), false);
    }

    @Override // p000X.OYC
    public void C7R(String str, String str2, String str3) throws PackageManager.NameNotFoundException {
        QuicksilverIntentExtras quicksilverIntentExtras;
        N36 n36;
        LT8 lt8 = this.A01;
        NH0 nh0 = lt8.A0E;
        C46852MSw c46852MSwA00 = null;
        if (nh0 != null) {
            quicksilverIntentExtras = nh0.A0A;
            if (quicksilverIntentExtras != null && (n36 = nh0.A0B) != null) {
                c46852MSwA00 = AbstractC47359Mgo.A00(quicksilverIntentExtras, n36, AnonymousClass001.A1S(nh0.A06));
            }
        } else {
            quicksilverIntentExtras = null;
        }
        NP2 np2 = lt8.A08;
        if (np2 != null) {
            np2.A09();
        }
        C41911Jra c41911Jra = (C41911Jra) C273418w.A0D(lt8.A0u);
        if (c41911Jra != null) {
            c41911Jra.A03(this.A00);
        }
        NH0 nh02 = lt8.A0E;
        if (nh02 != null) {
            nh02.A04();
        }
        lt8.A0U = false;
        ((NjB) C273418w.A0D(lt8.A1A)).A07 = false;
        NH0 nh03 = lt8.A0E;
        if (nh03 != null) {
            nh03.A06 = c46852MSwA00;
            if (c46852MSwA00 != null) {
                nh03.A0B = c46852MSwA00.A00;
            }
        }
        if (quicksilverIntentExtras != null) {
            NP2 np22 = lt8.A08;
            if (np22 != null) {
                FbUserSession fbUserSession = this.A00;
                C24750yX.A0C(lt8.requireContext().getPackageName());
                np22.A0D(fbUserSession, quicksilverIntentExtras, str, str2, str3);
            }
            NP2 np23 = lt8.A08;
            if (np23 != null) {
                np23.A0K(str, str2);
            }
        }
    }
}
