package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.search.data.model.MessageSearchMatchRangesModel;
import com.facebook.messaging.search.lists.model.MessageSearchMessageModel;
import com.facebook.messaging.threadview.params.HighlightRange;
import com.facebook.messaging.threadview.params.MessageDeepLinkInfo;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.widget.CustomLinearLayout;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.google.common.collect.ImmutableList;
import java.util.HashSet;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.6Wz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C135536Wz extends C62082rd {
    public static final String __redex_internal_original_name = "SearchInChatFragment";
    public int A00;
    public int A01;
    public int A02;
    public GestureDetector A03;
    public FbUserSession A04;
    public LithoView A05;
    public C6VF A06;
    public C6VE A07;
    public ThreadKey A08;
    public ThreadSummary A09;
    public C34703Gdv A0A;
    public C141436jZ A0B;
    public C141436jZ A0C;
    public C3JC A0D;
    public String A0E;
    public String A0F;
    public boolean A0I;
    public boolean A0J;
    public LithoView A0K;
    public ThreadThemeInfo A0L;
    public final C273418w A0M = C273318u.A00(115372);
    public final C41321rL A0Q = (C41321rL) C272118f.A01(66086);
    public final InterfaceC30140EAa A0R = new InterfaceC30140EAa() { // from class: X.3SA
        @Override // p000X.InterfaceC30140EAa
        public void C6T(View view, boolean z) {
        }

        @Override // p000X.InterfaceC30140EAa
        public void CNb(CharSequence charSequence) {
            ThreadKey threadKey;
            C135536Wz c135536Wz = this.A00;
            List list = c135536Wz.A0G;
            if (list == null) {
                throw AnonymousClass001.A0O();
            }
            list.clear();
            C34703Gdv c34703Gdv = c135536Wz.A0A;
            if (c34703Gdv == null) {
                throw AnonymousClass001.A0O();
            }
            c34703Gdv.AEA();
            String str = c135536Wz.A0F;
            if (str != null && !AbstractC18130li.A0Q(str) && (threadKey = c135536Wz.A08) != null) {
                c135536Wz.A02 = 10;
                String str2 = c135536Wz.A0F;
                if (str2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                G4B g4b = new G4B(str2, 10, C18O.A0g(threadKey), null, true);
                C34703Gdv c34703Gdv2 = c135536Wz.A0A;
                if (c34703Gdv2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                c34703Gdv2.A00(g4b);
            }
            C6VE c6ve = c135536Wz.A07;
            if (c6ve != null) {
                FbUserSession fbUserSession = c135536Wz.A04;
                if (fbUserSession == null) {
                    throw AnonymousClass001.A0O();
                }
                if (c6ve.A00 != null) {
                    C6VE.A00(fbUserSession, C39M.A06);
                    c6ve.A00 = null;
                    c6ve.A01 = false;
                }
            }
            C6VF c6vf = c135536Wz.A06;
            if (c6vf != null) {
                c6vf.A07(c135536Wz.A09, c135536Wz.A0F);
            }
        }

        @Override // p000X.InterfaceC30140EAa
        public void CSP(CharSequence charSequence) {
            C24750yX.A0G(charSequence, 0);
            this.A00.A0F = AbstractC18130li.A0Q(charSequence) ? null : charSequence.toString();
        }

        @Override // p000X.InterfaceC30140EAa
        public void onBackPressed() {
            C135536Wz c135536Wz = this.A00;
            C3JC c3jc = c135536Wz.A0D;
            if (c3jc != null) {
                c3jc.A00();
                C6VE c6ve = c135536Wz.A07;
                if (c6ve != null) {
                    FbUserSession fbUserSession = c135536Wz.A04;
                    if (fbUserSession == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    if (c6ve.A00 != null) {
                        C6VE.A00(fbUserSession, C39M.A05);
                        c6ve.A00 = null;
                        c6ve.A01 = false;
                    }
                }
                if (c135536Wz.A06 != null) {
                    C41321rL c41321rL = c135536Wz.A0Q;
                    FbUserSession fbUserSession2 = c135536Wz.A04;
                    if (fbUserSession2 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    boolean zA0C = c41321rL.A0C(fbUserSession2);
                    C6VF c6vf = c135536Wz.A06;
                    if (zA0C) {
                        if (c6vf == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        c6vf.A02();
                    } else {
                        if (c6vf == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        c6vf.A08(C0RG.A00);
                    }
                }
            }
        }
    };
    public final Cn9 A0U = new Cn9(this);
    public final S2B A0T = new Gw2(this, 2);
    public final S2B A0S = new Gw2(this, 1);
    public final C273418w A0O = C273318u.A00(99160);
    public final C273418w A0P = C273518x.A00(16710);
    public final C273418w A0N = C273318u.A02(this, 66203);
    public List A0G = AnonymousClass001.A0t();
    public boolean A0H = true;

    private final MessageSearchMessageModel A01() {
        List list = this.A0G;
        if (list == null || list.isEmpty()) {
            return null;
        }
        int i = this.A00;
        List list2 = this.A0G;
        if (list2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (i >= list2.size()) {
            return null;
        }
        List list3 = this.A0G;
        if (list3 != null) {
            return (MessageSearchMessageModel) list3.get(this.A00);
        }
        throw AnonymousClass001.A0P("Required value was null.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void A02(C135536Wz c135536Wz) {
        C25480BxI c25480BxIA2N;
        String str;
        LithoView lithoView = c135536Wz.A0K;
        if (lithoView != null) {
            C41681s6 c41681s6 = lithoView.A0A;
            if (!c135536Wz.A0I || (str = c135536Wz.A0F) == null || AbstractC18130li.A0Q(str)) {
                BZZ bzzA05 = C25480BxI.A05(c41681s6);
                FbUserSession fbUserSession = c135536Wz.A04;
                if (fbUserSession == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                bzzA05.A2Q(fbUserSession);
                bzzA05.A01.A0A = c135536Wz.A0F;
                C0M4 c0m4 = c135536Wz.A0N.A00;
                MigColorScheme migColorScheme = (MigColorScheme) c0m4.get();
                C25480BxI c25480BxI = bzzA05.A01;
                c25480BxI.A07 = migColorScheme;
                c25480BxI.A08 = c135536Wz.A0L;
                Resources resources = c41681s6.A0C.getResources();
                bzzA05.A2T(resources.getString(2132026046));
                bzzA05.A2R(C29T.A0C);
                bzzA05.A2S(c135536Wz.A0R);
                bzzA05.A01.A01 = 268435459;
                bzzA05.A01.A07 = (MigColorScheme) c0m4.get();
                bzzA05.A2T(resources.getString(2132026046));
                bzzA05.A01.A00 = ((MigColorScheme) c0m4.get()).B5o();
                bzzA05.A2P(((C45761zk) C273418w.A0D(c135536Wz.A0P)).A00());
                C25480BxI c25480BxI2 = bzzA05.A01;
                c25480BxI2.A0E = true;
                c25480BxI2.A0C = AbstractC22351AkC.A00(727);
                c25480BxIA2N = bzzA05.A2N();
            } else {
                FbUserSession fbUserSession2 = c135536Wz.A04;
                if (fbUserSession2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                C0M4 c0m42 = c135536Wz.A0N.A00;
                MigColorScheme migColorScheme2 = (MigColorScheme) c0m42.get();
                String str2 = c135536Wz.A0F;
                if (str2 == null) {
                    str2 = "";
                }
                int i = c135536Wz.A00;
                int i2 = c135536Wz.A01;
                Cn9 cn9 = c135536Wz.A0U;
                C24750yX.A0F(c41681s6);
                C141436jZ c141436jZ = c135536Wz.A0C;
                if (c141436jZ == null) {
                    int i3 = AbstractC93944aY.A00;
                    c141436jZ = new C141436jZ(c41681s6.A0C.getResources().getString(c135536Wz.A00 > 0 ? 2132026051 : 2132026050));
                    c141436jZ.A00((MigColorScheme) c0m42.get());
                    c141436jZ.A00 = ((C45761zk) C273418w.A0D(c135536Wz.A0P)).A04(EnumC34131dQ.A1r);
                    c141436jZ.A04 = c135536Wz.A0T;
                    c135536Wz.A0C = c141436jZ;
                }
                boolean zA1T = C18O.A1T(c135536Wz.A00);
                MigColorScheme migColorScheme3 = (MigColorScheme) c0m42.get();
                c141436jZ.A01 = zA1T ? migColorScheme3.B7P() : migColorScheme3.Ask();
                C114015Wm c114015Wm = new C114015Wm(c141436jZ);
                C141436jZ c141436jZ2 = c135536Wz.A0B;
                if (c141436jZ2 == null) {
                    c141436jZ2 = new C141436jZ(c41681s6.A0C.getResources().getString(c135536Wz.A00 < c135536Wz.A01 - 1 ? 2132026048 : 2132026049));
                    c141436jZ2.A00((MigColorScheme) c0m42.get());
                    c141436jZ2.A00 = ((C45761zk) C273418w.A0D(c135536Wz.A0P)).A04(EnumC34131dQ.A1w);
                    c141436jZ2.A04 = c135536Wz.A0S;
                    c135536Wz.A0B = c141436jZ2;
                }
                boolean z = c135536Wz.A00 < c135536Wz.A01 - 1;
                MigColorScheme migColorScheme4 = (MigColorScheme) c0m42.get();
                c141436jZ2.A01 = z ? migColorScheme4.B7P() : migColorScheme4.Ask();
                ImmutableList immutableListM412of = ImmutableList.m412of((Object) new C114015Wm(c141436jZ2), (Object) c114015Wm);
                C24750yX.A0C(immutableListM412of);
                boolean z2 = c135536Wz.A0H;
                C24750yX.A0G(migColorScheme2, 2);
                C154767Kn c154767Kn = new C154767Kn();
                c154767Kn.A02 = fbUserSession2;
                c154767Kn.A04 = migColorScheme2;
                c154767Kn.A06 = str2;
                c154767Kn.A00 = i;
                c154767Kn.A01 = i2;
                c154767Kn.A03 = cn9;
                c154767Kn.A05 = immutableListM412of;
                c154767Kn.A07 = z2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c25480BxIA2N = c154767Kn;
            }
            lithoView.A10(c25480BxIA2N);
        }
    }

    public static final void A03(C135536Wz c135536Wz, int i) {
        ThreadKey threadKey;
        c135536Wz.A00 = i;
        A02(c135536Wz);
        String str = c135536Wz.A0F;
        if (str == null || AbstractC18130li.A0Q(str) || (threadKey = c135536Wz.A08) == null || !c135536Wz.A0J) {
            return;
        }
        int i2 = c135536Wz.A02;
        if (i2 - c135536Wz.A00 < 5) {
            c135536Wz.A02 = i2 + 10;
            C34703Gdv c34703Gdv = c135536Wz.A0A;
            if (c34703Gdv == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            String str2 = c135536Wz.A0F;
            if (str2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            c34703Gdv.A00(new G4B(str2, 10, C18O.A0g(threadKey), c135536Wz.A0E, false));
        }
    }

    public static final void A04(C135536Wz c135536Wz, String str) {
        C6VF c6vf;
        MessageSearchMessageModel messageSearchMessageModelA01 = c135536Wz.A01();
        if (messageSearchMessageModelA01 == null || (c6vf = c135536Wz.A06) == null) {
            return;
        }
        c6vf.A04(new C31752Erz(c135536Wz.A09, C0RG.A0j, Integer.valueOf(c135536Wz.A01), str != null ? str.equals("prev") ? C0RG.A00 : C0RG.A01 : null, null, messageSearchMessageModelA01.A09, c135536Wz.A0F));
    }

    public static final void A05(C135536Wz c135536Wz, boolean z) {
        View view;
        int i;
        c135536Wz.A0I = z;
        A02(c135536Wz);
        LithoView lithoView = c135536Wz.A05;
        if (lithoView != null) {
            if (c135536Wz.A0I) {
                List list = c135536Wz.A0G;
                if (list != null) {
                    list.isEmpty();
                }
                lithoView.setVisibility(4);
            } else {
                lithoView.setVisibility(0);
                C51762Ra c51762RaA05 = C2RZ.A05(lithoView.A0A);
                c51762RaA05.A2P(((MigColorScheme) C273418w.A0D(c135536Wz.A0N)).Ak8());
                c51762RaA05.A0R();
                c51762RaA05.A0Q();
                c51762RaA05.A2E(true);
                lithoView.A10(c51762RaA05.A2N());
                lithoView.setOnTouchListener(new A8D(c135536Wz, 0));
            }
        }
        C3JC c3jc = c135536Wz.A0D;
        if (c3jc != null) {
            boolean z2 = c135536Wz.A0I;
            C34231dc c34231dc = c3jc.A00;
            C6SR c6sr = c34231dc.A0b;
            if (c6sr != null) {
                if (z2) {
                    view = (View) c6sr.A0a.A0B;
                    i = 0;
                } else {
                    AbstractC93734aB.A0I(c6sr.A3I).removeCallbacks(c6sr.A3Z);
                    view = (View) c6sr.A0a.A0B;
                    i = 8;
                }
                view.setVisibility(i);
            }
            C7BL c7bl = c34231dc.A0a;
            if (c7bl != null) {
                c7bl.A05(!z2);
            }
        }
    }

    public static final void A06(C135536Wz c135536Wz, boolean z) {
        MessageDeepLinkInfo messageDeepLinkInfo;
        MessageSearchMessageModel messageSearchMessageModelA01 = c135536Wz.A01();
        if (messageSearchMessageModelA01 != null) {
            ImmutableList immutableListA0c = messageSearchMessageModelA01.A03;
            if (immutableListA0c == null) {
                immutableListA0c = C18N.A0c();
            }
            ImmutableList.Builder builder = ImmutableList.builder();
            C4GG c4ggA0e = C18N.A0e(immutableListA0c);
            while (c4ggA0e.hasNext()) {
                MessageSearchMatchRangesModel messageSearchMatchRangesModel = (MessageSearchMatchRangesModel) c4ggA0e.next();
                builder.add((Object) new HighlightRange(messageSearchMatchRangesModel.A00, messageSearchMatchRangesModel.A01));
            }
            HashSet hashSetA0x = AnonymousClass001.A0x();
            String str = messageSearchMessageModelA01.A09;
            ImmutableList immutableListBuild = builder.build();
            C2N6.A07(immutableListBuild, "highlightRanges");
            messageDeepLinkInfo = new MessageDeepLinkInfo(immutableListBuild, null, str, "", AbstractC93764aE.A0e("highlightRanges", hashSetA0x, hashSetA0x), 1L, -1L, false);
        } else {
            messageDeepLinkInfo = null;
        }
        C3JC c3jc = c135536Wz.A0D;
        if (c3jc != null) {
            C34231dc c34231dc = c3jc.A00;
            c34231dc.A0S = messageDeepLinkInfo;
            c34231dc.A0X = EnumC28021Bz.A2G;
            C6SR c6sr = c34231dc.A0b;
            if (c6sr != null) {
                C0M4 c0m4 = c6sr.A3I;
                Handler handlerA0I = AbstractC93734aB.A0I(c0m4);
                Runnable runnable = c6sr.A3Z;
                handlerA0I.removeCallbacks(runnable);
                c6sr.A1h = true;
                c6sr.A1g = z;
                c6sr.A11 = messageDeepLinkInfo;
                AbstractC93734aB.A0I(c0m4).postDelayed(runnable, 300L);
            }
        }
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A04 = C18P.A0L(this);
        C273418w.A0G(this.A0O);
        Context contextRequireContext = requireContext();
        FbUserSession fbUserSession = this.A04;
        if (fbUserSession == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.A0A = new C34703Gdv(fbUserSession, contextRequireContext);
        if (bundle != null) {
            this.A09 = (ThreadSummary) bundle.getParcelable("thread_summary");
            this.A08 = (ThreadKey) bundle.getParcelable("thread_key");
            this.A0L = (ThreadThemeInfo) bundle.getParcelable("thread_theme_info");
            this.A0F = bundle.getString("query");
            this.A02 = bundle.getInt("num_requested_messages");
            this.A0G = bundle.getParcelableArrayList("messages") != null ? bundle.getParcelableArrayList("messages") : AnonymousClass001.A0t();
            this.A01 = bundle.getInt("matched_messages_count");
            this.A0J = bundle.getBoolean("query_has_next_result");
            this.A00 = bundle.getInt("current_index");
            this.A0E = bundle.getString("end_cursor");
            this.A0I = bundle.getBoolean("in_search");
            this.A0H = bundle.getBoolean("enable_elevation_for_navigation_bar");
        } else {
            Bundle bundle2 = this.mArguments;
            if (bundle2 != null) {
                this.A09 = (ThreadSummary) bundle2.getParcelable("thread_summary");
                Bundle bundle3 = this.mArguments;
                if (bundle3 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                this.A08 = (ThreadKey) bundle3.getParcelable("thread_key");
                Bundle bundle4 = this.mArguments;
                if (bundle4 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                this.A0L = (ThreadThemeInfo) bundle4.getParcelable("thread_theme_info");
            }
        }
        this.A03 = new GestureDetector(getContext(), new GestureDetector.SimpleOnGestureListener() { // from class: X.2yh
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
                C3JC c3jc = this.A00.A0D;
                if (c3jc == null) {
                    return true;
                }
                c3jc.A00();
                return true;
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(2146485266);
        CustomLinearLayout customLinearLayout = new CustomLinearLayout(getContext());
        customLinearLayout.setOrientation(1);
        customLinearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        Context context = customLinearLayout.getContext();
        LithoView lithoView = new LithoView(context, (AttributeSet) null);
        this.A0K = lithoView;
        customLinearLayout.addView(lithoView, new LinearLayout.LayoutParams(-1, -2));
        LithoView lithoView2 = new LithoView(context, (AttributeSet) null);
        this.A05 = lithoView2;
        customLinearLayout.addView(lithoView2, new LinearLayout.LayoutParams(-1, -1));
        C0DX.A08(428817265, iA02);
        return customLinearLayout;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        IllegalStateException illegalStateExceptionA0P;
        int i;
        int iA02 = C0DX.A02(132927197);
        super.onDestroyView();
        if (this.A06 != null) {
            C41321rL c41321rL = this.A0Q;
            FbUserSession fbUserSession = this.A04;
            if (fbUserSession != null) {
                boolean zA0C = c41321rL.A0C(fbUserSession);
                C6VF c6vf = this.A06;
                if (zA0C) {
                    if (c6vf != null) {
                        c6vf.A02();
                    } else {
                        illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                        i = -1525952502;
                    }
                } else if (c6vf != null) {
                    c6vf.A08(C0RG.A00);
                } else {
                    illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                    i = 1408643;
                }
            } else {
                illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                i = -108537456;
            }
            C0DX.A08(i, iA02);
            throw illegalStateExceptionA0P;
        }
        this.A0K = null;
        this.A05 = null;
        C0DX.A08(-1353340223, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        bundle.putParcelable("thread_summary", this.A09);
        bundle.putParcelable("thread_key", this.A08);
        bundle.putParcelable("thread_theme_info", this.A0L);
        bundle.putString("query", this.A0F);
        bundle.putInt("num_requested_messages", this.A02);
        List list = this.A0G;
        if (list != null) {
            bundle.putParcelableArrayList("messages", AnonymousClass001.A0v(list));
        }
        bundle.putInt("matched_messages_count", this.A01);
        bundle.putBoolean("query_has_next_result", this.A0J);
        bundle.putInt("current_index", this.A00);
        bundle.putString("end_cursor", this.A0E);
        bundle.putBoolean("in_search", this.A0I);
        bundle.putBoolean("enable_elevation_for_navigation_bar", this.A0H);
        ((C70133Jl) C273418w.A0D(this.A0M)).A01(getContext(), bundle, "thread_summary");
        super.onSaveInstanceState(bundle);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        A05(this, this.A0I);
        C34703Gdv c34703Gdv = this.A0A;
        if (c34703Gdv == null) {
            throw AnonymousClass001.A0O();
        }
        c34703Gdv.A01 = new C34691Gdj(this, 0);
    }
}
