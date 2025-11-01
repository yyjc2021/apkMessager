package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.composer.media.ComposerMedia;
import com.facebook.composer.system.model.ComposerModelImpl;
import com.facebook.inspiration.model.InspirationNavigationState;
import com.facebook.inspiration.model.InspirationState;
import com.facebook.ipc.composer.config.ComposerConfiguration;
import com.facebook.ipc.inspiration.config.InspirationConfiguration;
import com.facebook.ipc.inspiration.config.InspirationMultiCaptureReshootConfiguration;
import com.google.common.collect.ImmutableList;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Deprecated;

/* renamed from: X.Qp2 */
/* loaded from: classes10.dex */
public abstract class AbstractC54100Qp2 {
    public static WeakReference A00;

    public static final int A00(InterfaceC56063RvD interfaceC56063RvD) {
        InspirationMultiCaptureReshootConfiguration inspirationMultiCaptureReshootConfiguration;
        InspirationConfiguration inspirationConfigurationA00 = InterfaceC56063RvD.A00(interfaceC56063RvD, 0);
        if (inspirationConfigurationA00 != null && (inspirationMultiCaptureReshootConfiguration = inspirationConfigurationA00.A0j) != null) {
            int i = inspirationMultiCaptureReshootConfiguration.A00;
            if (Integer.valueOf(i) != null) {
                return i;
            }
        }
        throw AnonymousClass001.A0O();
    }

    public static final PhW A01(InterfaceC55655RmI interfaceC55655RmI) {
        C24750yX.A0G(interfaceC55655RmI, 0);
        ImmutableList immutableList = interfaceC55655RmI.Ata().A00;
        C24750yX.A0C(immutableList);
        return (PhW) AbstractC12100Xa.A0X(immutableList);
    }

    public static final PhW A02(InterfaceC55655RmI interfaceC55655RmI, InterfaceC55655RmI interfaceC55655RmI2) {
        C24750yX.A0I(interfaceC55655RmI, interfaceC55655RmI2);
        ImmutableList immutableList = interfaceC55655RmI.Ata().A00;
        if (immutableList.size() <= interfaceC55655RmI2.Ata().A00.size()) {
            return null;
        }
        C24750yX.A0C(immutableList);
        return (PhW) AbstractC12100Xa.A0X(immutableList);
    }

    public static final PhY A03(InterfaceC56063RvD interfaceC56063RvD) {
        InspirationConfiguration inspirationConfigurationA00 = InterfaceC56063RvD.A00(interfaceC56063RvD, 0);
        if (inspirationConfigurationA00 != null) {
            return inspirationConfigurationA00.At1();
        }
        return null;
    }

    public static final C53709QYp A04(PhW phW, InspirationNavigationState inspirationNavigationState) {
        C24750yX.A0G(inspirationNavigationState, 0);
        C53709QYp c53709QYp = new C53709QYp(inspirationNavigationState);
        ImmutableList immutableList = inspirationNavigationState.A00;
        C24750yX.A0C(immutableList);
        c53709QYp.A00(A07(phW, immutableList));
        return c53709QYp;
    }

    public static final C54001QlO A05(PhY phY, InterfaceC55659RmM interfaceC55659RmM, String str) {
        C24750yX.A0G(interfaceC55659RmM, 0);
        EnumC52189Peu enumC52189Peu = EnumC52189Peu.A06;
        C54001QlO c54001QlO = new C54001QlO(interfaceC55659RmM.Atf());
        c54001QlO.A03(phY);
        c54001QlO.A09(str);
        c54001QlO.A04(enumC52189Peu);
        return c54001QlO;
    }

    public static final EnumC52189Peu A06(InterfaceC56063RvD interfaceC56063RvD) {
        C24750yX.A0G(interfaceC56063RvD, 0);
        InterfaceC55659RmM interfaceC55659RmM = (InterfaceC55659RmM) interfaceC56063RvD;
        if (A0f(interfaceC55659RmM)) {
            return EnumC52189Peu.A07;
        }
        InspirationState inspirationStateAtf = interfaceC55659RmM.Atf();
        EnumC52189Peu enumC52189PeuB1K = inspirationStateAtf.B1K();
        if (enumC52189PeuB1K == EnumC52189Peu.A09 || enumC52189PeuB1K == EnumC52189Peu.A0B || enumC52189PeuB1K == EnumC52189Peu.A03) {
            return enumC52189PeuB1K;
        }
        int iOrdinal = inspirationStateAtf.ApY().ordinal();
        return iOrdinal != 42 ? iOrdinal != 43 ? iOrdinal != 39 ? EnumC52189Peu.A06 : EnumC52189Peu.A05 : EnumC52189Peu.A0A : EnumC52189Peu.A04;
    }

