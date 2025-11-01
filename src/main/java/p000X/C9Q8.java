package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Q8, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9Q8 extends AbstractC63432tz {
    public static final AbstractC188128tk A0K = new AbstractC188128tk() { // from class: X.9V5
    };

    @Comparable(type = 0)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public float A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C6I4 A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C6I3 A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public PlayerOrigin A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C167327sI A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C89A A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C167227rv A07;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public AbstractC188128tk A08;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC162837jT A09;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC22232AiA A0A;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C6J9 A0B;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C6IC A0C;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C89C A0D;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public ImmutableList A0E;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A0F;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE, varArg = "scheduledRunnable")
    public List A0G;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0H;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0I;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0J;

    public C9Q8() {
        super("GrootVideoNoFromMeasureComponent");
        this.A08 = A0K;
        this.A0F = "playback_default";
        this.A0G = Collections.emptyList();
        this.A0I = true;
    }

    public static C9JE A05(C41681s6 c41681s6) {
        C9Q8 c9q8 = new C9Q8();
        C9JE c9je = new C9JE(c9q8, c41681s6, 0, 0);
        c9je.A03 = new String[]{"channelEligibility", "defaultVideoState", "fbGrootPlayer", "fbGrootPlayerEventListenersHelper", "playerOrigin", "richVideoPlayerEventBus", "richVideoPlayerParams", "videoPlayerAspectRatio"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(8);
        c9je.A02 = bitSetA1D;
        c9je.A01 = c9q8;
        c9je.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c9je;
    }

    public static ABF A06(C41681s6 c41681s6) {
        return (ABF) AbstractC63432tz.A0C(c41681s6);
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ InterfaceC44101Kr7 A0O() {
        return new ABF();
    }

    @Override // p000X.AbstractC63432tz
    public void A0V(C41681s6 c41681s6) {
        C187058r7 c187058r7 = new C187058r7();
        C187058r7 c187058r72 = new C187058r7();
        C187058r7 c187058r73 = new C187058r7();
        C187058r7 c187058r74 = new C187058r7();
        C187058r7 c187058r75 = new C187058r7();
        C187058r7 c187058r76 = new C187058r7();
        C6J9 c6j9 = this.A0B;
        C167327sI c167327sI = this.A05;
        C89A c89a = this.A06;
        AbstractC188128tk abstractC188128tk = this.A08;
        InterfaceC22232AiA interfaceC22232AiA = this.A0A;
        AbstractC93764aE.A13(c41681s6, c6j9, c167327sI);
        C89I.A08(c41681s6, c6j9, c167327sI, c89a, abstractC188128tk, interfaceC22232AiA, null, c187058r7, c187058r72, c187058r73, c187058r74, c187058r75, c187058r76);
        A06(c41681s6).A04 = (C89M) c187058r7.A00;
        A06(c41681s6).A02 = (C89N) c187058r72.A00;
        A06(c41681s6).A01 = (C89O) c187058r73.A00;
        A06(c41681s6).A03 = (C89P) c187058r74.A00;
        A06(c41681s6).A05 = (C186198pb) c187058r75.A00;
        A06(c41681s6).A00 = (C89L) c187058r76.A00;
    }

    @Override // p000X.AbstractC63432tz
    public void A0Z(InterfaceC44101Kr7 interfaceC44101Kr7, InterfaceC44101Kr7 interfaceC44101Kr72) {
        ABF abf = (ABF) interfaceC44101Kr7;
        ABF abf2 = (ABF) interfaceC44101Kr72;
        abf.A03 = abf2.A03;
        abf.A05 = abf2.A05;
        abf.A02 = abf2.A02;
        abf.A01 = abf2.A01;
        abf.A00 = abf2.A00;
        abf.A04 = abf2.A04;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C197099Qc();
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C197099Qc c197099Qc = (C197099Qc) AbstractC165617oR.A0K(c41681s6);
        HVF hvf = (HVF) obj;
        C6J9 c6j9 = this.A0B;
        C167327sI c167327sI = this.A05;
        C6IC c6ic = this.A0C;
        C6I4 c6i4 = this.A02;
        C89A c89a = this.A06;
        float f = this.A00;
        C167227rv c167227rv = this.A07;
        boolean z = this.A0I;
        AbstractC188128tk abstractC188128tk = this.A08;
        C6I3 c6i3 = this.A03;
        boolean z2 = this.A0H;
        boolean z3 = this.A0J;
        List list = this.A0G;
        InterfaceC162837jT interfaceC162837jT = this.A09;
        ImmutableList immutableList = this.A0E;
        C89C c89c = this.A0D;
        C89L c89l = A06(c41681s6).A00;
        C89M c89m = A06(c41681s6).A04;
        C89N c89n = A06(c41681s6).A02;
        C89O c89o = A06(c41681s6).A01;
        C89P c89p = A06(c41681s6).A03;
        C186198pb c186198pb = A06(c41681s6).A05;
        C88b c88b = c197099Qc.A02;
        Integer num = c197099Qc.A03;
        AtomicBoolean atomicBoolean = c197099Qc.A05;
        C18Q.A0W(hvf, c6j9, c167327sI);
        C24750yX.A0G(c88b, 35);
        C02M.A05("GrootVideoNoFromMeasureComponentSpec.onMount", -1290894001);
        if (c6i4 == null) {
            try {
                c6i4 = C6I4.A05;
            } catch (Throwable th) {
                C02M.A00(2081351092);
                throw th;
            }
        }
        if (atomicBoolean == null) {
            atomicBoolean = new AtomicBoolean(false);
        }
        C89I.A06(c41681s6, hvf, c6j9, c167327sI, c6ic, c6i4, c89a, f, c167227rv, z, abstractC188128tk, null, null, null, c6i3, false, null, false, z2, 0, z3, 0, list, interfaceC162837jT, immutableList, null, null, c89c, false, c89m, c89n, c89o, c89p, c89l, c186198pb, null, null, null, null, c88b, num, atomicBoolean);
        C02M.A00(1776822763);
    }

    @Override // p000X.AbstractC63432tz
    public void A0v(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C197099Qc c197099Qc = (C197099Qc) AbstractC165617oR.A0K(c41681s6);
        HVF hvf = (HVF) obj;
        C6J9 c6j9 = this.A0B;
        C167327sI c167327sI = this.A05;
        C6IC c6ic = this.A0C;
        C89A c89a = this.A06;
        C167227rv c167227rv = this.A07;
        AbstractC188128tk abstractC188128tk = this.A08;
        boolean z = this.A0H;
        C6I3 c6i3 = this.A03;
        ImmutableList immutableList = this.A0E;
        C89L c89l = A06(c41681s6).A00;
        C89M c89m = A06(c41681s6).A04;
        C89N c89n = A06(c41681s6).A02;
        C89P c89p = A06(c41681s6).A03;
        C186198pb c186198pb = A06(c41681s6).A05;
        View.OnLayoutChangeListener onLayoutChangeListener = c197099Qc.A07;
        C88b c88b = c197099Qc.A02;
        C18Q.A0W(hvf, c6j9, c167327sI);
        C24750yX.A0G(abstractC188128tk, 7);
        C24750yX.A0G(c88b, 20);
        C02M.A05("GrootVideoNoFromMeasureComponentSpec.onUnmount", 663358565);
        try {
            C89I.A07(c41681s6, hvf, c6j9, c167327sI, c6ic, c89a, c167227rv, abstractC188128tk, null, false, z, c6i3, 0, immutableList, c89m, c89l, c89n, c89p, c186198pb, onLayoutChangeListener, c88b);
            C02M.A00(-1144101070);
        } catch (Throwable th) {
            C02M.A00(1633360705);
            throw th;
        }
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C197099Qc c197099Qc = (C197099Qc) abstractC64162vT;
        C1287464t c1287464t = new C1287464t();
        C1287464t c1287464t2 = new C1287464t();
        C1287464t c1287464t3 = new C1287464t();
        C1287464t c1287464t4 = new C1287464t();
        C1287464t c1287464t5 = new C1287464t();
        C1287464t c1287464t6 = new C1287464t();
        C1287464t c1287464t7 = new C1287464t();
        PlayerOrigin playerOrigin = this.A04;
        C6J9 c6j9 = this.A0B;
        C167327sI c167327sI = this.A05;
        C6I3 c6i3 = this.A03;
        int i = this.A01;
        String str = this.A0F;
        AbstractC188128tk abstractC188128tk = this.A08;
        C24750yX.A0G(c41681s6, 0);
        AbstractC165637oT.A1O(playerOrigin, c6j9);
        C24750yX.A0G(c167327sI, 10);
        C89I.A05(c41681s6, c1287464t3, c1287464t, c1287464t2, c1287464t4, c1287464t5, c1287464t6, c1287464t7, playerOrigin, c6j9, c167327sI, c6i3, i, false, str, null, null, abstractC188128tk);
        c197099Qc.A03 = (Integer) c1287464t.A00;
        c197099Qc.A05 = (AtomicBoolean) c1287464t2.A00;
        c197099Qc.A04 = (Set) c1287464t3.A00;
        c197099Qc.A00 = (C188988vP) c1287464t4.A00;
        c197099Qc.A06 = (InterfaceC12750aj) c1287464t5.A00;
        c197099Qc.A01 = (C82N) c1287464t6.A00;
        c197099Qc.A02 = (C88b) c1287464t7.A00;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0x() {
        AbstractC188128tk abstractC188128tk = this.A08;
        C24750yX.A0G(abstractC188128tk, 0);
        return abstractC188128tk.A06;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                C9Q8 c9q8 = (C9Q8) c1gb;
                if (this.A0H == c9q8.A0H) {
                    ImmutableList immutableList = this.A0E;
                    ImmutableList immutableList2 = c9q8.A0E;
                    if (immutableList != null) {
                        if (immutableList.equals(immutableList2)) {
                        }
                    } else if (immutableList2 != null) {
                        return false;
                    }
                    C6I4 c6i4 = this.A02;
                    C6I4 c6i42 = c9q8.A02;
                    if (c6i4 != null) {
                        if (!c6i4.equals(c6i42)) {
                            return false;
                        }
                    } else if (c6i42 != null) {
                        return false;
                    }
                    C167227rv c167227rv = this.A07;
                    C167227rv c167227rv2 = c9q8.A07;
                    if (c167227rv != null) {
                        if (!c167227rv.equals(c167227rv2)) {
                            return false;
                        }
                    } else if (c167227rv2 != null) {
                        return false;
                    }
                    C167327sI c167327sI = this.A05;
                    C167327sI c167327sI2 = c9q8.A05;
                    if (c167327sI != null) {
                        if (!c167327sI.equals(c167327sI2)) {
                            return false;
                        }
                    } else if (c167327sI2 != null) {
                        return false;
                    }
                    C89A c89a = this.A06;
                    C89A c89a2 = c9q8.A06;
                    if (c89a != null) {
                        if (!c89a.equals(c89a2)) {
                            return false;
                        }
                    } else if (c89a2 != null) {
                        return false;
                    }
                    AbstractC188128tk abstractC188128tk = this.A08;
                    AbstractC188128tk abstractC188128tk2 = c9q8.A08;
                    if (abstractC188128tk != null) {
                        if (!abstractC188128tk.equals(abstractC188128tk2)) {
                            return false;
                        }
                    } else if (abstractC188128tk2 != null) {
                        return false;
                    }
                    if (this.A01 == c9q8.A01) {
                        C89C c89c = this.A0D;
                        C89C c89c2 = c9q8.A0D;
                        if (c89c != null) {
                            if (!c89c.equals(c89c2)) {
                                return false;
                            }
                        } else if (c89c2 != null) {
                            return false;
                        }
                        PlayerOrigin playerOrigin = this.A04;
                        PlayerOrigin playerOrigin2 = c9q8.A04;
                        if (playerOrigin != null) {
                            if (!playerOrigin.equals(playerOrigin2)) {
                                return false;
                            }
                        } else if (playerOrigin2 != null) {
                            return false;
                        }
                        C6I3 c6i3 = this.A03;
                        C6I3 c6i32 = c9q8.A03;
                        if (c6i3 != null) {
                            if (!c6i3.equals(c6i32)) {
                                return false;
                            }
                        } else if (c6i32 != null) {
                            return false;
                        }
                        String str = this.A0F;
                        String str2 = c9q8.A0F;
                        if (str != null) {
                            if (!str.equals(str2)) {
                                return false;
                            }
                        } else if (str2 != null) {
                            return false;
                        }
                        InterfaceC22232AiA interfaceC22232AiA = this.A0A;
                        InterfaceC22232AiA interfaceC22232AiA2 = c9q8.A0A;
                        if (interfaceC22232AiA != null) {
                            if (!interfaceC22232AiA.equals(interfaceC22232AiA2)) {
                                return false;
                            }
                        } else if (interfaceC22232AiA2 != null) {
                            return false;
                        }
                        C6IC c6ic = this.A0C;
                        C6IC c6ic2 = c9q8.A0C;
                        if (c6ic != null) {
                            if (!c6ic.equals(c6ic2)) {
                                return false;
                            }
                        } else if (c6ic2 != null) {
                            return false;
                        }
                        C6J9 c6j9 = this.A0B;
                        C6J9 c6j92 = c9q8.A0B;
                        if (c6j9 != null) {
                            if (!c6j9.equals(c6j92)) {
                                return false;
                            }
                        } else if (c6j92 != null) {
                            return false;
                        }
                        List list = this.A0G;
                        List list2 = c9q8.A0G;
                        if (list != null) {
                            if (!list.equals(list2)) {
                                return false;
                            }
                        } else if (list2 != null) {
                            return false;
                        }
                        if (this.A0I == c9q8.A0I && this.A0J == c9q8.A0J) {
                            InterfaceC162837jT interfaceC162837jT = this.A09;
                            InterfaceC162837jT interfaceC162837jT2 = c9q8.A09;
                            if (interfaceC162837jT != null) {
                                if (!interfaceC162837jT.equals(interfaceC162837jT2)) {
                                    return false;
                                }
                            } else if (interfaceC162837jT2 != null) {
                                return false;
                            }
                            if (Float.compare(this.A00, c9q8.A00) != 0) {
                                return false;
                            }
                        }
                    }
                }
            }
            return false;
        }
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
        return new HVF(context);
    }

    @Override // p000X.C1GB
    public boolean shouldUpdate(C1GB c1gb, AbstractC64162vT abstractC64162vT, C1GB c1gb2, AbstractC64162vT abstractC64162vT2) {
        C9Q8 c9q8 = (C9Q8) c1gb;
        C9Q8 c9q82 = (C9Q8) c1gb2;
        return C89I.A09(new C2QM(c9q8 == null ? null : c9q8.A0B, c9q82 == null ? null : c9q82.A0B), new C2QM(c9q8 == null ? null : c9q8.A05, c9q82 == null ? null : c9q82.A05), new C2QM(c9q8 == null ? null : c9q8.A04, c9q82 == null ? null : c9q82.A04), new C2QM(c9q8 == null ? null : c9q8.A07, c9q82 == null ? null : c9q82.A07), new C2QM(c9q8 == null ? null : ((C197099Qc) abstractC64162vT).A01, c9q82 == null ? null : ((C197099Qc) abstractC64162vT2).A01), new C2QM(c9q8 == null ? null : ((C197099Qc) abstractC64162vT).A00, c9q82 == null ? null : ((C197099Qc) abstractC64162vT2).A00), new C2QM(c9q8 == null ? null : ((C197099Qc) abstractC64162vT).A06, c9q82 == null ? null : ((C197099Qc) abstractC64162vT2).A06), new C2QM(c9q8 == null ? null : ((C197099Qc) abstractC64162vT).A04, c9q82 != null ? ((C197099Qc) abstractC64162vT2).A04 : null));
    }
}
