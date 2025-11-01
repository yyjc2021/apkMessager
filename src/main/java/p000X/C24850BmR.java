package p000X;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.view.ActionMode;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.BitSet;
import java.util.EnumSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.BmR, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24850BmR extends C1H4 {
    public FbUserSession A00;
    public C41681s6 A01;
    public Capabilities A02;
    public C70K A03;
    public C21357AIn A04;
    public C137236bs A05;
    public C70D A06;
    public C70F A07;
    public C70E A08;
    public C70B A09;
    public C70H A0A;
    public DX9 A0B;
    public AnonymousClass705 A0C;
    public C146356sR A0D;
    public C147186tn A0E;

    /* JADX WARN: Removed duplicated region for block: B:13:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x06d6  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0089  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) throws Resources.NotFoundException, ClassNotFoundException {
        boolean z;
        boolean z2;
        boolean z3;
        C1GB c1gbA0j;
        C1GB c168907v3;
        int i = 0;
        byte b = 0;
        byte b2 = 0;
        byte b3 = 0;
        byte b4 = 0;
        byte b5 = 0;
        byte b6 = 0;
        byte b7 = 0;
        byte b8 = 0;
        byte b9 = 0;
        byte b10 = 0;
        byte b11 = 0;
        InterfaceC12750aj interfaceC12750aj = (InterfaceC12750aj) C2J4.A00(c479229a, new C22387Akn(this, 22), AbstractC22352AkD.A1b(c479229a));
        int i2 = 1;
        C147186tn c147186tn = this.A0E;
        InterfaceC22548AnS interfaceC22548AnS = c147186tn.A03;
        Integer num = C0RG.A0c;
        ColorStateList colorStateList = (ColorStateList) C2J4.A00(c479229a, new C22387Akn(this, 25), AnonymousClass001.A1Z(interfaceC22548AnS.CsH(num)));
        ColorStateList colorStateList2 = (ColorStateList) C2J4.A00(c479229a, new C22387Akn(this, 23), AnonymousClass001.A1Z(interfaceC22548AnS.CsH(C0RG.A0b)));
        C2JG c2jgA00 = C2JB.A00(c479229a, new C22387Akn(this, 24));
        boolean z4 = this.A0C.A05;
        Capabilities capabilities = this.A02;
        if (capabilities.A00(1) || capabilities.A00(2)) {
            z = true;
        } else {
            z = false;
            if (capabilities.A00(14)) {
            }
        }
        boolean z5 = this.A07.A06;
        if (!z5) {
            z2 = this.A03.A05;
        }
        int i3 = c147186tn.A00;
        C41681s6 c41681s6 = this.A01;
        Resources resourcesA09 = AbstractC165607oQ.A09(c41681s6);
        EnumC45451zD enumC45451zD = EnumC45451zD.A05;
        int dimensionPixelOffset = resourcesA09.getDimensionPixelOffset(enumC45451zD.sizeRes);
        int dimensionPixelOffset2 = this.A09.A00;
        Context context = c41681s6.A0C;
        if (AbstractC22358AkJ.A04(context) == 2) {
            dimensionPixelOffset2 -= context.getResources().getDimensionPixelOffset(C01882._name_removed__res_0x7f190020) + (dimensionPixelOffset * 2);
        }
        C29X c29x = C29X.A02;
        Integer num2 = C0RG.A01;
        ActionMode.Callback callback = null;
        byte b12 = 0;
        byte b13 = 0;
        byte b14 = 0;
        byte b15 = 0;
        byte b16 = 0;
        byte b17 = 0;
        byte b18 = 0;
        byte b19 = 0;
        byte b20 = 0;
        byte b21 = 0;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num2, 0.0f, 1));
        long jA05 = C18O.A05(EnumC45451zD.A07);
        long jA00 = AbstractC480029j.A00(c479229a);
        Integer num3 = C0RG.A06;
        C29X c29xA0L = AbstractC165637oT.A0L(c29xA0d, AbstractC165607oQ.A0s(num3, 0, jA05), 0, jA00);
        boolean z6 = this.A08.A00;
        if (!z6) {
            z3 = this.A0B.A01;
        }
        Integer num4 = C0RG.A0u;
        int iCsH = interfaceC22548AnS.CsH(num4);
        Integer num5 = C0RG.A00;
        C29X c29xA0R = AbstractC165637oT.A0R(AbstractC165627oS.A0Y(AbstractC165627oS.A0Y(AbstractC165637oT.A0Q(null, num5, iCsH, 2), C0RG.A0Y, C22660ApM.A00(c2jgA00, this, 18)), num2, C22660ApM.A00(c2jgA00, this, 19)), num2, 2, true);
        C41681s6 c41681s62 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s62);
        if (!z3) {
            Integer num6 = C0RG.A0C;
            C29X c29xA00 = C61672qw.A00(null, num6, 0.0f, 1);
            C28u c28u = C28u.STRETCH;
            C29X c29xA002 = C61682qx.A00(AbstractC22361AkM.A0N(C61692qy.A01(c29xA00, num5, c28u, 1), c2h4A0V, num4, C01882._name_removed__res_0x7f190043, 0), C0RG.A1G, 0, C18O.A05(enumC45451zD));
            boolean zA1X = AbstractC22357AkI.A1X(this.A01);
            C273418w c273418wA00 = C273518x.A00(100778);
            if (zA1X) {
                C273418w.A0G(c273418wA00);
                C2H0 c2h0 = !C22671ApX.A00(this.A00) ? C2H0.RTL : C2H0.LTR;
                C29X c29xA01 = C61692qy.A01(c29xA002, num6, c2h0, 1);
                C41681s6 c41681s63 = c2h4A0V.A00;
                C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s63);
                if (z) {
                    C45761zk c45761zkA0O = AbstractC93754aD.A0O();
                    if (z4) {
                        C49332Fj c49332FjA00 = C29959E3a.A00(this, 23);
                        int iA04 = c45761zkA0O.A04(EnumC34131dQ.A1u);
                        C29X c29xA003 = c29x.A00(c29xA0L);
                        C61692qy c61692qyA0t = AbstractC165607oQ.A0t(num5, AbstractC168877uz.A00(C41681s6.A00(this.A01)), 2);
                        if (c29xA003 == c29x) {
                            c29xA003 = null;
                        }
                        c1gbA0j = new C80H(c49332FjA00, AbstractC165607oQ.A0d(c29xA003, c61692qyA0t), i3, iA04);
                    } else {
                        int i4 = this.A0E.A02;
                        C72E c72eA00 = C72E.A00("Montage");
                        C28u c28u2 = C28u.FLEX_END;
                        C29X c29xA0N = AbstractC22361AkM.A0N(AbstractC165637oT.A0N(null, AbstractC165607oQ.A0q(num6, 0.0f, 1), num5, c28u, 1), c2h4A0V2, num4, C01882._name_removed__res_0x7f190043, 0);
                        C41681s6 c41681s64 = c2h4A0V2.A00;
                        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s64);
                        Capabilities capabilities2 = this.A02;
                        if (capabilities2.A00(1)) {
                            C72O c72oAfT = c72eA00.A00.A00.AfT();
                            if (c72oAfT != null) {
                                Context contextA00 = C41681s6.A00(this.A01);
                                C29X c29xA004 = c29xA0L.A00(C61692qy.A01(null, num5, AbstractC168877uz.A00(contextA00), 2));
                                int i5 = i3;
                                if (z2) {
                                    i5 = i4;
                                }
                                c168907v3 = new C168907v3(c29xA004, c72oAfT, new DXW(this), new C2ZT(contextA00, EnumC45771zl.SIZE_32, null), i5);
                            } else {
                                c168907v3 = null;
                            }
                            c2h4A0V3.A00(c168907v3);
                        }
                        if (capabilities2.A00(2)) {
                            FbUserSession fbUserSession = this.A00;
                            C70F c70f = this.A07;
                            int i6 = i3;
                            if (z2) {
                                i6 = i4;
                            }
                            EnumC34131dQ enumC34131dQ = EnumC34131dQ.A5e;
                            int iA042 = c45761zkA0O.A04(enumC34131dQ);
                            int iA043 = c45761zkA0O.A04(enumC34131dQ);
                            C49332Fj c49332FjA002 = C29959E3a.A00(this, 21);
                            C29X c29xA005 = c29x.A00(c29xA0L);
                            C29X c29xA0d2 = AbstractC165607oQ.A0d(c29xA005 != c29x ? c29xA005 : null, AbstractC165607oQ.A0t(num5, AbstractC168877uz.A00(C41681s6.A00(this.A01)), 2));
                            C24750yX.A0G(fbUserSession, 1);
                            C24750yX.A0G(c70f, 2);
                            C24749Bko c24749Bko = new C24749Bko();
                            c24749Bko.A04 = fbUserSession;
                            c24749Bko.A07 = c70f;
                            c24749Bko.A01 = i3;
                            c24749Bko.A03 = i6;
                            c24749Bko.A00 = iA042;
                            c24749Bko.A02 = iA043;
                            c24749Bko.A05 = c49332FjA002;
                            c24749Bko.A06 = c29xA0d2;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c2h4A0V3.A00(c24749Bko);
                        }
                        if (capabilities2.A00(14)) {
                            C41681s6 c41681s65 = this.A01;
                            C25342Bv4 c25342Bv4 = new C25342Bv4();
                            C24029BYc c24029BYc = new C24029BYc(c25342Bv4, c41681s65, 0, 0);
                            c24029BYc.A03 = new String[]{"activeIconColor", "audioLayout", "inactiveIconColor"};
                            BitSet bitSetA1D = AbstractC93734aB.A1D(3);
                            c24029BYc.A02 = bitSetA1D;
                            c24029BYc.A01 = c25342Bv4;
                            c24029BYc.A00 = c41681s65;
                            bitSetA1D.clear();
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            AbstractC49322Fi.A00(c24029BYc, c29xA0L);
                            c24029BYc.A1Q(AbstractC168877uz.A00(C41681s6.A00(c41681s65)));
                            C70K c70k = this.A03;
                            C25342Bv4 c25342Bv42 = c24029BYc.A01;
                            c25342Bv42.A06 = c70k;
                            BitSet bitSet = c24029BYc.A02;
                            bitSet.set(1);
                            c25342Bv42.A01 = i3;
                            bitSet.set(0);
                            if (!z2) {
                                i4 = i3;
                            }
                            c25342Bv42.A04 = i4;
                            bitSet.set(2);
                            EnumC34131dQ enumC34131dQ2 = EnumC34131dQ.A55;
                            c24029BYc.A01.A00 = c45761zkA0O.A04(enumC34131dQ2);
                            c24029BYc.A01.A03 = c45761zkA0O.A04(enumC34131dQ2);
                            c24029BYc.A01.A05 = C29959E3a.A00(this, 22);
                            AbstractC88894Cm.A05(c24029BYc.A02, c24029BYc.A03, 3);
                            c24029BYc.A0D();
                            c2h4A0V3.A00(c24029BYc.A01);
                        }
                        c1gbA0j = C2H5.A0j(c41681s64, c2h4A0V3, c29xA0N, c28u2);
                    }
                    c2h4A0V2.A00(c1gbA0j);
                }
                c2h4A0V2.A00(new C168937v6(callback, b21 == true ? 1 : 0, this.A00, b20 == true ? 1 : 0, b19 == true ? 1 : 0, b18 == true ? 1 : 0, b17 == true ? 1 : 0, this.A01, C29959E3a.A00(this, 24), b16 == true ? 1 : 0, b15 == true ? 1 : 0, this.A05, this.A0C, this.A0D, this.A0E, b14 == true ? 1 : 0, b13 == true ? 1 : 0, AbstractC480029j.A08(c2h4A0V2, 2132033431), "disableEmoticonInput=true;disableSticker=true;disableGifKeyboard=true", b12 == true ? 1 : 0, i, b11 == true ? 1 : 0, b10 == true ? 1 : 0, b9 == true ? 1 : 0, b8 == true ? 1 : 0, b7 == true ? 1 : 0, b6 == true ? 1 : 0, b5 == true ? 1 : 0, i2, 268435456, b4 == true ? 1 : 0, -939524608, 7, b3 == true ? 1 : 0, b2 == true ? 1 : 0, b == true ? 1 : 0));
                C273418w c273418wA0M = AbstractC165607oQ.A0M();
                C41681s6 c41681s66 = this.A01;
                C80W c80wA05 = C80V.A05(c41681s66);
                c80wA05.A2R(this.A00);
                AbstractC49322Fi.A00(c80wA05, c29xA0L);
                c80wA05.A1Q(AbstractC168877uz.A00(C41681s6.A00(c41681s66)));
                c80wA05.A2S(this.A0C.A03);
                C80V c80v = c80wA05.A01;
                c80v.A00 = i3;
                c80wA05.A2P(AbstractC165607oQ.A02(enumC45451zD));
                c80wA05.A2Q(AbstractC165617oR.A0D(c273418wA0M).A04(EnumC34131dQ.A6g));
                c80v.A06 = C29959E3a.A00(this, 25);
                AbstractC22359AkK.A1J(c80wA05.A2N(), c41681s63, c2h4A0V2, c2h4A0V, c29xA01);
            }
        }
        if (this.A03.A05) {
            C41681s6 c41681s67 = this.A01;
            BZR bzrA05 = C22502Amg.A05(c41681s67);
            bzrA05.A2R(interfaceC12750aj);
            bzrA05.A15(interfaceC22548AnS.CsH(num4));
            int i7 = this.A09.A00;
            bzrA05.A19(i7);
            bzrA05.A2Q(this.A03);
            bzrA05.A01.A00 = interfaceC22548AnS.CsH(num);
            bzrA05.A29("audio");
            bzrA05.A0T();
            bzrA05.A01.A03 = C29959E3a.A00(this, 15);
            C56566SHx c56566SHx = new C56566SHx();
            C24049BYw c24049BYw = new C24049BYw(c56566SHx, c41681s67, 0, 0);
            c24049BYw.A03 = new String[]{"fbUserSession"};
            BitSet bitSetA1D2 = AbstractC93734aB.A1D(1);
            c24049BYw.A02 = bitSetA1D2;
            c24049BYw.A01 = c56566SHx;
            c24049BYw.A00 = c41681s67;
            bitSetA1D2.clear();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c56566SHx.A00 = this.A00;
            bitSetA1D2.set(0);
            c24049BYw.A29("AudioComposer");
            c24049BYw.A19(i7);
            boolean zA00 = AbstractC40721qH.A00(c41681s67.A0C);
            C56566SHx c56566SHx2 = c24049BYw.A01;
            c56566SHx2.A04 = zA00;
            C21357AIn c21357AIn = this.A04;
            C52052Sj c52052Sj = c21357AIn.A00;
            if (c52052Sj == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            c56566SHx2.A02 = c52052Sj;
            C52052Sj c52052Sj2 = c21357AIn.A01;
            if (c52052Sj2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            c56566SHx2.A03 = c52052Sj2;
            c24049BYw.A01.A01 = C29959E3a.A00(this, 16);
            bzrA05.A2P(c24049BYw.A2N());
            C22502Amg c22502AmgA2N = bzrA05.A2N();
            C24750yX.A0C(c22502AmgA2N);
            c2h4A0V.A00(c22502AmgA2N);
        }
        if (z6) {
            FbUserSession fbUserSession2 = this.A00;
            C28389DZa c28389DZa = (C28389DZa) AbstractC272018e.A05(83231);
            C41681s6 c41681s68 = this.A01;
            C25440Bwe c25440Bwe = new C25440Bwe();
            C24031BYe c24031BYe = new C24031BYe(c25440Bwe, c41681s68, 0, 0);
            c24031BYe.A03 = new String[]{"fbUserSession", "platformInterfaceType"};
            BitSet bitSetA1D3 = AbstractC93734aB.A1D(2);
            c24031BYe.A02 = bitSetA1D3;
            c24031BYe.A01 = c25440Bwe;
            c24031BYe.A00 = c41681s68;
            bitSetA1D3.clear();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c25440Bwe.A06 = fbUserSession2;
            bitSetA1D3.set(0);
            c25440Bwe.A09 = c28389DZa;
            c25440Bwe.A0D = true;
            c25440Bwe.A0B = "NONE";
            c25440Bwe.A0C = "MESSENGER_INTERFACE";
            bitSetA1D3.set(1);
            c25440Bwe.A00 = i3;
            c25440Bwe.A03 = colorStateList;
            c25440Bwe.A02 = colorStateList2;
            c24031BYe.A01.A07 = C2H5.A0R(c2h4A0V.A00).makeShallowCopy();
            c24031BYe.A01.A05 = AbstractC22352AkD.A06(interfaceC22548AnS.CsH(num4));
            c24031BYe.A01.A04 = AbstractC168877uz.A01(C41681s6.A00(c41681s68), Integer.valueOf(R.attr._name_removed__res_0x7f040bca));
            c24031BYe.A01.A08 = C29959E3a.A00(this, 18);
            AbstractC88894Cm.A05(c24031BYe.A02, c24031BYe.A03, 2);
            c24031BYe.A0D();
            C25440Bwe c25440Bwe2 = c24031BYe.A01;
            C24750yX.A0C(c25440Bwe2);
            c2h4A0V.A00(c25440Bwe2);
        }
        if (this.A0B.A01) {
            FbUserSession fbUserSession3 = this.A00;
            C28389DZa c28389DZa2 = (C28389DZa) AbstractC272018e.A05(83231);
            C41681s6 c41681s69 = this.A01;
            C25367BvT c25367BvT = new C25367BvT();
            C24034BYh c24034BYh = new C24034BYh(c25367BvT, c41681s69, 0, 0);
            c24034BYh.A03 = new String[]{"fbUserSession"};
            BitSet bitSetA1D4 = AbstractC93734aB.A1D(1);
            c24034BYh.A02 = bitSetA1D4;
            c24034BYh.A01 = c25367BvT;
            c24034BYh.A00 = c41681s69;
            bitSetA1D4.clear();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c25367BvT.A04 = fbUserSession3;
            bitSetA1D4.set(0);
            c25367BvT.A07 = c28389DZa2;
            c25367BvT.A09 = "NONE";
            c25367BvT.A08 = this.A0B.A00;
            c25367BvT.A00 = i3;
            c25367BvT.A02 = colorStateList;
            c25367BvT.A01 = colorStateList2;
            c24034BYh.A01.A05 = C2H5.A0R(c2h4A0V.A00).makeShallowCopy();
            c24034BYh.A01.A03 = AbstractC22352AkD.A06(interfaceC22548AnS.CsH(num4));
            c24034BYh.A14(R.attr._name_removed__res_0x7f040bca);
            c24034BYh.A01.A06 = C29959E3a.A00(this, 19);
            AbstractC88894Cm.A05(c24034BYh.A02, c24034BYh.A03, 1);
            c24034BYh.A0D();
            C25367BvT c25367BvT2 = c24034BYh.A01;
            C24750yX.A0C(c25367BvT2);
            c2h4A0V.A00(c25367BvT2);
        }
        if (this.A06.A03) {
            InterfaceC77103i2 interfaceC77103i2A0x = AbstractC165627oS.A0x();
            C24050BYx c24050BYxA05 = C25472BxA.A05(this.A01);
            C25472BxA c25472BxA = c24050BYxA05.A01;
            c25472BxA.A04 = interfaceC77103i2A0x;
            BitSet bitSet2 = c24050BYxA05.A02;
            bitSet2.set(1);
            c25472BxA.A05 = this.A06;
            bitSet2.set(0);
            c25472BxA.A08 = false;
            bitSet2.set(2);
            c25472BxA.A09 = true;
            c24050BYxA05.A19(dimensionPixelOffset2);
            int iCsH2 = interfaceC22548AnS.CsH(C0RG.A0Q);
            C25472BxA c25472BxA2 = c24050BYxA05.A01;
            c25472BxA2.A01 = iCsH2;
            c25472BxA2.A00 = i3;
            c24050BYxA05.A01.A07 = EnumSet.of(EnumC681738u.A0A);
            c24050BYxA05.A15(interfaceC22548AnS.CsH(num3));
            c24050BYxA05.A01.A06 = Integer.valueOf(R.attr._name_removed__res_0x7f040bc9);
            c24050BYxA05.A01.A02 = interfaceC22548AnS.CsH(num2);
            c24050BYxA05.A01.A03 = C29959E3a.A00(this, 17);
            C25472BxA c25472BxAA2N = c24050BYxA05.A2N();
            C24750yX.A0C(c25472BxAA2N);
            c2h4A0V.A00(c25472BxAA2N);
        }
        if (this.A0A.A05) {
            C45761zk c45761zkA0O2 = AbstractC93754aD.A0O();
            C24052BYz c24052BYzA05 = C25430BwU.A05(this.A01);
            FbUserSession fbUserSession4 = this.A00;
            C25430BwU c25430BwU = c24052BYzA05.A01;
            c25430BwU.A07 = fbUserSession4;
            BitSet bitSet3 = c24052BYzA05.A02;
            bitSet3.set(0);
            c25430BwU.A0C = this.A0A;
            bitSet3.set(1);
            c24052BYzA05.A19(dimensionPixelOffset2);
            c25430BwU.A00 = i3;
            c25430BwU.A01 = 0;
            c24052BYzA05.A15(interfaceC22548AnS.CsH(num3));
            c24052BYzA05.A01.A0E = Integer.valueOf(R.attr._name_removed__res_0x7f040bc9);
            c24052BYzA05.A01.A02 = c45761zkA0O2.A04(EnumC34131dQ.A4v);
            c24052BYzA05.A01.A03 = c45761zkA0O2.A04(EnumC34131dQ.A34);
            c24052BYzA05.A01.A08 = C29959E3a.A00(this, 20);
            C25430BwU c25430BwUA2N = c24052BYzA05.A2N();
            C24750yX.A0C(c25430BwUA2N);
            c2h4A0V.A00(c25430BwUA2N);
        }
        if (z5) {
            AbstractC22353AkE.A1K(c2h4A0V.A00, c2h4A0V, C61682qx.A00(AbstractC22362AkN.A0a(null, AbstractC22358AkJ.A0n(num5, interfaceC22548AnS.CsH(num4)), num5, 0), C0RG.A0C, 0, AbstractC165617oR.A07(dimensionPixelOffset2)));
        }
        return C2H5.A0F(c41681s62, c2h4A0V, c29xA0R);
    }
}
