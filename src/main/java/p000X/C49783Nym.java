package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mobileconfig.init.MobileConfigSessionlessInit;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.quicksilver.QuicksilverActivity;
import com.facebook.quicksilver.webviewservice.QuicksilverWebviewService;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import java.util.Queue;
import redex.C$StoreFenceHelper;

/* renamed from: X.Nym, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49783Nym implements OWw {

    /* renamed from: $t */
    public final int f2956$t;
    public final Object A00;

    public C49783Nym(Object obj, int i) {
        this.f2956$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:86:0x014e A[PHI: r5
      0x014e: PHI (r5v7 X.3kB) = (r5v6 X.3kB), (r5v8 X.3kB) binds: [B:83:0x0149, B:85:0x014c] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.OWw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CXz(N2X n2x) throws Resources.NotFoundException {
        C47970MrL c47970MrL;
        Context context;
        Context context2;
        C38387IJk c38387IJkA05;
        C48410N3t c48410N3t;
        switch (this.f2956$t) {
            case 0:
                LT8 lt8 = (LT8) this.A00;
                FragmentActivity activity = lt8.getActivity();
                if (activity == null || activity.isFinishing()) {
                    return;
                }
                NH0 nh0 = lt8.A0E;
                if (nh0 != null) {
                    nh0.A06(n2x);
                }
                N36 n36 = n2x.A03;
                if (n36 != null && n36.A00() == MJ1.THREAD) {
                    C273418w.A0G(lt8.A0y);
                    boolean zA04 = NPR.A04();
                    JUP jup = lt8.A0M;
                    if (zA04) {
                        if (jup != null) {
                            FbUserSession fbUserSession = lt8.A02;
                            if (fbUserSession == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            Uri uriA04 = null;
                            C36571hz c36571hz = (C36571hz) C1C7.A02(null, fbUserSession, 67147);
                            User user = jup.A06;
                            c36571hz.A0Q(user);
                            String str = n2x.A09;
                            if (str != null && str.length() != 0) {
                                uriA04 = C0C4.A04(str);
                            }
                            ImmutableList.Builder builder = ImmutableList.builder();
                            ImmutableList immutableList = n2x.A04;
                            if (immutableList != null) {
                                C4GG c4ggA0e = C18N.A0e(immutableList);
                                int i = 0;
                                while (c4ggA0e.hasNext()) {
                                    String strA0h = AnonymousClass001.A0h(c4ggA0e);
                                    if (!C24750yX.areEqual(strA0h, user.A17)) {
                                        builder.add((Object) C18N.A0a(strA0h));
                                        i++;
                                        if (i == 3) {
                                        }
                                    }
                                }
                            }
                            ImmutableList immutableListA01 = C1C4.A01(builder);
                            if (uriA04 != null || C0DB.A00(immutableListA01)) {
                                c36571hz.A0F(uriA04, immutableListA01);
                            }
                        }
                        String strA0l = AbstractC93744aC.A0l(AbstractC93744aC.A05(lt8), n2x.A0A, 2132031295);
                        C24750yX.A0C(strA0l);
                        JUP jup2 = lt8.A0M;
                        if (jup2 != null) {
                            FbUserSession fbUserSession2 = lt8.A02;
                            if (fbUserSession2 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            Uri uriA042 = null;
                            C36571hz c36571hz2 = (C36571hz) C1C7.A02(null, fbUserSession2, 67147);
                            User user2 = jup2.A06;
                            InterfaceC78183kB interfaceC78183kBA0Q = c36571hz2.A0Q(user2);
                            String str2 = n2x.A09;
                            if (str2 != null && str2.length() != 0) {
                                uriA042 = C0C4.A04(str2);
                            }
                            ImmutableList.Builder builder2 = ImmutableList.builder();
                            ImmutableList immutableList2 = n2x.A04;
                            if (immutableList2 != null) {
                                C4GG c4ggA0e2 = C18N.A0e(immutableList2);
                                int i2 = 0;
                                while (c4ggA0e2.hasNext()) {
                                    String strA0h2 = AnonymousClass001.A0h(c4ggA0e2);
                                    if (!C24750yX.areEqual(strA0h2, user2.A17)) {
                                        builder2.add((Object) C18N.A0a(strA0h2));
                                        i2++;
                                        if (i2 == 3) {
                                        }
                                    }
                                }
                            }
                            ImmutableList immutableListA012 = C1C4.A01(builder2);
                            C51332Ox c51332OxA0F = (uriA042 != null || C0DB.A00(immutableListA012)) ? c36571hz2.A0F(uriA042, immutableListA012) : null;
                            if (interfaceC78183kBA0Q == null) {
                                interfaceC78183kBA0Q = c51332OxA0F;
                                if (c51332OxA0F != null) {
                                    LT8.A0A(lt8, interfaceC78183kBA0Q, strA0l);
                                }
                            }
                        }
                    } else if (jup != null) {
                        FbUserSession fbUserSession3 = lt8.A02;
                        if (fbUserSession3 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        String str3 = n2x.A0A;
                        if (str3 != null && str3.length() != 0) {
                            User user3 = jup.A06;
                            if (!str3.equals(user3.A0a.displayName) && (context = jup.A00) != null) {
                                String strA0l2 = AbstractC93744aC.A0l(context.getResources(), str3, 2132031295);
                                C24750yX.A0C(strA0l2);
                                Uri uriA043 = null;
                                C36571hz c36571hz3 = (C36571hz) C1C7.A02(null, fbUserSession3, 67147);
                                InterfaceC78183kB interfaceC78183kBA0Q2 = c36571hz3.A0Q(user3);
                                String str4 = n2x.A09;
                                if (str4 != null && str4.length() != 0) {
                                    uriA043 = C0C4.A04(str4);
                                }
                                ImmutableList.Builder builder3 = ImmutableList.builder();
                                ImmutableList immutableList3 = n2x.A04;
                                if (immutableList3 != null) {
                                    C4GG c4ggA0e3 = C18N.A0e(immutableList3);
                                    int i3 = 0;
                                    while (c4ggA0e3.hasNext()) {
                                        String strA0h3 = AnonymousClass001.A0h(c4ggA0e3);
                                        if (!C24750yX.areEqual(strA0h3, user3.A17)) {
                                            builder3.add((Object) C18N.A0a(strA0h3));
                                            i3++;
                                            if (i3 == 3) {
                                            }
                                        }
                                    }
                                }
                                ImmutableList immutableListA013 = C1C4.A01(builder3);
                                C51332Ox c51332OxA0F2 = (uriA043 != null || C0DB.A00(immutableListA013)) ? c36571hz3.A0F(uriA043, immutableListA013) : null;
                                View view = jup.A02;
                                Context context3 = jup.A00;
                                if (view != null && (context2 = view.getContext()) != null && context3 != null) {
                                    LayoutInflater layoutInflaterFrom = LayoutInflater.from(context2);
                                    C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(context3);
                                    View viewInflate = layoutInflaterFrom.inflate(C01932._name_removed__res_0x7f1e029f, (ViewGroup) jup.A02, false);
                                    C24750yX.A0K(viewInflate, C18M.A00(14));
                                    LithoView lithoView = (LithoView) viewInflate;
                                    if (NPR.A05()) {
                                        int dimensionPixelOffset = context3.getResources().getDimensionPixelOffset(2132344837);
                                        ViewGroup.LayoutParams layoutParams = lithoView.getLayoutParams();
                                        C24750yX.A0K(layoutParams, AbstractC36434HSp.A00(7));
                                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                                        marginLayoutParams.setMargins(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, marginLayoutParams.bottomMargin);
                                        lithoView.setLayoutParams(marginLayoutParams);
                                        c38387IJkA05 = IVL.A05(c41681s6A0L);
                                        c38387IJkA05.A2P(fbUserSession3);
                                        c38387IJkA05.A2Q(strA0l2);
                                        c38387IJkA05.A01.A03 = EnumC39772Iuf.A02;
                                        c38387IJkA05.A2S(false);
                                        c38387IJkA05.A2R(true);
                                    } else {
                                        c38387IJkA05 = IVL.A05(c41681s6A0L);
                                        c38387IJkA05.A2P(fbUserSession3);
                                        c38387IJkA05.A2Q(strA0l2);
                                        EnumC39772Iuf enumC39772Iuf = EnumC39772Iuf.A02;
                                        IVL ivl = c38387IJkA05.A01;
                                        ivl.A03 = enumC39772Iuf;
                                        ivl.A00 = 16;
                                        c38387IJkA05.A2S(true);
                                        c38387IJkA05.A2R(false);
                                        ivl.A06 = interfaceC78183kBA0Q2;
                                        ivl.A05 = c51332OxA0F2;
                                        ivl.A04 = jup.A05;
                                    }
                                    IVL ivlA2N = c38387IJkA05.A2N();
                                    C24750yX.A0F(ivlA2N);
                                    ECI.A1N(ivlA2N, c41681s6A0L, lithoView);
                                    View view2 = jup.A02;
                                    if (view2 != null && view2.getResources().getConfiguration().orientation == 2) {
                                        lithoView.getLayoutParams().width = view2.getResources().getDimensionPixelOffset(C01882._name_removed__res_0x7f190021);
                                        ViewGroup.LayoutParams layoutParams2 = lithoView.getLayoutParams();
                                        C24750yX.A0K(layoutParams2, AbstractC36434HSp.A00(7));
                                        ((RelativeLayout.LayoutParams) layoutParams2).addRule(14, -1);
                                    }
                                    J3Z j3z = new J3Z();
                                    j3z.A01 = lithoView;
                                    j3z.A00 = MobileConfigSessionlessInit.SYNC_UPDATE_WAIT_TIME_MS;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    Queue queue = jup.A08;
                                    if (queue != null) {
                                        if (queue.isEmpty()) {
                                            queue.add(j3z);
                                            JUP.A00(j3z, jup);
                                        } else {
                                            queue.add(j3z);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                C273418w.A0G(lt8.A0y);
                if (!NPR.A04() || (c47970MrL = lt8.A03) == null) {
                    return;
                }
                QuicksilverActivity quicksilverActivity = c47970MrL.A01;
                if (QuicksilverActivity.A1U(quicksilverActivity)) {
                    ((C41724JmU) quicksilverActivity.A05.get()).A03(c47970MrL.A00);
                    return;
                }
                return;
            case 1:
                LT8 lt82 = (LT8) this.A00;
                NH0 nh02 = lt82.A0E;
                if (nh02 != null) {
                    nh02.A08(n2x.A07);
                }
                NH0 nh03 = lt82.A0E;
                if (nh03 != null) {
                    NH0.A01(nh03, n2x);
                }
                c48410N3t = lt82.A05;
                break;
            case 2:
                NH0 nh04 = ((QuicksilverWebviewService) this.A00).A0E;
                if (nh04 != null) {
                    nh04.A06(n2x);
                    return;
                }
                return;
            default:
                QuicksilverWebviewService quicksilverWebviewService = (QuicksilverWebviewService) this.A00;
                NH0 nh05 = quicksilverWebviewService.A0E;
                if (nh05 != null) {
                    nh05.A08(n2x.A07);
                }
                NH0 nh06 = quicksilverWebviewService.A0E;
                if (nh06 != null) {
                    NH0.A01(nh06, n2x);
                }
                c48410N3t = quicksilverWebviewService.A0B;
                break;
        }
        if (c48410N3t != null) {
            c48410N3t.A00();
        }
    }

    @Override // p000X.OWw
    public void onFailure(Throwable th) {
        C48410N3t c48410N3t;
        switch (this.f2956$t) {
            case 1:
                c48410N3t = ((LT8) this.A00).A05;
                break;
            case 2:
            default:
                return;
            case 3:
                c48410N3t = ((QuicksilverWebviewService) this.A00).A0B;
                break;
        }
        if (c48410N3t != null) {
            c48410N3t.A00();
        }
    }
}
