package p000X;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01903;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.EOp, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30465EOp extends C4K7 {
    public TS8 A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C205989pt A04;
    public C199499bo A05;
    public UBW A06;
    public UBW A07;
    public UBW A08;
    public UBW A09;
    public UBW A0A;
    public C0K4 A0B;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x047f  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0481  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x04a7  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02e7  */
    @Override // p000X.C4K7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void Bro(C44C c44c, int i) throws Resources.NotFoundException {
        FbUserSession fbUserSession;
        String strA06;
        Resources resources;
        int i2;
        Object[] objArr;
        String strA09;
        List list;
        ImmutableList immutableListA0d;
        Resources resources2;
        int i3;
        InterfaceC162277iT interfaceC162277iTA01;
        EnumC34141dR enumC34141dR;
        C2JK c2jk;
        Resources resources3;
        int i4;
        String strA11;
        C34168GAj c34168GAj;
        C41681s6 c41681s6;
        C1GB c1gbA00;
        C57A c57aA01;
        String str;
        C31983Ewn c31983Ewn;
        Drawable drawableA05;
        C5D0 c5d0A00;
        Resources resourcesA08;
        C45801zo c45801zo;
        C36562HYp c36562HYp;
        C36562HYp c36562HYp2;
        C45761zk c45761zkA0D;
        EnumC34131dQ enumC34131dQ;
        C31983Ewn c31983Ewn2;
        int i5;
        MigColorScheme migColorSchemeA0o;
        String strA0l;
        int i6;
        View.OnClickListener onClickListenerA00;
        View.OnClickListener onClickListener;
        C24750yX.A0G(c44c, 0);
        InterfaceC21876Abv interfaceC21876Abv = (InterfaceC21876Abv) this.A00.A02.get(i);
        if (interfaceC21876Abv instanceof C35270GpD) {
            View view = c44c.A0I;
            C24750yX.A0K(view, "null cannot be cast to non-null type com.facebook.messaging.rtc.incall.impl.active.drawer.plugins.roster.sectionheader.RosterSheetSectionHeaderView");
            C31982Ewm c31982Ewm = (C31982Ewm) view;
            C35270GpD c35270GpD = (C35270GpD) interfaceC21876Abv;
            boolean zA0Q = C24750yX.A0Q(0, this.A01, c35270GpD);
            int i7 = c35270GpD.A00;
            if (i7 != 0) {
                i5 = 0;
                C273418w.A0G(c31982Ewm.A01);
                C41681s6 c41681s62 = ((LithoView) c31982Ewm).A0A;
                C24750yX.A0C(c41681s62);
                InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A04;
                C24750yX.A0D(interfaceC90634Ku);
                migColorSchemeA0o = AbstractC165627oS.A0o(c31982Ewm.A00);
                boolean z = c35270GpD.A04;
                int i8 = c35270GpD.A02;
                switch (i7) {
                    case 4:
                    case 6:
                        strA0l = AbstractC93744aC.A0l(c31982Ewm.getResources(), String.valueOf(c35270GpD.A01), i8);
                        break;
                    case 5:
                    default:
                        strA0l = c31982Ewm.getResources().getString(i8);
                        break;
                }
                C24750yX.A0C(strA0l);
                String strA05 = C31982Ewm.A05(c31982Ewm, i5);
                FbUserSession fbUserSessionA01 = AbstractC175878It.A01(c31982Ewm, "RosterSheetSectionHeaderView");
                if (i5 != zA0Q) {
                    i6 = 121;
                } else if (i5 == 2) {
                    onClickListenerA00 = new A8B(fbUserSessionA01, 34);
                    onClickListener = onClickListenerA00;
                    String strA052 = C31982Ewm.A05(c31982Ewm, i5);
                    if (migColorSchemeA0o != null) {
                    }
                } else if (i5 != 3) {
                    onClickListener = null;
                    String strA0522 = C31982Ewm.A05(c31982Ewm, i5);
                    if (migColorSchemeA0o != null) {
                        throw AnonymousClass001.A0O();
                    }
                    c1gbA00 = C1086158i.A00(c41681s62, new C1086258j(onClickListener, null, interfaceC90634Ku, null, migColorSchemeA0o, strA0l, strA05, null, strA0522, zA0Q ? 1 : 0, 0L, z));
                    c31983Ewn2 = c31982Ewm;
                } else {
                    i6 = 122;
                }
                onClickListenerA00 = ViewOnClickListenerC34510Gai.A00(fbUserSessionA01, i6);
                onClickListener = onClickListenerA00;
                String strA05222 = C31982Ewm.A05(c31982Ewm, i5);
                if (migColorSchemeA0o != null) {
                }
            } else {
                if (c35270GpD.A06 || !c35270GpD.A03) {
                    i5 = 2;
                    if (!c35270GpD.A07) {
                    }
                } else {
                    i5 = !c35270GpD.A05 ? 1 : 0;
                }
                C273418w.A0G(c31982Ewm.A01);
                C41681s6 c41681s622 = ((LithoView) c31982Ewm).A0A;
                C24750yX.A0C(c41681s622);
                InterfaceC90634Ku interfaceC90634Ku2 = AbstractC43861wL.A04;
                C24750yX.A0D(interfaceC90634Ku2);
                migColorSchemeA0o = AbstractC165627oS.A0o(c31982Ewm.A00);
                boolean z2 = c35270GpD.A04;
                int i82 = c35270GpD.A02;
                switch (i7) {
                }
                C24750yX.A0C(strA0l);
                String strA053 = C31982Ewm.A05(c31982Ewm, i5);
                FbUserSession fbUserSessionA012 = AbstractC175878It.A01(c31982Ewm, "RosterSheetSectionHeaderView");
                if (i5 != zA0Q) {
                }
                onClickListenerA00 = ViewOnClickListenerC34510Gai.A00(fbUserSessionA012, i6);
                onClickListener = onClickListenerA00;
                String strA052222 = C31982Ewm.A05(c31982Ewm, i5);
                if (migColorSchemeA0o != null) {
                }
            }
        } else if (interfaceC21876Abv instanceof AD1) {
            View view2 = c44c.A0I;
            C24750yX.A0K(view2, "null cannot be cast to non-null type com.facebook.messaging.rtc.incall.impl.active.drawer.plugins.roster.actionitem.RosterSheetActionItemView");
            C31981Ewl c31981Ewl = (C31981Ewl) view2;
            AD1 ad1 = (AD1) interfaceC21876Abv;
            int i9 = ad1.A00;
            UBW ubw = i9 != 1 ? i9 != 2 ? i9 != 3 ? i9 != 4 ? i9 != 5 ? null : this.A0A : this.A06 : this.A08 : this.A07 : this.A09;
            fbUserSession = this.A01;
            C24750yX.A0G(fbUserSession, 0);
            C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
            c1083656wA0c.A05(AbstractC165627oS.A0o(c31981Ewl.A00));
            c1083656wA0c.A08(ad1.A02);
            String str2 = ad1.A01;
            c1083656wA0c.A02 = str2 != null ? AbstractC22743Aqr.A00(str2) : null;
            if (i9 == 1) {
                C30389EKx c30389EKx = (C30389EKx) C273418w.A0D(c31981Ewl.A01);
                Resources resourcesA082 = AbstractC165607oQ.A08(c31981Ewl);
                C36562HYp c36562HYp3 = new C36562HYp(C01903.m4_call_control_button_default_gradient, 0);
                C36562HYp c36562HYp4 = new C36562HYp(C01903.m4_call_control_button_selected, 0);
                C36562HYp c36562HYp5 = new C36562HYp(C01903.m4_call_control_button_pressed, 0);
                C36562HYp c36562HYp6 = new C36562HYp(AbstractC165617oR.A0D(c30389EKx.A02).A04(EnumC34131dQ.A1h), 0);
                drawableA05 = AbstractC36561HYo.A05(resourcesA082, c36562HYp3, c36562HYp5, c36562HYp4, c36562HYp5, c36562HYp6, c36562HYp6, c36562HYp6, c36562HYp6);
                c5d0A00 = C158027b5.A00(drawableA05, "", 0, 0);
                c1083656wA0c.A03 = c5d0A00;
                C273418w.A0G(c31981Ewl.A02);
                c41681s6 = ((LithoView) c31981Ewl).A0A;
                InterfaceC163557ke interfaceC163557keA00 = c1083656wA0c.A00();
                C24750yX.A0K(interfaceC163557keA00, AbstractC22351AkC.A00(172));
                c1gbA00 = C1087858z.A00(fbUserSession, c41681s6, (AnonymousClass574) interfaceC163557keA00);
                c31983Ewn2 = c31981Ewl;
                if (ubw != null) {
                    c57aA01 = C57A.A09.A00(ubw, null);
                    C24750yX.A0K(c57aA01, "null cannot be cast to non-null type com.facebook.messaging.ui.list.item.common.click.ClickListItemDecoration");
                    C272118f.A01(82138);
                    c31983Ewn = c31981Ewl;
                    C24750yX.A0C(c41681s6);
                    c1gbA00 = C5E0.A00(fbUserSession, c1gbA00, c57aA01);
                    c31983Ewn2 = c31983Ewn;
                }
            } else {
                if (i9 == 2) {
                    C30389EKx c30389EKx2 = (C30389EKx) C273418w.A0D(c31981Ewl.A01);
                    resourcesA08 = AbstractC165607oQ.A08(c31981Ewl);
                    c45801zo = null;
                    c36562HYp = new C36562HYp(C01903.drawer_call_control_button_default, 0);
                    c36562HYp2 = new C36562HYp(C01903.drawer_call_control_button_pressed, 0);
                    c45761zkA0D = AbstractC165617oR.A0D(c30389EKx2.A02);
                    enumC34131dQ = EnumC34131dQ.A3p;
                } else if (i9 != 3) {
                    if (i9 != 4) {
                        if (i9 == 5) {
                            C30389EKx c30389EKx3 = (C30389EKx) C273418w.A0D(c31981Ewl.A01);
                            resourcesA08 = AbstractC165607oQ.A08(c31981Ewl);
                            c45801zo = null;
                            c36562HYp = new C36562HYp(C01903.drawer_call_control_button_default, 0);
                            c36562HYp2 = new C36562HYp(C01903.drawer_call_control_button_pressed, 0);
                            c45761zkA0D = AbstractC165617oR.A0D(c30389EKx3.A02);
                            enumC34131dQ = EnumC34131dQ.A3m;
                        }
                        C273418w.A0G(c31981Ewl.A02);
                        c41681s6 = ((LithoView) c31981Ewl).A0A;
                        InterfaceC163557ke interfaceC163557keA002 = c1083656wA0c.A00();
                        C24750yX.A0K(interfaceC163557keA002, AbstractC22351AkC.A00(172));
                        c1gbA00 = C1087858z.A00(fbUserSession, c41681s6, (AnonymousClass574) interfaceC163557keA002);
                        c31983Ewn2 = c31981Ewl;
                        if (ubw != null) {
                        }
                    }
                    C30389EKx c30389EKx4 = (C30389EKx) C273418w.A0D(c31981Ewl.A01);
                    Resources resourcesA0822 = AbstractC165607oQ.A08(c31981Ewl);
                    C36562HYp c36562HYp32 = new C36562HYp(C01903.m4_call_control_button_default_gradient, 0);
                    C36562HYp c36562HYp42 = new C36562HYp(C01903.m4_call_control_button_selected, 0);
                    C36562HYp c36562HYp52 = new C36562HYp(C01903.m4_call_control_button_pressed, 0);
                    C36562HYp c36562HYp62 = new C36562HYp(AbstractC165617oR.A0D(c30389EKx4.A02).A04(EnumC34131dQ.A1h), 0);
                    drawableA05 = AbstractC36561HYo.A05(resourcesA0822, c36562HYp32, c36562HYp52, c36562HYp42, c36562HYp52, c36562HYp62, c36562HYp62, c36562HYp62, c36562HYp62);
                    c5d0A00 = C158027b5.A00(drawableA05, "", 0, 0);
                    c1083656wA0c.A03 = c5d0A00;
                    C273418w.A0G(c31981Ewl.A02);
                    c41681s6 = ((LithoView) c31981Ewl).A0A;
                    InterfaceC163557ke interfaceC163557keA0022 = c1083656wA0c.A00();
                    C24750yX.A0K(interfaceC163557keA0022, AbstractC22351AkC.A00(172));
                    c1gbA00 = C1087858z.A00(fbUserSession, c41681s6, (AnonymousClass574) interfaceC163557keA0022);
                    c31983Ewn2 = c31981Ewl;
                    if (ubw != null) {
                    }
                } else {
                    C30389EKx c30389EKx5 = (C30389EKx) C273418w.A0D(c31981Ewl.A01);
                    Resources resourcesA083 = AbstractC165607oQ.A08(c31981Ewl);
                    C36562HYp c36562HYp7 = new C36562HYp(C01903.m4_call_control_button_default_gradient, 0);
                    C36562HYp c36562HYp8 = new C36562HYp(C01903.m4_call_control_button_selected, 0);
                    C36562HYp c36562HYp9 = new C36562HYp(C01903.m4_call_control_button_pressed, 0);
                    C36562HYp c36562HYp10 = new C36562HYp(AbstractC165617oR.A0D(c30389EKx5.A02).A04(EnumC34131dQ.A0J), 0);
                    drawableA05 = AbstractC36561HYo.A05(resourcesA083, c36562HYp7, c36562HYp9, c36562HYp8, c36562HYp9, c36562HYp10, c36562HYp10, c36562HYp10, c36562HYp10);
                    c5d0A00 = C158027b5.A00(drawableA05, "", 0, 0);
                    c1083656wA0c.A03 = c5d0A00;
                    C273418w.A0G(c31981Ewl.A02);
                    c41681s6 = ((LithoView) c31981Ewl).A0A;
                    InterfaceC163557ke interfaceC163557keA00222 = c1083656wA0c.A00();
                    C24750yX.A0K(interfaceC163557keA00222, AbstractC22351AkC.A00(172));
                    c1gbA00 = C1087858z.A00(fbUserSession, c41681s6, (AnonymousClass574) interfaceC163557keA00222);
                    c31983Ewn2 = c31981Ewl;
                    if (ubw != null) {
                    }
                }
                C36562HYp c36562HYp11 = new C36562HYp(c45761zkA0D.A04(enumC34131dQ), 0);
                c5d0A00 = C158027b5.A00(AbstractC36561HYo.A03(resourcesA08, c45801zo, c36562HYp, c36562HYp2, c36562HYp, c36562HYp2, c36562HYp11, c36562HYp11, c36562HYp11, c36562HYp11, R.attr.state_selected, false, true, false, false), "", -1, 0);
                c1083656wA0c.A03 = c5d0A00;
                C273418w.A0G(c31981Ewl.A02);
                c41681s6 = ((LithoView) c31981Ewl).A0A;
                InterfaceC163557ke interfaceC163557keA002222 = c1083656wA0c.A00();
                C24750yX.A0K(interfaceC163557keA002222, AbstractC22351AkC.A00(172));
                c1gbA00 = C1087858z.A00(fbUserSession, c41681s6, (AnonymousClass574) interfaceC163557keA002222);
                c31983Ewn2 = c31981Ewl;
                if (ubw != null) {
                }
            }
        } else {
            if (!(interfaceC21876Abv instanceof AD2)) {
                return;
            }
            View view3 = c44c.A0I;
            C24750yX.A0K(view3, "null cannot be cast to non-null type com.facebook.messaging.rtc.incall.impl.active.drawer.plugins.roster.participant.RosterSheetParticipantView");
            C31983Ewn c31983Ewn3 = (C31983Ewn) view3;
            c31983Ewn3.A06 = new C206999rr(this, interfaceC21876Abv);
            c31983Ewn3.A08 = new AEK(interfaceC21876Abv, this, 1);
            fbUserSession = this.A01;
            AD2 ad2 = (AD2) interfaceC21876Abv;
            C24750yX.A0G(fbUserSession, 0);
            C24750yX.A0G(ad2, 1);
            if (AbstractC29281Ij.A0A(C31983Ewn.A06(c31983Ewn3, ad2))) {
                return;
            }
            C1083656w c1083656wA0c2 = AbstractC22352AkD.A0c();
            String str3 = ad2.A07;
            c1083656wA0c2.A00 = AbstractC93734aB.A09(str3);
            InterfaceC78183kB interfaceC78183kB = ad2.A01;
            c1083656wA0c2.A08 = interfaceC78183kB;
            c1083656wA0c2.A08(C31983Ewn.A06(c31983Ewn3, ad2));
            c1083656wA0c2.A05(AbstractC165627oS.A0o(c31983Ewn3.A02));
            boolean zA1W = C18O.A1W(interfaceC78183kB != null ? interfaceC78183kB.BJY() : null, EnumC51172Oe.A01);
            boolean z3 = ad2.A0H;
            Integer num = ad2.A04;
            boolean z4 = ad2.A0B;
            int i10 = ad2.A00;
            String strA092 = C31983Ewn.A09(c31983Ewn3, num, i10, z3, z4);
            if (strA092 != null) {
                resources = c31983Ewn3.getResources();
                i2 = zA1W ? 2132032331 : 2132032333;
                objArr = new Object[]{C31983Ewn.A06(c31983Ewn3, ad2), strA092};
            } else if (zA1W) {
                resources = c31983Ewn3.getResources();
                i2 = 2132032332;
                objArr = new Object[]{C31983Ewn.A06(c31983Ewn3, ad2)};
            } else {
                strA06 = C31983Ewn.A06(c31983Ewn3, ad2);
                c1083656wA0c2.A0A = strA06;
                strA09 = C31983Ewn.A09(c31983Ewn3, num, i10, z3, z4);
                if (ad2.A0D || (str = ad2.A05) == null) {
                    if (strA09 == null) {
                        C273418w.A0G(c31983Ewn3.A05);
                    }
                    c1083656wA0c2.A07(strA09);
                } else {
                    c1083656wA0c2.A07(str);
                }
                list = ad2.A09;
                if (list == null) {
                    FVR fvr = c31983Ewn3.A07;
                    if (fvr != null && !C24750yX.areEqual(fvr.A01, list)) {
                        fvr.A00.A05.A01();
                        c31983Ewn3.A07 = null;
                    }
                    if (!list.isEmpty()) {
                        C24750yX.A0C(str3);
                        MigColorScheme migColorSchemeA0o2 = AbstractC165627oS.A0o(c31983Ewn3.A02);
                        String strA0t = C18N.A0t(c31983Ewn3.getContext(), 2132023848);
                        C22449Alp c22449Alp = new C22449Alp(8, list, c31983Ewn3);
                        C24750yX.A0G(migColorSchemeA0o2, 3);
                        immutableListA0d = ImmutableList.m411of((Object) DAC.A01(EnumC34141dR.A1K, C2JK.SIZE_32, new DS5(migColorSchemeA0o2, str3, list, c22449Alp), migColorSchemeA0o2, strA0t));
                    }
                    C273418w.A0G(c31983Ewn3.A03);
                    c41681s6 = ((LithoView) c31983Ewn3).A0A;
                    InterfaceC163557ke interfaceC163557keA003 = c1083656wA0c2.A00();
                    C24750yX.A0K(interfaceC163557keA003, AbstractC22351AkC.A00(172));
                    c1gbA00 = C1087858z.A00(fbUserSession, c41681s6, (AnonymousClass574) interfaceC163557keA003);
                    c31983Ewn2 = c31983Ewn3;
                    if (ad2.A00() != C0RG.A00) {
                        UBW ubw2 = c31983Ewn3.A08;
                        c31983Ewn2 = c31983Ewn3;
                        if (ubw2 != null) {
                            c57aA01 = C5Z0.A01(ubw2, AbstractC165627oS.A0o(c31983Ewn3.A02));
                            C273418w.A0G(c31983Ewn3.A01);
                            c31983Ewn = c31983Ewn3;
                            C24750yX.A0C(c41681s6);
                            c1gbA00 = C5E0.A00(fbUserSession, c1gbA00, c57aA01);
                            c31983Ewn2 = c31983Ewn;
                        }
                    }
                } else {
                    ImmutableList immutableList = ad2.A02;
                    C24750yX.A0C(immutableList);
                    String str4 = ad2.A06;
                    C24750yX.A0C(str4);
                    boolean z5 = ad2.A0G;
                    boolean z6 = ad2.A0I;
                    boolean z7 = ad2.A0F;
                    ArrayList arrayListA1R = AnonymousClass177.A1R(immutableList);
                    Iterator<E> it = immutableList.iterator();
                    while (it.hasNext()) {
                        Number number = (Number) it.next();
                        C24750yX.A0F(number);
                        int iIntValue = number.intValue();
                        switch (iIntValue) {
                            case 1:
                                resources2 = c31983Ewn3.getResources();
                                i3 = 2132035424;
                                strA11 = AbstractC93744aC.A0k(resources2, i3);
                                c34168GAj = (C34168GAj) C273418w.A0D(c31983Ewn3.A04);
                                c34168GAj.A03 = strA11;
                                c34168GAj.A02 = strA11;
                                c34168GAj.A01 = AbstractC165627oS.A0o(c31983Ewn3.A02);
                                c34168GAj.A00 = C31983Ewn.A05(c31983Ewn3, iIntValue);
                                interfaceC162277iTA01 = c34168GAj.A00();
                                C24750yX.A0F(interfaceC162277iTA01);
                                arrayListA1R.add(interfaceC162277iTA01);
                            case 2:
                                Resources resources4 = c31983Ewn3.getResources();
                                strA11 = AbstractC22359AkK.A11(resources4, str4, 2132032335);
                                if (z5) {
                                    interfaceC162277iTA01 = DAC.A00(EnumC34141dR.A14, C2JK.SIZE_32, C31983Ewn.A05(c31983Ewn3, iIntValue), AbstractC165627oS.A0o(c31983Ewn3.A02), strA11);
                                    arrayListA1R.add(interfaceC162277iTA01);
                                } else {
                                    String strA0k = AbstractC93744aC.A0k(resources4, 2132032334);
                                    c34168GAj = (C34168GAj) C273418w.A0D(c31983Ewn3.A04);
                                    c34168GAj.A03 = strA0k;
                                    c34168GAj.A02 = strA11;
                                    c34168GAj.A01 = AbstractC165627oS.A0o(c31983Ewn3.A02);
                                    c34168GAj.A00 = C31983Ewn.A05(c31983Ewn3, iIntValue);
                                    interfaceC162277iTA01 = c34168GAj.A00();
                                    C24750yX.A0F(interfaceC162277iTA01);
                                    arrayListA1R.add(interfaceC162277iTA01);
                                }
                            case 3:
                                enumC34141dR = EnumC34141dR.A0t;
                                c2jk = C2JK.SIZE_32;
                                resources3 = c31983Ewn3.getResources();
                                i4 = 2132031978;
                                interfaceC162277iTA01 = DAC.A00(enumC34141dR, c2jk, C31983Ewn.A05(c31983Ewn3, iIntValue), AbstractC165627oS.A0o(c31983Ewn3.A02), resources3.getString(i4));
                                arrayListA1R.add(interfaceC162277iTA01);
                            case 4:
                                enumC34141dR = EnumC34141dR.A14;
                                c2jk = C2JK.SIZE_32;
                                resources3 = c31983Ewn3.getResources();
                                i4 = 2132032265;
                                interfaceC162277iTA01 = DAC.A00(enumC34141dR, c2jk, C31983Ewn.A05(c31983Ewn3, iIntValue), AbstractC165627oS.A0o(c31983Ewn3.A02), resources3.getString(i4));
                                arrayListA1R.add(interfaceC162277iTA01);
                            case 5:
                                interfaceC162277iTA01 = DAC.A01(EnumC34141dR.A2L, C2JK.SIZE_32, (z6 || z7) ? null : C31983Ewn.A05(c31983Ewn3, 5), AbstractC165627oS.A0o(c31983Ewn3.A02), c31983Ewn3.getResources().getString(2132032329));
                                arrayListA1R.add(interfaceC162277iTA01);
                            case 6:
                                interfaceC162277iTA01 = DAC.A01(EnumC34141dR.A2M, C2JK.SIZE_32, null, AbstractC165627oS.A0o(c31983Ewn3.A02), AbstractC93744aC.A0l(c31983Ewn3.getResources(), str4, 2132032330));
                                arrayListA1R.add(interfaceC162277iTA01);
                            case 7:
                                resources2 = c31983Ewn3.getResources();
                                i3 = 2132035430;
                                strA11 = AbstractC93744aC.A0k(resources2, i3);
                                c34168GAj = (C34168GAj) C273418w.A0D(c31983Ewn3.A04);
                                c34168GAj.A03 = strA11;
                                c34168GAj.A02 = strA11;
                                c34168GAj.A01 = AbstractC165627oS.A0o(c31983Ewn3.A02);
                                c34168GAj.A00 = C31983Ewn.A05(c31983Ewn3, iIntValue);
                                interfaceC162277iTA01 = c34168GAj.A00();
                                C24750yX.A0F(interfaceC162277iTA01);
                                arrayListA1R.add(interfaceC162277iTA01);
                            default:
                                throw new IllegalArgumentException();
                        }
                    }
                    immutableListA0d = C18N.A0d(arrayListA1R);
                }
                c1083656wA0c2.A06(immutableListA0d);
                C273418w.A0G(c31983Ewn3.A03);
                c41681s6 = ((LithoView) c31983Ewn3).A0A;
                InterfaceC163557ke interfaceC163557keA0032 = c1083656wA0c2.A00();
                C24750yX.A0K(interfaceC163557keA0032, AbstractC22351AkC.A00(172));
                c1gbA00 = C1087858z.A00(fbUserSession, c41681s6, (AnonymousClass574) interfaceC163557keA0032);
                c31983Ewn2 = c31983Ewn3;
                if (ad2.A00() != C0RG.A00) {
                }
            }
            strA06 = resources.getString(i2, objArr);
            C24750yX.A0F(strA06);
            c1083656wA0c2.A0A = strA06;
            strA09 = C31983Ewn.A09(c31983Ewn3, num, i10, z3, z4);
            if (ad2.A0D) {
                if (strA09 == null) {
                }
                c1083656wA0c2.A07(strA09);
                list = ad2.A09;
                if (list == null) {
                }
                c1083656wA0c2.A06(immutableListA0d);
                C273418w.A0G(c31983Ewn3.A03);
                c41681s6 = ((LithoView) c31983Ewn3).A0A;
                InterfaceC163557ke interfaceC163557keA00322 = c1083656wA0c2.A00();
                C24750yX.A0K(interfaceC163557keA00322, AbstractC22351AkC.A00(172));
                c1gbA00 = C1087858z.A00(fbUserSession, c41681s6, (AnonymousClass574) interfaceC163557keA00322);
                c31983Ewn2 = c31983Ewn3;
                if (ad2.A00() != C0RG.A00) {
                }
            }
        }
        c31983Ewn2.A10(c1gbA00);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ C44C Byn(ViewGroup viewGroup, int i) {
        C31983Ewn c31983Ewn;
        C24750yX.A0G(viewGroup, 0);
        if (i != 0) {
            List list = C44C.A0J;
            Context context = viewGroup.getContext();
            C24750yX.A0C(context);
            if (i != 2) {
                C31982Ewm c31982Ewm = new C31982Ewm(context, null);
                c31982Ewm.A01 = C273318u.A00(82449);
                c31982Ewm.A00 = C273318u.A01(context, 66204);
                c31983Ewn = c31982Ewm;
            } else {
                C31981Ewl c31981Ewl = new C31981Ewl(context, null);
                c31981Ewl.A02 = C273318u.A00(82137);
                c31981Ewl.A01 = C273318u.A01(context, 82152);
                c31981Ewl.A00 = C273318u.A01(context, 66204);
                c31983Ewn = c31981Ewl;
            }
        } else {
            List list2 = C44C.A0J;
            Context contextA0B = AbstractC93734aB.A0B(viewGroup);
            C31983Ewn c31983Ewn2 = new C31983Ewn(contextA0B, null);
            c31983Ewn2.A00 = new C0AF(10);
            c31983Ewn2.A04 = C273318u.A00(99811);
            c31983Ewn2.A03 = C273318u.A00(82137);
            c31983Ewn2.A05 = C273318u.A00(147929);
            c31983Ewn2.A01 = C273518x.A00(82138);
            c31983Ewn2.A02 = C273318u.A01(contextA0B, 66204);
            c31983Ewn = c31983Ewn2;
        }
        AbstractC165627oS.A1J(new AnonymousClass209(((LithoView) c31983Ewn).A0A), c31983Ewn, false);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new EP2(c31983Ewn);
    }

    @Override // p000X.C4K7
    public int getItemCount() {
        return this.A00.A02.size();
    }

    @Override // p000X.C4K7
    public int getItemViewType(int i) {
        Object obj = this.A00.A02.get(i);
        if (obj instanceof AD2) {
            return 0;
        }
        return obj instanceof AD1 ? 2 : 1;
    }
}
