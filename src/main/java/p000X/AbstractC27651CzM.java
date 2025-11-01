package p000X;

import android.content.Context;
import android.os.Bundle;
import android.webkit.URLUtil;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels.AiBotCreationViewModel;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.repository.AiBotImmersiveRepository;
import com.facebook.messaging.aibot.nux.UgcCreationImageUploadNuxBottomSheetFragment;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.model.ImagineEditParams;
import com.meta.metaai.imagine.model.ImagineFeature;
import com.meta.metaai.imagine.model.ImagineSource;
import com.meta.metaai.imagine.model.MediaEditParams;
import com.meta.metaai.imagine.model.PromptParams;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* renamed from: X.CzM */
/* loaded from: classes6.dex */
public abstract class AbstractC27651CzM {
    public String A00;

    public static C56332fO A08(C0C c0c) {
        return C56332fO.A02(DA3.A00(C0C.A00(c0c)));
    }

    public void A09() {
        C0C c0c = (C0C) this;
        if (c0c.A09 == EnumC25885CIf.A02) {
            DA3 da3A0X = AbstractC22358AkJ.A0X(c0c.A06);
            AiBotCreationViewModel aiBotCreationViewModel = c0c.A0A;
            String str = aiBotCreationViewModel != null ? aiBotCreationViewModel.A0B : null;
            C2ON c2on = c0c.A02;
            C56332fO c56332fOA01 = DA3.A01(da3A0X);
            if (C0JZ.A00(c56332fOA01)) {
                AbstractC22352AkD.A1B(c56332fOA01, "edit_ai_details_screen_audience_row_clicked");
                c56332fOA01.A0C("session_id", str);
                c56332fOA01.A08(c2on, "entrypoint");
                c56332fOA01.Beo();
            }
        }
        if (c0c.A0B != null) {
            InterfaceC875145m interfaceC875145m = c0c.A04;
            C2ON c2on2 = c0c.A02;
            C24750yX.A0G(interfaceC875145m, 1);
            B5B b5b = new B5B();
            Bundle bundleA0G = C18N.A0G();
            if (c2on2 != null) {
                bundleA0G.putSerializable("UgcAudienceSelectionFragment.entry_point", c2on2);
            }
            b5b.setArguments(bundleA0G);
            AbstractC22352AkD.A18(b5b, interfaceC875145m, B5B.__redex_internal_original_name);
        }
    }

    public void A0A() {
        C0C c0c = (C0C) this;
        c0c.A04.Coh(c0c.A0D);
    }

    public void A0B() {
        String strA05;
        C23896BPy c23896BPy;
        C0C c0c = (C0C) this;
        AiBotCreationViewModel aiBotCreationViewModel = c0c.A0A;
        String str = (aiBotCreationViewModel == null || (c23896BPy = aiBotCreationViewModel.A07) == null) ? null : c23896BPy.A01;
        EnumC25885CIf enumC25885CIf = c0c.A09;
        int iOrdinal = enumC25885CIf.ordinal();
        if (iOrdinal == 0) {
            DA3 da3A0X = AbstractC22358AkJ.A0X(c0c.A06);
            strA05 = aiBotCreationViewModel != null ? aiBotCreationViewModel.A0B : null;
            C2ON c2on = c0c.A02;
            C62112rg c62112rgA02 = DA3.A02(da3A0X);
            if (c62112rgA02.isSampled()) {
                AbstractC22361AkM.A16(c2on, c62112rgA02, "edit_ai_details_image_edit_clicked", strA05);
                if (str != null) {
                    AbstractC22362AkN.A1I(c62112rgA02, str);
                }
                AbstractC22359AkK.A1G(c62112rgA02);
            }
        } else {
            if (iOrdinal != 1) {
                throw C18N.A16();
            }
            DA3 da3A0X2 = AbstractC22358AkJ.A0X(c0c.A06);
            strA05 = aiBotCreationViewModel != null ? AiBotCreationViewModel.A05(aiBotCreationViewModel) : null;
            C56332fO c56332fOA01 = DA3.A01(da3A0X2);
            if (C0JZ.A00(c56332fOA01)) {
                AbstractC22356AkH.A18(c56332fOA01, AbstractC22361AkM.A0k(c56332fOA01, "settings_main_screen_edit_profile_picture_clicked", strA05));
            }
        }
        if (c0c.A0B != null) {
            InterfaceC875145m interfaceC875145m = c0c.A04;
            C2ON c2on2 = c0c.A02;
            String string = enumC25885CIf.toString();
            C18P.A1J(interfaceC875145m, string);
            EnumC25885CIf enumC25885CIfValueOf = EnumC25885CIf.valueOf(string);
            B5N b5n = new B5N();
            Bundle bundleA0G = C18N.A0G();
            if (c2on2 != null) {
                bundleA0G.putSerializable("UgcProfileImageEditFragment.entry_point", c2on2);
                bundleA0G.putSerializable("UgcProfileImageEditFragment.creation_mode", enumC25885CIfValueOf);
            }
            if (str != null) {
                bundleA0G.putString("UgcProfileImageEditFragment.creation_type", str);
            }
            b5n.setArguments(bundleA0G);
            AbstractC22352AkD.A18(b5n, interfaceC875145m, B5N.__redex_internal_original_name);
        }
    }

