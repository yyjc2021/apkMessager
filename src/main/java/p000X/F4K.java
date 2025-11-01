package p000X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.litho.LithoView;
import com.facebook.messaging.nativepagereply.faq.data.model.AutomatedResponseAttachmentModel;
import com.facebook.messaging.nativepagereply.faq.data.model.AutomatedResponseButtonModel;
import com.facebook.messaging.nativepagereply.faq.data.model.AutomatedResponseCustomQuestionModel;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.widget.CustomLinearLayout;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class F4K extends AbstractC25831CFz {
    public static final String __redex_internal_original_name = "BusinessInboxFAQCreationFragment";
    public FbUserSession A00;
    public GE2 A01;
    public AutomatedResponseCustomQuestionModel A02;
    public C179398by A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public LithoView A09;
    public LithoView A0A;
    public final C273418w A0B = C273518x.A00(98422);
    public final C273418w A0D = C27791Ba.A01(this, 49494);
    public final C273418w A0C = C273318u.A00(82277);
    public boolean A08 = true;
    public final HPH A0F = new C35220Gnf(this);
    public final HPH A0E = new C35219Gne(this);

    /* JADX WARN: Removed duplicated region for block: B:29:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(F4K f4k) {
        String str;
        boolean z;
        C41681s6 c41681s6A0I = AbstractC22357AkI.A0I(f4k);
        LithoView lithoView = f4k.A0A;
        if (lithoView == null) {
            C24750yX.A0O("toolbarView");
        } else {
            D4J d4j = (D4J) C273418w.A0D(f4k.A0C);
            MigColorScheme migColorSchemeA0k = AbstractC22354AkF.A0k(f4k);
            Context contextA00 = C41681s6.A00(c41681s6A0I);
            String str2 = f4k.A07;
            if (str2 == null) {
                str = "mode";
            } else {
                int i = str2.equals("edit") ? 2132019151 : 2132019139;
                GwU gwUA00 = GwU.A00(f4k, 20);
                String str3 = f4k.A04;
                str = "editingQuestion";
                if (str3 != null) {
                    String strA0r = AbstractC93744aC.A0r(str3);
                    if (strA0r == null || strA0r.length() <= 0) {
                        z = false;
                    } else {
                        String str4 = f4k.A04;
                        if (str4 != null) {
                            if (str4.length() <= 80) {
                                String str5 = f4k.A05;
                                if (str5 == null) {
                                    str = "editingResponse";
                                } else {
                                    z = true;
                                    if (str5.length() > 500) {
                                    }
                                }
                            }
                        }
                    }
                    lithoView.A11(d4j.A01(c41681s6A0I, new C27357CtL(null, new GwI(contextA00, f4k, 3), gwUA00, null, i, 2132019148, false, z, false), migColorSchemeA0k));
                    return;
                }
            }
            C24750yX.A0O(str);
        }
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x015f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A02(F4K f4k, HPH hph, AutomatedResponseCustomQuestionModel automatedResponseCustomQuestionModel, ImmutableList immutableList, String str) {
        boolean z;
        Uri uriA04;
        C24750yX.A0G(immutableList, 1);
        ArrayList arrayListA0v = AnonymousClass001.A0v(immutableList);
        int iHashCode = str.hashCode();
        if (iHashCode != -1335458389) {
            if (iHashCode != 96417) {
                if (iHashCode == 3108362 && str.equals("edit")) {
                    arrayListA0v.set(automatedResponseCustomQuestionModel.A00, automatedResponseCustomQuestionModel);
                }
            } else if (str.equals("add")) {
                arrayListA0v.add(automatedResponseCustomQuestionModel);
            }
        } else if (str.equals("delete")) {
            arrayListA0v.remove(automatedResponseCustomQuestionModel.A00);
        }
        ImmutableList.m410of();
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) arrayListA0v);
        C2N6.A07(immutableListCopyOf, "questions");
        C2N6.A07(immutableListCopyOf, "questions");
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C179398by c179398by = f4k.A03;
        if (c179398by == null) {
            C24750yX.A0O("faqDetailsStorageHandler");
            throw C0RU.createAndThrow();
        }
        C24750yX.A0G(hph, 2);
        C32749Fam c32749Fam = (C32749Fam) AbstractC29061Hl.A06(c179398by.A00, 100675);
        GraphQlCallInput ezi = new EZI(51);
        C24750yX.A0C(immutableListCopyOf);
        AnonymousClass067 anonymousClass067 = null;
        C06T c06tA02 = null;
        ArrayList arrayListA1S = AnonymousClass177.A1S(immutableListCopyOf);
        Iterator<E> it = immutableListCopyOf.iterator();
        while (it.hasNext()) {
            AutomatedResponseCustomQuestionModel automatedResponseCustomQuestionModel2 = (AutomatedResponseCustomQuestionModel) it.next();
            C58472je c58472jeA0H = AbstractC22352AkD.A0H(19);
            c58472jeA0H.A0A("custom_question", automatedResponseCustomQuestionModel2.A03);
            c58472jeA0H.A0A("saved_response", automatedResponseCustomQuestionModel2.A04);
            ImmutableList immutableList2 = automatedResponseCustomQuestionModel2.A02;
            C24750yX.A0C(immutableList2);
            ArrayList arrayListA1S2 = AnonymousClass177.A1S(immutableList2);
            Iterator<E> it2 = immutableList2.iterator();
            while (it2.hasNext()) {
                AutomatedResponseButtonModel automatedResponseButtonModel = (AutomatedResponseButtonModel) it2.next();
                C58472je c58472jeA0H2 = AbstractC22352AkD.A0H(77);
                c58472jeA0H2.A0A("content", automatedResponseButtonModel.A01);
                c58472jeA0H2.A0A("url", automatedResponseButtonModel.A02);
                c58472jeA0H2.A0A("type", C24750yX.A04(automatedResponseButtonModel.A00().name()));
                arrayListA1S2.add(c58472jeA0H2);
            }
            c58472jeA0H.A0B("response_ctas", arrayListA1S2);
            c58472jeA0H.A07("should_show_in_menu", Boolean.valueOf(automatedResponseCustomQuestionModel2.A05));
            AutomatedResponseAttachmentModel automatedResponseAttachmentModel = automatedResponseCustomQuestionModel2.A01;
            if (automatedResponseAttachmentModel != null) {
                anonymousClass067 = GraphQlCallInput.A02;
                String str2 = automatedResponseAttachmentModel.A02;
                c06tA02 = anonymousClass067.A02();
                C06T.A00(c06tA02, str2, "type");
                C06T.A00(c06tA02, automatedResponseAttachmentModel.A00(), "class_name");
                C06T.A00(c06tA02, automatedResponseAttachmentModel.A01, "id");
                String str3 = automatedResponseAttachmentModel.A03;
                C24750yX.A0C(str3);
                if (str3.length() > 0) {
                    try {
                        uriA04 = C0C4.A04(str3);
                    } catch (SecurityException | UnsupportedOperationException unused) {
                    }
                    String scheme = uriA04 != null ? uriA04.getScheme() : null;
                    if (C24750yX.areEqual(scheme, "file")) {
                        str3 = "";
                    }
                    C06T.A00(c06tA02, str3, "url");
                    z = true;
                }
            } else {
                z = false;
            }
            if (z) {
                C06T c06tA03 = c58472jeA0H.A03();
                if (c06tA02 == null) {
                    c06tA02 = anonymousClass067.A02();
                }
                c06tA03.A0I(c06tA02, "response_media_attachment");
            }
            arrayListA1S.add(c58472jeA0H);
        }
        ezi.A0B("icebreaker_question_answer_pairs", arrayListA1S);
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A01(ezi, "input");
        ECH.A0d(c32749Fam.A04).A04(new C30616EWi(c32749Fam, hph, 12), AbstractC119455kA.A00(AbstractC22359AkK.A0t(c32749Fam.A00, C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C31222Ej4.class, "BusinessInboxCustomFAQsUpdateMutation", null, "input", "fbandroid", 1854799471, 192, 1416870807L, 1416870807L, false, true)))), "biim_faq_list_updating_key");
    }

    public static final void A03(F4K f4k, String str) {
        GE2 ge2 = f4k.A01;
        if (ge2 == null) {
            C24750yX.A0O("faqLogger");
            throw C0RU.createAndThrow();
        }
        ge2.A04(AbstractC10760Rg.A0Z("Error Location: BusinessInboxFAQCreationFragment, Error Message: ", str));
        AbstractC22355AkG.A1V(ECH.A0e(f4k.A0D), AbstractC22354AkF.A0x(f4k, 2132019149));
        FragmentActivity activity = f4k.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    public static final boolean A04(F4K f4k, AutomatedResponseCustomQuestionModel automatedResponseCustomQuestionModel, ImmutableList immutableList) {
        Object objA0a = AbstractC12100Xa.A0a(immutableList, automatedResponseCustomQuestionModel.A00);
        if (objA0a == null) {
            return false;
        }
        C0M4 c0m4 = f4k.A0B.A00;
        return C24750yX.areEqual(((C4n5) c0m4.get()).A03(objA0a), ((C4n5) c0m4.get()).A03(automatedResponseCustomQuestionModel));
    }

    @Override // p000X.AbstractC25831CFz, p000X.LT4, p000X.C62082rd
    public void A1S(Bundle bundle) {
        AutomatedResponseCustomQuestionModel automatedResponseCustomQuestionModel;
        String string;
        String string2;
        super.A1S(bundle);
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        this.A00 = fbUserSessionA0L;
        String str = "fbUserSession";
        if (fbUserSessionA0L != null) {
            this.A01 = (GE2) C1C7.A05(fbUserSessionA0L, 67625);
            FbUserSession fbUserSession = this.A00;
            if (fbUserSession != null) {
                this.A03 = (C179398by) C1C7.A05(fbUserSession, 66612);
                Bundle bundle2 = this.mArguments;
                String str2 = "add";
                if (bundle2 != null && (string2 = bundle2.getString("arg_mode", "add")) != null) {
                    str2 = string2;
                }
                this.A07 = str2;
                Bundle bundle3 = this.mArguments;
                String str3 = "me_settings";
                if (bundle3 != null && (string = bundle3.getString("arg_entry_point", "me_settings")) != null) {
                    str3 = string;
                }
                this.A06 = str3;
                Bundle bundle4 = this.mArguments;
                if (bundle4 == null || (automatedResponseCustomQuestionModel = (AutomatedResponseCustomQuestionModel) bundle4.getParcelable("arg_editing_faq_model")) == null) {
                    return;
                }
                this.A02 = automatedResponseCustomQuestionModel;
                this.A04 = automatedResponseCustomQuestionModel.A03;
                this.A05 = automatedResponseCustomQuestionModel.A04;
                this.A08 = automatedResponseCustomQuestionModel.A05;
                GE2 ge2 = this.A01;
                if (ge2 == null) {
                    str = "faqLogger";
                } else {
                    String str4 = this.A06;
                    if (str4 == null) {
                        str = "entryPoint";
                    } else {
                        String str5 = this.A07;
                        if (str5 != null) {
                            FbUserSession fbUserSession2 = ge2.A00;
                            C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), C18M.A00(1643));
                            if (c62112rgA0A.isSampled()) {
                                C62112rg.A06(c62112rgA0A, "business_inbox_faq");
                                C30527ERg c30527ERg = new C30527ERg();
                                c30527ERg.A07("entrypoint", GE2.A00(str4));
                                c30527ERg.A03("is_adding_faq", Boolean.valueOf(str5.equals("add")));
                                C62112rg.A03(c30527ERg, c62112rgA0A, fbUserSession2);
                                return;
                            }
                            return;
                        }
                        str = "mode";
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC25831CFz
    public void A1d() {
        A1c();
        LithoView lithoView = this.A09;
        String str = "contentView";
        if (lithoView != null) {
            Context contextRequireContext = requireContext();
            FbUserSession fbUserSession = this.A00;
            if (fbUserSession == null) {
                str = "fbUserSession";
            } else {
                MigColorScheme migColorSchemeA0k = AbstractC22354AkF.A0k(this);
                String str2 = this.A06;
                if (str2 == null) {
                    str = "entryPoint";
                } else {
                    String str3 = this.A07;
                    if (str3 == null) {
                        str = "mode";
                    } else {
                        AutomatedResponseCustomQuestionModel automatedResponseCustomQuestionModel = this.A02;
                        if (automatedResponseCustomQuestionModel != null) {
                            C27152Cpj c27152Cpj = new C27152Cpj(contextRequireContext, this);
                            C25167BrY c25167BrY = new C25167BrY();
                            c25167BrY.A00 = fbUserSession;
                            c25167BrY.A03 = migColorSchemeA0k;
                            c25167BrY.A04 = str2;
                            c25167BrY.A05 = str3;
                            c25167BrY.A02 = automatedResponseCustomQuestionModel;
                            c25167BrY.A01 = c27152Cpj;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            lithoView.A11(c25167BrY);
                            A01(this);
                            return;
                        }
                        str = "editingFAQModel";
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA05 = AbstractC22358AkJ.A05(layoutInflater, 491566144);
        super.onCreateView(layoutInflater, viewGroup, bundle);
        CustomLinearLayout customLinearLayout = new CustomLinearLayout(requireContext());
        AbstractC22355AkG.A15(customLinearLayout, -1);
        customLinearLayout.setOrientation(1);
        Context context = customLinearLayout.getContext();
        LithoView lithoView = new LithoView(context, (AttributeSet) null);
        this.A0A = lithoView;
        ECI.A1C(lithoView, customLinearLayout);
        LithoView lithoView2 = new LithoView(context, (AttributeSet) null);
        this.A09 = lithoView2;
        customLinearLayout.addView(lithoView2, new LinearLayout.LayoutParams(-1, -1));
        C0DX.A08(-376052175, iA05);
        return customLinearLayout;
    }
}
