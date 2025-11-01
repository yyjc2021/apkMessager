package p000X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewStub;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.CustomLinearLayout;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ijf */
/* loaded from: classes8.dex */
public final class C39222Ijf extends CustomLinearLayout implements CallerContextable {
    public static final CallerContext A0D = CallerContext.A06(C39222Ijf.class);
    public static final String __redex_internal_original_name = "FundraiserAttachmentView";
    public Context A00;
    public TextView A01;
    public TextView A02;
    public TextView A03;
    public FbDraweeView A04;
    public C5EU A05;
    public C0M4 A06;
    public MigColorScheme A07;
    public C40976Ja6 A08;
    public String A09;
    public InterfaceC22304AjR A0A;
    public final C273418w A0B;
    public final C273418w A0C;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C39222Ijf(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
        this.A07 = LightColorScheme.A00();
        this.A0C = C273518x.A00(100027);
        this.A0B = AbstractC165607oQ.A0O();
        this.A05 = (C5EU) AbstractC272018e.A05(67704);
        this.A06 = C273518x.A00(65723);
        this.A00 = context;
        this.A09 = "";
        A0E(C01932._name_removed__res_0x7f1e0254);
        this.A04 = AbstractC36436HSr.A0S(this, R.id._name_removed__res_0x7f0b091f);
        this.A03 = ECG.A08(this, R.id._name_removed__res_0x7f0b1717);
        this.A02 = ECG.A08(this, R.id._name_removed__res_0x7f0b15d5);
        this.A01 = ECG.A08(this, R.id._name_removed__res_0x7f0b091e);
        View viewA02 = AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b18c2);
        C24750yX.A0K(viewA02, "null cannot be cast to non-null type android.view.ViewStub");
        ViewStub viewStub = (ViewStub) viewA02;
        viewStub.setLayoutResource(C01932._name_removed__res_0x7f1e0253);
        this.A08 = new C40976Ja6(viewStub);
        setOrientation(1);
        setMinimumWidth(C01882._name_removed__res_0x7f1900b7);
    }

    /* JADX WARN: Removed duplicated region for block: B:204:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x01dc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0F(FbUserSession fbUserSession, InterfaceC187048r6 interfaceC187048r6, InterfaceC22304AjR interfaceC22304AjR, String str, boolean z) {
        String strA0m;
        K08 k08;
        String str2;
        ImmutableList immutableListAXE;
        Context context;
        String strA0k;
        String str3;
        ViewOnClickListenerC34485GaI viewOnClickListenerC34485GaI;
        TextView textView;
        String strA0t;
        String strA0q;
        C119085j7 c119085j7A0x;
        String strA0t2;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        String str4 = "no_attachment";
        C118265hN c118265hNBG0 = interfaceC22304AjR.BG0();
        if (c118265hNBG0 == null) {
            arrayListA0t.add(str4);
        } else {
            I8V i8vBHs = c118265hNBG0.BHs();
            if (i8vBHs == null) {
                str4 = "no_target";
            } else {
                if (i8vBHs.A0L(-1402760092, C58462jc.class, 98767912) == null) {
                    arrayListA0t.add("no_fundraiser_detailed_progress_text");
                }
                if (i8vBHs.A0L(213529792, C58462jc.class, 2145568369) == null) {
                    str4 = "no_subtitle_text";
                }
            }
            arrayListA0t.add(str4);
        }
        if (!arrayListA0t.isEmpty()) {
            C273418w.A06(this.A0B).DBI("fundraiser_xma_attachment_error", AbstractC29281Ij.A06(", ", arrayListA0t.toArray(new String[0])));
            setVisibility(8);
            return;
        }
        this.A0A = interfaceC22304AjR;
        if (c118265hNBG0 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        I8V i8vBHs2 = c118265hNBG0.BHs();
        if (i8vBHs2 == null || (strA0m = i8vBHs2.A0m()) == null) {
            strA0m = "";
        }
        this.A09 = strA0m;
        C0M4 c0m4 = this.A06;
        if (c0m4 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C37652HuR c37652HuRA00 = C37652HuR.A00((C35291fi) c0m4.get());
        String str5 = this.A09;
        if (str5 == null) {
            str2 = "fundraiserId";
        } else {
            String strA1J = AbstractC36435HSq.A1J(interfaceC22304AjR);
            C2R7 c2r7 = new C2R7("fundraiser_xma_view");
            c2r7.A0E("pigeon_reserved_keyword_module", "fundraiser_xma");
            if (str5.length() != 0) {
                c2r7.A0E("fundraiser_campaign_id", str5);
            }
            if (strA1J != null && strA1J.length() != 0) {
                c2r7.A0E("fundraiser_xma_id", strA1J);
            }
            c37652HuRA00.A03(c2r7);
            if (interfaceC187048r6 != null && interfaceC187048r6.B0P() != null) {
                this.A07 = interfaceC187048r6.B0P();
            }
            AbstractC165617oR.A11(this, this.A07.Az7());
            String strA0o = c118265hNBG0.A0o();
            if (strA0o == null || strA0o.length() == 0) {
                k08 = null;
            } else {
                Uri uri = Uri.parse(strA0o);
                C24750yX.A0C(uri);
                k08 = new K08(22, JFJ.A00(uri), this, fbUserSession);
            }
            setOnClickListener(k08);
            String str6 = null;
            C138736ef c138736efAyI = c118265hNBG0.AyI();
            if (c138736efAyI != null && (c119085j7A0x = c138736efAyI.A0x()) != null && (strA0t2 = c119085j7A0x.A0t(116076)) != null) {
                str6 = strA0t2;
            }
            str2 = "imageView";
            if (str6 == null) {
                FbDraweeView fbDraweeView = this.A04;
                if (fbDraweeView != null) {
                    fbDraweeView.setVisibility(8);
                    immutableListAXE = c118265hNBG0.AXE();
                    if (!immutableListAXE.isEmpty() || (strA0q = AbstractC165607oQ.A0G(immutableListAXE, 0).A0q()) == null || strA0q.length() == 0) {
                        context = this.A00;
                        if (context != null) {
                            str3 = "context";
                            C24750yX.A0O(str3);
                            throw C0RU.createAndThrow();
                        }
                        strA0k = AbstractC93744aC.A0k(context.getResources(), 2132021804);
                    } else {
                        strA0k = AbstractC165607oQ.A0G(immutableListAXE, 0).A0q();
                        if (strA0k == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                    }
                    if (i8vBHs2 == null || (strA0t = i8vBHs2.A0t(1238162268)) == null || strA0t.length() == 0) {
                        viewOnClickListenerC34485GaI = null;
                    } else {
                        String strA0m2 = i8vBHs2.A0m();
                        if (strA0m2 == null) {
                            strA0m2 = "";
                        }
                        viewOnClickListenerC34485GaI = new ViewOnClickListenerC34485GaI(fbUserSession, c118265hNBG0, i8vBHs2, this, strA0m2, 4);
                    }
                    str3 = "donateButton";
                    if (viewOnClickListenerC34485GaI != null && z) {
                        C40976Ja6 c40976Ja6 = this.A08;
                        if (c40976Ja6 != null) {
                            if (c40976Ja6.A00() instanceof LithoView) {
                                View viewA00 = c40976Ja6.A00();
                                C24750yX.A0K(viewA00, C18M.A00(14));
                                LithoView lithoView = (LithoView) viewA00;
                                MigColorScheme migColorScheme = this.A07;
                                C24750yX.A0G(migColorScheme, 4);
                                C24442Bfr c24442Bfr = new C24442Bfr();
                                c24442Bfr.A01 = fbUserSession;
                                c24442Bfr.A03 = strA0k;
                                c24442Bfr.A00 = viewOnClickListenerC34485GaI;
                                c24442Bfr.A02 = migColorScheme;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                lithoView.A10(c24442Bfr);
                                lithoView.setVisibility(0);
                            } else {
                                c40976Ja6.A00();
                                View viewA02 = AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b06ee);
                                C24750yX.A0K(viewA02, "null cannot be cast to non-null type android.widget.TextView");
                                TextView textView2 = (TextView) viewA02;
                                textView2.setVisibility(0);
                                textView2.setTransformationMethod(this.A05);
                                textView2.setOnClickListener(viewOnClickListenerC34485GaI);
                                textView2.setText(strA0k);
                            }
                            textView = this.A03;
                            str2 = "title";
                            if (textView != null) {
                            }
                        }
                        C24750yX.A0O(str3);
                        throw C0RU.createAndThrow();
                    }
                    C40976Ja6 c40976Ja62 = this.A08;
                    if (c40976Ja62 != null) {
                        c40976Ja62.A01();
                        textView = this.A03;
                        str2 = "title";
                        if (textView != null) {
                            String strA0q2 = c118265hNBG0.A0q();
                            if (AbstractC29281Ij.A09(strA0q2)) {
                                textView.setVisibility(8);
                            } else {
                                textView.setVisibility(0);
                                textView.setText(strA0q2);
                                textView.setTypeface(null, 1);
                                AbstractC22355AkG.A16(textView, this.A07);
                            }
                            TextView textView3 = this.A02;
                            str2 = "subtitle";
                            if (textView3 != null) {
                                if (AbstractC29281Ij.A09("")) {
                                    textView3.setVisibility(8);
                                } else {
                                    textView3.setVisibility(0);
                                    textView3.setText("");
                                    ECG.A1B(textView3, this.A07);
                                    textView = textView3;
                                }
                                TextView textView4 = this.A01;
                                str2 = "fundraiserProgress";
                                if (textView4 != null) {
                                    if (AbstractC29281Ij.A09(str)) {
                                        textView4.setVisibility(8);
                                    } else {
                                        textView4.setVisibility(0);
                                        textView4.setText(str);
                                        ECG.A1B(textView4, this.A07);
                                        textView = textView4;
                                    }
                                    textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), getResources().getDimensionPixelOffset(2132344837));
                                    return;
                                }
                            }
                        }
                    }
                    C24750yX.A0O(str3);
                    throw C0RU.createAndThrow();
                }
            } else {
                FbDraweeView fbDraweeView2 = this.A04;
                if (fbDraweeView2 != null) {
                    fbDraweeView2.A03(1.9f);
                    fbDraweeView2.setVisibility(0);
                    fbDraweeView2.A08(Uri.parse(str6), A0D);
                    immutableListAXE = c118265hNBG0.AXE();
                    if (immutableListAXE.isEmpty()) {
                    }
                    context = this.A00;
                    if (context != null) {
                    }
                }
            }
        }
        C24750yX.A0O(str2);
        throw C0RU.createAndThrow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        K08 k08;
        String strA0o;
        String str;
        int iA06 = C0DX.A06(2004766856);
        super.onAttachedToWindow();
        Context context = this.A00;
        if (context == null) {
            str = "context";
        } else {
            FbUserSession fbUserSessionA08 = C1BN.A08(AbstractC272018e.A07(context, 65552));
            InterfaceC22304AjR interfaceC22304AjR = this.A0A;
            if (interfaceC22304AjR != null) {
                C118265hN c118265hNBG0 = interfaceC22304AjR.BG0();
                if (c118265hNBG0 == null || (strA0o = c118265hNBG0.A0o()) == null || strA0o.length() == 0) {
                    k08 = null;
                } else {
                    Uri uri = Uri.parse(strA0o);
                    C24750yX.A0C(uri);
                    k08 = new K08(22, JFJ.A00(uri), this, fbUserSessionA08);
                }
                setOnClickListener(k08);
                C0DX.A0C(195102415, iA06);
                return;
            }
            str = "xma";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(393865965);
        super.onDetachedFromWindow();
        setOnClickListener(null);
        C0DX.A0C(-789885794, iA06);
    }
}