    public void A0C() {
        C0WC c0wc;
        C22456Alw c22456AlwA0Y;
        C22454Alu c22454Alu;
        Object value;
        C22456Alw c22456Alw;
        Object value2;
        C22456Alw c22456Alw2;
        AiBotCreationViewModel aiBotCreationViewModel = ((C0C) this).A0A;
        if (aiBotCreationViewModel != null) {
            C0WC c0wc2 = aiBotCreationViewModel.A0F;
            String str = AbstractC22353AkE.A0P(c0wc2).A04;
            if (str == null || (c22456AlwA0Y = AbstractC22353AkE.A0Y((c0wc = aiBotCreationViewModel.A0G))) == null || (c22454Alu = c22456AlwA0Y.A04) == null) {
                return;
            }
            C22455Alv c22455AlvA0P = AbstractC22353AkE.A0P(c0wc2);
            String str2 = c22455AlvA0P.A05;
            if (str2 == null || AbstractC18130li.A0Q(str2)) {
                str2 = "";
            }
            C22454Alu c22454AluA00 = C22454Alu.A00(c22454Alu, null, str2, null, (List) c22455AlvA0P.A03, (List) c22455AlvA0P.A01, (List) c22455AlvA0P.A00, (List) c22455AlvA0P.A02, 263);
            do {
                value = c0wc.getValue();
                c22456Alw = (C22456Alw) value;
            } while (!c0wc.AH4(value, c22456Alw != null ? C22456Alw.A00(null, null, null, null, null, null, c22456Alw, null, null, null, null, null, null, str, null, null, null, -257, 1, false, false, false, false, false, false, false) : null));
            do {
                value2 = c0wc.getValue();
                c22456Alw2 = (C22456Alw) value2;
            } while (!c0wc.AH4(value2, c22456Alw2 != null ? C22456Alw.A00(null, null, null, c22454AluA00, null, null, c22456Alw2, null, null, null, null, null, null, null, null, null, null, -1025, 1, false, false, false, false, false, false, false) : null));
        }
    }

    public void A0D(int i, String str, boolean z) {
        C0C c0c = (C0C) this;
        C24750yX.A0G(str, 1);
        if (z) {
            DA3 da3A0X = AbstractC22358AkJ.A0X(c0c.A06);
            AiBotCreationViewModel aiBotCreationViewModel = c0c.A0A;
            String str2 = aiBotCreationViewModel != null ? aiBotCreationViewModel.A0B : null;
            C2ON c2on = c0c.A02;
            String strA01 = C0C.A01(c0c);
            String strA05 = aiBotCreationViewModel != null ? AiBotCreationViewModel.A05(aiBotCreationViewModel) : null;
            String string = c0c.A09.toString();
            C24750yX.A0G(string, 4);
            C62112rg c62112rgA02 = DA3.A02(da3A0X);
            if (c62112rgA02.isSampled()) {
                AbstractC22352AkD.A1D(c62112rgA02, "enhanced_creation_advanced_settings_add_instruction_clicked");
                AbstractC22352AkD.A1C(c62112rgA02, AbstractC22358AkJ.A0t(strA05));
                AbstractC22356AkH.A17(c2on, c62112rgA02, "session_id", str2);
                AbstractC22362AkN.A1J(c62112rgA02, "creation_mode", string, C18N.A17("flow_type", strA01));
                AbstractC22359AkK.A1G(c62112rgA02);
            }
        }
        if (c0c.A0B != null) {
            InterfaceC875145m interfaceC875145m = c0c.A04;
            C2ON c2on2 = c0c.A02;
            C24750yX.A0G(interfaceC875145m, 1);
            B5V b5v = new B5V();
            Bundle bundleA0G = C18N.A0G();
            if (c2on2 != null) {
                bundleA0G.putSerializable("UgcKnowledgeItemEditFlowFragment.entry_point", c2on2);
            }
            bundleA0G.putInt("UgcKnowledgeItemEditFlowFragment.index", i);
            bundleA0G.putString("UgcKnowledgeItemEditFlowFragment.initial_instruction", str);
            bundleA0G.putBoolean("UgcKnowledgeItemEditFlowFragment.is_advanced_settings", z);
            b5v.setArguments(bundleA0G);
            AbstractC22352AkD.A18(b5v, interfaceC875145m, B5V.__redex_internal_original_name);
        }
    }

    public void A0E(long j) {
        AbstractC272018e.A05(82664);
        FbUserSession fbUserSession = ((C0C) this).A03;
        C24750yX.A0G(fbUserSession, 1);
        ((CBL) AbstractC29061Hl.A06(fbUserSession, 82479)).A00(true, j);
        C272118f.A01(67762);
        if (!C34781ei.A0Y(fbUserSession)) {
            ((C27840D9e) AbstractC29061Hl.A06(fbUserSession, 82608)).A06 = String.valueOf(j);
        } else {
            AiBotImmersiveRepository aiBotImmersiveRepository = (AiBotImmersiveRepository) AbstractC29061Hl.A06(fbUserSession, 82609);
            aiBotImmersiveRepository.A09.add(String.valueOf(j));
        }
    }

