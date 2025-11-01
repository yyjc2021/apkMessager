package p000X;

import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Interpolator;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.LinkedList;

/* loaded from: classes8.dex */
public final class ISK extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public L02 A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C118825ig A02;

    public ISK() {
        super("NTAnimationWrapperComponent");
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:37:0x00ef. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:62:0x014e. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01bd  */
    /* JADX WARN: Type inference failed for: r13v0, types: [X.2Rq, X.2Rw, X.49U] */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v2, types: [X.8cR] */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AbstractC51872Rq A0P(C41681s6 c41681s6) {
        int length;
        InterfaceC89594Fw c51912Ru;
        EnumC39907Iwq enumC39907Iwq;
        Interpolator interpolator;
        Object c123295rH;
        int length2;
        EnumC39907Iwq enumC39907Iwq2;
        Interpolator interpolator2;
        InterfaceC89594Fw c2s0;
        L02 l02 = this.A01;
        C118825ig c118825ig = this.A02;
        String string = Integer.toString(l02.Aeo());
        AccelerateDecelerateInterpolator accelerateDecelerateInterpolator = AbstractC41564Jjg.A01;
        LinkedList linkedListA11 = C18N.A11();
        AbstractC36939Hfp.A00(c118825ig);
        LinkedList linkedListA112 = C18N.A11();
        int[] iArr = AbstractC41564Jjg.A05;
        int i = 0;
        do {
            int i2 = iArr[i];
            L02 l02B0l = l02.B0l(i2);
            if (l02B0l != null) {
                AnonymousClass488[] anonymousClass488Arr = (AnonymousClass488[]) AbstractC41564Jjg.A00.get(i2);
                ?? A02 = AbstractC51872Rq.A02(string);
                A02.A06(anonymousClass488Arr);
                try {
                    length2 = l02B0l.BGC(40, "DEFAULT").length();
                } catch (Exception unused) {
                    length2 = 0;
                }
                int i3 = l02B0l.getInt(36, JCN.A00(C0RG.A15));
                int i4 = l02B0l.getInt(35, 0);
                if (length2 == 6) {
                    c2s0 = new C51912Ru(l02B0l.Ap7(43, 1.0f) * 230.2d, l02B0l.Ap7(42, 1.0f) * 22.0d);
                } else {
                    if (i3 > 0) {
                        String strA06 = L02.A06(l02B0l);
                        if (strA06 != null) {
                            switch (strA06.hashCode()) {
                                case -1094383845:
                                    enumC39907Iwq2 = EnumC39907Iwq.A0A;
                                    interpolator2 = enumC39907Iwq2.value;
                                    if (interpolator2 != null) {
                                        c2s0 = new C2S0(i3);
                                        break;
                                    } else {
                                        c2s0 = new C2S0(interpolator2, i3);
                                        break;
                                    }
                                case -373408312:
                                    enumC39907Iwq2 = EnumC39907Iwq.A06;
                                    interpolator2 = enumC39907Iwq2.value;
                                    if (interpolator2 != null) {
                                    }
                                    break;
                                case 46187548:
                                    enumC39907Iwq2 = EnumC39907Iwq.A0D;
                                    interpolator2 = enumC39907Iwq2.value;
                                    if (interpolator2 != null) {
                                    }
                                    break;
                                case 433845240:
                                    enumC39907Iwq2 = EnumC39907Iwq.A0B;
                                    interpolator2 = enumC39907Iwq2.value;
                                    if (interpolator2 != null) {
                                    }
                                    break;
                                case 679495104:
                                    enumC39907Iwq2 = EnumC39907Iwq.A09;
                                    interpolator2 = enumC39907Iwq2.value;
                                    if (interpolator2 != null) {
                                    }
                                    break;
                                case 700483124:
                                    enumC39907Iwq2 = EnumC39907Iwq.A03;
                                    interpolator2 = enumC39907Iwq2.value;
                                    if (interpolator2 != null) {
                                    }
                                    break;
                                case 992427359:
                                    enumC39907Iwq2 = EnumC39907Iwq.A02;
                                    interpolator2 = enumC39907Iwq2.value;
                                    if (interpolator2 != null) {
                                    }
                                    break;
                                case 1017723090:
                                    enumC39907Iwq2 = EnumC39907Iwq.A04;
                                    interpolator2 = enumC39907Iwq2.value;
                                    if (interpolator2 != null) {
                                    }
                                    break;
                                case 1309250283:
                                    enumC39907Iwq2 = EnumC39907Iwq.A07;
                                    interpolator2 = enumC39907Iwq2.value;
                                    if (interpolator2 != null) {
                                    }
                                    break;
                                case 1484650785:
                                    enumC39907Iwq2 = EnumC39907Iwq.A05;
                                    interpolator2 = enumC39907Iwq2.value;
                                    if (interpolator2 != null) {
                                    }
                                    break;
                                case 1941152375:
                                    enumC39907Iwq2 = EnumC39907Iwq.A0C;
                                    interpolator2 = enumC39907Iwq2.value;
                                    if (interpolator2 != null) {
                                    }
                                    break;
                                case 1961581651:
                                    enumC39907Iwq2 = EnumC39907Iwq.A08;
                                    interpolator2 = enumC39907Iwq2.value;
                                    if (interpolator2 != null) {
                                    }
                                    break;
                                default:
                                    c2s0 = new C2S0(i3);
                                    break;
                            }
                        }
                    }
                    if (i4 > 0) {
                        A02 = new C179638cR(A02, i4);
                    }
                    linkedListA112.add(A02);
                }
                A02.A02 = c2s0;
                if (i4 > 0) {
                }
                linkedListA112.add(A02);
            }
            i++;
        } while (i < 7);
        if (!linkedListA112.isEmpty()) {
            if (linkedListA112.size() == 1) {
                c123295rH = linkedListA112.get(0);
                if (c123295rH != null) {
                }
            } else {
                AbstractC51872Rq[] abstractC51872RqArr = new AbstractC51872Rq[linkedListA112.size()];
                linkedListA112.toArray(abstractC51872RqArr);
                c123295rH = new C123295rH(abstractC51872RqArr);
            }
            linkedListA11.add(c123295rH);
        }
        L02 l02B0l2 = l02.B0l(43);
        L02 l02B0l3 = l02.B0l(52);
        L02 l02B0l4 = l02.B0l(44);
        AbstractC51872Rq abstractC51872RqA00 = AbstractC41564Jjg.A00(l02B0l2, c118825ig, string, true);
        if (abstractC51872RqA00 != null) {
            linkedListA11.add(abstractC51872RqA00);
        }
        AbstractC51872Rq abstractC51872RqA002 = AbstractC41564Jjg.A00(l02B0l3, c118825ig, string, false);
        if (abstractC51872RqA002 != null) {
            linkedListA11.add(abstractC51872RqA002);
        }
        if (l02B0l4 != null) {
            AbstractC36939Hfp.A00(c118825ig);
            try {
                length = l02B0l4.BGC(38, "DEFAULT").length();
            } catch (Exception unused2) {
                length = 0;
            }
            C123285rG c123285rG = new C123285rG();
            if (length != 6) {
                int i5 = l02B0l4.getInt(36, JCN.A00(C0RG.A15));
                String string2 = l02B0l4.getString(43);
                if (string2 != null) {
                    switch (string2.hashCode()) {
                        case -1094383845:
                            enumC39907Iwq = EnumC39907Iwq.A0A;
                            interpolator = enumC39907Iwq.value;
                            if (interpolator != null) {
                                c51912Ru = new C2S0(i5);
                                break;
                            } else {
                                c51912Ru = new C2S0(interpolator, i5);
                                break;
                            }
                        case -373408312:
                            enumC39907Iwq = EnumC39907Iwq.A06;
                            interpolator = enumC39907Iwq.value;
                            if (interpolator != null) {
                            }
                            break;
                        case 46187548:
                            enumC39907Iwq = EnumC39907Iwq.A0D;
                            interpolator = enumC39907Iwq.value;
                            if (interpolator != null) {
                            }
                            break;
                        case 433845240:
                            enumC39907Iwq = EnumC39907Iwq.A0B;
                            interpolator = enumC39907Iwq.value;
                            if (interpolator != null) {
                            }
                            break;
                        case 679495104:
                            enumC39907Iwq = EnumC39907Iwq.A09;
                            interpolator = enumC39907Iwq.value;
                            if (interpolator != null) {
                            }
                            break;
                        case 700483124:
                            enumC39907Iwq = EnumC39907Iwq.A03;
                            interpolator = enumC39907Iwq.value;
                            if (interpolator != null) {
                            }
                            break;
                        case 992427359:
                            enumC39907Iwq = EnumC39907Iwq.A02;
                            interpolator = enumC39907Iwq.value;
                            if (interpolator != null) {
                            }
                            break;
                        case 1017723090:
                            enumC39907Iwq = EnumC39907Iwq.A04;
                            interpolator = enumC39907Iwq.value;
                            if (interpolator != null) {
                            }
                            break;
                        case 1309250283:
                            enumC39907Iwq = EnumC39907Iwq.A07;
                            interpolator = enumC39907Iwq.value;
                            if (interpolator != null) {
                            }
                            break;
                        case 1484650785:
                            enumC39907Iwq = EnumC39907Iwq.A05;
                            interpolator = enumC39907Iwq.value;
                            if (interpolator != null) {
                            }
                            break;
                        case 1941152375:
                            enumC39907Iwq = EnumC39907Iwq.A0C;
                            interpolator = enumC39907Iwq.value;
                            if (interpolator != null) {
                            }
                            break;
                        case 1961581651:
                            enumC39907Iwq = EnumC39907Iwq.A08;
                            interpolator = enumC39907Iwq.value;
                            if (interpolator != null) {
                            }
                            break;
                        default:
                            c51912Ru = new C2S0(i5);
                            break;
                    }
                }
            } else {
                c51912Ru = new C51912Ru(l02B0l4.Ap7(42, 1.0f) * 230.2d, l02B0l4.Ap7(41, 1.0f) * 22.0d);
            }
            c123285rG.A02 = c51912Ru;
            float fAp7 = l02B0l4.Ap7(35, 0.0f);
            linkedListA11.add(fAp7 > 0.0f ? new C179638cR(c123285rG, (int) fAp7) : c123285rG);
        }
        if (linkedListA11.isEmpty()) {
            return null;
        }
        return linkedListA11.size() == 1 ? (AbstractC51872Rq) linkedListA11.get(0) : new C123295rH((AbstractC51872Rq[]) linkedListA11.toArray(new AbstractC51872Rq[0]));
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        AbstractC88894Cm abstractC88894CmA00;
        L02 l02 = this.A01;
        C118825ig c118825ig = this.A02;
        L02 l02A02 = L02.A02(l02);
        if (l02A02 == null) {
            abstractC88894CmA00 = AbstractC22353AkE.A0S(c41681s6);
            abstractC88894CmA00.A1J(0);
            abstractC88894CmA00.A19(0);
        } else {
            abstractC88894CmA00 = C36597Ha8.A00(c41681s6, l02A02, c118825ig);
            abstractC88894CmA00.A2C(Integer.toString(l02.Aeo()));
            abstractC88894CmA00.A0S();
        }
        return abstractC88894CmA00.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A00, this.A01};
    }
}
