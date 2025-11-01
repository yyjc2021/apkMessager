package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.Constants;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class HGE implements Callable {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C32809FcT A01;
    public final /* synthetic */ boolean A02;

    public HGE(FbUserSession fbUserSession, C32809FcT c32809FcT, boolean z) {
        this.A01 = c32809FcT;
        this.A00 = fbUserSession;
        this.A02 = z;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        Collection collectionA0c;
        C32809FcT c32809FcT = this.A01;
        FbUserSession fbUserSession = this.A00;
        boolean z = this.A02;
        G0D g0d = (G0D) C273318u.A05(c32809FcT.A00, 99555);
        try {
            C34241GEk c34241GEk = g0d.A01;
            C0M4 c0m4 = g0d.A00;
            Object objA01 = C272118f.A01(67386);
            Integer num = C0RG.A0C;
            C2BG c2bg = C2BG.A00;
            AbstractC93764aE.A0k(1, c34241GEk, c0m4, objA01);
            C24750yX.A0G(num, 6);
            C24750yX.A0G(c2bg, 12);
            C2MA c2ma = C2MA.NOT_BLOCKED;
            int i = z ? Constants.LOAD_RESULT_DEX2OAT_TRY_PERIODIC_PGO_COMP_ATTEMPTED : 0;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            ListenableFuture listenableFutureA00 = C34241GEk.A00(fbUserSession, c2ma, null, i);
            if (!c2bg.equals(c2bg)) {
                listenableFutureA00 = AbstractC33076FjY.A00(c2bg, listenableFutureA00);
            }
            collectionA0c = (Collection) ECF.A1D(AbstractC48372Be.A00(c0m4, listenableFutureA00, "OpFetchOrcaContactList failed", "OpFetchOrcaContactList failed", new C36188HIk(objA01, 0)));
        } catch (InterruptedException | ExecutionException e) {
            C18960nH.A0I("BlockedPeopleFetcher", "Cannot fetch contacts using msys", e);
            collectionA0c = C18N.A0c();
        }
        List listA0s = AbstractC12100Xa.A0s(AnonymousClass001.A0v(collectionA0c), new C36127HFr());
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C48332Ba c48332Ba = (C48332Ba) AbstractC29061Hl.A06(fbUserSession, 65744);
        Iterator it = listA0s.iterator();
        while (it.hasNext()) {
            User userA0Z = C18N.A0Z(it);
            String str = userA0Z.A17;
            if (ECI.A0f(c48332Ba, str) == null) {
                arrayListA0t.add(userA0Z);
            }
            String strA12 = AbstractC22357AkI.A12(DateFormat.getDateInstance(), userA0Z.A0M);
            HashSet hashSetA0x = AnonymousClass001.A0x();
            String strA0z = AbstractC22353AkE.A0z(userA0Z);
            C2N6.A07(strA0z, "name");
            boolean zA0C = userA0Z.A0C();
            C2MA c2maA02 = userA0Z.A02();
            C24750yX.A0C(c2maA02);
            int iOrdinal = c2maA02.ordinal();
            Integer num2 = iOrdinal != 2 ? iOrdinal != 1 ? C0RG.A00 : C0RG.A0C : C0RG.A01;
            HashSet hashSetA0m = ECJ.A0m(num2, "blockedType", hashSetA0x, hashSetA0x);
            C2N6.A07(strA12, "blockedDate");
            String str2 = userA0Z.A1S;
            boolean zA0D = userA0Z.A0D();
            boolean z2 = userA0Z.A2E;
            String str3 = userA0Z.A1R;
            GLB glb = new GLB();
            C2N6.A07(strA12, "blockedDate");
            glb.A01 = strA12;
            glb.A00 = num2;
            glb.A02 = str;
            glb.A07 = zA0C;
            glb.A08 = z2;
            glb.A09 = zA0D;
            glb.A0A = z;
            C2N6.A07(strA0z, "name");
            glb.A03 = strA0z;
            glb.A04 = str3;
            glb.A05 = str2;
            glb.A06 = Collections.unmodifiableSet(hashSetA0m);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            builderA0x.add((Object) glb);
        }
        c48332Ba.A03(arrayListA0t);
        return C1C4.A01(builderA0x);
    }
}
