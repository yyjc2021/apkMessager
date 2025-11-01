package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.search.constants.ClientDataSourceIdentifier;
import com.facebook.messaging.search.constants.DataSourceIdentifier;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class GoY implements HNN {

    /* renamed from: $t */
    public final int f1892$t;
    public final Object A00;

    public GoY(Object obj, int i) {
        this.f1892$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:79:0x01c3, code lost:
    
        if (r1.A05(r0) != false) goto L80;
     */
    /* JADX WARN: Removed duplicated region for block: B:69:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0219  */
    @Override // p000X.HNN
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CHS(ImmutableList immutableList, String str, boolean z) {
        ListenableFuture listenableFutureA0o;
        C35958H8w c35958H8w;
        C0M4 c0m4;
        F2s f2s;
        ImmutableList immutableListM410of = immutableList;
        switch (this.f1892$t) {
            case 0:
                F2j f2j = (F2j) this.A00;
                if (!AbstractC29281Ij.A0B(str, F2j.A03(f2j))) {
                    return;
                }
                GRi gRi = f2j.A06;
                if (!((GLR) C273418w.A0D(gRi.A0G)).A02(gRi.A07)) {
                    F2j.A0B(f2j, ((G8M) f2j.A0P.get()).A00(immutableListM410of, str, false), z);
                    f2j.A06.A0f = false;
                    return;
                }
                GRi gRi2 = f2j.A06;
                boolean z2 = gRi2.A0g;
                GQG gqg = (GQG) C273418w.A0D(gRi2.A0H);
                ArrayList arrayList = gRi2.A0Z;
                ImmutableList immutableList2 = gRi2.A0W;
                if (!z2) {
                    C18P.A1I(arrayList, immutableList2);
                    GLR glr = (GLR) C273418w.A0D(gqg.A02);
                    FbUserSession fbUserSession = gqg.A00;
                    if (glr.A02(fbUserSession) && GQG.A02(gqg) && ((GLR) C273418w.A0D(gqg.A02)).A04(fbUserSession)) {
                        listenableFutureA0o = GQG.A00(gqg, immutableListM410of, arrayList, immutableList2);
                    } else {
                        listenableFutureA0o = ECH.A0o();
                        C24750yX.A0C(listenableFutureA0o);
                    }
                    c35958H8w = new C35958H8w(3, immutableListM410of, f2j, z);
                    c0m4 = f2j.A0I;
                    break;
                }
                break;
            case 1:
                F2m f2m = (F2m) this.A00;
                if (F2m.A0a(f2m)) {
                    GLR glr2 = (GLR) f2m.A0w.get();
                    FbUserSession fbUserSession2 = f2m.A06;
                    Preconditions.checkNotNull(fbUserSession2);
                    if (!glr2.A03(fbUserSession2)) {
                        if (FLD.A0B.equals(f2m.A0K)) {
                            GLR glr3 = (GLR) f2m.A0w.get();
                            FbUserSession fbUserSession3 = f2m.A06;
                            Preconditions.checkNotNull(fbUserSession3);
                            break;
                        }
                        F2m.A0N(f2m, immutableListM410of, z);
                        f2m.A0c = false;
                        return;
                    }
                    boolean z3 = f2m.A0e;
                    if (F2m.A05(f2m) == C0RG.A0C) {
                        listenableFutureA0o = ECH.A0o();
                    } else {
                        boolean zA0a = F2m.A0a(f2m);
                        GQG gqg2 = (GQG) f2m.A0B.get();
                        ArrayList arrayList2 = f2m.A1A;
                        if (zA0a) {
                            if (!z3) {
                                C24750yX.A0G(arrayList2, 1);
                                GLR glr4 = (GLR) C273418w.A0D(gqg2.A02);
                                FbUserSession fbUserSession4 = gqg2.A00;
                                if (glr4.A03(fbUserSession4) && GQG.A02(gqg2) && ((GLR) C273418w.A0D(gqg2.A02)).A04(fbUserSession4)) {
                                    listenableFutureA0o = GQG.A00(gqg2, immutableListM410of, arrayList2, null);
                                }
                            }
                            listenableFutureA0o = ECH.A0o();
                            C24750yX.A0C(listenableFutureA0o);
                        } else {
                            if (!z3) {
                                C24750yX.A0G(arrayList2, 1);
                                GLR glr5 = (GLR) C273418w.A0D(gqg2.A02);
                                FbUserSession fbUserSession5 = gqg2.A00;
                                if (!glr5.A05(fbUserSession5) || !GQG.A02(gqg2) || !((GLR) C273418w.A0D(gqg2.A02)).A04(fbUserSession5)) {
                                }
                            }
                            listenableFutureA0o = ECH.A0o();
                            C24750yX.A0C(listenableFutureA0o);
                        }
                    }
                    c35958H8w = new C35958H8w(5, immutableListM410of, f2m, z);
                    c0m4 = f2m.A12;
                    break;
                }
                break;
            default:
                C30607EVz c30607EVz = (C30607EVz) this.A00;
                NavigationTrigger navigationTrigger = C30607EVz.A1A;
                String str2 = c30607EVz.A0V;
                if (str2 == null) {
                    str2 = "";
                }
                String str3 = str;
                if (str == null) {
                    str3 = "";
                }
                if (AbstractC29281Ij.A0B(str2, str3)) {
                    c30607EVz.A0Z = true;
                    if (GLR.A00(c30607EVz.A07, (GLR) c30607EVz.A11.get()) && C18N.A1X(C1CO.A08(), 36313948488015841L)) {
                        ImmutableSet immutableSetA02 = ImmutableSet.A02(AbstractC53412Zr.A01(AbstractC33527Fr6.A00, c30607EVz.A0S));
                        boolean z4 = false;
                        if (!immutableListM410of.isEmpty() && (immutableListM410of.get(0) instanceof F2r)) {
                            z4 = true;
                        }
                        ImmutableList.Builder builder = ImmutableList.builder();
                        ImmutableList.Builder builder2 = ImmutableList.builder();
                        C4GG it = immutableListM410of.iterator();
                        boolean z5 = false;
                        boolean z6 = false;
                        while (it.hasNext()) {
                            FSz fSz = (FSz) it.next();
                            boolean z7 = fSz instanceof F2s;
                            if (z4) {
                                if (z7) {
                                    f2s = (F2s) fSz;
                                    C24750yX.A0G(f2s, 0);
                                    DataSourceIdentifier dataSourceIdentifier = f2s.A02;
                                    if (dataSourceIdentifier != ClientDataSourceIdentifier.A07 && dataSourceIdentifier != ClientDataSourceIdentifier.A08) {
                                    }
                                    if (z5 && immutableSetA02.contains(f2s.A05.A0l)) {
                                        builder.add((Object) fSz);
                                        z6 = true;
                                    } else {
                                        z6 = true;
                                        builder2.add((Object) fSz);
                                    }
                                }
                                if (z6 && !z5) {
                                    ECG.A1P(builder, builder2);
                                    z5 = true;
                                }
                                builder2.add((Object) fSz);
                            } else {
                                if (z7) {
                                    f2s = (F2s) fSz;
                                    C24750yX.A0G(f2s, 0);
                                    DataSourceIdentifier dataSourceIdentifier2 = f2s.A02;
                                    if (dataSourceIdentifier2 == ClientDataSourceIdentifier.A07 || dataSourceIdentifier2 == ClientDataSourceIdentifier.A08) {
                                    }
                                    if (z5) {
                                    }
                                    z6 = true;
                                    builder2.add((Object) fSz);
                                }
                                if (z6) {
                                    ECG.A1P(builder, builder2);
                                    z5 = true;
                                }
                                builder2.add((Object) fSz);
                            }
                        }
                        if (!z5) {
                            ECG.A1P(builder, builder2);
                        }
                        immutableListM410of = builder2.build();
                    }
                    G8M g8m = (G8M) c30607EVz.A15.get();
                    if (AbstractC29281Ij.A09(c30607EVz.A0V) && C18N.A1X(AbstractC93734aB.A0o(c30607EVz.A07, 0), 72343308148352853L)) {
                        immutableListM410of = ImmutableList.m410of();
                    }
                    C24750yX.A0G(immutableListM410of, 0);
                    C30607EVz.A0J(c30607EVz, g8m.A00(immutableListM410of, str, false), z);
                    C18N.A0V(c30607EVz.A13).markerEnd(26425574, (short) 2);
                    return;
                }
                return;
        }
        C1E6.A0C(c0m4, c35958H8w, listenableFutureA0o);
    }
}
