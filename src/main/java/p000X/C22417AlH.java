package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.google.common.collect.ImmutableList;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.AlH, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22417AlH implements InterfaceC162817jQ {

    /* renamed from: $t */
    public final int f896$t;
    public final Object A00;
    public final Object A01;

    public C22417AlH(ThreadKey threadKey, C1279360w c1279360w, int i) {
        this.f896$t = i;
        this.A00 = c1279360w;
        this.A01 = threadKey;
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x0179, code lost:
    
        if (r0 == false) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00f0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00d2 A[SYNTHETIC] */
    @Override // p000X.InterfaceC162817jQ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object AHC(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10) {
        C130386Bn c130386Bn;
        boolean z;
        boolean zBooleanValue;
        boolean z2;
        Iterator<E> it;
        ImmutableList immutableListA02;
        C130356Bk c130356Bk;
        boolean z3;
        if (this.f896$t == 0) {
            Boolean bool = (Boolean) obj;
            c130386Bn = (C130386Bn) obj2;
            C1279360w c1279360w = (C1279360w) this.A00;
            ThreadKey threadKey = (ThreadKey) this.A01;
            C24750yX.A0G(c130386Bn, 3);
            FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(c1279360w.A00);
            C24750yX.A0G(fbUserSessionA0G, 0);
            C272118f.A01(82231);
            if (C5LG.A00(fbUserSessionA0G)) {
                ImmutableList immutableList = c130386Bn.A0A;
                C24750yX.A0C(immutableList);
                if ((immutableList instanceof Collection) && immutableList.isEmpty()) {
                    return c130386Bn;
                }
                Iterator<E> it2 = immutableList.iterator();
                while (it2.hasNext()) {
                    if (it2.next() instanceof C198039Ww) {
                        C27528Cwk c27528Cwk = (C27528Cwk) C272118f.A01(82233);
                        C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A05(65552));
                        Long lA00 = c27528Cwk.A00();
                        if (lA00 != null) {
                            if (C273418w.A00(c27528Cwk.A00) - lA00.longValue() > 2592000000L) {
                                z = true;
                                ImmutableList.Builder builder = ImmutableList.builder();
                                ArrayList arrayListA0t = AnonymousClass001.A0t();
                                it = immutableList.iterator();
                                while (it.hasNext()) {
                                    Object next = it.next();
                                    InterfaceC164647mX interfaceC164647mX = (InterfaceC164647mX) next;
                                    if (interfaceC164647mX instanceof C130856Dp) {
                                        if (((C130856Dp) interfaceC164647mX).A01.ordinal() != 2) {
                                            arrayListA0t.add(next);
                                        }
                                        z3 = z;
                                        if (!z3) {
                                            arrayListA0t.add(next);
                                        }
                                    } else {
                                        if (interfaceC164647mX instanceof C6Fb) {
                                            z3 = z;
                                        } else if (interfaceC164647mX instanceof C198039Ww) {
                                            z3 = z2;
                                        } else {
                                            arrayListA0t.add(next);
                                        }
                                        if (!z3) {
                                        }
                                    }
                                }
                                immutableListA02 = C1C4.A02(builder, arrayListA0t);
                                c130356Bk = new C130356Bk(c130386Bn);
                                c130356Bk.A02(immutableListA02);
                            } else {
                                z = false;
                                C130876Dr c130876Dr = (C130876Dr) c130386Bn.B06().A00(C130876Dr.A01);
                                if (c130876Dr != null) {
                                    long j = c130876Dr.A00;
                                    if (Long.valueOf(j) != null) {
                                        Long lA002 = c27528Cwk.A00();
                                        z2 = lA002 == null || j <= lA002.longValue();
                                        z = true;
                                        ImmutableList.Builder builder2 = ImmutableList.builder();
                                        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                                        it = immutableList.iterator();
                                        while (it.hasNext()) {
                                        }
                                        immutableListA02 = C1C4.A02(builder2, arrayListA0t2);
                                        c130356Bk = new C130356Bk(c130386Bn);
                                        c130356Bk.A02(immutableListA02);
                                    } else {
                                        C0M4 c0m4 = ((C27065CoG) C272118f.A01(82232)).A00.A00;
                                        FbSharedPreferences fbSharedPreferencesA0R = C18N.A0R(c0m4);
                                        C28061Ce c28061Ce = C1DM.A6I;
                                        Boolean bool2 = null;
                                        if (fbSharedPreferencesA0R.BRj(c28061Ce)) {
                                            try {
                                                Object objA07 = new Gson().A07(AbstractC93754aD.A0q(C18N.A0R(c0m4), c28061Ce), new C32430FJx().type);
                                                C24750yX.A0C(objA07);
                                                Map map = (Map) objA07;
                                                if (map.containsKey(AbstractC93744aC.A0n(threadKey))) {
                                                    bool2 = (Boolean) map.get(AbstractC93744aC.A0n(threadKey));
                                                }
                                            } catch (Exception unused) {
                                            }
                                        }
                                        if (bool != null) {
                                            zBooleanValue = bool.booleanValue();
                                        } else if (bool2 == null) {
                                            z2 = false;
                                            ImmutableList.Builder builder22 = ImmutableList.builder();
                                            ArrayList arrayListA0t22 = AnonymousClass001.A0t();
                                            it = immutableList.iterator();
                                            while (it.hasNext()) {
                                            }
                                            immutableListA02 = C1C4.A02(builder22, arrayListA0t22);
                                            c130356Bk = new C130356Bk(c130386Bn);
                                            c130356Bk.A02(immutableListA02);
                                        } else {
                                            zBooleanValue = bool2.booleanValue();
                                        }
                                        z2 = true;
                                    }
                                    z = true;
                                    ImmutableList.Builder builder222 = ImmutableList.builder();
                                    ArrayList arrayListA0t222 = AnonymousClass001.A0t();
                                    it = immutableList.iterator();
                                    while (it.hasNext()) {
                                    }
                                    immutableListA02 = C1C4.A02(builder222, arrayListA0t222);
                                    c130356Bk = new C130356Bk(c130386Bn);
                                    c130356Bk.A02(immutableListA02);
                                }
                            }
                        }
                    }
                }
            }
            return c130386Bn;
        }
        C6CN c6cn = (C6CN) obj;
        c130386Bn = (C130386Bn) obj2;
        ThreadKey threadKey2 = (ThreadKey) this.A01;
        C24750yX.A0G(c130386Bn, 3);
        if (c6cn != null) {
            ImmutableList immutableList2 = c130386Bn.A0A;
            if (!immutableList2.isEmpty()) {
                Iterator it3 = immutableList2.iterator();
                C131096Es c131096Es = new C131096Es(c6cn, new C131086Er(threadKey2.A1F()), it3);
                c130356Bk = new C130356Bk(c130386Bn);
                ImmutableList.Builder builder3 = ImmutableList.builder();
                builder3.addAll(c131096Es);
                builder3.addAll(it3);
                immutableListA02 = builder3.build();
                c130356Bk.A02(immutableListA02);
            }
            return c130386Bn;
        }
        c130356Bk = new C130356Bk(c130386Bn);
        return new C130386Bn(c130356Bk);
    }
}
