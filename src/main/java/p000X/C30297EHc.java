package p000X;

import android.content.Context;
import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.base.Function;
import com.google.common.base.Functions$FunctionComposition;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.util.AbstractCollection;
import java.util.HashSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.EHc */
/* loaded from: classes7.dex */
public final class C30297EHc implements HQY {
    public InterfaceC76673fl A00;
    public final C0M4 A03 = ECG.A0F(66026);
    public final C0M4 A02 = C271818c.A00(67887);
    public final C0M4 A01 = C271818c.A00(68032);

    public C30297EHc(C45U c45u) {
        this.A00 = c45u.BBz();
    }

    public static ImmutableList A00(ImmutableList immutableList) {
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        C4GG it = immutableList.iterator();
        while (it.hasNext()) {
            builderA0x.add((Object) Long.valueOf(Long.parseLong(((UserKey) it.next()).f3830id)));
        }
        return builderA0x.build();
    }

    @Override // p000X.HQY
    public ListenableFuture ATs(FbUserSession fbUserSession, C34337GIt c34337GIt, UserKey userKey) {
        return C2AA.A02(ECW.A00(this, 14), ATu(fbUserSession, c34337GIt, ImmutableList.m411of((Object) userKey)), C26G.A01);
    }

    @Override // p000X.HQY
    public ListenableFuture ATt(FbUserSession fbUserSession, ThreadSummary threadSummary, ImmutableList immutableList) {
        Object objA03 = C1C7.A03(this.A00, fbUserSession, 16671);
        return C2AA.A02(new EKH(0, objA03, threadSummary, this), ATu(fbUserSession, C34337GIt.A05, immutableList), C26G.A01);
    }

