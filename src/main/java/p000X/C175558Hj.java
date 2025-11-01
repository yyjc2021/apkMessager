package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.montage.model.art.BaseItem;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: X.8Hj */
/* loaded from: classes5.dex */
public final class C175558Hj implements C4H3 {
    public EffectItem A00;
    public ImmutableList A01;
    public String A02;
    public final InterfaceC22094Afc A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final Set A0C;
    public final FbUserSession A0D;
    public final AbstractC200779fq A0E;
    public final AbstractC1919993c A0F;
    public final AbstractC191298zS A0G;
    public InterfaceC21872Abr _interactiveEffectRequestCallback;
    public String _interactiveEffectRequesterId;
    public EffectItem _requestedInteractiveEffectItem;

    public C175558Hj(final FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A09 = AbstractC29061Hl.A02(fbUserSession, 66018);
        this.A07 = AbstractC29061Hl.A02(fbUserSession, 67688);
        this.A0A = AbstractC29061Hl.A02(fbUserSession, 67694);
        this.A08 = AbstractC29061Hl.A02(fbUserSession, 67185);
        this.A0B = AbstractC29061Hl.A02(fbUserSession, 65713);
        this.A05 = AbstractC29061Hl.A02(fbUserSession, 67687);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A06 = C273318u.A01(contextA00, 66832);
        this.A04 = AbstractC29061Hl.A02(fbUserSession, 66495);
        this.A0C = new CopyOnWriteArraySet();
        this.A0F = new C191398zc(this, 0);
        this.A03 = new AAV() { // from class: X.8Hl
            @Override // p000X.InterfaceC22094Afc
            public void CC5() {
                C175558Hj c175558Hj = this;
                ((C201069gJ) C273418w.A0D(c175558Hj.A06)).A00(fbUserSession, c175558Hj.A01(), null);
            }
        };
        this.A0G = new C191408zd(this, 0);
        this.A0E = new C175588Hm(this);
        this.A0D = fbUserSession;
    }

    public ImmutableList A00() {
        ImmutableList.Builder builder = ImmutableList.builder();
        C175478Hb c175478Hb = (C175478Hb) this.A07.A00.get();
        ImmutableList immutableListM410of = c175478Hb.A01;
        if (immutableListM410of == null) {
            C175478Hb.A00(c175478Hb, immutableListM410of);
            immutableListM410of = ImmutableList.m410of();
        }
        C4GG it = ((C175608Hp) this.A0A.A00.get()).A09.iterator();
        C24750yX.A0C(it);
        while (it.hasNext()) {
            BaseItem baseItem = (BaseItem) it.next();
            if (immutableListM410of.contains(baseItem.A09)) {
                builder.add((Object) baseItem);
            }
        }
        ImmutableList immutableListBuild = builder.build();
        C24750yX.A0C(immutableListBuild);
        return immutableListBuild;
    }

    public ImmutableSet A01() {
        C1F6 c1f6 = new C1F6();
        C4GG it = ((C175608Hp) this.A0A.A00.get()).A09.iterator();
        C24750yX.A0C(it);
        while (it.hasNext()) {
            String str = ((BaseItem) it.next()).A09;
            if (str != null) {
                c1f6.A08(str);
            }
        }
        ImmutableSet immutableSetBuild = c1f6.build();
        C24750yX.A0C(immutableSetBuild);
        return immutableSetBuild;
    }

    public void A02(C9a6 c9a6) {
        C24750yX.A0G(c9a6, 0);
        Set set = this.A0C;
        set.add(c9a6);
        if (set.size() == 1) {
            ((C8HU) this.A09.A00.get()).A09(this.A0F);
            ((C49W) this.A0B.A00.get()).A7U(this.A0G);
            C1917391q c1917391q = (C1917391q) this.A04.A00.get();
            AbstractC200779fq abstractC200779fq = this.A0E;
            C24750yX.A0G(abstractC200779fq, 0);
            c1917391q.A01.add(abstractC200779fq);
        }
    }

    public void A03(C9a6 c9a6) {
        C24750yX.A0G(c9a6, 0);
        Set set = this.A0C;
        set.remove(c9a6);
        if (set.isEmpty()) {
            AbstractC165627oS.A0O(this.A09).A0A(this.A0F);
            AbstractC165617oR.A0V(this.A0B).CpX(this.A0G);
            C1917391q c1917391q = (C1917391q) C273418w.A0D(this.A04);
            AbstractC200779fq abstractC200779fq = this.A0E;
            C24750yX.A0G(abstractC200779fq, 0);
            c1917391q.A01.remove(abstractC200779fq);
        }
    }

    public boolean A04() {
        EffectItem effectItem;
        C8HU c8hu = (C8HU) this.A09.A00.get();
        return (c8hu == null || (effectItem = c8hu.A00) == null || !effectItem.A05()) ? false : true;
    }

    @Override // p000X.C4H3
    public void AG0() {
        if (C18N.A1X(C1CO.A08(), 36323887042876233L)) {
            AbstractC165627oS.A0O(this.A09).A0A(this.A0F);
            AbstractC165617oR.A0V(this.A0B).CpX(this.A0G);
            C1917391q c1917391q = (C1917391q) C273418w.A0D(this.A04);
            AbstractC200779fq abstractC200779fq = this.A0E;
            C24750yX.A0G(abstractC200779fq, 0);
            c1917391q.A01.remove(abstractC200779fq);
        }
    }
}
