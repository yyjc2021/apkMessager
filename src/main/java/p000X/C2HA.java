package p000X;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: X.2HA, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2HA {
    public int A00;
    public int A01;
    public InterfaceC44806L6l A02;
    public C49892Hq A03;
    public C2GT A04;
    public C64652wN A05;
    public C2GX A06;
    public List A07;
    public boolean A08;
    public final int A09;
    public final int A0A;
    public final int A0B;
    public final int A0C;
    public final int A0D;
    public final int A0E;
    public final long A0F;
    public final AnonymousClass033 A0G;
    public final AnonymousClass033 A0H;
    public final C41681s6 A0I;
    public final C2HB A0J;
    public final InterfaceC44614KzY A0K;
    public final String A0L;
    public final ArrayList A0M;
    public final ArrayList A0N;
    public final List A0O;
    public final List A0P;
    public final List A0Q;
    public final List A0R;
    public final Map A0S;
    public final Map A0T;
    public final Map A0U;
    public final Map A0V;
    public final Map A0W;
    public final Map A0X;
    public final Set A0Y;
    public final Set A0Z;

    public /* synthetic */ C2HA(C41681s6 c41681s6, C2HB c2hb, C2GX c2gx, InterfaceC44614KzY interfaceC44614KzY, List list, int i, int i2, long j) {
        C2GT c2gt;
        C49892Hq c49892Hq;
        int andIncrement = C2HB.A0G.getAndIncrement();
        int i3 = c2hb != null ? c2hb.A09.A01 : -1;
        ArrayList arrayList = new ArrayList(8);
        C1GB c1gb = c41681s6.A02;
        String simpleName = (c1gb == null || (simpleName = c1gb.getSimpleName()) == null) ? "" : simpleName;
        int iA03 = AbstractC49512Gc.A03(j);
        int iA02 = AbstractC49512Gc.A02(j);
        ArrayList arrayList2 = new ArrayList(8);
        ArrayList arrayListA0u = AnonymousClass050.isEndToEndTestRun ? AnonymousClass001.A0u(8) : null;
        ArrayList arrayList3 = new ArrayList();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashSet hashSet = new HashSet();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(8);
        HashSet hashSet2 = new HashSet(4);
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(8);
        AnonymousClass033 anonymousClass033 = new AnonymousClass033(8);
        AnonymousClass033 anonymousClass0332 = new AnonymousClass033(8);
        if (c2hb != null) {
            C2I8 c2i8 = c2hb.A09;
            c2gt = c2i8.A09;
            c49892Hq = c2i8.A08;
        } else {
            c2gt = null;
            c49892Hq = null;
        }
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        this.A0I = c41681s6;
        this.A0F = j;
        this.A0J = c2hb;
        this.A0C = i;
        this.A0D = i2;
        this.A0K = interfaceC44614KzY;
        this.A0A = andIncrement;
        this.A0B = i3;
        this.A0P = arrayList;
        this.A0L = simpleName;
        this.A0E = iA03;
        this.A09 = iA02;
        this.A0R = arrayList2;
        this.A0Q = arrayListA0u;
        this.A0O = arrayList3;
        this.A0T = map;
        this.A0S = map2;
        this.A0Y = hashSet;
        this.A0X = linkedHashMap;
        this.A0N = arrayList4;
        this.A0M = arrayList5;
        this.A0V = linkedHashMap2;
        this.A0Z = hashSet2;
        this.A0U = linkedHashMap3;
        this.A0G = anonymousClass033;
        this.A0H = anonymousClass0332;
        this.A01 = 0;
        this.A00 = 0;
        this.A02 = null;
        this.A04 = c2gt;
        this.A03 = c49892Hq;
        this.A08 = false;
        this.A07 = list;
        this.A06 = c2gx;
        this.A05 = null;
        this.A0W = linkedHashMap4;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2HA) {
                C2HA c2ha = (C2HA) obj;
                if (C24750yX.areEqual(this.A0I, c2ha.A0I)) {
                    long j = this.A0F;
                    long j2 = c2ha.A0F;
                    C49502Gb c49502Gb = C49502Gb.$redex_init_class;
                    if (j != j2 || !C24750yX.areEqual(this.A0J, c2ha.A0J) || this.A0C != c2ha.A0C || this.A0D != c2ha.A0D || !C24750yX.areEqual(this.A0K, c2ha.A0K) || this.A0A != c2ha.A0A || this.A0B != c2ha.A0B || !C24750yX.areEqual(this.A0P, c2ha.A0P) || !C24750yX.areEqual(this.A0L, c2ha.A0L) || this.A0E != c2ha.A0E || this.A09 != c2ha.A09 || !C24750yX.areEqual(this.A0R, c2ha.A0R) || !C24750yX.areEqual(this.A0Q, c2ha.A0Q) || !C24750yX.areEqual(this.A0O, c2ha.A0O) || !C24750yX.areEqual(this.A0T, c2ha.A0T) || !C24750yX.areEqual(this.A0S, c2ha.A0S) || !C24750yX.areEqual(this.A0Y, c2ha.A0Y) || !C24750yX.areEqual(this.A0X, c2ha.A0X) || !C24750yX.areEqual(this.A0N, c2ha.A0N) || !C24750yX.areEqual(this.A0M, c2ha.A0M) || !C24750yX.areEqual(this.A0V, c2ha.A0V) || !C24750yX.areEqual(this.A0Z, c2ha.A0Z) || !C24750yX.areEqual(this.A0U, c2ha.A0U) || !C24750yX.areEqual(this.A0G, c2ha.A0G) || !C24750yX.areEqual(this.A0H, c2ha.A0H) || this.A01 != c2ha.A01 || this.A00 != c2ha.A00 || !C24750yX.areEqual(this.A02, c2ha.A02) || !C24750yX.areEqual(this.A04, c2ha.A04) || !C24750yX.areEqual(this.A03, c2ha.A03) || this.A08 != c2ha.A08 || !C24750yX.areEqual(this.A07, c2ha.A07) || !C24750yX.areEqual(this.A06, c2ha.A06) || !C24750yX.areEqual(this.A05, c2ha.A05) || !C24750yX.areEqual(this.A0W, c2ha.A0W)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA06 = C18N.A06(this.A0I);
        long j = this.A0F;
        C49502Gb c49502Gb = C49502Gb.$redex_init_class;
        int iA01 = (((AbstractC56782gY.A01((((((((((AnonymousClass002.A03(this.A0H, AnonymousClass002.A03(this.A0G, AnonymousClass002.A03(this.A0U, AnonymousClass002.A03(this.A0Z, AnonymousClass002.A03(this.A0V, AnonymousClass002.A03(this.A0M, AnonymousClass002.A03(this.A0N, AnonymousClass002.A03(this.A0X, AnonymousClass002.A03(this.A0Y, AnonymousClass002.A03(this.A0S, AnonymousClass002.A03(this.A0T, AnonymousClass002.A03(this.A0O, (AnonymousClass002.A03(this.A0R, (((AnonymousClass001.A04(this.A0L, AnonymousClass002.A03(this.A0P, (((((((((((AnonymousClass002.A01(j, iA06) + AnonymousClass001.A00(this.A0J)) * 31) + this.A0C) * 31) + this.A0D) * 31) + AnonymousClass001.A00(this.A0K)) * 31) + this.A0A) * 31) + this.A0B) * 31)) + this.A0E) * 31) + this.A09) * 31) + AnonymousClass001.A00(this.A0Q)) * 31)))))))))))) + this.A01) * 31) + this.A00) * 31 * 31) + AnonymousClass001.A00(this.A02)) * 31) + AnonymousClass001.A00(this.A04)) * 31) + AnonymousClass001.A00(this.A03)) * 31, this.A08) + AnonymousClass001.A00(this.A07)) * 31) + AnonymousClass001.A00(this.A06)) * 31;
        C64652wN c64652wN = this.A05;
        return C18N.A07(this.A0W, (iA01 + (c64652wN != null ? c64652wN.hashCode() : 0)) * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ReductionState(componentContext=");
        sbA0k.append(this.A0I);
        sbA0k.append(", sizeConstraints=");
        sbA0k.append((Object) C49502Gb.A04(this.A0F));
        sbA0k.append(", currentLayoutState=");
        sbA0k.append(this.A0J);
        sbA0k.append(", rootX=");
        sbA0k.append(this.A0C);
        sbA0k.append(", rootY=");
        sbA0k.append(this.A0D);
        sbA0k.append(", rootLayoutResult=");
        sbA0k.append(this.A0K);
        sbA0k.append(", id=");
        sbA0k.append(this.A0A);
        sbA0k.append(", previousLayoutStateId=");
        sbA0k.append(this.A0B);
        sbA0k.append(", mountableOutputs=");
        sbA0k.append(this.A0P);
        sbA0k.append(", componentRootName=");
        sbA0k.append(this.A0L);
        sbA0k.append(", widthSpec=");
        sbA0k.append(this.A0E);
        sbA0k.append(", heightSpec=");
        sbA0k.append(this.A09);
        sbA0k.append(", visibilityOutputs=");
        sbA0k.append(this.A0R);
        sbA0k.append(", testOutputs=");
        sbA0k.append(this.A0Q);
        sbA0k.append(", componentScopes=");
        sbA0k.append(this.A0O);
        sbA0k.append(", componentKeyToBounds=");
        sbA0k.append(this.A0T);
        sbA0k.append(", componentHandleToBounds=");
        sbA0k.append(this.A0S);
        sbA0k.append(", duplicatedTransitionIds=");
        sbA0k.append(this.A0Y);
        sbA0k.append(", transitionIdMapping=");
        sbA0k.append(this.A0X);
        sbA0k.append(", mountableOutputTops=");
        sbA0k.append(this.A0N);
        sbA0k.append(", mountableOutputBottoms=");
        sbA0k.append(this.A0M);
        sbA0k.append(", incrementalMountOutputs=");
        sbA0k.append(this.A0V);
        sbA0k.append(", renderUnitIdsWhichHostRenderTrees=");
        sbA0k.append(this.A0Z);
        sbA0k.append(", dynamicValueOutputs=");
        sbA0k.append(this.A0U);
        sbA0k.append(", animatableItems=");
        sbA0k.append(this.A0G);
        sbA0k.append(", outputsIdToPositionMap=");
        sbA0k.append(this.A0H);
        sbA0k.append(AbstractC165597oP.A00(121));
        sbA0k.append(this.A01);
        sbA0k.append(", height=");
        sbA0k.append(this.A00);
        sbA0k.append(", rootNode=");
        sbA0k.append((Object) null);
        sbA0k.append(", diffTreeRoot=");
        sbA0k.append(this.A02);
        sbA0k.append(", currentTransitionId=");
        sbA0k.append(this.A04);
        sbA0k.append(", currentLayoutOutputAffinityGroup=");
        sbA0k.append(this.A03);
        sbA0k.append(", hasComponentsExcludedFromIncrementalMount=");
        sbA0k.append(this.A08);
        sbA0k.append(", attachables=");
        sbA0k.append(this.A07);
        sbA0k.append(", transitionData=");
        sbA0k.append(this.A06);
        sbA0k.append(", workingRangeContainer=");
        sbA0k.append(this.A05);
        sbA0k.append(", stateReads=");
        return AnonymousClass001.A0a(this.A0W, sbA0k);
    }
}
