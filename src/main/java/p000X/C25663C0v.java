package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.communitymessaging.events.creation.EventCreationState;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.Deprecated;
import redex.C$StoreFenceHelper;

/* renamed from: X.C0v, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25663C0v extends B4N implements C4AH {
    public static final String __redex_internal_original_name = "StandaloneEventCreationFragment";
    public FbUserSession A00;
    public InterfaceC875145m A01;
    public LithoView A02;
    public String A03;
    public String A04;
    public final C34921ew A05 = new C34921ew(this, __redex_internal_original_name);
    public final E9J A06 = new DL5(this);
    public final C26806Cjr A07 = new C26806Cjr(this);

    public static final void A01(C25663C0v c25663C0v) {
        if (D9H.A00(c25663C0v).A0B || D9H.A00(c25663C0v).A09) {
            return;
        }
        C23061AwO c23061AwOA0U = AbstractC22361AkM.A0U(AbstractC22358AkJ.A0D(c25663C0v), ((B4N) c25663C0v).A06);
        c23061AwOA0U.A0M(2132023193);
        c23061AwOA0U.A05(2132023212);
        c23061AwOA0U.A09(new DDF(c25663C0v, 38));
        c23061AwOA0U.A03();
    }

    public static final void A02(C25663C0v c25663C0v) {
        LithoView lithoView = c25663C0v.A02;
        if (lithoView == null) {
            C24750yX.A0O("titlebarView");
            throw C0RU.createAndThrow();
        }
        lithoView.post(new RunnableC28587DdF(c25663C0v));
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A03(C25663C0v c25663C0v) {
        String str;
        String strA0x;
        int i;
        LithoView lithoView;
        String str2;
        if (c25663C0v.A02 != null) {
            FbUserSession fbUserSession = c25663C0v.A00;
            if (fbUserSession == null) {
                str2 = "fbUserSession";
            } else {
                MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(((B4N) c25663C0v).A06);
                String strA0x2 = c25663C0v.A04;
                if (strA0x2 == null) {
                    strA0x2 = AbstractC22354AkF.A0x(c25663C0v, 2132021186);
                }
                String str3 = ((B4N) c25663C0v).A04;
                if (!C24750yX.areEqual(str3, "create_event")) {
                    boolean z = C24750yX.areEqual(str3, "select_chat");
                    String str4 = ((B4N) c25663C0v).A04;
                    boolean z2 = true;
                    if (!C24750yX.areEqual(str4, "create_event")) {
                        if (!C24750yX.areEqual(str4, "select_chat") || c25663C0v.A03 == null) {
                        }
                        str = ((B4N) c25663C0v).A04;
                        if (!C24750yX.areEqual(str, "create_event")) {
                        }
                        strA0x = AbstractC22354AkF.A0x(c25663C0v, i);
                        C28261DSh c28261DShA00 = C28261DSh.A00(c25663C0v, 66);
                        C26806Cjr c26806Cjr = c25663C0v.A07;
                        AbstractC165617oR.A1U(migColorSchemeA0o, 2, c26806Cjr);
                        C24720BkL c24720BkL = new C24720BkL();
                        c24720BkL.A00 = fbUserSession;
                        c24720BkL.A02 = migColorSchemeA0o;
                        c24720BkL.A05 = strA0x2;
                        c24720BkL.A07 = z;
                        c24720BkL.A06 = z2;
                        c24720BkL.A04 = strA0x;
                        c24720BkL.A03 = c28261DShA00;
                        c24720BkL.A01 = c26806Cjr;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        lithoView = c25663C0v.A02;
                        if (lithoView != null) {
                        }
                    } else if (D9H.A00(c25663C0v).A0B || D9H.A00(c25663C0v).A09) {
                        if (!AbstractC26318CbR.A00(c25663C0v.requireContext(), D9H.A00(c25663C0v))) {
                            z2 = false;
                        }
                        str = ((B4N) c25663C0v).A04;
                        if (!C24750yX.areEqual(str, "create_event")) {
                            i = 2132023191;
                            if (D9H.A00(c25663C0v).A0A) {
                                i = 2132023202;
                            }
                        } else if (C24750yX.areEqual(str, "select_chat")) {
                            i = 2132023192;
                        } else {
                            strA0x = "";
                            C28261DSh c28261DShA002 = C28261DSh.A00(c25663C0v, 66);
                            C26806Cjr c26806Cjr2 = c25663C0v.A07;
                            AbstractC165617oR.A1U(migColorSchemeA0o, 2, c26806Cjr2);
                            C24720BkL c24720BkL2 = new C24720BkL();
                            c24720BkL2.A00 = fbUserSession;
                            c24720BkL2.A02 = migColorSchemeA0o;
                            c24720BkL2.A05 = strA0x2;
                            c24720BkL2.A07 = z;
                            c24720BkL2.A06 = z2;
                            c24720BkL2.A04 = strA0x;
                            c24720BkL2.A03 = c28261DShA002;
                            c24720BkL2.A01 = c26806Cjr2;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            lithoView = c25663C0v.A02;
                            if (lithoView != null) {
                                lithoView.A10(c24720BkL2);
                                return;
                            }
                            str2 = "titlebarView";
                        }
                        strA0x = AbstractC22354AkF.A0x(c25663C0v, i);
                        C28261DSh c28261DShA0022 = C28261DSh.A00(c25663C0v, 66);
                        C26806Cjr c26806Cjr22 = c25663C0v.A07;
                        AbstractC165617oR.A1U(migColorSchemeA0o, 2, c26806Cjr22);
                        C24720BkL c24720BkL22 = new C24720BkL();
                        c24720BkL22.A00 = fbUserSession;
                        c24720BkL22.A02 = migColorSchemeA0o;
                        c24720BkL22.A05 = strA0x2;
                        c24720BkL22.A07 = z;
                        c24720BkL22.A06 = z2;
                        c24720BkL22.A04 = strA0x;
                        c24720BkL22.A03 = c28261DShA0022;
                        c24720BkL22.A01 = c26806Cjr22;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        lithoView = c25663C0v.A02;
                        if (lithoView != null) {
                        }
                    }
                }
            }
            C24750yX.A0O(str2);
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A1A() {
        super.A1A();
        A03(this);
        if (!C24750yX.areEqual(super.A04, "location")) {
            A1Z("create_event");
        }
        C32839Fd6 c32839Fd6 = (C32839Fd6) AbstractC22356AkH.A0l(this, 99363);
        long j = super.A00;
        int[] iArr = new int[0];
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        c32839Fd6.A00(fbUserSession, AbstractC22352AkD.A0v(this, 34), iArr, j, true, false, false);
    }

    @Override // p000X.B4N, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A00 = C18P.A0L(this);
        C27791Ba.A02(requireContext(), 82561);
        if (this.A00 == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        D07.A00(CO8.A0k, super.A00);
    }

    @Override // p000X.C4AH
    public boolean Bqr() {
        LithoView lithoView = this.A02;
        if (lithoView == null) {
            C24750yX.A0O("titlebarView");
            throw C0RU.createAndThrow();
        }
        AbstractC1072652a.A01(lithoView);
        String str = super.A04;
        if (str != null) {
            int iHashCode = str.hashCode();
            String str2 = "location";
            if (iHashCode != -4084754) {
                if (iHashCode == 214947003) {
                    str2 = "select_chat";
                } else if (iHashCode == 1901043637) {
                }
                if (str.equals(str2)) {
                    A1Z("create_event");
                    return true;
                }
            } else if (str.equals("external_link")) {
                A1Z("location");
                return true;
            }
        }
        A02(this);
        return true;
    }

    @Override // p000X.B4N, p000X.C62082rd, androidx.fragment.app.Fragment
    @Deprecated(message = "See https://developer.android.com/reference/androidx/fragment/app/Fragment.html#onAttachFragment(androidx.fragment.app.Fragment)")
    public void onAttachFragment(Fragment fragment) {
        B4D b4d;
        C24750yX.A0G(fragment, 0);
        super.onAttachFragment(fragment);
        C26805Cjq c26805Cjq = new C26805Cjq(this);
        if (!(fragment instanceof B4D) || (b4d = (B4D) fragment) == null) {
            return;
        }
        b4d.A02 = c26805Cjq;
        long j = b4d.A00;
        String strValueOf = j == -1 ? null : String.valueOf(j);
        C25663C0v c25663C0v = c26805Cjq.A00;
        c25663C0v.A03 = strValueOf;
        A03(c25663C0v);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1012010252);
        this.A02 = AbstractC22360AkL.A0Q(this);
        LinearLayout linearLayout = new LinearLayout(requireContext());
        linearLayout.setOrientation(1);
        AbstractC22363AkO.A0z(linearLayout);
        LithoView lithoView = this.A02;
        if (lithoView == null) {
            C24750yX.A0O("titlebarView");
            throw C0RU.createAndThrow();
        }
        linearLayout.addView(lithoView);
        FrameLayout frameLayoutA0K = AbstractC22358AkJ.A0K(this);
        frameLayoutA0K.setId(B4N.A09);
        frameLayoutA0K.setLayoutParams(new LinearLayout.LayoutParams(-1, -1, 1.0f));
        linearLayout.addView(frameLayoutA0K);
        C0DX.A08(-122908447, iA02);
        return linearLayout;
    }

    @Override // p000X.B4N, p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A01 = AbstractC44921yC.A00(view);
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession != null) {
            if (!((C52712Wn) C1C7.A02(null, fbUserSession, 67855)).A00(33, super.A00)) {
                D9H d9hA1X = A1X();
                d9hA1X.A03(EventCreationState.A00(d9hA1X.A02(), null, null, null, null, null, null, null, null, null, 3839, false));
                A1X().A07(true);
            }
            FbUserSession fbUserSession2 = this.A00;
            if (fbUserSession2 != null) {
                if (!((C52712Wn) C1C7.A02(null, fbUserSession2, 67855)).A00(52, super.A00)) {
                    D9H d9hA1X2 = A1X();
                    d9hA1X2.A03(EventCreationState.A00(d9hA1X2.A02(), null, null, null, null, null, null, null, null, null, 3583, false));
                }
                A01(this);
                DGL.A00(this, A1X().A00, C29968E3j.A00(C22592AoB.A00(this, 14), 24), 23);
                return;
            }
        }
        C18N.A1A();
        throw C0RU.createAndThrow();
    }
}
