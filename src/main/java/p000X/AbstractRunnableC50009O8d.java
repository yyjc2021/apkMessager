package p000X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import org.json.JSONException;

/* renamed from: X.O8d */
/* loaded from: classes9.dex */
public abstract class AbstractRunnableC50009O8d implements Runnable {
    public static final String __redex_internal_original_name = "QuicksilverFragment$ValidatedRunnable";
    public final /* synthetic */ LT8 A00;

    public AbstractRunnableC50009O8d(LT8 lt8) {
        this.A00 = lt8;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public void run() throws JSONException {
        InterfaceC50565OYz interfaceC50565OYz;
        String str;
        String str2;
        String str3;
        View view;
        int height;
        ViewGroup.LayoutParams layoutParams;
        String str4;
        ViewGroup viewGroup;
        String str5;
        View rootView;
        C48215Mw4 c48215Mw4;
        if (!this.A00.A0W) {
            if (!(this instanceof M0A)) {
                if (this instanceof M0B) {
                    M0B m0b = (M0B) this;
                    LT8 lt8 = m0b.A00;
                    NH0 nh0 = lt8.A0E;
                    if (nh0 == null || (c48215Mw4 = nh0.A09) == null) {
                        return;
                    }
                    C45007LJn c45007LJn = lt8.A0R;
                    if (c45007LJn == null) {
                        EnumC25981CMb enumC25981CMb = c48215Mw4.A09;
                        if (enumC25981CMb == null) {
                            return;
                        }
                        c45007LJn = new C45007LJn(lt8.getContext(), null, 0);
                        EnumC25981CMb enumC25981CMb2 = EnumC25981CMb.LANDSCAPE;
                        Context context = c45007LJn.getContext();
                        int i = C01932._name_removed__res_0x7f1e06a1;
                        if (enumC25981CMb == enumC25981CMb2) {
                            i = C01932._name_removed__res_0x7f1e06a2;
                        }
                        View.inflate(context, i, c45007LJn);
                        lt8.A0R = c45007LJn;
                    }
                    ViewGroup viewGroup2 = lt8.A01;
                    if (viewGroup2 != null) {
                        LT8.A02(c45007LJn, viewGroup2, new RelativeLayout.LayoutParams(-1, -1), lt8);
                    }
                    C45007LJn c45007LJn2 = lt8.A0R;
                    if (c45007LJn2 != null) {
                        c45007LJn2.A00(new NzQ(lt8, m0b.A03, m0b.A02, m0b.A01, m0b.A04, m0b.A0A, m0b.A09), c48215Mw4.A0i, m0b.A08, m0b.A06, m0b.A07, m0b.A05);
                        return;
                    }
                    return;
                }
                if (this instanceof M01) {
                    M01 m01 = (M01) this;
                    LT8 lt82 = m01.A01;
                    ViewGroup viewGroup3 = lt82.A01;
                    if (viewGroup3 == null || (rootView = viewGroup3.getRootView()) == null) {
                        return;
                    }
                    RelativeLayout.LayoutParams layoutParams2 = m01.A00;
                    C40294J8p c40294J8p = lt82.A0N;
                    LT8.A02(c40294J8p != null ? c40294J8p.A07 : null, rootView, layoutParams2, lt82);
                    return;
                }
                if (!(this instanceof M06)) {
                    if (this instanceof M00) {
                        M00 m00 = (M00) this;
                        LT8 lt83 = m00.A01;
                        ViewGroup viewGroup4 = lt83.A01;
                        if (viewGroup4 != null) {
                            RelativeLayout.LayoutParams layoutParams3 = m00.A00;
                            View rootView2 = viewGroup4.getRootView();
                            if (rootView2 != null) {
                                C40965JZu c40965JZu = lt83.A0G;
                                LT8.A02(c40965JZu != null ? c40965JZu.A0C : null, rootView2, layoutParams3, lt83);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (this instanceof M05) {
                        M05 m05 = (M05) this;
                        NQ6 nq6 = m05.A00.A0F;
                        if (nq6 != null) {
                            nq6.A0P(m05.A01, m05.A02);
                            return;
                        }
                        return;
                    }
                    if (this instanceof C46428Lzz) {
                        C46428Lzz c46428Lzz = (C46428Lzz) this;
                        LT8 lt84 = c46428Lzz.A01;
                        C48410N3t c48410N3t = lt84.A05;
                        if (c48410N3t != null) {
                            int i2 = c46428Lzz.A00;
                            NMD nmd = c48410N3t.A01;
                            if (nmd != null) {
                                nmd.A02.D0x(i2);
                            }
                        }
                        ((C49151Nhb) C273418w.A0D(lt84.A15)).A00 = c46428Lzz.A00;
                        return;
                    }
                    if (this instanceof M09) {
                        M09 m09 = (M09) this;
                        LT8 lt85 = m09.A02;
                        View view2 = lt85.A00;
                        if (view2 != null && (viewGroup = lt85.A01) != null) {
                            viewGroup.removeView(view2);
                        }
                        InterfaceC50558OYn interfaceC50558OYn = (InterfaceC50558OYn) C273418w.A0D(lt85.A12);
                        View viewBe1 = null;
                        if (interfaceC50558OYn != null) {
                            interfaceC50558OYn.BSE(null);
                        }
                        InterfaceC50558OYn interfaceC50558OYn2 = (InterfaceC50558OYn) C273418w.A0D(lt85.A12);
                        if (interfaceC50558OYn2 != null) {
                            FragmentActivity fragmentActivity = m09.A00;
                            String str6 = m09.A04;
                            NQ6 nq62 = lt85.A0F;
                            String str7 = nq62 != null ? nq62.A0L : null;
                            NH0 nh02 = lt85.A0E;
                            if (nh02 == null || (str4 = nh02.A0K) == null) {
                                str4 = "";
                            }
                            viewBe1 = interfaceC50558OYn2.Be1(fragmentActivity, new C49774Nyd(m09.A01.A01, m09.A05), str6, str7, str4, m09.A03);
                        }
                        lt85.A00 = viewBe1;
                        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-1, -2);
                        layoutParams4.addRule((C0RG.A00.intValue() != 0 ? "BOTTOM" : "TOP").equalsIgnoreCase(m09.A03) ? 10 : 12, -1);
                        ViewGroup viewGroup5 = lt85.A01;
                        if (viewGroup5 != null) {
                            LT8.A02(lt85.A00, viewGroup5, layoutParams4, lt85);
                        }
                        if (!m09.A06) {
                            return;
                        }
                        InterfaceC50565OYz interfaceC50565OYz2 = m09.A01.A01.A0L;
                        C24750yX.A0K(interfaceC50565OYz2, "null cannot be cast to non-null type android.view.ViewGroup");
                        view = (View) interfaceC50565OYz2;
                        ViewParent parent = view.getParent();
                        C24750yX.A0K(parent, C18M.A00(0));
                        int height2 = ((View) parent).getHeight();
                        layoutParams = view.getLayoutParams();
                        height = height2 - 120;
                    } else {
                        if (this instanceof M04) {
                            M04 m04 = (M04) this;
                            NQ6 nq63 = m04.A00.A0F;
                            if (nq63 != null) {
                                nq63.A0L(m04.A01, m04.A02);
                                return;
                            }
                            return;
                        }
                        if (this instanceof M08) {
                            M08 m08 = (M08) this;
                            LT8 lt86 = m08.A02;
                            ViewGroup viewGroup6 = lt86.A01;
                            if (viewGroup6 != null) {
                                viewGroup6.removeView(m08.A00);
                            }
                            InterfaceC50558OYn interfaceC50558OYn3 = (InterfaceC50558OYn) C273418w.A0D(lt86.A12);
                            if (interfaceC50558OYn3 != null) {
                                interfaceC50558OYn3.BSE(new C49774Nyd(m08.A01.A01, m08.A03));
                            }
                            if (!m08.A04) {
                                return;
                            }
                            InterfaceC50565OYz interfaceC50565OYz3 = m08.A01.A01.A0L;
                            C24750yX.A0K(interfaceC50565OYz3, "null cannot be cast to non-null type android.view.ViewGroup");
                            view = (View) interfaceC50565OYz3;
                            ViewParent parent2 = view.getParent();
                            C24750yX.A0K(parent2, C18M.A00(0));
                            height = ((View) parent2).getHeight();
                            layoutParams = view.getLayoutParams();
                        } else {
                            if (this instanceof M03) {
                                M03 m03 = (M03) this;
                                NQ6 nq64 = m03.A00.A0F;
                                if (nq64 != null) {
                                    nq64.A0O(m03.A01, m03.A02);
                                    return;
                                }
                                return;
                            }
                            if (this instanceof C46424Lzv) {
                                C48410N3t c48410N3t2 = ((C46424Lzv) this).A00.A05;
                                if (c48410N3t2 != null) {
                                    c48410N3t2.A01();
                                    return;
                                }
                                return;
                            }
                            if (this instanceof C46427Lzy) {
                                C46427Lzy c46427Lzy = (C46427Lzy) this;
                                NQ6 nq65 = c46427Lzy.A00.A0F;
                                if (nq65 != null) {
                                    nq65.A0H(c46427Lzy.A01);
                                    return;
                                }
                                return;
                            }
                            if (this instanceof C46426Lzx) {
                                C46426Lzx c46426Lzx = (C46426Lzx) this;
                                C0M4 c0m4 = c46426Lzx.A01.A0l.A00;
                                ECH.A0d(((C41724JmU) c0m4.get()).A0C).A02();
                                C41724JmU.A01(c46426Lzx.A00.A00, (C41724JmU) c0m4.get(), null, false);
                                return;
                            }
                            if (this instanceof C46425Lzw) {
                                C46425Lzw c46425Lzw = (C46425Lzw) this;
                                C48410N3t c48410N3t3 = c46425Lzw.A01.A05;
                                if (c48410N3t3 != null) {
                                    int i3 = c46425Lzw.A00;
                                    NMD nmd2 = c48410N3t3.A01;
                                    if (nmd2 != null) {
                                        nmd2.A02.D18(i3);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            if (this instanceof M02) {
                                M02 m02 = (M02) this;
                                InterfaceC50565OYz interfaceC50565OYz4 = m02.A00.A0L;
                                if (interfaceC50565OYz4 != null) {
                                    interfaceC50565OYz4.CsM(m02.A01, m02.A02);
                                    return;
                                }
                                return;
                            }
                            M07 m07 = (M07) this;
                            interfaceC50565OYz = m07.A00.A0L;
                            if (interfaceC50565OYz == null) {
                                return;
                            }
                            str = m07.A03;
                            str2 = m07.A02;
                            str3 = m07.A01;
                        }
                    }
                    layoutParams.height = height;
                    view.setLayoutParams(layoutParams);
                    return;
                }
                M06 m06 = (M06) this;
                LT8 lt87 = m06.A01;
                Context context2 = lt87.getContext();
                if (context2 == null) {
                    interfaceC50565OYz = lt87.A0L;
                    if (interfaceC50565OYz == null) {
                        return;
                    }
                    str = m06.A02;
                    str2 = "Invalid Game State";
                    str3 = "INVALID_OPERATION";
                } else {
                    NFN nfn = lt87.A07;
                    str5 = "quicksilverSubscribeBotUtil";
                    if (nfn != null) {
                        FbUserSession fbUserSession = m06.A00.A00;
                        InterfaceC50565OYz interfaceC50565OYz5 = lt87.A0L;
                        if (interfaceC50565OYz5 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        C48177MvN c48177MvNA01 = nfn.A01(context2, fbUserSession, interfaceC50565OYz5, m06.A02);
                        NFN nfn2 = lt87.A07;
                        if (nfn2 != null) {
                            ((JWG) nfn2.A01.get()).A00(c48177MvNA01);
                            AbstractC44810L6p.A0Q(nfn2.A02).A0A(EnumC46668MKu.A03);
                            return;
                        }
                    }
                }
                interfaceC50565OYz.Cmi(str, str2, str3);
                return;
            }
            M0A m0a = (M0A) this;
            LT8 lt88 = m0a.A00;
            C48738NPt c48738NPt = lt88.A0Q;
            if (c48738NPt != null) {
                C48287Mye c48287Mye = new C48287Mye(lt88);
                View viewA00 = AbstractC07540Bh.A00(lt88.requireActivity(), R.id._name_removed__res_0x7f0b127d);
                C24750yX.A0K(viewA00, "null cannot be cast to non-null type android.view.ViewGroup");
                ViewGroup viewGroup7 = (ViewGroup) viewA00;
                String str8 = lt88.A0T;
                String str9 = m0a.A03;
                String str10 = m0a.A02;
                String str11 = m0a.A01;
                String str12 = m0a.A04;
                boolean z = m0a.A06;
                Context context3 = lt88.getContext();
                boolean z2 = m0a.A05;
                if (context3 != null) {
                    c48738NPt.A03 = viewGroup7;
                    c48738NPt.A07 = c48287Mye;
                    c48738NPt.A0H = str8;
                    c48738NPt.A0G = str9;
                    c48738NPt.A0F = str10;
                    c48738NPt.A0E = str11;
                    c48738NPt.A0I = str12;
                    c48738NPt.A0N = z;
                    c48738NPt.A01 = context3;
                    FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(context3);
                    if (z2) {
                        C48738NPt.A04(fbUserSessionA08, c48738NPt);
                        C273418w.A07(c48738NPt.A05).A06(new OC8(fbUserSessionA08, c48738NPt));
                        return;
                    } else {
                        C48738NPt.A06(fbUserSessionA08, c48738NPt, 0);
                        C48738NPt.A04(fbUserSessionA08, c48738NPt);
                        return;
                    }
                }
                return;
            }
            str5 = "matchPlayerController";
            C24750yX.A0O(str5);
            throw C0RU.createAndThrow();
        }
    }
}
