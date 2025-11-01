package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.expression.effect.interactive.metadata.InteractiveEffectMetadata;
import com.facebook.messaging.montage.model.art.BaseItem;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.FacebookProgressCircleView;
import com.google.common.collect.ImmutableList;
import com.meta.metaai.imagine.creation.model.ImagineCreateParams;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.model.ImagineFeature;
import com.meta.metaai.imagine.model.ImagineSource;
import com.meta.metaai.imagine.model.PromptParams;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import java.util.List;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.9AM */
/* loaded from: classes5.dex */
public final class C9AM extends C4K7 implements InterfaceC22093Afb, InterfaceC21963AdM, CallerContextable {
    public static final String A0O = C9AM.class.getName();
    public static final String __redex_internal_original_name = "RtcExpressionCircularEffectsAdapter";
    public long A00;
    public Context A01;
    public Handler A02;
    public FbUserSession A03;
    public AbstractC200779fq A04;
    public AbstractC1919993c A05;
    public C9a7 A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public C273418w A0B;
    public C273418w A0C;
    public C273418w A0D;
    public C273418w A0E;
    public C273418w A0F;
    public C273418w A0G;
    public AbstractC200789fr A0H;
    public AbstractC200799fs A0I;
    public ImmutableList A0J;
    public Integer A0K;
    public Runnable A0L;
    public Set A0M;
    public boolean A0N;

    public static final Integer A00(C9AM c9am) {
        C8JB c8jbA0i = AbstractC165627oS.A0i(c9am);
        if (c8jbA0i.A0E().ordinal() == 8) {
            return c8jbA0i.A0G(((A2B) AbstractC165617oR.A0n(c9am, 66396)).A08);
        }
        C8JB c8jbA0i2 = AbstractC165627oS.A0i(c9am);
        return Integer.valueOf(c8jbA0i2.A0A(c8jbA0i2.A0C()));
    }

    public static final void A01(FbUserSession fbUserSession, C92Q c92q, C9AM c9am, Integer num, int i) {
        Activity activityA0B = AbstractC165637oT.A0B();
        C24750yX.A0F(activityA0B);
        C24750yX.A0G(fbUserSession, 0);
        ImagineSource imagineSource = ImagineSource.A0o;
        Integer num2 = C0RG.A01;
        ImageAspectRatio imageAspectRatio = ImageAspectRatio.A02;
        PromptParams promptParams = new PromptParams(null, null, false, false, false, true);
        ImagineFeature imagineFeature = ImagineFeature.A02;
        String strA0e = C18O.A0e();
        MetaAILoggingParams metaAILoggingParams = new MetaAILoggingParams(EnumC40066Izg.MISC, null, strA0e, null, null, null, null, null, null, null, null);
        Integer num3 = C0RG.A00;
        AbstractC42014Jtp.A04(activityA0B, fbUserSession, new ImagineCreateParams(null, null, null, imageAspectRatio, imagineFeature, imagineSource, null, null, promptParams, metaAILoggingParams, null, null, num2, num3, num3, null, null, null, strA0e, null, null, null, null, 4, false, false, false, false, true, false, false, true, true, false, false, false, false, false, false, false, false), new C21481AOj(c92q, c9am, num, i), C43888Kmy.A00, C43889Kmz.A00);
    }

