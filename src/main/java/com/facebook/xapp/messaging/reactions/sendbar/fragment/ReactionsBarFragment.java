package com.facebook.xapp.messaging.reactions.sendbar.fragment;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$style.C01942;
import com.facebook.quicklog.reliability.CancelReason;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.reactions.model.Reaction;
import com.facebook.xapp.messaging.reactions.sendbar.colorstrategy.ReactionsBarColorStrategyParams;
import com.facebook.xapp.messaging.reactions.sendbar.fragment.ReactionsBarFragment;
import com.facebook.xapp.messaging.threadview.model.sticker.StickerPackMetadata;
import java.util.BitSet;
import java.util.EnumMap;
import java.util.List;
import kotlin.jvm.functions.Function0;
import p000X.AbstractC144326od;
import p000X.AbstractC165617oR;
import p000X.AbstractC165627oS;
import p000X.AbstractC165637oT;
import p000X.AbstractC1732086v;
import p000X.AbstractC187088rA;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22363AkO;
import p000X.AbstractC41561rs;
import p000X.AbstractC48312Ay;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.AnonymousClass277;
import p000X.BZ1;
import p000X.C0DX;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C131016Ek;
import p000X.C144636p9;
import p000X.C167087rh;
import p000X.C167107rj;
import p000X.C169547w8;
import p000X.C186188pa;
import p000X.C187118rD;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C1GB;
import p000X.C1g4;
import p000X.C200609fB;
import p000X.C22524An2;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C29615DvW;
import p000X.C41681s6;
import p000X.C4H5;
import p000X.C52052Sj;
import p000X.C5WU;
import p000X.C6BA;
import p000X.C6EI;
import p000X.C93814aK;
import p000X.C9Y6;
import p000X.CT7;
import p000X.DWD;
import p000X.DWE;
import p000X.InterfaceC164647mX;
import p000X.InterfaceC21908AcS;
import p000X.InterfaceC22130AgG;
import p000X.InterfaceC30142EAc;
import p000X.InterfaceC90234Iy;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class ReactionsBarFragment extends AbstractC48312Ay {
    public C93814aK A00;
    public C6BA A01;
    public C167107rj A02;
    public C4H5 A04;
    public C169547w8 A05;
    public C200609fB A06;
    public InterfaceC21908AcS A07;
    public C144636p9 A08;
    public boolean A0A;
    public boolean A0B;
    public FbUserSession A0C;
    public ReactionsBarParams A0D;
    public final ReactionsBarFragment A0G = this;
    public InterfaceC22130AgG A03 = new C167087rh();
    public final C273418w A0F = C273318u.A00(65538);
    public Function0 A09 = C29615DvW.A00;
    public final C273418w A0E = C273518x.A00(99930);

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int i;
        ReactionsBarParams reactionsBarParams;
        int iA02 = C0DX.A02(-2026574792);
        super.onCreate(bundle);
        this.A0C = C1g4.A01(this, AbstractC165627oS.A0L(), (InterfaceC90234Iy) AbstractC165617oR.A0l(this, 65552));
        this.A00 = ((C186188pa) C273418w.A0D(this.A0F)).A00(getActivity());
        A0q(2, C01942._name_removed__res_0x7f1f021e);
        Bundle bundle2 = this.mArguments;
        if (bundle2 == null || (reactionsBarParams = (ReactionsBarParams) bundle2.getParcelable("reaction_bar_params")) == null) {
            C18960nH.A0G("ReactionsBarFragment", "ReactionsBarFragment was instantiated without required arguments.");
            A10();
            i = -401388928;
        } else {
            this.A0D = reactionsBarParams;
            this.A0B = reactionsBarParams.A09;
            int iIntValue = reactionsBarParams.A03.intValue();
            if (iIntValue != 0 && iIntValue != 2) {
                if (iIntValue != 3 && iIntValue != 1) {
                    throw C18N.A16();
                }
                if (this.A02 == null || this.A01 == null || this.A07 == null) {
                    A10();
                }
            }
            i = 530231135;
        }
        C0DX.A08(i, iA02);
    }

    /* JADX WARN: Removed duplicated region for block: B:147:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0262  */
    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Dialog dialog;
        ReactionsBarParams reactionsBarParams;
        String str;
        Throwable thA16;
        int i;
        C1GB c1gbA01;
        int dimensionPixelSize;
        int dimensionPixelOffset;
        int dimensionPixelSize2;
        InterfaceC164647mX interfaceC164647mX;
        C167107rj c167107rj;
        int size;
        Window window;
        int iA02 = C0DX.A02(1642961180);
        C24750yX.A0G(layoutInflater, 0);
        if (this.A0B) {
            C93814aK c93814aK = this.A00;
            if (c93814aK == null) {
                str = "viewOrientationLockHelper";
                C24750yX.A0O(str);
            } else {
                c93814aK.A02();
                dialog = this.mDialog;
                if (dialog != null) {
                    AbstractC165617oR.A11(window.getDecorView(), 0);
                }
                Context contextRequireContext = requireContext();
                C41681s6 c41681s6A00 = AbstractC144326od.A00(contextRequireContext);
                reactionsBarParams = this.A0D;
                if (reactionsBarParams != null) {
                }
                C24750yX.A0O("params");
            }
        } else {
            dialog = this.mDialog;
            if (dialog != null && (window = dialog.getWindow()) != null) {
                AbstractC165617oR.A11(window.getDecorView(), 0);
            }
            Context contextRequireContext2 = requireContext();
            C41681s6 c41681s6A002 = AbstractC144326od.A00(contextRequireContext2);
            reactionsBarParams = this.A0D;
            if (reactionsBarParams != null) {
                final Integer num = reactionsBarParams.A03;
                int iA00 = AbstractC1732086v.A00(contextRequireContext2);
                ReactionsBarParams reactionsBarParams2 = this.A0D;
                if (reactionsBarParams2 != null) {
                    int i2 = iA00 - reactionsBarParams2.A01;
                    if (i2 < 0) {
                        i2 = 0;
                    }
                    final C52052Sj c52052SjNewEventTrigger = C1GB.newEventTrigger(c41681s6A002, "ReactionsAndActionDrawerComponentKey", 892946138);
                    C24750yX.A0F(c52052SjNewEventTrigger);
                    InterfaceC30142EAc interfaceC30142EAc = new InterfaceC30142EAc() { // from class: X.8tA
                        @Override // p000X.InterfaceC30142EAc
                        public void AOp() {
                            this.A10();
                        }

                        @Override // p000X.InterfaceC30142EAc
                        public void CpU(String str2, String str3) {
                            Capabilities capabilities;
                            C131006Ej c131006Ej;
                            C24750yX.A0G(str3, 1);
                            ReactionsBarFragment reactionsBarFragment = this;
                            InterfaceC22130AgG interfaceC22130AgG = reactionsBarFragment.A03;
                            InterfaceC21908AcS interfaceC21908AcS = reactionsBarFragment.A07;
                            Long lValueOf = null;
                            if (interfaceC21908AcS == null || (c131006Ej = ((C131016Ek) interfaceC21908AcS).A01) == null) {
                                capabilities = null;
                                if (interfaceC21908AcS != null) {
                                }
                                interfaceC22130AgG.CpV(capabilities, lValueOf, str2, str3);
                                DC1();
                            }
                            capabilities = c131006Ej.A00;
                            InterfaceC164647mX interfaceC164647mX2 = ((C131016Ek) interfaceC21908AcS).A00;
                            if (interfaceC164647mX2 != null) {
                                lValueOf = Long.valueOf(((AbstractC187088rA) interfaceC164647mX2).A02);
                            }
                            interfaceC22130AgG.CpV(capabilities, lValueOf, str2, str3);
                            DC1();
                        }

                        @Override // p000X.InterfaceC30142EAc
                        public void CvT(Reaction reaction, String str2) {
                            Capabilities capabilities;
                            C131006Ej c131006Ej;
                            C4H5 c4h5;
                            ReactionsBarFragment reactionsBarFragment = this;
                            InterfaceC22130AgG interfaceC22130AgG = reactionsBarFragment.A03;
                            Long lValueOf = null;
                            Long lValueOf2 = (!reactionsBarFragment.A0A || (c4h5 = reactionsBarFragment.A04) == null) ? null : Long.valueOf(AbstractC204229mh.A00(c4h5, str2, null));
                            InterfaceC21908AcS interfaceC21908AcS = reactionsBarFragment.A07;
                            if (interfaceC21908AcS == null || (c131006Ej = ((C131016Ek) interfaceC21908AcS).A01) == null) {
                                capabilities = null;
                                if (interfaceC21908AcS != null) {
                                }
                                interfaceC22130AgG.A7R(capabilities, reaction, lValueOf2, lValueOf, str2);
                                DC1();
                            }
                            capabilities = c131006Ej.A00;
                            InterfaceC164647mX interfaceC164647mX2 = ((C131016Ek) interfaceC21908AcS).A00;
                            if (interfaceC164647mX2 != null) {
                                lValueOf = Long.valueOf(((AbstractC187088rA) interfaceC164647mX2).A02);
                            }
                            interfaceC22130AgG.A7R(capabilities, reaction, lValueOf2, lValueOf, str2);
                            DC1();
                        }

                        @Override // p000X.InterfaceC30142EAc
                        public void DC1() {
                            ReactionsBarFragment reactionsBarFragment = this;
                            int iIntValue = num.intValue();
                            if (iIntValue == 0) {
                                reactionsBarFragment.A10();
                                return;
                            }
                            if (iIntValue == 2) {
                                AOp();
                            } else {
                                if (iIntValue != 1 && iIntValue != 3) {
                                    throw C18N.A16();
                                }
                                AbstractC165617oR.A1N(c52052SjNewEventTrigger, new C204239mi());
                            }
                        }
                    };
                    CT7 ct7 = (CT7) C273418w.A0D(this.A0E);
                    str = "fbUserSession";
                    if (this.A0C != null) {
                        if (CT7.A02 == 0) {
                            UserFlowLogger userFlowLogger = ct7.A01;
                            long jGenerateNewFlowId = userFlowLogger.generateNewFlowId(ct7.A00);
                            CT7.A02 = jGenerateNewFlowId;
                            AbstractC22355AkG.A1T(userFlowLogger, C24750yX.A04("REACTION_BAR"), jGenerateNewFlowId, false);
                        }
                        C167107rj c167107rj2 = this.A02;
                        if (c167107rj2 != null && num != C0RG.A0C && num != C0RG.A00) {
                            InterfaceC21908AcS interfaceC21908AcS = this.A07;
                            if (interfaceC21908AcS != null) {
                                C6BA c6ba = this.A01;
                                if (c6ba != null) {
                                    ReactionsBarParams reactionsBarParams3 = this.A0D;
                                    c1gbA01 = reactionsBarParams3 != null ? c167107rj2.A01(c41681s6A002, c6ba, new DWD(interfaceC30142EAc), interfaceC21908AcS, reactionsBarParams3.A05) : null;
                                } else {
                                    thA16 = AnonymousClass001.A0L("Required value was null.");
                                    i = -929160386;
                                }
                            } else {
                                thA16 = AnonymousClass001.A0L("Required value was null.");
                                i = 345249339;
                            }
                            C0DX.A08(i, iA02);
                            throw thA16;
                        }
                        ReactionsBarParams reactionsBarParams4 = this.A0D;
                        if (reactionsBarParams4 != null) {
                            if (reactionsBarParams4.A0A && (c167107rj = this.A02) != null) {
                                InterfaceC21908AcS interfaceC21908AcS2 = this.A07;
                                if (interfaceC21908AcS2 != null) {
                                    C6BA c6ba2 = this.A01;
                                    if (c6ba2 != null) {
                                        DWE dwe = new DWE(interfaceC30142EAc);
                                        EnumMap enumMap = new EnumMap(C9Y6.class);
                                        InterfaceC164647mX interfaceC164647mX2 = ((C131016Ek) interfaceC21908AcS2).A00;
                                        StickerPackMetadata stickerPackMetadata = (StickerPackMetadata) interfaceC164647mX2.B09(C5WU.A00);
                                        if (stickerPackMetadata != null && stickerPackMetadata.A04 != null) {
                                            enumMap.put((EnumMap) C9Y6.A03, (C9Y6) true);
                                        }
                                        Context context = c41681s6A002.A0C;
                                        AbstractC165637oT.A12(context);
                                        List listA00 = C167107rj.A00(c41681s6A002, c6ba2, c167107rj, dwe, interfaceC21908AcS2, enumMap);
                                        int dimensionPixelSize3 = context.getResources().getDimensionPixelSize(2132344901);
                                        int i3 = C6EI.A0A(interfaceC164647mX2) ? 4 : 3;
                                        if (listA00.size() >= i3) {
                                            int iA05 = AbstractC22353AkE.A05(listA00, i3);
                                            if (i3 < iA05) {
                                                i3 = iA05;
                                            }
                                            size = i3 + 1;
                                        } else {
                                            size = listA00.size();
                                        }
                                        dimensionPixelSize = (size * context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190002)) + dimensionPixelSize3;
                                    } else {
                                        thA16 = AnonymousClass001.A0L("Required value was null.");
                                        i = 1878846808;
                                    }
                                } else {
                                    thA16 = AnonymousClass001.A0L("Required value was null.");
                                    i = 325598247;
                                }
                                C0DX.A08(i, iA02);
                                throw thA16;
                            }
                            dimensionPixelSize = 0;
                            int iIntValue = num.intValue();
                            if (iIntValue != 0 && iIntValue != 2) {
                                if (iIntValue != 3 && iIntValue != 1) {
                                    thA16 = C18N.A16();
                                    i = -1063551869;
                                    C0DX.A08(i, iA02);
                                    throw thA16;
                                }
                                ReactionsBarParams reactionsBarParams5 = this.A0D;
                                dimensionPixelOffset = reactionsBarParams5 != null ? reactionsBarParams5.A0A ? dimensionPixelSize : AbstractC93744aC.A05(this).getDimensionPixelOffset(C01882._name_removed__res_0x7f19015b) : 0;
                            }
                            Rect rectA07 = AbstractC22363AkO.A07(this);
                            if (AbstractC41561rs.A01(contextRequireContext2)) {
                                dimensionPixelSize2 = 0;
                            } else {
                                int i4 = rectA07.top;
                                Resources resourcesA05 = AbstractC93744aC.A05(this);
                                dimensionPixelSize2 = i4 != 0 ? resourcesA05.getDimensionPixelSize(C01882._name_removed__res_0x7f190079) + rectA07.top : resourcesA05.getDimensionPixelSize(C01882._name_removed__res_0x7f19001a);
                            }
                            int i5 = i2 + dimensionPixelSize2;
                            if (i5 > iA00) {
                                i5 = iA00;
                            }
                            if (i5 < dimensionPixelOffset) {
                                i5 = dimensionPixelOffset;
                            }
                            InterfaceC21908AcS interfaceC21908AcS3 = this.A07;
                            boolean z = (interfaceC21908AcS3 == null || (interfaceC164647mX = ((C131016Ek) interfaceC21908AcS3).A00) == null) ? false : ((AbstractC187088rA) interfaceC164647mX).A0F;
                            C200609fB c200609fB = new C200609fB();
                            c200609fB.A02 = contextRequireContext2;
                            c200609fB.A00 = Float.NEGATIVE_INFINITY;
                            c200609fB.A01 = Float.NEGATIVE_INFINITY;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A06 = c200609fB;
                            BZ1 bz1A05 = C22524An2.A05(c41681s6A002);
                            FbUserSession fbUserSession = this.A0C;
                            if (fbUserSession != null) {
                                C22524An2 c22524An2 = bz1A05.A01;
                                c22524An2.A05 = fbUserSession;
                                bz1A05.A02.set(5);
                                c22524An2.A06 = AbstractC165627oS.A0U(c1gbA01);
                                BitSet bitSet = bz1A05.A02;
                                bitSet.set(0);
                                C22524An2 c22524An22 = bz1A05.A01;
                                c22524An22.A00 = dimensionPixelSize;
                                bitSet.set(1);
                                ReactionsBarParams reactionsBarParams6 = this.A0D;
                                if (reactionsBarParams6 != null) {
                                    c22524An22.A0E = reactionsBarParams6.A07;
                                    bitSet.set(4);
                                    c22524An22.A08 = this.A05;
                                    bz1A05.A29("ReactionsAndActionDrawerComponentKey");
                                    ReactionsBarParams reactionsBarParams7 = this.A0D;
                                    if (reactionsBarParams7 != null) {
                                        String str2 = reactionsBarParams7.A04;
                                        C22524An2 c22524An23 = bz1A05.A01;
                                        c22524An23.A0C = str2;
                                        BitSet bitSet2 = bz1A05.A02;
                                        bitSet2.set(7);
                                        InterfaceC21908AcS interfaceC21908AcS4 = this.A07;
                                        c22524An23.A09 = interfaceC21908AcS4 != null ? ((C131016Ek) interfaceC21908AcS4).A00 : null;
                                        ReactionsBarColorStrategyParams reactionsBarColorStrategyParams = reactionsBarParams7.A02;
                                        c22524An23.A02 = reactionsBarColorStrategyParams.A00;
                                        bitSet2.set(8);
                                        c22524An23.A0A = interfaceC30142EAc;
                                        bitSet2.set(9);
                                        c22524An23.A03 = i5;
                                        bitSet2.set(10);
                                        c22524An23.A0D = reactionsBarParams7.A06;
                                        bitSet2.set(11);
                                        c22524An23.A0F = reactionsBarParams7.A08;
                                        bitSet2.set(2);
                                        c22524An23.A04 = reactionsBarColorStrategyParams.A01;
                                        bitSet2.set(12);
                                        if (num != C0RG.A01) {
                                            boolean z2 = num != C0RG.A00;
                                            c22524An23.A0H = z2;
                                            bitSet2.set(13);
                                            c22524An23.A0I = reactionsBarParams7.A0A;
                                            bitSet2.set(14);
                                            c22524An23.A0G = z;
                                            bitSet2.set(6);
                                            c22524An23.A01 = rectA07.right;
                                            bitSet2.set(3);
                                            c22524An23.A07 = c52052SjNewEventTrigger;
                                            c22524An23.A0B = this.A08;
                                            AbstractC22355AkG.A1H(bz1A05, new C187118rD(this, 10));
                                            AnonymousClass277 anonymousClass277 = AnonymousClass277.BOTTOM;
                                            ReactionsBarParams reactionsBarParams8 = this.A0D;
                                            if (reactionsBarParams8 != null) {
                                                bz1A05.A20(anonymousClass277, reactionsBarParams8.A00);
                                                LithoView lithoViewA03 = LithoView.A03(bz1A05.A2N(), c41681s6A002);
                                                C0DX.A08(2043174172, iA02);
                                                return lithoViewA03;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    C24750yX.A0O(str);
                }
            }
            C24750yX.A0O("params");
        }
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(687087665);
        super.onDestroy();
        if (this.A0B) {
            C93814aK c93814aK = this.A00;
            if (c93814aK == null) {
                C24750yX.A0O("viewOrientationLockHelper");
                throw C0RU.createAndThrow();
            }
            c93814aK.A05(-1);
        }
        C0DX.A08(-1753734481, iA02);
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-860029299);
        super.onDestroyView();
        CT7 ct7 = (CT7) C273418w.A0D(this.A0E);
        if (this.A0C == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        long j = CT7.A02;
        if (j != 0) {
            ct7.A01.flowEndCancel(j, CancelReason.USER_CANCELLED);
            CT7.A02 = 0L;
        }
        C0DX.A08(-240712451, iA02);
    }
}
