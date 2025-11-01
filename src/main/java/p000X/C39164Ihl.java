package p000X;

import android.util.Pair;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoPlayerParams;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ihl, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39164Ihl extends AbstractC36470HUl {
    public C189168vh A00;
    public C131276Fw A01;

    /* JADX WARN: Removed duplicated region for block: B:112:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01f8  */
    @Override // p000X.AbstractC36470HUl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A00(C41681s6 c41681s6, C6I3 c6i3, PlayerOrigin playerOrigin, C167227rv c167227rv, C6IX c6ix, C6J9 c6j9, C6IC c6ic, L6Q l6q, AnonymousClass899 anonymousClass899, String str) {
        String strA03;
        C167227rv c167227rvA07;
        InterfaceC84623wX interfaceC84623wX;
        long j;
        C167327sI c167327sIA06;
        ViewGroup viewGroup;
        C167327sI c167327sIA04;
        C167207rt c167207rt;
        C24750yX.A0G(c41681s6, 0);
        AbstractC22363AkO.A1U(c167227rv, c6j9, c6ic, anonymousClass899);
        AbstractC22360AkL.A1P(c6ix, playerOrigin);
        C24750yX.A0G(c6i3, 9);
        HUa hUa = new HUa();
        hUa.A00(c6ic);
        C131276Fw c131276Fw = this.A01;
        Pair pair = (Pair) c131276Fw.A0G.peekLast();
        if (pair == null || (c167207rt = (C167207rt) pair.first) == null || pair.second == null) {
            strA03 = c6j9.A03();
            c167227rvA07 = c131276Fw.A07(playerOrigin, strA03);
        } else {
            String str2 = c167207rt.A01;
            strA03 = c6j9.A03();
            if (C24750yX.areEqual(str2, strA03) && ((C167207rt) pair.first).A00.equals(playerOrigin)) {
                c167227rvA07 = (C167227rv) pair.second;
            }
        }
        if (c167227rvA07 != null && (c167327sIA04 = c167227rvA07.A04()) != null) {
            c167327sIA04.A1S();
        }
        c6j9.A02("GraphQLStoryProps");
        QLl qLl = JJE.A00;
        C6I3 c6i32 = C6I3.A0Q;
        InterfaceC44617Kzb interfaceC44617KzbA00 = qLl.A00(playerOrigin, (String) c6j9.A02("PlayerBehaviorKey"), C18O.A1W(c6i3, c6i32));
        FbUserSession fbUserSession = c6j9.A01;
        C24750yX.A0B(fbUserSession);
        VideoPlayerParams videoPlayerParams = c6j9.A03;
        C24750yX.A0B(videoPlayerParams);
        Object objA08 = C1CO.A08();
        boolean z = videoPlayerParams.A1i;
        if (z) {
            if (!videoPlayerParams.A1A) {
                if (!C24750yX.areEqual(C6I3.A0F.value, c6i3.value)) {
                    j = 36312995025787152L;
                    if (!C18N.A1X(objA08, j)) {
                        this.A01.A09(playerOrigin, strA03);
                        C40691JOi c40691JOi = new C40691JOi(this);
                        IVA iva = new IVA();
                        IJ2 ij2 = new IJ2(iva, c41681s6, 0, 0);
                        ij2.A03 = new String[]{"boundRichVideoPlayerEventBus", "defaultVideoState", "fbUserSession", "playbackController", "playerOrigin", "playerType", "richVideoPlayerParams"};
                        BitSet bitSetA1D = AbstractC93734aB.A1D(7);
                        ij2.A02 = bitSetA1D;
                        ij2.A01 = iva;
                        ij2.A00 = c41681s6;
                        bitSetA1D.clear();
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        iva.A00 = fbUserSession;
                        bitSetA1D.set(2);
                        iva.A00 = fbUserSession;
                        bitSetA1D.set(2);
                        iva.A00 = fbUserSession;
                        bitSetA1D.set(2);
                        iva.A03 = c167227rv;
                        bitSetA1D.set(1);
                        iva.A06 = l6q;
                        bitSetA1D.set(3);
                        iva.A05 = hUa;
                        bitSetA1D.set(0);
                        iva.A04 = c6j9;
                        bitSetA1D.set(6);
                        iva.A08 = c40691JOi;
                        iva.A02 = playerOrigin;
                        bitSetA1D.set(4);
                        iva.A01 = c6i3;
                        bitSetA1D.set(5);
                        iva.A07 = anonymousClass899;
                        float f = (float) c6j9.A00;
                        if (interfaceC44617KzbA00.AQV(f, z, false)) {
                            Boolean bool = true;
                            if (bool.equals(c6j9.A02("ForceVideoToFitContainer"))) {
                                ij2.A0b(100.0f);
                            }
                            if (interfaceC44617KzbA00.AQO(f, z, false)) {
                                ij2.A0r(((Number) c6j9.A02("ImmersiveVideoBottomOffset")) != null ? r0.intValue() : 0.0f);
                            }
                            ij2.A22(AnonymousClass277.HORIZONTAL, 0);
                            ij2.A0G();
                            if (AbstractC22358AkJ.A04(c41681s6.A0C) == 1) {
                                ij2.A0q(100.0f);
                            }
                        } else {
                            ij2.A25(C24750yX.areEqual(C6I3.A09.value, c6i3.value) ? C2GD.RELATIVE : C2GD.ABSOLUTE);
                            ij2.A0Q();
                        }
                        if (C24750yX.areEqual(C6I3.A09.value, c6i3.value) && (c167327sIA06 = c131276Fw.A06(playerOrigin, strA03)) != null && (viewGroup = c167327sIA06.A04) != null) {
                            int width = viewGroup.getWidth();
                            int height = viewGroup.getHeight();
                            ij2.A1J(width);
                            ij2.A19(height);
                            ij2.A0G();
                        }
                        if (PlayerOrigin.A0E.equals(playerOrigin)) {
                            ij2.A0N();
                        }
                        AbstractC88894Cm.A05(ij2.A02, ij2.A03, 7);
                        ij2.A0D();
                        return ij2.A01;
                    }
                } else if (!C18N.A1X(objA08, 36312995025721615L)) {
                    if (PlayerOrigin.A08.equals(playerOrigin)) {
                        objA08 = C1CO.A03();
                        j = 72340696807642889L;
                    }
                    if (!C18N.A1X(objA08, j)) {
                    }
                }
            }
        } else if ((!PlayerOrigin.A0r.equals(playerOrigin) || !C24750yX.areEqual(C6I3.A0F.value, c6i3.value)) && ((!PlayerOrigin.A08.equals(playerOrigin) || !C24750yX.areEqual(C6I3.A0F.value, c6i3.value)) && ((!PlayerOrigin.A0n.equals(playerOrigin) || !C24750yX.areEqual(C6I3.A0F.value, c6i3.value)) && (!C24750yX.areEqual(C6I3.A0F.value, c6i3.value) || !C18N.A1X(objA08, 36312995021789433L))))) {
            C24750yX.areEqual(c6i32.value, c6i3.value);
        }
        if (z) {
            this.A01.A09(playerOrigin, strA03);
        }
        C38686IVb c38686IVb = new C38686IVb();
        IJ3 ij3 = new IJ3(c38686IVb, c41681s6, 0, 0);
        ij3.A03 = new String[]{"boundRichVideoPlayerEventBus", "fbUserSession", "hideCoverImageOnScrollBack", "ifpc", "playerOrigin", "richVideoPlayerParams"};
        BitSet bitSetA1D2 = AbstractC93734aB.A1D(6);
        ij3.A02 = bitSetA1D2;
        ij3.A01 = c38686IVb;
        ij3.A00 = c41681s6;
        bitSetA1D2.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c38686IVb.A00 = fbUserSession;
        bitSetA1D2.set(1);
        c38686IVb.A00 = fbUserSession;
        bitSetA1D2.set(1);
        c38686IVb.A00 = fbUserSession;
        bitSetA1D2.set(1);
        c38686IVb.A05 = hUa;
        bitSetA1D2.set(0);
        ij3.A0R();
        C38686IVb c38686IVb2 = ij3.A01;
        c38686IVb2.A04 = c6j9;
        BitSet bitSet = ij3.A02;
        bitSet.set(5);
        c38686IVb2.A02 = playerOrigin;
        bitSet.set(4);
        boolean z2 = !videoPlayerParams.A1C;
        if (C18N.A1X(C1CO.A03(), 72340696807380742L) && c6i3 == C6I3.A0F && z) {
            c6j9.A02("AutoplayStateManager");
        }
        ij3.A01.A0A = z2;
        boolean z3 = interfaceC44617KzbA00.BSL() || (videoPlayerParams.A1A && !C18N.A1X(C1CO.A08(), 36312995034241371L));
        if (C18N.A1X(C1CO.A03(), 72340696807446279L) && c6i3 == C6I3.A0F && z) {
            c6j9.A02("AutoplayStateManager");
        }
        ij3.A01.A09 = z3;
        boolean z4 = true;
        Boolean bool2 = true;
        if (C24750yX.areEqual(c6j9.A02("ShowVideoCoverImageOnScrollBack"), bool2) || (!interfaceC44617KzbA00.BSN() && !videoPlayerParams.A1A)) {
            z4 = false;
        }
        ij3.A01.A0B = z4;
        ij3.A02.set(2);
        boolean z5 = !interfaceC44617KzbA00.AVL();
        C38686IVb c38686IVb3 = ij3.A01;
        c38686IVb3.A08 = z5;
        c38686IVb3.A03 = c6ix;
        c38686IVb3.A06 = anonymousClass899;
        c38686IVb3.A07 = interfaceC44617KzbA00;
        ij3.A02.set(3);
        ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342157971316942072L);
        boolean zEquals = bool2.equals(c6j9.A02("ShouldCropToFit"));
        if (interfaceC44617KzbA00.AIl()) {
            interfaceC84623wX = interfaceC44617KzbA00.D7V() ? InterfaceC84623wX.A01 : InterfaceC84623wX.A09;
            if (zEquals) {
                C24750yX.A0F(interfaceC84623wX);
            } else {
                interfaceC84623wX = InterfaceC84623wX.A05;
            }
        } else if (!videoPlayerParams.A1A || !C18N.A1X(C1CO.A08(), 36312995032602952L)) {
            interfaceC84623wX = ((HTG) C53F.A0P).A01;
        } else if (zEquals) {
            interfaceC84623wX = InterfaceC84623wX.A01;
        }
        ij3.A01.A01 = interfaceC84623wX;
        AbstractC88894Cm.A05(ij3.A02, ij3.A03, 6);
        ij3.A0D();
        return ij3.A01;
    }

    @Override // p000X.L6U
    public Integer AYz() {
        C1BN.A0A();
        return C18N.A1X(C1CO.A08(), 36310589834134185L) ? C0RG.A00 : C0RG.A0N;
    }

    @Override // p000X.L6U
    public String Awp() {
        return "CoverImagePluginDescriptor";
    }

    @Override // p000X.InterfaceC44345Kv6
    public boolean BZZ(C6I3 c6i3, PlayerOrigin playerOrigin, C6J9 c6j9) {
        Object objA02;
        boolean z = false;
        C18O.A1L(c6j9, 0, c6i3);
        C24750yX.A0B(c6j9.A01);
        if (!C18N.A1X(C1CO.A08(), 36312995034044762L) || ((objA02 = c6j9.A02("CoverImageParamsKey")) != null && (!(objA02 instanceof C2CD) || ((C2CD) objA02).A05 != null))) {
            VideoPlayerParams videoPlayerParams = c6j9.A03;
            z = true;
            if (!videoPlayerParams.A1A) {
                if (videoPlayerParams.A1i || !C24750yX.areEqual(C6I3.A09.value, c6i3.value)) {
                    return !HVB.A04(c6j9);
                }
                return false;
            }
        }
        return z;
    }
}
