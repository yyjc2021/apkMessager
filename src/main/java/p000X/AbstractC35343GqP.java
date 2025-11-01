package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import redex.C$StoreFenceHelper;

/* renamed from: X.GqP, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC35343GqP implements HNZ {
    public Object A01(Object obj) {
        GCt gCt;
        FbUserSession fbUserSession;
        InterfaceC162287iU interfaceC162287iUA00;
        if (this instanceof F3O) {
            F3O f3o = (F3O) this;
            User user = (User) obj;
            C24750yX.A0G(user, 0);
            Name name = user.A0a;
            if (AbstractC1083856y.A00(name.A00()) == null) {
                return null;
            }
            Context context = f3o.A00;
            C109255Au c109255AuA01 = C109255Au.A01(context.getDrawable(C01892.fb_ic_send_filled_24), new DSM(f3o, user, 1), context.getString(2132030166), context.getColor(C01872._name_removed__res_0x7f1802a5));
            C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
            c1083656wA0c.A05(ECF.A0v(f3o.A03));
            ECG.A1N(c1083656wA0c, user.A17);
            FbUserSession fbUserSession2 = f3o.A02;
            C24750yX.A0G(fbUserSession2, 1);
            InterfaceC78183kB interfaceC78183kBA0Q = ((C36571hz) C1C7.A02(null, fbUserSession2, 16670)).A0Q(user);
            C24750yX.A0C(interfaceC78183kBA0Q);
            c1083656wA0c.A03 = new C109745Cr(interfaceC78183kBA0Q, null);
            c1083656wA0c.A03(AbstractC1083856y.A00(name.A00()));
            c1083656wA0c.A01();
            AbstractC22355AkG.A1S(c1083656wA0c, c109255AuA01);
            Gv2.A00(c1083656wA0c, f3o, user, 31);
            return c1083656wA0c.A00();
        }
        if (this instanceof F3T) {
            return ((EEv) obj).A03(((F3T) this).A01);
        }
        if (this instanceof F3N) {
            return EEv.A01(((F3N) this).A01, (C30246EEu) obj);
        }
        if (this instanceof F3S) {
            F3S f3s = (F3S) this;
            if (f3s.f1733$t == 0) {
                C24750yX.A0G(obj, 0);
                if (!(obj instanceof User)) {
                    return null;
                }
                GJC gjc = new GJC();
                gjc.A03 = (User) obj;
                gjc.A02 = EnumC32537FOn.A0B;
                return new EYC(gjc);
            }
            EEv eEv = (EEv) obj;
            C24750yX.A0G(eEv, 0);
            C34110G5w c34110G5w = (C34110G5w) f3s.A00;
            C18O.A12(c34110G5w.A02);
            try {
                Future future = (Future) eEv.A02(c34110G5w.A08, eEv.A00);
                if (future != null) {
                    return future.get(2L, TimeUnit.SECONDS);
                }
                return null;
            } catch (InterruptedException | ExecutionException | TimeoutException e) {
                C18960nH.A0J("SearchManager", "Failed to fetch BroadcastFlowListItemModel", e);
                return null;
            }
        }
        if (!(this instanceof F3P)) {
            if (this instanceof F3Q) {
                InterfaceC36419HRz interfaceC36419HRz = (InterfaceC36419HRz) obj;
                C24750yX.A0G(interfaceC36419HRz, 0);
                if (interfaceC36419HRz instanceof EYC) {
                    return ((EYC) interfaceC36419HRz).A06;
                }
                return null;
            }
            InterfaceC36422HSc interfaceC36422HSc = ((F3R) this).A01;
            C32662FUg c32662FUg = new C32662FUg();
            c32662FUg.A00 = (InterfaceC36419HRz) obj;
            c32662FUg.A01 = interfaceC36422HSc;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c32662FUg;
        }
        F3P f3p = (F3P) this;
        User user2 = (User) obj;
        if (user2 != null && (interfaceC162287iUA00 = (gCt = f3p.A03).A00((fbUserSession = f3p.A00), user2)) != null) {
            if (!C24750yX.areEqual(user2.A17, f3p.A06)) {
                C1083656w c1083656wA0c2 = AbstractC22352AkD.A0c();
                c1083656wA0c2.A00 = AbstractC93744aC.A03(r1, "search");
                c1083656wA0c2.A05(f3p.A05);
                EnumC51172Oe enumC51172Oe = EnumC51172Oe.A0T;
                C24750yX.A0G(fbUserSession, 2);
                c1083656wA0c2.A03 = new C109745Cr(((C36571hz) C1C7.A02(null, fbUserSession, 16670)).A0S(user2, enumC51172Oe), null);
                c1083656wA0c2.A03(interfaceC162287iUA00);
                c1083656wA0c2.A07(gCt.A01(fbUserSession, f3p.A01, user2));
                Gv2.A00(c1083656wA0c2, user2, f3p, 15);
                return c1083656wA0c2.A00();
            }
        }
        return null;
    }

    @Override // p000X.HNZ
    public ImmutableList DFf(G65 g65, ImmutableList immutableList) {
        ImmutableList.Builder builderA0i = ECI.A0i(immutableList);
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            Object objA01 = A01(c4ggA0e.next());
            if (objA01 != null) {
                builderA0i.add(objA01);
            }
        }
        return C1C4.A01(builderA0i);
    }
}
