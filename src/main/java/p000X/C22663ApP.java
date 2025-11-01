package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewTreeObserver;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.presence.api.model.LightweightInteractions;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.api.model.NotePromptResponse;
import com.facebook.presence.note.models.MentionData;
import com.facebook.presence.note.p096ui.creation.NotesCreationFragment;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.mapbox.mapboxsdk.C0424R;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.ApP */
/* loaded from: classes6.dex */
public final class C22663ApP extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f994$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22663ApP(Object obj, int i) {
        super(1);
        this.f994$t = i;
        this.A00 = obj;
    }

    public static Object A00(Object obj, C22663ApP c22663ApP) {
        C24750yX.A0G(obj, 0);
        return c22663ApP.A00;
    }

    public static C22663ApP A01(Object obj, int i) {
        return new C22663ApP(obj, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:229:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x04be  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x04c2  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws NumberFormatException {
        Function0 function0;
        MentionData mentionData;
        String str;
        boolean z;
        NotesCreationFragment notesCreationFragment;
        boolean z2;
        BSc bScA00;
        User user;
        EB5 eb5;
        User user2;
        EB5 eb52;
        C112665Pu c112665Pu;
        EB5 eb53;
        int i;
        C2JG c2jg;
        boolean z3;
        C81433qH c81433qH;
        EnumC131656Hr enumC131656Hr;
        EnumC56827SXp enumC56827SXp;
        long jA00;
        C2KS c2ks;
        EnumC81693qi enumC81693qi;
        C2KL c2kl;
        C2KN c2knA05;
        C2KO c2ko;
        EnumC81763qp enumC81763qpA07;
        long j;
        boolean z4;
        long j2;
        int i2;
        B55 b55;
        View view;
        switch (this.f994$t) {
            case 0:
                C25121Bqo c25121Bqo = (C25121Bqo) this.A00;
                C81443qI c81443qI = c25121Bqo.A07;
                FbUserSession fbUserSession = c25121Bqo.A04;
                EnumC131656Hr enumC131656Hr2 = c25121Bqo.A03;
                EnumC81693qi enumC81693qi2 = c25121Bqo.A02;
                Long l = c25121Bqo.A0A;
                EnumC26005CNf enumC26005CNfA00 = AbstractC26552Cfa.A00(c25121Bqo.A08);
                C24750yX.A0G(fbUserSession, 0);
                C2KN c2kn = C2KN.A0M;
                C2KO c2ko2 = C2KO.A0m;
                C2KS c2ks2 = C2KS.A06;
                C81443qI.A02(enumC26005CNfA00, EnumC81693qi.A0G, enumC81693qi2, null, enumC131656Hr2, c2kn, c2ko2, c2ks2, c81443qI, null, l, null, null, null, null, null);
                int i3 = c25121Bqo.A00;
                C81443qI.A02(null, EnumC81693qi.A0j, enumC81693qi2, i3 != 3 ? i3 != 6 ? i3 != 12 ? EnumC26006CNg.TWENTY_FOUR_HOURS : EnumC26006CNg.TWELVE_HOURS : EnumC26006CNg.SIX_HOURS : EnumC26006CNg.THREE_HOURS, enumC131656Hr2, c2kn, c2ko2, c2ks2, c81443qI, null, l, null, null, null, null, null);
                return C0Es.A00;
            case 1:
                AbstractC22352AkD.A1U(A00(obj, this), obj);
                return C0Es.A00;
            case 2:
                if (AnonymousClass001.A1U(obj) && (view = (b55 = (B55) this.A00).mView) != null) {
                    view.post(new RunnableC28652Deb(b55));
                }
                return C0Es.A00;
            case 3:
                Function0 function02 = (Function0) obj;
                ((B55) A00(function02, this)).A0I = function02;
                return C0Es.A00;
            case 4:
                Function0 function03 = (Function0) obj;
                ((B55) A00(function03, this)).A0J = function03;
                return C0Es.A00;
            case 5:
                C25145BrC c25145BrC = (C25145BrC) this.A00;
                if (c25145BrC.A0A.A0A) {
                    c25145BrC.A0C.CGZ();
                }
                return C0Es.A00;
            case 6:
                C24750yX.A0G(obj, 0);
                C25145BrC c25145BrC2 = (C25145BrC) this.A00;
                c81433qH = c25145BrC2.A09;
                BS3 bs3 = c25145BrC2.A0A;
                enumC131656Hr = bs3.A02;
                enumC56827SXp = bs3.A03;
                boolean z5 = bs3.A0A;
                Note note = c25145BrC2.A07;
                long j3 = note.A05;
                jA00 = BS3.A00(bs3);
                long j4 = note.A07;
                EnumC53342Zk enumC53342ZkA01 = bs3.A01();
                boolean z6 = bs3.A09;
                int i4 = bs3.A00;
                enumC81693qi = null;
                c2ks = C2KS.A0X;
                C24750yX.A0G(enumC131656Hr, 0);
                c2kl = C2KL.ONE_PX_IMPRESSION;
                c2knA05 = AbstractC22354AkF.A05(z5 ? 1 : 0);
                c2ko = C2KO.A0i;
                enumC81763qpA07 = c81433qH.A07(enumC53342ZkA01, false);
                j = j4;
                z4 = z6;
                i2 = i4;
                j2 = j3;
                c81433qH.A0D(enumC81693qi, enumC131656Hr, c2knA05, c2ko, enumC56827SXp, enumC81763qpA07, c2ks, c2kl, i2, j2, jA00, j, z4);
                return C0Es.A00;
            case 7:
                C25145BrC c25145BrC3 = (C25145BrC) this.A00;
                if (c25145BrC3.A0A.A0A && c25145BrC3.A0M) {
                    c25145BrC3.A0C.CGW();
                }
                return C0Es.A00;
            case 8:
                ((C24559Bhk) this.A00).A03.C40();
                return C0Es.A00;
            case 9:
            case 11:
                C24559Bhk c24559Bhk = (C24559Bhk) this.A00;
                c24559Bhk.A03.Bl1(C2KO.A06, c24559Bhk.A02.A07);
                return C0Es.A00;
            case 10:
                ((C24559Bhk) this.A00).A03.BnY();
                return C0Es.A00;
            case 12:
                C25028BpJ c25028BpJ = (C25028BpJ) this.A00;
                c25028BpJ.A04.C6J(String.valueOf(c25028BpJ.A02.A09));
                return C0Es.A00;
            case 13:
                C25028BpJ c25028BpJ2 = (C25028BpJ) this.A00;
                c81433qH = (C81433qH) AbstractC29061Hl.A06(c25028BpJ2.A00, 83211);
                BS3 bs32 = c25028BpJ2.A03;
                enumC131656Hr = bs32.A02;
                enumC56827SXp = bs32.A03;
                boolean z7 = bs32.A0A;
                Note note2 = c25028BpJ2.A02;
                long j5 = note2.A05;
                jA00 = BS3.A00(bs32);
                long j6 = note2.A07;
                EnumC53342Zk enumC53342ZkA012 = bs32.A01();
                int i5 = bs32.A00;
                boolean z8 = bs32.A09;
                c2ks = C2KS.A06;
                enumC81693qi = EnumC81693qi.A0u;
                C24750yX.A0G(enumC131656Hr, 0);
                c2kl = C2KL.ONE_PX_IMPRESSION;
                c2knA05 = AbstractC22354AkF.A05(z7 ? 1 : 0);
                c2ko = C2KO.A0i;
                enumC81763qpA07 = c81433qH.A07(enumC53342ZkA012, false);
                j = j6;
                z4 = z8;
                j2 = j5;
                i2 = i5;
                c81433qH.A0D(enumC81693qi, enumC131656Hr, c2knA05, c2ko, enumC56827SXp, enumC81763qpA07, c2ks, c2kl, i2, j2, jA00, j, z4);
                return C0Es.A00;
            case 14:
                function0 = ((C24818Blv) this.A00).A09;
                function0.invoke();
                return C0Es.A00;
            case 15:
                boolean zA1U = AnonymousClass001.A1U(obj);
                C09Z c09z = (C09Z) this.A00;
                C0X0 parentFragmentManager = c09z.getParentFragmentManager();
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putBoolean("should_dismiss_hosting_fragment", zA1U);
                parentFragmentManager.A1P("NotePromptActionSheetFragment", bundleA0G);
                c09z.A0z();
                return C0Es.A00;
            case 16:
                ((C24560Bhl) this.A00).A04.BSI();
                return C0Es.A00;
            case 17:
                C27561Cxa c27561Cxa = (C27561Cxa) this.A00;
                AbstractC22358AkJ.A1X(c27561Cxa.A0E);
                C81433qH c81433qH2 = (C81433qH) AbstractC165617oR.A0o(c27561Cxa.A0F.getValue());
                NotePromptResponse notePromptResponse = c27561Cxa.A09;
                long j7 = notePromptResponse.A01;
                c81433qH2.A0G(C2KO.A08, C2KS.A0j, j7, AbstractC93754aD.A0A(AbstractC22357AkI.A0i(notePromptResponse.A03)));
                Bundle bundleA0G2 = C18N.A0G();
                bundleA0G2.putString("pending_deletion_response", String.valueOf(j7));
                c27561Cxa.A01(bundleA0G2);
                AbstractC272018e.A05(83299);
                Context context = c27561Cxa.A00;
                D16.A00(context, C18N.A0t(context, 2132029225));
                return C0Es.A00;
            case 18:
                c112665Pu = (C112665Pu) obj;
                eb53 = ((C24744Bkj) A00(c112665Pu, this)).A04;
                eb53.CaY(c112665Pu.A00());
                z = true;
                return Boolean.valueOf(z);
            case 19:
                user2 = (User) obj;
                eb52 = ((C24744Bkj) A00(user2, this)).A04;
                eb52.CBe(user2);
                return C0Es.A00;
            case 20:
                user = (User) obj;
                eb5 = ((C24744Bkj) A00(user, this)).A04;
                eb5.CBf(user);
                return C0Es.A00;
            case 21:
                UserKey userKey = ((LightweightInteractions) ((C25072Bq1) this.A00).A05.get(AnonymousClass001.A01(obj))).A00.A0n;
                C24750yX.A0C(userKey);
                return userKey;
            case 22:
                z = false;
                int iA01 = AbstractC22359AkK.A01((C112665Pu) obj);
                if (iA01 != 0) {
                    if (iA01 == 1 || iA01 == 3) {
                        c2jg = (C2JG) this.A00;
                        z3 = false;
                    }
                    return Boolean.valueOf(z);
                }
                c2jg = (C2JG) this.A00;
                z3 = true;
                c2jg.A03(z3);
                return Boolean.valueOf(z);
            case 23:
                C2KK c2kk = (C2KK) obj;
                AbstractC22355AkG.A1P((C2JG) A00(c2kk, this), c2kk.A01 >= 85.0f);
                return C0Es.A00;
            case 24:
                int iA012 = AnonymousClass001.A01(obj);
                AbstractC272018e.A05(68418);
                C22662ApO c22662ApO = (C22662ApO) this.A00;
                if (!c22662ApO.A02) {
                    i = C18N.A1X(C1CO.A05(c22662ApO.A00), 72340576555505191L) ? 2 : 0;
                }
                int i6 = iA012 + 1;
                if (iA012 == c22662ApO.A01.size() + i) {
                    i6 = -1;
                }
                return Integer.valueOf(i6);
            case 25:
                AbstractC22361AkM.A1J((C1075453g) this.A00);
                return C0Es.A00;
            case 26:
                c112665Pu = (C112665Pu) obj;
                eb53 = ((C24775BlE) A00(c112665Pu, this)).A04;
                eb53.CaY(c112665Pu.A00());
                z = true;
                return Boolean.valueOf(z);
            case 27:
                user2 = (User) obj;
                eb52 = ((C24775BlE) A00(user2, this)).A04;
                eb52.CBe(user2);
                return C0Es.A00;
            case 28:
                user = (User) obj;
                eb5 = ((C24775BlE) A00(user, this)).A04;
                eb5.CBf(user);
                return C0Es.A00;
            case 29:
                function0 = ((C24438Bfn) this.A00).A03;
                function0.invoke();
                return C0Es.A00;
            case 30:
                ((C24648BjB) this.A00).A02.C9i();
                return C0Es.A00;
            case 31:
                ((C24648BjB) this.A00).A02.C40();
                return C0Es.A00;
            case 32:
                ((C24648BjB) this.A00).A02.BnY();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                function0 = ((C24439Bfo) this.A00).A03;
                function0.invoke();
                return C0Es.A00;
            case 34:
                return ((BT1) AbstractC22352AkD.A0o(AbstractC22352AkD.A0n(this.A00), AnonymousClass001.A01(obj))).A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                CLO clo = (CLO) obj;
                C24750yX.A0G(clo, 0);
                int iOrdinal = clo.ordinal();
                z = true;
                if (iOrdinal != 0) {
                    if (iOrdinal == 1) {
                        notesCreationFragment = (NotesCreationFragment) this.A00;
                        if (clo == CLO.A07) {
                            BSc bSc = notesCreationFragment.A0C;
                            str = "viewDataModel";
                            if (bSc != null) {
                                if (bSc.A04) {
                                    z2 = true;
                                    bScA00 = BSc.A00(null, bSc, null, 1919, false, false, true, false);
                                    NotesCreationFragment.A06(bScA00, notesCreationFragment);
                                }
                            }
                            C24750yX.A0O(str);
                            throw C0RU.createAndThrow();
                        }
                        z2 = false;
                    }
                    return Boolean.valueOf(z);
                }
                notesCreationFragment = (NotesCreationFragment) this.A00;
                if (clo == CLO.A06) {
                    NotesCreationFragment.A0E(notesCreationFragment);
                    BSc bSc2 = notesCreationFragment.A0C;
                    if (bSc2 == null) {
                        str = "viewDataModel";
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                    z2 = true;
                    bScA00 = BSc.A00(null, bSc2, null, 959, false, true, false, true);
                    NotesCreationFragment.A06(bScA00, notesCreationFragment);
                }
                z2 = false;
                z = z2;
                return Boolean.valueOf(z);
            case 36:
                List listA0x = AbstractC22355AkG.A0x(obj);
                NotesCreationFragment notesCreationFragment2 = (NotesCreationFragment) this.A00;
                DEc dEc = notesCreationFragment2.A0H;
                if (dEc == null) {
                    str = "textWatcher";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                dEc.A01(listA0x);
                List list = ((DEU) notesCreationFragment2.A0e.getValue()).A00;
                list.clear();
                list.addAll(listA0x);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                E8Y e8y = (E8Y) obj;
                ((C25228Bsf) A00(e8y, this)).A0F.Bys(e8y);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                User user3 = (User) obj;
                C25228Bsf c25228Bsf = (C25228Bsf) A00(user3, this);
                C81443qI c81443qI2 = c25228Bsf.A0B;
                long jA0B = AbstractC22358AkJ.A0B(user3);
                BSc bSc3 = c25228Bsf.A0C;
                C81443qI.A02(null, null, bSc3.A00, null, bSc3.A01, C2KN.A0M, C2KO.A0k, C2KS.A12, c81443qI2, Long.valueOf(jA0B), null, null, null, null, null, null);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                User user4 = (User) obj;
                C25228Bsf c25228Bsf2 = (C25228Bsf) A00(user4, this);
                EBA eba = c25228Bsf2.A0F;
                String str2 = user4.A17;
                C24750yX.A0C(str2);
                eba.Cd6(str2, AbstractC10760Rg.A0N(AbstractC22353AkE.A0z(user4), '@'));
                C81443qI c81443qI3 = c25228Bsf2.A0B;
                long j8 = Long.parseLong(str2);
                BSc bSc4 = c25228Bsf2.A0C;
                C81443qI.A03(null, bSc4.A00, bSc4.A01, C2KO.A0k, C2KS.A12, c81443qI3, Long.valueOf(j8), null);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
            default:
                return this.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                View view2 = (View) obj;
                C24750yX.A0G(view2, 0);
                C0B9.A00(view2, null);
                ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = (ViewTreeObserver.OnGlobalLayoutListener) ((C03G) this.A00).element;
                if (onGlobalLayoutListener != null) {
                    view2.getViewTreeObserver().removeOnGlobalLayoutListener(onGlobalLayoutListener);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                C127395zN c127395zN = (C127395zN) obj;
                ((C25228Bsf) A00(c127395zN, this)).A0F.CZR(c127395zN.A01, c127395zN.A00);
                return C0Es.A00;
            case 44:
                function0 = (Function0) this.A00;
                function0.invoke();
                return C0Es.A00;
            case 45:
                C03R c03r = (C03R) obj;
                C24750yX.A0G(c03r, 0);
                CharSequence charSequence = (CharSequence) c03r.first;
                int iA04 = AbstractC22356AkH.A04(c03r);
                DEc dEc2 = (DEc) this.A00;
                if (dEc2.A0G && charSequence != null && iA04 != 0) {
                    C273418w.A0D(dEc2.A0C);
                    List list2 = dEc2.A0E;
                    int i7 = iA04 - 1;
                    if (C81603qZ.A00(charSequence, list2, i7, true) == null) {
                        C273418w.A0D(dEc2.A0C);
                        List listA02 = C81603qZ.A02(charSequence, list2, 0, iA04);
                        int i8 = (listA02 == null || (mentionData = (MentionData) AbstractC12100Xa.A0X(listA02)) == null) ? -1 : mentionData.A00;
                        while (true) {
                            if (i7 >= 0) {
                                if (charSequence.charAt(i7) != '@') {
                                    i7--;
                                    if (i7 == i8) {
                                    }
                                } else if (i7 == 0 || C05B.A00(charSequence.charAt(i7 - 1))) {
                                    dEc2.A02 = C18O.A0y(Integer.valueOf(i7), iA04);
                                    C27587Cy8 c27587Cy8 = dEc2.A01;
                                    if (c27587Cy8 != null) {
                                        c27587Cy8.A01(i7, AbstractC22356AkH.A0u(charSequence, i7, iA04));
                                    }
                                }
                            }
                        }
                        if (dEc2.A02 != null) {
                        }
                    }
                } else if (dEc2.A02 != null) {
                    dEc2.A02 = null;
                    C27587Cy8 c27587Cy82 = dEc2.A01;
                    if (c27587Cy82 != null) {
                        c27587Cy82.A00();
                    }
                }
                return C0Es.A00;
            case 46:
                function0 = ((C25143BrA) this.A00).A0D;
                function0.invoke();
                return C0Es.A00;
            case 47:
                function0 = ((C25143BrA) this.A00).A0C;
                function0.invoke();
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return ((E8Y) AbstractC22352AkD.A0o(AbstractC22352AkD.A0n(this.A00), AnonymousClass001.A01(obj))).getId();
            case 49:
                ((C24705Bk6) this.A00).A03.BuT();
                return C0Es.A00;
        }
    }
}
