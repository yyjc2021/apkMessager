package p000X;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.Application;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.animation.PathInterpolator;
import android.widget.PopupWindow;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.models.AiThreadIdentifier;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.preview.viewmodel.AiBotImmersivePreviewTabViewModel;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.repository.AiBotImmersiveRepository;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.omnipicker.datamodel.M4OmnipickerParam;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.mapbox.mapboxsdk.C0424R;
import java.io.Serializable;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.Dwd */
/* loaded from: classes6.dex */
public final class C29684Dwd extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f1514$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29684Dwd(Object obj, int i) {
        super(0);
        this.f1514$t = i;
        this.A00 = obj;
    }

    public static C0K4 A00(Integer num, Object obj, int i) {
        return AnonymousClass016.A00(num, new C29684Dwd(obj, i));
    }

    public static C29684Dwd A01(Object obj, int i) {
        return new C29684Dwd(obj, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:234:0x029e A[PHI: r4
      0x029e: PHI (r4v10 boolean) = (r4v9 boolean), (r4v12 boolean) binds: [B:230:0x027e, B:232:0x0285] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:281:0x041a  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x041d A[PHI: r10
      0x041d: PHI (r10v4 boolean) = (r10v1 boolean), (r10v5 boolean) binds: [B:282:0x041b, B:280:0x0418] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0424 A[PHI: r10
      0x0424: PHI (r10v3 boolean) = (r10v1 boolean), (r10v4 boolean) binds: [B:282:0x041b, B:284:0x0422] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:294:0x045e  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0461 A[PHI: r6
      0x0461: PHI (r6v3 boolean) = (r6v0 boolean), (r6v4 boolean) binds: [B:295:0x045f, B:293:0x045c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0468 A[PHI: r6
      0x0468: PHI (r6v2 boolean) = (r6v0 boolean), (r6v3 boolean) binds: [B:295:0x045f, B:297:0x0466] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:317:0x052d  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() {
        B4l b4l;
        Integer num;
        Function0 function0;
        int iB7P;
        boolean z;
        boolean z2;
        Application applicationA0C;
        C2ON c2onValueOf;
        BQB bqb;
        Serializable serializableA00;
        CQB cqb;
        BQB bqb2;
        switch (this.f1514$t) {
            case 0:
            case 14:
            case 17:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return this.A00;
            case 1:
            case 15:
            case 18:
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return AbstractC22353AkE.A0t(this.A00);
            case 2:
            case 16:
            case 19:
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
            default:
                return AbstractC22360AkL.A0I(this.A00);
            case 3:
                serializableA00 = AbstractC069908w.A00(AbstractC22353AkE.A0E(this.A00), EnumC28021Bz.class, "arg_immersive_thread_view_source");
                if (serializableA00 == null) {
                    throw AnonymousClass001.A0O();
                }
                return serializableA00;
            case 4:
                C23330B3z c23330B3z = (C23330B3z) this.A00;
                C23154Ay6 c23154Ay6 = (C23154Ay6) c23330B3z.A0H.getValue();
                FbUserSession fbUserSessionA0C = AbstractC165607oQ.A0C(c23330B3z.A0G);
                AiThreadIdentifier aiThreadIdentifier = (AiThreadIdentifier) c23330B3z.A0D.getValue();
                C34781ei c34781eiA0P = AbstractC22357AkI.A0P(c23330B3z.A08);
                C2ON c2on = (C2ON) c23330B3z.A0F.getValue();
                EnumC28021Bz enumC28021Bz = (EnumC28021Bz) c23330B3z.A0I.getValue();
                C24750yX.A0G(c23154Ay6, 1);
                AbstractC22363AkO.A1V(fbUserSessionA0C, aiThreadIdentifier, c34781eiA0P, c2on, enumC28021Bz);
                C27958DGg c27958DGg = new C27958DGg();
                c27958DGg.A05 = c23154Ay6;
                c27958DGg.A01 = fbUserSessionA0C;
                c27958DGg.A02 = aiThreadIdentifier;
                c27958DGg.A03 = c34781eiA0P;
                c27958DGg.A00 = c2on;
                c27958DGg.A04 = enumC28021Bz;
                bqb2 = c27958DGg;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return bqb2;
            case 5:
                C23156Ay8 c23156Ay8A0Q = AbstractC22355AkG.A0Q((B6C) this.A00);
                BQS bqsA01 = C23156Ay8.A01(c23156Ay8A0Q);
                C23924BRb c23924BRb = bqsA01.A01;
                E6B e6b = bqsA01.A00;
                if (e6b == COB.A03) {
                    C27862DAx c27862DAxA0N = AbstractC22357AkI.A0N(c23156Ay8A0Q.A05);
                    C2ON c2on2 = c23156Ay8A0Q.A00;
                    String strA04 = C23156Ay8.A04(c23156Ay8A0Q);
                    String strA03 = C23156Ay8.A03(c23156Ay8A0Q);
                    String strA05 = C23156Ay8.A05(c23156Ay8A0Q);
                    String str = ((AiBotImmersiveRepository) C273418w.A0D(c23156Ay8A0Q.A04)).A06;
                    if (c23924BRb != null) {
                        boolean z3 = true;
                        if (!c23924BRb.A0e) {
                            z3 = false;
                            if (c23924BRb != null) {
                                boolean z4 = c23924BRb.A00();
                                c27862DAxA0N.A0C(c2on2, strA04, strA03, strA05, str, z3, z4);
                            }
                        }
                    }
                    return C0Es.A00;
                }
                if (e6b == COB.A02) {
                    C27862DAx c27862DAxA0N2 = AbstractC22357AkI.A0N(c23156Ay8A0Q.A05);
                    C2ON c2on3 = c23156Ay8A0Q.A00;
                    String strA042 = C23156Ay8.A04(c23156Ay8A0Q);
                    String strA032 = C23156Ay8.A03(c23156Ay8A0Q);
                    String strA052 = C23156Ay8.A05(c23156Ay8A0Q);
                    String str2 = ((AiBotImmersiveRepository) C273418w.A0D(c23156Ay8A0Q.A04)).A06;
                    boolean zA08 = C23156Ay8.A08(c23156Ay8A0Q, c23924BRb);
                    if (c23924BRb != null) {
                        boolean z5 = true;
                        if (!c23924BRb.A0e) {
                            z5 = false;
                            if (c23924BRb != null) {
                                boolean z6 = c23924BRb.A00();
                                long jA02 = C27862DAx.A02(strA042);
                                long jA01 = C27862DAx.A01(strA032);
                                if (strA032 == null) {
                                    strA052 = null;
                                }
                                C27862DAx.A05(c2on3, c27862DAxA0N2, Long.valueOf(jA02), Long.valueOf(jA01), "text_screen_x_button_clicked", strA052, str2, C27862DAx.A04(zA08, z5, z6), C05A.A0E(), 0);
                            }
                        }
                    }
                    return C0Es.A00;
                }
                c23156Ay8A0Q.A0C.DGA(DK8.A00);
                return C0Es.A00;
            case 6:
                Bundle bundleA0E = AbstractC22353AkE.A0E(this.A00);
                Object objA01 = AbstractC069908w.A01(bundleA0E, AiThreadIdentifier.class, "arg_thread_identifier");
                AbstractC26613Cgd.A00(bundleA0E, objA01, "arg_thread_identifier");
                return objA01;
            case 7:
                B6C.A03((B6C) this.A00);
                return C0Es.A00;
            case 8:
                B6C b6c = (B6C) this.A00;
                C137236bs c137236bs = new C137236bs(b6c.requireContext());
                Object value = b6c.composerEventQueue$delegate.getValue();
                C24750yX.A0G(value, 1);
                c137236bs.A01.put(EBH.class, value);
                return c137236bs;
            case 9:
                Bundle bundleA0E2 = AbstractC22353AkE.A0E(this.A00);
                String string = bundleA0E2.getString("arg_entry_point");
                AbstractC26613Cgd.A00(bundleA0E2, string, "arg_entry_point");
                return C2ON.valueOf(string);
            case 10:
            case 34:
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return AbstractC165627oS.A0L().A05((Fragment) this.A00);
            case 11:
                Context contextA0D = C18N.A0D();
                B6C b6c2 = (B6C) this.A00;
                AnonymousClass473 anonymousClass473 = (AnonymousClass473) b6c2.fbUserSession$delegate.getValue();
                C24750yX.A0G(anonymousClass473, 0);
                InterfaceC30131E9r interfaceC30131E9rA0f = AbstractC22361AkM.A0f((AnonymousClass473) b6c2.fbUserSession$delegate.getValue());
                AbstractC63382tr abstractC63382trA14 = AbstractC22353AkE.A14();
                C29183DoU c29183DoU = C29183DoU.A00;
                C29184DoV c29184DoV = C29184DoV.A00;
                C273418w.A0G(b6c2.aiBotGating$delegate);
                boolean zA1X = C18N.A1X(AbstractC93734aB.A0o(b6c2.fbUserSession$delegate.getValue(), 0), 2378183220701106735L);
                if (C18P.A1Z(b6c2.shouldOpenInActiveVoiceMode$delegate)) {
                    cqb = C25867CHn.A00;
                } else {
                    C25865CHl c25865CHl = new C25865CHl();
                    c25865CHl.A00 = false;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    cqb = c25865CHl;
                }
                Integer num2 = C0RG.A01;
                CK0 ck0 = CK0.A04;
                LinkedHashMap linkedHashMapA10 = C18N.A10();
                LinkedHashMap linkedHashMapA102 = C18N.A10();
                D5S d5s = new D5S(C25879CHz.A00, C17700kr.A00);
                C24750yX.A0G(num2, 16);
                C22606AoP c22606AoP = new C22606AoP();
                C22606AoP.A09(cqb, c22606AoP, true);
                c22606AoP.A01 = null;
                c22606AoP.A0F = num2;
                c22606AoP.A0A = null;
                c22606AoP.A0T = false;
                c22606AoP.A0K = null;
                C22606AoP.A0B(c22606AoP, ck0, linkedHashMapA10, linkedHashMapA102);
                c22606AoP.A07 = null;
                c22606AoP.A0D = d5s;
                c22606AoP.A05 = null;
                c22606AoP.A06 = null;
                c22606AoP.A09 = null;
                c22606AoP.A0Y = false;
                c22606AoP.A0C = null;
                c22606AoP.A03 = null;
                c22606AoP.A04 = null;
                C22606AoP.A0A(c22606AoP);
                C29644Dvz c29644Dvz = C29644Dvz.A00;
                C29645Dw0 c29645Dw0 = C29645Dw0.A00;
                C29646Dw1 c29646Dw1 = C29646Dw1.A00;
                C29647Dw2 c29647Dw2 = C29647Dw2.A00;
                E51 e51 = E51.A00;
                C29648Dw3 c29648Dw3 = C29648Dw3.A00;
                C24750yX.A0G(abstractC63382trA14, 4);
                AbstractC93764aE.A14(c29183DoU, c29184DoV, c29644Dvz);
                AbstractC165637oT.A1O(c29645Dw0, c29646Dw1);
                AbstractC93764aE.A15(c29647Dw2, e51, c29648Dw3);
                C27963DGl c27963DGl = new C27963DGl();
                c27963DGl.A00 = contextA0D;
                c27963DGl.A02 = anonymousClass473;
                c27963DGl.A01 = interfaceC30131E9rA0f;
                c27963DGl.A06 = abstractC63382trA14;
                c27963DGl.A08 = c29183DoU;
                c27963DGl.A07 = c29184DoV;
                c27963DGl.A0A = c29644Dvz;
                c27963DGl.A0C = c29645Dw0;
                c27963DGl.A0B = c29646Dw1;
                c27963DGl.A0D = c29647Dw2;
                c27963DGl.A0E = e51;
                c27963DGl.A09 = c29648Dw3;
                c27963DGl.A05 = null;
                c27963DGl.A0J = false;
                c27963DGl.A0G = false;
                c27963DGl.A0I = false;
                c27963DGl.A0K = false;
                c27963DGl.A0F = false;
                c27963DGl.A04 = null;
                c27963DGl.A0L = false;
                c27963DGl.A0H = zA1X;
                c27963DGl.A03 = c22606AoP;
                bqb2 = c27963DGl;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return bqb2;
            case 12:
                AbstractC22359AkK.A1C((Fragment) this.A00);
                return C0Es.A00;
            case 13:
                Fragment fragment = (Fragment) this.A00;
                Boolean boolA0m = AbstractC22355AkG.A0m(fragment.requireArguments(), "arg_force_open_in_active_voice_mode");
                fragment.requireArguments().remove("arg_force_open_in_active_voice_mode");
                return boolA0m;
            case 20:
                B6C b6c3 = (B6C) this.A00;
                serializableA00 = AbstractC069908w.A00(b6c3.requireArguments(), EnumC28021Bz.class, "arg_immersive_thread_view_source");
                C2ON c2on4 = (C2ON) b6c3.entryPoint$delegate.getValue();
                C24750yX.A0G(c2on4, 1);
                if (serializableA00 == EnumC28021Bz.A09 || serializableA00 == null) {
                    switch (c2on4.ordinal()) {
                        case 1:
                            return EnumC28021Bz.A2f;
                        case 8:
                            return EnumC28021Bz.A2l;
                        case 17:
                            return EnumC28021Bz.A2g;
                        case 18:
                            return EnumC28021Bz.A0A;
                        case 49:
                        case 116:
                            return EnumC28021Bz.A2c;
                        case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                        case 117:
                            return EnumC28021Bz.A2b;
                        case 51:
                            return EnumC28021Bz.A2a;
                        case 52:
                            return EnumC28021Bz.A2Z;
                        case 62:
                        case 119:
                            return EnumC28021Bz.A2h;
                        case 74:
                        case 118:
                            return EnumC28021Bz.A2j;
                        case 115:
                            return EnumC28021Bz.A2d;
                        default:
                            return EnumC28021Bz.A2o;
                    }
                }
                return serializableA00;
            case 21:
                B6C b6c4 = (B6C) this.A00;
                C23154Ay6 c23154Ay62 = (C23154Ay6) b6c4.metaAiVoiceSessionViewModel$delegate.getValue();
                FbUserSession fbUserSessionA0C2 = AbstractC165607oQ.A0C(b6c4.fbUserSession$delegate);
                C34781ei c34781eiA0P2 = AbstractC22357AkI.A0P(b6c4.aiBotGating$delegate);
                AiThreadIdentifier aiThreadIdentifier2 = (AiThreadIdentifier) b6c4.aiThreadIdentifier$delegate.getValue();
                EnumC28021Bz enumC28021Bz2 = (EnumC28021Bz) b6c4.threadViewSource$delegate.getValue();
                C2ON c2on5 = (C2ON) b6c4.entryPoint$delegate.getValue();
                boolean zA1Z = C18P.A1Z(b6c4.shouldOpenInActiveVoiceMode$delegate);
                C24750yX.A0G(c23154Ay62, 1);
                AbstractC22363AkO.A1V(fbUserSessionA0C2, c34781eiA0P2, aiThreadIdentifier2, enumC28021Bz2, c2on5);
                C27960DGi c27960DGi = new C27960DGi();
                c27960DGi.A05 = c23154Ay62;
                c27960DGi.A01 = fbUserSessionA0C2;
                c27960DGi.A03 = c34781eiA0P2;
                c27960DGi.A02 = aiThreadIdentifier2;
                c27960DGi.A04 = enumC28021Bz2;
                c27960DGi.A00 = c2on5;
                c27960DGi.A06 = zA1Z;
                bqb2 = c27960DGi;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return bqb2;
            case 22:
                return new C28170DOu((Cx0) this.A00);
            case 23:
                C24717BkI c24717BkI = (C24717BkI) this.A00;
                boolean z7 = true;
                if (c24717BkI.A02 != COB.A03) {
                    z7 = false;
                    boolean z8 = c24717BkI.A00 != C2ON.A03;
                    iB7P = c24717BkI.A05.B7P();
                    z = c24717BkI.A07;
                    z2 = false;
                    BQB bqb3 = new BQB();
                    bqb3.A03 = z7;
                    bqb3.A02 = z8;
                    bqb3.A05 = true;
                    bqb = bqb3;
                    bqb.A04 = z2;
                    bqb.A00 = iB7P;
                    bqb.A01 = z;
                    bqb2 = bqb;
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return bqb2;
            case 24:
                return ((C24820Blx) this.A00).A07;
            case 25:
                return Boolean.valueOf(AnonymousClass001.A1S(((C24820Blx) this.A00).A05));
            case 26:
                C4D0 c4d0 = ((C24820Blx) this.A00).A0A;
                C24750yX.A0G(c4d0, 1);
                D8T d8t = new D8T();
                d8t.A01 = c4d0;
                C0VW c0vwA10 = AbstractC22352AkD.A10(new D5T(null, null, false));
                d8t.A03 = c0vwA10;
                d8t.A04 = c0vwA10;
                bqb2 = d8t;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return bqb2;
            case 27:
                function0 = ((C24801Ble) this.A00).A09;
                function0.invoke();
                return C0Es.A00;
            case 28:
                function0 = ((C24801Ble) this.A00).A08;
                function0.invoke();
                return C0Es.A00;
            case 29:
                ((Animator) this.A00).cancel();
                return C0Es.A00;
            case 30:
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                Object obj = this.A00;
                valueAnimatorOfFloat.setDuration(1500L);
                valueAnimatorOfFloat.setInterpolator(new PathInterpolator(0.0f, 0.0f, 0.58f, 1.0f));
                valueAnimatorOfFloat.setRepeatCount(-1);
                valueAnimatorOfFloat.setRepeatMode(2);
                C22808As2.A01(valueAnimatorOfFloat, obj, 1);
                C0ID.A00(valueAnimatorOfFloat);
                return AbstractC22352AkD.A0K(A01(valueAnimatorOfFloat, 29));
            case 31:
                DKB dkb = (DKB) this.A00;
                C23924BRb c23924BRbA00 = dkb.A00();
                if (c23924BRbA00 != null) {
                    C1CP c1cpA0g = AbstractC22352AkD.A0g();
                    c1cpA0g.A04(AbstractC93734aB.A15(c23924BRbA00.A0B));
                    c1cpA0g.A20 = true;
                    c1cpA0g.A0S = new Name(c23924BRbA00.A0H);
                    c1cpA0g.A1U = String.valueOf(c23924BRbA00.A05);
                    User user = new User(c1cpA0g);
                    C271918d c271918dA00 = C271918d.A00(99865);
                    M4OmnipickerParam m4OmnipickerParamA03 = ((GRU) AbstractC272018e.A05(99862)).A03();
                    HRX hrx = (HRX) c271918dA00.get();
                    Context context = dkb.A00;
                    AbstractC22359AkK.A16(context, hrx.B3A(context, m4OmnipickerParamA03, AbstractC93734aB.A0y(user)));
                }
                return C0Es.A00;
            case 32:
                return C18O.A0k(C1CO.A08(), 36888421839931168L);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                String string2 = AbstractC22353AkE.A0E(this.A00).getString("arg_entry_point");
                if (string2 == null || (c2onValueOf = C2ON.valueOf(string2)) == null) {
                    throw AnonymousClass001.A0L("entry_point not provided");
                }
                return c2onValueOf;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                b4l = (B4l) this.A00;
                num = C0RG.A00;
                if (num.intValue() == 2) {
                    AbstractC22357AkI.A0O(b4l.A04).A0C("user_left_surface");
                }
                AbstractC22357AkI.A0O(b4l.A04).A09(num);
                return C0Es.A00;
            case 36:
                b4l = (B4l) this.A00;
                num = C0RG.A01;
                if (num.intValue() == 2) {
                }
                AbstractC22357AkI.A0O(b4l.A04).A09(num);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                b4l = (B4l) this.A00;
                num = C0RG.A0C;
                if (num.intValue() == 2) {
                }
                AbstractC22357AkI.A0O(b4l.A04).A09(num);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                B4l b4l2 = (B4l) this.A00;
                FragmentActivity activity = b4l2.getActivity();
                if (activity == null || (applicationA0C = activity.getApplication()) == null) {
                    applicationA0C = AbstractC22360AkL.A0C();
                }
                FbUserSession fbUserSessionA0C3 = AbstractC165607oQ.A0C(b4l2.A06);
                C2ON c2on6 = (C2ON) b4l2.A05.getValue();
                C18Q.A0W(applicationA0C, fbUserSessionA0C3, c2on6);
                C23164AyG c23164AyG = new C23164AyG(applicationA0C);
                c23164AyG.A00 = applicationA0C;
                c23164AyG.A02 = fbUserSessionA0C3;
                c23164AyG.A01 = c2on6;
                bqb2 = c23164AyG;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return bqb2;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                AiBotImmersivePreviewTabViewModel aiBotImmersivePreviewTabViewModel = ((C24574Bhz) this.A00).A01;
                C23924BRb c23924BRbA06 = aiBotImmersivePreviewTabViewModel.A06();
                if (c23924BRbA06 != null) {
                    ThreadKey threadKey = c23924BRbA06.A0B;
                    boolean zA14 = threadKey.A14();
                    C81093pf c81093pfA0O = AbstractC22357AkI.A0O(aiBotImmersivePreviewTabViewModel.A05);
                    String string3 = AbstractC136606an.A00(aiBotImmersivePreviewTabViewModel.A01).toString();
                    if (zA14) {
                        String str3 = c23924BRbA06.A0D;
                        C24750yX.A0G(string3, 0);
                        if (!C81093pf.A00(c81093pfA0O).isMarkerOn(283782661, false)) {
                            C81093pf.A05(c81093pfA0O, string3);
                            C81093pf.A06(c81093pfA0O, "start_scroll_ai_activity_id", str3, 283782661);
                            c81093pfA0O.A01 = str3;
                        }
                    } else {
                        c81093pfA0O.A0F(string3, AbstractC93734aB.A15(threadKey));
                    }
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                GradientDrawable gradientDrawable = new GradientDrawable();
                InterfaceC22548AnS interfaceC22548AnS = (InterfaceC22548AnS) this.A00;
                float[] fArr = new float[8];
                int i = 0;
                do {
                    fArr[i] = 100.0f;
                    i++;
                } while (i < 8);
                gradientDrawable.setCornerRadii(fArr);
                gradientDrawable.setColor(ColorStateList.valueOf(interfaceC22548AnS.CsH(C0RG.A0Y)));
                return gradientDrawable;
            case 44:
                C24321Bdu c24321Bdu = (C24321Bdu) this.A00;
                AiBotImmersivePreviewTabViewModel aiBotImmersivePreviewTabViewModel2 = c24321Bdu.A02;
                boolean zA03 = AiBotImmersivePreviewTabViewModel.A03(aiBotImmersivePreviewTabViewModel2.A06(), aiBotImmersivePreviewTabViewModel2);
                iB7P = c24321Bdu.A03.B7P();
                z = true;
                z2 = false;
                BQB bqb4 = new BQB();
                bqb4.A03 = zA03;
                bqb4.A02 = true;
                bqb4.A05 = true;
                bqb = bqb4;
                bqb.A04 = z2;
                bqb.A00 = iB7P;
                bqb.A01 = z;
                bqb2 = bqb;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return bqb2;
            case 45:
                return JGZ.A00(((AiBotImmersivePreviewTabViewModel) this.A00).A00);
            case 46:
                ((InterfaceC44248KtU) this.A00).cancel();
                return C0Es.A00;
            case 47:
                PopupWindow popupWindow = (PopupWindow) ((C03G) this.A00).element;
                if (popupWindow == null) {
                    return null;
                }
                popupWindow.dismiss();
                return C0Es.A00;
            case 49:
                return AbstractC22359AkK.A0G(this.A00);
        }
    }
}
