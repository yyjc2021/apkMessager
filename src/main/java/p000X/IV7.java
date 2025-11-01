package p000X;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoDataSource;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.facebook.video.player.RichVideoPlayer;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IV7 extends AbstractC63432tz {
    public static final View.OnClickListener A0E = K03.A00;
    public static final C6I3 A0F = C6I3.A0F;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public View.OnClickListener A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C6I3 A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public PlayerOrigin A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC22177Ah5 A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC44468KxA A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC22232AiA A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C6J9 A06;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public AbstractC131886Ir A07;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC44473KxF A08;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC22209Ahk A09;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A0A;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0B;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0C;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0D;

    public IV7() {
        super("VideoPlayerComponent");
        this.A00 = A0E;
        this.A01 = A0F;
    }

    @Override // p000X.AbstractC63432tz
    public void A0r(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, C44301x5 c44301x5, C49852Hm c49852Hm, int i, int i2) {
        InterfaceC22177Ah5 interfaceC22177Ah5 = this.A03;
        C18P.A1K(c44301x5, interfaceC22177Ah5);
        interfaceC22177Ah5.CDq(c44301x5, i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:140:0x00b0 A[Catch: all -> 0x02c1, DONT_GENERATE, TryCatch #1 {all -> 0x02c1, blocks: (B:129:0x0077, B:131:0x0089, B:133:0x0093, B:135:0x0099, B:137:0x009f, B:138:0x00a7, B:139:0x00af, B:140:0x00b0), top: B:224:0x0077, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x00b2  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0s(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        AbstractC39108Igg abstractC39108IggALe;
        int i;
        C6IC c6ic;
        C39181Ii5 c39181Ii5 = (C39181Ii5) obj;
        PlayerOrigin playerOrigin = this.A02;
        C6J9 c6j9 = this.A06;
        InterfaceC22209Ahk interfaceC22209Ahk = this.A09;
        InterfaceC44468KxA interfaceC44468KxA = this.A04;
        View.OnClickListener onClickListener = this.A00;
        InterfaceC44473KxF interfaceC44473KxF = this.A08;
        boolean z = this.A0B;
        InterfaceC22232AiA interfaceC22232AiA = this.A05;
        C6I3 c6i3 = this.A01;
        boolean z2 = this.A0D;
        boolean z3 = this.A0C;
        AbstractC131886Ir abstractC131886Ir = this.A07;
        boolean zA0Q = C24750yX.A0Q(0, c41681s6, c39181Ii5);
        AbstractC22363AkO.A0u(3, c6j9, interfaceC22209Ahk, interfaceC44468KxA, onClickListener);
        C24750yX.A0G(c6i3, 10);
        Context contextA00 = C41681s6.A00(c41681s6);
        JS9 js9 = (JS9) C28231Dh.A01(contextA00, 115046);
        RichVideoPlayer richVideoPlayer = c39181Ii5.A01;
        int iA04 = AbstractC93754aD.A04(richVideoPlayer, js9, 0);
        C02M.A05("VideoPlayerComponentSpec.handlePlugins", 553626877);
        try {
            HWV hwv = richVideoPlayer.A06;
            AbstractC39108Igg abstractC39108Igg = hwv != null ? hwv.A01 : null;
            if (z2 || abstractC39108Igg == null || !C24750yX.areEqual(abstractC39108Igg.getClass(), interfaceC44468KxA.B6S())) {
                richVideoPlayer.hashCode();
                synchronized (js9) {
                    try {
                        JWJ jwjA00 = JS9.A00(js9, interfaceC44468KxA.B6S());
                        C1P1 c1p1 = jwjA00.A01;
                        if (!c1p1.A05()) {
                            String strA03 = c6j9.A03();
                            if (strA03.length() != 0) {
                                abstractC39108IggALe = JWJ.A00(jwjA00, strA03, zA0Q);
                                if (abstractC39108IggALe == null) {
                                }
                                AbstractC18990nK.A00(abstractC39108IggALe);
                                jwjA00.hashCode();
                                synchronized (jwjA00.A01) {
                                }
                            } else {
                                abstractC39108IggALe = null;
                            }
                            if (!c1p1.A05()) {
                                abstractC39108IggALe = ((C40169J3i) c1p1.A01()).A00;
                            }
                            AbstractC18990nK.A00(abstractC39108IggALe);
                            jwjA00.hashCode();
                            synchronized (jwjA00.A01) {
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (abstractC39108IggALe == null) {
                    abstractC39108IggALe = interfaceC44468KxA.ALe();
                }
                AbstractC39108Igg.A02(richVideoPlayer, abstractC39108IggALe, c6j9, null, zA0Q);
                C6J9 c6j92 = richVideoPlayer.A08;
                synchronized (js9) {
                    if (abstractC39108Igg != null) {
                        try {
                            JS9.A00(js9, abstractC39108Igg.getClass()).A01(abstractC39108Igg, c6j92);
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
                i = 2059907564;
            } else {
                i = -384826408;
            }
            C02M.A00(i);
            richVideoPlayer.A07 = interfaceC22232AiA;
            richVideoPlayer.A0K(c6i3);
            if (playerOrigin != null) {
                richVideoPlayer.A0O(playerOrigin);
            }
            interfaceC22209Ahk.Brl(richVideoPlayer);
            C6J9 c6j93 = richVideoPlayer.A08;
            String strA032 = c6j93 != null ? c6j93.A03() : "";
            C24750yX.A0F(strA032);
            String strA033 = c6j9.A03();
            C24750yX.A0F(strA033);
            boolean zAreEqual = C24750yX.areEqual(strA032, strA033);
            richVideoPlayer.A0P(c6j9);
            if (!zAreEqual) {
                richVideoPlayer.D1c(EnumC105054wK.A24, false);
            }
            c39181Ii5.A04 = z3;
            C24750yX.A0B(c6j9.A01);
            if (z) {
                if (c39181Ii5.A02 == null) {
                    Context context = c39181Ii5.A00;
                    RichVideoPlayer richVideoPlayer2 = c39181Ii5.A01;
                    C24750yX.A0G(context, zA0Q ? 1 : 0);
                    C24750yX.A0G(richVideoPlayer2, iA04);
                    C39183Ii8 c39183Ii8 = new C39183Ii8(context);
                    c39183Ii8.A0A = richVideoPlayer2;
                    c39183Ii8.A08 = C273318u.A00(49282);
                    c39183Ii8.A00 = -1.0f;
                    c39183Ii8.A01 = -1.0f;
                    c39183Ii8.setId(C8AS.A00);
                    c39183Ii8.A0T(C01932._name_removed__res_0x7f1e0249);
                    c39183Ii8.A07 = AbstractC36435HSq.A0k(c39183Ii8, R.id._name_removed__res_0x7f0b1842);
                    ColorDrawable colorDrawableA06 = AbstractC22352AkD.A06(AbstractC22353AkE.A03(context, EnumC41571rt.A0X));
                    c39183Ii8.A05 = colorDrawableA06;
                    colorDrawableA06.setAlpha(0);
                    c39183Ii8.setBackground(colorDrawableA06);
                    C39048IfK c39048IfK = new C39048IfK(c39183Ii8);
                    c39183Ii8.A0B = c39048IfK;
                    C113475Ty c113475TyA0a = AbstractC36439HSu.A0a(c39183Ii8.A08);
                    c113475TyA0a.A09(C865641e.A03(300.2d, 35.0d));
                    c113475TyA0a.A0A(c39048IfK);
                    c39183Ii8.A09 = c113475TyA0a;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c39181Ii5.A02 = c39183Ii8;
                    if (!c39181Ii5.A04) {
                        c39181Ii5.addView(c39183Ii8);
                    } else if (c39181Ii5.getRootView().findViewById(android.R.id.content) != null) {
                        View viewFindViewById = c39181Ii5.getRootView().findViewById(android.R.id.content);
                        C24750yX.A0K(viewFindViewById, "null cannot be cast to non-null type android.view.ViewGroup");
                        ((ViewGroup) viewFindViewById).addView(c39181Ii5.A02);
                    }
                    int[] iArr = new int[iA04];
                    richVideoPlayer2.getLocationInWindow(iArr);
                    int i2 = iArr[0];
                    int i3 = iArr[zA0Q ? 1 : 0];
                    if (richVideoPlayer2.getParent() != c39181Ii5.A02) {
                        FrameLayout.LayoutParams layoutParams = c39181Ii5.A04 ? new FrameLayout.LayoutParams(richVideoPlayer2.getWidth(), richVideoPlayer2.getHeight()) : new FrameLayout.LayoutParams(-1, -1);
                        C39183Ii8 c39183Ii82 = c39181Ii5.A02;
                        if (c39183Ii82 != null) {
                            c39183Ii82.A0U(richVideoPlayer2, layoutParams);
                        }
                    }
                    C39183Ii8 c39183Ii83 = c39181Ii5.A02;
                    if (c39183Ii83 != null) {
                        c39183Ii83.A0C = c39181Ii5.A03;
                        c39183Ii83.setOnClickListener(K04.A00);
                    }
                    if (!richVideoPlayer2.isPlaying()) {
                        richVideoPlayer2.ChJ(EnumC105054wK.A2g);
                    }
                    boolean z4 = c39181Ii5.A04;
                    C39183Ii8 c39183Ii84 = c39181Ii5.A02;
                    if (z4) {
                        if (c39183Ii84 != null) {
                            float f = i2;
                            float f2 = i3;
                            View viewA0G = AbstractC22353AkE.A0G(c39183Ii84.getRootView(), android.R.id.content);
                            int[] iArr2 = new int[iA04];
                            viewA0G.getLocationOnScreen(iArr2);
                            c39183Ii84.A04 = iArr2[zA0Q ? 1 : 0] + viewA0G.getPaddingTop();
                            RichVideoPlayer richVideoPlayer3 = c39183Ii84.A0A;
                            c39183Ii84.A02 = richVideoPlayer3.getHeight();
                            c39183Ii84.A03 = richVideoPlayer3.getWidth();
                            c39183Ii84.A00 = f;
                            c39183Ii84.A01 = f2;
                            richVideoPlayer3.setX(f);
                            richVideoPlayer3.setY(f2 - c39183Ii84.A04);
                            c39183Ii84.A09.A04();
                            ImageView imageView = c39183Ii84.A07;
                            imageView.setOnClickListener(onClickListener);
                            imageView.setVisibility(0);
                            imageView.sendAccessibilityEvent(8);
                        }
                    } else if (c39183Ii84 != null) {
                        c39183Ii84.A05.mutate().setAlpha(255);
                        ImageView imageView2 = c39183Ii84.A07;
                        imageView2.setOnClickListener(onClickListener);
                        imageView2.setVisibility(0);
                        imageView2.sendAccessibilityEvent(8);
                    }
                }
                C39183Ii8 c39183Ii85 = c39181Ii5.A02;
                if (c39183Ii85 != null) {
                    c39183Ii85.A06 = onClickListener;
                }
            } else {
                C39183Ii8 c39183Ii86 = c39181Ii5.A02;
                if (c39183Ii86 != null) {
                    if (c39181Ii5.A04) {
                        int[] iArr3 = new int[iA04];
                        c39181Ii5.getLocationInWindow(iArr3);
                        int i4 = iArr3[0];
                        int i5 = iArr3[zA0Q ? 1 : 0];
                        C39183Ii8 c39183Ii87 = c39181Ii5.A02;
                        if (c39183Ii87 != null) {
                            c39183Ii87.A0B.A00 = false;
                            c39183Ii87.A00 = i4;
                            c39183Ii87.A01 = i5;
                            c39183Ii87.A07.setVisibility(4);
                            c39183Ii87.A09.A07(0.0d);
                        }
                    } else {
                        c39183Ii86.A05.mutate().setAlpha(0);
                        c39183Ii86.A07.setVisibility(4);
                        C39183Ii8.A00(c39183Ii86);
                    }
                }
            }
            if (interfaceC44473KxF != null) {
                richVideoPlayer.setOnTouchListener(new ViewOnTouchListenerC42246K0d(interfaceC44473KxF, c39181Ii5, zA0Q ? 1 : 0));
                if (AbstractC879047q.A01(contextA00, zA0Q)) {
                    K0A.A02(richVideoPlayer, c39181Ii5, interfaceC44473KxF, 82);
                }
            }
            if (abstractC131886Ir == null || (c6ic = richVideoPlayer.A0B) == null) {
                return;
            }
            c6ic.Cm7(abstractC131886Ir);
        } catch (Throwable th3) {
            C02M.A00(1537135839);
            throw th3;
        }
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        AbstractC39108Igg abstractC39108IggALe;
        int i;
        PlayerOrigin playerOrigin = this.A02;
        C6J9 c6j9 = this.A06;
        InterfaceC44468KxA interfaceC44468KxA = this.A04;
        AbstractC93754aD.A1L(c41681s6, c6j9);
        JS9 js9 = (JS9) AbstractC22356AkH.A0m(c41681s6, 115046);
        boolean zA1W = C18O.A1W(AbstractC36437HSs.A15(), Thread.currentThread());
        C02M.A05("VideoPlayerComponentSpec.onPrepare", 21247059);
        if (interfaceC44468KxA != null) {
            try {
                synchronized (js9) {
                    C02M.A05("RichVideoPlayerPluginSelectorsPoolManager.maybePreallocatePluginSelector", -1495813878);
                    try {
                        JWJ jwjA00 = JS9.A00(js9, interfaceC44468KxA.B6S());
                        abstractC39108IggALe = null;
                        if (jwjA00.A01.A00() >= jwjA00.A00 || JWJ.A00(jwjA00, c6j9.A03(), false) != null) {
                            i = -188910668;
                        } else {
                            abstractC39108IggALe = interfaceC44468KxA.ALe();
                            jwjA00.A01(abstractC39108IggALe, c6j9);
                            i = 1143238633;
                        }
                        C02M.A00(i);
                    } catch (Throwable th) {
                        C02M.A00(832397750);
                        throw th;
                    }
                }
                if (abstractC39108IggALe != null) {
                    boolean z = !zA1W;
                    if (playerOrigin != null) {
                        abstractC39108IggALe.A03 = playerOrigin;
                    }
                    AbstractC39108Igg.A01(playerOrigin, abstractC39108IggALe, c6j9, z, true);
                }
            } catch (Throwable th2) {
                C02M.A00(2077925296);
                throw th2;
            }
        }
        C02M.A00(1801852229);
    }

    @Override // p000X.AbstractC63432tz
    public void A0v(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        InterfaceC22209Ahk interfaceC22209Ahk = this.A09;
        C24750yX.A0G(interfaceC22209Ahk, 2);
        interfaceC22209Ahk.Cc3();
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                IV7 iv7 = (IV7) c1gb;
                String str = this.A0A;
                String str2 = iv7.A0A;
                if (str != null) {
                    if (str.equals(str2)) {
                    }
                } else if (str2 != null) {
                    return false;
                }
                if (this.A0B == iv7.A0B) {
                    InterfaceC22177Ah5 interfaceC22177Ah5 = this.A03;
                    InterfaceC22177Ah5 interfaceC22177Ah52 = iv7.A03;
                    if (interfaceC22177Ah5 != null) {
                        if (!interfaceC22177Ah5.equals(interfaceC22177Ah52)) {
                            return false;
                        }
                    } else if (interfaceC22177Ah52 != null) {
                        return false;
                    }
                    View.OnClickListener onClickListener = this.A00;
                    View.OnClickListener onClickListener2 = iv7.A00;
                    if (onClickListener != null) {
                        if (!onClickListener.equals(onClickListener2)) {
                            return false;
                        }
                    } else if (onClickListener2 != null) {
                        return false;
                    }
                    PlayerOrigin playerOrigin = this.A02;
                    PlayerOrigin playerOrigin2 = iv7.A02;
                    if (playerOrigin != null) {
                        if (!playerOrigin.equals(playerOrigin2)) {
                            return false;
                        }
                    } else if (playerOrigin2 != null) {
                        return false;
                    }
                    AbstractC131886Ir abstractC131886Ir = this.A07;
                    AbstractC131886Ir abstractC131886Ir2 = iv7.A07;
                    if (abstractC131886Ir != null) {
                        if (!abstractC131886Ir.equals(abstractC131886Ir2)) {
                            return false;
                        }
                    } else if (abstractC131886Ir2 != null) {
                        return false;
                    }
                    C6I3 c6i3 = this.A01;
                    C6I3 c6i32 = iv7.A01;
                    if (c6i3 != null) {
                        if (!c6i3.equals(c6i32)) {
                            return false;
                        }
                    } else if (c6i32 != null) {
                        return false;
                    }
                    InterfaceC44468KxA interfaceC44468KxA = this.A04;
                    InterfaceC44468KxA interfaceC44468KxA2 = iv7.A04;
                    if (interfaceC44468KxA != null) {
                        if (!interfaceC44468KxA.equals(interfaceC44468KxA2)) {
                            return false;
                        }
                    } else if (interfaceC44468KxA2 != null) {
                        return false;
                    }
                    InterfaceC22232AiA interfaceC22232AiA = this.A05;
                    InterfaceC22232AiA interfaceC22232AiA2 = iv7.A05;
                    if (interfaceC22232AiA != null) {
                        if (!interfaceC22232AiA.equals(interfaceC22232AiA2)) {
                            return false;
                        }
                    } else if (interfaceC22232AiA2 != null) {
                        return false;
                    }
                    C6J9 c6j9 = this.A06;
                    C6J9 c6j92 = iv7.A06;
                    if (c6j9 != null) {
                        if (!c6j9.equals(c6j92)) {
                            return false;
                        }
                    } else if (c6j92 != null) {
                        return false;
                    }
                    if (this.A0C == iv7.A0C && this.A0D == iv7.A0D) {
                        InterfaceC22209Ahk interfaceC22209Ahk = this.A09;
                        InterfaceC22209Ahk interfaceC22209Ahk2 = iv7.A09;
                        if (interfaceC22209Ahk != null) {
                            if (!interfaceC22209Ahk.equals(interfaceC22209Ahk2)) {
                                return false;
                            }
                        } else if (interfaceC22209Ahk2 != null) {
                            return false;
                        }
                        InterfaceC44473KxF interfaceC44473KxF = this.A08;
                        InterfaceC44473KxF interfaceC44473KxF2 = iv7.A08;
                        if (interfaceC44473KxF != null) {
                            if (!interfaceC44473KxF.equals(interfaceC44473KxF2)) {
                                return false;
                            }
                        } else if (interfaceC44473KxF2 != null) {
                            return false;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.C1GB
    public boolean canMeasure() {
        return true;
    }

    @Override // p000X.C1GB
    public EnumC472725y getMountType() {
        return EnumC472725y.VIEW;
    }

    @Override // p000X.C1GB
    public boolean implementsShouldUpdate() {
        return true;
    }

    @Override // p000X.C1GB
    public boolean isPureRender() {
        return true;
    }

    @Override // p000X.C1GB
    public Object onCreateMountContent(Context context) {
        C24750yX.A0G(context, 0);
        C39181Ii5 c39181Ii5 = new C39181Ii5(context);
        c39181Ii5.A03 = new C40700JOs(c39181Ii5);
        c39181Ii5.A0T(C01932._name_removed__res_0x7f1e07ee);
        c39181Ii5.A00 = context;
        c39181Ii5.A01 = (RichVideoPlayer) AbstractC07540Bh.A02(c39181Ii5, R.id._name_removed__res_0x7f0b1841);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c39181Ii5;
    }

    @Override // p000X.C1GB
    public boolean shouldUpdate(C1GB c1gb, AbstractC64162vT abstractC64162vT, C1GB c1gb2, AbstractC64162vT abstractC64162vT2) {
        VideoPlayerParams videoPlayerParams;
        VideoPlayerParams videoPlayerParams2;
        IV7 iv7 = (IV7) c1gb;
        IV7 iv72 = (IV7) c1gb2;
        String str = iv7 == null ? null : iv7.A0A;
        String str2 = iv72 == null ? null : iv72.A0A;
        C6J9 c6j9 = iv7 == null ? null : iv7.A06;
        C6J9 c6j92 = iv72 != null ? iv72.A06 : null;
        VideoDataSource videoDataSource = null;
        VideoDataSource videoDataSource2 = (c6j9 == null || (videoPlayerParams2 = c6j9.A03) == null) ? null : videoPlayerParams2.A0a;
        if (c6j92 != null && (videoPlayerParams = c6j92.A03) != null) {
            videoDataSource = videoPlayerParams.A0a;
        }
        return ((videoDataSource2 != null || videoDataSource != null) && C24750yX.areEqual(videoDataSource2, videoDataSource) && C24750yX.areEqual(str2, str)) ? false : true;
    }
}
