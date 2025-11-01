package p000X;

import android.content.Context;
import android.os.Bundle;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.wellbeing.unknowncontact.reachabilitycontrols.model.DeliverySetting;
import com.facebook.messaging.wellbeing.unknowncontact.reachabilitycontrols.model.ReachabilitySetting;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.orca.R$drawable.C01892;
import com.google.common.base.Objects;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class F4F extends AbstractC25831CFz {
    public static final String __redex_internal_original_name = "ReachabilitySettingDeliveryFragment";
    public FbUserSession A00;
    public C34820Gfu A01;
    public C0M4 A02;
    public HOD A03;
    public C34106G5n A04;
    public ReachabilitySetting A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public boolean A0A;
    public final C0M4 A0G = C273318u.A02(this, 685);
    public final C273418w A0D = AbstractC165607oQ.A0Q();
    public final C0M4 A0H = C273318u.A02(this, 82246);
    public final C0M4 A0F = C273318u.A02(this, 82473);
    public final C273418w A0C = C273318u.A00(131714);
    public final C273418w A0E = C273318u.A00(99790);
    public final OT8 A0B = new C34595Gc6(this, 1);

    /* JADX WARN: Removed duplicated region for block: B:71:0x0087  */
    @Override // p000X.C62082rd, p000X.AbstractC883449r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1E() {
        Integer num;
        ReachabilitySetting reachabilitySetting = this.A05;
        String str = "reachabilitySetting";
        if (reachabilitySetting != null) {
            if (C24750yX.areEqual(reachabilitySetting.A06, "FB_PAGES_YOU_FOLLOW")) {
                C134926Uo c134926Uo = (C134926Uo) C272118f.A01(68487);
                if (this.A00 == null) {
                    str = "fbUserSession";
                } else {
                    String str2 = this.A09;
                    ReachabilitySetting reachabilitySetting2 = this.A05;
                    if (reachabilitySetting2 != null) {
                        String str3 = reachabilitySetting2.A02.A00;
                        if (C24750yX.areEqual(str2, str3)) {
                            num = C0RG.A1G;
                        } else if (str3 == null) {
                            num = C0RG.A04;
                        } else {
                            int iHashCode = str3.hashCode();
                            if (iHashCode != 69806694) {
                                if (iHashCode != 389369796) {
                                    if (iHashCode == 1087069876 && str3.equals("UNREACHABLE")) {
                                        num = C0RG.A03;
                                    }
                                } else if (str3.equals("REQUESTS")) {
                                    num = C0RG.A02;
                                }
                            } else if (str3.equals("INBOX")) {
                                num = C0RG.A1O;
                            }
                        }
                        C134926Uo.A00(EnumC198479Ze.A02, FNf.TAP, c134926Uo, null, AbstractC1722482q.A00(num), AbstractC93724aA.A00(769), null, null);
                    }
                }
            }
            super.A1E();
            return;
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Finally extract failed */
    @Override // p000X.AbstractC25831CFz, p000X.LT4, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A00 = C18P.A0L(this);
        this.A02 = AbstractC22354AkF.A0O();
        C4MP c4mp = (C4MP) this.A0G.get();
        Context contextRequireContext = requireContext();
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        AbstractC272018e.A0F(c4mp);
        try {
            C34106G5n c34106G5n = new C34106G5n();
            c34106G5n.A00 = contextRequireContext;
            c34106G5n.A01 = fbUserSession;
            c34106G5n.A09 = this;
            c34106G5n.A08 = AbstractC165607oQ.A0J();
            c34106G5n.A05 = C273318u.A00(99791);
            c34106G5n.A06 = C273318u.A00(82825);
            c34106G5n.A03 = C273318u.A00(100063);
            c34106G5n.A04 = C273318u.A00(100178);
            c34106G5n.A02 = C273318u.A00(82275);
            c34106G5n.A07 = C273318u.A00(100196);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A0D();
            this.A04 = c34106G5n;
            if (bundle == null) {
                bundle = requireArguments();
            }
            ReachabilitySetting reachabilitySetting = (ReachabilitySetting) bundle.getParcelable("reachability_setting_key");
            if (reachabilitySetting == null) {
                throw AnonymousClass001.A0O();
            }
            this.A05 = reachabilitySetting;
            this.A07 = bundle.getString("ig_name_key");
            this.A08 = bundle.getString("obid_key");
            this.A06 = bundle.getString("current_delivery_option_key");
            this.A0A = bundle.getBoolean("use_contentviewmanager_key");
            this.A09 = bundle.getString("original_reachability_setting_option_key");
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }

    @Override // p000X.AbstractC25831CFz
    public void A1b() {
        ReachabilitySetting reachabilitySetting = this.A05;
        if (reachabilitySetting == null) {
            C24750yX.A0O("reachabilitySetting");
            throw C0RU.createAndThrow();
        }
        if (reachabilitySetting.A00() != EnumC32498FMq.FULL_ACCESS) {
            super.A1b();
            AbstractC10200Or.A09(getContext(), C18N.A0E(requireContext(), requireActivity().getClass()));
        } else if (this.A0A) {
            AbstractC22356AkH.A0J(this).Che(null, false);
        } else {
            this.mFragmentManager.A0v();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x015d A[PHI: r2
      0x015d: PHI (r2v1 java.lang.String) = (r2v0 java.lang.String), (r2v2 java.lang.String) binds: [B:135:0x0155, B:138:0x015b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x016b  */
    @Override // p000X.AbstractC25831CFz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1d() {
        String str;
        CharSequence charSequenceA00;
        SpannableString spannableStringA00;
        FbUserSession fbUserSession;
        int i;
        LithoView lithoView = ((AbstractC25831CFz) this).A01;
        Context context = getContext();
        if (lithoView == null || context == null) {
            return;
        }
        C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(context);
        MigColorScheme migColorSchemeA0k = AbstractC22354AkF.A0k(this);
        DBB dbbA00 = ((C27464CvY) this.A0H.get()).A00(c41681s6A0L, migColorSchemeA0k);
        C34106G5n c34106G5n = this.A04;
        String str2 = null;
        if (c34106G5n != null) {
            ReachabilitySetting reachabilitySetting = this.A05;
            str = "reachabilitySetting";
            if (reachabilitySetting != null) {
                String str3 = this.A06;
                dbbA00.A0D(2132021573);
                if (str3 == null) {
                    str3 = reachabilitySetting.A02.A00;
                    C24750yX.A0C(str3);
                }
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                C35431Grv c35431Grv = new C35431Grv(c34106G5n, 9);
                C4GG c4ggA0e = C18N.A0e(reachabilitySetting.A03);
                while (c4ggA0e.hasNext()) {
                    DeliverySetting deliverySetting = (DeliverySetting) c4ggA0e.next();
                    C273418w.A0G(c34106G5n.A04);
                    boolean z = !GGC.A00(reachabilitySetting.A00(), reachabilitySetting.A09);
                    String str4 = deliverySetting.A01;
                    C24750yX.A0C(str4);
                    String str5 = deliverySetting.A00;
                    C24750yX.A0C(str5);
                    C27312CsS c27312CsS = new C27312CsS();
                    c27312CsS.A01 = str4;
                    c27312CsS.A00 = "";
                    c27312CsS.A02 = str5;
                    c27312CsS.A04 = z;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0t.add(c27312CsS);
                }
                Iterator it = arrayListA0t.iterator();
                while (it.hasNext()) {
                    C27312CsS c27312CsS2 = (C27312CsS) it.next();
                    c27312CsS2.A03 = Objects.equal(str3, c27312CsS2.A02);
                }
                ImmutableList immutableListA0d = C18N.A0d(arrayListA0t);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                DBB.A05(c35431Grv, dbbA00, immutableListA0d);
                C34154G9r c34154G9r = (C34154G9r) C273418w.A0D(c34106G5n.A03);
                FbUserSession fbUserSession2 = c34106G5n.A01;
                Context contextRequireContext = c34106G5n.A09.requireContext();
                C35616Gvr c35616Gvr = new C35616Gvr(c34106G5n);
                C24750yX.A0G(fbUserSession2, 0);
                String string = reachabilitySetting.A07;
                C24750yX.A0C(string);
                C0M4 c0m4 = c34154G9r.A01.A00;
                if (((C1YA) c0m4.get()).A00()) {
                    charSequenceA00 = string;
                } else {
                    AbstractC30254EFd abstractC30254EFdA0h = AbstractC22352AkD.A0h(contextRequireContext, ViewOnClickListenerC34509Gah.A00(c35616Gvr, 27), migColorSchemeA0k, (EFW) C273418w.A0D(c34154G9r.A00));
                    C0DK c0dkA0D = AbstractC22361AkM.A0D(contextRequireContext, string);
                    c0dkA0D.A03(" ");
                    c0dkA0D.A05(abstractC30254EFdA0h, 33);
                    c0dkA0D.A02(2132035522);
                    c0dkA0D.A01();
                    charSequenceA00 = c0dkA0D.A00();
                }
                SpannableString spannableStringA0t = charSequenceA00;
                String str6 = reachabilitySetting.A06;
                C24750yX.A0C(str6);
                if ("FB_OTHERS".equals(str6)) {
                    string = contextRequireContext.getString(2132029861);
                    spannableStringA0t = (((C1YA) c0m4.get()).A00() && C18N.A1X(C1CO.A03(), 72339790569147289L)) ? C18N.A0t(contextRequireContext, 2132029862) : c34154G9r.A00(contextRequireContext, c35616Gvr, migColorSchemeA0k, string);
                } else {
                    if ("FB_FRIENDS_OF_FRIENDS".equals(str6)) {
                        string = contextRequireContext.getString(2132022931);
                        spannableStringA00 = c34154G9r.A00(contextRequireContext, c35616Gvr, migColorSchemeA0k, string);
                    } else if ("FB_FACEBOOK_GROUPS".equals(str6)) {
                        spannableStringA00 = string;
                    }
                    spannableStringA0t = spannableStringA00;
                }
                int i2 = D9Y.A00;
                int i3 = D9Y.A01;
                LightColorScheme.A00();
                long jHashCode = Arrays.hashCode(new Object[]{string});
                C24750yX.A0G(spannableStringA0t, 0);
                dbbA00.A03.add((Object) D9Y.A00(C29V.A0B, C29T.A04, migColorSchemeA0k, spannableStringA0t, i3, i2, AbstractC22353AkE.A00(), jHashCode, true));
                String str7 = this.A07;
                if (str7 == null) {
                    ReachabilitySetting reachabilitySetting2 = this.A05;
                    if (reachabilitySetting2 != null) {
                        str7 = reachabilitySetting2.A0B;
                        C24750yX.A0C(str7);
                        if (this.A07 == null) {
                        }
                    }
                } else if (this.A07 == null) {
                    fbUserSession = this.A00;
                    if (fbUserSession != null) {
                        str = "fbUserSession";
                    } else {
                        MigColorScheme migColorSchemeA0k2 = AbstractC22354AkF.A0k(this);
                        ReachabilitySetting reachabilitySetting3 = this.A05;
                        if (reachabilitySetting3 != null) {
                            EnumC32498FMq enumC32498FMqA00 = reachabilitySetting3.A00();
                            C31726ErR c31726ErR = null;
                            if (enumC32498FMqA00 != null) {
                                C0M4 c0m42 = this.A0E.A00;
                                c0m42.get();
                                String strA00 = GJY.A00(context, enumC32498FMqA00);
                                GJY gjy = (GJY) c0m42.get();
                                ReachabilitySetting reachabilitySetting4 = this.A05;
                                if (reachabilitySetting4 != null) {
                                    CharSequence charSequenceA01 = gjy.A01(context, enumC32498FMqA00, reachabilitySetting4.A0A, reachabilitySetting4.A08);
                                    if (strA00 != null && strA00.length() != 0 && charSequenceA01 != null && charSequenceA01.length() != 0) {
                                        C34106G5n c34106G5n2 = this.A04;
                                        if (c34106G5n2 != null) {
                                            ReachabilitySetting reachabilitySetting5 = this.A05;
                                            if (reachabilitySetting5 != null) {
                                                String str8 = reachabilitySetting5.A09;
                                                if (str8 != null) {
                                                    GRg gRg = (GRg) C273418w.A0D(c34106G5n2.A07);
                                                    String str9 = reachabilitySetting5.A06;
                                                    C24750yX.A0C(str9);
                                                    gRg.A06(reachabilitySetting5.A00(), str9, str8);
                                                }
                                                c0m42.get();
                                                int iOrdinal = enumC32498FMqA00.ordinal();
                                                int i4 = C01892.messenger_qps_messenger_hourglass_qp;
                                                if (iOrdinal == 10) {
                                                    i4 = C01892.messenger_qps_msgr_family_center_qp;
                                                }
                                                c0m42.get();
                                                Context contextRequireContext2 = requireContext();
                                                String string2 = null;
                                                if (iOrdinal != 10) {
                                                    if (iOrdinal != 11) {
                                                        i = (iOrdinal == 12 || iOrdinal == 8) ? 2132023784 : 2132023787;
                                                    }
                                                    string2 = contextRequireContext2.getString(i);
                                                }
                                                ViewOnClickListenerC34509Gah viewOnClickListenerC34509GahA00 = ViewOnClickListenerC34509Gah.A00(this, 26);
                                                c31726ErR = new C31726ErR();
                                                c31726ErR.A00 = i4;
                                                c31726ErR.A04 = strA00;
                                                c31726ErR.A02 = charSequenceA01;
                                                c31726ErR.A03 = string2;
                                                c31726ErR.A01 = viewOnClickListenerC34509GahA00;
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            }
                                        } else {
                                            str = "presenter";
                                        }
                                    }
                                }
                            }
                            GwU gwUA00 = GwU.A00(this, 38);
                            C31941Ew7 c31941Ew7 = new C31941Ew7();
                            c31941Ew7.A00 = fbUserSession;
                            c31941Ew7.A06 = str7;
                            c31941Ew7.A05 = str2;
                            c31941Ew7.A04 = gwUA00;
                            c31941Ew7.A03 = migColorSchemeA0k2;
                            c31941Ew7.A02 = c31726ErR;
                            c31941Ew7.A01 = dbbA00;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            lithoView.A10(c31941Ew7);
                            return;
                        }
                    }
                } else {
                    ReachabilitySetting reachabilitySetting6 = this.A05;
                    if (reachabilitySetting6 != null) {
                        str2 = reachabilitySetting6.A0B;
                        fbUserSession = this.A00;
                        if (fbUserSession != null) {
                        }
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public void A1e() {
        C34820Gfu c34820GfuA01 = this.A01;
        if (c34820GfuA01 == null) {
            c34820GfuA01 = ((GDQ) this.A0F.get()).A01(requireContext(), 2132034974);
            this.A01 = c34820GfuA01;
        }
        c34820GfuA01.ABM();
        requireView().announceForAccessibility(requireContext().getString(2132034974));
    }

    @NeverInline
    public void A1f(ReachabilitySetting reachabilitySetting) {
        this.A05 = reachabilitySetting;
        this.A06 = reachabilitySetting.A02.A00;
        A1d();
        HOD hod = this.A03;
        if (hod != null) {
            ReachabilitySetting reachabilitySetting2 = this.A05;
            if (reachabilitySetting2 == null) {
                C24750yX.A0O("reachabilitySetting");
                throw C0RU.createAndThrow();
            }
            hod.Bzv(reachabilitySetting2, this.A08);
        }
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA05 = AbstractC22358AkJ.A05(layoutInflater, -1635874867);
        LithoView lithoViewA08 = AbstractC25831CFz.A08(layoutInflater, viewGroup, this);
        C0DX.A08(760472771, iA05);
        return lithoViewA08;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        String str;
        int iA02 = C0DX.A02(-712933033);
        super.onResume();
        C34106G5n c34106G5n = this.A04;
        if (c34106G5n == null) {
            str = "presenter";
        } else {
            ReachabilitySetting reachabilitySetting = this.A05;
            if (reachabilitySetting != null) {
                GRg gRg = (GRg) C273418w.A0D(c34106G5n.A07);
                FbUserSession fbUserSession = c34106G5n.A01;
                String str2 = reachabilitySetting.A06;
                C24750yX.A0C(str2);
                gRg.A03(reachabilitySetting.A00(), fbUserSession, str2);
                C0DX.A08(-426042466, iA02);
                return;
            }
            str = "reachabilitySetting";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.LT4, p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) throws NoSuchMethodException, SecurityException {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        ReachabilitySetting reachabilitySetting = this.A05;
        if (reachabilitySetting == null) {
            C24750yX.A0O("reachabilitySetting");
            throw C0RU.createAndThrow();
        }
        bundle.putParcelable("reachability_setting_key", reachabilitySetting);
        bundle.putString("ig_name_key", this.A07);
        bundle.putString("obid_key", this.A08);
        bundle.putString("current_delivery_option_key", this.A06);
        bundle.putBoolean("use_contentviewmanager_key", this.A0A);
        bundle.putString("original_reachability_setting_option_key", this.A09);
    }
}
