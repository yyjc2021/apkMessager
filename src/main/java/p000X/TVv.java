package p000X;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.montage.forked.model.viewer.ViewerPollVoteInfo;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.resources.p103ui.FbAutoFitTextView;
import com.facebook.user.model.User;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TVv {
    public static final C28051Cd A0S;
    public static final float[] A0T = {0.0f, 1.0f};
    public static final int[] A0U;
    public static final int[] A0V;
    public static final int[] A0W;
    public static final int[] A0X;
    public static final int[] A0Y;
    public static final int[] A0Z;
    public static final int[] A0a;
    public static final int[] A0b;
    public static final int[] A0c;
    public static final C28051Cd A0d;
    public static final int[] A0e;
    public static final int[] A0f;
    public float A00;
    public int A01;
    public AnimatorSet A02;
    public Context A03;
    public Resources A04;
    public View A05;
    public FbUserSession A06;
    public C02P A07;
    public C0M4 A08;
    public C0M4 A09;
    public C0M4 A0A;
    public C0M4 A0B;
    public C0M4 A0C;
    public C0M4 A0D;
    public C0M4 A0E;
    public IFC A0F;
    public JUC A0G;
    public InterfaceC36298HMz A0H;
    public EH0 A0I;
    public InterfaceC36408HRi A0J;
    public List A0K;
    public List A0L;
    public List A0M;
    public List A0N;
    public boolean A0O;
    public boolean A0P;
    public boolean A0Q;
    public boolean A0R;

    static {
        C28051Cd c28051Cd = (C28051Cd) AbstractC28041Cc.A04.A06("poll_overlay_state/");
        A0d = c28051Cd;
        A0S = (C28051Cd) c28051Cd.A06("reshare_nux_count/");
        A0U = new int[]{C01872._name_removed__res_0x7f1801b9, C01872._name_removed__res_0x7f1801b0};
        A0c = new int[]{C01872._name_removed__res_0x7f180003, C01872._name_removed__res_0x7f180003};
        A0W = new int[]{C01872._name_removed__res_0x7f180266, C01872._name_removed__res_0x7f180266};
        A0V = new int[]{C01872._name_removed__res_0x7f180161, C01872._name_removed__res_0x7f180161};
        A0X = new int[]{C01872._name_removed__res_0x7f180160, C01872._name_removed__res_0x7f180160};
        A0a = new int[]{-16751407, -13447731};
        A0b = new int[]{-787713, -787713};
        A0Y = new int[]{-12705893, -5492862};
        A0Z = new int[]{-527876, -527876};
        A0f = new int[]{R.id._name_removed__res_0x7f0b11d6, R.id._name_removed__res_0x7f0b11d8};
        A0e = new int[]{R.id._name_removed__res_0x7f0b0b2e, R.id._name_removed__res_0x7f0b0b30};
    }

    public static final TVv A00(Object obj) {
        TVv tVv = new TVv();
        tVv.A0E = new C271918d(FbInjector.A00(), 101161);
        tVv.A0A = C271918d.A00(66265);
        tVv.A03 = FbInjector.A00();
        tVv.A0D = C271818c.A00(16398);
        tVv.A07 = (C02P) C272118f.A01(131141);
        tVv.A08 = C271818c.A00(131160);
        tVv.A0C = C271818c.A00(65663);
        tVv.A0B = C271818c.A00(65555);
        tVv.A01 = -1;
        tVv.A09 = C271818c.A00(65663);
        tVv.A0H = new C58962Tfp(tVv);
        tVv.A00 = -1.0f;
        tVv.A06 = (FbUserSession) obj;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return tVv;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A01(GradientDrawable gradientDrawable, TVv tVv, int[] iArr) {
        boolean z;
        InterfaceC36408HRi interfaceC36408HRi = tVv.A0J;
        if (interfaceC36408HRi != null) {
            AbstractC34428GQz.A01(interfaceC36408HRi);
            z = AbstractC34428GQz.A01(tVv.A0J).A0x() == "TWO_OPTION_COMBINED_V2";
        }
        gradientDrawable.mutate();
        if (z) {
            gradientDrawable.setOrientation(GradientDrawable.Orientation.LEFT_RIGHT);
        }
        gradientDrawable.setColors(iArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A02(FbUserSession fbUserSession, C58401TDe c58401TDe, TVv tVv, String str) {
        List list;
        boolean z;
        int i;
        float f;
        View view;
        TXq tXq;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        int i2 = 0;
        while (true) {
            list = c58401TDe.A04;
            if (i2 >= list.size()) {
                break;
            }
            arrayListA0t.add(((TFK) list.get(i2)).A05);
            i2++;
        }
        C58338TAm c58338TAm = new C58338TAm(tVv.A00);
        KGT kgt = new KGT(c58338TAm, 0);
        Iterator it = arrayListA0t.iterator();
        while (it.hasNext()) {
            ((FbAutoFitTextView) it.next()).A01 = kgt;
        }
        for (int i3 = 0; i3 < list.size(); i3++) {
            TFK tfk = (TFK) list.get(i3);
            tfk.A05.setText(tfk.A07);
            tfk.A06.setText(tVv.A04.getString(2132030599, AnonymousClass001.A1Z(tfk.A02)));
            View view2 = tfk.A04;
            if (tfk.A0B.A02) {
                z = tfk.A02 > 0;
            }
            int i4 = 8;
            view2.setVisibility(z ? 0 : 8);
            View view3 = tfk.A03;
            if (tfk.A0B.A02) {
                i = tfk.A02 > 0 ? 0 : 8;
            }
            view3.setVisibility(i);
            FbAutoFitTextView fbAutoFitTextView = tfk.A06;
            if (tfk.A0B.A02 && tfk.A02 > 0) {
                i4 = 0;
            }
            fbAutoFitTextView.setVisibility(i4);
            boolean z2 = c58401TDe.A02;
            View view4 = tfk.A03;
            if (z2) {
                AbstractC34428GQz.A03(view4, tfk.A02);
                view = tfk.A04;
                f = tfk.A00;
            } else {
                f = 50.0f;
                AbstractC34428GQz.A03(view4, 50.0f);
                view = tfk.A04;
            }
            AbstractC34428GQz.A03(view, f);
            if (!tVv.A0O) {
                tfk.A04.setAlpha(1.0f);
            }
            if (tVv.A0Q) {
                View view5 = tfk.A04;
                Preconditions.checkNotNull(str);
                view5.setOnTouchListener(new TY0(fbUserSession, c58401TDe, tVv, str, tfk.A01));
            } else if (AbstractC56224RyX.A0X(tVv) != null && AbstractC56224RyX.A0X(tVv).getBooleanValue(-282985720)) {
                View view6 = tfk.A04;
                Preconditions.checkNotNull(str);
                int i5 = tfk.A01;
                if (c58401TDe.A00) {
                    Integer num = C1C7.A00;
                    tXq = new TXq(fbUserSession, new C29931Lm(fbUserSession, 163908), tVv, str, i5);
                } else {
                    tXq = null;
                }
                view6.setOnClickListener(tXq);
            }
            A05(tfk, tVv, i3);
        }
        ViewParent parent = ((TFK) list.get(0)).A03.getParent();
        Preconditions.checkNotNull(parent);
        ((LinearLayout) parent).setShowDividers(2);
        float f2 = c58338TAm.A00;
        Iterator it2 = arrayListA0t.iterator();
        while (it2.hasNext()) {
            TextView textView = (TextView) it2.next();
            textView.setTextSize(0, f2);
            textView.setVisibility(0);
        }
    }

    public static void A03(FbUserSession fbUserSession, TVv tVv) {
        tVv.A0O = true;
        C58540TMl c58540TMl = (C58540TMl) C1C7.A04(fbUserSession, 163908);
        InterfaceC36408HRi interfaceC36408HRi = tVv.A0J;
        Preconditions.checkNotNull(interfaceC36408HRi);
        TCy tCy = new TCy(fbUserSession, tVv, c58540TMl, interfaceC36408HRi);
        tVv.A02 = new AnimatorSet();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = tCy.A00.A04.iterator();
        while (it.hasNext()) {
            arrayListA0t.add(ObjectAnimator.ofFloat(((TFK) it.next()).A04, "alpha", 1.0f, 0.0f).setDuration(150L));
        }
        tVv.A02.playTogether(arrayListA0t);
        tVv.A02.setInterpolator(new AccelerateDecelerateInterpolator());
        tVv.A02.addListener(new C42049Jua(2, tVv, tCy, fbUserSession));
        C0ID.A00(tVv.A02);
    }

    public static void A04(FbUserSession fbUserSession, TVv tVv, InterfaceC36408HRi interfaceC36408HRi, String str, int i) {
        C58540TMl c58540TMl = (C58540TMl) C1C7.A04(fbUserSession, 163908);
        InterfaceC17960lN interfaceC17960lN = (InterfaceC17960lN) tVv.A08.get();
        MontageCard montageCard = ((EIG) interfaceC36408HRi).A01;
        long j = (montageCard.A05 + 86400000) / 1000;
        C24750yX.A0G(interfaceC17960lN, 0);
        if (interfaceC17960lN.now() <= j * 1000) {
            C24750yX.A0G(str, 0);
            if (c58540TMl.A09.containsKey(str)) {
                return;
            }
            C56529SCm c56529SCm = new C56529SCm();
            String str2 = montageCard.A0G;
            GCA gca = (GCA) C1C7.A04(fbUserSession, 101145);
            AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
            String strA00 = ECE.A00(13);
            C06T c06tA02 = anonymousClass067.A02();
            C06T.A00(c06tA02, str2, strA00);
            C06T.A00(c06tA02, Integer.valueOf(i), "option");
            C06T.A00(c06tA02, str, "story_card_poll_id");
            C06T.A00(c06tA02, gca.A00(), ECE.A00(452));
            C06T.A00(c06tA02, ((User) tVv.A0A.get()).A17, "actor_id");
            if (str2 != null) {
                C06T.A00(c06tA02, str2, "story_id");
            }
            GraphQlQueryParamSet.A00(c06tA02, ((C84783ws) c56529SCm).A00, "input");
            C1OB c1obA02 = C1O9.A02(tVv.A06);
            C99824lL c99824lL = new C99824lL(c56529SCm);
            c99824lL.A07 = new C53582a8(158987426143252L);
            ListenableFuture listenableFutureA05 = c1obA02.A05(c99824lL, C1081055s.A02);
            C1E6.A0C(tVv.A0D, new KJW(fbUserSession, interfaceC36408HRi, tVv, c58540TMl, str, 1), listenableFutureA05);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:141:0x00a7 A[PHI: r11 r13
      0x00a7: PHI (r11v4 int[]) = (r11v3 int[]), (r11v8 int[]) binds: [B:140:0x00a5, B:134:0x0083] A[DONT_GENERATE, DONT_INLINE]
      0x00a7: PHI (r13v6 int) = (r13v5 int), (r13v12 int) binds: [B:140:0x00a5, B:134:0x0083] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:193:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x019f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A05(TFK tfk, TVv tVv, int i) {
        int[] iArrA08;
        int i2;
        int[] iArr;
        int[] iArrA082;
        float[] fArr;
        int[] iArrA083;
        C57138Sgk c57138Sgk;
        int i3;
        int[] iArrA084;
        int[] iArr2;
        int[] iArr3;
        InterfaceC36408HRi interfaceC36408HRi = tVv.A0J;
        if (interfaceC36408HRi != null) {
            AbstractC34428GQz.A01(interfaceC36408HRi);
            if (AbstractC34428GQz.A01(tVv.A0J).A0x() != null) {
                String strA0x = AbstractC34428GQz.A01(tVv.A0J).A0x();
                if (strA0x.equals(ECE.A00(8))) {
                    Preconditions.checkArgument(i < 2);
                    iArrA08 = i == 0 ? T9G.A01 : T9G.A02;
                    FbAutoFitTextView fbAutoFitTextView = tfk.A05;
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) fbAutoFitTextView.getLayoutParams();
                    marginLayoutParams.setMargins(0, 0, 0, 0);
                    fbAutoFitTextView.setLayoutParams(marginLayoutParams);
                    int iIntValue = tfk.A00().intValue();
                    if (iIntValue == 0 || iIntValue == 2 || iIntValue == 4) {
                        i2 = C01872._name_removed__res_0x7f180267;
                        iArr = A0c;
                    } else {
                        if (iIntValue != 1 && iIntValue != 3) {
                            throw AnonymousClass001.A0L("Please handle this case.");
                        }
                        i2 = C01872._name_removed__res_0x7f180267;
                        iArr = A0W;
                    }
                    iArrA082 = A08(tVv, iArr);
                    fArr = T9G.A00;
                } else {
                    boolean zEquals = strA0x.equals("TWO_OPTION_COMBINED_V2");
                    int i4 = tfk.A02;
                    if (zEquals) {
                        boolean zA1W = AbstractC165627oS.A1W(i4, 50);
                        int i5 = tfk.A01;
                        int i6 = i5 == 0 ? -6405153 : -16735247;
                        FbAutoFitTextView fbAutoFitTextView2 = tfk.A05;
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) fbAutoFitTextView2.getLayoutParams();
                        marginLayoutParams2.setMargins(25, 0, 25, 0);
                        fbAutoFitTextView2.setLayoutParams(marginLayoutParams2);
                        int iIntValue2 = tfk.A00().intValue();
                        if (iIntValue2 != 0) {
                            if (iIntValue2 != 2) {
                                if (iIntValue2 == 4) {
                                    iArrA083 = A08(tVv, A0c);
                                } else if (iIntValue2 != 1) {
                                    if (iIntValue2 != 3) {
                                        throw AnonymousClass001.A0L("Please handle this case.");
                                    }
                                    iArrA083 = i5 == 0 ? A0Z : A0b;
                                }
                                c57138Sgk = new C57138Sgk();
                                c57138Sgk.A00 = -11513259;
                                c57138Sgk.A01 = i6;
                                c57138Sgk.A02 = iArrA083;
                            }
                            if (zA1W) {
                                i3 = -11513259;
                                iArrA084 = A08(tVv, A0c);
                            } else {
                                i3 = -1;
                                i6 = -1;
                                iArrA084 = i5 == 0 ? A0Y : A0a;
                            }
                            c57138Sgk = new C57138Sgk();
                            c57138Sgk.A00 = i3;
                            c57138Sgk.A01 = i6;
                            c57138Sgk.A02 = iArrA084;
                        } else {
                            if (!tfk.A08 || !tfk.A0B.A02 || i4 <= 0) {
                                iArrA083 = A08(tVv, A0c);
                                c57138Sgk = new C57138Sgk();
                                c57138Sgk.A00 = i6;
                                c57138Sgk.A01 = i6;
                                c57138Sgk.A02 = iArrA083;
                            }
                            if (zA1W) {
                            }
                            c57138Sgk = new C57138Sgk();
                            c57138Sgk.A00 = i3;
                            c57138Sgk.A01 = i6;
                            c57138Sgk.A02 = iArrA084;
                        }
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        int[] iArr4 = c57138Sgk.A02;
                        Preconditions.checkArgument(C18O.A1U(iArr4.length, 2));
                        Drawable background = tfk.A03.getBackground();
                        Preconditions.checkNotNull(background);
                        A01((GradientDrawable) background, tVv, iArr4);
                        fbAutoFitTextView2.setTextColor(c57138Sgk.A01);
                        tfk.A06.setTextColor(c57138Sgk.A00);
                        return;
                    }
                    boolean z = i4 < 30;
                    FbAutoFitTextView fbAutoFitTextView3 = tfk.A05;
                    ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) fbAutoFitTextView3.getLayoutParams();
                    marginLayoutParams3.setMargins(0, 0, 0, 0);
                    fbAutoFitTextView3.setLayoutParams(marginLayoutParams3);
                    int iIntValue3 = tfk.A00().intValue();
                    if (iIntValue3 != 0) {
                        if (iIntValue3 != 2) {
                            if (iIntValue3 == 4) {
                                i2 = C01872._name_removed__res_0x7f180161;
                                iArr3 = A0c;
                            } else if (iIntValue3 == 1) {
                                i2 = C01872._name_removed__res_0x7f180003;
                                if (z) {
                                    i2 = C01872._name_removed__res_0x7f180161;
                                }
                                iArrA082 = A08(tVv, A0U);
                                iArr2 = !z ? A0c : A0V;
                            } else {
                                if (iIntValue3 != 3) {
                                    throw AnonymousClass001.A0L("Please handle this case.");
                                }
                                i2 = C01872._name_removed__res_0x7f180161;
                                iArr3 = A0X;
                            }
                            iArrA082 = A08(tVv, iArr3);
                            iArr2 = A0U;
                        } else {
                            i2 = C01872._name_removed__res_0x7f180161;
                            iArrA082 = A08(tVv, A0c);
                            iArr2 = A0V;
                        }
                        iArrA08 = A08(tVv, iArr2);
                        fArr = A0T;
                    } else {
                        i2 = C01872._name_removed__res_0x7f180161;
                        iArrA082 = A08(tVv, A0c);
                        if (!z || i4 <= 0) {
                            iArr2 = A0U;
                        }
                        iArrA08 = A08(tVv, iArr2);
                        fArr = A0T;
                    }
                }
                tVv.A06(tfk, fArr, iArrA082, iArrA08, i2);
            }
        }
    }

    private void A06(TFK tfk, float[] fArr, int[] iArr, int[] iArr2, int i) {
        Preconditions.checkArgument(fArr.length == iArr2.length);
        Drawable background = tfk.A03.getBackground();
        Preconditions.checkNotNull(background);
        A01((GradientDrawable) background, this, iArr);
        FbAutoFitTextView fbAutoFitTextView = tfk.A05;
        fbAutoFitTextView.getPaint().setShader(new LinearGradient(0.0f, 0.0f, AbstractC36435HSq.A04(fbAutoFitTextView), AbstractC36435HSq.A05(fbAutoFitTextView), iArr2, fArr, Shader.TileMode.CLAMP));
        tfk.A06.setTextColor(this.A04.getColor(i));
    }

    public static void A07(TVv tVv, InterfaceC36408HRi interfaceC36408HRi, String str, int i) {
        C58540TMl c58540TMl = (C58540TMl) C1C7.A04(tVv.A06, 163908);
        C24750yX.A0G(str, 0);
        Map map = c58540TMl.A09;
        if (map.containsKey(str)) {
            return;
        }
        long jA07 = AbstractC93734aB.A07(((EIG) interfaceC36408HRi).A01.A05 + 86400000);
        if (map.containsKey(str)) {
            throw C18N.A0k();
        }
        map.put(str, new ViewerPollVoteInfo(0, i, str, jA07));
        C58540TMl.A00(c58540TMl);
    }

    public static int[] A08(TVv tVv, int[] iArr) {
        int[] iArr2 = new int[2];
        int i = 0;
        do {
            iArr2[i] = tVv.A04.getColor(iArr[i]);
            i++;
        } while (i < 2);
        return iArr2;
    }

    @NeverInline
    public void A09() {
        C30371EKd c30371EKd = (C30371EKd) C1C7.A04(this.A06, 101160);
        InterfaceC36298HMz interfaceC36298HMz = this.A0H;
        C24750yX.A0G(interfaceC36298HMz, 0);
        c30371EKd.A03.remove(interfaceC36298HMz);
    }

    public void A0A() {
        View view = this.A05;
        if (view != null) {
            if (this.A0O) {
                view.postDelayed(new TtJ(this), 1000L);
                return;
            }
            FbUserSession fbUserSession = this.A06;
            C58540TMl c58540TMl = (C58540TMl) C1C7.A04(fbUserSession, 163908);
            InterfaceC36408HRi interfaceC36408HRi = this.A0J;
            Preconditions.checkNotNull(interfaceC36408HRi);
            TCy tCy = new TCy(fbUserSession, this, c58540TMl, interfaceC36408HRi);
            EKY.A01.A01(this.A05, tCy.A01);
            if (this.A07 == C02P.A0k || !this.A0R) {
                if (this.A05 != null) {
                    A02(fbUserSession, tCy.A00, this, tCy.A02);
                    this.A05.setVisibility(0);
                    return;
                }
                return;
            }
            C02M.A05("PollStickerOverlayController.Runnable3.run", 1226868830);
            try {
                if (this.A05 != null) {
                    A02(fbUserSession, tCy.A00, this, tCy.A02);
                    this.A05.setVisibility(0);
                }
                C02M.A00(224659008);
            } catch (Throwable th) {
                C02M.A00(1710133348);
                throw th;
            }
        }
    }

    public void A0B(View view, IFC ifc, boolean z, boolean z2) {
        Typeface typefaceCreateFromAsset;
        C02P c02p = this.A07;
        C02P c02p2 = C02P.A0Q;
        if (c02p == c02p2) {
            typefaceCreateFromAsset = Typeface.DEFAULT;
        } else {
            typefaceCreateFromAsset = Typeface.createFromAsset(view.getContext().getAssets(), this.A0P ? "fonts/InstagramSansCondensed-Regular.otf" : AbstractC36434HSp.A00(313));
        }
        this.A0Q = z2;
        this.A0P = z;
        this.A0R = true;
        this.A05 = view;
        this.A04 = view.getResources();
        this.A0M = AnonymousClass001.A0t();
        this.A0N = AnonymousClass001.A0t();
        this.A0L = AnonymousClass001.A0t();
        this.A0K = AnonymousClass001.A0t();
        this.A0F = ifc;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        int[] iArr = A0f;
        int i = 0;
        int i2 = 0;
        do {
            AnonymousClass001.A1J(arrayListA0t, iArr[i2]);
            i2++;
        } while (i2 < 2);
        if (((C53532a3) this.A0B.get()).A01()) {
            Collections.reverse(arrayListA0t);
        }
        Iterator it = arrayListA0t.iterator();
        while (it.hasNext()) {
            View viewRequireViewById = this.A05.requireViewById(C18P.A08(it));
            this.A0M.add(viewRequireViewById);
            TextView textView = (TextView) viewRequireViewById.requireViewById(R.id._name_removed__res_0x7f0b11d1);
            TextView textView2 = (TextView) viewRequireViewById.requireViewById(R.id._name_removed__res_0x7f0b11d0);
            textView.setTypeface(typefaceCreateFromAsset);
            C02P c02p3 = this.A07;
            int i3 = C01882._name_removed__res_0x7f1900b8;
            if (c02p3 == c02p2) {
                i3 = C01882._name_removed__res_0x7f190062;
            }
            textView.setTextSize(r6.getDimensionPixelSize(i3));
            textView2.setTypeface(typefaceCreateFromAsset);
            C02P c02p4 = this.A07;
            int i4 = C01882._name_removed__res_0x7f1900b8;
            if (c02p4 == c02p2) {
                i4 = C01882._name_removed__res_0x7f190062;
            }
            textView2.setTextSize(r6.getDimensionPixelSize(i4));
            C2KC.A01(textView, C0RG.A15);
            this.A00 = textView.getTextSize();
            this.A0N.add(textView);
            this.A0L.add(textView2);
        }
        int[] iArr2 = A0e;
        do {
            int i5 = iArr2[i];
            List list = this.A0K;
            View viewFindViewById = this.A05.findViewById(i5);
            list.add(viewFindViewById);
            Preconditions.checkNotNull(viewFindViewById);
            Drawable background = viewFindViewById.getBackground();
            Preconditions.checkNotNull(background);
            background.mutate();
            i++;
        } while (i < 2);
    }

    public boolean A0C(InterfaceC36408HRi interfaceC36408HRi) {
        if (!AnonymousClass001.A1S(this.A05) || AbstractC34428GQz.A01(interfaceC36408HRi).getBooleanValue(-1456068130) || C18N.A0Q(this.A0C).Atr(A0S, 0) >= 0) {
            return false;
        }
        FbUserSession fbUserSession = this.A06;
        C58540TMl c58540TMl = (C58540TMl) C1C7.A04(fbUserSession, 163908);
        InterfaceC36408HRi interfaceC36408HRi2 = this.A0J;
        Preconditions.checkNotNull(interfaceC36408HRi2);
        C58401TDe c58401TDe = new TCy(fbUserSession, this, c58540TMl, interfaceC36408HRi2).A00;
        return (c58401TDe == null || c58401TDe.A05) ? false : true;
    }
}
