package p000X;

import android.animation.Animator;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.os.SystemClock;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.litho.LithoView;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.api.model.NotePromptPaginationInfo;
import com.facebook.presence.note.p096ui.consumption.prompts.NotePromptActionSheetFragment;
import com.facebook.presence.note.p096ui.creation.NotesCreationFragment;
import com.facebook.xapp.messaging.composer.text.event.ActivateText;
import com.facebook.xapp.messaging.composer.text.event.FocusTextEvent;
import com.mapbox.mapboxsdk.C0424R;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.Dwe */
/* loaded from: classes6.dex */
public final class C29685Dwe extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f1515$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29685Dwe(Object obj, int i) {
        super(0);
        this.f1515$t = i;
        this.A00 = obj;
    }

    public static C0K4 A00(Integer num, Object obj, int i) {
        return AnonymousClass016.A00(num, new C29685Dwe(obj, i));
    }

    public static C29685Dwe A01(Object obj, int i) {
        return new C29685Dwe(obj, i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:273:0x0333, code lost:
    
        if (r0 == null) goto L274;
     */
    /* JADX WARN: Removed duplicated region for block: B:225:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0213 A[PHI: r0
      0x0213: PHI (r0v135 kotlin.jvm.functions.Function0) = (r0v98 kotlin.jvm.functions.Function0), (r0v138 kotlin.jvm.functions.Function0) binds: [B:228:0x0211, B:171:0x008e] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() {
        Context context;
        DialogC37896Hzm dialogC37896Hzm;
        String str;
        int i;
        BaseMigBottomSheetDialogFragment baseMigBottomSheetDialogFragment;
        FbUserSession fbUserSession;
        Function0 function0;
        B55 b55;
        boolean zA1Z;
        int i2;
        C27332Csq c27332Csq;
        C09Z c09z;
        EB5 eb5;
        EB5 eb52;
        switch (this.f1515$t) {
            case 0:
                function0 = ((B55) this.A00).A0J;
                if (function0 != null) {
                    function0.invoke();
                }
                return C0Es.A00;
            case 1:
            case 3:
                b55 = (B55) this.A00;
                if (b55.A0M) {
                    b55.A0M = false;
                    BS3 bs3 = b55.A0C;
                    if (bs3 == null) {
                        str = "consumptionViewDataModel";
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                    if (!bs3.A0A) {
                        AbstractC272018e.A05(68418);
                        zA1Z = b55.A05 != null ? AbstractC93754aD.A1Z(C1CO.A03(), 72340576552424975L) : false;
                        str = "fbUserSession";
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                    b55.A0O = zA1Z;
                    B55.A07(b55);
                    c27332Csq = b55.A0H;
                    if (c27332Csq != null) {
                        str = "replyComposerController";
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                    C137236bs c137236bs = c27332Csq.A05;
                    AbstractC167517se.A02(c137236bs, ActivateText.A04);
                    AbstractC167517se.A02(c137236bs, FocusTextEvent.A03);
                }
                return C0Es.A00;
            case 2:
            case 4:
                B55 b552 = (B55) this.A00;
                if (b552.A0M && b552.A00 == AbstractC26555Cfd.A00(C0RG.A01)) {
                    b552.A0P = true;
                    B55.A07(b552);
                }
                return C0Es.A00;
            case 5:
                C27770D3f c27770D3f = ((B55) this.A00).A0E;
                if (c27770D3f != null && c27770D3f.A0C && !c27770D3f.A0D && c27770D3f.A00 - 1 >= 0) {
                    C27770D3f.A01(c27770D3f, i2);
                }
                return C0Es.A00;
            case 6:
            case 9:
                C27770D3f c27770D3f2 = ((B55) this.A00).A0E;
                if (c27770D3f2 != null && c27770D3f2.A0C) {
                    C27770D3f.A00(c27770D3f2);
                }
                return C0Es.A00;
            case 7:
                ((B55) this.A00).A1X();
                return C0Es.A00;
            case 8:
                function0 = ((B55) this.A00).A0I;
                if (function0 != null) {
                }
                return C0Es.A00;
            case 10:
                AbstractC22359AkK.A1N((C1075453g) this.A00);
                return C0Es.A00;
            case 11:
                C25145BrC c25145BrC = (C25145BrC) this.A00;
                C81433qH c81433qH = c25145BrC.A09;
                BS3 bs32 = c25145BrC.A0A;
                EnumC131656Hr enumC131656Hr = bs32.A02;
                EnumC56827SXp enumC56827SXp = bs32.A03;
                boolean z = bs32.A0A;
                Note note = c25145BrC.A07;
                c81433qH.A0E(EnumC81693qi.A1y, enumC131656Hr, C2KO.A04, enumC56827SXp, C2KS.A12, bs32.A01(), bs32.A00, note.A05, BS3.A00(bs32), note.A07, z, bs32.A09, false);
                return C0Es.A00;
            case 12:
                C25145BrC c25145BrC2 = (C25145BrC) this.A00;
                boolean zA1X = C18N.A1X(C1CO.A05(c25145BrC2.A04), 72340576557602360L);
                EB2 eb2 = c25145BrC2.A0C;
                if (zA1X) {
                    DUK duk = (DUK) eb2;
                    if (1 - duk.f1362$t == 0) {
                        b55 = (B55) duk.A00;
                        c27332Csq = b55.A0H;
                        if (c27332Csq != null) {
                        }
                    }
                } else {
                    eb2.Bl1(C2KO.A04, c25145BrC2.A0A.A07);
                }
                return C0Es.A00;
            case 13:
            case 19:
            default:
                C1075453g c1075453g = (C1075453g) this.A00;
                AbstractC22361AkM.A1K(c1075453g);
                c1075453g.A01(null);
                return C0Es.A00;
            case 14:
                return AbstractC22353AkE.A0q(((C25106BqZ) this.A00).A09);
            case 15:
                C25028BpJ c25028BpJ = (C25028BpJ) this.A00;
                c25028BpJ.A04.C6J(String.valueOf(c25028BpJ.A02.A09));
                return C0Es.A00;
            case 16:
                CVY cvy = (CVY) this.A00;
                Runnable runnable = cvy.A05;
                if (runnable != null) {
                    cvy.A00 += SystemClock.elapsedRealtime() - cvy.A02;
                    SystemClock.elapsedRealtime();
                    cvy.A03.removeCallbacks(runnable);
                }
                cvy.A05 = null;
                return C0Es.A00;
            case 17:
                CVY cvy2 = (CVY) this.A00;
                cvy2.A02 = SystemClock.elapsedRealtime();
                RunnableC28653Dec runnableC28653Dec = new RunnableC28653Dec(cvy2);
                cvy2.A05 = runnableC28653Dec;
                cvy2.A03.post(runnableC28653Dec);
                return C0Es.A00;
            case 18:
                C24647BjA c24647BjA = (C24647BjA) this.A00;
                long j = c24647BjA.A01;
                Function0 function02 = c24647BjA.A03;
                CVY cvy3 = new CVY();
                cvy3.A01 = j;
                cvy3.A06 = function02;
                cvy3.A03 = AnonymousClass001.A09();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cvy3;
            case 20:
                return AbstractC22353AkE.A0u(this.A00, 83312);
            case 21:
                context = (Context) this.A00;
                dialogC37896Hzm = new DialogC37896Hzm(context);
                dialogC37896Hzm.A04(context.getString(2132029218));
                dialogC37896Hzm.setCancelable(false);
                dialogC37896Hzm.A03 = 0;
                dialogC37896Hzm.A05(true);
                return dialogC37896Hzm;
            case 22:
                C45441zC c45441zC = (C45441zC) this.A00;
                Animator animator = (Animator) c45441zC.A00;
                if (animator != null) {
                    animator.cancel();
                }
                c45441zC.A00(null);
                return C0Es.A00;
            case 23:
                AbstractC165617oR.A1Z(((C24797Bla) this.A00).A08, true);
                return C0Es.A00;
            case 24:
                i = 83211;
                baseMigBottomSheetDialogFragment = (BaseMigBottomSheetDialogFragment) this.A00;
                C26557Cff c26557Cff = NotePromptActionSheetFragment.A01;
                fbUserSession = baseMigBottomSheetDialogFragment.fbUserSession;
                return AbstractC29061Hl.A02(fbUserSession, i);
            case 25:
                function0 = ((C24743Bki) this.A00).A07;
                function0.invoke();
                return C0Es.A00;
            case 26:
                GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{EnumC41571rt.A0P.lightModeFallBackColorInt, ((C24743Bki) this.A00).A01.BHB()});
                gradientDrawable.setShape(0);
                return gradientDrawable;
            case 27:
                i = 83211;
                fbUserSession = ((B4U) this.A00).A00;
                break;
            case 28:
                B4U b4u = (B4U) this.A00;
                NotePromptPaginationInfo notePromptPaginationInfo = b4u.A02;
                if (notePromptPaginationInfo != null && notePromptPaginationInfo.A01) {
                    B4U.A02(b4u, notePromptPaginationInfo.A00);
                }
                return C0Es.A00;
            case 29:
                c09z = (C09Z) this.A00;
                c09z.A0z();
                return C0Es.A00;
            case 30:
                i = 83211;
                baseMigBottomSheetDialogFragment = (BaseMigBottomSheetDialogFragment) this.A00;
                CHG chg = MigBottomSheetDialogFragment.A00;
                fbUserSession = baseMigBottomSheetDialogFragment.fbUserSession;
                return AbstractC29061Hl.A02(fbUserSession, i);
            case 31:
                i = 83211;
                fbUserSession = ((C27617Cyh) this.A00).A06;
                return AbstractC29061Hl.A02(fbUserSession, i);
            case 32:
                DialogC37896Hzm dialogC37896Hzm2 = new DialogC37896Hzm(((C27561Cxa) this.A00).A00);
                dialogC37896Hzm2.A05(true);
                dialogC37896Hzm2.A03 = 0;
                dialogC37896Hzm2.A04(dialogC37896Hzm2.getContext().getString(2132029219));
                dialogC37896Hzm2.setCancelable(false);
                return dialogC37896Hzm2;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                i = 83211;
                fbUserSession = ((C27561Cxa) this.A00).A03;
                return AbstractC29061Hl.A02(fbUserSession, i);
            case 34:
                eb5 = ((C24744Bkj) this.A00).A04;
                eb5.Bnx();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                eb52 = ((C24744Bkj) this.A00).A04;
                eb52.CPL();
                return C0Es.A00;
            case 36:
                AbstractC22361AkM.A1K((C1075453g) this.A00);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                eb5 = ((C24775BlE) this.A00).A04;
                eb5.Bnx();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                eb52 = ((C24775BlE) this.A00).A04;
                eb52.CPL();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                HTL htlA0H = AbstractC22355AkG.A0H(602);
                C23331B4a c23331B4a = (C23331B4a) this.A00;
                FbUserSession fbUserSession2 = c23331B4a.A00;
                if (fbUserSession2 != null) {
                    return htlA0H.A1F(c23331B4a.requireContext(), fbUserSession2);
                }
                str = "fbUserSession";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                c09z = (C09Z) this.A00;
                c09z.mHost.A03.A1P("SelfConsumptionActionSheetFragment", C18N.A0G());
                c09z.A0z();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                AbstractC22357AkI.A1V((InterfaceC880948m) AbstractC22354AkF.A0w(this.A00));
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                NotesCreationFragment notesCreationFragment = (NotesCreationFragment) this.A00;
                NotesCreationFragment.A0E(notesCreationFragment);
                BSc bSc = notesCreationFragment.A0C;
                if (bSc != null) {
                    NotesCreationFragment.A06(BSc.A00(null, bSc, null, 1023, false, false, false, true), notesCreationFragment);
                    return C0Es.A00;
                }
                str = "viewDataModel";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                FbUserSession fbUserSession3 = ((NotesCreationFragment) this.A00).A05;
                if (fbUserSession3 != null) {
                    return C1C7.A05(fbUserSession3, 83312);
                }
                str = "fbUserSession";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 44:
                FbUserSession fbUserSession4 = ((NotesCreationFragment) this.A00).A05;
                if (fbUserSession4 != null) {
                    return C1C7.A05(fbUserSession4, 83213);
                }
                str = "fbUserSession";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 45:
                FbUserSession fbUserSession5 = ((NotesCreationFragment) this.A00).A05;
                if (fbUserSession5 != null) {
                    return C1C7.A05(fbUserSession5, 83222);
                }
                str = "fbUserSession";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 46:
                FbUserSession fbUserSession6 = ((NotesCreationFragment) this.A00).A05;
                if (fbUserSession6 != null) {
                    return C1C7.A05(fbUserSession6, 148331);
                }
                str = "fbUserSession";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 47:
                FbUserSession fbUserSession7 = ((NotesCreationFragment) this.A00).A05;
                if (fbUserSession7 != null) {
                    return C1C7.A05(fbUserSession7, 65623);
                }
                str = "fbUserSession";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                Context context2 = ((NotesCreationFragment) this.A00).A00;
                if (context2 == null) {
                    str = "context";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                dialogC37896Hzm = new DialogC37896Hzm(context2);
                context = dialogC37896Hzm.getContext();
                dialogC37896Hzm.A04(context.getString(2132029218));
                dialogC37896Hzm.setCancelable(false);
                dialogC37896Hzm.A03 = 0;
                dialogC37896Hzm.A05(true);
                return dialogC37896Hzm;
            case 49:
                NotesCreationFragment notesCreationFragment2 = (NotesCreationFragment) this.A00;
                LithoView lithoView = notesCreationFragment2.A07;
                if (lithoView != null) {
                    return new DEU(AbstractC22352AkD.A0O(lithoView), notesCreationFragment2.A0T);
                }
                str = "lithoView";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
        }
    }
}