    @Override // p000X.HQY
    public ListenableFuture ATu(FbUserSession fbUserSession, final C34337GIt c34337GIt, ImmutableList immutableList) {
        ListenableFuture listenableFutureA06;
        Function functions$FunctionComposition;
        this.A02.get();
        C4GG it = immutableList.iterator();
        while (true) {
            if (it.hasNext()) {
                if (((UserKey) it.next()).type != EnumC27841Bf.FACEBOOK) {
                    ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                    C4GG it2 = immutableList.iterator();
                    while (it2.hasNext()) {
                        User userA00 = ((C48332Ba) C1C7.A03(this.A00, fbUserSession, 65744)).A00((UserKey) it2.next());
                        if (userA00 != null) {
                            builderA0x.add((Object) userA00);
                        }
                    }
                    listenableFutureA06 = C1E6.A09(builderA0x.build());
                }
            } else if (c34337GIt.A03) {
                C30351EJj c30351EJj = new C30351EJj(this, fbUserSession, 0);
                InterfaceC76673fl interfaceC76673fl = this.A00;
                Integer num = C1C7.A00;
                C29931Lm c29931Lm = new C29931Lm(interfaceC76673fl, fbUserSession, 16751);
                this.A01.get();
                final C475527g c475527g = (C475527g) c29931Lm.get();
                final ImmutableList immutableListA00 = A00(immutableList);
                if (c34337GIt.A04) {
                    final long j = c34337GIt.A00;
                    final InterfaceC90764Lk interfaceC90764Lk = (InterfaceC90764Lk) c475527g.A06.get();
                    HashSet hashSetA0x = AnonymousClass001.A0x();
                    Integer numA0r = AbstractC22354AkF.A0r();
                    if (immutableListA00 == null) {
                        C2N6.A07(immutableListA00, "contactIdsToInclude");
                        throw C0RU.createAndThrow();
                    }
                    C477928l c477928l = new C477928l(null, null, immutableListA00, null, numA0r, 60, null, null, null, AbstractC93764aE.A0e("contactIdsToInclude", hashSetA0x, hashSetA0x), false, false, false, false, false, false, false);
                    SettableFuture settableFutureA0f = C18N.A0f();
                    C475527g.A03(c477928l, c475527g, new C62962t4(2, c475527g, settableFutureA0f, interfaceC90764Lk, c477928l), null);
                    listenableFutureA06 = C2AA.A00(new InterfaceC878647k() { // from class: X.H7r
                        @Override // p000X.InterfaceC878647k
                        public final ListenableFuture A8o(Object obj) {
                            C475527g c475527g2 = c475527g;
                            ImmutableList immutableList2 = immutableListA00;
                            AbstractCollection abstractCollection = (AbstractCollection) obj;
                            return abstractCollection.size() == immutableList2.size() ? new C1FJ(abstractCollection) : C475527g.A02(c475527g2, interfaceC90764Lk, immutableList2, j);
                        }
                    }, settableFutureA0f, C1E5.A01);
                    functions$FunctionComposition = new Functions$FunctionComposition(c30351EJj, new C30351EJj(c34337GIt, immutableList, 1));
                } else {
                    HashSet hashSetA0x2 = AnonymousClass001.A0x();
                    Integer numA0r2 = AbstractC22354AkF.A0r();
                    if (immutableListA00 == null) {
                        C2N6.A07(immutableListA00, "contactIdsToInclude");
                        throw C0RU.createAndThrow();
                    }
                    listenableFutureA06 = c475527g.A06(new C477928l(null, null, immutableListA00, null, numA0r2, 0, null, null, null, AbstractC93764aE.A0e("contactIdsToInclude", hashSetA0x2, hashSetA0x2), false, false, false, false, false, false, true));
                    functions$FunctionComposition = new Functions$FunctionComposition(c30351EJj, new C30351EJj(c34337GIt, immutableList, 1));
                }
            } else {
                InterfaceC76673fl interfaceC76673fl2 = this.A00;
                Integer num2 = C1C7.A00;
                C29931Lm c29931Lm2 = new C29931Lm(interfaceC76673fl2, fbUserSession, 65744);
                final C29931Lm c29931Lm3 = new C29931Lm(interfaceC76673fl2, fbUserSession, 16751);
                this.A01.get();
                final ImmutableList immutableListA002 = A00(immutableList);
                ECa eCa = new ECa(new HOF() { // from class: X.EMW
                    @Override // p000X.HOF
                    public final void BUk(Object obj) {
                        C0M4 c0m4 = c29931Lm3;
                        ImmutableList immutableList2 = immutableListA002;
                        C475527g c475527g2 = (C475527g) c0m4.get();
                        obj.getClass();
                        c475527g2.A08(new ECZ(obj, 0), immutableList2, false, false);
                    }
                }, 38);
                EMM emm = new EMM(1, immutableList, c29931Lm2, immutableListA002);
                C479529d c479529d = new C479529d();
                eCa.invoke(c479529d.A00(emm, false, true));
                listenableFutureA06 = c479529d.A00;
            }
        }
        functions$FunctionComposition = new C30351EJj(c34337GIt, immutableList, 1);
        return C2AA.A02(functions$FunctionComposition, listenableFutureA06, C26G.A01);
    }

    @Override // p000X.HQY
    public LiveData AU9(FbUserSession fbUserSession, UserKey userKey) {
        Context context = (Context) this.A03.get();
        C30445ENk c30445ENk = new C30445ENk();
        c30445ENk.A01 = fbUserSession;
        c30445ENk.A05 = userKey;
        c30445ENk.A00 = context;
        c30445ENk.A02 = C271818c.A00(67887);
        c30445ENk.A03 = C271818c.A00(67682);
        C33753Fv2 c33753Fv2 = new C33753Fv2(c30445ENk);
        C24750yX.A0G(context, 1);
        FZ5 fz5 = new FZ5();
        fz5.A03 = userKey;
        fz5.A02 = c33753Fv2;
        fz5.A01 = C27791Ba.A00(context, 65619);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c30445ENk.A04 = fz5;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c30445ENk;
    }
}
