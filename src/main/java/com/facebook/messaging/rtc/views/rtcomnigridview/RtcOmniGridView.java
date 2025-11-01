package com.facebook.messaging.rtc.views.rtcomnigridview;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Rational;
import android.view.KeyEvent;
import com.facebook.messaging.rtc.incall.impl.multiparticipant.MultiParticipantView;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.p116ui.compat.fbrelativelayout.FbRelativeLayout;
import com.facebook.rtc.views.omnigrid.OmniGridLayoutManager;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.RegularImmutableSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function1;
import p000X.AX8;
import p000X.AX9;
import p000X.AbstractC16250gj;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165627oS;
import p000X.AbstractC175878It;
import p000X.AbstractC186988qx;
import p000X.AbstractC190198xY;
import p000X.AbstractC198759aF;
import p000X.AbstractC78323kT;
import p000X.AbstractC79973nY;
import p000X.AnonymousClass001;
import p000X.AnonymousClass016;
import p000X.C02M;
import p000X.C0DX;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C175248Fx;
import p000X.C175258Fy;
import p000X.C176128Kb;
import p000X.C185418nl;
import p000X.C186278pj;
import p000X.C186318pn;
import p000X.C186348pq;
import p000X.C186638qM;
import p000X.C189628wW;
import p000X.C189998xD;
import p000X.C190058xK;
import p000X.C190318xl;
import p000X.C190338xn;
import p000X.C190448xy;
import p000X.C1916391e;
import p000X.C197639Tu;
import p000X.C1F6;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C40601pw;
import p000X.C4GG;
import p000X.C51033Oir;
import p000X.C80023nd;
import p000X.C80113nm;
import p000X.C8H8;
import p000X.C8HM;
import p000X.C8HQ;
import p000X.C8J1;
import p000X.C8K4;
import p000X.C8KY;
import p000X.C8KZ;
import p000X.C8Ki;
import p000X.C8QV;
import p000X.C93L;
import p000X.C93R;
import p000X.C9HZ;
import p000X.C9RL;
import p000X.InterfaceC21879Aby;
import p000X.InterfaceC21973AdW;