    public static final ImmutableList A07(PhW phW, ImmutableList immutableList) {
        C24750yX.A0G(phW, 1);
        ImmutableList.Builder builder = ImmutableList.builder();
        builder.addAll(immutableList.iterator());
        builder.add((Object) phW);
        return C1C4.A01(builder);
    }

    public static final ImmutableList A08(PhW phW, ImmutableList immutableList) {
        return (immutableList.isEmpty() || AbstractC12100Xa.A0W(immutableList) != phW) ? immutableList : A0B(immutableList);
    }

    public static final ImmutableList A09(PhW phW, ImmutableList immutableList) {
        Object next;
        C24750yX.A0G(phW, 1);
        if (immutableList.isEmpty()) {
            return immutableList;
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator<E> it = immutableList.iterator();
        while (it.hasNext() && (next = it.next()) != phW) {
            arrayListA0t.add(next);
        }
        return AbstractC07670Bu.A00(arrayListA0t);
    }

    public static final ImmutableList A0A(PhW phW, ImmutableList immutableList) {
        if (immutableList.isEmpty()) {
            return immutableList;
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator<E> it = immutableList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (next != phW) {
                arrayListA0t.add(next);
            }
        }
        return AbstractC07670Bu.A00(arrayListA0t);
    }

    public static final ImmutableList A0B(ImmutableList immutableList) {
        return immutableList.isEmpty() ? immutableList : AbstractC07670Bu.A00(AbstractC12100Xa.A0t(immutableList, 1));
    }

    public static final void A0C(Context context, String str, int i, long j) throws Resources.NotFoundException {
        C40289J8k c40289J8k;
        C24750yX.A0G(context, 2);
        int iCeil = (int) Math.ceil(AbstractC36437HSs.A00(j));
        String quantityString = context.getResources().getQuantityString(i, iCeil, AnonymousClass001.A1Z(iCeil));
        C24750yX.A0C(quantityString);
        C41681s6 c41681s6 = new C41681s6(context);
        WeakReference weakReference = A00;
        if (weakReference != null && (c40289J8k = (C40289J8k) weakReference.get()) != null && c40289J8k.A00.A0A) {
            c40289J8k.A00();
        }
        C41693Jlu c41693JluA00 = AbstractC40386JCd.A00(c41681s6);
        I10 i10A00 = AbstractC40385JCc.A00(c41681s6);
        i10A00.A04.A02 = quantityString;
        c41693JluA00.A00 = i10A00;
        WeakReference weakReferenceA1C = AbstractC93734aB.A1C(c41693JluA00.A01(CallerContext.A0B(str)));
        A00 = weakReferenceA1C;
        C40289J8k c40289J8k2 = (C40289J8k) weakReferenceA1C.get();
        if (c40289J8k2 != null) {
            c40289J8k2.A01();
        }
    }

    public static final void A0D(PhW phW, InterfaceC55655RmI interfaceC55655RmI, InterfaceC55656RmJ interfaceC55656RmJ) {
        C24750yX.A0G(interfaceC55655RmI, 1);
        InspirationNavigationState inspirationNavigationStateAta = interfaceC55655RmI.Ata();
        ImmutableList immutableList = inspirationNavigationStateAta.A00;
        C24750yX.A0C(immutableList);
        if (immutableList.isEmpty() || AbstractC12100Xa.A0W(immutableList) != phW) {
            C18960nH.A0G("InspirationNavigationUtil", "Trying to pop wrong back stack entry");
            return;
        }
        ImmutableList immutableListA0B = A0B(immutableList);
        C53709QYp c53709QYp = new C53709QYp(inspirationNavigationStateAta);
        c53709QYp.A00(immutableListA0B);
        c53709QYp.A07 = true;
        interfaceC55656RmJ.D0A(new InspirationNavigationState(c53709QYp));
    }

    public static final void A0E(PhW phW, InterfaceC55655RmI interfaceC55655RmI, InterfaceC55667RmU interfaceC55667RmU) {
        C24750yX.A0I(interfaceC55667RmU, interfaceC55655RmI);
        InspirationNavigationState inspirationNavigationStateAta = interfaceC55655RmI.Ata();
        ImmutableList immutableList = inspirationNavigationStateAta.A00;
        C24750yX.A0C(immutableList);
        ImmutableList immutableListA07 = A07(phW, immutableList);
        C53709QYp c53709QYp = new C53709QYp(inspirationNavigationStateAta);
        c53709QYp.A00(immutableListA07);
        ((InterfaceC55656RmJ) interfaceC55667RmU).D0A(new InspirationNavigationState(c53709QYp));
    }

    public static final void A0F(PhW phW, InterfaceC55655RmI interfaceC55655RmI, InterfaceC55667RmU interfaceC55667RmU) {
        C18O.A1K(interfaceC55667RmU, 0, interfaceC55655RmI);
        InspirationNavigationState inspirationNavigationStateAta = interfaceC55655RmI.Ata();
        ImmutableList immutableList = inspirationNavigationStateAta.A00;
        C24750yX.A0C(immutableList);
        ImmutableList immutableListA08 = A08(phW, immutableList);
        C53709QYp c53709QYp = new C53709QYp(inspirationNavigationStateAta);
        c53709QYp.A00(immutableListA08);
        c53709QYp.A07 = false;
        ((InterfaceC55656RmJ) interfaceC55667RmU).D0A(new InspirationNavigationState(c53709QYp));
    }

    public static final void A0G(PhW phW, Xhd xhd, String str, boolean z, boolean z2, boolean z3) {
        ImmutableList immutableList;
        C18O.A1K(xhd, 0, phW);
        InterfaceC55668RmV interfaceC55668RmV = (InterfaceC55668RmV) xhd;
        if (((InterfaceC55655RmI) interfaceC55668RmV.B0p()).Ata().A00.contains(phW)) {
            do {
                InspirationNavigationState inspirationNavigationStateAta = ((InterfaceC55655RmI) interfaceC55668RmV.B0p()).Ata();
                InterfaceC55656RmJ interfaceC55656RmJ = (InterfaceC55656RmJ) ((InterfaceC55669RmW) interfaceC55668RmV).B1P().Bks(str);
                C53709QYp c53709QYp = new C53709QYp(inspirationNavigationStateAta);
                immutableList = inspirationNavigationStateAta.A00;
                C24750yX.A0C(immutableList);
                c53709QYp.A00(A0B(immutableList));
                c53709QYp.A07 = false;
                c53709QYp.A03 = z;
                c53709QYp.A04 = z2;
                c53709QYp.A02 = z3;
                interfaceC55656RmJ.D0A(new InspirationNavigationState(c53709QYp));
                ((InterfaceC55667RmU) interfaceC55656RmJ).CtZ();
            } while (AbstractC12100Xa.A0W(immutableList) != phW);
        }
    }

    public static final void A0H(PhW phW, InterfaceC55668RmV interfaceC55668RmV, String str) {
        AbstractC93764aE.A13(interfaceC55668RmV, str, phW);
        InterfaceC55655RmI interfaceC55655RmI = (InterfaceC55655RmI) interfaceC55668RmV.B0p();
        ImmutableList immutableList = interfaceC55655RmI.Ata().A00;
        C24750yX.A0C(immutableList);
        if (immutableList.isEmpty() || AbstractC12100Xa.A0W(immutableList) != phW) {
            C18960nH.A0G("InspirationNavigationUtil", "Trying to pop wrong back stack entry");
            return;
        }
        InterfaceC55656RmJ interfaceC55656RmJ = (InterfaceC55656RmJ) ((InterfaceC55669RmW) interfaceC55668RmV).B1P().Bkq(str);
        A0D(phW, interfaceC55655RmI, interfaceC55656RmJ);
        ((InterfaceC55667RmU) interfaceC55656RmJ).CtZ();
    }

    public static final void A0I(PhY phY, InterfaceC55659RmM interfaceC55659RmM, InterfaceC55667RmU interfaceC55667RmU, String str) {
        C24750yX.A0I(interfaceC55667RmU, interfaceC55659RmM);
        ((InterfaceC55660RmN) interfaceC55667RmU).D0B(new InspirationState(A05(phY, interfaceC55659RmM, str)));
    }

    @Deprecated(message = "Use other updateFormatMode")
    public static final void A0J(PhY phY, InterfaceC55668RmV interfaceC55668RmV, String str) {
        C24750yX.A0G(interfaceC55668RmV, 0);
        InterfaceC55667RmU interfaceC55667RmUBks = ((InterfaceC55669RmW) interfaceC55668RmV).B1P().Bks(str);
        A0I(phY, (InterfaceC55659RmM) interfaceC55668RmV.B0p(), interfaceC55667RmUBks, XplatRemoteAsset.UNKNOWN);
        interfaceC55667RmUBks.CtZ();
    }

    public static final boolean A0K(ComposerModelImpl composerModelImpl) {
        C24750yX.A0G(composerModelImpl, 0);
        return (composerModelImpl.AyH().isEmpty() && composerModelImpl.BDV() == null) ? false : true;
    }

    public static final boolean A0L(InterfaceC55650RmD interfaceC55650RmD) {
        C24750yX.A0G(interfaceC55650RmD, 0);
        EnumC52187Pes enumC52187PesA01 = ((InterfaceC55653RmG) interfaceC55650RmD).AtX().A01();
        C24750yX.A0C(enumC52187PesA01);
        if (interfaceC55650RmD.Adi().AeA() != C0RG.A00) {
            return false;
        }
        InterfaceC55659RmM interfaceC55659RmM = (InterfaceC55659RmM) interfaceC55650RmD;
        return (!A0f(interfaceC55659RmM) || enumC52187PesA01 == EnumC52187Pes.A08 || interfaceC55659RmM.Atf().A0o) ? false : true;
    }

    public static final boolean A0M(InterfaceC55650RmD interfaceC55650RmD, InterfaceC55650RmD interfaceC55650RmD2) {
        C24750yX.A0G(interfaceC55650RmD2, 1);
        Integer numAeA = interfaceC55650RmD.Adi().AeA();
        Integer num = C0RG.A01;
        return numAeA != num && interfaceC55650RmD2.Adi().AeA() == num;
    }

    public static final boolean A0N(InterfaceC55650RmD interfaceC55650RmD, InterfaceC55650RmD interfaceC55650RmD2) {
        return interfaceC55650RmD.Adi().AeA() == C0RG.A0Y && interfaceC55650RmD2.Adi().AeA() == C0RG.A01;
    }

    public static final boolean A0O(PhW phW, InspirationNavigationState inspirationNavigationState, InspirationNavigationState inspirationNavigationState2) {
        boolean zA0Q = C24750yX.A0Q(0, inspirationNavigationState, inspirationNavigationState2);
        int size = inspirationNavigationState2.A00.size();
        ImmutableList immutableList = inspirationNavigationState.A00;
        if (size >= immutableList.size() || AbstractC12100Xa.A0W(immutableList) != phW) {
            return false;
        }
        return zA0Q;
    }

    public static final boolean A0P(PhW phW, InterfaceC55655RmI interfaceC55655RmI) {
        C24750yX.A0G(interfaceC55655RmI, 0);
        ImmutableList immutableList = interfaceC55655RmI.Ata().A00;
        C24750yX.A0C(immutableList);
        return AbstractC12100Xa.A0X(immutableList) == phW;
    }

    public static final boolean A0Q(PhY phY, InterfaceC55659RmM interfaceC55659RmM, InterfaceC55659RmM interfaceC55659RmM2) {
        boolean zA0Q = C24750yX.A0Q(0, interfaceC55659RmM, interfaceC55659RmM2);
        if (interfaceC55659RmM.Atf().ApY() == phY || interfaceC55659RmM2.Atf().ApY() != phY) {
            return false;
        }
        return zA0Q;
    }

    public static final boolean A0R(InterfaceC55655RmI interfaceC55655RmI) {
        C24750yX.A0G(interfaceC55655RmI, 0);
        return interfaceC55655RmI.Ata().A00.contains(PhW.A0V);
    }

    @Deprecated(message = "")
    public static final boolean A0S(InterfaceC55655RmI interfaceC55655RmI) {
        C24750yX.A0G(interfaceC55655RmI, 0);
        return A0U(interfaceC55655RmI) || !(((InterfaceC55659RmM) interfaceC55655RmI).Atf().A04 == Integer.MIN_VALUE || A0R(interfaceC55655RmI));
    }

    public static final boolean A0T(InterfaceC55655RmI interfaceC55655RmI) {
        C24750yX.A0G(interfaceC55655RmI, 0);
        return A0d((InterfaceC55659RmM) interfaceC55655RmI) && A0S(interfaceC55655RmI);
    }

    public static final boolean A0U(InterfaceC55655RmI interfaceC55655RmI) {
        C24750yX.A0G(interfaceC55655RmI, 0);
        return ((InterfaceC55659RmM) interfaceC55655RmI).Atf().A04 != Integer.MIN_VALUE && A0R(interfaceC55655RmI);
    }

    public static final boolean A0V(InterfaceC55655RmI interfaceC55655RmI) {
        C24750yX.A0G(interfaceC55655RmI, 0);
        InterfaceC55659RmM interfaceC55659RmM = (InterfaceC55659RmM) interfaceC55655RmI;
        return (!A0d(interfaceC55659RmM) || interfaceC55659RmM.Atf().A04 == Integer.MIN_VALUE || A0R(interfaceC55655RmI)) ? false : true;
    }

    public static final boolean A0W(InterfaceC55655RmI interfaceC55655RmI, InterfaceC55655RmI interfaceC55655RmI2) {
        boolean zA0Q = C24750yX.A0Q(0, interfaceC55655RmI, interfaceC55655RmI2);
        if (A0U(interfaceC55655RmI) && A0c((InterfaceC55659RmM) interfaceC55655RmI2)) {
            return zA0Q;
        }
        return false;
    }

    public static final boolean A0X(InterfaceC55655RmI interfaceC55655RmI, InterfaceC55655RmI interfaceC55655RmI2) {
        boolean zA0Q = C24750yX.A0Q(0, interfaceC55655RmI, interfaceC55655RmI2);
        if (A0c((InterfaceC55659RmM) interfaceC55655RmI) && A0U(interfaceC55655RmI2)) {
            return zA0Q;
        }
        return false;
    }

    public static final boolean A0Y(InterfaceC55658RmL interfaceC55658RmL) {
        C24750yX.A0G(interfaceC55658RmL, 0);
        return C24750yX.areEqual(interfaceC55658RmL.Ate().A02, ECE.A00(28));
    }

    public static final boolean A0Z(InterfaceC55658RmL interfaceC55658RmL, InterfaceC55658RmL interfaceC55658RmL2) {
        boolean zA0Q = C24750yX.A0Q(0, interfaceC55658RmL, interfaceC55658RmL2);
        if (!interfaceC55658RmL2.Ate().A05 || interfaceC55658RmL.Ate().A05) {
            return false;
        }
        return zA0Q;
    }

    public static final boolean A0a(InterfaceC55659RmM interfaceC55659RmM) {
        C24750yX.A0G(interfaceC55659RmM, 0);
        PhY phYApY = interfaceC55659RmM.Atf().ApY();
        return phYApY == PhY.A0G || phYApY == PhY.A0P;
    }

    public static final boolean A0b(InterfaceC55659RmM interfaceC55659RmM) {
        C24750yX.A0G(interfaceC55659RmM, 0);
        return PhY.A0O == interfaceC55659RmM.Atf().ApY();
    }

    public static final boolean A0c(InterfaceC55659RmM interfaceC55659RmM) {
        C24750yX.A0G(interfaceC55659RmM, 0);
        return interfaceC55659RmM.Atf().A04 == Integer.MIN_VALUE;
    }

    @Deprecated(message = "New code should be isolated to InspirationCameraFragment or\n        InspirationEditorFragment. In that scenario, you should not have to check\n        isInPostCaptureStep anymore. Please avoid adding more calls to this method.")
    public static final boolean A0d(InterfaceC55659RmM interfaceC55659RmM) {
        C24750yX.A0G(interfaceC55659RmM, 0);
        return interfaceC55659RmM.Atf().A0p;
    }

    public static final boolean A0e(InterfaceC55659RmM interfaceC55659RmM) {
        C24750yX.A0G(interfaceC55659RmM, 0);
        InspirationState inspirationStateAtf = interfaceC55659RmM.Atf();
        return (inspirationStateAtf.A0p ^ true) && inspirationStateAtf.A0o;
    }

    @Deprecated(message = "New code should be isolated to InspirationCameraFragment or\n        InspirationEditorFragment. In that scenario, you should not have to check\n        isInPreCaptureStep anymore. Please avoid adding more calls to this method.")
    public static final boolean A0f(InterfaceC55659RmM interfaceC55659RmM) {
        C24750yX.A0G(interfaceC55659RmM, 0);
        return !interfaceC55659RmM.Atf().A0p;
    }

    public static final boolean A0g(InterfaceC55659RmM interfaceC55659RmM) {
        C24750yX.A0G(interfaceC55659RmM, 0);
        return interfaceC55659RmM.Atf().A0q;
    }

    public static final boolean A0h(InterfaceC55659RmM interfaceC55659RmM, InterfaceC55659RmM interfaceC55659RmM2) {
        boolean zA0Q = C24750yX.A0Q(0, interfaceC55659RmM, interfaceC55659RmM2);
        if (!interfaceC55659RmM.Atf().A0o || interfaceC55659RmM2.Atf().A0o) {
            return false;
        }
        return zA0Q;
    }

    public static final boolean A0i(InterfaceC55659RmM interfaceC55659RmM, InterfaceC55659RmM interfaceC55659RmM2) {
        boolean zA0Q = C24750yX.A0Q(0, interfaceC55659RmM, interfaceC55659RmM2);
        if (A0c(interfaceC55659RmM) || !A0c(interfaceC55659RmM2)) {
            return false;
        }
        return zA0Q;
    }

    public static final boolean A0j(InterfaceC55659RmM interfaceC55659RmM, InterfaceC55659RmM interfaceC55659RmM2) {
        boolean zA0Q = C24750yX.A0Q(0, interfaceC55659RmM, interfaceC55659RmM2);
        if (interfaceC55659RmM.Atf().A0u || !interfaceC55659RmM2.Atf().A0u) {
            return false;
        }
        return zA0Q;
    }

    public static final boolean A0k(InterfaceC56063RvD interfaceC56063RvD) {
        C24750yX.A0G(interfaceC56063RvD, 0);
        return PhY.A0O == A03(interfaceC56063RvD) || A0n(interfaceC56063RvD) || A0p(interfaceC56063RvD) || PhY.A0P == A03(interfaceC56063RvD) || A0g((InterfaceC55659RmM) interfaceC56063RvD) || A0l(interfaceC56063RvD) || A0o(interfaceC56063RvD) || A0u(interfaceC56063RvD);
    }

    public static final boolean A0l(InterfaceC56063RvD interfaceC56063RvD) {
        InspirationConfiguration inspirationConfigurationA00 = InterfaceC56063RvD.A00(interfaceC56063RvD, 0);
        if (inspirationConfigurationA00 != null) {
            return inspirationConfigurationA00.A2C;
        }
        return false;
    }

    public static final boolean A0m(InterfaceC56063RvD interfaceC56063RvD) {
        InspirationConfiguration inspirationConfiguration;
        C24750yX.A0G(interfaceC56063RvD, 0);
        return A0q(interfaceC56063RvD) && (inspirationConfiguration = interfaceC56063RvD.Afo().A11) != null && inspirationConfiguration.A04 == 0;
    }

    public static final boolean A0n(InterfaceC56063RvD interfaceC56063RvD) {
        InspirationConfiguration inspirationConfigurationA00 = InterfaceC56063RvD.A00(interfaceC56063RvD, 0);
        return inspirationConfigurationA00 != null && inspirationConfigurationA00.A2P && inspirationConfigurationA00.A2L;
    }

    public static final boolean A0o(InterfaceC56063RvD interfaceC56063RvD) {
        InspirationConfiguration inspirationConfigurationA00 = InterfaceC56063RvD.A00(interfaceC56063RvD, 0);
        return inspirationConfigurationA00 != null && inspirationConfigurationA00.A2y && inspirationConfigurationA00.A2L;
    }

    public static final boolean A0p(InterfaceC56063RvD interfaceC56063RvD) {
        C24750yX.A0G(interfaceC56063RvD, 0);
        return PhY.A0Q == A03(interfaceC56063RvD) || PhY.A0Y == A03(interfaceC56063RvD);
    }

    public static final boolean A0q(InterfaceC56063RvD interfaceC56063RvD) {
        InspirationConfiguration inspirationConfigurationA00 = InterfaceC56063RvD.A00(interfaceC56063RvD, 0);
        return inspirationConfigurationA00 != null && inspirationConfigurationA00.A2K;
    }

    public static final boolean A0r(InterfaceC56063RvD interfaceC56063RvD) {
        InspirationConfiguration inspirationConfigurationA00 = InterfaceC56063RvD.A00(interfaceC56063RvD, 0);
        return (inspirationConfigurationA00 == null || inspirationConfigurationA00.A0j == null) ? false : true;
    }

    public static final boolean A0s(InterfaceC56063RvD interfaceC56063RvD) {
        C24750yX.A0G(interfaceC56063RvD, 0);
        return C53891Qi7.A03.A0B((InterfaceC55653RmG) interfaceC56063RvD);
    }

    public static final boolean A0t(InterfaceC56063RvD interfaceC56063RvD) {
        InspirationConfiguration inspirationConfigurationA00 = InterfaceC56063RvD.A00(interfaceC56063RvD, 0);
        return inspirationConfigurationA00 != null && inspirationConfigurationA00.A3c;
    }

    public static final boolean A0u(InterfaceC56063RvD interfaceC56063RvD) {
        InspirationConfiguration inspirationConfigurationA00 = InterfaceC56063RvD.A00(interfaceC56063RvD, 0);
        return (inspirationConfigurationA00 != null ? inspirationConfigurationA00.At1() : null) == PhY.A1A && inspirationConfigurationA00.BAd().contains("TEXT_BASE");
    }

    public static final boolean A0v(InterfaceC56063RvD interfaceC56063RvD) {
        InspirationConfiguration inspirationConfigurationA00 = InterfaceC56063RvD.A00(interfaceC56063RvD, 0);
        if (inspirationConfigurationA00 != null) {
            return inspirationConfigurationA00.A2Z;
        }
        throw AnonymousClass001.A0O();
    }

    public static final boolean A0w(InterfaceC56063RvD interfaceC56063RvD) {
        InspirationConfiguration inspirationConfigurationA00 = InterfaceC56063RvD.A00(interfaceC56063RvD, 0);
        if (inspirationConfigurationA00 != null) {
            return inspirationConfigurationA00.A2n;
        }
        return false;
    }

    public static final boolean A0x(InterfaceC56063RvD interfaceC56063RvD) {
        InspirationConfiguration inspirationConfigurationA00 = InterfaceC56063RvD.A00(interfaceC56063RvD, 0);
        if (inspirationConfigurationA00 != null) {
            return inspirationConfigurationA00.A3c;
        }
        throw AnonymousClass001.A0O();
    }

    public static final boolean A0y(InterfaceC56063RvD interfaceC56063RvD) {
        C24750yX.A0G(interfaceC56063RvD, 0);
        return A13(interfaceC56063RvD) && interfaceC56063RvD.Afo().A19.size() > 1;
    }

    public static final boolean A0z(InterfaceC56063RvD interfaceC56063RvD) {
        InspirationConfiguration inspirationConfigurationA00 = InterfaceC56063RvD.A00(interfaceC56063RvD, 0);
        return (inspirationConfigurationA00 == null || inspirationConfigurationA00.A0U == null) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean A10(InterfaceC56063RvD interfaceC56063RvD) {
        C24750yX.A0G(interfaceC56063RvD, 0);
        if (A13(interfaceC56063RvD)) {
            ImmutableList immutableList = interfaceC56063RvD.Afo().A19;
            if (immutableList.size() == 1 && AbstractC54084QoI.A01((ComposerMedia) immutableList.get(0))) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean A11(InterfaceC56063RvD interfaceC56063RvD) {
        C24750yX.A0G(interfaceC56063RvD, 0);
        if (A13(interfaceC56063RvD)) {
            ImmutableList immutableList = interfaceC56063RvD.Afo().A19;
            if (immutableList.size() == 1 && !AbstractC54084QoI.A01((ComposerMedia) immutableList.get(0))) {
                return true;
            }
        }
        return false;
    }

    public static final boolean A12(InterfaceC56063RvD interfaceC56063RvD) {
        InspirationConfiguration inspirationConfigurationA00 = InterfaceC56063RvD.A00(interfaceC56063RvD, 0);
        if (inspirationConfigurationA00 != null) {
            return inspirationConfigurationA00.Al4().A0R;
        }
        throw AnonymousClass001.A0O();
    }

    public static final boolean A13(InterfaceC56063RvD interfaceC56063RvD) {
        ComposerConfiguration composerConfigurationAfo = interfaceC56063RvD.Afo();
        InspirationConfiguration inspirationConfiguration = composerConfigurationAfo.A11;
        if (inspirationConfiguration != null) {
            return (inspirationConfiguration.A2n || inspirationConfiguration.A0U != null || composerConfigurationAfo.A19.isEmpty()) ? false : true;
        }
        throw AnonymousClass001.A0O();
    }
}
