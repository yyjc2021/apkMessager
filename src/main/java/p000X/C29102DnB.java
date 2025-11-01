package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.litho.LithoView;
import com.facebook.messaging.friending.bottomsheet.SuggestedConnectionsExplainerBottomSheetFragment;
import com.facebook.messaging.friending.story.MontagePYMKContextMenuFragment;
import com.facebook.messaging.highlightstab.model.HighlightsFeedContent;
import com.facebook.messaging.inbox.jewel.data.JewelDataProvider;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.resources.p103ui.FbFrameLayout;
import com.facebook.resources.p103ui.FbLinearLayout;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.widget.FbImageView;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.DnB */
/* loaded from: classes6.dex */
public final class C29102DnB extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f1484$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29102DnB(Object obj, int i) {
        super(0);
        this.f1484$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:357:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x0256  */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v7, types: [android.os.Parcelable] */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() {
        Object objA1R;
        LithoView lithoView;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator viewPropertyAnimatorScaleX;
        ViewPropertyAnimator viewPropertyAnimatorScaleY;
        Context context;
        Drawable drawable;
        String str;
        C3L1 c3l1;
        FbUserSession fbUserSession;
        CNZ cnz;
        EnumC26010CNk enumC26010CNk;
        LithoView lithoView2;
        String strA0r;
        ThreadKey threadKey;
        SuggestedConnectionsExplainerBottomSheetFragment suggestedConnectionsExplainerBottomSheetFragment;
        C0X0 c0x0;
        ViewPropertyAnimator interpolator;
        Runnable ddT;
        ViewPropertyAnimator viewPropertyAnimatorAnimate2;
        ViewPropertyAnimator duration2;
        ViewPropertyAnimator interpolator2;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator viewPropertyAnimatorScaleX2;
        ViewPropertyAnimator viewPropertyAnimatorScaleY2;
        FbTextView fbTextView;
        FbFrameLayout fbFrameLayout;
        Animation animation;
        C2JG c2jg;
        Function1 function1;
        HighlightsFeedContent highlightsFeedContent;
        C22485AmP c22485AmP;
        String str2;
        C2JG c2jg2;
        boolean z;
        switch (this.f1484$t) {
            case 0:
                ((C23352B4y) this.A00).Bqr();
                return C0Es.A00;
            case 1:
                MontagePYMKContextMenuFragment montagePYMKContextMenuFragment = (MontagePYMKContextMenuFragment) this.A00;
                MontagePYMKContextMenuFragment.A06(EnumC81693qi.A1c, montagePYMKContextMenuFragment);
                MontagePYMKContextMenuFragment.A0B(montagePYMKContextMenuFragment);
                return C0Es.A00;
            case 2:
                AbstractC22352AkD.A1Q(this.A00);
                return C0Es.A00;
            case 3:
                int iMin = Math.min(4, AbstractC22352AkD.A02(AbstractC22352AkD.A0n(this.A00)));
                return C18N.A17(Integer.valueOf(iMin), AbstractC12100Xa.A0m(AbstractC066207a.A09(0, iMin)));
            case 4:
                ImmutableList immutableListA01 = ((C25220BsX) this.A00).A04.A01(Integer.MAX_VALUE);
                objA1R = AnonymousClass177.A1R(immutableListA01);
                Iterator<E> it = immutableListA01.iterator();
                while (it.hasNext()) {
                    AbstractC22362AkN.A1V(objA1R, it);
                }
                return objA1R;
            case 5:
                return AbstractC480029j.A08((C479229a) this.A00, 2132031242);
            case 6:
                return AbstractC480029j.A08((C479229a) this.A00, 2132031243);
            case 7:
                C26892ClG c26892ClG = ((C25136Br3) this.A00).A05;
                suggestedConnectionsExplainerBottomSheetFragment = new SuggestedConnectionsExplainerBottomSheetFragment();
                c0x0 = c26892ClG.A00.mFragmentManager;
                suggestedConnectionsExplainerBottomSheetFragment.A0x(c0x0, "SuggestedConnectionsExplainerBottomSheetFragment");
                return C0Es.A00;
            case 8:
                return new C22713AqE(this.A00, 5);
            case 9:
                MigColorScheme migColorScheme = ((C667330b) this.A00).A0M;
                if (migColorScheme != null) {
                    return Integer.valueOf(migColorScheme.Abf());
                }
                str = "colorScheme";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 10:
                C667330b c667330b = (C667330b) this.A00;
                FbLinearLayout fbLinearLayout = c667330b.A0R;
                if (fbLinearLayout != null) {
                    fbLinearLayout.setVisibility(8);
                }
                FbTextView fbTextView2 = c667330b.A0T;
                if (fbTextView2 != null) {
                    fbTextView2.setVisibility(8);
                }
                LithoView lithoView3 = c667330b.A0C;
                if (lithoView3 != null) {
                    lithoView3.setVisibility(8);
                }
                LithoView lithoView4 = c667330b.A0B;
                if (lithoView4 != null && (animation = lithoView4.getAnimation()) != null) {
                    animation.cancel();
                }
                LithoView lithoView5 = c667330b.A0B;
                if (lithoView5 != null) {
                    lithoView5.setVisibility(8);
                }
                if (C667330b.A0C(c667330b)) {
                    if (c667330b.A06 != null) {
                        if (C18N.A1X(C1CO.A08(), 36320429595509084L) && c667330b.A04 > C18P.A03(c667330b.A0a)) {
                            FbTextView fbTextView3 = c667330b.A0U;
                            if (fbTextView3 != null && (fbTextView = c667330b.A0S) != null && (fbFrameLayout = c667330b.A0P) != null) {
                                fbTextView3.setX(fbTextView.getX());
                                fbTextView3.setY(fbTextView.getY());
                                fbTextView3.setVisibility(0);
                                Random random = c667330b.A0w;
                                float fNextInt = random.nextInt(((AbstractC22360AkL.A03(r3) / 4) * 3) - (AbstractC22360AkL.A03(r3) / 4)) + (AbstractC22360AkL.A03(r3) / 4.0f);
                                float fNextInt2 = random.nextInt((AbstractC22360AkL.A04(r3) / 2) - (AbstractC22360AkL.A04(r3) / 4)) + (AbstractC22360AkL.A04(r3) / 4.0f);
                                int iA03 = AbstractC22360AkL.A03(c667330b.A0u.A00);
                                interpolator = fbTextView3.animate().setDuration(800L).setInterpolator(new DecelerateInterpolator()).x(fNextInt).y(fNextInt2);
                                ddT = new RunnableC28903Die(c667330b, fbFrameLayout, fbTextView3, fNextInt, fNextInt2, iA03, iA03 / 4);
                                AbstractC22354AkF.A16(interpolator, ddT);
                            }
                            if (c667330b.getContext() != null) {
                            }
                        }
                    }
                    str = "fbUserSession";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                FbFrameLayout fbFrameLayout2 = c667330b.A0Q;
                if (fbFrameLayout2 != null) {
                    fbFrameLayout2.setVisibility(0);
                    fbFrameLayout2.setAlpha(1.0f);
                    fbFrameLayout2.setY(0.0f);
                    interpolator = fbFrameLayout2.animate().y(AbstractC22360AkL.A04(c667330b.A0u.A00) * 1.5f).setDuration(3000L).alpha(0.0f).setInterpolator(new AccelerateInterpolator());
                    ddT = new DdT(c667330b);
                    AbstractC22354AkF.A16(interpolator, ddT);
                }
                if (c667330b.getContext() != null) {
                    LithoView lithoView6 = c667330b.A0E;
                    if (lithoView6 != null) {
                        lithoView6.setAlpha(0.0f);
                    }
                    LithoView lithoView7 = c667330b.A0E;
                    if (lithoView7 != null) {
                        lithoView7.setScaleX(0.5f);
                    }
                    LithoView lithoView8 = c667330b.A0E;
                    if (lithoView8 != null) {
                        lithoView8.setScaleY(0.5f);
                    }
                    LithoView lithoView9 = c667330b.A0E;
                    if (lithoView9 != null) {
                        lithoView9.setVisibility(0);
                    }
                    LithoView lithoView10 = c667330b.A0E;
                    if (lithoView10 != null && (viewPropertyAnimatorAnimate2 = lithoView10.animate()) != null && (duration2 = viewPropertyAnimatorAnimate2.setDuration(200L)) != null && (interpolator2 = duration2.setInterpolator(new OvershootInterpolator())) != null && (viewPropertyAnimatorAlpha = interpolator2.alpha(1.0f)) != null && (viewPropertyAnimatorScaleX2 = viewPropertyAnimatorAlpha.scaleX(1.0f)) != null && (viewPropertyAnimatorScaleY2 = viewPropertyAnimatorScaleX2.scaleY(1.0f)) != null) {
                        viewPropertyAnimatorScaleY2.start();
                    }
                    C0ID.A00(c667330b.A0l);
                }
                return C0Es.A00;
            case 11:
                C667330b c667330b2 = (C667330b) this.A00;
                AbstractC93754aD.A17(c667330b2.A0E);
                if (c667330b2.getContext() != null) {
                    LithoView lithoView11 = c667330b2.A0D;
                    if (lithoView11 != null) {
                        C2HE c2heA05 = C2H9.A05(lithoView11.A0A, 0);
                        AbstractC22356AkH.A1P(c2heA05, AbstractC22360AkL.A0r(lithoView11.getResources(), c667330b2.A04, R.plurals._name_removed__res_0x7f120035));
                        c2heA05.A2T();
                        MigColorScheme migColorScheme2 = c667330b2.A0M;
                        if (migColorScheme2 != null) {
                            lithoView11.A10(AbstractC22353AkE.A0g(migColorScheme2, c2heA05));
                        }
                        str = "colorScheme";
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                    LithoView lithoView12 = c667330b2.A0D;
                    if (lithoView12 != null) {
                        lithoView12.setVisibility(0);
                    }
                    if (c667330b2.getContext() != null) {
                        C3L1 c3l12 = (C3L1) C273418w.A0D(c667330b2.A0p);
                        FbUserSession fbUserSession2 = c667330b2.A06;
                        if (fbUserSession2 != null) {
                            AbstractC22356AkH.A1A(EnumC26010CNk.PLAY_AGAIN, CNZ.IMPRESSION, fbUserSession2, c3l12);
                            View view = c667330b2.A0Y;
                            if (view != null || (view = c667330b2.A0I) != null) {
                                C667330b.A03(view);
                            }
                        }
                        str = "fbUserSession";
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                    if (c667330b2.getContext() != null) {
                        C3L1 c3l13 = (C3L1) C273418w.A0D(c667330b2.A0p);
                        FbUserSession fbUserSession3 = c667330b2.A06;
                        if (fbUserSession3 != null) {
                            AbstractC22356AkH.A1A(EnumC26010CNk.SEE_ALL_GAMES, CNZ.IMPRESSION, fbUserSession3, c3l13);
                            C667330b.A03(c667330b2.A08);
                        }
                        str = "fbUserSession";
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                    str = "fbUserSession";
                    if (c667330b2.A06 != null) {
                        if (C18N.A1X(C1CO.A03(), 72343896558086395L) && (lithoView2 = c667330b2.A0G) != null) {
                            FbUserSession fbUserSession4 = c667330b2.A06;
                            if (fbUserSession4 != null) {
                                ThreadSummary threadSummary = c667330b2.A0K;
                                if (threadSummary == null || (threadKey = threadSummary.A0i) == null || (strA0r = AbstractC165617oR.A0r(threadKey.A04)) == null) {
                                    strA0r = "";
                                }
                                C38403IKa c38403IKa = new C38403IKa();
                                c38403IKa.A00 = fbUserSession4;
                                c38403IKa.A01 = strA0r;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                lithoView2.A10(c38403IKa);
                                lithoView2.setVisibility(0);
                            }
                        }
                        if (c667330b2.getContext() != null) {
                            if (c667330b2.A06 != null) {
                                if (C18N.A1X(C1CO.A08(), 36320429595050326L)) {
                                    c3l1 = (C3L1) C273418w.A0D(c667330b2.A0p);
                                    fbUserSession = c667330b2.A06;
                                    if (fbUserSession != null) {
                                        cnz = CNZ.IMPRESSION;
                                        enumC26010CNk = EnumC26010CNk.COPY_HIGH_SCORE;
                                        AbstractC22356AkH.A1A(enumC26010CNk, cnz, fbUserSession, c3l1);
                                    }
                                } else if (c667330b2.A06 != null) {
                                    if (C18N.A1X(C1CO.A08(), 36320429594984789L)) {
                                        c3l1 = (C3L1) C273418w.A0D(c667330b2.A0p);
                                        fbUserSession = c667330b2.A06;
                                        if (fbUserSession != null) {
                                            cnz = CNZ.IMPRESSION;
                                            enumC26010CNk = EnumC26010CNk.SEND_HIGH_SCORE;
                                            AbstractC22356AkH.A1A(enumC26010CNk, cnz, fbUserSession, c3l1);
                                        }
                                    }
                                }
                                LithoView lithoView13 = c667330b2.A0J;
                                if (lithoView13 != null) {
                                    FbUserSession fbUserSession5 = c667330b2.A06;
                                    if (fbUserSession5 != null) {
                                        MigColorScheme migColorScheme3 = c667330b2.A0N;
                                        if (migColorScheme3 == null) {
                                            str = "colorSchemeDark";
                                        } else {
                                            int i = c667330b2.A04;
                                            String str3 = c667330b2.A0f;
                                            C4H5 c4h5 = c667330b2.A0Z;
                                            boolean z2 = c667330b2.A0h;
                                            ThreadSummary threadSummary2 = c667330b2.A0K;
                                            InterfaceC141096ir interfaceC141096ir = c667330b2.A0L;
                                            MigColorScheme migColorScheme4 = c667330b2.A0M;
                                            if (migColorScheme4 != null) {
                                                C3L1 c3l14 = (C3L1) C273418w.A0D(c667330b2.A0p);
                                                String str4 = c667330b2.A0d;
                                                AbstractC165617oR.A1V(str3, 4, c3l14);
                                                C25119Bqm c25119Bqm = new C25119Bqm();
                                                c25119Bqm.A02 = fbUserSession5;
                                                c25119Bqm.A06 = migColorScheme3;
                                                c25119Bqm.A00 = i;
                                                c25119Bqm.A0A = str3;
                                                c25119Bqm.A08 = c4h5;
                                                c25119Bqm.A0B = z2;
                                                c25119Bqm.A04 = threadSummary2;
                                                c25119Bqm.A05 = interfaceC141096ir;
                                                c25119Bqm.A01 = lithoView13;
                                                c25119Bqm.A07 = migColorScheme4;
                                                c25119Bqm.A03 = c3l14;
                                                c25119Bqm.A09 = str4;
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                lithoView13.A10(c25119Bqm);
                                            }
                                            str = "colorScheme";
                                        }
                                    }
                                }
                                C667330b.A03(c667330b2.A0J);
                            }
                        }
                    }
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                View view2 = c667330b2.mView;
                if (view2 != null && (context = c667330b2.getContext()) != null) {
                    TransitionDrawable transitionDrawable = new TransitionDrawable(new Drawable[]{view2.getBackground(), context.getDrawable(C01903.emoji_pong_gradient_background)});
                    view2.setBackground(transitionDrawable);
                    transitionDrawable.startTransition(200);
                    FbImageView fbImageView = c667330b2.A0X;
                    if (fbImageView != null && (drawable = fbImageView.getDrawable()) != null) {
                        drawable.setTint(C18P.A0A(c667330b2.A10));
                    }
                    C667330b.A05(C29V.A0G, c667330b2);
                    C667330b.A08(c667330b2);
                }
                if (c667330b2.getContext() != null) {
                    int i2 = c667330b2.A04;
                    C0M4 c0m4 = c667330b2.A0q.A00;
                    FbSharedPreferences fbSharedPreferencesA0R = C18N.A0R(c0m4);
                    C28061Ce c28061Ce = C1DM.A5m;
                    if (i2 > fbSharedPreferencesA0R.Atr(c28061Ce, 0)) {
                        C48c c48cA0U = C18P.A0U(c0m4);
                        c48cA0U.Ck8(c28061Ce, c667330b2.A04);
                        c48cA0U.commit();
                        C667330b.A05(C29V.A0G, c667330b2);
                        if (c667330b2.getContext() != null) {
                            LithoView lithoView14 = c667330b2.A0H;
                            if (lithoView14 != null) {
                                lithoView14.setScaleX(0.5f);
                            }
                            LithoView lithoView15 = c667330b2.A0H;
                            if (lithoView15 != null) {
                                lithoView15.setScaleY(0.5f);
                            }
                            LithoView lithoView16 = c667330b2.A0H;
                            if (lithoView16 != null) {
                                lithoView16.setVisibility(0);
                            }
                            LithoView lithoView17 = c667330b2.A0H;
                            if (lithoView17 != null && (viewPropertyAnimatorAnimate = lithoView17.animate()) != null && (duration = viewPropertyAnimatorAnimate.setDuration(200L)) != null && (viewPropertyAnimatorScaleX = duration.scaleX(1.0f)) != null && (viewPropertyAnimatorScaleY = viewPropertyAnimatorScaleX.scaleY(1.0f)) != null) {
                                viewPropertyAnimatorScaleY.start();
                            }
                        }
                    } else if (C667330b.A0C(c667330b2) && c667330b2.A04 > C18P.A03(c667330b2.A0a) && (lithoView = c667330b2.A0A) != null) {
                        lithoView.setVisibility(0);
                    }
                }
                return C0Es.A00;
            case 12:
                return Integer.valueOf(AbstractC22353AkE.A0C(this.A00).getColor(C01872._name_removed__res_0x7f18010e));
            case 13:
                return Integer.valueOf(AbstractC22353AkE.A0C(this.A00).getColor(C01872._name_removed__res_0x7f18010f));
            case 14:
                AbstractC93754aD.A17(((C667330b) this.A00).A0V);
                return C0Es.A00;
            case 15:
                LithoView lithoView18 = ((C667330b) this.A00).A0B;
                if (lithoView18 != null) {
                    lithoView18.setRotation(0.0f);
                }
                return C0Es.A00;
            case 16:
                MigColorScheme migColorScheme5 = ((C667330b) this.A00).A0M;
                if (migColorScheme5 != null) {
                    return Integer.valueOf(migColorScheme5.BOc());
                }
                str = "colorScheme";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 17:
                c2jg = (C2JG) this.A00;
                function1 = C29861Dzg.A00;
                c2jg.A05(function1);
                return C0Es.A00;
            case 18:
                ((C145216qE) C273418w.A0D(((C23361B5h) this.A00).A06)).A01();
                return C0Es.A00;
            case 19:
                c2jg = (C2JG) this.A00;
                function1 = C29867Dzm.A00;
                c2jg.A05(function1);
                return C0Es.A00;
            case 20:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
            default:
                c2jg2 = (C2JG) this.A00;
                z = true;
                AbstractC22355AkG.A1P(c2jg2, z);
                return C0Es.A00;
            case 21:
                C18 c18 = (C18) this.A00;
                HTL htl = (HTL) C273418w.A0D(c18.A07);
                Context context2 = c18.A00;
                return htl.A1Y(context2, c18.A05, null, null, "MESSENGER_INTERFACE", null, null, AbstractC22360AkL.A02(context2), false, true);
            case 22:
                throw AnonymousClass001.A0R("fbUserSession");
            case 23:
                objA1R = AbstractC22353AkE.A0E(this.A00).getParcelable("args_user");
                if (objA1R == 0) {
                    throw AnonymousClass001.A0O();
                }
                return objA1R;
            case 24:
                ((Fragment) this.A00).mFragmentManager.A0v();
                return C0Es.A00;
            case 25:
            case 26:
                C25214BsR c25214BsR = (C25214BsR) this.A00;
                Typeface typeface = C25214BsR.A06;
                highlightsFeedContent = c25214BsR.A03;
                c22485AmP = c25214BsR.A01;
                str2 = null;
                AbstractC27692D0b.A01(c22485AmP, highlightsFeedContent, str2, true);
                return C0Es.A00;
            case 27:
                C25214BsR c25214BsR2 = (C25214BsR) this.A00;
                Typeface typeface2 = C25214BsR.A06;
                highlightsFeedContent = c25214BsR2.A03;
                c22485AmP = c25214BsR2.A01;
                str2 = highlightsFeedContent.A0V;
                AbstractC27692D0b.A01(c22485AmP, highlightsFeedContent, str2, true);
                return C0Es.A00;
            case 28:
                C25110Bqd c25110Bqd = (C25110Bqd) this.A00;
                long j = C25110Bqd.A0A;
                c25110Bqd.A02.A00();
                return C0Es.A00;
            case 29:
                throw AnonymousClass001.A0R("highlightsPymkData");
            case 30:
                throw AnonymousClass001.A0R("highlightsContentListener");
            case 31:
                C24762Bl1 c24762Bl1 = (C24762Bl1) this.A00;
                if (c24762Bl1.A08) {
                    return AbstractC93754aD.A0O().A0A(EnumC34131dQ.A4Y, c24762Bl1.A02.B0P().BCP());
                }
                return null;
            case 32:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                c2jg2 = (C2JG) this.A00;
                z = false;
                AbstractC22355AkG.A1P(c2jg2, z);
                return C0Es.A00;
            case 34:
                HighlightsFeedContent highlightsFeedContent2 = (HighlightsFeedContent) this.A00;
                int iFloor = 0;
                C24750yX.A0G(highlightsFeedContent2, 0);
                Long l = highlightsFeedContent2.A0E;
                if (highlightsFeedContent2.A01 == CLU.A03.value && l != null) {
                    if (l.longValue() != 0) {
                        iFloor = (int) Math.floor((C18P.A0P().now() - r4) / 8.64E7f);
                    }
                }
                return Integer.valueOf(iFloor);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return AbstractC26422CdD.A00((HighlightsFeedContent) this.A00);
            case 36:
                C27765D3a c27765D3a = (C27765D3a) this.A00;
                C27794D4n c27794D4n = C27765D3a.A0A;
                C273418w.A0G(c27765D3a.A05);
                FbUserSession fbUserSession6 = c27765D3a.A01;
                C2DT c2dt = c27765D3a.A04;
                ExecutorService executorService = c27765D3a.A08;
                C18Q.A0W(fbUserSession6, c2dt, executorService);
                C26143CTx c26143CTx = new C26143CTx();
                c26143CTx.A00 = fbUserSession6;
                c26143CTx.A02 = c2dt;
                c26143CTx.A03 = executorService;
                c26143CTx.A01 = CallerContext.A0B("TamImageHelper");
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c26143CTx;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return new C28139DNo((C2JG) this.A00);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                DWs dWs = (DWs) this.A00;
                FbUserSession fbUserSession7 = dWs.A01;
                C37781kC c37781kC = (C37781kC) AbstractC29061Hl.A06(fbUserSession7, 65700);
                C273418w.A0G(dWs.A08);
                Context context3 = dWs.A00;
                ExecutorService executorService2 = (ExecutorService) C273418w.A0D(dWs.A06);
                C2DT c2dt2 = (C2DT) C273418w.A0D(dWs.A04);
                InterfaceC17960lN interfaceC17960lN = (InterfaceC17960lN) C273418w.A0D(dWs.A03);
                C0Js c0Js = (C0Js) C273418w.A0D(dWs.A05);
                C27794D4n c27794D4n2 = C27765D3a.A0A;
                AbstractC22363AkO.A0u(3, c37781kC, executorService2, c2dt2, interfaceC17960lN);
                C24750yX.A0G(c0Js, 7);
                C27765D3a c27765D3a2 = new C27765D3a();
                c27765D3a2.A01 = fbUserSession7;
                c27765D3a2.A00 = context3;
                c27765D3a2.A07 = c37781kC;
                c27765D3a2.A08 = executorService2;
                c27765D3a2.A04 = c2dt2;
                c27765D3a2.A02 = interfaceC17960lN;
                c27765D3a2.A03 = c0Js;
                c27765D3a2.A05 = C273318u.A01(context3, 131352);
                c27765D3a2.A06 = C273318u.A01(context3, 66265);
                c27765D3a2.A09 = AnonymousClass016.A01(new C29102DnB(c27765D3a2, 36));
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c27765D3a2;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                suggestedConnectionsExplainerBottomSheetFragment = new SuggestedConnectionsExplainerBottomSheetFragment();
                c0x0 = ((C24677Bje) this.A00).A02;
                suggestedConnectionsExplainerBottomSheetFragment.A0x(c0x0, "SuggestedConnectionsExplainerBottomSheetFragment");
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                C25129Bqw c25129Bqw = (C25129Bqw) this.A00;
                if (!c25129Bqw.A04.A01) {
                    ViewModel viewModelA0J = AbstractC22353AkE.A0J(c25129Bqw.A0A.A00.A0K);
                    C22494AmY.A02(viewModelA0J, ViewModelKt.getViewModelScope(viewModelA0J), 27);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                ViewModel viewModelA0J2 = AbstractC22353AkE.A0J(((C25129Bqw) this.A00).A0A.A00.A0K);
                C22494AmY.A02(viewModelA0J2, ViewModelKt.getViewModelScope(viewModelA0J2), 26);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                C27786D4d c27786D4d = ((C25129Bqw) this.A00).A09;
                AbstractC26425CdG.A00(EnumC81693qi.A1g);
                C27786D4d.A00(c27786D4d);
                ((C40331pT) C273418w.A0D(c27786D4d.A05)).A01();
                return C0Es.A00;
            case 44:
                C27786D4d c27786D4d2 = ((C25129Bqw) this.A00).A09;
                AbstractC26425CdG.A00(EnumC81693qi.A0g);
                C27786D4d.A00(c27786D4d2);
                return C0Es.A00;
            case 45:
                final C122645pw c122645pw = (C122645pw) this.A00;
                return new C07750Cc(new InterfaceC09600Lq() { // from class: X.5px
                    @Override // p000X.InterfaceC09600Lq
                    public ArrayList Aty() {
                        return AbstractC16250gj.A1D(new IntentFilter("com.facebook.orca.ACTION_JEWEL_PREFETCH"));
                    }

                    @Override // p000X.InterfaceC09600Lq
                    public void CO9(Context context4, Intent intent, C0NL c0nl) {
                        C24750yX.A0G(intent, 1);
                        if (C24750yX.areEqual(intent.getAction(), "com.facebook.orca.ACTION_JEWEL_PREFETCH")) {
                            ((JewelDataProvider) C273418w.A0D(c122645pw.A02)).A08();
                        }
                    }
                });
            case 46:
                B4V.A02((B4V) this.A00);
                return C0Es.A00;
            case 47:
                return this.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return AbstractC22353AkE.A0t(this.A00);
            case 49:
                return AbstractC22360AkL.A0I(this.A00);
        }
    }
}