/* loaded from: classes5.dex */
public final class RtcOmniGridView extends C189628wW implements InterfaceC21879Aby {
    public C8HM A00;
    public AbstractC198759aF A01;
    public final C0K4 A02;
    public final C0K4 A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RtcOmniGridView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        this.A01 = C93R.A00;
        this.A03 = AnonymousClass016.A01(new C186638qM(this, 6));
        this.A02 = AnonymousClass016.A00(C0RG.A0C, new C186638qM(this, 5));
    }

    public static final int A00(List list) {
        Iterator it = list.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        int i = ((C189998xD) it.next()).A02.A03;
        while (true) {
            int i2 = i;
            while (it.hasNext()) {
                i = ((C189998xD) it.next()).A02.A03;
                if (i2 > i) {
                    break;
                }
            }
            return i2;
        }
    }

    public static final List A01(List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            C51033Oir c51033Oir = ((C189998xD) obj).A02;
            if (c51033Oir.A02 >= 0 && c51033Oir.A00 >= 0) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:302:0x0015  */
    @Override // p000X.C189628wW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A08() throws Throwable {
        Function1 function1;
        Object c9hz;
        InterfaceC21973AdW interfaceC21973AdW;
        C175258Fy c175258Fy;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        ImmutableSet immutableSetBuild;
        int i6;
        ImmutableSet immutableSetBuild2;
        int i7;
        C8HM c8hm = this.A00;
        if (c8hm != null) {
            RtcOmniGridView rtcOmniGridView = c8hm.A01;
            OmniGridLayoutManager omniGridLayoutManager = rtcOmniGridView.A0H;
            if (!omniGridLayoutManager.A1n()) {
                boolean z = omniGridLayoutManager.A1o();
                C8H8 c8h8 = omniGridLayoutManager.A07;
                C24750yX.A0G(c8h8, 0);
                C02M.A05("getVisualGridRowCount", -1209717201);
                try {
                    List listA01 = A01(c8h8.A09);
                    int i8 = 0;
                    if (listA01.isEmpty()) {
                        i3 = -720457580;
                    } else {
                        Iterator it = listA01.iterator();
                        if (!it.hasNext()) {
                            throw new NoSuchElementException();
                        }
                        int i9 = ((C189998xD) it.next()).A02.A01;
                        loop9: while (true) {
                            i2 = i9;
                            while (it.hasNext()) {
                                i9 = ((C189998xD) it.next()).A02.A01;
                                if (i2 > i9) {
                                    break;
                                }
                            }
                        }
                        if (!(listA01 instanceof Collection) || !listA01.isEmpty()) {
                            Iterator it2 = listA01.iterator();
                            while (it2.hasNext()) {
                                if (((C189998xD) it2.next()).A02.A01 == i2 && (i8 = i8 + 1) < 0) {
                                    AbstractC16250gj.A1K();
                                    throw C0RU.createAndThrow();
                                }
                            }
                        }
                        i3 = -111767776;
                    }
                    C02M.A00(i3);
                    C8H8 c8h82 = omniGridLayoutManager.A07;
                    C24750yX.A0G(c8h82, 0);
                    C02M.A05("getVisualGridColumnCount", 1708964565);
                    try {
                        List listA012 = A01(c8h82.A09);
                        int i10 = 0;
                        if (listA012.isEmpty()) {
                            i4 = 1785930194;
                        } else {
                            int iA00 = A00(listA012);
                            if (!(listA012 instanceof Collection) || !listA012.isEmpty()) {
                                Iterator it3 = listA012.iterator();
                                while (it3.hasNext()) {
                                    if (((C189998xD) it3.next()).A02.A03 == iA00 && (i10 = i10 + 1) < 0) {
                                        AbstractC16250gj.A1K();
                                        throw C0RU.createAndThrow();
                                    }
                                }
                            }
                            i4 = 1915007970;
                        }
                        C02M.A00(i4);
                        C8H8 c8h83 = omniGridLayoutManager.A07;
                        C24750yX.A0G(c8h83, 0);
                        C02M.A05("getParticipantsInBottomRow", -307665782);
                        try {
                            List list = c8h83.A09;
                            List listA013 = A01(list);
                            if (listA013.isEmpty()) {
                                immutableSetBuild = RegularImmutableSet.A05;
                                C24750yX.A0C(immutableSetBuild);
                                i6 = 1983100269;
                            } else {
                                Iterator it4 = listA013.iterator();
                                if (!it4.hasNext()) {
                                    throw new NoSuchElementException();
                                }
                                int i11 = ((C189998xD) it4.next()).A02.A00;
                                loop5: while (true) {
                                    i5 = i11;
                                    while (it4.hasNext()) {
                                        i11 = ((C189998xD) it4.next()).A02.A00;
                                        if (i5 < i11) {
                                            break;
                                        }
                                    }
                                }
                                C1F6 c1f6 = new C1F6();
                                int size = list.size();
                                for (int i12 = 0; i12 < size; i12++) {
                                    if (((C189998xD) list.get(i12)).A02.A00 == i5) {
                                        String strValueOf = String.valueOf(((C190058xK) ((List) ((C189628wW) rtcOmniGridView).A02.A04).get(Integer.valueOf(i12).intValue())).A01);
                                        if (strValueOf != null) {
                                            c1f6.A08(strValueOf);
                                        }
                                    }
                                }
                                immutableSetBuild = c1f6.build();
                                C24750yX.A0C(immutableSetBuild);
                                i6 = 975182834;
                            }
                            C02M.A00(i6);
                            C8H8 c8h84 = omniGridLayoutManager.A07;
                            C24750yX.A0G(c8h84, 0);
                            C02M.A05("getParticipantsInTopRow", 2127384339);
                            try {
                                List list2 = c8h84.A09;
                                List listA014 = A01(list2);
                                if (listA014.isEmpty()) {
                                    immutableSetBuild2 = RegularImmutableSet.A05;
                                    C24750yX.A0C(immutableSetBuild2);
                                    i7 = 1796910659;
                                } else {
                                    int iA002 = A00(listA014);
                                    C1F6 c1f62 = new C1F6();
                                    int size2 = list2.size();
                                    for (int i13 = 0; i13 < size2; i13++) {
                                        if (((C189998xD) list2.get(i13)).A02.A03 == iA002) {
                                            String strValueOf2 = String.valueOf(((C190058xK) ((List) ((C189628wW) rtcOmniGridView).A02.A04).get(Integer.valueOf(i13).intValue())).A01);
                                            if (strValueOf2 != null) {
                                                c1f62.A08(strValueOf2);
                                            }
                                        }
                                    }
                                    immutableSetBuild2 = c1f62.build();
                                    C24750yX.A0C(immutableSetBuild2);
                                    i7 = 2052795847;
                                }
                                C02M.A00(i7);
                                MultiParticipantView multiParticipantView = c8hm.A00;
                                AbstractC79973nY.A01(null, (String) multiParticipantView.A0D.getValue(), false).A00.invoke(new C185418nl(immutableSetBuild, immutableSetBuild2, i8, i10, z));
                                C8Ki c8Ki = (C8Ki) multiParticipantView.A0E.getValue();
                                int i14 = rtcOmniGridView.getResources().getConfiguration().orientation;
                                C8HQ c8hqA01 = C8Ki.A01(c8Ki);
                                int i15 = c8hqA01.A04;
                                if (i15 != i14 || c8hqA01.A05 != i8 || c8hqA01.A03 != i10 || c8hqA01.A0H != z) {
                                    if (i15 != i14) {
                                        c8hqA01.A04 = i14;
                                        for (AbstractC190198xY abstractC190198xY : c8hqA01.A0Z) {
                                            if (abstractC190198xY instanceof C1916391e) {
                                                C1916391e c1916391e = (C1916391e) abstractC190198xY;
                                                if (7 - c1916391e.f621$t == 0) {
                                                    C176128Kb c176128Kb = (C176128Kb) c1916391e.A00;
                                                    C273418w.A0G(c176128Kb.A0I);
                                                    c176128Kb.A0e();
                                                }
                                            } else if (abstractC190198xY instanceof C9RL) {
                                                C9RL c9rl = (C9RL) abstractC190198xY;
                                                if (3 - c9rl.f694$t == 0) {
                                                    C8KZ.A03((C8KZ) c9rl.A00);
                                                }
                                            }
                                        }
                                    }
                                    c8hqA01.A05 = i8;
                                    c8hqA01.A03 = i10;
                                    c8hqA01.A0H = z;
                                    for (AbstractC190198xY abstractC190198xY2 : c8hqA01.A0Z) {
                                        if (abstractC190198xY2 instanceof C1916391e) {
                                            C1916391e c1916391e2 = (C1916391e) abstractC190198xY2;
                                            if (7 - c1916391e2.f621$t == 0) {
                                                C176128Kb.A09((C176128Kb) c1916391e2.A00);
                                            }
                                        } else if (abstractC190198xY2 instanceof C9RL) {
                                            C9RL c9rl2 = (C9RL) abstractC190198xY2;
                                            if (4 - c9rl2.f694$t == 0) {
                                                C8KY.A03((C8KY) c9rl2.A00);
                                            }
                                        }
                                    }
                                    C8HQ.A00(c8hqA01);
                                }
                                C8HQ c8hqA012 = C8Ki.A01(c8Ki);
                                if (!immutableSetBuild.equals(c8hqA012.A0F)) {
                                    c8hqA012.A0F = immutableSetBuild;
                                    Iterator it5 = c8hqA012.A0Z.iterator();
                                    while (it5.hasNext()) {
                                        it5.next();
                                    }
                                }
                                C8HQ c8hqA013 = C8Ki.A01(c8Ki);
                                if (!immutableSetBuild2.equals(c8hqA013.A0G)) {
                                    c8hqA013.A0G = immutableSetBuild2;
                                    for (AbstractC190198xY abstractC190198xY3 : c8hqA013.A0Z) {
                                        if (abstractC190198xY3 instanceof C1916391e) {
                                            C1916391e c1916391e3 = (C1916391e) abstractC190198xY3;
                                            if (7 - c1916391e3.f621$t == 0) {
                                                C176128Kb.A09((C176128Kb) c1916391e3.A00);
                                            }
                                        }
                                    }
                                }
                            } catch (Throwable th) {
                                th = th;
                                i = -1028889727;
                                C02M.A00(i);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            i = 208839819;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        i = 1658968576;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    i = -708218257;
                }
            }
        }
        C8HM c8hm2 = this.A00;
        if (c8hm2 != null) {
            MultiParticipantView multiParticipantView2 = c8hm2.A00;
            C8Ki c8Ki2 = (C8Ki) multiParticipantView2.A0E.getValue();
            RtcOmniGridView rtcOmniGridView2 = c8hm2.A01;
            multiParticipantView2.A0F.getValue();
            OmniGridLayoutManager omniGridLayoutManager2 = rtcOmniGridView2.A0H;
            ImmutableList immutableList = omniGridLayoutManager2.A09;
            ImmutableList.Builder builder = new ImmutableList.Builder();
            C4GG it6 = immutableList.iterator();
            C24750yX.A0C(it6);
            while (it6.hasNext()) {
                Number number = (Number) it6.next();
                C24750yX.A0F(number);
                int iIntValue = number.intValue();
                List list3 = omniGridLayoutManager2.A07.A09;
                if (iIntValue >= 0 && iIntValue < list3.size() && ((C189998xD) list3.get(iIntValue)).A02.A00(omniGridLayoutManager2.A1q()) > 0.3d) {
                    builder.add((Object) String.valueOf(((C190058xK) ((List) ((C189628wW) rtcOmniGridView2).A02.A04).get(iIntValue)).A01));
                }
            }
            ImmutableList immutableListBuild = builder.build();
            C24750yX.A0C(immutableListBuild);
            C8HQ c8hqA014 = C8Ki.A01(c8Ki2);
            if (!immutableListBuild.equals(c8hqA014.A0B)) {
                c8hqA014.A0B = immutableListBuild;
                for (AbstractC190198xY abstractC190198xY4 : c8hqA014.A0Z) {
                    if (abstractC190198xY4 instanceof C1916391e) {
                        C1916391e c1916391e4 = (C1916391e) abstractC190198xY4;
                        if (5 - c1916391e4.f621$t == 0) {
                            C8K4.A01((C8K4) c1916391e4.A00);
                        }
                    }
                }
            }
        }
        C0K4 c0k4 = this.A03;
        if (((C40601pw) c0k4.getValue()).A05() && (c175258Fy = ((C40601pw) c0k4.getValue()).A02) != null) {
            C175248Fx c175248Fx = c175258Fy.A00;
            Rational rational = C175248Fx.A0a;
            c175248Fx.A02 = ((C40601pw) c175248Fx.A0O.A00.get()).A01();
            C175248Fx.A02(c175248Fx);
        }
        String strA00 = C8J1.A00(this);
        if (strA00 != null) {
            C80113nm c80113nmA01 = AbstractC79973nY.A01(null, strA00, false);
            OmniGridLayoutManager omniGridLayoutManager3 = this.A0H;
            if (omniGridLayoutManager3.A0V() == 1) {
                KeyEvent.Callback callbackA0g = omniGridLayoutManager3.A0g(0);
                if (!(callbackA0g instanceof InterfaceC21973AdW) || (interfaceC21973AdW = (InterfaceC21973AdW) callbackA0g) == null) {
                    return;
                }
                C190448xy c190448xy = (C190448xy) interfaceC21973AdW;
                FbRelativeLayout fbRelativeLayout = c190448xy.A06;
                if (fbRelativeLayout == null) {
                    throw AnonymousClass001.A0O();
                }
                int height = fbRelativeLayout.getHeight() + c190448xy.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190008);
                C24750yX.A0G(c80113nmA01, 0);
                C190338xn c190338xn = (C190338xn) ((C80023nd) c80113nmA01.AqB().invoke()).A00(C190338xn.class);
                if (c190338xn != null && c190338xn.A00 == height) {
                    return;
                }
                function1 = c80113nmA01.A00;
                c9hz = new C9HZ(height);
            } else {
                C24750yX.A0G(c80113nmA01, 0);
                if (AbstractC165607oQ.A0u(c80113nmA01).A00(C190338xn.class) == null) {
                    return;
                }
                function1 = c80113nmA01.A00;
                c9hz = C93L.A00;
            }
            function1.invoke(c9hz);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x003f A[PHI: r4
      0x003f: PHI (r4v1 java.lang.String) = (r4v0 java.lang.String), (r4v2 java.lang.String) binds: [B:27:0x001d, B:29:0x003d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0B(C186348pq c186348pq, boolean z) throws Throwable {
        Object obj = ((C186318pn) c186348pq.A03).A01;
        AbstractC198759aF abstractC198759aF = C24750yX.areEqual(obj, AX8.A00) ? C190318xl.A00 : C24750yX.areEqual(obj, AX9.A00) ? C197639Tu.A00 : C93R.A00;
        if (!C24750yX.areEqual(this.A01, abstractC198759aF)) {
            String strA00 = C8J1.A00(this);
            if (strA00 == null) {
                AbstractC186988qx abstractC186988qxA0t = AbstractC165627oS.A0t(AbstractC175878It.A01(this, "RtcOmniGridView"));
                C24750yX.A0G(abstractC186988qxA0t, 0);
                strA00 = C8QV.A00(abstractC186988qxA0t).localCallId;
                AbstractC78323kT.A01("local_call_id_missing_in_ui", strA00, null, C24750yX.A07("RtcOmniGridView"), null, false);
                if (strA00 != null) {
                    AbstractC79973nY.A01(null, strA00, false).A00.invoke(new C186278pj(abstractC198759aF));
                }
                this.A01 = abstractC198759aF;
            }
        }
        A09(c186348pq, z);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(-2125881264);
        ((C40601pw) this.A03.getValue()).A01 = this;
        super.onAttachedToWindow();
        C0DX.A0C(-1488920498, iA06);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-183321117);
        ((C40601pw) this.A03.getValue()).A01 = null;
        super.onDetachedFromWindow();
        C0DX.A0C(1541129807, iA06);
    }
}
