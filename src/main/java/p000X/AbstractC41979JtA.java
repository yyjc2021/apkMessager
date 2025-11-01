package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fresco.vito.view.ImageViewWithAspectRatio;
import com.facebook.litho.LithoView;
import com.facebook.messaging.media.loader.LocalMediaLoaderParams;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.composer.CanvasOverlayWritingPrompt;
import com.facebook.messaging.montage.composer.MontageComposerFragment;
import com.facebook.messaging.montage.composer.art.circularpicker.CircularArtPickerView;
import com.facebook.messaging.montage.composer.capturebutton.CaptureButton;
import com.facebook.messaging.montage.composer.model.MontageComposerFragmentParams;
import com.facebook.messaging.montage.composer.p054ui.EditorToolsIcon;
import com.facebook.messaging.montage.model.art.BaseItem;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebook.messaging.montage.util.colors.MontageBackgroundColor;
import com.facebook.messaging.photos.editing.DoodleControlsLayout;
import com.facebook.messaging.rtc.incall.shared.widgets.OutlinedFbTextView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$drawable.C01914;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbFrameLayout;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.widget.FbImageView;
import com.facebook.widget.text.BetterTextView;
import com.google.android.material.tabs.TabLayout;
import com.google.common.base.Enums;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.ExecutionException;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.JtA */
/* loaded from: classes8.dex */
public abstract class AbstractC41979JtA {
    public View A00;
    public IZA A01;
    public J81 A02;
    public boolean A03;
    public final ViewGroup A04;
    public final J8Q A05;
    public final C6HZ A06;
    public final JEJ A07;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbstractC41979JtA(ViewGroup viewGroup, J8Q j8q, C6HZ c6hz) {
        this(viewGroup, j8q, c6hz, null);
        C18P.A1I(viewGroup, j8q);
    }

    public static Boolean A03(FbUserSession fbUserSession, J8Q j8q, AbstractC41979JtA abstractC41979JtA, C81463qK c81463qK) {
        return Boolean.valueOf(c81463qK.A08(fbUserSession, abstractC41979JtA.A05.A01.A0B.A05, j8q.A01.A0A));
    }

    private final boolean A0Q() {
        return this.A05.A00.A1L.A0E.A01.A00.equals(C0RG.A0C);
    }

    public View A04() {
        return this instanceof IZK ? ((IZK) this).A01 : this instanceof IZN ? ((IZN) this).A0B : this instanceof IZ5 ? ((IZ5) this).A00 : this.A00;
    }