    public void A0F(EnumC25960CLg enumC25960CLg, EnumC25885CIf enumC25885CIf) {
        C0WF c0wf;
        BQF bqf;
        String str;
        C2ON c2on;
        String str2;
        String strA0H;
        C62112rg c62112rgA02;
        Map mapA0y;
        C2ON c2on2;
        String str3;
        C0WC c0wc;
        BSa bSa;
        C0C c0c = (C0C) this;
        C24750yX.A0G(enumC25885CIf, 1);
        AiBotCreationViewModel aiBotCreationViewModel = c0c.A0A;
        String str4 = (aiBotCreationViewModel == null || (c0wc = aiBotCreationViewModel.A0N) == null || (bSa = (BSa) c0wc.getValue()) == null) ? null : bSa.A03;
        String str5 = str4;
        String str6 = "";
        if (enumC25960CLg == EnumC25960CLg.A02) {
            DA3 da3A0X = AbstractC22358AkJ.A0X(c0c.A06);
            C2ON c2on3 = c0c.A02;
            strA05 = aiBotCreationViewModel != null ? aiBotCreationViewModel.A0B : null;
            String strA01 = C0C.A01(c0c);
            if (str4 == null) {
                str5 = "";
            }
            C62112rg c62112rgA022 = DA3.A02(da3A0X);
            if (c62112rgA022.isSampled()) {
                AbstractC22361AkM.A15(c2on3, c62112rgA022, "enhanced_creation_avatar_screen_create_new_image_clicked", strA05);
                AbstractC22362AkN.A1J(c62112rgA022, "image_prompt", str5, C18N.A17("flow_type", strA01));
                AbstractC22359AkK.A1G(c62112rgA022);
            }
        } else if (enumC25885CIf == EnumC25885CIf.A02) {
            C272118f.A01(66034);
            boolean zA1X = C18N.A1X(C1CO.A05(c0c.A03), 72341650291170706L);
            DA3 da3A0X2 = AbstractC22358AkJ.A0X(c0c.A06);
            if (zA1X) {
                if (aiBotCreationViewModel != null) {
                    c2on2 = aiBotCreationViewModel.A01;
                    str3 = aiBotCreationViewModel.A0B;
                    strA05 = aiBotCreationViewModel.A0H();
                } else {
                    c2on2 = null;
                    str3 = null;
                }
                c62112rgA02 = DA3.A02(da3A0X2);
                if (c62112rgA02.isSampled()) {
                    AbstractC22361AkM.A15(c2on2, c62112rgA02, "edit_ai_details_replace_image_action_sheet_create_image_clicked", str3);
                    mapA0y = C18O.A0x("flow_type", strA05);
                    AbstractC22352AkD.A1E(c62112rgA02, mapA0y);
                    AbstractC22359AkK.A1G(c62112rgA02);
                }
            } else {
                C2ON c2on4 = c0c.A02;
                strA05 = aiBotCreationViewModel != null ? aiBotCreationViewModel.A0B : null;
                String strA012 = C0C.A01(c0c);
                if (str4 == null) {
                    str5 = "";
                }
                c62112rgA02 = DA3.A02(da3A0X2);
                if (c62112rgA02.isSampled()) {
                    AbstractC22361AkM.A15(c2on4, c62112rgA02, "edit_ai_details_create_new_image_clicked", strA05);
                    mapA0y = AbstractC93754aD.A0y("image_prompt", str5, C18N.A17("flow_type", strA012));
                    AbstractC22352AkD.A1E(c62112rgA02, mapA0y);
                    AbstractC22359AkK.A1G(c62112rgA02);
                }
            }
        } else if (enumC25885CIf == EnumC25885CIf.A03) {
            C272118f.A01(66034);
            boolean zA1X2 = C18N.A1X(C1CO.A05(c0c.A03), 72341650291367317L);
            DA3 da3A0X3 = AbstractC22358AkJ.A0X(c0c.A06);
            if (zA1X2) {
                if (aiBotCreationViewModel != null) {
                    c2on = aiBotCreationViewModel.A01;
                    str2 = aiBotCreationViewModel.A0B;
                    strA0H = aiBotCreationViewModel.A0H();
                    strA05 = AiBotCreationViewModel.A05(aiBotCreationViewModel);
                } else {
                    c2on = null;
                    str2 = null;
                    strA0H = null;
                }
                c62112rgA02 = DA3.A02(da3A0X3);
                if (c62112rgA02.isSampled()) {
                    AbstractC22361AkM.A15(c2on, c62112rgA02, "settings_main_screen_action_sheet_create_image_clicked", str2);
                    AbstractC22362AkN.A1I(c62112rgA02, strA0H);
                    AbstractC22352AkD.A1C(c62112rgA02, AbstractC22358AkJ.A0t(strA05));
                    AbstractC22359AkK.A1G(c62112rgA02);
                }
            } else {
                if (aiBotCreationViewModel != null && (c0wf = aiBotCreationViewModel.A0b) != null && (bqf = (BQF) c0wf.getValue()) != null && (str = bqf.A06) != null) {
                    str6 = str;
                }
                C56332fO c56332fOA01 = DA3.A01(da3A0X3);
                if (C0JZ.A00(c56332fOA01)) {
                    AbstractC22352AkD.A1B(c56332fOA01, "settings_main_screen_create_new_image_clicked");
                    AbstractC22356AkH.A18(c56332fOA01, AbstractC18180ln.A0g(str6));
                }
            }
        }
        C29967E3i c29967E3iA00 = C29967E3i.A00(c0c, 30);
        C272118f.A01(67762);
        FbUserSession fbUserSession = c0c.A03;
        if (C18N.A1X(C1CO.A0B(fbUserSession, 0), 36321052387263711L)) {
            C22367AkT c22367AkT = c0c.A0B;
            if (c22367AkT != null) {
                c22367AkT.A0M(c0c.A00, fbUserSession, null, CKZ.A03, aiBotCreationViewModel != null ? aiBotCreationViewModel.A0B : null, String.valueOf(str4), c29967E3iA00);
                return;
            }
            return;
        }
        C22367AkT c22367AkT2 = c0c.A0B;
        if (c22367AkT2 != null) {
            c22367AkT2.A0A(c0c.A00, c0c.A01, null, null, CKZ.A03, new PromptParams(str4, null, false, false, true, true), aiBotCreationViewModel != null ? aiBotCreationViewModel.A0B : null, c29967E3iA00, false, false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:98:0x00e5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0G(EnumC25960CLg enumC25960CLg, EnumC25885CIf enumC25885CIf) {
        AiBotCreationViewModel aiBotCreationViewModel;
        C2ON c2on;
        String str;
        String strA0H;
        String str2;
        C62112rg c62112rgA02;
        BQF bqf;
        C2ON c2on2;
        String str3;
        String strA0H2;
        C0C c0c = (C0C) this;
        C24750yX.A0G(enumC25885CIf, 1);
        if (enumC25960CLg == EnumC25960CLg.A02) {
            DA3 da3A0X = AbstractC22358AkJ.A0X(c0c.A06);
            aiBotCreationViewModel = c0c.A0A;
            String str4 = aiBotCreationViewModel != null ? aiBotCreationViewModel.A0B : null;
            C2ON c2on3 = c0c.A02;
            String strA0H3 = aiBotCreationViewModel != null ? aiBotCreationViewModel.A0H() : null;
            C62112rg c62112rgA022 = DA3.A02(da3A0X);
            if (c62112rgA022.isSampled()) {
                AbstractC22363AkO.A17(c2on3, c62112rgA022, strA0H3, "enhanced_creation_avatar_screen_upload_image_clicked", str4);
            }
        } else {
            EnumC25885CIf enumC25885CIf2 = EnumC25885CIf.A02;
            DA3 da3A0X2 = AbstractC22358AkJ.A0X(c0c.A06);
            aiBotCreationViewModel = c0c.A0A;
            if (enumC25885CIf == enumC25885CIf2) {
                if (aiBotCreationViewModel != null) {
                    c2on2 = aiBotCreationViewModel.A01;
                    str3 = aiBotCreationViewModel.A0B;
                    strA0H2 = aiBotCreationViewModel.A0H();
                } else {
                    c2on2 = null;
                    str3 = null;
                    strA0H2 = null;
                }
                C62112rg c62112rgA023 = DA3.A02(da3A0X2);
                if (c62112rgA023.isSampled()) {
                    AbstractC22363AkO.A17(c2on2, c62112rgA023, strA0H2, "edit_ai_details_replace_image_action_sheet_upload_image_clicked", str3);
                }
            } else {
                if (aiBotCreationViewModel != null) {
                    c2on = aiBotCreationViewModel.A01;
                    str = aiBotCreationViewModel.A0B;
                    strA0H = aiBotCreationViewModel.A0H();
                    C0WF c0wf = aiBotCreationViewModel.A0b;
                    if (c0wf != null && (bqf = (BQF) c0wf.getValue()) != null) {
                        str2 = bqf.A06;
                    }
                    c62112rgA02 = DA3.A02(da3A0X2);
                    if (c62112rgA02.isSampled()) {
                        AbstractC22361AkM.A15(c2on, c62112rgA02, "settings_main_screen_action_sheet_upload_image_clicked", str);
                        AbstractC22362AkN.A1I(c62112rgA02, strA0H);
                        AbstractC22352AkD.A1C(c62112rgA02, AbstractC22358AkJ.A0t(str2));
                        AbstractC22359AkK.A1G(c62112rgA02);
                    }
                } else {
                    c2on = null;
                    str = null;
                    strA0H = null;
                }
                str2 = null;
                c62112rgA02 = DA3.A02(da3A0X2);
                if (c62112rgA02.isSampled()) {
                }
            }
        }
        C22367AkT c22367AkT = c0c.A0B;
        if (c22367AkT != null) {
            Context context = c0c.A00;
            C0X0 c0x0 = c0c.A01;
            InterfaceC875145m interfaceC875145m = c0c.A04;
            C2ON c2on4 = c0c.A02;
            String str5 = aiBotCreationViewModel != null ? aiBotCreationViewModel.A0B : null;
            String strA01 = C0C.A01(c0c);
            C24750yX.A0G(context, 0);
            C24750yX.A0H(c0x0, 1, interfaceC875145m);
            C143036mS c143036mSA0Y = AbstractC22358AkJ.A0Y(context);
            FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(context);
            if (c143036mSA0Y.A0U(context, "AI_STUDIO_IMAGE_UPLOAD_NUX_CONSENT")) {
                AbstractC22352AkD.A18(new B5Y(), interfaceC875145m, B5Y.__redex_internal_original_name);
                return;
            }
            C33331bj c33331bj = BaseMigBottomSheetDialogFragment.A00;
            C22368AkU c22368AkU = new C22368AkU(14, interfaceC875145m, fbUserSessionA08, c22367AkT, context);
            C29676DwV c29676DwVA00 = C29676DwV.A00(c22367AkT, context, 27);
            UgcCreationImageUploadNuxBottomSheetFragment ugcCreationImageUploadNuxBottomSheetFragment = new UgcCreationImageUploadNuxBottomSheetFragment();
            Bundle bundleA0G = C18N.A0G();
            if (str5 != null) {
                bundleA0G.putString("session_id", str5);
            }
            bundleA0G.putString("flow_type", strA01);
            if (c2on4 != null) {
                bundleA0G.putSerializable("entry_point", c2on4);
            }
            ugcCreationImageUploadNuxBottomSheetFragment.setArguments(bundleA0G);
            ugcCreationImageUploadNuxBottomSheetFragment.A02 = c22368AkU;
            ugcCreationImageUploadNuxBottomSheetFragment.A03 = c29676DwVA00;
            ugcCreationImageUploadNuxBottomSheetFragment.A0x(c0x0, "UgcCreationImageUploadNuxBottomSheetFragment");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0H(EnumC25960CLg enumC25960CLg, EnumC25885CIf enumC25885CIf, Function0 function0, Function0 function02) {
        C2ON c2on;
        String str;
        String strA0H;
        C62112rg c62112rgA02;
        C2ON c2on2;
        String str2;
        String str3;
        C0C c0c = (C0C) this;
        if (enumC25960CLg == EnumC25960CLg.A02) {
            DA3 da3A0X = AbstractC22358AkJ.A0X(c0c.A06);
            AiBotCreationViewModel aiBotCreationViewModel = c0c.A0A;
            str2 = aiBotCreationViewModel != null ? aiBotCreationViewModel.A0B : null;
            c2on2 = c0c.A02;
            strA05 = aiBotCreationViewModel != null ? aiBotCreationViewModel.A0H() : null;
            c62112rgA02 = DA3.A02(da3A0X);
            if (c62112rgA02.isSampled()) {
                str3 = "enhanced_creation_avatar_screen_crop_image_clicked";
                AbstractC22361AkM.A15(c2on2, c62112rgA02, str3, str2);
                AbstractC22362AkN.A1I(c62112rgA02, strA05);
            }
            if (c0c.A0B != null) {
                InterfaceC875145m interfaceC875145m = c0c.A04;
                C24750yX.A0G(interfaceC875145m, 0);
                C27097Coo c27097Coo = new C27097Coo(function0, function02);
                B5Z b5z = new B5Z();
                b5z.A08 = c27097Coo;
                AbstractC22352AkD.A18(b5z, interfaceC875145m, B5Z.__redex_internal_original_name);
                return;
            }
            return;
        }
        EnumC25885CIf enumC25885CIf2 = EnumC25885CIf.A02;
        DA3 da3A0X2 = AbstractC22358AkJ.A0X(c0c.A06);
        AiBotCreationViewModel aiBotCreationViewModel2 = c0c.A0A;
        if (enumC25885CIf == enumC25885CIf2) {
            if (aiBotCreationViewModel2 != null) {
                c2on2 = aiBotCreationViewModel2.A01;
                str2 = aiBotCreationViewModel2.A0B;
                strA05 = aiBotCreationViewModel2.A0H();
            } else {
                c2on2 = null;
                str2 = null;
            }
            c62112rgA02 = DA3.A02(da3A0X2);
            if (c62112rgA02.isSampled()) {
                str3 = "edit_ai_details_replace_image_action_sheet_crop_image_clicked";
                AbstractC22361AkM.A15(c2on2, c62112rgA02, str3, str2);
                AbstractC22362AkN.A1I(c62112rgA02, strA05);
            }
        } else {
            if (aiBotCreationViewModel2 != null) {
                c2on = aiBotCreationViewModel2.A01;
                str = aiBotCreationViewModel2.A0B;
                strA0H = aiBotCreationViewModel2.A0H();
                strA05 = AiBotCreationViewModel.A05(aiBotCreationViewModel2);
            } else {
                c2on = null;
                str = null;
                strA0H = null;
            }
            c62112rgA02 = DA3.A02(da3A0X2);
            if (c62112rgA02.isSampled()) {
                AbstractC22361AkM.A15(c2on, c62112rgA02, "settings_main_screen_action_sheet_crop_image_clicked", str);
                AbstractC22362AkN.A1I(c62112rgA02, strA0H);
                AbstractC22352AkD.A1C(c62112rgA02, AbstractC22358AkJ.A0t(strA05));
            }
        }
        if (c0c.A0B != null) {
        }
        AbstractC22359AkK.A1G(c62112rgA02);
        if (c0c.A0B != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x0037 A[PHI: r12
      0x0037: PHI (r12v4 java.lang.String) = (r12v0 java.lang.String), (r12v5 java.lang.String) binds: [B:124:0x0035, B:122:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:201:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x01ec A[PHI: r12
      0x01ec: PHI (r12v1 java.lang.String) = (r12v0 java.lang.String), (r12v4 java.lang.String), (r12v4 java.lang.String) binds: [B:124:0x0035, B:126:0x0039, B:128:0x0041] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0I(EnumC25960CLg enumC25960CLg, EnumC25885CIf enumC25885CIf, boolean z, boolean z2, boolean z3) {
        String str;
        String str2;
        C2ON c2on;
        String str3;
        String strA0H;
        String str4;
        C62112rg c62112rgA02;
        BQF bqf;
        C2ON c2on2;
        String str5;
        String strA0H2;
        C0WC c0wc;
        BSa bSa;
        BSa bSa2;
        C0WC c0wc2;
        BSa bSa3;
        C0WC c0wc3;
        BSa bSa4;
        C0C c0c = (C0C) this;
        C24750yX.A0G(enumC25885CIf, 3);
        AiBotCreationViewModel aiBotCreationViewModel = c0c.A0A;
        String str6 = (aiBotCreationViewModel == null || (c0wc3 = aiBotCreationViewModel.A0N) == null || (bSa4 = (BSa) c0wc3.getValue()) == null) ? null : bSa4.A06;
        if (str6 == null) {
            str6 = "";
        }
        if (aiBotCreationViewModel == null || (c0wc2 = aiBotCreationViewModel.A0N) == null || (bSa3 = (BSa) c0wc2.getValue()) == null || (str = bSa3.A00) == null) {
            str = "";
            if (aiBotCreationViewModel != null) {
                C0WC c0wc4 = aiBotCreationViewModel.A0N;
                str2 = (c0wc4 == null || (bSa2 = (BSa) c0wc4.getValue()) == null) ? null : bSa2.A03;
            }
        }
        if (z) {
            String strA0i = C18P.A0i();
            if (!z2 || z3) {
                str6 = (aiBotCreationViewModel == null || (c0wc = aiBotCreationViewModel.A0N) == null || (bSa = (BSa) c0wc.getValue()) == null) ? null : bSa.A04;
            }
            DA3 da3A0X = AbstractC22358AkJ.A0X(c0c.A06);
            C2ON c2on3 = c0c.A02;
            String str7 = aiBotCreationViewModel != null ? aiBotCreationViewModel.A0B : null;
            String strA01 = C0C.A01(c0c);
            String str8 = str2;
            if (str2 == null) {
                str8 = "";
            }
            da3A0X.A06(c2on3, str7, strA01, str8, strA0i);
            if (str6 == null) {
                if (aiBotCreationViewModel != null) {
                    aiBotCreationViewModel.A0S(false, strA0i);
                    return;
                }
                return;
            } else {
                boolean zIsFileUrl = URLUtil.isFileUrl(str);
                if (zIsFileUrl) {
                    str6 = "";
                }
                C0C.A06(c0c, str6, str, str2 != null ? str2 : "", strA0i, C22602AoL.A01(c0c, 13), zIsFileUrl);
                return;
            }
        }
        if (enumC25960CLg == EnumC25960CLg.A02) {
            DA3 da3A0X2 = AbstractC22358AkJ.A0X(c0c.A06);
            C2ON c2on4 = c0c.A02;
            String str9 = aiBotCreationViewModel != null ? aiBotCreationViewModel.A0B : null;
            String strA012 = C0C.A01(c0c);
            String str10 = str2;
            if (str2 == null) {
                str10 = "";
            }
            da3A0X2.A06(c2on4, str9, strA012, str10, null);
        } else {
            C272118f.A01(66034);
            if (C18N.A1X(AbstractC93734aB.A0o(c0c.A03, 0), 72341650291170706L) && enumC25885CIf == EnumC25885CIf.A02) {
                DA3 da3A0X3 = AbstractC22358AkJ.A0X(c0c.A06);
                if (aiBotCreationViewModel != null) {
                    c2on2 = aiBotCreationViewModel.A01;
                    str5 = aiBotCreationViewModel.A0B;
                    strA0H2 = aiBotCreationViewModel.A0H();
                } else {
                    c2on2 = null;
                    str5 = null;
                    strA0H2 = null;
                }
                C62112rg c62112rgA022 = DA3.A02(da3A0X3);
                if (c62112rgA022.isSampled()) {
                    AbstractC22363AkO.A17(c2on2, c62112rgA022, strA0H2, "edit_ai_details_replace_image_action_sheet_edit_image_clicked", str5);
                }
            } else if (C18N.A1X(C1CO.A03(), 72341650291367317L) && enumC25885CIf == EnumC25885CIf.A03) {
                DA3 da3A0X4 = AbstractC22358AkJ.A0X(c0c.A06);
                if (aiBotCreationViewModel != null) {
                    c2on = aiBotCreationViewModel.A01;
                    str3 = aiBotCreationViewModel.A0B;
                    strA0H = aiBotCreationViewModel.A0H();
                    C0WF c0wf = aiBotCreationViewModel.A0b;
                    if (c0wf != null && (bqf = (BQF) c0wf.getValue()) != null) {
                        str4 = bqf.A06;
                    }
                    c62112rgA02 = DA3.A02(da3A0X4);
                    if (c62112rgA02.isSampled()) {
                        AbstractC22361AkM.A15(c2on, c62112rgA02, "settings_main_screen_action_sheet_edit_image_clicked", str3);
                        AbstractC22362AkN.A1I(c62112rgA02, strA0H);
                        AbstractC22352AkD.A1C(c62112rgA02, AbstractC22358AkJ.A0t(str4));
                        AbstractC22359AkK.A1G(c62112rgA02);
                    }
                } else {
                    c2on = null;
                    str3 = null;
                    strA0H = null;
                }
                str4 = null;
                c62112rgA02 = DA3.A02(da3A0X4);
                if (c62112rgA02.isSampled()) {
                }
            }
        }
        String str11 = null;
        MediaEditParams mediaEditParams = new MediaEditParams(null, false, null, null, C0RG.A0N, C0RG.A0C, str6, str, str2, null, null, null, null, C17700kr.A00, false, false);
        if (c0c.A0B != null) {
            Context context = c0c.A00;
            CKZ ckz = CKZ.A03;
            if (aiBotCreationViewModel != null) {
                str11 = aiBotCreationViewModel.A0B;
            }
            C29967E3i c29967E3iA00 = C29967E3i.A00(c0c, 31);
            C24750yX.A0G(context, 0);
            FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(context);
            ImagineSource imagineSourceA00 = AbstractC40477JFw.A00(ckz);
            ImagineFeature imagineFeature = ImagineFeature.A06;
            ImageAspectRatio imageAspectRatio = ImageAspectRatio.A02;
            String strA0e = C18O.A0e();
            ImagineEditParams imagineEditParams = new ImagineEditParams(null, imageAspectRatio, imagineFeature, imagineSourceA00, mediaEditParams, null, null, new MetaAILoggingParams(EnumC40066Izg.MISC, null, strA0e, str11, null, null, null, null, null, null, null), null, C0RG.A01, null, null, str11, strA0e, false, true, false, false, false, false, false);
            KOL kol = new KOL(c29967E3iA00, 0);
            C24750yX.A0G(fbUserSessionA08, 0);
            AbstractC42014Jtp.A06(context, fbUserSessionA08, imagineEditParams, kol, E3O.A00);
        }
    }

    public void A0J(EnumC25960CLg enumC25960CLg, String str) {
        String str2;
        C2ON c2on;
        String strA01;
        C62112rg c62112rgA02;
        String str3;
        C0C c0c = (C0C) this;
        int iOrdinal = enumC25960CLg == null ? -1 : enumC25960CLg.ordinal();
        if (iOrdinal != 4) {
            DA3 da3A0X = AbstractC22358AkJ.A0X(c0c.A06);
            AiBotCreationViewModel aiBotCreationViewModel = c0c.A0A;
            if (iOrdinal != 5) {
                str2 = aiBotCreationViewModel != null ? aiBotCreationViewModel.A0B : null;
                C2ON c2on2 = c0c.A02;
                String strA012 = C0C.A01(c0c);
                c62112rgA02 = DA3.A02(da3A0X);
                if (c62112rgA02.isSampled()) {
                    AbstractC22362AkN.A1J(c62112rgA02, "topic", str, AbstractC22360AkL.A0v(c62112rgA02, strA012, "enhanced_creation_description_suggestion_clicked"));
                    AbstractC22356AkH.A17(c2on2, c62112rgA02, "session_id", str2);
                    c62112rgA02.A7f("canonical_nav_chain", AbstractC55752eO.A00);
                    c62112rgA02.Beo();
                }
                return;
            }
            str2 = aiBotCreationViewModel != null ? aiBotCreationViewModel.A0B : null;
            c2on = c0c.A02;
            strA01 = C0C.A01(c0c);
            c62112rgA02 = DA3.A02(da3A0X);
            if (!c62112rgA02.isSampled()) {
                return;
            } else {
                str3 = "enhanced_creation_introduction_suggestion_clicked";
            }
        } else {
            DA3 da3A0X2 = AbstractC22358AkJ.A0X(c0c.A06);
            AiBotCreationViewModel aiBotCreationViewModel2 = c0c.A0A;
            str2 = aiBotCreationViewModel2 != null ? aiBotCreationViewModel2.A0B : null;
            c2on = c0c.A02;
            strA01 = C0C.A01(c0c);
            c62112rgA02 = DA3.A02(da3A0X2);
            if (!c62112rgA02.isSampled()) {
                return;
            } else {
                str3 = "ai_name_screen_suggestion_clicked";
            }
        }
        AbstractC22362AkN.A1J(c62112rgA02, "suggestion_text", str, AbstractC22360AkL.A0v(c62112rgA02, strA01, str3));
        AbstractC22356AkH.A17(c2on, c62112rgA02, "session_id", str2);
        c62112rgA02.A7f("canonical_nav_chain", AbstractC55752eO.A00);
        c62112rgA02.Beo();
    }

    public void A0K(C03R c03r, int i, boolean z) {
        C0C c0c = (C0C) this;
        C24750yX.A0G(c03r, 1);
        if (c0c.A0B != null) {
            InterfaceC875145m interfaceC875145m = c0c.A04;
            C2ON c2on = c0c.A02;
            C24750yX.A0G(interfaceC875145m, 1);
            B5V b5v = new B5V();
            Bundle bundleA0G = C18N.A0G();
            if (c2on != null) {
                bundleA0G.putSerializable("UgcKnowledgeItemEditFlowFragment.entry_point", c2on);
            }
            bundleA0G.putInt("UgcKnowledgeItemEditFlowFragment.index", i);
            bundleA0G.putSerializable("UgcKnowledgeItemEditFlowFragment.initial_dialogue", c03r);
            bundleA0G.putBoolean("UgcKnowledgeItemEditFlowFragment.is_advanced_settings", z);
            b5v.setArguments(bundleA0G);
            AbstractC22352AkD.A18(b5v, interfaceC875145m, B5V.__redex_internal_original_name);
        }
    }

    public void A0L(boolean z, boolean z2) {
        String str;
        C0C c0c = (C0C) this;
        DA3 da3A0X = AbstractC22358AkJ.A0X(c0c.A06);
        AiBotCreationViewModel aiBotCreationViewModel = c0c.A0A;
        C2ON c2on = null;
        if (aiBotCreationViewModel != null) {
            str = aiBotCreationViewModel.A0B;
            c2on = aiBotCreationViewModel.A01;
        } else {
            str = null;
        }
        da3A0X.A04(c2on, str, "Review");
        C0C.A03(c0c, 2132018422, 2132018421, z, z2);
    }

    public boolean A0M() {
        C22456Alw c22456AlwA03;
        String str;
        BTM btm;
        String str2;
        String str3;
        String str4;
        AiBotCreationViewModel aiBotCreationViewModel = ((C0C) this).A0A;
        if (aiBotCreationViewModel == null || (c22456AlwA03 = AiBotCreationViewModel.A03(aiBotCreationViewModel)) == null || (str = c22456AlwA03.A0B) == null || str.length() == 0 || (btm = c22456AlwA03.A05) == null || (str2 = btm.A03) == null || str2.length() == 0 || (str3 = c22456AlwA03.A0J) == null || str3.length() == 0 || aiBotCreationViewModel.A09 != EnumC25885CIf.A03 || (str4 = c22456AlwA03.A04.A07) == null || str4.length() == 0) {
            return false;
        }
        if (AiBotCreationViewModel.A03(aiBotCreationViewModel) != null && (!C24750yX.areEqual(r0.A0B, r0.A0E))) {
            return true;
        }
        if (AiBotCreationViewModel.A03(aiBotCreationViewModel) != null && (!C24750yX.areEqual(r0.A05, r0.A06))) {
            return true;
        }
        if ((AiBotCreationViewModel.A03(aiBotCreationViewModel) != null && (!C24750yX.areEqual(r0.A0J, r0.A0F))) || aiBotCreationViewModel.A0T() || aiBotCreationViewModel.A0W() || aiBotCreationViewModel.A0V() || aiBotCreationViewModel.A0U() || aiBotCreationViewModel.A0X()) {
            return true;
        }
        BSQ bsq = ((C23960BSx) aiBotCreationViewModel.A0P.getValue()).A01;
        String str5 = bsq != null ? bsq.A03 : null;
        if (!C24750yX.areEqual(str5, ((C23960BSx) aiBotCreationViewModel.A0X.getValue()).A01 != null ? r1.A03 : null)) {
            return true;
        }
        C22456Alw c22456AlwA032 = AiBotCreationViewModel.A03(aiBotCreationViewModel);
        if (c22456AlwA032 != null && c22456AlwA032.A0S != c22456AlwA032.A0Q) {
            return true;
        }
        C22456Alw c22456AlwA033 = AiBotCreationViewModel.A03(aiBotCreationViewModel);
        if (c22456AlwA033 != null && c22456AlwA033.A0R != c22456AlwA033.A0P) {
            return true;
        }
        C22456Alw c22456AlwA034 = AiBotCreationViewModel.A03(aiBotCreationViewModel);
        return (c22456AlwA034 == null || c22456AlwA034.A0O == c22456AlwA034.A0K) ? false : true;
    }

    public boolean A0N(EnumC25885CIf enumC25885CIf) {
        C22454Alu c22454Alu;
        C22454Alu c22454Alu2;
        C22454Alu c22454Alu3;
        C22454Alu c22454Alu4;
        C22454Alu c22454Alu5;
        String str;
        C24750yX.A0G(enumC25885CIf, 0);
        AiBotCreationViewModel aiBotCreationViewModel = ((C0C) this).A0A;
        if (aiBotCreationViewModel != null) {
            C0WC c0wc = aiBotCreationViewModel.A0F;
            String str2 = AbstractC22353AkE.A0P(c0wc).A04;
            if (str2 != null && !AbstractC18130li.A0Q(str2) && (enumC25885CIf == EnumC25885CIf.A02 || ((str = AbstractC22353AkE.A0P(c0wc).A05) != null && !AbstractC18130li.A0Q(str)))) {
                String str3 = AbstractC22353AkE.A0P(c0wc).A04;
                C0WC c0wc2 = aiBotCreationViewModel.A0G;
                C22456Alw c22456AlwA0Y = AbstractC22353AkE.A0Y(c0wc2);
                Object obj = null;
                if (!C24750yX.areEqual(str3, c22456AlwA0Y != null ? c22456AlwA0Y.A0J : null)) {
                    return true;
                }
                String str4 = AbstractC22353AkE.A0P(c0wc).A05;
                C22456Alw c22456AlwA0Y2 = AbstractC22353AkE.A0Y(c0wc2);
                if (!C24750yX.areEqual(str4, (c22456AlwA0Y2 == null || (c22454Alu5 = c22456AlwA0Y2.A04) == null) ? null : c22454Alu5.A07)) {
                    return true;
                }
                Object obj2 = AbstractC22353AkE.A0P(c0wc).A02;
                C22456Alw c22456AlwA0Y3 = AbstractC22353AkE.A0Y(c0wc2);
                if (!C24750yX.areEqual(obj2, (c22456AlwA0Y3 == null || (c22454Alu4 = c22456AlwA0Y3.A04) == null) ? null : c22454Alu4.A04)) {
                    return true;
                }
                Object obj3 = AbstractC22353AkE.A0P(c0wc).A03;
                C22456Alw c22456AlwA0Y4 = AbstractC22353AkE.A0Y(c0wc2);
                if (!C24750yX.areEqual(obj3, (c22456AlwA0Y4 == null || (c22454Alu3 = c22456AlwA0Y4.A04) == null) ? null : c22454Alu3.A05)) {
                    return true;
                }
                Object obj4 = AbstractC22353AkE.A0P(c0wc).A01;
                C22456Alw c22456AlwA0Y5 = AbstractC22353AkE.A0Y(c0wc2);
                if (!C24750yX.areEqual(obj4, (c22456AlwA0Y5 == null || (c22454Alu2 = c22456AlwA0Y5.A04) == null) ? null : c22454Alu2.A03)) {
                    return true;
                }
                Object obj5 = AbstractC22353AkE.A0P(c0wc).A00;
                C22456Alw c22456AlwA0Y6 = AbstractC22353AkE.A0Y(c0wc2);
                if (c22456AlwA0Y6 != null && (c22454Alu = c22456AlwA0Y6.A04) != null) {
                    obj = c22454Alu.A01;
                }
                if (!C24750yX.areEqual(obj5, obj)) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AbstractC27651CzM) {
            return C24750yX.areEqual(this.A00, ((AbstractC27651CzM) obj).A00);
        }
        return false;
    }

    public int hashCode() {
        return this.A00.hashCode();
    }
}
