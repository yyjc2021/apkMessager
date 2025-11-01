package com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels;

import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.messaging.aibot.botpicker.ugcbot.voice.VoicePreviewPlayer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p000X.AbstractC12100Xa;
import p000X.AbstractC165607oQ;
import p000X.AbstractC18130li;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22360AkL;
import p000X.AbstractC22363AkO;
import p000X.AbstractC22364AkP;
import p000X.AbstractC27814D5p;
import p000X.AbstractC28041Cc;
import p000X.AbstractC42681u7;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.AnonymousClass067;
import p000X.BQF;
import p000X.BSQ;
import p000X.BSa;
import p000X.BSd;
import p000X.BTD;
import p000X.BUr;
import p000X.C03R;
import p000X.C06T;
import p000X.C0AX;
import p000X.C0Es;
import p000X.C0K4;
import p000X.C0WC;
import p000X.C0WF;
import p000X.C18N;
import p000X.C18P;
import p000X.C22381Akh;
import p000X.C22438Alc;
import p000X.C22454Alu;
import p000X.C22456Alw;
import p000X.C22550AnU;
import p000X.C22712AqD;
import p000X.C23896BPy;
import p000X.C23960BSx;
import p000X.C24750yX;
import p000X.C26186CWx;
import p000X.C273418w;
import p000X.C27855DAk;
import p000X.C28061Ce;
import p000X.C29020DlZ;
import p000X.C29027Dlp;
import p000X.C29040Dm2;
import p000X.C29053DmF;
import p000X.C2ON;
import p000X.C48c;
import p000X.C55322dd;
import p000X.C58472je;
import p000X.DK3;
import p000X.EZI;
import p000X.EnumC25885CIf;
import p000X.EnumC25886CIg;
import p000X.EnumC25960CLg;
import p000X.EnumC25983CMd;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC880948m;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class AiBotCreationViewModel extends AndroidViewModel {
    public Application A00;
    public C2ON A01;
    public FbUserSession A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C23896BPy A07;
    public C26186CWx A08;
    public EnumC25885CIf A09;
    public VoicePreviewPlayer A0A;
    public String A0B;
    public InterfaceC880948m A0C;
    public InterfaceC880948m A0D;
    public C0WC A0E;
    public C0WC A0F;
    public C0WC A0G;
    public C0WC A0H;
    public C0WC A0I;
    public C0WC A0J;
    public C0WC A0K;
    public C0WC A0L;
    public C0WC A0M;
    public C0WC A0N;
    public C0WC A0O;
    public C0WC A0P;
    public C0WC A0Q;
    public C0WC A0R;
    public C0WC A0S;
    public C0WC A0T;
    public C0WC A0U;
    public C0WC A0V;
    public C0WC A0W;
    public C0WC A0X;
    public C0WC A0Y;
    public C0WC A0Z;
    public C0WC A0a;
    public C0WF A0b;
    public C0WF A0c;
    public C0WF A0d;
    public C0WF A0e;
    public C0WF A0f;
    public C0WF A0g;
    public C0WF A0h;
    public boolean A0i;

    public static Context A00(AiBotCreationViewModel aiBotCreationViewModel) {
        Context applicationContext = aiBotCreationViewModel.A00.getApplicationContext();
        C24750yX.A0C(applicationContext);
        return applicationContext;
    }

    public static C2ON A01(C0K4 c0k4) {
        return ((AiBotCreationViewModel) c0k4.getValue()).A01;
    }

    /* JADX WARN: Removed duplicated region for block: B:149:0x016c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final EZI A02(EnumC25960CLg enumC25960CLg, AiBotCreationViewModel aiBotCreationViewModel, String str) {
        C58472je c58472jeA0H;
        C58472je c58472jeA0H2;
        String str2;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        String str3;
        String str4;
        String str5;
        C23896BPy c23896BPy = aiBotCreationViewModel.A07;
        List listA0g = null;
        str = null;
        String str6 = null;
        listA0g = null;
        if (c23896BPy != null) {
            EnumC25960CLg enumC25960CLgA02 = enumC25960CLg == null ? (EnumC25960CLg) AbstractC12100Xa.A0X(c23896BPy.A02) : AbstractC27814D5p.A02(c23896BPy, enumC25960CLg);
            if (enumC25960CLgA02 != null) {
                C58472je c58472jeA0H3 = AbstractC22352AkD.A0H(133);
                String str7 = enumC25960CLgA02.stepName;
                C24750yX.A0G(str7, 0);
                c58472jeA0H3.A0A("step_name", str7);
                String str8 = enumC25960CLgA02.stepType;
                C24750yX.A0G(str8, 0);
                c58472jeA0H3.A0A("step_type", str8);
                int iOrdinal = enumC25960CLgA02.ordinal();
                if (iOrdinal != 1) {
                    if (iOrdinal == 2) {
                        C0WC c0wc = aiBotCreationViewModel.A0L;
                        String str9 = ((BSd) c0wc.getValue()).A06;
                        if (str9 == null) {
                            str9 = ((BSd) c0wc.getValue()).A04;
                        }
                        String str10 = ((BSd) c0wc.getValue()).A05;
                        if (str10 == null) {
                            str10 = ((BSd) c0wc.getValue()).A03;
                        }
                        if (str9 == null || str10 == null || !AbstractC22357AkI.A0P(aiBotCreationViewModel.A03).A1E(aiBotCreationViewModel.A02)) {
                            c58472jeA0H = AbstractC22352AkD.A0H(131);
                            c58472jeA0H.A0A("IMAGE", ((BSa) aiBotCreationViewModel.A0N.getValue()).A06);
                        } else {
                            c58472jeA0H3 = AbstractC22352AkD.A0H(133);
                            EnumC25960CLg enumC25960CLg2 = EnumC25960CLg.A02;
                            String str11 = enumC25960CLg2.stepName;
                            C24750yX.A0G(str11, 0);
                            c58472jeA0H3.A0A("step_name", str11);
                            String str12 = enumC25960CLg2.stepType;
                            C24750yX.A0G(str12, 0);
                            c58472jeA0H3.A0A("step_type", str12);
                            C0WC c0wc2 = aiBotCreationViewModel.A0L;
                            C03R c03r = ((BSd) c0wc2.getValue()).A08;
                            C03R c03r2 = ((BSd) c0wc2.getValue()).A0A;
                            C03R c03r3 = ((BSd) c0wc2.getValue()).A07;
                            C03R c03r4 = ((BSd) c0wc2.getValue()).A09;
                            c58472jeA0H2 = null;
                            if (c03r3 != null) {
                                obj = c03r3.first;
                                obj2 = c03r3.second;
                            } else {
                                obj = null;
                                obj2 = null;
                            }
                            if (c03r4 != null) {
                                obj3 = c03r4.first;
                                obj4 = c03r4.second;
                            } else {
                                obj3 = null;
                                obj4 = null;
                            }
                            List listA0g2 = (obj == null || obj2 == null) ? null : AbstractC22364AkP.A0g(obj, obj2);
                            if (obj3 != null && obj4 != null) {
                                listA0g = AbstractC22364AkP.A0g(obj3, obj4);
                            }
                            if (c03r2 != null) {
                                boolean z = listA0g != null;
                                boolean z2 = (c03r == null || listA0g2 == null) ? false : true;
                                if (z || z2) {
                                    c58472jeA0H2 = AbstractC22352AkD.A0H(130);
                                    if (z) {
                                        c58472jeA0H2.A08("profile_picture_width", (Double) c03r2.first);
                                        c58472jeA0H2.A0B("profile_picture_center", listA0g);
                                    }
                                    if (z2) {
                                        AbstractC22364AkP.A0x(c58472jeA0H2, listA0g2, c03r);
                                    }
                                }
                                c58472jeA0H = AbstractC22352AkD.A0H(131);
                                c58472jeA0H.A0A("IMAGE", str10);
                                str2 = c58472jeA0H2 != null ? "AVATAR_CROPPING" : "PERSONALITY_PAGE";
                            }
                        }
                    } else if (iOrdinal != 3) {
                        if (iOrdinal == 4) {
                            c58472jeA0H = AbstractC22352AkD.A0H(131);
                            C22456Alw c22456AlwA03 = A03(aiBotCreationViewModel);
                            if (c22456AlwA03 != null) {
                                str6 = c22456AlwA03.A0B;
                            }
                        } else if (iOrdinal == 5) {
                            c58472jeA0H = AbstractC22352AkD.A0H(131);
                            C22456Alw c22456AlwA032 = A03(aiBotCreationViewModel);
                            if (c22456AlwA032 != null) {
                                str6 = c22456AlwA032.A0J;
                            }
                        }
                        c58472jeA0H.A0A("TEXT", str6);
                    } else {
                        c58472jeA0H3 = AbstractC22352AkD.A0H(133);
                        EnumC25960CLg enumC25960CLg3 = EnumC25960CLg.A0A;
                        String str13 = enumC25960CLg3.stepName;
                        C24750yX.A0G(str13, 0);
                        c58472jeA0H3.A0A("step_name", str13);
                        String str14 = enumC25960CLg3.stepType;
                        C24750yX.A0G(str14, 0);
                        c58472jeA0H3.A0A("step_type", str14);
                        BSQ bsq = ((C23960BSx) aiBotCreationViewModel.A0P.getValue()).A01;
                        if (bsq != null && (str3 = bsq.A03) != null && (str4 = bsq.A00) != null && bsq.A01 != null && (str5 = bsq.A02) != null) {
                            c58472jeA0H = AbstractC22352AkD.A0H(131);
                            AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
                            C24750yX.A0G(str3, 0);
                            C06T c06tA0Q = AbstractC93734aB.A0Q(anonymousClass067, str3, "voice_id");
                            String str15 = bsq.A04;
                            C24750yX.A0G(str15, 0);
                            C06T.A00(c06tA0Q, str15, "voice_selection_name");
                            C24750yX.A0G(str4, 0);
                            C06T.A00(c06tA0Q, str4, "voice_intensity");
                            C06T.A00(c06tA0Q, str5, "voice_sentiment");
                            AbstractC22354AkF.A1B(c06tA0Q, c58472jeA0H, "VOICE");
                        }
                    }
                    EZI ezi = new EZI(72);
                    ezi.A0A("persona_id", str);
                    ezi.A06(c58472jeA0H3, "step");
                    ezi.A06(c58472jeA0H, "input");
                    return ezi;
                }
                if (C18N.A1X(AbstractC22359AkK.A0k(AbstractC22357AkI.A0P(aiBotCreationViewModel.A03), aiBotCreationViewModel.A02), 72341650290908558L)) {
                    EnumC25960CLg enumC25960CLg4 = EnumC25960CLg.A07;
                    String str16 = enumC25960CLg4.stepName;
                    C24750yX.A0G(str16, 0);
                    c58472jeA0H3.A0A("step_name", str16);
                    String str17 = enumC25960CLg4.stepType;
                    C24750yX.A0G(str17, 0);
                    c58472jeA0H3.A0A("step_type", str17);
                }
                c58472jeA0H = AbstractC22352AkD.A0H(131);
                c58472jeA0H2 = AbstractC22352AkD.A0H(132);
                C0WC c0wc3 = aiBotCreationViewModel.A0K;
                List list = (List) ((C22454Alu) c0wc3.getValue()).A02;
                C24750yX.A0G(list, 0);
                c58472jeA0H2.A0B("personality_roles_vec", list);
                List list2 = (List) ((C22454Alu) c0wc3.getValue()).A03;
                C24750yX.A0G(list2, 0);
                c58472jeA0H2.A0B("personality_traits_vec", list2);
                c58472jeA0H.A06(c58472jeA0H2, str2);
                EZI ezi2 = new EZI(72);
                ezi2.A0A("persona_id", str);
                ezi2.A06(c58472jeA0H3, "step");
                ezi2.A06(c58472jeA0H, "input");
                return ezi2;
            }
        }
        return null;
    }

    public static C22456Alw A03(AiBotCreationViewModel aiBotCreationViewModel) {
        return (C22456Alw) aiBotCreationViewModel.A0G.getValue();
    }

    public static final String A04(EnumC25983CMd enumC25983CMd, Map map) {
        Object next;
        C24750yX.A0G(map, 1);
        Iterator itA12 = AnonymousClass001.A12(map);
        while (true) {
            if (!itA12.hasNext()) {
                next = null;
                break;
            }
            next = itA12.next();
            if (((Map.Entry) next).getValue() == enumC25983CMd) {
                break;
            }
        }
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            return (String) entry.getKey();
        }
        return null;
    }

    public static String A05(AiBotCreationViewModel aiBotCreationViewModel) {
        BQF bqf;
        C0WF c0wf = aiBotCreationViewModel.A0b;
        if (c0wf == null || (bqf = (BQF) c0wf.getValue()) == null) {
            return null;
        }
        return bqf.A06;
    }

    public static String A06(C0K4 c0k4) {
        return ((BQF) ((AiBotCreationViewModel) c0k4.getValue()).A0b.getValue()).A06;
    }

    public static String A07(C0K4 c0k4) {
        return ((AiBotCreationViewModel) c0k4.getValue()).A0H();
    }

    public static String A08(C0K4 c0k4) {
        return ((AiBotCreationViewModel) c0k4.getValue()).A0B;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C0Es A09(AiBotCreationViewModel aiBotCreationViewModel, String str, String str2, InterfaceC09350Kg interfaceC09350Kg, boolean z) {
        C22712AqD c22712AqD;
        Object value;
        String str3 = str;
        String str4 = str2;
        if (C22712AqD.A02(5, interfaceC09350Kg)) {
            c22712AqD = (C22712AqD) interfaceC09350Kg;
            int i = c22712AqD.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22712AqD.A00 = i - Integer.MIN_VALUE;
            } else {
                c22712AqD = new C22712AqD(aiBotCreationViewModel, interfaceC09350Kg, 5);
            }
        }
        Object obj = c22712AqD.A04;
        int i2 = c22712AqD.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            c22712AqD.A01 = aiBotCreationViewModel;
            c22712AqD.A02 = str;
            c22712AqD.A03 = str2;
            c22712AqD.A00 = 1;
            A0A(aiBotCreationViewModel, z);
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            str4 = (String) c22712AqD.A03;
            str3 = (String) c22712AqD.A02;
            aiBotCreationViewModel = (AiBotCreationViewModel) c22712AqD.A01;
            C0AX.A01(obj);
        }
        C0WC c0wc = aiBotCreationViewModel.A0L;
        do {
            value = c0wc.getValue();
        } while (!c0wc.AH4(value, BSd.A00(null, null, null, (BSd) value, null, null, str3, str4, null, null, null, null, null, null, 8179)));
        return C0Es.A00;
    }

    public static final C0Es A0A(AiBotCreationViewModel aiBotCreationViewModel, boolean z) {
        Object value;
        Object value2;
        C0WC c0wc = aiBotCreationViewModel.A0L;
        do {
            value = c0wc.getValue();
        } while (!c0wc.AH4(value, BSd.A00(null, null, null, (BSd) value, null, null, null, null, null, null, null, null, null, null, 7180)));
        if (z) {
            do {
                value2 = c0wc.getValue();
            } while (!c0wc.AH4(value2, BSd.A00(null, null, null, (BSd) value2, null, null, null, null, null, null, null, null, null, null, 1023)));
        }
        return C0Es.A00;
    }

    public static final void A0B(LifecycleOwner lifecycleOwner, AiBotCreationViewModel aiBotCreationViewModel, boolean z) {
        Object value;
        C22456Alw c22456Alw;
        Object value2;
        C0WC c0wc = aiBotCreationViewModel.A0G;
        do {
            value = c0wc.getValue();
            c22456Alw = (C22456Alw) value;
        } while (!c0wc.AH4(value, c22456Alw != null ? C22456Alw.A00(null, null, null, null, null, null, c22456Alw, null, null, null, null, null, null, null, null, null, null, -32769, 1, true, false, false, false, false, false, false) : null));
        C0WC c0wc2 = aiBotCreationViewModel.A0N;
        do {
            value2 = c0wc2.getValue();
        } while (!BSa.A00((BSa) value2, value2, c0wc2));
        AbstractC42681u7.A02(null, null, new C29040Dm2(aiBotCreationViewModel, lifecycleOwner, null, 1, z), ViewModelKt.getViewModelScope(aiBotCreationViewModel), 3);
    }

    public static final void A0C(AiBotCreationViewModel aiBotCreationViewModel) {
        Object value;
        C23960BSx c23960BSx;
        String str;
        String str2;
        String str3;
        C0WC c0wc = aiBotCreationViewModel.A0P;
        do {
            value = c0wc.getValue();
            c23960BSx = (C23960BSx) value;
            str = c23960BSx.A02;
            str2 = c23960BSx.A04;
            str3 = c23960BSx.A05;
        } while (!c0wc.AH4(value, C23960BSx.A00(c23960BSx.A01, null, str, str2, str3, c23960BSx.A03, c23960BSx.A07, c23960BSx.A06, c23960BSx.A08, c23960BSx.A09, c23960BSx.A0A)));
    }

    public static final void A0D(AiBotCreationViewModel aiBotCreationViewModel) throws Resources.NotFoundException {
        Context contextA08 = AbstractC22353AkE.A08(A00(aiBotCreationViewModel));
        String strA0k = AbstractC93744aC.A0k(contextA08.getResources(), 2132031089);
        new C55322dd(contextA08).A02();
        AbstractC165607oQ.A1G(contextA08, strA0k, 1);
    }

    public static final void A0E(AiBotCreationViewModel aiBotCreationViewModel, String str, String str2, String str3, String str4, List list, C03R c03r, boolean z) {
        AbstractC42681u7.A02(null, AbstractC22353AkE.A14(), new C29020DlZ(aiBotCreationViewModel, c03r, list, str2, str3, str4, str, null, 1, z), AbstractC22353AkE.A15(aiBotCreationViewModel, str2, 2), 2);
    }

    public static final void A0F(AiBotCreationViewModel aiBotCreationViewModel, List list, List list2, List list3) {
        Object value;
        String str;
        List list4;
        List list5;
        List list6;
        boolean z;
        String str2;
        C0WC c0wc = aiBotCreationViewModel.A0K;
        do {
            value = c0wc.getValue();
            C22454Alu c22454Alu = (C22454Alu) value;
            str = c22454Alu.A07;
            list4 = (List) c22454Alu.A03;
            list5 = (List) c22454Alu.A05;
            list6 = (List) c22454Alu.A01;
            z = c22454Alu.A08;
            str2 = c22454Alu.A06;
            AbstractC22363AkO.A0u(3, list4, list5, list3, list6);
        } while (!c0wc.AH4(value, new C22454Alu(str, str2, list, list2, list4, list5, list3, list6, z)));
    }

    public static final void A0G(AiBotCreationViewModel aiBotCreationViewModel, List list, List list2, List list3) {
        Object value;
        String str;
        List list4;
        List list5;
        List list6;
        boolean z;
        String str2;
        C0WC c0wc = aiBotCreationViewModel.A0K;
        do {
            value = c0wc.getValue();
            C22454Alu c22454Alu = (C22454Alu) value;
            str = c22454Alu.A07;
            list4 = (List) c22454Alu.A02;
            list5 = (List) c22454Alu.A04;
            list6 = (List) c22454Alu.A00;
            z = c22454Alu.A08;
            str2 = c22454Alu.A06;
            C18P.A1I(list4, list5);
            AbstractC93754aD.A1M(list6, list3);
        } while (!c0wc.AH4(value, new C22454Alu(str, str2, list4, list5, list, list2, list6, list3, z)));
    }

    public final String A0H() {
        String str;
        C23896BPy c23896BPy = this.A07;
        return (c23896BPy == null || (str = c23896BPy.A01) == null) ? "CUSTOM_AI" : str;
    }

    public final void A0I() {
        String str;
        C22456Alw c22456AlwA03 = A03(this);
        if (c22456AlwA03 != null && (str = c22456AlwA03.A0G) != null) {
            AbstractC42681u7.A02(null, AbstractC22353AkE.A14(), new C22550AnU(this, str, null, 3), ViewModelKt.getViewModelScope(this), 2);
            return;
        }
        C0WC c0wc = this.A0S;
        String strA0t = C18N.A0t(this.A00.getApplicationContext(), 2132018325);
        BUr bUr = new BUr();
        bUr.A00 = strA0t;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC22352AkD.A1W(c0wc, null, bUr);
    }

    public final void A0J() {
        C48c c48cA0A = C273418w.A0A(this.A05);
        C28061Ce c28061Ce = AbstractC28041Cc.A0B;
        c48cA0A.Co4(c28061Ce.A06("ugc_ai_bot_draft_persona_id_store_timestamp"));
        c48cA0A.commit();
        C48c c48cA0A2 = C273418w.A0A(this.A05);
        c48cA0A2.Co4(c28061Ce.A06("ugc_ai_bot_draft_persona_id"));
        c48cA0A2.commit();
    }

    public final void A0K(LifecycleOwner lifecycleOwner) {
        C24750yX.A0G(lifecycleOwner, 0);
        if (C18N.A1X(AbstractC22359AkK.A0k(AbstractC22357AkI.A0P(this.A03), this.A02), 72341650290908558L) && this.A0i) {
            this.A0i = false;
            C27855DAk.A00(400895045);
            A0B(lifecycleOwner, this, true);
        }
    }

    public final void A0L(LifecycleOwner lifecycleOwner, String str) {
        Object value;
        BTD btd;
        C0WC c0wc = this.A0H;
        do {
            value = c0wc.getValue();
            btd = (BTD) value;
        } while (!c0wc.AH4(value, new BTD(btd.A01, btd.A00, btd.A02, 1, true)));
        AbstractC42681u7.A02(null, null, C29053DmF.A01(this, lifecycleOwner, str, null, 5), ViewModelKt.getViewModelScope(this), 3);
    }

    public final void A0M(EnumC25886CIg enumC25886CIg, String str) {
        C22454Alu c22454Alu;
        if (str.length() == 0 || AbstractC18130li.A0Q(str) || (c22454Alu = (C22454Alu) this.A0K.getValue()) == null) {
            return;
        }
        if (enumC25886CIg == EnumC25886CIg.A02) {
            List list = (List) c22454Alu.A02;
            if (!list.contains(str)) {
                ArrayList arrayListA0v = AnonymousClass001.A0v(list);
                ArrayList arrayListA0r = AbstractC22352AkD.A0r(c22454Alu.A04);
                ArrayList arrayListA0r2 = AbstractC22352AkD.A0r(c22454Alu.A00);
                arrayListA0v.add(str);
                AbstractC22359AkK.A1S(str, arrayListA0r);
                AbstractC22359AkK.A1T(str, arrayListA0r2);
                A0F(this, arrayListA0v, arrayListA0r, arrayListA0r2);
                return;
            }
        }
        if (enumC25886CIg == EnumC25886CIg.A03) {
            List list2 = (List) c22454Alu.A03;
            if (list2.contains(str)) {
                return;
            }
            ArrayList arrayListA0v2 = AnonymousClass001.A0v(list2);
            ArrayList arrayListA0r3 = AbstractC22352AkD.A0r(c22454Alu.A05);
            ArrayList arrayListA0r4 = AbstractC22352AkD.A0r(c22454Alu.A01);
            arrayListA0v2.add(str);
            AbstractC22359AkK.A1S(str, arrayListA0r3);
            AbstractC22359AkK.A1T(str, arrayListA0r4);
            A0G(this, arrayListA0v2, arrayListA0r3, arrayListA0r4);
        }
    }

    public final void A0N(String str) {
        C22454Alu c22454Alu;
        Object value;
        C24750yX.A0G(str, 0);
        C0WC c0wc = this.A0G;
        C22456Alw c22456AlwA0Y = AbstractC22353AkE.A0Y(c0wc);
        if (c22456AlwA0Y == null || (c22454Alu = c22456AlwA0Y.A04) == null) {
            return;
        }
        ArrayList arrayListA0r = AbstractC22352AkD.A0r(c22454Alu.A05);
        arrayListA0r.add(str);
        C22454Alu c22454AluA00 = C22454Alu.A00(c22454Alu, null, null, null, AbstractC12100Xa.A0m(arrayListA0r), null, null, null, 503);
        do {
            value = c0wc.getValue();
        } while (!c0wc.AH4(value, AbstractC22360AkL.A0Z(c22454AluA00, value)));
    }

    public final void A0O(String str) {
        Object value;
        C22456Alw c22456Alw;
        C24750yX.A0G(str, 1);
        C0WC c0wc = this.A0G;
        do {
            value = c0wc.getValue();
            c22456Alw = (C22456Alw) value;
        } while (!c0wc.AH4(value, c22456Alw != null ? C22456Alw.A00(null, null, null, null, null, null, c22456Alw, null, null, null, null, null, null, null, null, null, null, -32769, 1, true, false, false, false, false, false, false) : null));
        this.A0a.D60(null);
        C22550AnU.A0D(this, str, ViewModelKt.getViewModelScope(this), 4);
    }

    public final void A0P(String str) {
        Object value;
        C22456Alw c22456Alw;
        C0WC c0wc = this.A0G;
        do {
            value = c0wc.getValue();
            c22456Alw = (C22456Alw) value;
        } while (!c0wc.AH4(value, c22456Alw != null ? C22456Alw.A00(null, null, null, null, null, null, c22456Alw, null, null, null, null, str, null, null, null, null, null, -17, 1, false, false, false, false, false, false, false) : null));
    }

    public final void A0Q(C03R c03r) {
        C22454Alu c22454Alu;
        Object value;
        C24750yX.A0G(c03r, 0);
        C0WC c0wc = this.A0G;
        C22456Alw c22456AlwA0Y = AbstractC22353AkE.A0Y(c0wc);
        if (c22456AlwA0Y == null || (c22454Alu = c22456AlwA0Y.A04) == null) {
            return;
        }
        ArrayList arrayListA0r = AbstractC22352AkD.A0r(c22454Alu.A03);
        arrayListA0r.add(c03r);
        C22454Alu c22454AluA00 = C22454Alu.A00(c22454Alu, null, null, null, null, AbstractC12100Xa.A0m(arrayListA0r), null, null, 495);
        do {
            value = c0wc.getValue();
        } while (!c0wc.AH4(value, AbstractC22360AkL.A0Z(c22454AluA00, value)));
    }

    public final void A0R(boolean z) {
        AbstractC42681u7.A02(null, AbstractC22353AkE.A14(), new C22438Alc(this, null, 1, z), ViewModelKt.getViewModelScope(this), 2);
    }

    public final void A0S(boolean z, String str) {
        String str2;
        (z ? this.A0U : this.A0V).D60(DK3.A00);
        C22456Alw c22456AlwA03 = A03(this);
        if (c22456AlwA03 == null || (str2 = c22456AlwA03.A0H) == null) {
            return;
        }
        AbstractC42681u7.A02(null, null, new C29027Dlp(this, str2, str, (InterfaceC09350Kg) null, 2, z), ViewModelKt.getViewModelScope(this), 3);
    }

    public final boolean A0T() {
        C22456Alw c22456AlwA03 = A03(this);
        if (c22456AlwA03 == null) {
            return false;
        }
        C22381Akh c22381Akh = c22456AlwA03.A03;
        C22454Alu c22454Alu = c22456AlwA03.A04;
        if (c22456AlwA03.A0V == c22456AlwA03.A0W) {
            String str = c22454Alu.A06;
            String strA04 = A04((EnumC25983CMd) c22381Akh.A06, (Map) c22381Akh.A01);
            if (strA04 == null) {
                strA04 = "";
            }
            if (C24750yX.areEqual(str, strA04)) {
                return false;
            }
        }
        return true;
    }

    public final boolean A0U() {
        if (A03(this) == null) {
            return false;
        }
        return !C24750yX.areEqual(r0.A04.A01, r0.A03.A02);
    }

    public final boolean A0V() {
        C22456Alw c22456AlwA03 = A03(this);
        if (c22456AlwA03 == null) {
            return false;
        }
        C22381Akh c22381Akh = c22456AlwA03.A03;
        C22454Alu c22454Alu = c22456AlwA03.A04;
        return (C24750yX.areEqual(c22454Alu.A07, c22381Akh.A07) && C24750yX.areEqual(c22454Alu.A04, c22381Akh.A04)) ? false : true;
    }

    public final boolean A0W() {
        C22456Alw c22456AlwA03 = A03(this);
        if (c22456AlwA03 == null) {
            return false;
        }
        C22381Akh c22381Akh = c22456AlwA03.A03;
        C22454Alu c22454Alu = c22456AlwA03.A04;
        return (C24750yX.areEqual(c22454Alu.A05, c22381Akh.A05) && C24750yX.areEqual(c22454Alu.A03, c22381Akh.A03)) ? false : true;
    }

    public final boolean A0X() {
        return !C24750yX.areEqual(((BSa) this.A0N.getValue()).A07, ((BSa) this.A0W.getValue()).A07);
    }

    public final boolean A0Y() {
        C22454Alu c22454Alu;
        C22456Alw c22456AlwA03 = A03(this);
        if (c22456AlwA03 == null || (c22454Alu = c22456AlwA03.A04) == null) {
            return false;
        }
        return C24750yX.areEqual(A04(EnumC25983CMd.ONLY_ME, (Map) c22454Alu.A00), c22454Alu.A06);
    }
}