    /* JADX WARN: Finally extract failed */
    public View A05(ViewGroup viewGroup) throws Resources.NotFoundException {
        View viewA0C;
        MontageBackgroundColor montageBackgroundColorA00;
        View view;
        int i;
        View view2;
        LinkedHashSet linkedHashSetA1B;
        String strA01;
        if (this instanceof IYx) {
            C24750yX.A0G(viewGroup, 0);
            View viewInflate = ECH.A06(viewGroup).inflate(C01932._name_removed__res_0x7f1e0497, viewGroup, false);
            View viewFindViewById = viewInflate.findViewById(R.id._name_removed__res_0x7f0b03e3);
            AbstractC165617oR.A11(viewFindViewById, C41051qp.A00(C0RG.A00).AGq(EnumC41031qn.A0H).A01);
            viewFindViewById.setOnClickListener(K01.A00);
            return viewInflate;
        }
        if (this instanceof IZM) {
            IZM izm = (IZM) this;
            if (!C18N.A1V(C1DO.A0A, AbstractC36438HSt.A0l(izm.A07), 36323023756873477L)) {
                View viewA0C2 = ECF.A0C((LayoutInflater) izm.A03.get(), viewGroup, C01932._name_removed__res_0x7f1e049d);
                izm.A0C = (FbImageView) viewA0C2.findViewById(R.id._name_removed__res_0x7f0b1868);
                izm.A0B = AbstractC36435HSq.A0z(viewA0C2, R.id._name_removed__res_0x7f0b1869);
                izm.A02.CxJ(true);
                IZM.A01(izm);
                return viewA0C2;
            }
            LithoView lithoViewA0k = AbstractC36437HSs.A0k(viewGroup);
            izm.A08 = lithoViewA0k;
            lithoViewA0k.A10(IZM.A00(izm, Boolean.valueOf(izm.A0A.A0W.A01)));
            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
            marginLayoutParams.setMargins(AbstractC81593qX.A01(), AbstractC81593qX.A01(), 0, 0);
            izm.A08.setLayoutParams(marginLayoutParams);
            return izm.A08;
        }
        if (this instanceof IZC) {
            IZC izc = (IZC) this;
            Context context = viewGroup.getContext();
            new C41681s6(context);
            boolean z = izc.A05.A0L.A01;
            LithoView lithoView = new LithoView(context);
            izc.A04 = lithoView;
            lithoView.A10(IZC.A00(izc, Boolean.valueOf(z)));
            ViewGroup.MarginLayoutParams marginLayoutParams2 = new ViewGroup.MarginLayoutParams(-2, -2);
            marginLayoutParams2.setMargins(0, AbstractC81593qX.A01(), 0, 0);
            izc.A04.setLayoutParams(marginLayoutParams2);
            return izc.A04;
        }
        if (this instanceof IZQ) {
            IZQ izq = (IZQ) this;
            boolean zA01 = IZQ.A01(izq);
            int i2 = C01932._name_removed__res_0x7f1e049a;
            if (zA01) {
                i2 = C01932._name_removed__res_0x7f1e049b;
            }
            View viewA0C3 = ECF.A0C(ECH.A06(viewGroup), viewGroup, i2);
            if (IZQ.A01(izq)) {
                izq.A0A = (LithoView) AbstractC07540Bh.A02(viewA0C3, R.id._name_removed__res_0x7f0b143a);
                izq.A04 = AbstractC36435HSq.A0l(viewA0C3, R.id._name_removed__res_0x7f0b143b);
            } else {
                izq.A02 = (ImageView) AbstractC07540Bh.A02(viewA0C3, R.id._name_removed__res_0x7f0b1436);
                izq.A01 = AbstractC07540Bh.A02(viewA0C3, R.id._name_removed__res_0x7f0b0cc8);
                if (((AbstractC41979JtA) izq).A05.A01.A0A != C6HV.A0B) {
                    izq.A03 = AbstractC36435HSq.A0l(viewA0C3, R.id._name_removed__res_0x7f0b1437);
                    return viewA0C3;
                }
            }
            return viewA0C3;
        }
        if (this instanceof IZS) {
            IZS izs = (IZS) this;
            ViewGroup viewGroup2 = (ViewGroup) ECF.A0C(ECH.A06(viewGroup), viewGroup, C01932._name_removed__res_0x7f1e0492);
            izs.A00 = viewGroup2;
            izs.A01 = (ImageView) AbstractC07540Bh.A02(viewGroup2, R.id._name_removed__res_0x7f0b1196);
            izs.A03 = (ImageViewWithAspectRatio) AbstractC07540Bh.A02(izs.A00, R.id._name_removed__res_0x7f0b0d8d);
            return izs.A00;
        }
        try {
            if (this instanceof IZT) {
                IZT izt = (IZT) this;
                ViewGroup viewGroup3 = ((AbstractC41979JtA) izt).A04;
                ViewGroup viewGroup4 = (ViewGroup) ECF.A0C(ECH.A06(viewGroup3), viewGroup3, C01932._name_removed__res_0x7f1e048c);
                JXU jxu = izt.A02;
                Context context2 = viewGroup4.getContext();
                C6HZ c6hz = izt.A06;
                C40902JXf c40902JXf = izt.A03;
                C146646su c146646su = (C146646su) C272118f.A01(68199);
                jxu.A0D.get();
                FbUserSession fbUserSession = jxu.A01;
                boolean zA1X = C18N.A1X(C146646su.A00(c146646su), 36324170511308134L);
                J8Q j8q = jxu.A0c;
                C18P.A1I(fbUserSession, c40902JXf);
                C24750yX.A0G(j8q, 5);
                C4e c4e = new C4e(viewGroup4, j8q, c6hz, null);
                c4e.A01 = fbUserSession;
                c4e.A05 = c40902JXf;
                c4e.A06 = zA1X;
                C24750yX.A0C(context2);
                c4e.A00 = context2;
                c4e.A04 = C273318u.A01(context2, 83179);
                C273418w c273418wA01 = C273318u.A01(context2, 66203);
                c4e.A03 = c273418wA01;
                c4e.A02 = new C64X(AbstractC165627oS.A0o(c273418wA01).AYk());
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                izt.A0T(c4e);
                JXU jxu2 = izt.A02;
                C40902JXf c40902JXf2 = izt.A03;
                C4MP c4mpA0W = AbstractC36436HSr.A0W(jxu2.A0S);
                Context context3 = jxu2.A00;
                J8Q j8q2 = jxu2.A0c;
                KDA kda = jxu2.A0f;
                JEJ jejA00 = JXU.A00(jxu2);
                FbUserSession fbUserSession2 = jxu2.A01;
                AbstractC272018e.A0F(c4mpA0W);
                IZQ izq2 = new IZQ(viewGroup4, j8q2, c6hz, jejA00);
                izq2.A08 = C271918d.A00(83179);
                izq2.A00 = context3;
                izq2.A09 = AbstractC22352AkD.A0J(context3, 100585);
                izq2.A07 = AbstractC22352AkD.A0J(context3, 66205);
                Preconditions.checkNotNull(c40902JXf2);
                izq2.A0B = c40902JXf2;
                izq2.A0C = kda;
                izq2.A05 = fbUserSession2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC272018e.A0D();
                izt.A0T(izq2);
                JXU jxu3 = izt.A02;
                C40902JXf c40902JXf3 = izt.A03;
                String str = izt.A04;
                C4MP c4mpA0W2 = AbstractC36436HSr.A0W(jxu3.A0Q);
                FbUserSession fbUserSession3 = jxu3.A01;
                J8Q j8q3 = jxu3.A0c;
                KDA kda2 = jxu3.A0f;
                AbstractC272018e.A0F(c4mpA0W2);
                IZ9 iz9 = new IZ9(viewGroup4, j8q3, c6hz);
                Context context4 = ((AbstractC41979JtA) iz9).A04.getContext();
                iz9.A00 = context4;
                iz9.A07 = C271918d.A00(83179);
                C271918d c271918dA0J = AbstractC22352AkD.A0J(context4, 66203);
                iz9.A04 = c271918dA0J;
                iz9.A05 = AbstractC36436HSr.A0a();
                iz9.A06 = C271918d.A00(114873);
                iz9.A03 = new C64X(((MigColorScheme) c271918dA0J.get()).BOc());
                iz9.A02 = fbUserSession3;
                Preconditions.checkNotNull(c40902JXf3);
                iz9.A08 = c40902JXf3;
                iz9.A0A = str;
                iz9.A09 = kda2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC272018e.A0D();
                izt.A0T(iz9);
                JXU jxu4 = izt.A02;
                C40902JXf c40902JXf4 = izt.A03;
                C4MP c4mpA0W3 = AbstractC36436HSr.A0W(jxu4.A02);
                FbUserSession fbUserSession4 = jxu4.A01;
                J8Q j8q4 = jxu4.A0c;
                String string = context2.getResources().getString(2132027239);
                String string2 = context2.getResources().getString(2132027132);
                AbstractC272018e.A0F(c4mpA0W3);
                IZ8 iz8 = new IZ8(viewGroup4, j8q4, c6hz);
                Context context5 = ((AbstractC41979JtA) iz8).A04.getContext();
                iz8.A00 = context5;
                iz8.A04 = C271918d.A00(83179);
                C271918d c271918dA0J2 = AbstractC22352AkD.A0J(context5, 66203);
                iz8.A03 = c271918dA0J2;
                iz8.A08 = "";
                iz8.A07 = "";
                iz8.A02 = new C64X(((MigColorScheme) c271918dA0J2.get()).AYk());
                iz8.A01 = fbUserSession4;
                Preconditions.checkNotNull(c40902JXf4);
                iz8.A06 = c40902JXf4;
                iz8.A08 = string;
                iz8.A07 = string2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC272018e.A0D();
                izt.A0T(iz8);
                return viewGroup4;
            }
            if (this instanceof IZG) {
                IZG izg = (IZG) this;
                Context context6 = viewGroup.getContext();
                View viewA0C4 = ECF.A0C(LayoutInflater.from(context6), viewGroup, C01932._name_removed__res_0x7f1e03b0);
                izg.A00 = context6.getDrawable(C01892.messenger_camera_icons_cross_android_48);
                izg.A01 = context6.getDrawable(C01892.messenger_camera_icons_arrow_left_android_48);
                AbstractC36436HSr.A0Q(viewA0C4, R.id._name_removed__res_0x7f0b047c).setImageDrawable(izg.A00);
                return viewA0C4;
            }
            if (this instanceof IZI) {
                IZI izi = (IZI) this;
                View viewInflate2 = ((LayoutInflater) izi.A03.get()).inflate(C01932._name_removed__res_0x7f1e0498, viewGroup, false);
                TextView textViewA0l = AbstractC36435HSq.A0l(viewInflate2, R.id._name_removed__res_0x7f0b12bf);
                FbUserSession fbUserSession5 = izi.A02;
                ThreadKey threadKey = ((AbstractC41979JtA) izi).A05.A01.A0B.A05;
                C5TN c5tnA04 = ((C5TM) C1C7.A04(fbUserSession5, 65584)).A04(((C36611i3) C1C7.A04(fbUserSession5, 16671)).A05(threadKey));
                C5Q4 c5q4 = (C5Q4) C1C7.A04(fbUserSession5, 68027);
                if (c5tnA04 != null) {
                    strA01 = ((C125465vQ) izi.A05.get()).A01(c5tnA04, -1);
                } else if (threadKey == null || !threadKey.A15()) {
                    strA01 = null;
                } else {
                    long j = threadKey.A01;
                    C37781kC c37781kCA01 = C5Q4.A01(c5q4);
                    InterfaceExecutorC879147r interfaceExecutorC879147rARm = c37781kCA01.mMailboxApiHandleMetaProvider.ARm(0);
                    C1070751e c1070751e = new C1070751e(interfaceExecutorC879147rARm);
                    int iA00 = AbstractC1070851f.A00("runTamClientThreadName", C18M.A00(11));
                    c1070751e.A00 = iA00;
                    boolean zCtE = interfaceExecutorC879147rARm.CtE(new C59119TiW(c1070751e, c37781kCA01, iA00, 7, j));
                    if (!zCtE) {
                        c1070751e.cancel(false);
                    }
                    AbstractC1070851f.A07(Boolean.valueOf(zCtE), iA00);
                    try {
                        strA01 = (String) ((MailboxNullable) c1070751e.get()).value;
                    } catch (InterruptedException | ExecutionException e) {
                        C18960nH.A0H(ECE.A00(24), "Error running TamClientThreadName", e);
                        strA01 = null;
                    }
                }
                textViewA0l.setText(strA01);
                return viewInflate2;
            }
            if (this instanceof IZD) {
                IZD izd = (IZD) this;
                viewA0C = ECH.A06(viewGroup).inflate(C01932._name_removed__res_0x7f1e03b2, viewGroup, false);
                OutlinedFbTextView outlinedFbTextView = (OutlinedFbTextView) viewA0C.findViewById(R.id._name_removed__res_0x7f0b0f37);
                if (outlinedFbTextView != null) {
                    MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
                    if (mobileConfigUnsafeContext.Ac4(36326094655478703L)) {
                        float fA06 = AbstractC36435HSq.A06(mobileConfigUnsafeContext, 37170519585784623L);
                        int iAxI = (int) mobileConfigUnsafeContext.AxI(36607569632436476L);
                        outlinedFbTextView.D2N(fA06);
                        outlinedFbTextView.D2M(iAxI);
                        outlinedFbTextView.setShadowLayer(AbstractC36435HSq.A06(mobileConfigUnsafeContext, 37170519585915696L), 0.0f, 0.0f, Color.argb((int) ((((int) mobileConfigUnsafeContext.AxI(36607569632567549L)) * 255) / 100.0f), 0, 0, 0));
                    }
                    outlinedFbTextView.setVisibility(C18N.A1V(C1DO.A0A, AbstractC36438HSt.A0l(izd.A02), 36323023754448622L) ? 8 : 0);
                }
                ImageView imageViewA0k = AbstractC36435HSq.A0k(viewA0C, R.id._name_removed__res_0x7f0b1728);
                if (imageViewA0k != null) {
                    C133596Pk c133596Pk = new C133596Pk();
                    C0M4 c0m4 = izd.A01;
                    Drawable drawableA09 = AbstractC36435HSq.A0q(c0m4).A09(EnumC34131dQ.A0o);
                    Drawable drawableA092 = AbstractC36435HSq.A0q(c0m4).A09(EnumC34131dQ.A0p);
                    c133596Pk.A01(drawableA09, -1, new int[]{android.R.attr.state_selected});
                    c133596Pk.A01(drawableA092, -1, new int[0]);
                    imageViewA0k.setImageDrawable(c133596Pk);
                    return viewA0C;
                }
            } else if (this instanceof IZO) {
                IZO izo = (IZO) this;
                viewA0C = ECF.A0C(ECH.A06(viewGroup), viewGroup, C01932._name_removed__res_0x7f1e0486);
                TextView textViewA0D = ECF.A0D(viewA0C, R.id._name_removed__res_0x7f0b00b0);
                if (textViewA0D != null) {
                    textViewA0D.setText(2132027605);
                }
                ImageView imageViewA0k2 = AbstractC36435HSq.A0k(viewA0C, R.id._name_removed__res_0x7f0b00af);
                if (imageViewA0k2 != null) {
                    AbstractC36436HSr.A1G(imageViewA0k2, EnumC34131dQ.A7I, AbstractC36435HSq.A0q(izo.A04));
                    return viewA0C;
                }
            } else {
                if (this instanceof C38779IYz) {
                    return ECF.A0C(ECH.A06(viewGroup), viewGroup, C01932._name_removed__res_0x7f1e048e);
                }
                if (this instanceof IZ5) {
                    IZ5 iz5 = (IZ5) this;
                    View viewA0C5 = ECF.A0C(ECH.A06(viewGroup), viewGroup, C01932._name_removed__res_0x7f1e048b);
                    iz5.A00 = viewA0C5;
                    ImmutableList immutableList = iz5.A07;
                    EnumC131556Ha enumC131556Ha = iz5.A06;
                    if (enumC131556Ha == null) {
                        enumC131556Ha = iz5.A05;
                    }
                    C113595Um c113595Um = iz5.A02;
                    JW9 jw9 = new JW9(viewGroup, iz5);
                    JXD jxd = new JXD();
                    jxd.A01 = viewA0C5;
                    jxd.A03 = jw9;
                    jxd.A02 = c113595Um;
                    jxd.A04 = enumC131556Ha;
                    ImmutableList.Builder builder = ImmutableList.builder();
                    if (immutableList instanceof Collection) {
                        linkedHashSetA1B = new LinkedHashSet(immutableList);
                    } else {
                        linkedHashSetA1B = AbstractC165607oQ.A1B();
                        AbstractC53412Zr.A0C(immutableList, linkedHashSetA1B);
                    }
                    String[] strArr = JXD.A08;
                    int i3 = 0;
                    do {
                        Object objOrNull = Enums.getIfPresent(EnumC131556Ha.class, strArr[i3]).orNull();
                        if (objOrNull != null && linkedHashSetA1B.contains(objOrNull)) {
                            builder.add(objOrNull);
                            linkedHashSetA1B.remove(objOrNull);
                        }
                        i3++;
                    } while (i3 < 6);
                    Iterator it = linkedHashSetA1B.iterator();
                    while (it.hasNext()) {
                        builder.add(it.next());
                    }
                    jxd.A06 = builder.build();
                    iz5.A03 = jxd;
                    iz5.A06 = null;
                    return iz5.A00;
                }
                if (this instanceof IZN) {
                    IZN izn = (IZN) this;
                    IZN.A00(viewGroup, izn.A01, izn);
                    CaptureButton captureButton = izn.A0B;
                    Preconditions.checkNotNull(captureButton);
                    return captureButton;
                }
                if (this instanceof IZ6) {
                    IZ6 iz6 = (IZ6) this;
                    View viewA0C6 = ECF.A0C(ECH.A06(viewGroup), viewGroup, C01932._name_removed__res_0x7f1e049e);
                    iz6.A00 = viewA0C6;
                    View viewFindViewById2 = viewA0C6.findViewById(R.id._name_removed__res_0x7f0b18c3);
                    AnonymousClass066.A00(viewFindViewById2);
                    AbstractC36436HSr.A1G((ImageView) viewFindViewById2, EnumC34131dQ.A0N, AbstractC36435HSq.A0q(iz6.A02));
                    iz6.A0S();
                    return iz6.A00;
                }
                if (this instanceof IZR) {
                    IZR izr = (IZR) this;
                    FbUserSession fbUserSession6 = izr.A03;
                    izr.A07.get();
                    if (C18N.A1X(AbstractC93734aB.A0o(fbUserSession6, 0), 72341328170720046L)) {
                        LithoView lithoView2 = new LithoView(izr.A01);
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2, 8388693);
                        Resources resources = viewGroup.getResources();
                        int dimensionPixelOffset = resources.getDimensionPixelOffset(C01882._name_removed__res_0x7f19001b);
                        layoutParams.setMargins(0, 0, dimensionPixelOffset, dimensionPixelOffset);
                        C24067BZo c24067BZoA05 = C25457Bwv.A05(lithoView2.A0A);
                        c24067BZoA05.A2T(resources.getText(2132025399));
                        c24067BZoA05.A2R(ECF.A0v(izr.A06));
                        c24067BZoA05.A2Q(new K0A(fbUserSession6, izr, 41));
                        lithoView2.A10(c24067BZoA05.A2N());
                        lithoView2.setLayoutParams(layoutParams);
                        izr.A02 = lithoView2;
                        view2 = lithoView2;
                    } else {
                        View viewInflate3 = ((LayoutInflater) izr.A05.get()).inflate(C01932._name_removed__res_0x7f1e0493, viewGroup, false);
                        izr.A02 = viewInflate3;
                        ImageView imageViewA0k3 = AbstractC36435HSq.A0k(viewInflate3, R.id._name_removed__res_0x7f0b00b3);
                        TextView textViewA0D2 = ECF.A0D(izr.A02, R.id._name_removed__res_0x7f0b00b1);
                        if (imageViewA0k3 != null && textViewA0D2 != null) {
                            if (IZR.A01(fbUserSession6, izr)) {
                                imageViewA0k3.setVisibility(8);
                                textViewA0D2.setTextColor(ECF.A0v(izr.A06).Abh());
                                textViewA0D2.setText(2132027223);
                                textViewA0D2.setTypeface(C2I4.A03.A00(textViewA0D2.getContext()));
                                textViewA0D2.setTextSize(0, textViewA0D2.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190031));
                                view = izr.A02;
                                if (view != null) {
                                    i = C01903.msgr_stories_add_to_story_editor_refresh_button_background;
                                    view.setBackgroundResource(i);
                                }
                            } else {
                                imageViewA0k3.setVisibility(0);
                                textViewA0D2.setTextColor(ECF.A0v(izr.A06).BOd());
                                textViewA0D2.setText(2132027224);
                                Drawable drawableA0A = AbstractC36435HSq.A0q(izr.A08).A0A(EnumC34131dQ.A6g, ECF.A0v(izr.A06).AYk());
                                if (AbstractC49292Ff.A00(izr.A01)) {
                                    drawableA0A = HV4.A00(drawableA0A);
                                }
                                imageViewA0k3.setImageDrawable(drawableA0A);
                                view = izr.A02;
                                if (view != null) {
                                    i = C01903.msgr_montage_only_send_button_background;
                                    view.setBackgroundResource(i);
                                }
                            }
                        }
                        view2 = izr.A02;
                    }
                    izr.A02 = view2;
                    Preconditions.checkNotNull(view2);
                    return view2;
                }
                if (this instanceof C38778IYy) {
                    boolean zA1X2 = C18N.A1X(C1CO.A03(), 72340842836137925L);
                    LayoutInflater layoutInflaterA06 = ECH.A06(viewGroup);
                    int i4 = C01932._name_removed__res_0x7f1e0488;
                    if (zA1X2) {
                        i4 = C01932._name_removed__res_0x7f1e0489;
                    }
                    return ECF.A0C(layoutInflaterA06, viewGroup, i4);
                }
                if (this instanceof IZ2) {
                    IZ2 iz2 = (IZ2) this;
                    C24750yX.A0G(viewGroup, 0);
                    Context context7 = viewGroup.getContext();
                    if (context7 == null) {
                        throw AnonymousClass001.A0P("No view passed");
                    }
                    FbUserSession fbUserSession7 = iz2.A00;
                    MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(iz2.A01);
                    C57162hE c57162hE = (C57162hE) C273418w.A0D(iz2.A02);
                    C6HV c6hv = iz2.A03.A01.A0A;
                    AbstractC22363AkO.A1U(fbUserSession7, migColorSchemeA0o, c57162hE, c6hv);
                    C24396Bf7 c24396Bf7 = new C24396Bf7();
                    c24396Bf7.A00 = fbUserSession7;
                    c24396Bf7.A03 = migColorSchemeA0o;
                    c24396Bf7.A01 = c57162hE;
                    c24396Bf7.A02 = c6hv;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    LithoView lithoViewA01 = LithoView.A01(context7, c24396Bf7);
                    AbstractC22355AkG.A15(lithoViewA01, -2);
                    FbFrameLayout fbFrameLayout = new FbFrameLayout(context7);
                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
                    layoutParams2.gravity = 49;
                    fbFrameLayout.setLayoutParams(layoutParams2);
                    fbFrameLayout.addView(lithoViewA01);
                    return fbFrameLayout;
                }
                if (this instanceof IZ4) {
                    IZ4 iz4 = (IZ4) this;
                    C24750yX.A0G(viewGroup, 0);
                    LithoView lithoViewA0k2 = AbstractC36437HSs.A0k(viewGroup);
                    FbUserSession fbUserSession8 = iz4.A00;
                    MigColorScheme migColorSchemeA0o2 = AbstractC165627oS.A0o(iz4.A02);
                    Function0 function0 = iz4.A04;
                    C18Q.A0W(fbUserSession8, migColorSchemeA0o2, function0);
                    C24245Bcg c24245Bcg = new C24245Bcg();
                    c24245Bcg.A00 = fbUserSession8;
                    c24245Bcg.A01 = migColorSchemeA0o2;
                    c24245Bcg.A02 = function0;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    lithoViewA0k2.A10(c24245Bcg);
                    FrameLayout.LayoutParams layoutParamsA0a = AbstractC36437HSs.A0a();
                    layoutParamsA0a.gravity = 53;
                    Resources resourcesA0S = AbstractC36437HSs.A0S(lithoViewA0k2);
                    C24750yX.A0C(resourcesA0S);
                    int iA04 = AbstractC81593qX.A04(resourcesA0S, 12.0f);
                    layoutParamsA0a.setMargins(0, iA04, iA04, 0);
                    lithoViewA0k2.setLayoutParams(layoutParamsA0a);
                    return lithoViewA0k2;
                }
                if (this instanceof CanvasOverlayWritingPrompt) {
                    FbTextView fbTextView = (FbTextView) ECF.A0C(ECH.A06(viewGroup), viewGroup, C01932._name_removed__res_0x7f1e0496);
                    ((CanvasOverlayWritingPrompt) this).A03 = fbTextView;
                    return fbTextView;
                }
                if (this instanceof IZE) {
                    View viewA0C7 = ECF.A0C(ECH.A06(viewGroup), viewGroup, C01932._name_removed__res_0x7f1e049c);
                    AbstractC36435HSq.A1S(viewA0C7);
                    return viewA0C7;
                }
                if (this instanceof IZ9) {
                    IZ9 iz92 = (IZ9) this;
                    View viewA0C8 = ECF.A0C(ECH.A06(viewGroup), viewGroup, C01932._name_removed__res_0x7f1e0499);
                    ImageView imageView = (ImageView) AbstractC07540Bh.A02(viewA0C8, R.id._name_removed__res_0x7f0b1356);
                    iz92.A01 = imageView;
                    K09.A01(imageView, iz92, 103);
                    return viewA0C8;
                }
                if (this instanceof IZB) {
                    IZB izb = (IZB) this;
                    viewA0C = ECF.A0C(ECH.A06(viewGroup), viewGroup, C01932._name_removed__res_0x7f1e04ef);
                    FbUserSession fbUserSession9 = izb.A01;
                    View viewFindViewById3 = viewA0C.findViewById(R.id._name_removed__res_0x7f0b1266);
                    Object objA07 = AbstractC272018e.A07(izb.A00, 99091);
                    if (viewFindViewById3 != null) {
                        K08.A00(viewFindViewById3, fbUserSession9, objA07, izb, 10);
                        if (IZB.A05.contains(izb.A04)) {
                            viewFindViewById3.setVisibility(8);
                        }
                    }
                    View viewFindViewById4 = viewA0C.findViewById(R.id._name_removed__res_0x7f0b0484);
                    if (viewFindViewById4 != null) {
                        K09.A01(viewFindViewById4, izb, 102);
                        return viewA0C;
                    }
                } else {
                    if (this instanceof IZJ) {
                        IZJ izj = (IZJ) this;
                        izj.A01 = ECH.A06(viewGroup).inflate(C01932._name_removed__res_0x7f1e0495, viewGroup, false);
                        if (((AbstractC41979JtA) izj).A06 == C6HZ.A03) {
                            IZJ.A00(izj);
                        } else {
                            C41685Jlm c41685Jlm = (C41685Jlm) izj.A03.get();
                            List list = c41685Jlm.A02;
                            if (list == null || list.isEmpty()) {
                                int iAtr = C273418w.A0B(c41685Jlm.A03).Atr(C57782iL.A0B, 0);
                                c41685Jlm.A00 = iAtr;
                                MontageBackgroundColor[] montageBackgroundColorArr = C41685Jlm.A04;
                                int i5 = iAtr % 6;
                                c41685Jlm.A00 = i5;
                                montageBackgroundColorA00 = montageBackgroundColorArr[i5];
                            } else {
                                int iAtr2 = C273418w.A0B(c41685Jlm.A03).Atr(C57782iL.A0B, 0);
                                c41685Jlm.A00 = iAtr2;
                                int iA0P = AbstractC36435HSq.A0P(list, iAtr2);
                                c41685Jlm.A00 = iA0P;
                                montageBackgroundColorA00 = C40784JSd.A00(list, iA0P);
                            }
                            c41685Jlm.A01 = montageBackgroundColorA00;
                            IZJ.A01(izj, montageBackgroundColorA00);
                            izj.A04.get();
                            if (!C81463qK.A03(izj.A02, ((AbstractC41979JtA) izj).A05.A01.A0A)) {
                                izj.A05 = new KH4(izj);
                                if (izj.A08 == null) {
                                    HU6 hu6 = new HU6(izj.A01, false);
                                    izj.A08 = hu6;
                                    hu6.A04(izj.A05);
                                }
                            }
                        }
                        return izj.A01;
                    }
                    if (this instanceof IZ1) {
                        IZ1 iz1 = (IZ1) this;
                        Context context8 = viewGroup.getContext();
                        ImageView imageView2 = (ImageView) ECF.A0C(LayoutInflater.from(context8), viewGroup, C01932._name_removed__res_0x7f1e0494);
                        AbstractC36436HSr.A0y(imageView2.getContext(), imageView2, iz1.A01);
                        AbstractC165607oQ.A1E(context8, imageView2, iz1.A00);
                        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) imageView2.getLayoutParams();
                        Preconditions.checkNotNull(layoutParams3);
                        layoutParams3.gravity = iz1.A02;
                        imageView2.setLayoutParams(layoutParams3);
                        return imageView2;
                    }
                    if (this instanceof IZL) {
                        IZL izl = (IZL) this;
                        View viewInflate4 = ((LayoutInflater) izl.A04.get()).inflate(C01932._name_removed__res_0x7f1e00fc, viewGroup, false);
                        izl.A0B = (FbImageView) viewInflate4.findViewById(R.id._name_removed__res_0x7f0b005a);
                        TextView textViewA0D3 = ECF.A0D(viewInflate4, R.id._name_removed__res_0x7f0b005b);
                        if (textViewA0D3 != null) {
                            if (IZL.A01(izl)) {
                                textViewA0D3.setVisibility(8);
                            } else {
                                textViewA0D3.setText(2132027256);
                                textViewA0D3.setVisibility(0);
                            }
                        }
                        izl.A02.CxJ(true);
                        IZL.A00(izl.A01, izl);
                        return viewInflate4;
                    }
                    if (this instanceof IZH) {
                        return ((IZH) this).A04.A01();
                    }
                    if (this instanceof IZF) {
                        View viewA0C9 = ECF.A0C(ECH.A06(viewGroup), viewGroup, R.layout._name_removed__res_0x7f0e000b);
                        ((IZF) this).A01 = (ImageView) AbstractC07540Bh.A02(viewA0C9, R.id._name_removed__res_0x7f0b1493);
                        return viewA0C9;
                    }
                    if (this instanceof IZ7) {
                        IZ7 iz7 = (IZ7) this;
                        View viewInflate5 = ECH.A06(viewGroup).inflate(C01932._name_removed__res_0x7f1e048d, viewGroup, false);
                        iz7.A04 = AbstractC36435HSq.A0z(viewInflate5, R.id._name_removed__res_0x7f0b0ea5);
                        iz7.A05 = false;
                        return viewInflate5;
                    }
                    if (this instanceof IZK) {
                        return null;
                    }
                    if (!(this instanceof IZ0)) {
                        IZ8 iz82 = (IZ8) this;
                        Context context9 = iz82.A00;
                        LithoView lithoView3 = new LithoView(context9);
                        iz82.A05 = lithoView3;
                        K09.A01(lithoView3, iz82, 97);
                        iz82.A05.setContentDescription(iz82.A07);
                        ViewGroup.MarginLayoutParams marginLayoutParams3 = new ViewGroup.MarginLayoutParams(-2, -2);
                        int dimensionPixelSize = context9.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19000e);
                        marginLayoutParams3.setMargins(0, 0, dimensionPixelSize, dimensionPixelSize);
                        iz82.A05.setLayoutParams(marginLayoutParams3);
                        iz82.A02.D3p(64.0f);
                        return iz82.A05;
                    }
                    IZ0 iz0 = (IZ0) this;
                    Context context10 = viewGroup.getContext();
                    viewA0C = ECF.A0C(LayoutInflater.from(context10), viewGroup, C01932._name_removed__res_0x7f1e0487);
                    C4MP c4mpA0t = AbstractC36435HSq.A0t(iz0.A01);
                    C40640JMi c40640JMi = iz0.A03;
                    AbstractC272018e.A0F(c4mpA0t);
                    C40783JSc c40783JSc = new C40783JSc();
                    c40783JSc.A02 = (BetterTextView) AbstractC07540Bh.A02(viewA0C, R.id._name_removed__res_0x7f0b011e);
                    c40783JSc.A03 = (BetterTextView) AbstractC07540Bh.A02(viewA0C, R.id._name_removed__res_0x7f0b011f);
                    c40783JSc.A01 = c40640JMi;
                    c40783JSc.A00 = context10;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC272018e.A0D();
                    BetterTextView betterTextView = c40783JSc.A02;
                    betterTextView.setOnClickListener(new ViewOnClickListenerC42208JzR(c40783JSc));
                    BetterTextView betterTextView2 = c40783JSc.A03;
                    betterTextView2.setOnClickListener(new ViewOnClickListenerC42208JzR(c40783JSc));
                    Integer num = C0RG.A01;
                    C2KC.A01(betterTextView, num);
                    C2KC.A01(betterTextView2, num);
                    C40783JSc.A00(c40783JSc);
                    if (C18N.A1X(C1CO.A08(), 36322473997781909L)) {
                        BetterTextView betterTextView3 = c40783JSc.A02;
                        if (betterTextView3 != null) {
                            betterTextView3.setLayerType(1, null);
                        }
                        BetterTextView betterTextView4 = c40783JSc.A03;
                        if (betterTextView4 != null) {
                            betterTextView4.setLayerType(1, null);
                            return viewA0C;
                        }
                    }
                }
            }
            return viewA0C;
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }

    public final C6HZ A06() {
        return this.A05.A00.A1G.A04();
    }

    public final JZM A07() {
        return KD2.A00(this.A05);
    }

    public final EnumC39741IuA A08() {
        EnumC39741IuA enumC39741IuAA1R = this.A05.A01.A1R();
        return enumC39741IuAA1R == null ? EnumC39741IuA.A03 : enumC39741IuAA1R;
    }

    public void A09() {
        View view = this.A00;
        if (view != null) {
            EnumC39741IuA enumC39741IuAA1R = this.A05.A01.A1R();
            if (enumC39741IuAA1R == null) {
                enumC39741IuAA1R = EnumC39741IuA.A03;
            }
            if (enumC39741IuAA1R != EnumC39741IuA.A02) {
                if (enumC39741IuAA1R == EnumC39741IuA.A03) {
                    view.setVisibility(8);
                    return;
                }
                return;
            }
            J81 c38782IZc = this.A02;
            if (c38782IZc == null) {
                if (this.A07 != null) {
                    c38782IZc = new C38783IZd(view);
                } else {
                    c38782IZc = new C38782IZc();
                    c38782IZc.A00 = view;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                }
                this.A02 = c38782IZc;
            }
            c38782IZc.A00();
        }
    }

    public void A0A() {
        IZJ izj;
        HU6 hu6;
        if (this instanceof IZA) {
            Iterator it = ((IZA) this).A00.iterator();
            while (it.hasNext()) {
                AbstractC36435HSq.A0u(it).A0A();
            }
        } else {
            if (this instanceof IZD) {
                IZD izd = (IZD) this;
                KDA kda = izd.A03;
                InterfaceC44291KuC interfaceC44291KuC = izd.A04;
                C24750yX.A0G(interfaceC44291KuC, 0);
                kda.A0Q.A0W.remove(interfaceC44291KuC);
                return;
            }
            if (!(this instanceof IZJ) || (hu6 = (izj = (IZJ) this).A08) == null) {
                return;
            }
            hu6.A03();
            izj.A08 = null;
        }
    }

    public void A0B() {
        KD2.A01(this);
    }

    public void A0C() {
        View view;
        J81 c38782IZc;
        if (this.A00 == null) {
            ViewGroup viewGroup = this.A04;
            this.A00 = A05(viewGroup);
            if (this instanceof IZT) {
                ((IZA) this).A0S();
            }
            if (!this.A03) {
                View view2 = this.A00;
                C24750yX.A0F(view2);
                K09.A01(view2, this, 106);
                View view3 = this.A00;
                C24750yX.A0F(view3);
                AbstractC36435HSq.A1S(view3);
            }
            IZA iza = this.A01;
            if (iza == null) {
                viewGroup.addView(this.A00);
            } else {
                View viewA04 = iza.A04();
                if (viewA04 == null) {
                    throw AnonymousClass001.A0P("Child overlay inflated before parent");
                }
                if (!(viewA04 instanceof ViewGroup)) {
                    throw AnonymousClass001.A0L("CanvasOverlayGroup must be backed by a ViewGroup");
                }
                List list = iza.A00;
                if (!list.contains(this)) {
                    throw AnonymousClass001.A0L("Parent does not contain child overlay");
                }
                View viewA042 = iza.A04();
                C24750yX.A0K(viewA042, "null cannot be cast to non-null type android.view.ViewGroup");
                ViewGroup viewGroup2 = (ViewGroup) viewA042;
                viewGroup2.addView(A04(), Math.min(list.indexOf(this), viewGroup2.getChildCount()));
            }
        }
        View view4 = this.A00;
        if (view4 != null && this.A02 == null) {
            if (this.A07 != null) {
                c38782IZc = new C38783IZd(view4);
            } else {
                c38782IZc = new C38782IZc();
                c38782IZc.A00 = view4;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
            this.A02 = c38782IZc;
        }
        J8Q j8q = this.A05;
        A0E(j8q.A00.A1G.A04(), KD2.A00(j8q));
        EnumC39741IuA enumC39741IuAA1R = j8q.A01.A1R();
        if (enumC39741IuAA1R == null) {
            enumC39741IuAA1R = EnumC39741IuA.A03;
        }
        if (enumC39741IuAA1R == EnumC39741IuA.A02) {
            J81 j81 = this.A02;
            if (j81 != null) {
                j81.A01();
                return;
            }
            return;
        }
        if (enumC39741IuAA1R != EnumC39741IuA.A03 || (view = this.A00) == null) {
            return;
        }
        view.setVisibility(0);
    }

    public void A0D(FbUserSession fbUserSession, C6HZ c6hz, JZM jzm) {
        C24750yX.A0G(c6hz, 1);
        A0I(c6hz, jzm);
    }

    /* JADX WARN: Removed duplicated region for block: B:306:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:428:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:454:0x03cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0E(C6HZ c6hz, JZM jzm) throws Resources.NotFoundException {
        LithoView lithoView;
        View view;
        View viewFindViewById;
        View view2;
        ViewGroup.MarginLayoutParams marginLayoutParamsA0i;
        int dimensionPixelOffset;
        int i;
        boolean z;
        ImageView imageView;
        Drawable drawableA0A;
        Resources resources;
        int i2;
        Drawable drawableA0A2;
        boolean z2;
        boolean z3;
        int i3;
        if (this instanceof IZQ) {
            IZQ izq = (IZQ) this;
            if (!IZQ.A01(izq)) {
                View viewA04 = izq.A04();
                if (viewA04 == null || izq.A02 == null) {
                    return;
                }
                boolean zA09 = C6HV.A00.A09(((AbstractC41979JtA) izq).A05.A01.A0A);
                int i4 = C01914.msgr_ic_m_composer_next;
                if (zA09) {
                    i4 = C01892.msgr_ic_composer_send;
                }
                Drawable drawable = viewA04.getResources().getDrawable(i4);
                ImageView imageView2 = izq.A02;
                if (AbstractC49292Ff.A00(izq.A00)) {
                    drawable = HV4.A00(drawable);
                }
                imageView2.setImageDrawable(drawable);
                return;
            }
            View viewA042 = izq.A04();
            if (viewA042 == null || izq.A04 == null || izq.A0A == null) {
                return;
            }
            viewA042.setBackgroundResource(C01903.msgr_montage_composer_send_button_background);
            MigColorScheme migColorSchemeA0v = ECF.A0v(izq.A07);
            FbUserSession fbUserSession = izq.A05;
            ThreadSummary threadSummary = ((AbstractC41979JtA) izq).A05.A01.A03;
            C18P.A1I(migColorSchemeA0v, fbUserSession);
            C33D c33d = new C33D();
            c33d.A02 = migColorSchemeA0v;
            c33d.A00 = fbUserSession;
            c33d.A01 = threadSummary;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            izq.A0A.A10(c33d);
            return;
        }
        if (this instanceof IZU) {
            IZU izu = (IZU) this;
            J8Q j8q = ((AbstractC41979JtA) izu).A05;
            MontageComposerFragment montageComposerFragment = j8q.A01;
            ThreadKey threadKey = montageComposerFragment.A0B.A05;
            C6HV c6hv = montageComposerFragment.A0A;
            C0M4 c0m4 = izu.A05;
            C81463qK c81463qKA0v = AbstractC36435HSq.A0v(c0m4);
            FbUserSession fbUserSession2 = izu.A01;
            if (IZI.A00(threadKey, c6hz, jzm, c6hv, A03(fbUserSession2, j8q, izu, c81463qKA0v))) {
                z2 = j8q.A01.A0A != C6HV.A0B;
            }
            if (j8q.A01.A0A == C6HV.A0B) {
                z3 = IZI.A01(((AbstractC41979JtA) izu).A05.A01.A0B.A05, jzm, A03(fbUserSession2, j8q, izu, AbstractC36435HSq.A0v(c0m4)));
            }
            boolean z4 = IZR.A02(c6hz, ((AbstractC41979JtA) izu).A06, jzm, j8q.A01.A0A, izu.A0O()) && C6HW.A03(j8q.A01.A0A);
            View viewA043 = izu.A04();
            if (z2 || z3) {
                i3 = C01882._name_removed__res_0x7f19000f;
            } else {
                if (z4) {
                    if (viewA043 != null) {
                        Context context = viewA043.getContext();
                        if (context == null || context.getResources() == null) {
                            i3 = C01882._name_removed__res_0x7f19000e;
                        } else {
                            int i5 = C18O.A08(context).densityDpi;
                            i3 = C01882._name_removed__res_0x7f1900e7;
                            if (i5 >= 320) {
                            }
                        }
                        ViewGroup.MarginLayoutParams marginLayoutParamsA0i2 = AbstractC36435HSq.A0i(viewA043);
                        marginLayoutParamsA0i2.setMargins(marginLayoutParamsA0i2.leftMargin, marginLayoutParamsA0i2.topMargin, marginLayoutParamsA0i2.rightMargin, viewA043.getResources().getDimensionPixelOffset(i3));
                        marginLayoutParamsA0i2.setMarginStart(marginLayoutParamsA0i2.leftMargin);
                        marginLayoutParamsA0i2.setMarginEnd(marginLayoutParamsA0i2.rightMargin);
                        viewA043.setLayoutParams(marginLayoutParamsA0i2);
                        return;
                    }
                    return;
                }
                i3 = 2132344837;
            }
            if (viewA043 == null) {
                return;
            }
            ViewGroup.MarginLayoutParams marginLayoutParamsA0i22 = AbstractC36435HSq.A0i(viewA043);
            marginLayoutParamsA0i22.setMargins(marginLayoutParamsA0i22.leftMargin, marginLayoutParamsA0i22.topMargin, marginLayoutParamsA0i22.rightMargin, viewA043.getResources().getDimensionPixelOffset(i3));
            marginLayoutParamsA0i22.setMarginStart(marginLayoutParamsA0i22.leftMargin);
            marginLayoutParamsA0i22.setMarginEnd(marginLayoutParamsA0i22.rightMargin);
            viewA043.setLayoutParams(marginLayoutParamsA0i22);
            return;
        }
        if (this instanceof IZP) {
            IZP izp = (IZP) this;
            C42026Ju5 c42026Ju5 = izp.A04;
            if (c42026Ju5 != null) {
                Resources resources2 = c42026Ju5.A02;
                if (AbstractC36435HSq.A0I(resources2) != c42026Ju5.A00) {
                    int iA0I = AbstractC36435HSq.A0I(resources2);
                    c42026Ju5.A00 = iA0I;
                    LinearLayout linearLayout = c42026Ju5.A03;
                    if (iA0I == 2) {
                        linearLayout.setOrientation(0);
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) linearLayout.getLayoutParams();
                        layoutParams.gravity = 8388659;
                        layoutParams.setMargins(resources2.getDimensionPixelOffset(C01882._name_removed__res_0x7f1900a8), resources2.getDimensionPixelOffset(C01882._name_removed__res_0x7f19000e), ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin);
                    } else {
                        linearLayout.setOrientation(1);
                        C42026Ju5.A03(c42026Ju5.A04, c42026Ju5, c42026Ju5.A0d);
                    }
                }
                C42026Ju5 c42026Ju52 = izp.A04;
                EnumC39851Ivw enumC39851Ivw = jzm.A01;
                EnumC39851Ivw enumC39851Ivw2 = c42026Ju52.A0d;
                if (enumC39851Ivw != enumC39851Ivw2) {
                    EditorToolsIcon editorToolsIconA01 = C42026Ju5.A01(c42026Ju52, enumC39851Ivw2);
                    if (editorToolsIconA01 != null) {
                        editorToolsIconA01.A0J(-1);
                        editorToolsIconA01.setSelected(false);
                        editorToolsIconA01.A0F();
                    }
                    InterfaceC44447Kwp interfaceC44447KwpA00 = C42026Ju5.A00(c42026Ju52, c42026Ju52.A0d);
                    if (interfaceC44447KwpA00 != null) {
                        interfaceC44447KwpA00.BSC();
                    }
                    EditorToolsIcon editorToolsIconA012 = C42026Ju5.A01(c42026Ju52, enumC39851Ivw);
                    if (editorToolsIconA012 != null) {
                        editorToolsIconA012.A0J(-16777216);
                        editorToolsIconA012.setSelected(true);
                    }
                    InterfaceC44447Kwp interfaceC44447KwpA002 = C42026Ju5.A00(c42026Ju52, enumC39851Ivw);
                    if (interfaceC44447KwpA002 != null) {
                        interfaceC44447KwpA002.D9M();
                    }
                    FbUserSession fbUserSession3 = c42026Ju52.A04;
                    if (enumC39851Ivw != EnumC39851Ivw.A0I) {
                        EditorToolsIcon editorToolsIconA013 = C42026Ju5.A01(c42026Ju52, enumC39851Ivw);
                        C4GG it = c42026Ju52.A0e.iterator();
                        while (it.hasNext()) {
                            EditorToolsIcon editorToolsIcon = (EditorToolsIcon) it.next();
                            if (editorToolsIconA013 != editorToolsIcon) {
                                editorToolsIcon.A0F();
                            }
                        }
                    }
                    C42026Ju5.A03(fbUserSession3, c42026Ju52, enumC39851Ivw);
                    c42026Ju52.A0d = enumC39851Ivw;
                    return;
                }
                return;
            }
            return;
        }
        if (this instanceof IZG) {
            IZG izg = (IZG) this;
            boolean zA1W = C18O.A1W(((AbstractC41979JtA) izg).A05.A01.A0A, C6HV.A0B);
            if (c6hz != C6HZ.A02) {
                z = c6hz == C6HZ.A06;
            }
            EnumC39799Iv6 enumC39799Iv6 = jzm.A00;
            EnumC39799Iv6 enumC39799Iv62 = EnumC39799Iv6.A05;
            boolean zA1W2 = C18O.A1W(enumC39799Iv6, enumC39799Iv62);
            boolean z5 = izg.A08;
            if (z5 && (z || zA1W2)) {
                izg.A07 = false;
            } else {
                izg.A07 = true;
            }
            if ((!enumC39799Iv62.equals(enumC39799Iv6) || zA1W) && !(z5 && z)) {
                imageView = (ImageView) izg.A04();
                if (imageView == null) {
                    return;
                }
                if (izg.A08) {
                    ViewGroup.MarginLayoutParams marginLayoutParamsA0i3 = AbstractC36435HSq.A0i(imageView);
                    marginLayoutParamsA0i3.topMargin = AbstractC36438HSt.A0E(imageView);
                    imageView.setLayoutParams(marginLayoutParamsA0i3);
                    drawableA0A = AbstractC36435HSq.A0q(izg.A04).A0A(EnumC34131dQ.A0h, izg.A07 ? ECF.A0v(izg.A03).B7S() : -1);
                } else {
                    drawableA0A = izg.A00;
                }
                imageView.setImageDrawable(IZG.A00(drawableA0A, izg));
                resources = imageView.getResources();
                i2 = 2132027171;
            } else {
                imageView = (ImageView) izg.A04();
                if (imageView == null) {
                    return;
                }
                if (izg.A08) {
                    ViewGroup.MarginLayoutParams marginLayoutParamsA0i4 = AbstractC36435HSq.A0i(imageView);
                    marginLayoutParamsA0i4.topMargin = AbstractC36438HSt.A0E(imageView);
                    imageView.setLayoutParams(marginLayoutParamsA0i4);
                    drawableA0A2 = AbstractC36435HSq.A0q(izg.A04).A0A(EnumC34131dQ.A0h, izg.A07 ? ECF.A0v(izg.A03).B7S() : -1);
                } else {
                    drawableA0A2 = izg.A01;
                }
                imageView.setImageDrawable(IZG.A00(drawableA0A2, izg));
                resources = imageView.getResources();
                i2 = 2132027139;
            }
            AbstractC36436HSr.A13(resources, imageView, i2);
            return;
        }
        if (this instanceof IZM) {
            IZM izm = (IZM) this;
            if (!C18N.A1V(C1DO.A0A, AbstractC36438HSt.A0l(izm.A07), 36323023756873477L)) {
                IZM.A01(izm);
                return;
            }
            LithoView lithoView2 = izm.A08;
            if (lithoView2 != null) {
                lithoView2.A10(IZM.A00(izm, Boolean.valueOf(izm.A0A.A0W.A01)));
                return;
            }
            return;
        }
        if (this instanceof IZT) {
            IZA iza = (IZA) this;
            View viewA044 = iza.A04();
            if (viewA044 != null) {
                iza.A04.bringChildToFront(viewA044);
                ViewGroup.MarginLayoutParams marginLayoutParamsA0i5 = AbstractC36435HSq.A0i(viewA044);
                if (AbstractC41100Jc9.A00(KD2.A00(iza.A05).A01)) {
                    Resources resources3 = viewA044.getResources();
                    if (AbstractC36435HSq.A0I(resources3) == 2) {
                        marginLayoutParamsA0i5.setMargins(marginLayoutParamsA0i5.leftMargin, marginLayoutParamsA0i5.topMargin, resources3.getDimensionPixelOffset(C01882._name_removed__res_0x7f190080), marginLayoutParamsA0i5.bottomMargin);
                    } else {
                        marginLayoutParamsA0i5.setMargins(marginLayoutParamsA0i5.leftMargin, marginLayoutParamsA0i5.topMargin, 0, 0);
                    }
                }
                iza.A0S();
                return;
            }
            return;
        }
        if (this instanceof IZI) {
            IZI izi = (IZI) this;
            View viewA045 = izi.A04();
            if (viewA045 == null) {
                return;
            }
            marginLayoutParamsA0i = AbstractC36435HSq.A0i(viewA045);
            Resources resources4 = viewA045.getResources();
            dimensionPixelOffset = 0;
            if (AbstractC41100Jc9.A00(KD2.A00(((AbstractC41979JtA) izi).A05).A01) && AbstractC36435HSq.A0I(resources4) == 2) {
                dimensionPixelOffset = 0 + resources4.getDimensionPixelOffset(C01882._name_removed__res_0x7f190035);
            }
            FbUserSession fbUserSession4 = izi.A02;
            C6HZ c6hz2 = ((AbstractC41979JtA) izi).A06;
            MontageComposerFragment montageComposerFragment2 = ((AbstractC41979JtA) izi).A05.A01;
            ThreadKey threadKey2 = montageComposerFragment2.A0B.A05;
            C6HV c6hv2 = montageComposerFragment2.A0A;
            C81463qK c81463qK = (C81463qK) izi.A04.get();
            boolean z6 = izi.A06.A0W.A01;
            if (c6hz2 == c6hz && c81463qK.A0A(fbUserSession4, threadKey2, c6hv2, z6)) {
                dimensionPixelOffset += resources4.getDimensionPixelOffset(C01882._name_removed__res_0x7f1900e7);
            }
            int dimensionPixelOffset2 = resources4.getDimensionPixelOffset(C01882._name_removed__res_0x7f19001b);
            marginLayoutParamsA0i.setMargins(dimensionPixelOffset2, marginLayoutParamsA0i.topMargin, dimensionPixelOffset, dimensionPixelOffset2);
            marginLayoutParamsA0i.setMarginStart(dimensionPixelOffset2);
        } else {
            if (this instanceof C38779IYz) {
                if (A04() != null) {
                    if (AbstractC41100Jc9.A00(jzm.A01)) {
                        int iA0I2 = AbstractC36435HSq.A0I(A04().getResources());
                        i = C01882._name_removed__res_0x7f1900f8;
                        if (iA0I2 != 2) {
                            i = C01882._name_removed__res_0x7f19000e;
                        }
                    }
                    ViewGroup.MarginLayoutParams marginLayoutParamsA0i6 = AbstractC36435HSq.A0i(A04());
                    marginLayoutParamsA0i6.setMargins(marginLayoutParamsA0i6.leftMargin, marginLayoutParamsA0i6.topMargin, A04().getResources().getDimensionPixelOffset(i), marginLayoutParamsA0i6.bottomMargin);
                    this.A04.bringChildToFront(A04());
                    return;
                }
                return;
            }
            if (this instanceof IZ5) {
                IZ5 iz5 = (IZ5) this;
                iz5.A03.A00(AbstractC22358AkJ.A0N(iz5.A01.getContext()));
                return;
            }
            if (this instanceof IZD) {
                IZD izd = (IZD) this;
                if (izd.A04() != null) {
                    IZD.A00(izd);
                    return;
                }
                return;
            }
            if (!(this instanceof IZR)) {
                if (this instanceof IZ9) {
                    IZ9 iz9 = (IZ9) this;
                    View viewA046 = iz9.A04();
                    if (viewA046 != null) {
                        C64X c64x = iz9.A03;
                        c64x.CxJ(true);
                        viewA046.setBackground(c64x);
                        ImageView imageView3 = iz9.A01;
                        if (imageView3 != null) {
                            AbstractC36436HSr.A1H(imageView3, EnumC34131dQ.A0i, AbstractC36435HSq.A0q(iz9.A05), ECF.A0v(iz9.A04).Abf());
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (this instanceof IZJ) {
                    IZJ izj = (IZJ) this;
                    if (((AbstractC41979JtA) izj).A06 == C6HZ.A03) {
                        IZJ.A00(izj);
                        return;
                    } else {
                        IZJ.A01(izj, ((C41685Jlm) izj.A03.get()).A01);
                        return;
                    }
                }
                if (this instanceof IZL) {
                    IZL izl = (IZL) this;
                    if (izl.A04() != null) {
                        IZL.A00(izl.A01, izl);
                        return;
                    }
                    return;
                }
                if (this instanceof IZ8) {
                    IZ8 iz8 = (IZ8) this;
                    if (iz8.A04() == null || (lithoView = iz8.A05) == null) {
                        return;
                    }
                    lithoView.setVisibility(0);
                    LithoView lithoView3 = iz8.A05;
                    C2HE c2heA05 = C2H9.A05(lithoView3.A0A, 0);
                    c2heA05.A2q(iz8.A08);
                    c2heA05.A2d();
                    c2heA05.A2n(C29V.A04);
                    c2heA05.A2p(ECF.A0v(iz8.A03));
                    c2heA05.A1a(AbstractC165607oQ.A0b(new C43229KbG(iz8, 3)));
                    c2heA05.A1Q(iz8.A02);
                    c2heA05.A2Q();
                    c2heA05.A2m(EnumC49722Gy.A03);
                    c2heA05.A1K(C01882._name_removed__res_0x7f19002a);
                    c2heA05.A1A(C01882._name_removed__res_0x7f19001a);
                    lithoView3.A11(c2heA05.A2N());
                    return;
                }
                return;
            }
            IZR izr = (IZR) this;
            FbUserSession fbUserSession5 = izr.A03;
            View viewA047 = izr.A04();
            if (viewA047 == null || (view = izr.A02) == null || (viewFindViewById = view.findViewById(R.id._name_removed__res_0x7f0b1438)) == null) {
                return;
            }
            Resources resources5 = viewA047.getResources();
            ViewGroup.MarginLayoutParams marginLayoutParamsA0i7 = AbstractC36435HSq.A0i(viewA047);
            ViewGroup.MarginLayoutParams marginLayoutParamsA0i8 = AbstractC36435HSq.A0i(viewFindViewById);
            if (!IZR.A01(fbUserSession5, izr) || (view2 = izr.A02) == null) {
                ((ViewGroup.LayoutParams) marginLayoutParamsA0i8).height = AbstractC36435HSq.A0J(viewFindViewById.getResources(), C01882._name_removed__res_0x7f190002);
                marginLayoutParamsA0i7.setMargins(marginLayoutParamsA0i7.leftMargin, marginLayoutParamsA0i7.topMargin, resources5.getDimensionPixelOffset(C01882._name_removed__res_0x7f19001b), marginLayoutParamsA0i7.bottomMargin);
                return;
            }
            View viewFindViewById2 = view2.findViewById(R.id._name_removed__res_0x7f0b00b1);
            if (viewFindViewById2 == null) {
                return;
            }
            marginLayoutParamsA0i8.setMargins(marginLayoutParamsA0i8.leftMargin, marginLayoutParamsA0i8.topMargin, marginLayoutParamsA0i8.rightMargin, AbstractC36435HSq.A0J(resources5, C01882._name_removed__res_0x7f190014));
            ((ViewGroup.LayoutParams) marginLayoutParamsA0i8).height = AbstractC36435HSq.A0J(resources5, C01882._name_removed__res_0x7f19001a);
            marginLayoutParamsA0i = AbstractC36435HSq.A0i(viewFindViewById2);
            dimensionPixelOffset = 0;
            marginLayoutParamsA0i.setMargins(0, 0, 0, 0);
            marginLayoutParamsA0i.setMarginStart(0);
        }
        marginLayoutParamsA0i.setMarginEnd(dimensionPixelOffset);
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:148:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0F(C6HZ c6hz, JZM jzm) {
        EnumC131556Ha enumC131556Ha;
        JXD jxd;
        EnumC131556Ha enumC131556Ha2;
        int iIndexOf;
        EnumC131556Ha enumC131556Ha3;
        C6HZ c6hz2;
        if (this instanceof IZA) {
            C24750yX.A0G(jzm, 1);
            Iterator it = ((IZA) this).A00.iterator();
            while (it.hasNext()) {
                AbstractC41979JtA abstractC41979JtAA0u = AbstractC36435HSq.A0u(it);
                C24750yX.A0G(c6hz, 0);
                View viewA04 = abstractC41979JtAA0u.A04();
                if (viewA04 != null && (c6hz2 = abstractC41979JtAA0u.A06) != null && c6hz == c6hz2) {
                    viewA04.setTranslationX(0.0f);
                }
                abstractC41979JtAA0u.A0F(c6hz, jzm);
                abstractC41979JtAA0u.A0I(c6hz, jzm);
            }
            return;
        }
        if (this instanceof IZH) {
            IZH izh = (IZH) this;
            izh.A02 = c6hz;
            izh.A03 = jzm;
            IZH.A00(izh, c6hz);
            return;
        }
        if (!(this instanceof IZ5)) {
            if (!(this instanceof IZK)) {
                if (this instanceof IZN) {
                    IZN izn = (IZN) this;
                    IZN.A01(izn.A01, izn);
                    return;
                }
                return;
            }
            IZK izk = (IZK) this;
            IZK.A00(izk, c6hz, jzm);
            View view = izk.A01;
            if (view != null) {
                view.bringToFront();
                return;
            }
            return;
        }
        IZ5 iz5 = (IZ5) this;
        if (!c6hz.equals(C6HZ.A02)) {
            if (c6hz.equals(C6HZ.A06)) {
                enumC131556Ha = EnumC131556Ha.A07;
            }
            jxd = iz5.A03;
            if (jxd == null) {
                int iOrdinal = c6hz.ordinal();
                if (iOrdinal == 0) {
                    enumC131556Ha2 = EnumC131556Ha.A03;
                } else if (iOrdinal == 2 || iOrdinal == 3) {
                    enumC131556Ha2 = EnumC131556Ha.A07;
                } else if (iOrdinal != 1 || (enumC131556Ha3 = jxd.A04) == (enumC131556Ha2 = EnumC131556Ha.A05) || enumC131556Ha3 == EnumC131556Ha.A02 || enumC131556Ha3 == EnumC131556Ha.A06 || enumC131556Ha3 == EnumC131556Ha.A09) {
                    return;
                }
                if (jxd.A04 == enumC131556Ha2 || (iIndexOf = jxd.A06.indexOf(enumC131556Ha2)) < 0) {
                    return;
                }
                jxd.A05.A09(iIndexOf);
                return;
            }
            return;
        }
        enumC131556Ha = EnumC131556Ha.A05;
        iz5.A05 = enumC131556Ha;
        jxd = iz5.A03;
        if (jxd == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:155:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:195:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0G(C6HZ c6hz, JZM jzm) {
        int i;
        CaptureButton captureButton;
        if (this instanceof IZA) {
            C24750yX.A0I(c6hz, jzm);
            Iterator it = ((IZA) this).A00.iterator();
            while (it.hasNext()) {
                AbstractC41979JtA abstractC41979JtAA0u = AbstractC36435HSq.A0u(it);
                abstractC41979JtAA0u.A0G(c6hz, jzm);
                abstractC41979JtAA0u.A0I(c6hz, jzm);
            }
            return;
        }
        if (this instanceof IZH) {
            IZH izh = (IZH) this;
            izh.A02 = c6hz;
            izh.A03 = jzm;
            FbUserSession fbUserSession = izh.A00;
            IZH.A00(izh, c6hz);
            J8Q j8q = izh.A05;
            if (j8q.A01.A0A == C6HV.A0B) {
                C43961wV c43961wV = izh.A04;
                if (c43961wV.A05()) {
                    J8Q j8q2 = izh.A05;
                    boolean zA01 = IZI.A01(j8q2.A01.A0B.A05, KD2.A00(j8q2), A03(fbUserSession, j8q, izh, AbstractC36435HSq.A0v(izh.A01)));
                    Resources resources = c43961wV.A01().getResources();
                    DoodleControlsLayout doodleControlsLayout = (DoodleControlsLayout) c43961wV.A01();
                    int iA0J = AbstractC36435HSq.A0J(resources, zA01 ? C01882._name_removed__res_0x7f190127 : 2132344837);
                    TabLayout tabLayout = doodleControlsLayout.A0A;
                    if (tabLayout != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParamsA0i = AbstractC36435HSq.A0i(tabLayout);
                        marginLayoutParamsA0i.bottomMargin = iA0J;
                        tabLayout.setLayoutParams(marginLayoutParamsA0i);
                        doodleControlsLayout.requestLayout();
                    }
                    ViewPager viewPager = doodleControlsLayout.A01;
                    if (viewPager != null) {
                        int i2 = doodleControlsLayout.A00 + iA0J;
                        ViewGroup.MarginLayoutParams marginLayoutParamsA0i2 = AbstractC36435HSq.A0i(viewPager);
                        marginLayoutParamsA0i2.bottomMargin = i2;
                        viewPager.setLayoutParams(marginLayoutParamsA0i2);
                        doodleControlsLayout.requestLayout();
                    }
                    ViewPager viewPager2 = doodleControlsLayout.A02;
                    if (viewPager2 != null) {
                        int i3 = iA0J + doodleControlsLayout.A00;
                        ViewGroup.MarginLayoutParams marginLayoutParamsA0i3 = AbstractC36435HSq.A0i(viewPager2);
                        marginLayoutParamsA0i3.bottomMargin = i3;
                        viewPager2.setLayoutParams(marginLayoutParamsA0i3);
                        doodleControlsLayout.requestLayout();
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (this instanceof IZS) {
            ViewGroup viewGroup = ((IZS) this).A00;
            if (viewGroup != null) {
                viewGroup.bringToFront();
                return;
            }
            return;
        }
        if (this instanceof IZK) {
            IZK.A00((IZK) this, c6hz, jzm);
            return;
        }
        if (!(this instanceof IZN)) {
            if (this instanceof IZO) {
                IZO izo = (IZO) this;
                View viewA04 = izo.A04();
                if (viewA04 != null) {
                    EnumC39799Iv6 enumC39799Iv6 = jzm.A00;
                    EnumC39799Iv6[] enumC39799Iv6Arr = {EnumC39799Iv6.A03, EnumC39799Iv6.A02};
                    int i4 = 0;
                    while (true) {
                        if (enumC39799Iv6 != enumC39799Iv6Arr[i4]) {
                            i4++;
                            if (i4 >= 2) {
                                break;
                            }
                        } else {
                            viewA04.setSelected(false);
                            break;
                        }
                    }
                }
                IZO.A01(izo, true);
                return;
            }
            if (this instanceof IZQ) {
                IZQ izq = (IZQ) this;
                boolean zA1X = AbstractC93744aC.A1X(jzm.A00, EnumC39799Iv6.A02);
                TextView textView = izq.A03;
                if (textView == null || izq.A0D == zA1X) {
                    return;
                }
                izq.A0D = zA1X;
                if (zA1X) {
                    textView.setVisibility(8);
                    return;
                } else {
                    IZQ.A00(izq);
                    return;
                }
            }
            return;
        }
        IZN izn = (IZN) this;
        if (izn.A0B == null) {
            return;
        }
        J8Q j8q3 = ((AbstractC41979JtA) izn).A05;
        if (j8q3.A02.A06.A05 == null) {
            return;
        }
        Context context = ((AbstractC41979JtA) izn).A04.getContext();
        String string = context.getString(2132027167);
        int iOrdinal = j8q3.A02.A06.A05.ordinal();
        if (iOrdinal == 2) {
            i = 2132027168;
        } else if (iOrdinal == 3) {
            i = 2132027170;
        } else {
            if (iOrdinal != 4) {
                if (iOrdinal == 7) {
                    i = 2132027169;
                }
                captureButton = izn.A0B;
                if (captureButton == null) {
                    captureButton.setContentDescription(string);
                    return;
                }
                return;
            }
            i = 2132027165;
        }
        string = context.getString(i);
        captureButton = izn.A0B;
        if (captureButton == null) {
        }
    }

    public void A0H(C6HZ c6hz, JZM jzm) {
        C24750yX.A0I(c6hz, jzm);
        A0I(c6hz, jzm);
    }

    public final void A0I(C6HZ c6hz, JZM jzm) {
        EnumC39741IuA enumC39741IuAA1R = this.A05.A01.A1R();
        if (enumC39741IuAA1R == null) {
            enumC39741IuAA1R = EnumC39741IuA.A03;
        }
        if (enumC39741IuAA1R != EnumC39741IuA.A03 && A0R(c6hz, jzm)) {
            A0C();
        } else if (this.A00 != null) {
            A09();
        }
    }

    public void A0J(C6HZ c6hz, JZM jzm, EnumC39741IuA enumC39741IuA) {
        if (!(this instanceof IZA)) {
            if (this instanceof IZK) {
                IZK.A00((IZK) this, c6hz, jzm);
                return;
            } else {
                C24750yX.A0G(c6hz, 1);
                A0I(c6hz, jzm);
                return;
            }
        }
        IZA iza = (IZA) this;
        C24750yX.A0I(enumC39741IuA, c6hz);
        iza.A0I(c6hz, jzm);
        Iterator it = iza.A00.iterator();
        while (it.hasNext()) {
            AbstractC36435HSq.A0u(it).A0J(c6hz, jzm, enumC39741IuA);
        }
    }

    public void A0K(C6HZ c6hz, JZM jzm, boolean z) {
        C24750yX.A0G(c6hz, 1);
        A0I(c6hz, jzm);
    }

    public void A0L(boolean z) {
        if (this instanceof IZA) {
            Iterator it = ((IZA) this).A00.iterator();
            while (it.hasNext()) {
                AbstractC36435HSq.A0u(it).A0L(z);
            }
        }
    }

    public void A0M(boolean z) {
        ViewTreeObserverOnGlobalLayoutListenerC42263K0u viewTreeObserverOnGlobalLayoutListenerC42263K0u;
        CaptureButton captureButton;
        C42026Ju5 c42026Ju5;
        if (this instanceof IZA) {
            Iterator it = ((IZA) this).A00.iterator();
            while (it.hasNext()) {
                AbstractC36435HSq.A0u(it).A0M(z);
            }
            return;
        }
        if (this instanceof IZP) {
            IZP izp = (IZP) this;
            if (z || (c42026Ju5 = izp.A04) == null) {
                return;
            }
            c42026Ju5.A09();
            return;
        }
        if (!(this instanceof IZN) || (viewTreeObserverOnGlobalLayoutListenerC42263K0u = ((IZN) this).A07) == null) {
            return;
        }
        if (z) {
            viewTreeObserverOnGlobalLayoutListenerC42263K0u.A00();
            return;
        }
        IZN izn = (IZN) viewTreeObserverOnGlobalLayoutListenerC42263K0u.A00.get();
        if (!viewTreeObserverOnGlobalLayoutListenerC42263K0u.A01 || izn == null || (captureButton = izn.A0B) == null) {
            return;
        }
        captureButton.getViewTreeObserver().removeGlobalOnLayoutListener(viewTreeObserverOnGlobalLayoutListenerC42263K0u);
        viewTreeObserverOnGlobalLayoutListenerC42263K0u.A01 = false;
    }

    public boolean A0N() {
        if (!(this instanceof IZA)) {
            return false;
        }
        List list = ((IZA) this).A00;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (AbstractC36435HSq.A0u(it).A0N()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean A0O() {
        return this.A05.A00.A1L.A0E.A00.A00 == 2;
    }

    public final boolean A0P() {
        AbstractC37789HxV abstractC37789HxV = (AbstractC37789HxV) ((InterfaceC44639Kzy) this.A05.A00.A14.A03());
        return abstractC37789HxV != null && abstractC37789HxV.A05;
    }

    /* JADX WARN: Code restructure failed: missing block: B:863:0x0366, code lost:
    
        r4 = false;
     */
    /* JADX WARN: Removed duplicated region for block: B:1013:0x05c6  */
    /* JADX WARN: Removed duplicated region for block: B:1016:0x05cd  */
    /* JADX WARN: Removed duplicated region for block: B:1020:0x05dd  */
    /* JADX WARN: Removed duplicated region for block: B:1076:0x06f9  */
    /* JADX WARN: Removed duplicated region for block: B:1084:0x0715  */
    /* JADX WARN: Removed duplicated region for block: B:1093:0x073a  */
    /* JADX WARN: Removed duplicated region for block: B:1112:0x07b1  */
    /* JADX WARN: Removed duplicated region for block: B:1117:0x07bb  */
    /* JADX WARN: Removed duplicated region for block: B:1122:0x07e5  */
    /* JADX WARN: Removed duplicated region for block: B:1212:0x0980  */
    /* JADX WARN: Removed duplicated region for block: B:1217:0x098a  */
    /* JADX WARN: Removed duplicated region for block: B:1318:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1321:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1332:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1335:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:718:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:725:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:870:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:872:0x037d A[PHI: r1 r3
      0x037d: PHI (r1v82 boolean) = (r1v79 boolean), (r1v83 boolean) binds: [B:904:0x03ed, B:871:0x037b] A[DONT_GENERATE, DONT_INLINE]
      0x037d: PHI (r3v125 boolean) = (r3v118 boolean), (r3v127 boolean) binds: [B:904:0x03ed, B:871:0x037b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:904:0x03ed  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0R(C6HZ c6hz, JZM jzm) {
        J8Q j8q;
        boolean zEquals;
        boolean zA0I;
        boolean zA03;
        C6HZ c6hz2;
        C6HZ c6hz3;
        ThreadKey threadKey;
        boolean z;
        J8Q j8q2;
        View view;
        BaseItem baseItem;
        boolean zA0I2;
        boolean zA00;
        boolean zEquals2;
        ThreadKey threadKey2;
        EffectItem effectItem;
        boolean z2;
        boolean z3;
        if (this instanceof IZU) {
            zEquals = false;
            if (A06() == this.A06 && (!AbstractC41100Jc9.A00(jzm.A01) || C6HW.A03(this.A05.A01.A0A))) {
                return true;
            }
        } else if (this instanceof IZI) {
            IZI izi = (IZI) this;
            zEquals = false;
            if (c6hz == ((AbstractC41979JtA) izi).A06 && !izi.A0O() && !izi.A0Q()) {
                J8Q j8q3 = ((AbstractC41979JtA) izi).A05;
                C6HV c6hv = j8q3.A01.A0A;
                if (!C6HW.A04(c6hv)) {
                    C6HV c6hv2 = C6HV.A0B;
                    MontageComposerFragmentParams montageComposerFragmentParams = ((AbstractC41979JtA) izi).A05.A01.A0B;
                    if (c6hv == c6hv2) {
                        return IZI.A01(montageComposerFragmentParams.A05, jzm, A03(izi.A02, j8q3, izi, AbstractC36435HSq.A0v(izi.A04)));
                    }
                    zA03 = IZI.A00(montageComposerFragmentParams.A05, c6hz, jzm, c6hv, A03(izi.A02, j8q3, izi, AbstractC36435HSq.A0v(izi.A04)));
                    if (zA03) {
                        return true;
                    }
                }
            }
        } else {
            if (this instanceof IZT) {
                if (this.A06 != c6hz || A0O() || A0Q()) {
                    return false;
                }
                J8Q j8q4 = this.A05;
                boolean zA1W = C18O.A1W(j8q4.A01.A0A, C6HV.A0B);
                EnumC39851Ivw enumC39851Ivw = jzm.A01;
                EnumC39851Ivw enumC39851Ivw2 = EnumC39851Ivw.A0Q;
                EnumC39851Ivw enumC39851Ivw3 = EnumC39851Ivw.A0G;
                EnumC39851Ivw enumC39851Ivw4 = EnumC39851Ivw.A0M;
                EnumC39851Ivw enumC39851Ivw5 = EnumC39851Ivw.A02;
                EnumC39851Ivw enumC39851Ivw6 = EnumC39851Ivw.A0L;
                EnumC39851Ivw enumC39851Ivw7 = EnumC39851Ivw.A0K;
                EnumC39851Ivw enumC39851Ivw8 = EnumC39851Ivw.A06;
                EnumC39851Ivw enumC39851Ivw9 = EnumC39851Ivw.A09;
                EnumC39851Ivw enumC39851Ivw10 = EnumC39851Ivw.A08;
                if (!zA1W) {
                    boolean zA0I3 = AbstractC061004r.A0I(enumC39851Ivw, new EnumC39851Ivw[]{enumC39851Ivw2, enumC39851Ivw3, enumC39851Ivw4, enumC39851Ivw5, enumC39851Ivw6, enumC39851Ivw7, enumC39851Ivw8, enumC39851Ivw9, enumC39851Ivw10, EnumC39851Ivw.A0A, EnumC39851Ivw.A0C, EnumC39851Ivw.A0D, EnumC39851Ivw.A0S, EnumC39851Ivw.A0T, EnumC39851Ivw.A0J});
                    zEquals = !zA0I3;
                    if (!EnumC39799Iv6.A05.equals(jzm.A00)) {
                        if (zA0I3 || !(c6hz == C6HZ.A06 || c6hz == C6HZ.A03)) {
                            z2 = false;
                            J3M j3mA00 = j8q4.A00();
                            if (c6hz == C6HZ.A04 || !j3mA00.A01) {
                                z3 = false;
                                if (z2) {
                                    return true;
                                }
                            } else {
                                z3 = true;
                                if (j3mA00.A00 <= 0) {
                                }
                                if (z2) {
                                }
                            }
                        } else {
                            z2 = true;
                            if (!jzm.A03) {
                            }
                            J3M j3mA002 = j8q4.A00();
                            if (c6hz == C6HZ.A04) {
                                z3 = false;
                                if (z2) {
                                }
                            }
                        }
                    }
                } else {
                    if (AbstractC061004r.A0I(enumC39851Ivw, new EnumC39851Ivw[]{enumC39851Ivw2, enumC39851Ivw3, enumC39851Ivw4, enumC39851Ivw5, enumC39851Ivw6, enumC39851Ivw7, enumC39851Ivw8, enumC39851Ivw9, enumC39851Ivw10, EnumC39851Ivw.A0D, EnumC39851Ivw.A0A, EnumC39851Ivw.A0S, EnumC39851Ivw.A0T, EnumC39851Ivw.A0J})) {
                        return false;
                    }
                    z3 = KD2.A00(this.A05).A03;
                }
                return z3;
            }
            if (this instanceof IZE) {
                IZE ize = (IZE) this;
                if (((AbstractC41979JtA) ize).A06 != c6hz) {
                    return false;
                }
                ize.A04.get();
                FbUserSession fbUserSession = ize.A01;
                J8Q j8q5 = ((AbstractC41979JtA) ize).A05;
                if (C81463qK.A03(fbUserSession, j8q5.A01.A0A) || c6hz == C6HZ.A03) {
                    return false;
                }
                C6HZ c6hz4 = C6HZ.A06;
                EnumC39851Ivw enumC39851Ivw11 = jzm.A01;
                EnumC39851Ivw enumC39851Ivw12 = EnumC39851Ivw.A0Q;
                if (c6hz == c6hz4) {
                    if ((enumC39851Ivw11 != enumC39851Ivw12 || j8q5.A00.A11.A0n.A00 > 1) && !AbstractC061004r.A0I(enumC39851Ivw11, new EnumC39851Ivw[]{EnumC39851Ivw.A0I, EnumC39851Ivw.A0C})) {
                        return false;
                    }
                } else if (enumC39851Ivw11 != enumC39851Ivw12) {
                    return false;
                }
                if (C0DB.A01(ize.A07)) {
                    if (ize.A08) {
                        return false;
                    }
                    ize.A08 = true;
                    C122295pL c122295pL = (C122295pL) ize.A05.get();
                    C42563KCj c42563KCj = new C42563KCj(ize);
                    C24750yX.A0G(fbUserSession, 0);
                    C122295pL.A00(fbUserSession, c122295pL, KJX.A01(c42563KCj, 11));
                    return false;
                }
                zEquals2 = C0DB.A00(ize.A07);
            } else {
                if (!(this instanceof C38779IYz)) {
                    if (this instanceof IZG) {
                        IZG izg = (IZG) this;
                        if (((AbstractC41979JtA) izg).A06 != c6hz || ((AbstractC41979JtA) izg).A05.A02.A0B.A0F) {
                            return false;
                        }
                        if (izg.A05.A00.A1D.A0B.A09 == EnumC131566Hd.A02 && jzm.A00 == EnumC39799Iv6.A02) {
                            return false;
                        }
                        return !AbstractC061004r.A0I(jzm.A01, new EnumC39851Ivw[]{EnumC39851Ivw.A06, EnumC39851Ivw.A0D, EnumC39851Ivw.A0S, EnumC39851Ivw.A0C, EnumC39851Ivw.A0A, EnumC39851Ivw.A0Q, EnumC39851Ivw.A0G, EnumC39851Ivw.A0T, EnumC39851Ivw.A0N, EnumC39851Ivw.A05, EnumC39851Ivw.A0M, EnumC39851Ivw.A02, EnumC39851Ivw.A0L, EnumC39851Ivw.A0K, EnumC39851Ivw.A0J});
                    }
                    if (this instanceof IZR) {
                        J8Q j8q6 = this.A05;
                        if (!j8q6.A00().A01 || c6hz != C6HZ.A04) {
                            return IZR.A02(c6hz, this.A06, jzm, j8q6.A01.A0A, A0O());
                        }
                    } else if (this instanceof IZP) {
                        if (this.A06 != c6hz || A08() == EnumC39741IuA.A03 || A0Q()) {
                            return false;
                        }
                        if (A0O()) {
                            return true;
                        }
                        boolean zA1W2 = C18O.A1W(c6hz, C6HZ.A02);
                        zEquals = EnumC39799Iv6.A05.equals(jzm.A00);
                        if ((zA1W2 && !zEquals) || AbstractC061004r.A0I(jzm.A01, new EnumC39851Ivw[]{EnumC39851Ivw.A0S, EnumC39851Ivw.A06, EnumC39851Ivw.A09, EnumC39851Ivw.A08, EnumC39851Ivw.A0D, EnumC39851Ivw.A0B}) || this.A05.A02.A0Q.A0S == C0RG.A00) {
                            return false;
                        }
                        if (c6hz != C6HZ.A04) {
                            return true;
                        }
                    } else {
                        if (this instanceof IZH) {
                            if (A08() == EnumC39741IuA.A03 || !EnumC39851Ivw.A0C.equals(jzm.A01)) {
                                return false;
                            }
                            EnumC39799Iv6 enumC39799Iv6 = EnumC39799Iv6.A02;
                            EnumC39799Iv6 enumC39799Iv62 = jzm.A00;
                            if (enumC39799Iv6.equals(enumC39799Iv62)) {
                                return false;
                            }
                            return EnumC39799Iv6.A05.equals(enumC39799Iv62) || c6hz != C6HZ.A04;
                        }
                        if (this instanceof IZN) {
                            IZN izn = (IZN) this;
                            if (c6hz != C6HZ.A02 || !izn.A0P() || !izn.A0A.A00.A1f || izn.A08() != EnumC39741IuA.A02 || jzm.A00 == EnumC39799Iv6.A05) {
                                return false;
                            }
                            zEquals2 = AbstractC41100Jc9.A01(jzm.A01);
                        } else {
                            if (this instanceof IZQ) {
                                IZQ izq = (IZQ) this;
                                FbUserSession fbUserSession2 = izq.A05;
                                C6HZ c6hz5 = ((AbstractC41979JtA) izq).A06;
                                MontageComposerFragment montageComposerFragment = ((AbstractC41979JtA) izq).A05.A01;
                                ThreadKey threadKey3 = montageComposerFragment.A0B.A05;
                                C6HV c6hv3 = montageComposerFragment.A0A;
                                C81463qK c81463qK = (C81463qK) izq.A08.get();
                                boolean z4 = izq.A0C.A0W.A01;
                                if (c6hz5 == c6hz) {
                                    return c81463qK.A0A(fbUserSession2, threadKey3, c6hv3, z4);
                                }
                                return false;
                            }
                            if (this instanceof IZ9) {
                                IZ9 iz9 = (IZ9) this;
                                if (((AbstractC41979JtA) iz9).A06 != c6hz) {
                                    return false;
                                }
                                boolean z5 = iz9.A09.A0W.A01;
                                C81463qK c81463qKA0v = AbstractC36435HSq.A0v(iz9.A07);
                                FbUserSession fbUserSession3 = iz9.A02;
                                MontageComposerFragment montageComposerFragment2 = ((AbstractC41979JtA) iz9).A05.A01;
                                ThreadKey threadKey4 = montageComposerFragment2.A0B.A05;
                                C6HV c6hv4 = montageComposerFragment2.A0A;
                                AbstractC93754aD.A1L(fbUserSession3, c6hv4);
                                if (C6HW.A04(c6hv4) || !((C146316sN) C273418w.A0D(c81463qKA0v.A02)).A00(fbUserSession3, threadKey4) || z5) {
                                    return false;
                                }
                                zEquals = true;
                                if (c6hv4 == C6HV.A0j) {
                                    return false;
                                }
                            } else {
                                if (this instanceof IZ8) {
                                    IZ8 iz8 = (IZ8) this;
                                    C6HZ c6hz6 = ((AbstractC41979JtA) iz8).A06;
                                    C6HV c6hv5 = ((AbstractC41979JtA) iz8).A05.A01.A0A;
                                    C81463qK c81463qKA0v2 = AbstractC36435HSq.A0v(iz8.A04);
                                    if (c6hz6 != c6hz) {
                                        return false;
                                    }
                                    C24750yX.A0G(c6hv5, 0);
                                    if (!C6HW.A04(c6hv5)) {
                                        return false;
                                    }
                                    C273418w.A0G(c81463qKA0v2.A03);
                                    return true;
                                }
                                if (this instanceof IZM) {
                                    Integer num = C0RG.A0C;
                                    J8Q j8q7 = this.A05;
                                    Integer num2 = j8q7.A02.A0Q.A0S;
                                    zEquals = false;
                                    if (num != num2 && C0RG.A01 != num2) {
                                        return false;
                                    }
                                    if (this.A06 == c6hz && !A0O() && !A0Q()) {
                                        C6HV c6hv6 = j8q7.A01.A0A;
                                        if ((C6HV.A00.A09(c6hv6) || c6hv6 == C6HV.A0j) && JZM.A00(jzm)) {
                                            zA03 = jzm.A01.equals(EnumC39851Ivw.A0I);
                                            if (zA03) {
                                            }
                                        }
                                    }
                                } else if (this instanceof IZ1) {
                                    zEquals = false;
                                    if (c6hz == this.A06) {
                                        EnumC39799Iv6 enumC39799Iv63 = jzm.A00;
                                        EnumC39799Iv6[] enumC39799Iv6Arr = {EnumC39799Iv6.A02, EnumC39799Iv6.A03, EnumC39799Iv6.A04};
                                        int i = 0;
                                        while (true) {
                                            if (enumC39799Iv63 != enumC39799Iv6Arr[i]) {
                                                i++;
                                                if (i >= 3) {
                                                    break;
                                                }
                                            } else {
                                                zA00 = true;
                                                if (!AbstractC41100Jc9.A01(jzm.A01)) {
                                                    break;
                                                }
                                            }
                                        }
                                        J3M j3mA003 = this.A05.A00();
                                        if (c6hz == C6HZ.A04 && j3mA003.A01) {
                                            zA0I2 = true;
                                            if (j3mA003.A00 <= 0) {
                                            }
                                            if (zA00) {
                                            }
                                        } else {
                                            zA0I2 = false;
                                            if (zA00) {
                                                if (zA0I2) {
                                                    return true;
                                                }
                                            }
                                        }
                                    }
                                } else if (this instanceof IZ2) {
                                    zEquals = true;
                                    C24750yX.A0G(jzm, 1);
                                    if (jzm.A01 != EnumC39851Ivw.A02) {
                                        return false;
                                    }
                                    zEquals2 = jzm.A03;
                                    if (zEquals2) {
                                        return false;
                                    }
                                } else if (this instanceof IYx) {
                                    IYx iYx = (IYx) this;
                                    zEquals = true;
                                    C24750yX.A0G(jzm, 1);
                                    if (jzm.A01 != EnumC39851Ivw.A0O) {
                                        return jzm.A00 == EnumC39799Iv6.A02 && c6hz == C6HZ.A05 && iYx.A00 != C6HV.A0g;
                                    }
                                } else if (this instanceof CanvasOverlayWritingPrompt) {
                                    zEquals = false;
                                    if (A08() != EnumC39741IuA.A03 && this.A06 == c6hz) {
                                        boolean zA0I4 = AbstractC061004r.A0I(jzm.A01, new EnumC39851Ivw[]{EnumC39851Ivw.A0I, EnumC39851Ivw.A0B, EnumC39851Ivw.A03, EnumC39851Ivw.A0C});
                                        if (C6HZ.A06.equals(c6hz)) {
                                            if (zA0I4) {
                                                zA0I2 = jzm.A03;
                                                if (zA0I2) {
                                                }
                                            }
                                        } else if (zA0I4) {
                                            zA0I4 = JZM.A00(jzm);
                                            if (zA0I4) {
                                            }
                                        }
                                    }
                                } else if (this instanceof IZ0) {
                                    IZ0 iz0 = (IZ0) this;
                                    if (jzm.A01 != EnumC39851Ivw.A0N || (effectItem = iz0.A02.A02.A0K.A0C) == null) {
                                        return false;
                                    }
                                    zEquals2 = effectItem.A0m;
                                } else if (this instanceof IZS) {
                                    IZS izs = (IZS) this;
                                    zEquals = false;
                                    if (c6hz != null && c6hz == ((AbstractC41979JtA) izs).A06) {
                                        EnumC39799Iv6 enumC39799Iv64 = jzm.A00;
                                        EnumC39799Iv6[] enumC39799Iv6Arr2 = {EnumC39799Iv6.A02, EnumC39799Iv6.A03, EnumC39799Iv6.A04};
                                        int i2 = 0;
                                        while (true) {
                                            if (enumC39799Iv64 != enumC39799Iv6Arr2[i2]) {
                                                i2++;
                                                if (i2 >= 3) {
                                                    break;
                                                }
                                            } else if (AbstractC41100Jc9.A01(jzm.A01) && !((AbstractC41979JtA) izs).A05.A02.A0B.A0F) {
                                                zEquals = true;
                                                if (!izs.A08) {
                                                    C0M4 c0m4 = izs.A04;
                                                    C41709JmE c41709JmE = (C41709JmE) c0m4.get();
                                                    c0m4.get();
                                                    if (c41709JmE.A02(AbstractC105624xc.A01(((AbstractC41979JtA) izs).A04.getContext(), new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, true))) {
                                                        izs.A08 = true;
                                                        J4G j4g = izs.A05;
                                                        C0M4 c0m42 = j4g.A01;
                                                        ((C4EX) c0m42.get()).Cwp(new C37833HyS(j4g, 0));
                                                        ((C4EX) c0m42.get()).DCN(new LocalMediaLoaderParams(LocalMediaLoaderParams.A08, null, 1, true, true, true));
                                                        return true;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    if (this instanceof IZC) {
                                        IZC izc = (IZC) this;
                                        if (izc.A06 != c6hz) {
                                            return false;
                                        }
                                        Integer num3 = C0RG.A0C;
                                        J8Q j8q8 = ((AbstractC41979JtA) izc).A05;
                                        if ((num3 == j8q8.A02.A0Q.A0S && ((threadKey2 = j8q8.A01.A0B.A05) == null || !((C131626Ho) izc.A02.get()).A01(izc.A01, threadKey2))) || izc.A0O() || izc.A0Q()) {
                                            return false;
                                        }
                                        if (!C6HV.A00.A09(j8q8.A01.A0A) || !JZM.A00(jzm)) {
                                            return false;
                                        }
                                    } else if (this instanceof IZD) {
                                        IZD izd = (IZD) this;
                                        KDA kda = ((AbstractC41979JtA) izd).A05.A02;
                                        Integer num4 = kda.A0Q.A0S;
                                        C6HZ c6hz7 = ((AbstractC41979JtA) izd).A06;
                                        EnumC131556Ha enumC131556Ha = kda.A06.A05;
                                        zEquals = false;
                                        if (C0RG.A0C == num4 && c6hz7 == c6hz) {
                                            if (enumC131556Ha != null && enumC131556Ha.equals(EnumC131556Ha.A02)) {
                                                return false;
                                            }
                                            if (izd.A03.A0X == null) {
                                                if (!C18N.A1V(C1DO.A0A, AbstractC36438HSt.A0l(izd.A02), 36323023754252012L)) {
                                                    zA0I2 = AbstractC061004r.A0I(jzm.A01, new EnumC39851Ivw[]{EnumC39851Ivw.A06, EnumC39851Ivw.A09, EnumC39851Ivw.A08, EnumC39851Ivw.A0C, EnumC39851Ivw.A0D, EnumC39851Ivw.A0Q, EnumC39851Ivw.A0G, EnumC39851Ivw.A0S, EnumC39851Ivw.A0T, EnumC39851Ivw.A0J});
                                                    zA00 = JZM.A00(jzm);
                                                    if (zA00) {
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        if (this instanceof IZF) {
                                            IZF izf = (IZF) this;
                                            if (c6hz != C6HZ.A02 || !izf.A0P() || (j8q2 = izf.A03) == null || !j8q2.A00.A1f || izf.A08() != EnumC39741IuA.A02 || jzm.A00 == EnumC39799Iv6.A05 || !AbstractC41100Jc9.A01(jzm.A01)) {
                                                return false;
                                            }
                                            J8Q j8q9 = izf.A05;
                                            EnumC131556Ha enumC131556Ha2 = j8q9.A02.A06.A05;
                                            if (enumC131556Ha2 == null) {
                                                return false;
                                            }
                                            if (enumC131556Ha2.drawableResId == -1 && enumC131556Ha2.recordDrawableResId == -1) {
                                                return false;
                                            }
                                            CircularArtPickerView circularArtPickerView = j8q2.A00.A11.A0V;
                                            if (circularArtPickerView == null || (view = circularArtPickerView.A02) == null || (baseItem = (BaseItem) view.getTag(R.id._name_removed__res_0x7f0b0ed9)) == null || baseItem.A01() <= 0) {
                                                return true;
                                            }
                                            KDA kda2 = j8q9.A02;
                                            return kda2.A0B.A0F || kda2.A06.A05 == EnumC131556Ha.A06;
                                        }
                                        if (this instanceof IZ5) {
                                            if (c6hz == C6HZ.A02) {
                                                EnumC39799Iv6 enumC39799Iv65 = jzm.A00;
                                                EnumC39799Iv6[] enumC39799Iv6Arr3 = {EnumC39799Iv6.A02, EnumC39799Iv6.A03, EnumC39799Iv6.A04};
                                                int i3 = 0;
                                                while (true) {
                                                    if (enumC39799Iv65 != enumC39799Iv6Arr3[i3]) {
                                                        i3++;
                                                        if (i3 >= 3) {
                                                            break;
                                                        }
                                                    } else {
                                                        z = true;
                                                        if (!A0P()) {
                                                            break;
                                                        }
                                                    }
                                                }
                                                z = false;
                                                if (c6hz == C6HZ.A06 || jzm.A03) {
                                                    zA03 = false;
                                                    boolean z6 = jzm.A01 == EnumC39851Ivw.A0F || (jzm.A04 && this.A05.A02.A06.A05 != EnumC131556Ha.A06);
                                                    if (!z && !this.A05.A02.A0B.A0F && !z6) {
                                                        return true;
                                                    }
                                                    zEquals = false;
                                                } else {
                                                    zA03 = true;
                                                    if (!AbstractC061004r.A0I(jzm.A01, new EnumC39851Ivw[]{EnumC39851Ivw.A0B, EnumC39851Ivw.A03, EnumC39851Ivw.A0I})) {
                                                    }
                                                    if (jzm.A01 == EnumC39851Ivw.A0F) {
                                                        if (!z) {
                                                        }
                                                        zEquals = false;
                                                    }
                                                }
                                            } else {
                                                z = false;
                                                if (c6hz == C6HZ.A06) {
                                                    zA03 = false;
                                                    if (jzm.A01 == EnumC39851Ivw.A0F) {
                                                    }
                                                }
                                            }
                                        } else {
                                            if (this instanceof IZK) {
                                                return false;
                                            }
                                            if (this instanceof IZL) {
                                                IZL izl = (IZL) this;
                                                if (((AbstractC41979JtA) izl).A06 != c6hz) {
                                                    return false;
                                                }
                                                Integer num5 = C0RG.A0C;
                                                J8Q j8q10 = ((AbstractC41979JtA) izl).A05;
                                                if ((num5 == j8q10.A02.A0Q.A0S && ((threadKey = j8q10.A01.A0B.A05) == null || !((C131626Ho) izl.A03.get()).A01(izl.A01, threadKey))) || izl.A0O() || izl.A0Q()) {
                                                    return false;
                                                }
                                                if (!C6HV.A00.A09(j8q10.A01.A0A) || !JZM.A00(jzm)) {
                                                    return false;
                                                }
                                            } else if (this instanceof IZO) {
                                                IZO izo = (IZO) this;
                                                C81553qT c81553qT = (C81553qT) izo.A09.get();
                                                FbUserSession fbUserSession4 = izo.A00;
                                                boolean zA002 = c81553qT.A00(fbUserSession4);
                                                zEquals = false;
                                                if (zA002 && (c6hz3 = ((AbstractC41979JtA) izo).A06) == c6hz && !izo.A0O() && !izo.A0Q() && ((C34331dm) izo.A02.get()).A03(fbUserSession4, 12) && izo.A0B.A0Q.A00 != 6 && !AbstractC061004r.A0I(jzm.A01, new EnumC39851Ivw[]{EnumC39851Ivw.A06, EnumC39851Ivw.A09, EnumC39851Ivw.A08, EnumC39851Ivw.A0A, EnumC39851Ivw.A0C, EnumC39851Ivw.A0D, EnumC39851Ivw.A0Q, EnumC39851Ivw.A0G, EnumC39851Ivw.A0M, EnumC39851Ivw.A02, EnumC39851Ivw.A0L, EnumC39851Ivw.A0K, EnumC39851Ivw.A0S, EnumC39851Ivw.A0T, EnumC39851Ivw.A0J})) {
                                                    if (c6hz3 == C6HZ.A06) {
                                                        boolean z7 = jzm.A03;
                                                        if (JZM.A00(jzm) || z7) {
                                                            J8Q j8q11 = ((AbstractC41979JtA) izo).A05;
                                                            C6HV c6hv7 = j8q11.A01.A0A;
                                                            C6HW c6hw = C6HV.A00;
                                                            if (c6hw.A09(c6hv7)) {
                                                                boolean z8 = c6hv7 != C6HV.A0B;
                                                                if (c6hv7 == C6HV.A0B && jzm.A03) {
                                                                    C42349K4c c42349K4c = j8q11.A00;
                                                                    MontageComposerFragment montageComposerFragment3 = c42349K4c.A1D;
                                                                    if (montageComposerFragment3.A0B.A04 != null) {
                                                                        c42349K4c.A0S.get();
                                                                        zA03 = true;
                                                                        if (!C2A7.A0B(c42349K4c.A06, montageComposerFragment3.A0B.A04)) {
                                                                        }
                                                                        return !c6hw.A08(j8q11.A01.A0A) ? true : true;
                                                                    }
                                                                } else {
                                                                    zA03 = false;
                                                                    if (!c6hw.A08(j8q11.A01.A0A) || z8) {
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            } else if (this instanceof IZ6) {
                                                IZ6 iz6 = (IZ6) this;
                                                C0M4 c0m43 = iz6.A03;
                                                c0m43.get();
                                                FbUserSession fbUserSession5 = iz6.A01;
                                                zEquals = false;
                                                if (C18N.A1X(C1CO.A05(fbUserSession5), 72341783434043075L) && (c6hz2 = iz6.A06) == c6hz && iz6.A08() != EnumC39741IuA.A03 && !iz6.A0O()) {
                                                    boolean zA0I5 = AbstractC061004r.A0I(jzm.A01, new EnumC39851Ivw[]{EnumC39851Ivw.A06, EnumC39851Ivw.A09, EnumC39851Ivw.A08, EnumC39851Ivw.A0C, EnumC39851Ivw.A0D, EnumC39851Ivw.A0A, EnumC39851Ivw.A0Q, EnumC39851Ivw.A0G, EnumC39851Ivw.A0M, EnumC39851Ivw.A02, EnumC39851Ivw.A0L, EnumC39851Ivw.A0K, EnumC39851Ivw.A0S, EnumC39851Ivw.A0N, EnumC39851Ivw.A05, EnumC39851Ivw.A0T, EnumC39851Ivw.A0J, EnumC39851Ivw.A0R, EnumC39851Ivw.A0P});
                                                    if (c6hz2 == C6HZ.A06) {
                                                        boolean z9 = jzm.A03;
                                                        if (!JZM.A00(jzm)) {
                                                            boolean z10 = z9;
                                                            boolean zA032 = C6HW.A03(iz6.A05.A01.A0A);
                                                            if (((G9a) c0m43.get()).A00.A02) {
                                                                c0m43.get();
                                                                zA03 = C18N.A1X(AbstractC93734aB.A0o(fbUserSession5, 0), 72341783434108612L);
                                                                if (z10 && !zA0I5 && zA032) {
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            } else if (this instanceof C38778IYy) {
                                                J8Q j8q12 = this.A05;
                                                if (!j8q12.A00().A01 || c6hz != C6HZ.A04) {
                                                    boolean zA0O = A0O();
                                                    C6HZ c6hz8 = this.A06;
                                                    C6HV c6hv8 = j8q12.A01.A0A;
                                                    zEquals = false;
                                                    if (c6hz8 == c6hz && !zA0O) {
                                                        boolean zA0I6 = AbstractC061004r.A0I(jzm.A01, new EnumC39851Ivw[]{EnumC39851Ivw.A06, EnumC39851Ivw.A09, EnumC39851Ivw.A08, EnumC39851Ivw.A0C, EnumC39851Ivw.A0D, EnumC39851Ivw.A0A, EnumC39851Ivw.A0Q, EnumC39851Ivw.A0G, EnumC39851Ivw.A0M, EnumC39851Ivw.A02, EnumC39851Ivw.A0L, EnumC39851Ivw.A0K, EnumC39851Ivw.A0S, EnumC39851Ivw.A0N, EnumC39851Ivw.A05, EnumC39851Ivw.A0T, EnumC39851Ivw.A0J, EnumC39851Ivw.A0R, EnumC39851Ivw.A0P, EnumC39851Ivw.A0E});
                                                        if (c6hz8 == C6HZ.A06) {
                                                            boolean z11 = jzm.A03;
                                                            if (!JZM.A00(jzm)) {
                                                                boolean z12 = z11;
                                                                zA03 = C6HW.A03(c6hv8);
                                                                if (z12 && !zA0I6) {
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            } else if (this instanceof IZ4) {
                                                IZ4 iz4 = (IZ4) this;
                                                C24750yX.A0G(jzm, 1);
                                                zEquals = false;
                                                if (AbstractC061004r.A0I(jzm.A01, new EnumC39851Ivw[]{EnumC39851Ivw.A0I}) && jzm.A00 != new EnumC39799Iv6[]{EnumC39799Iv6.A02}[0]) {
                                                    return ((J7G) C273418w.A0D(iz4.A01)).A00(iz4.A00, iz4.A03);
                                                }
                                            } else {
                                                if (this instanceof IZB) {
                                                    return C18O.A1W(c6hz, C6HZ.A02);
                                                }
                                                if (this instanceof IZJ) {
                                                    if (c6hz != this.A06 || jzm.A00 == EnumC39799Iv6.A05) {
                                                        return false;
                                                    }
                                                    EnumC39851Ivw enumC39851Ivw13 = jzm.A01;
                                                    if (enumC39851Ivw13 == EnumC39851Ivw.A0Q) {
                                                        zA0I = true;
                                                        if (this.A05.A00.A11.A0n.A00 <= 1) {
                                                            zA0I = false;
                                                        }
                                                    } else {
                                                        zA0I = AbstractC061004r.A0I(enumC39851Ivw13, new EnumC39851Ivw[]{EnumC39851Ivw.A0G, EnumC39851Ivw.A06, EnumC39851Ivw.A09, EnumC39851Ivw.A08, EnumC39851Ivw.A0C, EnumC39851Ivw.A0D, EnumC39851Ivw.A0M, EnumC39851Ivw.A02, EnumC39851Ivw.A0L, EnumC39851Ivw.A0K, EnumC39851Ivw.A0S, EnumC39851Ivw.A0T});
                                                    }
                                                    return !zA0I;
                                                }
                                                IZ7 iz7 = (IZ7) this;
                                                if (c6hz != C6HZ.A02 || !iz7.A0P() || (j8q = iz7.A02) == null || !j8q.A00.A1f || iz7.A08() != EnumC39741IuA.A02 || jzm.A00 == EnumC39799Iv6.A05 || !AbstractC41100Jc9.A01(jzm.A01)) {
                                                    return false;
                                                }
                                                KDA kda3 = ((AbstractC41979JtA) iz7).A05.A02;
                                                if (kda3.A0B.A0F || kda3.A06.A05 != EnumC131556Ha.A09) {
                                                    return false;
                                                }
                                                boolean z13 = iz7.A05;
                                                zEquals = true;
                                                if (z13) {
                                                    return false;
                                                }
                                            }
                                        }
                                        if (zA03) {
                                        }
                                    }
                                    zEquals2 = jzm.A01.equals(EnumC39851Ivw.A0I);
                                }
                            }
                        }
                    }
                    return !AbstractC061004r.A0I(jzm.A01, new EnumC39851Ivw[]{EnumC39851Ivw.A0T});
                }
                zEquals = false;
                if (this.A06 == c6hz && A08() != EnumC39741IuA.A03 && AbstractC061004r.A0I(jzm.A01, new EnumC39851Ivw[]{EnumC39851Ivw.A06, EnumC39851Ivw.A09, EnumC39851Ivw.A08, EnumC39851Ivw.A0A, EnumC39851Ivw.A0Q, EnumC39851Ivw.A0G, EnumC39851Ivw.A0C, EnumC39851Ivw.A0T, EnumC39851Ivw.A0M, EnumC39851Ivw.A02, EnumC39851Ivw.A0L, EnumC39851Ivw.A0K, EnumC39851Ivw.A0N, EnumC39851Ivw.A05, EnumC39851Ivw.A0J, EnumC39851Ivw.A0E})) {
                    return !EnumC39799Iv6.A02.equals(jzm.A00);
                }
            }
            zEquals = true;
            if (zEquals2) {
                break;
            }
        }
        return zEquals;
    }

    public AbstractC41979JtA(ViewGroup viewGroup, J8Q j8q, C6HZ c6hz, JEJ jej, boolean z) {
        C18P.A1I(viewGroup, j8q);
        this.A05 = j8q;
        this.A06 = c6hz;
        this.A04 = viewGroup;
        this.A07 = jej;
        this.A03 = z;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbstractC41979JtA(ViewGroup viewGroup, J8Q j8q, C6HZ c6hz, JEJ jej) {
        this(viewGroup, j8q, c6hz, jej, false);
        C18P.A1I(viewGroup, j8q);
    }
}
