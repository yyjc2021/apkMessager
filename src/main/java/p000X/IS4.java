package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Iterator;
import java.util.TimeZone;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IS4 extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public View.OnClickListener A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public View.OnClickListener A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C58462jc A03;

    public IS4() {
        super("ConsumerAppointmentDetailComponent");
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x02bc A[PHI: r0 r6
      0x02bc: PHI (r0v21 long) = (r0v20 long), (r0v53 long) binds: [B:105:0x02b8, B:45:0x014f] A[DONT_GENERATE, DONT_INLINE]
      0x02bc: PHI (r6v3 long) = (r6v2 long), (r6v11 long) binds: [B:105:0x02b8, B:45:0x014f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01ab A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01bf A[PHI: r12
      0x01bf: PHI (r12v5 java.lang.String) = (r12v3 java.lang.String), (r12v6 java.lang.String) binds: [B:68:0x01bd, B:66:0x01ba] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0292  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        ArrayList arrayListA0t;
        Long lValueOf;
        boolean z;
        long timeValue;
        long timeValue2;
        String strA0t;
        String strA0l;
        String strA0t2;
        Enum enumA0h;
        String strA0t3;
        C38429ILa c38429ILa;
        C38429ILa c38429ILa2;
        HT4 ht4A0J;
        String strA0t4;
        C58462jc c58462jcA12;
        TreeJNI treeJNIA0L;
        HT4 ht4A0J2;
        ImmutableList immutableListA0a;
        String strA0m;
        FbUserSession fbUserSession = this.A02;
        C58462jc c58462jc = this.A03;
        View.OnClickListener onClickListener = this.A00;
        View.OnClickListener onClickListener2 = this.A01;
        boolean zA0Q = C24750yX.A0Q(0, c41681s6, fbUserSession);
        C24750yX.A0G(c58462jc, 2);
        C271918d c271918dA00 = C271918d.A00(115113);
        C58462jc c58462jcA11 = c58462jc.A11();
        if (c58462jcA11 == null || (ht4A0J2 = C18N.A0J(c58462jcA11, C58462jc.class, -1442296241, -707214448)) == null || (immutableListA0a = ht4A0J2.A0a(-497537902, C58462jc.class)) == null) {
            arrayListA0t = AnonymousClass001.A0t();
            if (c58462jcA11 == null) {
                lValueOf = null;
            }
            IS6 is6 = new IS6();
            IIE iie = new IIE(is6, c41681s6, 0, 0);
            iie.A03 = new String[]{"bookingStatus", "fbUserSession", "isFutureAppointment", "servicesList", "shouldShowAppointmentStatus"};
            BitSet bitSetA1D = AbstractC93734aB.A1D(5);
            iie.A02 = bitSetA1D;
            iie.A01 = is6;
            iie.A00 = c41681s6;
            bitSetA1D.clear();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            is6.A01 = fbUserSession;
            bitSetA1D.set(zA0Q ? 1 : 0);
            boolean z2 = false;
            if (lValueOf == null) {
                if ((c58462jcA11 != null ? c58462jcA11.A0h(EnumC40011Iya.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1833804136) : null) == EnumC40011Iya.NO_SHOW) {
                    z = true;
                } else {
                    z = false;
                    if ((c58462jcA11 != null ? c58462jcA11.A0h(EnumC40011Iya.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1833804136) : null) == EnumC40011Iya.FULFILLED) {
                    }
                }
            } else {
                if ((lValueOf.longValue() > AbstractC93734aB.A07(C273418w.A00(((JQO) c271918dA00.get()).A00))) == zA0Q) {
                }
            }
            iie.A01.A04 = z;
            iie.A02.set(4);
            EnumC40011Iya enumC40011Iya = c58462jcA11 == null ? (EnumC40011Iya) c58462jcA11.A0h(EnumC40011Iya.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1833804136) : null;
            IS6 is62 = iie.A01;
            is62.A00 = enumC40011Iya;
            BitSet bitSet = iie.A02;
            bitSet.set(0);
            is62.A02 = arrayListA0t;
            bitSet.set(3);
            if (lValueOf != null) {
                if ((lValueOf.longValue() > AbstractC93734aB.A07(C273418w.A00(((JQO) c271918dA00.get()).A00))) == zA0Q) {
                    z2 = true;
                }
            }
            iie.A01.A03 = z2;
            BitSet bitSet2 = iie.A02;
            bitSet2.set(2);
            AbstractC88894Cm.A05(bitSet2, iie.A03, 5);
            iie.A0D();
            IS6 is63 = iie.A01;
            C24750yX.A0C(is63);
            TimeZone timeZone = TimeZone.getDefault();
            if (c58462jcA11 != null || (treeJNIA0L = c58462jcA11.A0L(-338933785, C58462jc.class, -1251530923)) == null) {
                timeValue = -1;
                timeValue2 = -1;
                if (c58462jcA11 == null) {
                    strA0t = null;
                    strA0l = null;
                    strA0t2 = null;
                    enumA0h = c58462jcA11 == null ? null : c58462jcA11.A0h(EnumC39988IyD.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 576854523);
                }
                if (enumA0h != EnumC39988IyD.MESSAGING_APPOINTMENTS_WEBHOOK || c58462jcA11 == null || (strA0t3 = c58462jcA11.A0t(1966247764)) == null || AbstractC18130li.A0Q(strA0t3)) {
                    strA0t3 = strA0t;
                    if (c58462jcA11 != null) {
                        C58462jc c58462jcA122 = c58462jcA11.A12();
                        if (c58462jcA122 != null && (ht4A0J = C18N.A0J(c58462jcA122, C58462jc.class, 1658771266, -611017413)) != null && (strA0t4 = ht4A0J.A0t(-2076227591)) != null) {
                            timeZone = TimeZone.getTimeZone(strA0t4);
                        }
                    }
                }
                C24750yX.A0F(timeZone);
                String strA0t5 = c58462jcA11 != null ? c58462jcA11.A0t(1164250357) : null;
                C24750yX.A0G(timeZone, 5);
                IQM iqm = new IQM();
                iqm.A02 = fbUserSession;
                iqm.A01 = timeValue2;
                iqm.A00 = timeValue;
                iqm.A08 = zA0Q;
                iqm.A07 = timeZone;
                iqm.A04 = strA0l;
                iqm.A05 = strA0t2;
                iqm.A06 = strA0t5;
                iqm.A03 = strA0t3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                if (c58462jcA11 == null) {
                    onClickListener = null;
                } else {
                    if ((c58462jcA11.getTimeValue(-1573145462) > AbstractC93734aB.A07(C273418w.A00(((JQO) c271918dA00.get()).A00))) != zA0Q) {
                    }
                }
                c38429ILa = new C38429ILa();
                c38429ILa.A02 = fbUserSession;
                c38429ILa.A00 = onClickListener;
                c38429ILa.A01 = null;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                if (c58462jcA11 != null) {
                    if ((c58462jcA11.getTimeValue(-1573145462) > AbstractC93734aB.A07(C273418w.A00(((JQO) c271918dA00.get()).A00))) != zA0Q) {
                        onClickListener2 = null;
                    }
                }
                c38429ILa2 = new C38429ILa();
                c38429ILa2.A02 = fbUserSession;
                c38429ILa2.A00 = null;
                c38429ILa2.A01 = onClickListener2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC22352AkD.A1I(c41681s6);
                IXT ixt = new IXT();
                ixt.A02 = is63.makeShallowCopy();
                ixt.A00 = iqm.makeShallowCopy();
                if (c58462jcA11 == null || c58462jcA11.A0t(1164250357) == null) {
                    c38429ILa2 = c38429ILa;
                }
                C29Y c29y = C29X.A02;
                C24750yX.A0G(c29y, 3);
                C38430ILb c38430ILb = new C38430ILb();
                c38430ILb.A02 = ixt;
                c38430ILb.A00 = c38429ILa2;
                c38430ILb.A01 = c29y;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c38430ILb;
            }
            timeValue2 = treeJNIA0L.getTimeValue(109757538);
            timeValue = treeJNIA0L.getTimeValue(100571);
            c58462jcA12 = c58462jcA11.A12();
            if (c58462jcA12 == null) {
                strA0l = c58462jcA12.A0l();
                ImmutableList immutableListA0c = c58462jcA12.A0c(1445858595, C58462jc.class, -2008848902);
                strA0t2 = null;
                if (immutableListA0c != null && !immutableListA0c.isEmpty()) {
                    C4GG c4ggA0e = C18N.A0e(immutableListA0c);
                    while (true) {
                        if (!c4ggA0e.hasNext()) {
                            break;
                        }
                        HT4 ht4A0J3 = C18N.A0J(AbstractC93734aB.A0V(c4ggA0e), C58462jc.class, -612351174, -395518755);
                        if (ht4A0J3 != null) {
                            strA0t2 = ht4A0J3.A0t(1633468774);
                            break;
                        }
                    }
                }
                HT4 ht4A0J4 = C18N.A0J(c58462jcA12, C58462jc.class, -1147692044, -1888075512);
                strA0t = ht4A0J4 != null ? ht4A0J4.A0t(434280568) : null;
            }
            if (enumA0h != EnumC39988IyD.MESSAGING_APPOINTMENTS_WEBHOOK) {
                strA0t3 = strA0t;
                if (c58462jcA11 != null) {
                }
            }
            C24750yX.A0F(timeZone);
            if (c58462jcA11 != null) {
            }
            C24750yX.A0G(timeZone, 5);
            IQM iqm2 = new IQM();
            iqm2.A02 = fbUserSession;
            iqm2.A01 = timeValue2;
            iqm2.A00 = timeValue;
            iqm2.A08 = zA0Q;
            iqm2.A07 = timeZone;
            iqm2.A04 = strA0l;
            iqm2.A05 = strA0t2;
            iqm2.A06 = strA0t5;
            iqm2.A03 = strA0t3;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            if (c58462jcA11 == null) {
            }
            c38429ILa = new C38429ILa();
            c38429ILa.A02 = fbUserSession;
            c38429ILa.A00 = onClickListener;
            c38429ILa.A01 = null;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            if (c58462jcA11 != null) {
            }
            c38429ILa2 = new C38429ILa();
            c38429ILa2.A02 = fbUserSession;
            c38429ILa2.A00 = null;
            c38429ILa2.A01 = onClickListener2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC22352AkD.A1I(c41681s6);
            IXT ixt2 = new IXT();
            ixt2.A02 = is63.makeShallowCopy();
            ixt2.A00 = iqm2.makeShallowCopy();
            if (c58462jcA11 == null) {
                c38429ILa2 = c38429ILa;
            }
            C29Y c29y2 = C29X.A02;
            C24750yX.A0G(c29y2, 3);
            C38430ILb c38430ILb2 = new C38430ILb();
            c38430ILb2.A02 = ixt2;
            c38430ILb2.A00 = c38429ILa2;
            c38430ILb2.A01 = c29y2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c38430ILb2;
        }
        C58462jc c58462jcA123 = c58462jcA11.A12();
        if (c58462jcA123 == null || (strA0m = c58462jcA123.A0m()) == null) {
            strA0m = "";
        }
        arrayListA0t = AnonymousClass001.A0t();
        if (!immutableListA0a.isEmpty()) {
            Iterator<E> it = immutableListA0a.iterator();
            while (it.hasNext()) {
                arrayListA0t.add(KQE.A00(ECF.A0S(it).A1D(), strA0m));
            }
        }
        lValueOf = Long.valueOf(c58462jcA11.getTimeValue(-1573145462));
        IS6 is64 = new IS6();
        IIE iie2 = new IIE(is64, c41681s6, 0, 0);
        iie2.A03 = new String[]{"bookingStatus", "fbUserSession", "isFutureAppointment", "servicesList", "shouldShowAppointmentStatus"};
        BitSet bitSetA1D2 = AbstractC93734aB.A1D(5);
        iie2.A02 = bitSetA1D2;
        iie2.A01 = is64;
        iie2.A00 = c41681s6;
        bitSetA1D2.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        is64.A01 = fbUserSession;
        bitSetA1D2.set(zA0Q ? 1 : 0);
        boolean z22 = false;
        if (lValueOf == null) {
        }
        iie2.A01.A04 = z;
        iie2.A02.set(4);
        if (c58462jcA11 == null) {
        }
        IS6 is622 = iie2.A01;
        is622.A00 = enumC40011Iya;
        BitSet bitSet3 = iie2.A02;
        bitSet3.set(0);
        is622.A02 = arrayListA0t;
        bitSet3.set(3);
        if (lValueOf != null) {
        }
        iie2.A01.A03 = z22;
        BitSet bitSet22 = iie2.A02;
        bitSet22.set(2);
        AbstractC88894Cm.A05(bitSet22, iie2.A03, 5);
        iie2.A0D();
        IS6 is632 = iie2.A01;
        C24750yX.A0C(is632);
        TimeZone timeZone2 = TimeZone.getDefault();
        if (c58462jcA11 != null) {
            timeValue = -1;
            timeValue2 = -1;
            if (c58462jcA11 == null) {
                c58462jcA12 = c58462jcA11.A12();
                if (c58462jcA12 == null) {
                }
            }
        }
        if (enumA0h != EnumC39988IyD.MESSAGING_APPOINTMENTS_WEBHOOK) {
        }
        C24750yX.A0F(timeZone2);
        if (c58462jcA11 != null) {
        }
        C24750yX.A0G(timeZone2, 5);
        IQM iqm22 = new IQM();
        iqm22.A02 = fbUserSession;
        iqm22.A01 = timeValue2;
        iqm22.A00 = timeValue;
        iqm22.A08 = zA0Q;
        iqm22.A07 = timeZone2;
        iqm22.A04 = strA0l;
        iqm22.A05 = strA0t2;
        iqm22.A06 = strA0t5;
        iqm22.A03 = strA0t3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (c58462jcA11 == null) {
        }
        c38429ILa = new C38429ILa();
        c38429ILa.A02 = fbUserSession;
        c38429ILa.A00 = onClickListener;
        c38429ILa.A01 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (c58462jcA11 != null) {
        }
        c38429ILa2 = new C38429ILa();
        c38429ILa2.A02 = fbUserSession;
        c38429ILa2.A00 = null;
        c38429ILa2.A01 = onClickListener2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC22352AkD.A1I(c41681s6);
        IXT ixt22 = new IXT();
        ixt22.A02 = is632.makeShallowCopy();
        ixt22.A00 = iqm22.makeShallowCopy();
        if (c58462jcA11 == null) {
        }
        C29Y c29y22 = C29X.A02;
        C24750yX.A0G(c29y22, 3);
        C38430ILb c38430ILb22 = new C38430ILb();
        c38430ILb22.A02 = ixt22;
        c38430ILb22.A00 = c38429ILa2;
        c38430ILb22.A01 = c29y22;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c38430ILb22;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A03, this.A02, this.A00, this.A01};
    }
}
