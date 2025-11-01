package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class H6F implements HOW {

    /* renamed from: $t */
    public final int f2017$t;
    public final Object A00;

    public H6F(Object obj, int i) {
        this.f2017$t = i;
        this.A00 = obj;
    }

    @Override // p000X.HOW
    public /* bridge */ /* synthetic */ void CHP(Object obj) {
        Executor executorA1F;
        Runnable runnableC21579ASd;
        C5O7 c5o7;
        Object obj2;
        switch (this.f2017$t) {
            case 0:
                C112255Nq c112255Nq = (C112255Nq) obj;
                C24750yX.A0G(c112255Nq, 0);
                G3G g3g = (G3G) this.A00;
                ThreadKey threadKey = g3g.A00;
                if (threadKey == null || (c5o7 = (C5O7) c112255Nq.A00.A04) == null || (obj2 = c5o7.A04) == null) {
                    return;
                }
                ECS ecs = (ECS) obj2;
                if (C18N.A04(ecs) > 0) {
                    long jA09 = AbstractC93734aB.A09(ecs.mResultSet.getString(0, 0));
                    if (jA09 != threadKey.A03) {
                        HNH hnh = g3g.A01;
                        g3g.A01 = null;
                        InterfaceC112105Nb interfaceC112105Nb = g3g.A02;
                        if (interfaceC112105Nb != null) {
                            interfaceC112105Nb.Cp8(g3g.A03);
                        }
                        g3g.A02 = null;
                        g3g.A00 = null;
                        if (ecs.mResultSet.getInteger(0, 1) != 2) {
                            ecs.mResultSet.getInteger(0, 1);
                            return;
                        }
                        ThreadKey threadKeyA0A = ThreadKey.A0A(jA09);
                        executorA1F = AbstractC93734aB.A1F(16398);
                        runnableC21579ASd = new HE2(threadKey, threadKeyA0A, hnh);
                        break;
                    } else {
                        return;
                    }
                } else {
                    return;
                }
                break;
            case 1:
                C24750yX.A0G(obj, 0);
                ((AnonymousClass794) this.A00).A09(obj);
                return;
            case 2:
                C34324GIf c34324GIf = (C34324GIf) obj;
                C24750yX.A0G(c34324GIf, 0);
                C30446ENl c30446ENl = (C30446ENl) this.A00;
                int i = C30446ENl.A0E;
                GPV gpv = (GPV) C273418w.A0D(c30446ENl.A07);
                String str = "fbUserSession";
                if (c30446ENl.A01 != null) {
                    List list = c34324GIf.A01;
                    C273418w.A0C(gpv.A00).markerAnnotate(554175916, "row_count", list.size());
                    C273418w.A0C(gpv.A00).markerPoint(554175916, "onRenderStart");
                    C32816Fcc c32816Fcc = c30446ENl.A04;
                    if (c32816Fcc == null) {
                        str = "renderer";
                    } else {
                        FbUserSession fbUserSession = c30446ENl.A01;
                        if (fbUserSession != null) {
                            LithoView lithoView = c32816Fcc.A05;
                            C41681s6 c41681s6 = lithoView.A0A;
                            C24750yX.A0C(c41681s6);
                            C25431BwV c25431BwV = new C25431BwV();
                            C31865Eui c31865Eui = new C31865Eui(c25431BwV, c41681s6, 0, 0);
                            c31865Eui.A03 = new String[]{"colorScheme", "fbUserSession", "menuButtonList", "migOnUpListener", "renderingConfiguration", "rows"};
                            BitSet bitSetA1D = AbstractC93734aB.A1D(6);
                            c31865Eui.A02 = bitSetA1D;
                            c31865Eui.A01 = c25431BwV;
                            c31865Eui.A00 = c41681s6;
                            bitSetA1D.clear();
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c25431BwV.A00 = fbUserSession;
                            bitSetA1D.set(1);
                            List<FYC> list2 = c34324GIf.A02;
                            ArrayList arrayListA1R = AnonymousClass177.A1R(list2);
                            for (FYC fyc : list2) {
                                int i2 = AbstractC93944aY.A00;
                                EnumC34131dQ enumC34131dQ = fyc.A01;
                                EnumC45771zl enumC45771zl = EnumC45771zl.SIZE_32;
                                MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(c32816Fcc.A03);
                                String str2 = fyc.A02;
                                View.OnClickListener onClickListener = fyc.A00;
                                C24750yX.A0G(enumC34131dQ, 1);
                                C24750yX.A0G(migColorSchemeA0o, 3);
                                CAg cAg = new CAg();
                                cAg.A01 = enumC34131dQ;
                                cAg.A02 = enumC45771zl;
                                cAg.A04 = migColorSchemeA0o;
                                cAg.A05 = str2;
                                cAg.A00 = onClickListener;
                                cAg.A03 = AbstractC165607oQ.A0M();
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA1R.add(cAg);
                            }
                            ArrayList arrayListA0g = AbstractC12100Xa.A0g(arrayListA1R);
                            if (!c34324GIf.A00.isEmpty()) {
                                arrayListA0g.add(((C61612qq) C273418w.A0D(c32816Fcc.A04)).A04(c32816Fcc.A00, fbUserSession, new C35525Gto(c34324GIf), new C35526Gtp(fbUserSession, c32816Fcc), null, 0, false));
                            }
                            c31865Eui.A01.A05 = arrayListA0g;
                            c31865Eui.A02.set(2);
                            ImmutableList immutableListCopyOf = ImmutableList.copyOf((Iterable) list);
                            C24750yX.A0C(immutableListCopyOf);
                            C25431BwV c25431BwV2 = c31865Eui.A01;
                            c25431BwV2.A04 = immutableListCopyOf;
                            BitSet bitSet = c31865Eui.A02;
                            bitSet.set(5);
                            c25431BwV2.A03 = c32816Fcc.A06.A01;
                            bitSet.set(4);
                            MigColorScheme migColorSchemeA0o2 = AbstractC165627oS.A0o(c32816Fcc.A03);
                            C25431BwV c25431BwV3 = c31865Eui.A01;
                            c25431BwV3.A01 = migColorSchemeA0o2;
                            BitSet bitSet2 = c31865Eui.A02;
                            bitSet2.set(0);
                            c25431BwV3.A02 = c32816Fcc.A08;
                            bitSet2.set(3);
                            AbstractC88894Cm.A05(bitSet2, c31865Eui.A03, 6);
                            c31865Eui.A0D();
                            C25431BwV c25431BwV4 = c31865Eui.A01;
                            C24750yX.A0C(c25431BwV4);
                            lithoView.A11(c25431BwV4);
                            return;
                        }
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 3:
                C112255Nq c112255Nq2 = (C112255Nq) obj;
                C24750yX.A0G(c112255Nq2, 0);
                AnonymousClass624 anonymousClass624 = (AnonymousClass624) this.A00;
                executorA1F = anonymousClass624.A06;
                runnableC21579ASd = new RunnableC21579ASd(anonymousClass624, c112255Nq2);
                break;
            default:
                return;
        }
        executorA1F.execute(runnableC21579ASd);
    }
}
