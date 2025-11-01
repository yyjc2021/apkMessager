package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.webkit.CookieManager;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.dextricks.Constants;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.enums.EnumHelper;
import com.facebook.graphql.model.GraphQLTextWithEntities;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.litho.LithoView;
import com.facebook.messaging.chatheads.service.ChatHeadService;
import com.facebook.messaging.games.interfaces.GamesStartConfig;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.proxygen.LigerSamplePolicy;
import com.facebook.quicksilver.QuicksilverActivity;
import com.facebook.quicksilver.model.QuicksilverIntentExtras;
import com.facebook.quicksilver.screenshot.QuicksilverScreenshotDetector;
import com.facebook.quicksilver.webviewcommon.api.QuicksilverClientControlledMessageEnum;
import com.facebook.quicksilver.webviewcommon.api.QuicksilverServerControlledMessageEnum;
import com.facebook.secure.securewebview.SecureWebView;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.google.common.base.Platform;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.gson.Gson;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.Stack;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LT8 extends C62082rd implements InterfaceC83863v3, InterfaceC44532KyE {
    public static final String __redex_internal_original_name = "QuicksilverFragment";
    public View A00;
    public ViewGroup A01;
    public FbUserSession A02;
    public C47970MrL A03;
    public C48286Myd A04;
    public C48410N3t A05;
    public C47355Mgk A06;
    public NFN A07;
    public NP2 A08;
    public C46900MVl A09;
    public MY8 A0A;
    public MUW A0B;
    public C41880Jr0 A0C;
    public C48382N1l A0D;
    public NH0 A0E;
    public NQ6 A0F;
    public C40965JZu A0G;
    public C47362Mgr A0H;
    public AbstractC40275J7u A0I;
    public C46938MXc A0J;
    public C41721JmR A0K;
    public InterfaceC50565OYz A0L;
    public JUP A0M;
    public C40294J8p A0N;
    public C48201Mvq A0O;
    public C47367Mgw A0P;
    public C48738NPt A0Q;
    public C45007LJn A0R;
    public String A0S;
    public String A0T;
    public boolean A0U;
    public boolean A0V;
    public boolean A0W;
    public Handler A0X;
    public C0Js A0Y;
    public C47151MdE A0Z;
    public HTL A0a;
    public GAR A0b;
    public MUX A0c;
    public C40340JAj A0d;
    public Runnable A0e;
    public boolean A0f;
    public boolean A0g;
    public final C273418w A0i;
    public final C273418w A0j;
    public final C273418w A0k;
    public final C273418w A0l;
    public final C273418w A0m;
    public final C273418w A0n;
    public final C273418w A0o;
    public final C273418w A0p;
    public final C273418w A0q;
    public final C273418w A0u;
    public final C273418w A0v;
    public final C273418w A0w;
    public final C273418w A0x;
    public final C273418w A0y;
    public final C273418w A0z;
    public final C273418w A10;
    public final C273418w A12;
    public final C273418w A13;
    public final C273418w A14;
    public final C273418w A15;
    public final C273418w A16;
    public final C273418w A17;
    public final C273418w A18;
    public final C273418w A19;
    public final C273418w A1A;
    public final C273418w A1B;
    public final C273418w A1C;
    public boolean A0h = true;
    public final Stack A1F = new Stack();
    public final C273418w A0r = C27791Ba.A01(this, 132792);
    public final OX0 A1D = new NzH(this);
    public final C47836Mp7 A1E = new C47836Mp7(this);
    public final C273418w A11 = C273518x.A00(131141);
    public final C273418w A0s = C27791Ba.A01(this, 132801);
    public final C273418w A0t = C27791Ba.A01(this, 132790);

    public LT8() {
        C27791Ba.A01(this, 132806);
        this.A0u = C27791Ba.A01(this, 115416);
        this.A13 = C273518x.A00(131792);
        this.A10 = C273318u.A00(132805);
        this.A0y = AbstractC44813L6s.A0G();
        this.A1C = C273318u.A00(65780);
        this.A0v = C27791Ba.A01(this, 132693);
        this.A0j = AbstractC93734aB.A0W();
        this.A0i = C27791Ba.A01(this, 115101);
        this.A0z = C27791Ba.A01(this, 132566);
        this.A17 = C27791Ba.A01(this, 132780);
        this.A19 = C27791Ba.A01(this, 132816);
        this.A0p = C273318u.A00(132814);
        this.A0q = C273318u.A00(132815);
        this.A0x = C27791Ba.A01(this, 132804);
        this.A12 = C27791Ba.A01(this, Constants.LOAD_RESULT_DEX2OAT_TRY_PERIODIC_PGO_COMP_ATTEMPTED);
        this.A1A = C27791Ba.A01(this, 132803);
        this.A14 = C273318u.A00(83224);
        this.A0k = C273518x.A00(65736);
        this.A0o = C273518x.A00(16406);
        this.A1B = AbstractC165607oQ.A0K();
        this.A0m = C273318u.A00(131885);
        this.A15 = C273518x.A00(132781);
        this.A0l = C27791Ba.A01(this, 115290);
        this.A16 = C27791Ba.A01(this, 132787);
        this.A0w = C27791Ba.A01(this, 132692);
        this.A0n = C27791Ba.A01(this, 65622);
        this.A18 = C273518x.A00(132818);
    }

    public static final ImmutableList A01(LT8 lt8) {
        C48215Mw4 c48215Mw4;
        NH0 nh0 = lt8.A0E;
        if (nh0 == null || (c48215Mw4 = nh0.A09) == null) {
            return null;
        }
        return c48215Mw4.A0M;
    }

    public static final void A02(View view, View view2, RelativeLayout.LayoutParams layoutParams, LT8 lt8) {
        if (view == null || view.getParent() != null) {
            return;
        }
        if (view2 instanceof ViewGroup) {
            ((ViewGroup) view2).addView(view, layoutParams);
            return;
        }
        NP2 np2 = lt8.A08;
        if (np2 != null) {
            np2.A0J("quicksilver_view_error", "Cannot add View to Fragment.  Inflated View is not a ViewGroup.");
        }
    }

    public static final void A03(LT8 lt8) {
        QuicksilverIntentExtras quicksilverIntentExtras;
        NH0 nh0 = lt8.A0E;
        if (nh0 != null && (quicksilverIntentExtras = nh0.A0A) != null) {
            ImmutableList immutableList = quicksilverIntentExtras.A02;
            if (C0DB.A00(immutableList)) {
                FbUserSession fbUserSession = lt8.A02;
                if (fbUserSession != null) {
                    ((C26179CWi) C273418w.A0D(lt8.A0v)).A00(fbUserSession, new Nz2(lt8), immutableList, quicksilverIntentExtras.A0F, false);
                }
                NP2 np2 = lt8.A08;
                if (np2 != null) {
                    np2.A0G(immutableList);
                    return;
                }
                return;
            }
        }
        NH0 nh02 = lt8.A0E;
        if (nh02 != null) {
            nh02.A05();
        }
    }

    public static final void A04(LT8 lt8) {
        C37343HoH c37343HoH = new C37343HoH(lt8.requireContext());
        C37343HoH.A00(c37343HoH);
        FbUserSession fbUserSessionA0B = AbstractC44813L6s.A0B(lt8);
        HTL htl = lt8.A0a;
        lt8.A0N = htl != null ? htl.A1I(fbUserSessionA0B, c37343HoH) : null;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13, -1);
        C273418w.A07(lt8.A0j).A06(new M01(layoutParams, lt8));
    }

    public static final void A05(LT8 lt8) {
        C48215Mw4 c48215Mw4;
        NH0 nh0 = lt8.A0E;
        if (nh0 == null || (c48215Mw4 = nh0.A09) == null) {
            return;
        }
        NP2 np2 = lt8.A08;
        if (np2 != null) {
            boolean z = c48215Mw4.A0u;
            String str = ConstantsKt.CAMERA_ID_FRONT;
            if (z) {
                str = ConstantsKt.CAMERA_ID_BACK;
            }
            np2.A0I("is_cloud_host", str);
            np2.A0I("is_cloud_native_player", ConstantsKt.CAMERA_ID_FRONT);
            np2.A0A(EnumC46668MKu.A0F);
        }
        String str2 = c48215Mw4.A0h;
        if (str2 == null || str2.length() == 0) {
            NP2 np22 = lt8.A08;
            if (np22 != null) {
                np22.A0A(EnumC46668MKu.A0R);
            }
            if (str2 == null) {
                return;
            }
        }
        InterfaceC50565OYz interfaceC50565OYz = lt8.A0L;
        if (interfaceC50565OYz != null) {
            interfaceC50565OYz.Be5(str2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:163:0x0072, code lost:
    
        if (A0F(r8, r5, r6) != false) goto L148;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A06(LT8 lt8) {
        C48215Mw4 c48215Mw4;
        String str;
        C45782Lk3 c45782Lk3;
        MZ2 mz2;
        NH0 nh0 = lt8.A0E;
        if (nh0 == null || (c48215Mw4 = nh0.A09) == null || nh0.A06 == null) {
            return;
        }
        QuicksilverIntentExtras quicksilverIntentExtras = nh0.A0A;
        int i = quicksilverIntentExtras == null ? 0 : quicksilverIntentExtras.A00;
        int i2 = c48215Mw4.A05;
        boolean z = true;
        if (i2 != 1 && i2 != 2) {
            z = false;
        }
        ((C49151Nhb) C273418w.A0D(lt8.A15)).A01 = Boolean.valueOf(z);
        Context context = lt8.getContext();
        QuicksilverActivity quicksilverActivity = context instanceof QuicksilverActivity ? (QuicksilverActivity) context : null;
        int i3 = 1;
        if (quicksilverActivity == null || !quicksilverActivity.A3H(c48215Mw4.A0f, z)) {
            EnumC25981CMb enumC25981CMb = c48215Mw4.A09;
            if (EnumC25981CMb.PORTRAIT != enumC25981CMb) {
                if (EnumC25981CMb.LANDSCAPE == enumC25981CMb) {
                    Context context2 = lt8.getContext();
                    if (context2 == null || (mz2 = (MZ2) C28231Dh.A01(context2, 132800)) == null || !mz2.A01()) {
                        if (c48215Mw4.A0B == MJ3.SANDBOX_ONBOARDING) {
                            C273418w.A0G(lt8.A0y);
                            C1BN.A09();
                            if (!C18N.A1X(C1CO.A08(), 36320429596754285L)) {
                            }
                        }
                        i3 = 11;
                    }
                }
                if (c48215Mw4.A0w) {
                    NQ6 nq6 = lt8.A0F;
                    if (nq6 != null) {
                        nq6.A0V = false;
                        NQ6.A04(nq6);
                    }
                    ((C48407N3n) C273418w.A0D(lt8.A0z)).A02(AbstractC44813L6s.A0B(lt8), lt8.A1D, new NzJ(lt8));
                }
                C48410N3t c48410N3t = lt8.A05;
                if (c48410N3t != null) {
                    c48410N3t.A03();
                }
                C48410N3t c48410N3t2 = lt8.A05;
                if (c48410N3t2 == null || c48410N3t2.A05.getVisibility() != 0) {
                    C48410N3t c48410N3t3 = lt8.A05;
                    if (c48410N3t3 != null) {
                        LJU lju = c48410N3t3.A05;
                        if (lt8.A0C == null) {
                            str = "animationHelper";
                        } else {
                            C41880Jr0.A00(lju, new C49781Nyk(lt8, 0));
                        }
                    }
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                C48410N3t c48410N3t4 = lt8.A05;
                if (c48410N3t4 != null) {
                    c48410N3t4.A02();
                }
                NH0 nh02 = lt8.A0E;
                if (nh02 != null) {
                    nh02.A07(C0RG.A00);
                }
                C0M4 c0m4 = lt8.A0r.A00;
                N11 n11 = (N11) c0m4.get();
                C48215Mw4 c48215Mw42 = n11.A04.A09;
                if (c48215Mw42 != null && (c45782Lk3 = c48215Mw42.A0E) != null) {
                    n11.A05 = c45782Lk3;
                    n11.A06 = c48215Mw42.A0F;
                    n11.A01 = c48215Mw42.A0B;
                    n11.A08 = c48215Mw42.A0f;
                }
                N11 n112 = (N11) c0m4.get();
                FbUserSession fbUserSession = lt8.A02;
                if (n112.A01 != MJ3.SANDBOX_ONBOARDING) {
                    N11.A00(fbUserSession, n112);
                }
                NQ6 nq62 = lt8.A0F;
                if (nq62 != null) {
                    nq62.A0G();
                }
                if (!((C48290Myh) C273418w.A0D(lt8.A0x)).A01()) {
                    A05(lt8);
                }
                C41721JmR c41721JmR = lt8.A0K;
                if (c41721JmR != null) {
                    FbUserSession fbUserSession2 = lt8.A02;
                    if (fbUserSession2 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    c41721JmR.A03(fbUserSession2);
                }
                NH0 nh03 = lt8.A0E;
                if (nh03 != null) {
                    N36 n36 = nh03.A0B;
                    if (n36 != null && n36.A00() != MJ1.SOLO) {
                        String str2 = c48215Mw4.A0f;
                        if (str2 != null) {
                            C48382N1l c48382N1l = lt8.A0D;
                            if (c48382N1l == null) {
                                str = "gameContextInfoFetcher";
                                C24750yX.A0O(str);
                                throw C0RU.createAndThrow();
                            }
                            FbUserSession fbUserSession3 = lt8.A02;
                            if (fbUserSession3 == null) {
                                throw AnonymousClass001.A0O();
                            }
                            c48382N1l.A00(fbUserSession3, new C49783Nym(lt8, 1), n36, str2);
                            return;
                        }
                        return;
                    }
                    nh03.A08(null);
                }
                C48410N3t c48410N3t5 = lt8.A05;
                if (c48410N3t5 != null) {
                    c48410N3t5.A00();
                    return;
                }
                return;
            }
        } else {
            quicksilverActivity.A3F();
        }
        NP2 np2 = lt8.A08;
        if (np2 != null) {
            np2.A0A(EnumC46668MKu.A0M);
        }
    }

    public static final void A07(LT8 lt8) {
        JSONObject jSONObjectA0F;
        InterfaceC50565OYz interfaceC50565OYz;
        MJD mjd;
        String str;
        C48215Mw4 c48215Mw4;
        NH0 nh0 = lt8.A0E;
        if (nh0 != null) {
            nh0.A07(C0RG.A01);
        }
        C41721JmR c41721JmR = lt8.A0K;
        if (c41721JmR != null) {
            c41721JmR.A02();
        }
        C48410N3t c48410N3t = lt8.A05;
        if (c48410N3t != null) {
            LJU lju = c48410N3t.A05;
            if (lt8.A0C == null) {
                C24750yX.A0O("animationHelper");
                throw C0RU.createAndThrow();
            }
            C41880Jr0.A01(lju, null);
        }
        NP2 np2 = lt8.A08;
        if (np2 != null) {
            np2.A0A(EnumC46668MKu.A0L);
        }
        NP2 np22 = lt8.A08;
        if (np22 != null) {
            np22.A0A(EnumC46668MKu.A0B);
        }
        C0M4 c0m4 = lt8.A1A.A00;
        if (((NjB) c0m4.get()).A03()) {
            Integer num = C0RG.A01;
            ((NjB) c0m4.get()).A01();
            String strA0i = C18P.A0i();
            NP2 np23 = lt8.A08;
            if (np23 != null) {
                np23.A0B(EnumC46668MKu.A0z, num, strA0i);
            }
            NH0 nh02 = lt8.A0E;
            if (nh02 != null && (c48215Mw4 = nh02.A09) != null && c48215Mw4.A0f != null) {
                ((MX0) C273418w.A0D(lt8.A0w)).A00(AbstractC44813L6s.A0B(lt8), c48215Mw4.A0f);
            }
        }
        C273418w.A0G(lt8.A0y);
        C1BN.A09();
        int iA00 = C1Vd.A00(AbstractC47513Mja.A00, C1CO.A08(), 0);
        NH0 nh03 = lt8.A0E;
        C48215Mw4 c48215Mw42 = nh03 != null ? nh03.A09 : null;
        if (iA00 > 0 && c48215Mw42 != null && (str = c48215Mw42.A0f) != null) {
            A0C(lt8, str, iA00);
        }
        boolean z = lt8.A0U;
        NQ6 nq6 = lt8.A0F;
        if (z) {
            if (nq6 != null) {
                jSONObjectA0F = nq6.A0F();
                interfaceC50565OYz = lt8.A0L;
                if (interfaceC50565OYz != null) {
                    mjd = MJD.A0M;
                    interfaceC50565OYz.CvB(mjd, jSONObjectA0F);
                }
            }
        } else if (nq6 != null) {
            jSONObjectA0F = nq6.A0F();
            interfaceC50565OYz = lt8.A0L;
            if (interfaceC50565OYz != null) {
                mjd = MJD.A03;
                interfaceC50565OYz.CvB(mjd, jSONObjectA0F);
            }
        }
        lt8.A0U = true;
        C49151Nhb c49151Nhb = (C49151Nhb) C273418w.A0D(lt8.A15);
        Integer num2 = C0RG.A0N;
        C24750yX.A0G(num2, 0);
        c49151Nhb.A03 = num2;
        C47970MrL c47970MrL = lt8.A03;
        if (c47970MrL != null) {
            final QuicksilverActivity quicksilverActivity = c47970MrL.A01;
            C43961wV c43961wV = quicksilverActivity.A0G;
            if (c43961wV != null && c43961wV.A05()) {
                QuicksilverActivity.A1G(quicksilverActivity);
            } else if (quicksilverActivity.A0A != null) {
                QuicksilverActivity.A1N(quicksilverActivity, Boolean.valueOf(quicksilverActivity.A0L));
            }
            if (quicksilverActivity.A05 == null || !quicksilverActivity.A3G()) {
                return;
            }
            final FbUserSession fbUserSession = c47970MrL.A00;
            if (C18N.A1X(AbstractC93734aB.A0o(fbUserSession, 0), 72343166413579906L)) {
                C0M4 c0m42 = quicksilverActivity.A07;
                final String string = (c0m42 == null || c0m42.get() == null) ? null : Long.toString(AbstractC44810L6p.A0Q(quicksilverActivity.A07).A06());
                C18P.A0v();
                int iA08 = C18N.A08(C1CO.A03(), 72624641390937771L);
                if (iA08 != 0) {
                    AnonymousClass001.A09().postDelayed(new Runnable() { // from class: X.ODw
                        public static final String __redex_internal_original_name = "QuicksilverActivity$$ExternalSyntheticLambda2";

                        @Override // java.lang.Runnable
                        public final void run() {
                            QuicksilverActivity quicksilverActivity2 = quicksilverActivity;
                            FbUserSession fbUserSession2 = fbUserSession;
                            String str2 = string;
                            C0M4 c0m43 = quicksilverActivity2.A05;
                            if (c0m43 != null) {
                                C41724JmU c41724JmU = (C41724JmU) c0m43.get();
                                quicksilverActivity2.A3H(QuicksilverActivity.A1C(quicksilverActivity2), QuicksilverActivity.A1R(quicksilverActivity2));
                                C41724JmU.A01(fbUserSession2, c41724JmU, str2, false);
                            }
                        }
                    }, iA08);
                    return;
                }
                C0M4 c0m43 = quicksilverActivity.A05;
                if (c0m43 != null) {
                    C41724JmU c41724JmU = (C41724JmU) c0m43.get();
                    quicksilverActivity.A3H(QuicksilverActivity.A1C(quicksilverActivity), QuicksilverActivity.A1R(quicksilverActivity));
                    C41724JmU.A01(fbUserSession, c41724JmU, string, false);
                }
            }
        }
    }

    public static final void A08(LT8 lt8, N3O n3o) {
        Uri.Builder builder = new Uri.Builder();
        builder.scheme("fb");
        builder.authority(AnonymousClass000.A00(47));
        NH0 nh0 = lt8.A0E;
        QuicksilverIntentExtras quicksilverIntentExtras = nh0 != null ? nh0.A0A : null;
        C48215Mw4 c48215Mw4 = n3o.A01;
        if (c48215Mw4 != null) {
            builder.appendQueryParameter("appid", c48215Mw4.A0f);
        }
        if (quicksilverIntentExtras != null) {
            builder.appendQueryParameter(Property.SYMBOL_Z_ORDER_SOURCE, quicksilverIntentExtras.A0M);
            builder.appendQueryParameter("payload", quicksilverIntentExtras.A0B);
            MJ1 mj1 = quicksilverIntentExtras.A01;
            if (mj1 != null) {
                builder.appendQueryParameter("context_type", String.valueOf(mj1));
            }
            builder.appendQueryParameter("context_id", quicksilverIntentExtras.A08);
            String str = quicksilverIntentExtras.A0L;
            if (str != null) {
                builder.appendQueryParameter("play_style", str);
            }
        }
        if (lt8.getContext() != null) {
            AbstractC10200Or.A08(lt8.getContext(), new Intent("android.intent.action.VIEW", builder.build()));
        }
    }

    public static final void A09(LT8 lt8, N3O n3o, boolean z) {
        GraphQLTextWithEntities graphQLTextWithEntities;
        String strA0Y;
        String str = n3o.A0B;
        if ((str == null || str.length() == 0) && ((graphQLTextWithEntities = n3o.A00) == null || (strA0Y = graphQLTextWithEntities.A0Y()) == null || strA0Y.length() == 0)) {
            return;
        }
        Context context = lt8.getContext();
        if (context == null) {
            lt8.A1Y();
            return;
        }
        C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(context);
        LithoView lithoView = new LithoView(c41681s6A0L);
        ViewOnClickListenerC48801NbE viewOnClickListenerC48801NbE = new ViewOnClickListenerC48801NbE(1, lt8, lithoView, n3o, z);
        ViewOnClickListenerC48815NbS viewOnClickListenerC48815NbSA00 = ViewOnClickListenerC48815NbS.A00(lt8, 52);
        C273418w.A0G(lt8.A14);
        ECI.A1N(C27831D8n.A01(viewOnClickListenerC48815NbSA00, viewOnClickListenerC48801NbE, c41681s6A0L, AbstractC22361AkM.A0V(lt8), n3o), c41681s6A0L, lithoView);
        lt8.A0V = true;
        ViewGroup viewGroup = lt8.A01;
        if (viewGroup != null) {
            A02(lithoView, viewGroup, new RelativeLayout.LayoutParams(-1, -1), lt8);
        }
        NP2 np2 = lt8.A08;
        if (np2 != null) {
            HashMap mapA0w = AnonymousClass001.A0w();
            mapA0w.put("retry_button_on_loading_screen", "false");
            np2.A0C(EnumC46668MKu.A0m, mapA0w);
        }
    }

    public static final void A0A(LT8 lt8, final InterfaceC78183kB interfaceC78183kB, final String str) {
        final C47970MrL c47970MrL;
        C273418w.A0G(lt8.A0y);
        if (!NPR.A04() || (c47970MrL = lt8.A03) == null || interfaceC78183kB == null) {
            return;
        }
        QuicksilverActivity quicksilverActivity = c47970MrL.A01;
        if (quicksilverActivity.A0A != null) {
            final FbUserSession fbUserSession = c47970MrL.A00;
            QuicksilverActivity.A1P(quicksilverActivity, new Runnable() { // from class: X.Di4
                public static final String __redex_internal_original_name = "QuicksilverActivity$4$$ExternalSyntheticLambda0";

                @Override // java.lang.Runnable
                public final void run() {
                    C47970MrL c47970MrL2 = c47970MrL;
                    FbUserSession fbUserSession2 = fbUserSession;
                    String str2 = str;
                    InterfaceC78183kB interfaceC78183kB2 = interfaceC78183kB;
                    QuicksilverActivity quicksilverActivity2 = c47970MrL2.A01;
                    LithoView lithoView = quicksilverActivity2.A0A;
                    C27831D8n c27831D8n = quicksilverActivity2.A0D;
                    C41681s6 c41681s6 = quicksilverActivity2.A09;
                    boolean zA1P = AnonymousClass001.A1P(quicksilverActivity2.A00, 11);
                    boolean zA1S = QuicksilverActivity.A1S(quicksilverActivity2);
                    boolean zA1T = QuicksilverActivity.A1T(quicksilverActivity2);
                    boolean zEquals = C0RG.A01.equals(quicksilverActivity2.A0E.A0E);
                    EB9 eb9 = quicksilverActivity2.A0Y;
                    BYT bytA06 = C25507Bxj.A06(c41681s6);
                    C25507Bxj c25507Bxj = bytA06.A01;
                    c25507Bxj.A01 = fbUserSession2;
                    BitSet bitSet = bytA06.A02;
                    bitSet.set(1);
                    c25507Bxj.A04 = eb9;
                    bitSet.set(0);
                    bytA06.A29(AbstractC10760Rg.A0Z("ArcadeNavBar_", String.valueOf(c27831D8n.A00)));
                    C25507Bxj c25507Bxj2 = bytA06.A01;
                    c25507Bxj2.A09 = zA1P;
                    BitSet bitSet2 = bytA06.A02;
                    bitSet2.set(2);
                    c25507Bxj2.A0A = zA1S;
                    bitSet2.set(3);
                    c25507Bxj2.A0C = true;
                    bitSet2.set(5);
                    c25507Bxj2.A06 = str2;
                    c25507Bxj2.A05 = interfaceC78183kB2;
                    c25507Bxj2.A0B = zA1T;
                    bitSet2.set(4);
                    c25507Bxj2.A08 = zEquals;
                    AbstractC165617oR.A1K(bytA06, bitSet2, bytA06.A03);
                    lithoView.A10(bytA06.A01);
                    ((Handler) quicksilverActivity2.A08.get()).postDelayed(new RunnableC50137ODx(fbUserSession2, quicksilverActivity2, true), LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
                }
            });
        }
    }

    public static final void A0B(LT8 lt8, String str) {
        AbstractCollection abstractCollection;
        FragmentActivity activity = lt8.getActivity();
        if (str != null) {
            C48140MuS c48140MuS = (C48140MuS) C273418w.A0D(lt8.A0m);
            AbstractC93754aD.A14(c48140MuS.A01);
            C0M4 c0m4 = c48140MuS.A02.A00;
            if (C18N.A1X((InterfaceC90164Io) c0m4.get(), 36312574103786794L)) {
                String strA0k = C18O.A0k((InterfaceC90164Io) c0m4.get(), 36875524057465392L);
                try {
                    Map map = (Map) new Gson().A07(strA0k, new MEE().type);
                    if (map != null && (abstractCollection = (AbstractCollection) map.get("app_ids")) != null) {
                        Iterator itA0z = C18N.A0z(abstractCollection);
                        while (true) {
                            if (!itA0z.hasNext()) {
                                break;
                            }
                            if (str.equals(C18N.A0o(itA0z))) {
                                if ((activity instanceof QuicksilverActivity) && !lt8.A0f) {
                                    lt8.A0f = true;
                                    QuicksilverActivity quicksilverActivity = (QuicksilverActivity) activity;
                                    String strA00 = AnonymousClass000.A00(17);
                                    if (AbstractC08530Ft.A00(quicksilverActivity, strA00) != 0) {
                                        AbstractC36554HYh.A06(quicksilverActivity, new String[]{strA00}, 1);
                                        return;
                                    } else {
                                        lt8 = quicksilverActivity.A0C;
                                        if (lt8 == null) {
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                    }
                } catch (C79503mi e) {
                    C18960nH.A0N("CloudGamingUtils", "Failed to deserialize %s appIds list from json string: %s", "microphone", strA0k, e);
                }
            }
        }
        A06(lt8);
    }

    public static final void A0C(LT8 lt8, String str, int i) {
        if (lt8.A0h) {
            AbstractC93754aD.A13(lt8.requireContext());
            NP2 np2 = lt8.A08;
            if (np2 != null && !np2.A0G) {
                HashMap mapA0w = AnonymousClass001.A0w();
                AbstractC44810L6p.A1M("heartbeat_interval", mapA0w, i);
                np2.A0C(EnumC46668MKu.A0U, mapA0w);
            }
        }
        if (lt8.A0e == null) {
            lt8.A0e = new RunnableC50138ODy(lt8, str, i);
        }
        Handler handler = lt8.A0X;
        if (handler == null) {
            handler = new Handler();
            lt8.A0X = handler;
        }
        Runnable runnable = lt8.A0e;
        if (runnable == null || handler == null) {
            return;
        }
        handler.postDelayed(runnable, i * 1000);
    }

    public static final void A0D(LT8 lt8, String str, String str2, Throwable th) {
        if (str == null || lt8.getActivity() == null || lt8.A0L == null) {
            return;
        }
        String message = (th == null || th.getMessage() == null) ? "Failed to create the context" : th.getMessage();
        InterfaceC50565OYz interfaceC50565OYz = lt8.A0L;
        if (interfaceC50565OYz != null) {
            interfaceC50565OYz.Cmi(str, message, str2);
        }
    }

    public static void A0E(OZB ozb, ImmutableMap.Builder builder, Object obj, int i) {
        builder.put(obj, new Nz7(ozb, i));
    }

    public static final boolean A0F(LT8 lt8, int i, int i2) {
        C56319S0n c56319S0n;
        Object context = lt8.getContext();
        if (context instanceof QuicksilverActivity) {
            return ((QuicksilverActivity) context).AEY(i, i2);
        }
        if (!(context instanceof InterfaceC50403ORb) || (c56319S0n = ((ChatHeadService) ((InterfaceC50403ORb) context)).A06) == null) {
            return false;
        }
        c56319S0n.A1O(i);
        return false;
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) throws UnsupportedEncodingException {
        boolean z;
        String string;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        MJ1 mj1 = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        String str11 = null;
        String str12 = null;
        String str13 = null;
        String str14 = null;
        String str15 = null;
        String str16 = null;
        String str17 = null;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        ImmutableList immutableList = null;
        String str18 = null;
        boolean z7 = false;
        boolean z8 = false;
        String str19 = null;
        ((C48285Myc) C273418w.A0D(this.A0t)).A00 = AbstractC93734aB.A1C(this);
        this.A0F = ((MRJ) C273418w.A0D(this.A17)).A01;
        Bundle bundle2 = this.mArguments;
        FbUserSession fbUserSessionA0B = AbstractC44813L6s.A0B(this);
        if (bundle2 != null) {
            QuicksilverIntentExtras quicksilverIntentExtras = (QuicksilverIntentExtras) bundle2.getParcelable("param_intent_extras");
            if (bundle != null) {
                if (quicksilverIntentExtras != null) {
                    str11 = "IG_REDIRECTION";
                    str13 = quicksilverIntentExtras.A0F;
                    str19 = quicksilverIntentExtras.A0M;
                    mj1 = quicksilverIntentExtras.A01;
                    str6 = quicksilverIntentExtras.A08;
                    str17 = quicksilverIntentExtras.A0K;
                    immutableList = quicksilverIntentExtras.A02;
                    str9 = quicksilverIntentExtras.A0B;
                    z6 = quicksilverIntentExtras.A0R;
                    z8 = quicksilverIntentExtras.A0T;
                    z4 = quicksilverIntentExtras.A0P;
                    z5 = quicksilverIntentExtras.A0Q;
                    z3 = quicksilverIntentExtras.A0O;
                    z2 = quicksilverIntentExtras.A0N;
                    z7 = quicksilverIntentExtras.A0S;
                    str2 = quicksilverIntentExtras.A04;
                    str3 = quicksilverIntentExtras.A05;
                    str4 = quicksilverIntentExtras.A06;
                    str7 = quicksilverIntentExtras.A09;
                    str16 = quicksilverIntentExtras.A0J;
                    str12 = quicksilverIntentExtras.A0E;
                    str8 = quicksilverIntentExtras.A0A;
                    str5 = quicksilverIntentExtras.A07;
                    str = quicksilverIntentExtras.A03;
                    str10 = quicksilverIntentExtras.A0C;
                    str15 = quicksilverIntentExtras.A0I;
                    str14 = quicksilverIntentExtras.A0H;
                    str18 = quicksilverIntentExtras.A0L;
                    z = true;
                } else {
                    z = false;
                }
                String string2 = bundle.getString("state_game_id");
                String string3 = bundle.getString("state_context_id");
                if (string2 != null && z) {
                    str13 = string2;
                    str6 = string3;
                }
                Uri uriA04 = null;
                C24750yX.A0G(fbUserSessionA0B, 0);
                String string4 = bundle.getString("game_id");
                String string5 = bundle.getString("game_name");
                Serializable serializable = bundle.getSerializable("game_orientation");
                EnumC25981CMb enumC25981CMb = serializable != null ? (EnumC25981CMb) EnumHelper.A00(serializable.toString(), EnumC25981CMb.UNSET_OR_UNRECOGNIZED_ENUM_VALUE) : null;
                String string6 = bundle.getString("splash_uri");
                if (string6 != null) {
                    try {
                        URLDecoder.decode(string6, "UTF-8");
                    } catch (UnsupportedEncodingException e) {
                        C18960nH.A0S("GameInformation", e, "Invalid encoding given to URLDecoder.");
                    }
                }
                String string7 = bundle.getString("splash_portrait_uri");
                if (string7 != null) {
                    try {
                        URLDecoder.decode(string7, "UTF-8");
                    } catch (UnsupportedEncodingException e2) {
                        C18960nH.A0S("GameInformation", e2, "Invalid encoding splash portrait uri given to URLDecoder.");
                    }
                }
                String string8 = bundle.getString("loading_avatar_anim_uri");
                String string9 = bundle.getString("avatar_anim_uri");
                String string10 = bundle.getString("game_uri");
                String strDecode = "";
                String strDecode2 = "";
                if (string10 != null) {
                    try {
                        strDecode = URLDecoder.decode(string10, "UTF-8");
                    } catch (UnsupportedEncodingException e3) {
                        C18960nH.A0S("GameInformation", e3, "Invalid encoding given to URLDecoder.");
                    }
                }
                String string11 = bundle.getString("icon_uri");
                if (string11 != null) {
                    try {
                        strDecode2 = URLDecoder.decode(string11, "UTF-8");
                    } catch (UnsupportedEncodingException e4) {
                        C18960nH.A0S("GameInformation", e4, "Invalid encoding given to URLDecoder.");
                    }
                }
                String string12 = bundle.getString("game_detailed_desc");
                Parcelable parcelable = bundle.getParcelable("banner_uri");
                if (parcelable != null && (string = parcelable.toString()) != null && string.length() != 0) {
                    try {
                        uriA04 = C0C4.A04(URLDecoder.decode(string, "UTF-8"));
                    } catch (UnsupportedEncodingException e5) {
                        C18960nH.A0S("GameInformation", e5, "Invalid encoding given to URLDecoder.");
                    }
                }
                String string13 = bundle.getString("privacy_desc");
                ArrayList<String> stringArrayList = bundle.getStringArrayList("permission_list");
                ImmutableList immutableListBuild = stringArrayList == null ? ImmutableList.builder().build() : ImmutableList.copyOf((Collection) stringArrayList);
                String string14 = bundle.getString("social_context");
                int i = bundle.getInt("play_button_resource");
                boolean z9 = bundle.getBoolean("payments_enabled");
                String string15 = bundle.getString("ig_bot_subscription_desc");
                ArrayList<String> stringArrayList2 = bundle.getStringArrayList("supported_apis");
                ImmutableList immutableListCopyOf = stringArrayList2 == null ? null : ImmutableList.copyOf((Collection) stringArrayList2);
                boolean z10 = bundle.getBoolean("is_user_dev");
                ImmutableSet immutableSet = (ImmutableSet) bundle.getSerializable("pre_game_start_supported_apis");
                C47842MpD c47842MpD = new C47842MpD();
                c47842MpD.A00 = bundle.getBoolean(AbstractC50862Ofx.A00(34));
                String string16 = bundle.getString("developer_name");
                String string17 = bundle.getString("developer_privacy_notice");
                String string18 = bundle.getString("developer_privacy_url");
                boolean z11 = bundle.getBoolean("is_cloud_gaming");
                int i2 = bundle.getInt("game_type", -1);
                int i3 = bundle.getInt("instance_id");
                ArrayList parcelableArrayList = bundle.getParcelableArrayList("cloud_gaming_feature_enabled_list");
                ImmutableList immutableListCopyOf2 = parcelableArrayList == null ? null : ImmutableList.copyOf((Collection) parcelableArrayList);
                String string19 = bundle.getString("cloud_gaming_native_player_js_sdk_uri");
                boolean z12 = bundle.getBoolean("should_use_new_cloud_tos");
                String string20 = bundle.getString("cloud_gaming_login_tos_uri");
                boolean z13 = bundle.getBoolean("is_cloud_game_tosed");
                int i4 = bundle.getInt("cloud_game_latency_excellent_threshold");
                int i5 = bundle.getInt("cloud_game_latency_good_threshold");
                int i6 = bundle.getInt("cloud_game_latency_moderate_threshold");
                int i7 = bundle.getInt("cloud_game_latency_poor_threshold");
                ArrayList parcelableArrayList2 = bundle.getParcelableArrayList("gredos_virtual_gamepad");
                ImmutableList immutableListCopyOf3 = parcelableArrayList2 == null ? null : ImmutableList.copyOf((Collection) parcelableArrayList2);
                boolean z14 = bundle.getBoolean("cloud_game_location_check_result");
                boolean z15 = bundle.getBoolean("disable_gaming_redirect");
                int i8 = bundle.getInt("cloud_game_active_warning_timeout");
                String string21 = bundle.getString("cloud_game_id");
                boolean z16 = bundle.getBoolean("cloud_game_use_sdk_debug_print");
                ArrayList<String> stringArrayList3 = bundle.getStringArrayList("deferred_tos_allowed_sdk_versions");
                ImmutableList immutableListCopyOf4 = stringArrayList3 == null ? null : ImmutableList.copyOf((Collection) stringArrayList3);
                boolean z17 = bundle.getBoolean("can_defer_tos");
                ArrayList<String> stringArrayList4 = bundle.getStringArrayList("param_pre_tos_api_message_allow_list");
                ImmutableList immutableListCopyOf5 = stringArrayList4 == null ? null : ImmutableList.copyOf((Collection) stringArrayList4);
                ArrayList<String> stringArrayList5 = bundle.getStringArrayList("param_pre_tos_api_pass_through_allow_list");
                ImmutableList immutableListCopyOf6 = stringArrayList5 == null ? null : ImmutableList.copyOf((Collection) stringArrayList5);
                ArrayList<String> stringArrayList6 = bundle.getStringArrayList("param_pre_tos_api_generic_dialog_allow_list");
                ImmutableList immutableListCopyOf7 = stringArrayList6 == null ? null : ImmutableList.copyOf((Collection) stringArrayList6);
                ArrayList<String> stringArrayList7 = bundle.getStringArrayList("param_nt_generic_dialogs");
                ImmutableList immutableListCopyOf8 = stringArrayList7 == null ? null : ImmutableList.copyOf((Collection) stringArrayList7);
                ArrayList<String> stringArrayList8 = bundle.getStringArrayList("param_blocked_view_type_interruption_list");
                C48215Mw4 c48215Mw4 = new C48215Mw4(uriA04, enumC25981CMb, null, null, null, null, null, null, null, c47842MpD, stringArrayList8 != null ? ImmutableList.copyOf((Collection) stringArrayList8) : null, immutableListCopyOf2, immutableListCopyOf4, immutableListCopyOf3, immutableListCopyOf8, immutableListBuild, immutableListCopyOf7, immutableListCopyOf5, immutableListCopyOf6, immutableListCopyOf, null, immutableSet, null, string9, string21, string20, string19, string16, string17, string18, string12, string4, string5, strDecode, strDecode2, string15, string8, string13, string14, string7, string6, i8, i4, i5, i6, i7, i2, i3, i, z17, z14, z16, z15, z13, z11, false, z9, false, z10, false, false, z12, false);
                NH0 nh0 = this.A0E;
                if (nh0 != null) {
                    nh0.A09 = c48215Mw4;
                }
                quicksilverIntentExtras = z ? new QuicksilverIntentExtras(mj1, immutableList, str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, null, str14, str15, str16, str17, str18, str19, c48215Mw4.A05, z2, z3, z4, z5, z6, z7, z8) : null;
            }
            NH0 nh02 = this.A0E;
            if (nh02 != null) {
                nh02.A0A = quicksilverIntentExtras;
            }
            NQ6 nq6 = this.A0F;
            if (nq6 != null) {
                nq6.A0E = new C49788Nyr(this);
            }
        }
        NH0 nh03 = this.A0E;
        if (nh03 != null) {
            nh03.A07 = new C49786Nyp(fbUserSessionA0B, this);
        }
    }

    public final C40340JAj A1X() {
        View rootView;
        C40340JAj c40340JAj = this.A0d;
        if (c40340JAj == null || c40340JAj.A07 == null) {
            C37343HoH c37343HoH = new C37343HoH(requireContext());
            C37343HoH.A00(c37343HoH);
            C40340JAj c40340JAj2 = this.A0d;
            if (c40340JAj2 != null) {
                c40340JAj2.A07 = c37343HoH;
            }
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(13, -1);
            C40340JAj c40340JAj3 = this.A0d;
            if (c40340JAj3 != null) {
                c40340JAj3.A00();
            }
            ViewGroup viewGroup = this.A01;
            if (viewGroup != null && (rootView = viewGroup.getRootView()) != null) {
                A02(c37343HoH, rootView, layoutParams, this);
            }
        }
        return this.A0d;
    }

    public final void A1Y() {
        C47970MrL c47970MrL = this.A03;
        if (c47970MrL != null) {
            c47970MrL.A01.finish();
        }
    }

    public final void A1Z(MI0 mi0) {
        super.onPause();
        Stack stack = this.A1F;
        stack.push(mi0);
        if (stack.size() <= 1) {
            if (getContext() instanceof Activity) {
                C24750yX.A0K(getContext(), C18M.A00(2));
                if ((!((Activity) r1).isFinishing()) && this.A0h) {
                    AbstractC93754aD.A13(requireContext());
                    NP2 np2 = this.A08;
                    if (np2 != null) {
                        HashMap mapA0w = AnonymousClass001.A0w();
                        mapA0w.put("cause", mi0.pauseTag);
                        np2.A0C(EnumC46668MKu.A0C, mapA0w);
                        np2.A0F = true;
                    }
                }
            }
            InterfaceC50565OYz interfaceC50565OYz = this.A0L;
            if (interfaceC50565OYz != null) {
                interfaceC50565OYz.onPause();
            }
            if (this.A0g) {
                C46900MVl c46900MVl = this.A09;
                if (c46900MVl == null) {
                    C24750yX.A0O("_quicksilverBannerController");
                    throw C0RU.createAndThrow();
                }
                AbstractC36437HSs.A1Q(c46900MVl.A06);
                ((C40191pC) c46900MVl.A03.get()).A03();
            }
            try {
                if (getContext() != null) {
                    ((C49Y) C273418w.A0D(this.A0n)).Cus("PLAY_GAME_PAUSED");
                }
            } catch (IllegalStateException e) {
                C18960nH.A0J("instant_games", "error while trying to send pause broadcast", e);
            }
            this.A0h = false;
        }
    }

    public final void A1a(MI0 mi0) {
        String str;
        NP2 np2;
        NP2 np22;
        String str2;
        String strA0y;
        super.onResume();
        MUW muw = this.A0B;
        if (muw != null) {
            JSONObject jSONObjectA15 = AnonymousClass001.A15();
            if (muw.A03 != null) {
                ((N1m) muw.A04.get()).A00(muw.A03, jSONObjectA15);
                muw.A02 = null;
                muw.A03 = null;
            }
            Stack stack = this.A1F;
            if (stack.isEmpty()) {
                np22 = this.A08;
                if (np22 == null) {
                    return;
                } else {
                    strA0y = "Want to resume the view, but pause stack is empty";
                }
            } else {
                if (stack.peek() == mi0) {
                    stack.pop();
                    if (stack.isEmpty()) {
                        if (!this.A0h && (np2 = this.A08) != null) {
                            np2.A0F = false;
                            np2.A02 = C273418w.A01(np2.A08);
                            HashMap mapA0w = AnonymousClass001.A0w();
                            mapA0w.put("cause", mi0.resumeTag);
                            np2.A0C(EnumC46668MKu.A0E, mapA0w);
                        }
                        InterfaceC50565OYz interfaceC50565OYz = this.A0L;
                        if (interfaceC50565OYz != null) {
                            interfaceC50565OYz.onResume();
                        }
                        if (this.A0g) {
                            C46900MVl c46900MVl = this.A09;
                            if (c46900MVl == null) {
                                str = "_quicksilverBannerController";
                            } else {
                                ((C40191pC) c46900MVl.A03.get()).A04();
                            }
                        }
                        ((C49Y) C273418w.A0D(this.A0n)).Cus("PLAY_GAME_RESUMED");
                        this.A0h = true;
                        return;
                    }
                    return;
                }
                np22 = this.A08;
                if (np22 == null) {
                    return;
                }
                MI0 mi02 = (MI0) stack.peek();
                if (mi02 == null || (str2 = mi02.resumeTag) == null) {
                    str2 = StrictModeDI.empty;
                }
                strA0y = AbstractC10760Rg.A0y("Want to resume the view, but pause stack is mismatched (", str2, " vs ", mi0.resumeTag, ')');
            }
            np22.A0L("quicksilver_view_error", strA0y, null);
            return;
        }
        str = "quicksilverCameraManager";
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public final void A1b(String str, String str2, String str3, Map map, Function0 function0) {
        AbstractC44811L6q.A1M(this);
        try {
            FbUserSession fbUserSessionA0B = AbstractC44813L6s.A0B(this);
            C46938MXc c46938MXc = this.A0J;
            if (c46938MXc == null) {
                C24750yX.A0O("ntViewQueryHelper");
                throw C0RU.createAndThrow();
            }
            JSONObject jSONObjectA00 = c46938MXc.A00(str, str2, null);
            if (map != null) {
                Iterator itA12 = AnonymousClass001.A12(map);
                while (itA12.hasNext()) {
                    AbstractC44813L6s.A1C(itA12, jSONObjectA00);
                }
            }
            C40294J8p c40294J8p = this.A0N;
            if (c40294J8p != null) {
                c40294J8p.A01(fbUserSessionA0B, this.A0I, new NzG(this, str3, 1), A01(this), str, jSONObjectA00.toString(), str2);
            }
            A1Z(MI0.A04);
        } catch (JSONException e) {
            AbstractC44811L6q.A1N(this);
            NP2 np2 = this.A08;
            if (np2 != null) {
                NP2.A04(np2, AbstractC10760Rg.A0Z("Error rendering ", str3), e);
            }
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    @Override // p000X.InterfaceC44532KyE
    public void AOn() {
        AbstractC44811L6q.A1N(this);
        C40965JZu c40965JZu = this.A0G;
        if (c40965JZu != null) {
            c40965JZu.A00();
        }
        C40340JAj c40340JAj = this.A0d;
        if (c40340JAj != null) {
            c40340JAj.A00();
        }
        C41911Jra c41911Jra = (C41911Jra) C273418w.A0D(this.A0u);
        if (c41911Jra != null) {
            c41911Jra.A08 = null;
        }
        A1a(MI0.A04);
    }

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        String strValueOf;
        Integer num;
        QuicksilverIntentExtras quicksilverIntentExtras;
        MJ1 mj1 = MJ1.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
        NH0 nh0 = this.A0E;
        if (nh0 == null || (quicksilverIntentExtras = nh0.A0A) == null) {
            strValueOf = "";
        } else {
            int i = quicksilverIntentExtras.A00;
            if (Integer.valueOf(i) != null) {
                if (i == 0) {
                    num = C0RG.A00;
                } else if (i == 1 || i == 2) {
                    num = this.A0L instanceof M17 ? C0RG.A01 : C0RG.A0N;
                }
                return AbstractC47356Mgl.A00(num);
            }
            strValueOf = String.valueOf(quicksilverIntentExtras.A0M);
            MJ1 mj12 = quicksilverIntentExtras.A01;
            if (mj12 != null) {
                mj1 = mj12;
            }
        }
        NP2 np2 = this.A08;
        if (np2 != null) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("source: ");
            sbA0k.append(strValueOf);
            np2.A0J("intent_extras_game_type_not_set", AnonymousClass001.A0Z(mj1, " context type: ", sbA0k));
        }
        num = C0RG.A0Y;
        return AbstractC47356Mgl.A00(num);
    }

    @Override // p000X.InterfaceC44532KyE
    public void ByE(MI4 mi4, String str) {
        C24750yX.A0G(mi4, 2);
        C41911Jra c41911Jra = (C41911Jra) C273418w.A0D(this.A0u);
        if (c41911Jra != null) {
            FbUserSession fbUserSession = this.A02;
            if (fbUserSession == null) {
                throw AnonymousClass001.A0O();
            }
            c41911Jra.A03(fbUserSession);
        }
        NP2 np2 = this.A08;
        if (np2 != null) {
            np2.A0F(mi4);
        }
        NH0 nh0 = this.A0E;
        if (nh0 != null) {
            nh0.A08(str);
        }
    }

    @Override // p000X.InterfaceC44532KyE
    public void C7Q(String str, String str2, String str3) {
        AbstractC40275J7u abstractC40275J7u;
        MJ1 mj1;
        String strA00 = str3;
        NP2 np2 = this.A08;
        if (np2 != null) {
            np2.A0A(EnumC46668MKu.A0P);
        }
        FbUserSession fbUserSessionA0B = AbstractC44813L6s.A0B(this);
        C41911Jra c41911Jra = (C41911Jra) C273418w.A0D(this.A0u);
        if (c41911Jra != null) {
            c41911Jra.A03(fbUserSessionA0B);
        }
        Context context = getContext();
        if (context != null) {
            if (str3 == null) {
                Integer num = (!(context instanceof QuicksilverActivity) || ((FragmentActivity) context).BH4().A0X(R.id._name_removed__res_0x7f0b0146) == null) ? C0RG.A02 : C0RG.A00;
                C273418w.A0G(this.A0i);
                Integer num2 = C0RG.A0j;
                Integer num3 = C0RG.A0R;
                C18Q.A0W(num2, num, num3);
                strA00 = AbstractC47357Mgm.A00(num3, num);
            }
            NH0 nh0 = this.A0E;
            String strValueOf = null;
            QuicksilverIntentExtras quicksilverIntentExtras = nh0 != null ? nh0.A0A : null;
            Intent intentA0E = C18N.A0E(context, context instanceof QuicksilverActivity ? context.getClass() : QuicksilverActivity.class);
            intentA0E.putExtra("app_id", str);
            intentA0E.putExtra(Property.SYMBOL_Z_ORDER_SOURCE, strA00);
            intentA0E.putExtra("source_id", quicksilverIntentExtras != null ? quicksilverIntentExtras.A08 : null);
            if (quicksilverIntentExtras != null && (mj1 = quicksilverIntentExtras.A01) != null) {
                strValueOf = String.valueOf(mj1);
            }
            intentA0E.putExtra("source_context", strValueOf);
            intentA0E.putExtra("should_end_funnel", true);
            intentA0E.putExtra("entry_point_data", str2);
            intentA0E.putExtra("open_tab_on_close", true);
            intentA0E.putExtra("open_play_pivot_tab_on_close", true);
            intentA0E.addFlags(67108864);
            Activity activityA1Q = A1Q();
            if (activityA1Q == null || (abstractC40275J7u = this.A0I) == null) {
                return;
            }
            C38984Idi c38984Idi = (C38984Idi) abstractC40275J7u;
            String stringExtra = intentA0E.getStringExtra("app_id");
            String stringExtra2 = intentA0E.getStringExtra("source_id");
            String stringExtra3 = intentA0E.getStringExtra("source_context");
            ThreadKey threadKeyA0A = (stringExtra3 == null || MJ1.THREAD != MJ1.valueOf(stringExtra3) || stringExtra2 == null || stringExtra2.length() == 0) ? null : ThreadKey.A0A(Long.parseLong(stringExtra2));
            boolean booleanExtra = intentA0E.getBooleanExtra("should_end_funnel", false);
            String stringExtra4 = intentA0E.getStringExtra("entry_point_data");
            String stringExtra5 = intentA0E.getStringExtra(Property.SYMBOL_Z_ORDER_SOURCE);
            if (stringExtra5 == null || stringExtra5.length() == 0) {
                stringExtra5 = AbstractC47194Me2.A00(C0RG.A0M);
            }
            ((HRU) AbstractC93744aC.A0c(c38984Idi.A00, 1, 101016)).DCE(activityA1Q, new GamesStartConfig(null, threadKeyA0A, null, null, null, null, null, null, null, stringExtra4, null, null, stringExtra, null, stringExtra5, null, null, null, null, null, null, booleanExtra, false));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:327:0x024f A[PHI: r3
      0x024f: PHI (r3v4 X.OYz) = (r3v1 X.OYz), (r3v5 X.OYz) binds: [B:346:0x0280, B:326:0x024d] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onActivityResult(int i, int i2, Intent intent) {
        MI7 mi7;
        InterfaceC50565OYz interfaceC50565OYz;
        InterfaceC50565OYz interfaceC50565OYz2;
        InterfaceC50565OYz interfaceC50565OYz3;
        String str;
        ArrayList<String> arrayListA0t;
        Integer num;
        String str2;
        C48215Mw4 c48215Mw4;
        MI7 mi72;
        String strA03;
        super.onActivityResult(i, i2, intent);
        NP2 np2 = this.A08;
        if (np2 != null) {
            MI7[] mi7ArrValues = MI7.values();
            int length = mi7ArrValues.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    mi72 = MI7.A0H;
                    break;
                }
                mi72 = mi7ArrValues[i3];
                if (mi72.code == i) {
                    break;
                } else {
                    i3++;
                }
            }
            if (intent == null) {
                strA03 = "";
            } else {
                StringBuilder sbA0o = AnonymousClass001.A0o(intent.toString());
                Bundle extras = intent.getExtras();
                if (extras != null) {
                    try {
                        Set<String> setKeySet = extras.keySet();
                        C24750yX.A0C(setKeySet);
                        sbA0o.append(" extras { ");
                        Iterator<String> it = setKeySet.iterator();
                        while (it.hasNext()) {
                            String strA0h = AnonymousClass001.A0h(it);
                            AbstractC44811L6q.A1S(sbA0o, strA0h);
                            sbA0o.append(extras.get(strA0h));
                            AnonymousClass001.A1G(sbA0o);
                        }
                        sbA0o.append("}");
                    } catch (Exception unused) {
                    }
                }
                strA03 = C24750yX.A03(sbA0o);
            }
            if (MI7.A0H == mi72) {
                String strA0F = AbstractC10760Rg.A0F(i, "Request code: ", " don't map to any known request. Intent: ", strA03);
                C24750yX.A0C(strA0F);
                np2.A0J("unknown_request", strA0F);
            }
            AbstractC93754aD.A14(np2.A03);
            String str3 = mi72.logTag;
            boolean zA1P = AnonymousClass001.A1P(i2, -1);
            AbstractC62122ri abstractC62122riA00 = NP2.A00(np2, "quicksilver_event_result");
            if (abstractC62122riA00 != null) {
                abstractC62122riA00.A09("event", str3);
                abstractC62122riA00.A0A(AbstractC165597oP.A00(199), zA1P);
                if (strA03.length() != 0) {
                    abstractC62122riA00.A09("event_extras", strA03);
                }
                N36 n36 = np2.A0D.A0B;
                abstractC62122riA00.A09("current_round_context", String.valueOf(n36 != null ? n36.A00() : null));
                if (NP2.A05(np2)) {
                    abstractC62122riA00.A09("current_round_context_id", n36 != null ? n36.A00 : null);
                }
                abstractC62122riA00.A03();
            }
        }
        MI7[] mi7ArrValues2 = MI7.values();
        int length2 = mi7ArrValues2.length;
        int i4 = 0;
        while (true) {
            if (i4 >= length2) {
                mi7 = MI7.A0H;
                break;
            }
            mi7 = mi7ArrValues2[i4];
            if (mi7.code == i) {
                break;
            } else {
                i4++;
            }
        }
        NH0 nh0 = this.A0E;
        JSONObject jSONObjectA15 = null;
        jSONObjectA15 = null;
        String stringExtra = null;
        jSONObjectA15 = null;
        String strA0c = nh0 != null ? AnonymousClass001.A0c(mi7, nh0.A0O) : null;
        String str4 = "gameShareMutator";
        if (i == MI7.A0C.code) {
            GAR gar = this.A0b;
            if (gar != null) {
                FbUserSession fbUserSession = this.A02;
                if (fbUserSession == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                Integer numA01 = gar.A01(getContext(), intent, fbUserSession);
                C48286Myd c48286Myd = this.A04;
                if (c48286Myd != null) {
                    c48286Myd.A00(numA01);
                    return;
                }
                C24750yX.A0O("bannerMessageUtil");
                throw C0RU.createAndThrow();
            }
            C24750yX.A0O(str4);
            throw C0RU.createAndThrow();
        }
        if (i != MI7.A03.code) {
            int i5 = MI7.A0B.code;
            if (i == i5 || i == MI7.A04.code) {
                if (i2 == 0) {
                    if (strA0c == null || (interfaceC50565OYz = this.A0L) == null) {
                        return;
                    }
                    if (this.A0F != null) {
                        jSONObjectA15 = AnonymousClass001.A15();
                    }
                } else {
                    if (intent == null) {
                        if (strA0c == null || (interfaceC50565OYz2 = this.A0L) == null) {
                            return;
                        }
                        interfaceC50565OYz2.Cmi(strA0c, "Something went wrong", OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID);
                        return;
                    }
                    if (i == i5) {
                        GAR gar2 = this.A0b;
                        if (gar2 != null) {
                            FbUserSession fbUserSession2 = this.A02;
                            if (fbUserSession2 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            gar2.A01(getContext(), intent, fbUserSession2);
                        }
                    }
                    if (strA0c == null || (interfaceC50565OYz = this.A0L) == null) {
                        return;
                    } else {
                        if (this.A0F != null) {
                        }
                    }
                }
                interfaceC50565OYz.CsM(strA0c, jSONObjectA15);
                return;
            }
            if (i != MI7.A09.code) {
                if (i == MI7.A02.code && i2 == -1) {
                    AbstractC41110JcJ.A01(requireContext(), null, AbstractC93744aC.A0k(AbstractC93744aC.A05(this), 2132023012), null);
                    return;
                }
                return;
            }
            if (intent != null && i2 == -1) {
                boolean booleanExtra = intent.getBooleanExtra("extra_group_creation_is_discoverable", false);
                if (!intent.hasExtra("extra_group_creation_is_discoverable") || (arrayListA0t = intent.getStringArrayListExtra("extra_group_creation_user_list")) == null) {
                    arrayListA0t = AnonymousClass001.A0t();
                }
                MUX mux = this.A0c;
                if (mux != null) {
                    FbUserSession fbUserSession3 = this.A02;
                    if (fbUserSession3 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    C47836Mp7 c47836Mp7 = this.A1E;
                    EZI ezi = new EZI(30);
                    C48215Mw4 c48215Mw42 = mux.A03.A09;
                    if (c48215Mw42 != null) {
                        String str5 = c48215Mw42.A0f;
                        if (!Platform.stringIsNullOrEmpty(str5)) {
                            ezi.A0A("game_id", str5);
                            ezi.A0B("participant_ids", arrayListA0t);
                            ezi.A0A("actor_id", mux.A04.A17);
                            AbstractC22354AkF.A1B(AbstractC93734aB.A0Q(GraphQlCallInput.A02, Boolean.valueOf(booleanExtra), AbstractC76793hO.A00(175)), ezi, "context_settings");
                            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                            graphQlQueryParamSetA0U.A01(ezi, "input");
                            C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C45896Lm2.class, "QuicksilverSdkContextCreateMutation", null, "input", "fbandroid", -717176883, 384, 460187075L, 460187075L, false, true));
                            mux.A01.get();
                            C1OB c1obA02 = C1O9.A02(fbUserSession3);
                            AbstractC36438HSt.A1N(c99824lLA02);
                            C1E6.A0C(mux.A00, new C49924O4j(mux, c47836Mp7, strA0c, 3), c1obA02.A04(c99824lLA02));
                            return;
                        }
                    }
                    throw AnonymousClass001.A0P(AbstractC36434HSp.A00(231));
                }
                str4 = "gameContextInfoCreator";
            } else if (strA0c != null && (interfaceC50565OYz3 = this.A0L) != null) {
                str = "Player dismissed contact picker ";
                interfaceC50565OYz3.Cmi(strA0c, str, "USER_INPUT");
            }
            C24750yX.A0O(str4);
            throw C0RU.createAndThrow();
        }
        if (i2 != 0) {
            if (intent != null) {
                if (intent.getBooleanExtra("extra_contact_picker_match_making_entry", false)) {
                    C273418w.A07(this.A0j).A06(new M0B(this, getString(2132031304), getString(2132031302), getString(2132031303), getString(2132031301), getString(2132031299), getString(2132031298), getString(2132031297), getString(2132031300), true, true));
                    if (strA0c == null || (interfaceC50565OYz = this.A0L) == null) {
                        return;
                    }
                    NQ6 nq6 = this.A0F;
                    if (nq6 != null) {
                        jSONObjectA15 = nq6.A0E();
                    }
                    interfaceC50565OYz.CsM(strA0c, jSONObjectA15);
                    return;
                }
                stringExtra = intent.getStringExtra("challenge_creation_thread_id");
            }
            C48286Myd c48286Myd2 = this.A04;
            if (c48286Myd2 != null) {
                if (stringExtra == null || stringExtra.length() == 0) {
                    NP2 np22 = this.A08;
                    if (np22 != null) {
                        np22.A0J("challenge_creation_no_thread_id", "No thread id returned from activity result");
                    }
                    num = C0RG.A1O;
                } else {
                    MRM mrm = new MRM();
                    mrm.A01 = stringExtra;
                    mrm.A00 = stringExtra;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    MI4 mi4 = MI4.A05;
                    NH0 nh02 = this.A0E;
                    if (nh02 == null || (c48215Mw4 = nh02.A09) == null || (str2 = c48215Mw4.A0f) == null) {
                        str2 = "";
                    }
                    C48382N1l c48382N1l = this.A0D;
                    if (c48382N1l == null) {
                        C24750yX.A0O("gameContextInfoFetcher");
                        throw C0RU.createAndThrow();
                    }
                    FbUserSession fbUserSession4 = this.A02;
                    if (fbUserSession4 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    N00 n00 = new N00();
                    n00.A01 = stringExtra;
                    n00.A00(MJ1.THREAD);
                    c48382N1l.A00(fbUserSession4, new C49785Nyo(this, mrm, mi4, strA0c), new N36(n00), str2);
                    num = C0RG.A1G;
                }
                c48286Myd2.A00(num);
            }
            C24750yX.A0O("bannerMessageUtil");
            throw C0RU.createAndThrow();
        }
        if (strA0c == null) {
            return;
        }
        interfaceC50565OYz3 = this.A0L;
        if (interfaceC50565OYz3 != null) {
            str = "The player dismissed the dialog";
            interfaceC50565OYz3.Cmi(strA0c, str, "USER_INPUT");
        }
        NH0 nh03 = this.A0E;
        if (nh03 != null) {
            nh03.A0O.remove(mi7);
        }
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        C24750yX.A0G(context, 0);
        super.onAttach(context);
        this.A02 = C18P.A0L(this);
        this.A0Y = ECI.A0G();
        this.A0I = (AbstractC40275J7u) C28231Dh.A01(context, 115100);
        this.A06 = (C47355Mgk) AbstractC272018e.A05(132793);
        this.A0P = (C47367Mgw) AbstractC272018e.A05(132819);
        this.A0a = (HTL) AbstractC272018e.A05(498);
        this.A0H = (C47362Mgr) AbstractC272018e.A05(115311);
        this.A08 = (NP2) C28231Dh.A01(context, 132782);
        this.A0K = (C41721JmR) C28231Dh.A01(context, 132680);
        this.A0d = (C40340JAj) C28231Dh.A01(context, 115637);
        this.A0M = (JUP) C28231Dh.A01(context, 115220);
        this.A0E = ((C47838Mp9) C273418w.A0D(this.A0s)).A00;
        this.A0C = (C41880Jr0) AbstractC272018e.A07(context, 114841);
        this.A04 = (C48286Myd) AbstractC272018e.A07(context, 132788);
        this.A07 = (NFN) AbstractC272018e.A07(context, 132794);
        this.A0b = (GAR) AbstractC272018e.A07(context, 132791);
        this.A09 = (C46900MVl) AbstractC272018e.A07(context, 132810);
        this.A0B = (MUW) AbstractC272018e.A07(context, 132813);
        this.A0Q = (C48738NPt) AbstractC272018e.A07(context, 132820);
        this.A0D = (C48382N1l) AbstractC272018e.A05(132799);
        this.A0A = (MY8) AbstractC272018e.A07(context, 132677);
        this.A0J = (C46938MXc) AbstractC272018e.A07(context, 132691);
        this.A0c = (MUX) AbstractC272018e.A07(context, 132807);
        this.A0Z = (C47151MdE) AbstractC272018e.A07(context, 132817);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ViewGroup viewGroup2;
        int i;
        Context applicationContext;
        C48215Mw4 c48215Mw4;
        EnumC25981CMb enumC25981CMb;
        int iOrdinal;
        ViewGroup viewGroup3;
        C48410N3t c48410N3t;
        NQ6 nq6;
        C48215Mw4 c48215Mw42;
        int iA02 = C0DX.A02(-1427300443);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e069b, viewGroup, false);
        C24750yX.A0K(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup4 = (ViewGroup) viewInflate;
        this.A01 = viewGroup4;
        View rootView = viewGroup4 != null ? viewGroup4.getRootView() : null;
        C24750yX.A0K(rootView, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup5 = (ViewGroup) rootView;
        NH0 nh0 = this.A0E;
        QuicksilverIntentExtras quicksilverIntentExtras = nh0 != null ? nh0.A0A : null;
        String str = quicksilverIntentExtras != null ? quicksilverIntentExtras.A0F : null;
        int i2 = quicksilverIntentExtras != null ? quicksilverIntentExtras.A00 : 0;
        FbUserSession fbUserSessionA08 = C1BN.A08(AbstractC165617oR.A0l(this, 65552));
        try {
            applicationContext = requireContext().getApplicationContext();
        } catch (Exception unused) {
            C273418w.A0G(this.A0y);
            C1BN.A09();
            A09(this, C18N.A1X(C1CO.A08(), 36320429597016433L) ? ND4.A00((ND4) C273418w.A0D(this.A0q)) : NCS.A00((NCS) C273418w.A0D(this.A0p)), true);
            viewGroup2 = this.A01;
            i = 863037888;
        }
        if (applicationContext == null) {
            IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
            C0DX.A08(-2140405881, iA02);
            throw illegalStateExceptionA0O;
        }
        Context contextRequireContext = requireContext();
        M17 m17 = new M17(applicationContext, null, 0);
        m17.A0B = C27791Ba.A00(contextRequireContext, 132782);
        m17.A0A = AbstractC165607oQ.A0P();
        m17.A07 = C27791Ba.A00(contextRequireContext, 132801);
        m17.A08 = C27791Ba.A00(contextRequireContext, 132790);
        m17.A09 = AbstractC44813L6s.A0G();
        m17.A04 = AbstractC93734aB.A0W();
        m17.A0D = C273318u.A00(164299);
        m17.A06 = C273518x.A00(101314);
        m17.A05 = C273518x.A00(66262);
        m17.A0C = C273318u.A00(32928);
        NH0 nh02 = ((C47838Mp9) C273418w.A0D(m17.A07)).A00;
        C24750yX.A0C(nh02);
        m17.A0E = nh02;
        C21210rH c21210rH = new C21210rH();
        c21210rH.A02();
        ((SecureWebView) m17).A01 = c21210rH.A01();
        m17.A03 = contextRequireContext;
        if ((contextRequireContext.getApplicationInfo().flags & 2) != 0 || ((c48215Mw42 = m17.A0E.A09) != null && c48215Mw42.A0y)) {
            WebView.setWebContentsDebuggingEnabled(true);
        }
        m17.setFocusable(true);
        m17.setFocusableInTouchMode(true);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0L = m17;
        Nz9 nz9 = new Nz9(fbUserSessionA08, this);
        if (!m17.A0F) {
            M1D m1d = new M1D(m17);
            ((C21370rX) m1d).A00 = true;
            m17.A06(m1d);
            C47845MpG c47845MpG = new C47845MpG(m17);
            LT8 lt8A00 = ((C48285Myc) C273418w.A0D(m17.A08)).A00();
            NP2 np2 = (NP2) C273418w.A0D(m17.A0B);
            NH0 nh03 = m17.A0E;
            C273418w.A0G(m17.A09);
            NzA nzA = new NzA(lt8A00, np2, nh03, nz9, c47845MpG, m17);
            NP2 np22 = (NP2) C273418w.A0D(m17.A0B);
            C273418w.A0G(m17.A09);
            int iA0A = AbstractC165627oS.A0A(np22, nh03, 2);
            C46951MXt c46951MXt = new C46951MXt();
            ImmutableMap.Builder builder = new ImmutableMap.Builder(4);
            A0E(nzA, builder, QuicksilverClientControlledMessageEnum.A0I.toString(), 10);
            A0E(nzA, builder, QuicksilverClientControlledMessageEnum.A0L.toString(), 20);
            A0E(nzA, builder, QuicksilverClientControlledMessageEnum.A0G.toString(), 21);
            A0E(nzA, builder, QuicksilverClientControlledMessageEnum.A0H.toString(), 22);
            A0E(nzA, builder, QuicksilverClientControlledMessageEnum.A0K.toString(), 23);
            A0E(nzA, builder, QuicksilverClientControlledMessageEnum.A0J.toString(), 24);
            A0E(nzA, builder, QuicksilverClientControlledMessageEnum.A0E.toString(), 25);
            A0E(nzA, builder, QuicksilverClientControlledMessageEnum.A0C.toString(), 26);
            A0E(nzA, builder, QuicksilverClientControlledMessageEnum.A0Q.toString(), 27);
            A0E(nzA, builder, QuicksilverClientControlledMessageEnum.A0N.toString(), 0);
            A0E(nzA, builder, QuicksilverClientControlledMessageEnum.A0S.toString(), 1);
            A0E(nzA, builder, QuicksilverClientControlledMessageEnum.A0B.toString(), 2);
            A0E(nzA, builder, QuicksilverClientControlledMessageEnum.A0R.toString(), iA0A);
            A0E(nzA, builder, QuicksilverClientControlledMessageEnum.A03.toString(), 4);
            A0E(nzA, builder, QuicksilverClientControlledMessageEnum.A06.toString(), 5);
            A0E(nzA, builder, QuicksilverClientControlledMessageEnum.A04.toString(), 6);
            A0E(nzA, builder, QuicksilverClientControlledMessageEnum.A08.toString(), 7);
            A0E(nzA, builder, QuicksilverClientControlledMessageEnum.A0D.toString(), 8);
            A0E(nzA, builder, QuicksilverClientControlledMessageEnum.A05.toString(), 9);
            A0E(nzA, builder, QuicksilverClientControlledMessageEnum.A02.toString(), 11);
            A0E(nzA, builder, QuicksilverClientControlledMessageEnum.A0F.toString(), 12);
            A0E(nzA, builder, QuicksilverClientControlledMessageEnum.A0O.toString(), 13);
            A0E(nzA, builder, QuicksilverClientControlledMessageEnum.A0U.toString(), 14);
            A0E(nzA, builder, QuicksilverClientControlledMessageEnum.A0T.toString(), 15);
            A0E(nzA, builder, QuicksilverClientControlledMessageEnum.A0M.toString(), 16);
            A0E(nzA, builder, QuicksilverClientControlledMessageEnum.A0P.toString(), 17);
            A0E(nzA, builder, QuicksilverClientControlledMessageEnum.A0A.toString(), 18);
            A0E(nzA, builder, QuicksilverClientControlledMessageEnum.A07.toString(), 19);
            c46951MXt.A03 = AbstractC93744aC.A0R(builder);
            ImmutableMap.Builder builder2 = new ImmutableMap.Builder(4);
            A0E(nzA, builder2, QuicksilverServerControlledMessageEnum.A00(C0RG.A0C), 38);
            A0E(nzA, builder2, QuicksilverServerControlledMessageEnum.A00(C0RG.A0N), 40);
            A0E(nzA, builder2, QuicksilverServerControlledMessageEnum.A00(C0RG.A0Y), 41);
            A0E(nzA, builder2, QuicksilverServerControlledMessageEnum.A00(C0RG.A0j), 42);
            A0E(nzA, builder2, QuicksilverServerControlledMessageEnum.A00(C0RG.A0u), 43);
            A0E(nzA, builder2, QuicksilverServerControlledMessageEnum.A00(C0RG.A15), 44);
            A0E(nzA, builder2, QuicksilverServerControlledMessageEnum.A00(C0RG.A1G), 45);
            A0E(nzA, builder2, QuicksilverServerControlledMessageEnum.A00(C0RG.A00), 46);
            A0E(nzA, builder2, QuicksilverServerControlledMessageEnum.A00(C0RG.A1O), 47);
            A0E(nzA, builder2, QuicksilverServerControlledMessageEnum.A00(C0RG.A02), 28);
            A0E(nzA, builder2, QuicksilverServerControlledMessageEnum.A00(C0RG.A03), 29);
            A0E(nzA, builder2, QuicksilverServerControlledMessageEnum.A00(C0RG.A04), 30);
            A0E(nzA, builder2, QuicksilverServerControlledMessageEnum.A00(C0RG.A05), 31);
            A0E(nzA, builder2, QuicksilverServerControlledMessageEnum.A00(C0RG.A06), 32);
            A0E(nzA, builder2, QuicksilverServerControlledMessageEnum.A00(C0RG.A07), 33);
            A0E(nzA, builder2, QuicksilverServerControlledMessageEnum.A00(C0RG.A08), 34);
            A0E(nzA, builder2, QuicksilverServerControlledMessageEnum.A00(C0RG.A09), 35);
            A0E(nzA, builder2, QuicksilverServerControlledMessageEnum.A00(C0RG.A0A), 36);
            A0E(nzA, builder2, QuicksilverServerControlledMessageEnum.A00(C0RG.A0B), 37);
            A0E(nzA, builder2, QuicksilverServerControlledMessageEnum.A00(C0RG.A0D), 39);
            c46951MXt.A04 = AbstractC93744aC.A0R(builder2);
            c46951MXt.A02 = nzA;
            c46951MXt.A00 = np22;
            c46951MXt.A01 = nh03;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            m17.addJavascriptInterface(c46951MXt, "QuicksilverAndroid");
            m17.setRendererPriorityPolicy(1, false);
            CookieManager.getInstance().setAcceptThirdPartyCookies(m17, true);
            m17.getSettings().setCacheMode(-1);
            m17.getSettings().setJavaScriptEnabled(true);
            C273418w.A0G(m17.A0D);
            m17.getSettings().setDomStorageEnabled(true);
            m17.getSettings().setMinimumFontSize(1);
            m17.getSettings().setMinimumLogicalFontSize(1);
            m17.getSettings().setMediaPlaybackRequiresUserGesture(false);
            m17.getSettings().setSupportZoom(true);
        }
        if (str != null && i2 != 0 && 2 != i2) {
            HashMap mapA0w = AnonymousClass001.A0w();
            C273418w.A0G(this.A0y);
            mapA0w.put("is_native_player_enabled", String.valueOf(C18N.A1X(ECJ.A0S(), 2342155583311975712L)));
            AbstractC44810L6p.A1M("game_type", mapA0w, i2);
            String str2 = quicksilverIntentExtras.A0M;
            if (str2 == null) {
                str2 = "";
            }
            mapA0w.put("game_source", str2);
            String str3 = quicksilverIntentExtras.A0B;
            mapA0w.put("game_entrypoint_data", str3 != null ? str3 : "");
        }
        InterfaceC50565OYz interfaceC50565OYz = this.A0L;
        if (interfaceC50565OYz != null) {
            interfaceC50565OYz.setOnTouchListener(new ViewOnTouchListenerC48824Nbb(this, 1));
        }
        if (i2 == 2) {
            ViewGroup viewGroup6 = this.A01;
            ViewTreeObserver viewTreeObserver = viewGroup6 != null ? viewGroup6.getViewTreeObserver() : null;
            if (viewTreeObserver != null) {
                viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC48831Nbi(this, 6));
            }
        } else {
            viewGroup5.addView((View) this.A0L, new RelativeLayout.LayoutParams(-1, -1));
        }
        InterfaceC50565OYz interfaceC50565OYz2 = this.A0L;
        if (interfaceC50565OYz2 != null && (nq6 = this.A0F) != null) {
            nq6.A0F = interfaceC50565OYz2;
        }
        ((N1m) C273418w.A0D(this.A19)).A00 = this.A0L;
        FbUserSession fbUserSessionA0A = AbstractC44810L6p.A0A(AbstractC165617oR.A0l(this, 65552));
        if (getContext() != null) {
            if (this.A06 != null) {
                Context context = getContext();
                if (context == null) {
                    throw C18N.A0j();
                }
                c48410N3t = new C48410N3t(fbUserSessionA0A, context);
            } else {
                c48410N3t = null;
            }
            this.A05 = c48410N3t;
        }
        C48410N3t c48410N3t2 = this.A05;
        if (c48410N3t2 != null) {
            c48410N3t2.A05(new C49773Nyc(fbUserSessionA0A, this));
        }
        ViewGroup viewGroup7 = this.A01;
        if (viewGroup7 != null) {
            C48410N3t c48410N3t3 = this.A05;
            A02(c48410N3t3 != null ? c48410N3t3.A05 : null, viewGroup7, new RelativeLayout.LayoutParams(-1, -1), this);
        }
        C0M4 c0m4 = this.A0r.A00;
        if (c0m4.get() != null && (viewGroup3 = this.A01) != null) {
            A02(((N11) c0m4.get()).A07, viewGroup3, new RelativeLayout.LayoutParams(-1, -1), this);
        }
        CallerContext callerContext = C45008LJq.A05;
        C45008LJq c45008LJq = new C45008LJq(getContext());
        if (this.A0P != null) {
            this.A0O = this.A0P != null ? new C48201Mvq(AbstractC44810L6p.A0A(AbstractC165617oR.A0l(this, 65552)), c45008LJq) : null;
        }
        ViewGroup viewGroup8 = this.A01;
        if (viewGroup8 != null) {
            A02(c45008LJq, viewGroup8, new RelativeLayout.LayoutParams(-1, -1), this);
        }
        A03(this);
        C46900MVl c46900MVl = this.A09;
        if (c46900MVl == null) {
            C24750yX.A0O("_quicksilverBannerController");
            throw C0RU.createAndThrow();
        }
        C40261pM c40261pMA0L = c46900MVl.A01.A0L(viewGroup5.getContext(), fbUserSessionA08, C0RG.A0N);
        c46900MVl.A07 = c40261pMA0L;
        ImmutableSet immutableSetA03 = ImmutableSet.A03(c40261pMA0L, c46900MVl.A05.get());
        C0M4 c0m42 = c46900MVl.A03;
        ((C40191pC) c0m42.get()).A06((AnonymousClass448) c46900MVl.A04.get(), immutableSetA03);
        viewGroup5.requireViewById(R.id._name_removed__res_0x7f0b0203).bringToFront();
        viewGroup5.invalidate();
        ((C40191pC) c0m42.get()).A01 = viewGroup5;
        this.A0g = true;
        JUP jup = this.A0M;
        if (jup != null) {
            View viewFindViewById = requireActivity().findViewById(R.id._name_removed__res_0x7f0b127d);
            Context context2 = getContext();
            jup.A02 = viewFindViewById;
            jup.A00 = context2;
            jup.A08 = new ConcurrentLinkedQueue();
        }
        if (C18N.A1X(new C27190CqL(fbUserSessionA08).A01, 72343166414038664L)) {
            NH0 nh04 = this.A0E;
            Integer num = (nh04 == null || (c48215Mw4 = nh04.A09) == null || (enumC25981CMb = c48215Mw4.A09) == null || (iOrdinal = enumC25981CMb.ordinal()) == 2 || iOrdinal != 1) ? C0RG.A00 : C0RG.A01;
            ViewGroup viewGroup9 = this.A01;
            LithoView lithoView = new LithoView(AbstractC22352AkD.A0L(requireContext()));
            FbUserSession fbUserSession = this.A02;
            C24750yX.A0G(fbUserSession, 1);
            C195399Jm c195399Jm = new C195399Jm();
            c195399Jm.A00 = fbUserSession;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            if (viewGroup9 != null) {
                lithoView.A10(c195399Jm);
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(400, 400);
                if (num.intValue() != 0) {
                    layoutParams.addRule(12);
                    layoutParams.addRule(20);
                    layoutParams.setMargins(-7, 0, 0, 15);
                } else {
                    layoutParams.addRule(10);
                    layoutParams.addRule(20);
                    layoutParams.setMargins(15, 15, 0, 0);
                }
                A02(lithoView, viewGroup9, layoutParams, this);
            }
        }
        viewGroup2 = this.A01;
        i = -1869383414;
        C0DX.A08(i, iA02);
        return viewGroup2;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        InterfaceC50558OYn interfaceC50558OYn;
        int iA02 = C0DX.A02(2106952664);
        Fragment fragmentA0X = this.mFragmentManager.A0X(R.id._name_removed__res_0x7f0b0935);
        Fragment fragmentA0X2 = this.mFragmentManager.A0X(R.id._name_removed__res_0x7f0b0fce);
        if (fragmentA0X != null) {
            C0A7 c0a7A0F = ECF.A0F(this.mFragmentManager);
            c0a7A0F.A0L(fragmentA0X);
            c0a7A0F.A07();
        }
        if (fragmentA0X2 != null) {
            C0A7 c0a7A0F2 = ECF.A0F(this.mFragmentManager);
            c0a7A0F2.A0L(fragmentA0X2);
            c0a7A0F2.A07();
        }
        C48738NPt c48738NPt = this.A0Q;
        if (c48738NPt == null) {
            C24750yX.A0O("matchPlayerController");
            throw C0RU.createAndThrow();
        }
        FbUserSession fbUserSession = this.A02;
        if (fbUserSession == null) {
            IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
            C0DX.A08(-1570817342, iA02);
            throw illegalStateExceptionA0O;
        }
        c48738NPt.A0A(fbUserSession);
        this.A0h = false;
        Runnable runnable = this.A0e;
        Handler handler = this.A0X;
        if (handler != null && runnable != null) {
            handler.removeCallbacks(runnable);
            this.A0X = null;
        }
        if (((C48352Mzq) C273418w.A0D(this.A13)).A00 && (interfaceC50558OYn = (InterfaceC50558OYn) C273418w.A0D(this.A12)) != null) {
            interfaceC50558OYn.destroy();
        }
        C273418w.A0G(this.A0y);
        C1BN.A09();
        if (C18N.A1X(C1CO.A08(), 36320429596688748L)) {
            MRI mri = (MRI) C273418w.A0D(this.A16);
            C118805ie c118805ie = mri.A01;
            if (c118805ie != null) {
                c118805ie.A00();
            }
            mri.A01 = null;
        }
        super.onDestroy();
        C0DX.A08(-2133275348, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        IllegalStateException illegalStateExceptionA0P;
        int i;
        MZ2 mz2;
        NMD nmd;
        int iA02 = C0DX.A02(591973242);
        C48738NPt c48738NPt = this.A0Q;
        if (c48738NPt == null) {
            C24750yX.A0O("matchPlayerController");
            throw C0RU.createAndThrow();
        }
        FbUserSession fbUserSession = this.A02;
        if (fbUserSession != null) {
            c48738NPt.A0A(fbUserSession);
            NP2 np2 = this.A08;
            if (np2 != null) {
                np2.A09();
            }
            NQ6 nq6 = this.A0F;
            if (nq6 != null) {
                nq6.A0H(null);
            }
            C41911Jra c41911Jra = (C41911Jra) C273418w.A0D(this.A0u);
            if (c41911Jra != null) {
                FbUserSession fbUserSession2 = this.A02;
                if (fbUserSession2 != null) {
                    c41911Jra.A03(fbUserSession2);
                } else {
                    illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                    i = 770442926;
                }
            }
            NH0 nh0 = this.A0E;
            if (nh0 != null) {
                NH0.A00(nh0);
                nh0.A0A = null;
                nh0.A07 = null;
                nh0.A06 = null;
            }
            ((QuicksilverScreenshotDetector) C273418w.A0D(this.A18)).A00.clear();
            super.onDestroyView();
            this.A0W = true;
            InterfaceC50565OYz interfaceC50565OYz = this.A0L;
            if (interfaceC50565OYz != null) {
                interfaceC50565OYz.destroy();
            }
            NQ6 nq62 = this.A0F;
            if (nq62 != null) {
                ScheduledFuture scheduledFuture = nq62.A0S;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(true);
                }
                ScheduledExecutorService scheduledExecutorService = nq62.A0R;
                if (scheduledExecutorService != null) {
                    scheduledExecutorService.shutdown();
                }
                nq62.A0W = false;
                nq62.A0U = false;
            }
            this.A03 = null;
            this.A0R = null;
            ((C104794vW) ((C48407N3n) C273418w.A0D(this.A0z)).A05.get()).onDestroy();
            C48410N3t c48410N3t = this.A05;
            if (c48410N3t != null && (nmd = c48410N3t.A01) != null) {
                NMD.A02(nmd);
                nmd.A01 = null;
            }
            Context context = getContext();
            if (context != null && (mz2 = (MZ2) C28231Dh.A01(context, 132800)) != null) {
                mz2.A06 = null;
                mz2.A05 = null;
                mz2.A04 = null;
            }
            C0DX.A08(-444492471, iA02);
            return;
        }
        illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
        i = -361492914;
        C0DX.A08(i, iA02);
        throw illegalStateExceptionA0P;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(1622620112);
        A1Z(MI0.A02);
        C0DX.A08(1858243395, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(230190855);
        super.onResume();
        A1a(MI0.A02);
        C0DX.A08(-293541351, iA02);
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01c3  */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onSaveInstanceState(Bundle bundle) {
        QuicksilverIntentExtras quicksilverIntentExtras;
        N36 n36;
        String str;
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        NH0 nh0 = this.A0E;
        String str2 = null;
        if (nh0 != null) {
            C48215Mw4 c48215Mw4 = nh0.A09;
            quicksilverIntentExtras = nh0.A0A;
            n36 = nh0.A0B;
            if (c48215Mw4 != null) {
                str = c48215Mw4.A0f;
                bundle.putString("game_id", str);
                bundle.putString("game_name", c48215Mw4.A0g);
                bundle.putSerializable("game_orientation", c48215Mw4.A09);
                bundle.putString("splash_uri", c48215Mw4.A0o);
                bundle.putString("splash_portrait_uri", c48215Mw4.A0n);
                bundle.putString("loading_avatar_anim_uri", c48215Mw4.A0k);
                bundle.putString("avatar_anim_uri", c48215Mw4.A0X);
                bundle.putString("game_uri", c48215Mw4.A0h);
                bundle.putString("icon_uri", c48215Mw4.A0i);
                bundle.putString("game_detailed_desc", c48215Mw4.A0e);
                bundle.putParcelable("banner_uri", c48215Mw4.A08);
                bundle.putString("privacy_desc", c48215Mw4.A0l);
                ImmutableList immutableList = c48215Mw4.A0N;
                bundle.putStringArrayList("permission_list", immutableList == null ? null : AnonymousClass001.A0v(immutableList));
                bundle.putString("social_context", c48215Mw4.A0m);
                bundle.putInt("play_button_resource", c48215Mw4.A07);
                bundle.putBoolean("is_sandboxed_mua", c48215Mw4.A0x);
                bundle.putBoolean("payments_enabled", c48215Mw4.A0w);
                bundle.putString("ig_bot_subscription_desc", c48215Mw4.A0j);
                ImmutableList immutableList2 = c48215Mw4.A0R;
                bundle.putStringArrayList("supported_apis", immutableList2 == null ? null : AnonymousClass001.A0v(immutableList2));
                bundle.putBoolean("is_user_dev", c48215Mw4.A0y);
                bundle.putSerializable("pre_game_start_supported_apis", c48215Mw4.A0V);
                C47842MpD c47842MpD = c48215Mw4.A0H;
                bundle.putBoolean(AbstractC50862Ofx.A00(34), c47842MpD == null ? false : c47842MpD.A00);
                bundle.putString("developer_name", c48215Mw4.A0b);
                bundle.putString("developer_privacy_notice", c48215Mw4.A0c);
                bundle.putString("developer_privacy_url", c48215Mw4.A0d);
                bundle.putBoolean("is_cloud_gaming", c48215Mw4.A0u);
                bundle.putInt("game_type", c48215Mw4.A05);
                bundle.putInt("instance_id", c48215Mw4.A06);
                ImmutableList immutableList3 = c48215Mw4.A0J;
                bundle.putParcelableArrayList("cloud_gaming_feature_enabled_list", immutableList3 == null ? null : AnonymousClass001.A0v(immutableList3));
                bundle.putBoolean("show_create_shortcut_dialog_on_launch", c48215Mw4.A12);
                bundle.putString("cloud_gaming_native_player_js_sdk_uri", c48215Mw4.A0a);
                bundle.putBoolean("should_use_new_cloud_tos", c48215Mw4.A11);
                bundle.putString("cloud_gaming_login_tos_uri", c48215Mw4.A0Z);
                bundle.putBoolean("is_cloud_game_tosed", c48215Mw4.A0t);
                bundle.putInt("cloud_game_latency_excellent_threshold", c48215Mw4.A01);
                bundle.putInt("cloud_game_latency_good_threshold", c48215Mw4.A02);
                bundle.putInt("cloud_game_latency_moderate_threshold", c48215Mw4.A03);
                bundle.putInt("cloud_game_latency_poor_threshold", c48215Mw4.A04);
                bundle.putBoolean("cloud_game_location_check_result", c48215Mw4.A0q);
                bundle.putBoolean("disable_gaming_redirect", c48215Mw4.A0s);
                ImmutableList immutableList4 = c48215Mw4.A0L;
                bundle.putParcelableArrayList("gredos_virtual_gamepad", immutableList4 == null ? null : AnonymousClass001.A0v(immutableList4));
                bundle.putInt("cloud_game_active_warning_timeout", c48215Mw4.A00);
                bundle.putString("cloud_game_id", c48215Mw4.A0Y);
                bundle.putBoolean("cloud_game_use_sdk_debug_print", c48215Mw4.A0r);
                bundle.putBoolean("can_defer_tos", c48215Mw4.A0p);
                ImmutableList immutableList5 = c48215Mw4.A0K;
                bundle.putStringArrayList("deferred_tos_allowed_sdk_versions", immutableList5 == null ? null : AnonymousClass001.A0v(immutableList5));
                ImmutableList immutableList6 = c48215Mw4.A0P;
                bundle.putStringArrayList("param_pre_tos_api_message_allow_list", immutableList6 == null ? null : AnonymousClass001.A0v(immutableList6));
                ImmutableList immutableList7 = c48215Mw4.A0Q;
                bundle.putStringArrayList("param_pre_tos_api_pass_through_allow_list", immutableList7 == null ? null : AnonymousClass001.A0v(immutableList7));
                ImmutableList immutableList8 = c48215Mw4.A0O;
                bundle.putStringArrayList("param_pre_tos_api_generic_dialog_allow_list", immutableList8 == null ? null : AnonymousClass001.A0v(immutableList8));
                ImmutableList immutableList9 = c48215Mw4.A0M;
                bundle.putStringArrayList("param_nt_generic_dialogs", immutableList9 == null ? null : AnonymousClass001.A0v(immutableList9));
                ImmutableList immutableList10 = c48215Mw4.A0I;
                bundle.putStringArrayList("param_blocked_view_type_interruption_list", immutableList10 != null ? AnonymousClass001.A0v(immutableList10) : null);
                Integer num = c48215Mw4.A0W;
                bundle.putInt("param_load_retry_threshold_msecs", num != null ? num.intValue() : -1);
            } else if (quicksilverIntentExtras != null) {
                str = quicksilverIntentExtras.A0F;
            }
            if (n36 == null) {
                str2 = n36.A00;
            } else if (quicksilverIntentExtras != null) {
                str2 = quicksilverIntentExtras.A08;
            }
            bundle.putString("state_game_id", str);
            bundle.putString("state_context_id", str2);
            bundle.putParcelable("param_intent_extras", quicksilverIntentExtras);
        }
        quicksilverIntentExtras = null;
        n36 = null;
        str = null;
        if (n36 == null) {
        }
        bundle.putString("state_game_id", str);
        bundle.putString("state_context_id", str2);
        bundle.putParcelable("param_intent_extras", quicksilverIntentExtras);
    }
}