    public static final void A02(C92Q c92q, C9AM c9am, int i) {
        EffectItem effectItemA01 = c92q.A01();
        FbUserSession fbUserSession = c9am.A03;
        Context context = c9am.A01;
        C273418w c273418wA00 = AbstractC29061Hl.A00(context, fbUserSession, 66475);
        if (effectItemA01 != null) {
            C0M4 c0m4 = c273418wA00.A00;
            if (!effectItemA01.equals(((C8I7) c0m4.get()).A02)) {
                if (((C8I7) c0m4.get()).A0F() && ((C8I7) c0m4.get()).A02 != null) {
                    C273418w.A0C(((C201669ha) AbstractC29061Hl.A04(context, fbUserSession, 67108)).A00).markerEnd(579669752, (short) 4);
                }
                C201669ha c201669ha = (C201669ha) AbstractC29061Hl.A04(context, fbUserSession, 67108);
                c201669ha.A00(new C207029ru("avatar_preset_tray", true), effectItemA01.A07());
                c201669ha.A01("cache");
            }
        }
        ((C4C8) C273418w.A0D(c9am.A08)).Chn(new AUE(c92q, c9am, i));
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A03(C92Q c92q, C9AM c9am, int i) {
        FbUserSession fbUserSession = c9am.A03;
        C175488Hc c175488Hc = (C175488Hc) AbstractC29061Hl.A04(c9am.A01, fbUserSession, 67691);
        EffectItem effectItemA01 = c92q.A01();
        if (effectItemA01 != null && effectItemA01.A01() == c9am.A00) {
            A01(fbUserSession, c92q, c9am, A00(c9am), i);
        }
        Integer num = C0RG.A00;
        C8I5 c8i5 = C8I5.A09;
        if (effectItemA01 != null) {
            if (!C175488Hc.A04(c175488Hc)) {
                c175488Hc.A09(c8i5, effectItemA01, num, true, false, true, false);
                if (!c9am.A0N) {
                    Runnable runnableC21535AQl = c9am.A0L;
                    if (runnableC21535AQl == null) {
                        runnableC21535AQl = new RunnableC21535AQl(c9am);
                        c9am.A0L = runnableC21535AQl;
                    }
                    ((C4C8) C273418w.A0D(c9am.A08)).Cht(runnableC21535AQl, 150L);
                }
                AbstractC93754aD.A0I(c9am.A0G).post(new RunnableC21588ASm(c9am, i));
                return;
            }
            AbstractC165617oR.A1T((C133746Pz) C273418w.A0D(c175488Hc.A0R), 2132032470);
        }
        if (c92q instanceof C193779Co) {
            InterfaceC22267Ain interfaceC22267Ain = ((C193779Co) c92q).A00;
            if (!C175488Hc.A04(c175488Hc)) {
                C0M4 c0m4A0I = AbstractC165607oQ.A0I(c175488Hc.A08);
                if (A0S.A00(interfaceC22267Ain) == num) {
                    C175488Hc.A00(c175488Hc).A07 = interfaceC22267Ain;
                    A0S a0s = (A0S) c0m4A0I.get();
                    C205399on c205399on = new C205399on(c175488Hc);
                    if (interfaceC22267Ain instanceof AD4) {
                        ((AD4) interfaceC22267Ain).A00(new AD5(c205399on), C273418w.A0E(a0s.A00));
                    }
                }
                if (!c9am.A0N) {
                }
                AbstractC93754aD.A0I(c9am.A0G).post(new RunnableC21588ASm(c9am, i));
                return;
            }
            AbstractC165617oR.A1T((C133746Pz) C273418w.A0D(c175488Hc.A0R), 2132032470);
        }
    }

    public static final void A04(C9AM c9am) {
        C8JB c8jbA0i = AbstractC165627oS.A0i(c9am);
        if (c8jbA0i.A05.isEmpty()) {
            C8JB.A04(c8jbA0i.A0E(), c8jbA0i);
        }
        ImmutableList immutableList = c8jbA0i.A05;
        if (immutableList != c9am.A0J) {
            c9am.A0J = immutableList;
            c9am.A07();
            if (c9am.A0K != null) {
                c9am.A0K = Integer.valueOf(c8jbA0i.A0A(c8jbA0i.A0C()));
            }
        }
    }

    public static final boolean A05(C92Q c92q, C9AM c9am) {
        long jA01;
        long jA012;
        EffectItem effectItemA01 = c92q.A01();
        InterfaceC22267Ain interfaceC22267Ain = c92q instanceof C193779Co ? ((C193779Co) c92q).A00 : null;
        FbUserSession fbUserSession = c9am.A03;
        Context context = c9am.A01;
        EffectItem effectItemA0D = ((C8JB) AbstractC29061Hl.A04(context, fbUserSession, 66075)).A0D();
        InterfaceC22267Ain interfaceC22267Ain2 = ((A2B) AbstractC165617oR.A0n(c9am, 66396)).A08;
        int i = c92q.A00;
        if (i != 3) {
            if (i == 1) {
                if (c92q.A00() == -5) {
                    if (((A2B) AbstractC29061Hl.A04(context, fbUserSession, 66396)).A08 == null) {
                        return true;
                    }
                } else if (effectItemA0D == null || AbstractC202069iL.A00(effectItemA0D)) {
                    return true;
                }
            }
        }
        if (effectItemA01 == null || effectItemA0D == null) {
            if (interfaceC22267Ain != null && interfaceC22267Ain2 != null) {
                jA01 = ((AD4) interfaceC22267Ain).A02;
                jA012 = ((AD4) interfaceC22267Ain2).A02;
            }
        }
        jA01 = effectItemA0D.A01();
        jA012 = effectItemA01.A01();
        return jA01 == jA012;
    }

    public static final boolean A06(C92Q c92q, C9AM c9am) {
        EffectItem effectItemA01 = c92q.A01();
        return effectItemA01 != null && effectItemA01.A06() && C18N.A1X(C177198Rk.A01(c9am.A0F.A00), 36319403096292649L);
    }

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ void A0H(C44C c44c) {
        Number number;
        C9AT c9at = (C9AT) c44c;
        C24750yX.A0G(c9at, 0);
        C92Q c92q = c9at.A0B;
        if (c92q != null) {
            C1918191y c1918191y = (C1918191y) C273418w.A0D(this.A0B);
            FbUserSession fbUserSession = this.A03;
            long jA00 = c92q.A00();
            C24750yX.A0G(fbUserSession, 0);
            if (AbstractC165637oT.A1a(fbUserSession) || (number = (Number) c1918191y.A00.get(jA00)) == null) {
                return;
            }
            int iIntValue = number.intValue();
            C273418w c273418w = c1918191y.A01;
            C273418w.A0C(c273418w).markerEnd(51970050, iIntValue, (short) 4);
            C273418w.A0C(c273418w).markerEnd(51970052, iIntValue, (short) 4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ void A0I(C44C c44c, List list, int i) {
        View view;
        int i2;
        C9AT c9at = (C9AT) c44c;
        C24750yX.A0H(c9at, 0, list);
        if (list.isEmpty()) {
            Bro(c9at, i);
            return;
        }
        C92Q c92q = (C92Q) this.A0J.get(i);
        for (Object obj : list) {
            if (obj == C9YI.A04) {
                ((C4C8) C273418w.A0D(this.A08)).Chn(new AUF(c92q, c9at, this));
            } else if (obj == C9YI.A06) {
                C24750yX.A0F(c92q);
                boolean zA05 = A05(c92q, this);
                if (c9at.A0B(zA05)) {
                    ((C44C) c9at).A0I.setSelected(zA05);
                    ((C1918191y) C273418w.A0D(this.A0B)).A02(this.A03, c92q.A00(), zA05);
                }
            } else if (obj == C9YI.A02) {
                c9at.A08.setVisibility(0);
            } else {
                if (obj == C9YI.A03) {
                    view = c9at.A08;
                } else if (obj == C9YI.A05) {
                    EffectItem effectItemA01 = c92q.A01();
                    boolean zA02 = ((C41753Jmy) C273418w.A0D(this.A0C)).A02();
                    if (effectItemA01 != null && effectItemA01.A10 && zA02) {
                        view = c9at.A05;
                        i2 = 0;
                        view.setVisibility(i2);
                    } else {
                        view = c9at.A05;
                    }
                }
                i2 = 8;
                view.setVisibility(i2);
            }
        }
    }

    @Override // p000X.C4K7
    public void Bpl(RecyclerView recyclerView) {
        A04(this);
        FbUserSession fbUserSession = this.A03;
        Context context = this.A01;
        ((C8JB) AbstractC29061Hl.A04(context, fbUserSession, 66075)).A0L(this.A0I);
        ((C175468Ha) AbstractC29061Hl.A04(context, fbUserSession, 66472)).A04(this.A06);
        C1917391q c1917391q = (C1917391q) AbstractC29061Hl.A04(context, fbUserSession, 66495);
        AbstractC200779fq abstractC200779fq = this.A04;
        C24750yX.A0G(abstractC200779fq, 0);
        c1917391q.A01.add(abstractC200779fq);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:168:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0075  */
    @Override // p000X.C4K7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void Bro(C44C c44c, int i) throws Resources.NotFoundException {
        View view;
        Resources resources;
        int i2;
        String strA0k;
        ImageView imageView;
        int i3;
        EnumC44898LAw enumC44898LAw;
        int iOrdinal;
        int i4;
        int i5;
        Object[] objArr;
        String strA03;
        InteractiveEffectMetadata interactiveEffectMetadata;
        C9AT c9at = (C9AT) c44c;
        C24750yX.A0G(c9at, 0);
        C92Q c92q = (C92Q) this.A0J.get(i);
        C8JB c8jbA0i = AbstractC165627oS.A0i(this);
        C24750yX.A0F(c92q);
        C24750yX.A0G(c92q, 0);
        InterfaceC22197AhV interfaceC22197AhV = (InterfaceC22197AhV) C273418w.A0D(c8jbA0i.A0R);
        EffectItem effectItemA01 = c92q.A01();
        boolean zD8g = interfaceC22197AhV.D8g(effectItemA01);
        boolean zA05 = A05(c92q, this);
        boolean zA02 = ((C41753Jmy) C273418w.A0D(this.A0C)).A02();
        c9at.A0B = c92q;
        int i6 = c92q.A00;
        if (i6 == 4) {
            c9at.A0B(false);
            C99S.A00(c9at.A00, c9at.A09, c9at, AbstractC165617oR.A0D(c9at.A0I).A04(AnonymousClass701.A00().migIconName), C01872._name_removed__res_0x7f1801a0);
            view = ((C44C) c9at).A0I;
            resources = view.getResources();
            i2 = 2132031987;
        } else {
            c9at.A0B(zA05);
            ((C4C8) C273418w.A0D(c9at.A0D)).Chn(new RunnableC21586ASk(c92q, c9at));
            if (i6 != 1) {
                if (i6 == 2) {
                    c9at.A08.setVisibility(0);
                } else if (i6 != 3) {
                    if (i6 == 5) {
                        C273418w.A0G(c9at.A0G);
                        boolean zA00 = C175538Hh.A00(c9at.A09);
                        View view2 = c9at.A01;
                        if (zA00) {
                            view2.setBackground(AbstractC50172Iv.A05(c9at.A00.getResources().getDimension(C01882._name_removed__res_0x7f19009a), AbstractC165627oS.A0o(c9at.A0E).BCJ()));
                        } else {
                            view2.setBackgroundResource(C01903.rtc_expression_squircle_loading_background);
                        }
                        ImageView imageView2 = c9at.A07;
                        imageView2.setImageDrawable(null);
                        AbstractC1286864n.A05(imageView2, c9at.A0C, C5LL.A02, c9at.A0A);
                        c9at.A08.setVisibility(0);
                        c9at.A02.setVisibility(8);
                        c9at.A06.setVisibility(8);
                    }
                } else if (effectItemA01 != null) {
                    Uri uri = ((BaseItem) effectItemA01).A02;
                    if (uri != null) {
                        AbstractC1286864n.A01(uri, c9at.A07, c9at.A0C, c9at.A0A);
                        c9at.A02.setVisibility(AbstractC165627oS.A01(zD8g ? 1 : 0));
                        c9at.A06.setVisibility(8);
                    }
                    if (effectItemA01.A10 && zA02) {
                        imageView = c9at.A05;
                        i3 = 0;
                    } else {
                        imageView = c9at.A05;
                        i3 = 8;
                    }
                    imageView.setVisibility(i3);
                    View view3 = ((C44C) c9at).A0I;
                    Resources resourcesA08 = AbstractC165607oQ.A08(view3);
                    CharSequence charSequenceA0k = AbstractC93744aC.A0k(resourcesA08, 2132032105);
                    if (((BaseItem) effectItemA01).A02 != null && (enumC44898LAw = effectItemA01.A0G) != null && (iOrdinal = enumC44898LAw.ordinal()) != -1) {
                        if (iOrdinal != 0) {
                            throw C18N.A16();
                        }
                        if (!effectItemA01.A05() || (interactiveEffectMetadata = effectItemA01.A0F) == null) {
                            if (effectItemA01.A07()) {
                                i4 = 2132032121;
                            } else {
                                String strA032 = effectItemA01.A03();
                                if (strA032 == null || strA032.length() <= 0) {
                                    i4 = 2132032113;
                                } else {
                                    i5 = 2132032114;
                                    objArr = new Object[1];
                                    strA03 = effectItemA01.A03();
                                    objArr[0] = strA03;
                                    charSequenceA0k = resourcesA08.getString(i5, objArr);
                                }
                            }
                            charSequenceA0k = resourcesA08.getString(i4);
                        } else {
                            strA03 = interactiveEffectMetadata.A00;
                            if (strA03 != null) {
                                i5 = 2132032178;
                                objArr = new Object[1];
                                objArr[0] = strA03;
                                charSequenceA0k = resourcesA08.getString(i5, objArr);
                            } else {
                                charSequenceA0k = null;
                            }
                        }
                    }
                    view3.setContentDescription(charSequenceA0k);
                    if (effectItemA01.A01() == C18N.A0B(C177198Rk.A01(c9at.A0J.A00), 36605727091007214L)) {
                        C99S.A00(c9at.A00, c9at.A09, c9at, AbstractC165617oR.A0D(c9at.A0I).A04(EnumC34131dQ.A3u), C01872._name_removed__res_0x7f180003);
                    }
                } else if (c92q instanceof C193779Co) {
                    AD4 ad4 = (AD4) ((C193779Co) c92q).A00;
                    Uri uri2 = (Uri) ad4.A04.getValue();
                    if (uri2 != null) {
                        AbstractC1286864n.A01(uri2, c9at.A07, c9at.A0C, c9at.A0A);
                        c9at.A02.setVisibility(8);
                        c9at.A06.setVisibility(8);
                    }
                    view = ((C44C) c9at).A0I;
                    strA0k = AbstractC93744aC.A0k(AbstractC165607oQ.A08(view), ad4.A03.A02);
                    view.setContentDescription(strA0k);
                }
                C2KC.A01(((C44C) c9at).A0I, C0RG.A01);
                if (effectItemA01 != null) {
                    Set set = this.A0M;
                    if (set.contains(AbstractC165617oR.A0k(effectItemA01))) {
                        return;
                    }
                    ((C4C8) C273418w.A0D(this.A08)).Chn(new RunnableC21642AUo(effectItemA01, this, i, zD8g));
                    set.add(AbstractC165617oR.A0k(effectItemA01));
                    return;
                }
                return;
            }
            if ((effectItemA01 != null ? ((BaseItem) effectItemA01).A04 : null) == C8I3.FILTERS) {
                C273418w.A0G(c9at.A0H);
                EnumC34131dQ enumC34131dQ = C18N.A1X(C1CO.A0B(c9at.A09, 0), 36313690790239801L) ? EnumC34131dQ.A1O : EnumC34131dQ.A6A;
                C99S.A00(c9at.A00, c9at.A09, c9at, AbstractC165617oR.A0D(c9at.A0I).A04(enumC34131dQ), C01872._name_removed__res_0x7f180003);
                view = ((C44C) c9at).A0I;
                resources = view.getResources();
                i2 = 2132032220;
            }
            C2KC.A01(((C44C) c9at).A0I, C0RG.A01);
            if (effectItemA01 != null) {
            }
        }
        strA0k = resources.getString(i2);
        view.setContentDescription(strA0k);
        C2KC.A01(((C44C) c9at).A0I, C0RG.A01);
        if (effectItemA01 != null) {
        }
    }

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ C44C Byn(ViewGroup viewGroup, int i) throws Resources.NotFoundException {
        View viewFindViewById;
        C24750yX.A0G(viewGroup, 0);
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(C01932._name_removed__res_0x7f1e06df, viewGroup, false);
        C273418w.A0G(this.A0D);
        FbUserSession fbUserSession = this.A03;
        List list = C44C.A0J;
        C18P.A1I(fbUserSession, viewInflate);
        C9AT c9at = new C9AT(viewInflate);
        c9at.A09 = fbUserSession;
        c9at.A04 = viewInflate;
        c9at.A0L = this;
        Context contextA0B = AbstractC93734aB.A0B(viewInflate);
        c9at.A00 = contextA0B;
        c9at.A0A = CallerContext.A06(C9AT.class);
        c9at.A0C = C53F.A0P;
        c9at.A0I = AbstractC165607oQ.A0M();
        c9at.A0H = C273318u.A01(contextA0B, 66727);
        c9at.A0J = C273318u.A01(contextA0B, 67102);
        c9at.A0G = C273318u.A00(66851);
        c9at.A0E = C273318u.A01(contextA0B, 66204);
        c9at.A0F = C273318u.A00(67105);
        c9at.A0D = C273318u.A01(contextA0B, 16425);
        c9at.A0K = C273318u.A01(contextA0B, 16396);
        View viewFindViewById2 = viewInflate.findViewById(R.id._name_removed__res_0x7f0b075d);
        C273418w.A0G(c9at.A0G);
        if (C175538Hh.A00(c9at.A09)) {
            viewFindViewById2.setBackground(AbstractC50172Iv.A05(c9at.A00.getResources().getDimension(C01882._name_removed__res_0x7f19009a), AbstractC165627oS.A0o(c9at.A0E).BCJ()));
        } else {
            viewFindViewById2.setBackgroundResource(C01903.rtc_expression_squircle_background);
        }
        c9at.A01 = viewFindViewById2;
        C273418w.A0G(c9at.A0G);
        if (C175538Hh.A00(c9at.A09)) {
            viewFindViewById = viewInflate.findViewById(R.id._name_removed__res_0x7f0b142a);
            int iBOd = AbstractC165627oS.A0o(c9at.A0E).BOd();
            Context context = viewFindViewById.getContext();
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(2132344911);
            float dimension = context.getResources().getDimension(2132344901);
            int[] iArr = AbstractC50172Iv.A00;
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(0);
            gradientDrawable.setCornerRadius(dimension);
            gradientDrawable.setStroke(dimensionPixelSize, C0DG.A00(iBOd, 1.0f));
            viewFindViewById.setBackground(AbstractC50182Iw.A00(gradientDrawable, AbstractC50172Iv.A05(dimension, -1), 0));
        } else {
            viewFindViewById = viewInflate.findViewById(R.id._name_removed__res_0x7f0b1429);
        }
        c9at.A03 = viewFindViewById;
        c9at.A0M = (FacebookProgressCircleView) viewInflate.findViewById(R.id._name_removed__res_0x7f0b07ec);
        ProgressBar progressBar = (ProgressBar) viewInflate.findViewById(R.id._name_removed__res_0x7f0b07ed);
        c9at.A08 = progressBar;
        progressBar.getIndeterminateDrawable().setColorFilter(contextA0B.getColor(C01872._name_removed__res_0x7f180003), PorterDuff.Mode.SRC_IN);
        c9at.A07 = (ImageView) viewInflate.findViewById(R.id._name_removed__res_0x7f0b076b);
        C53G c53g = new C53G(c9at.A0C);
        Resources resources = viewInflate.getResources();
        C273418w.A0G(c9at.A0G);
        boolean zA00 = C175538Hh.A00(c9at.A09);
        int i2 = C01882._name_removed__res_0x7f190047;
        if (zA00) {
            i2 = C01882._name_removed__res_0x7f19009a;
        }
        AbstractC165607oQ.A1J(c53g, resources.getDimension(i2));
        c53g.A01(InterfaceC84623wX.A05);
        c9at.A0C = new C53F(c53g);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id._name_removed__res_0x7f0b0764);
        imageView.setImageDrawable(new C99S(c9at.A00, c9at.A09, AbstractC165617oR.A0D(c9at.A0I).A04(EnumC34131dQ.A6A), C01872._name_removed__res_0x7f180003, C01872._name_removed__res_0x7f180225, 52, 10));
        c9at.A05 = imageView;
        c9at.A06 = (ImageView) viewInflate.findViewById(R.id._name_removed__res_0x7f0b075e);
        c9at.A02 = viewInflate.findViewById(R.id._name_removed__res_0x7f0b075f);
        viewInflate.setOnClickListener(c9at);
        viewInflate.setOnLongClickListener(c9at);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c9at;
    }

    @Override // p000X.C4K7
    public void C0G(RecyclerView recyclerView) {
        FbUserSession fbUserSession = this.A03;
        Context context = this.A01;
        ((C8JB) AbstractC29061Hl.A04(context, fbUserSession, 66075)).A0M(this.A0I);
        ((C175468Ha) AbstractC29061Hl.A04(context, fbUserSession, 66472)).A05(this.A06);
        C1917391q c1917391q = (C1917391q) AbstractC29061Hl.A04(context, fbUserSession, 66495);
        AbstractC200779fq abstractC200779fq = this.A04;
        C24750yX.A0G(abstractC200779fq, 0);
        c1917391q.A01.remove(abstractC200779fq);
    }

    @Override // p000X.InterfaceC22093Afb
    public void C1X(EffectItem effectItem) {
        A0C(AbstractC165627oS.A0i(this).A0A(effectItem), C9YI.A04);
    }

    @Override // p000X.InterfaceC21963AdM
    public void C1Y(InterfaceC22267Ain interfaceC22267Ain) {
        Integer numA0G;
        if (AbstractC165627oS.A0i(this).A0E() != C8I3.AVATAR_BACKGROUND || (numA0G = AbstractC165627oS.A0i(this).A0G(interfaceC22267Ain)) == null) {
            return;
        }
        A0C(numA0G.intValue(), C9YI.A04);
    }

    @Override // p000X.InterfaceC22093Afb
    public void C1c(EffectItem effectItem) {
        A0C(AbstractC165627oS.A0i(this).A0A(effectItem), C9YI.A04);
    }

    @Override // p000X.C4K7
    public int getItemCount() {
        return this.A0J.size();
    }

    @Override // p000X.C4K7
    public long getItemId(int i) {
        return AbstractC165607oQ.A06(this.A0J.get(i));
    }
}
