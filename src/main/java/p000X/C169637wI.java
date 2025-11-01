package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.reactions.reactors.fragment.MessageReactorsFragment;
import com.facebook.messaging.msys.thread.reactions.reactors.fragment.MessageReactorsParams;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.reactions.model.Reaction;
import com.facebook.xapp.messaging.reactions.multi.model.MessageReactionCount;
import com.facebook.xapp.messaging.reactions.multi.model.MessageReactionsCount;
import com.google.common.collect.EmptyImmutableListMultimap;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableListMultimap;
import com.google.common.collect.ImmutableMultimap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* renamed from: X.7wI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C169637wI implements InterfaceC22221Ahy {
    public final C0K4 A00;
    public final C0K4 A01;
    public final ThreadKey A02;
    public final InterfaceC875945w A03;
    public final HeterogeneousMap A04;
    public final InterfaceC90084Ig A05;
    public final /* synthetic */ C169647wJ A06;

    public C169637wI(ThreadKey threadKey, InterfaceC875945w interfaceC875945w, HeterogeneousMap heterogeneousMap, InterfaceC90084Ig interfaceC90084Ig, C0K4 c0k4, C0K4 c0k42) {
        C24750yX.A0G(interfaceC90084Ig, 1);
        C24750yX.A0G(threadKey, 2);
        C24750yX.A0G(c0k4, 3);
        C24750yX.A0G(c0k42, 4);
        C24750yX.A0G(heterogeneousMap, 5);
        C24750yX.A0G(interfaceC875945w, 6);
        this.A06 = new C169647wJ(threadKey, interfaceC875945w, heterogeneousMap, interfaceC90084Ig);
        this.A05 = interfaceC90084Ig;
        this.A02 = threadKey;
        this.A00 = c0k4;
        this.A01 = c0k42;
        this.A04 = heterogeneousMap;
        this.A03 = interfaceC875945w;
    }

    @Override // p000X.InterfaceC22221Ahy
    public void BoL(InterfaceC21908AcS interfaceC21908AcS, List list) {
        C24750yX.A0G(interfaceC21908AcS, 1);
        LinkedHashSet linkedHashSetA1B = AbstractC165607oQ.A1B();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MessageReactionCount messageReactionCount = (MessageReactionCount) it.next();
            if (messageReactionCount.A05) {
                String str = messageReactionCount.A02;
                C24750yX.A0C(str);
                linkedHashSetA1B.add(str);
            }
        }
        ((C169547w8) this.A00.getValue()).A01(new ALH(this, interfaceC21908AcS, linkedHashSetA1B), new ALI(), linkedHashSetA1B);
    }

    @Override // p000X.InterfaceC22221Ahy
    public void CNy(C41681s6 c41681s6, InterfaceC21908AcS interfaceC21908AcS, String str, boolean z) {
        ImmutableList immutableList;
        C24750yX.A0G(interfaceC21908AcS, 1);
        C131016Ek c131016Ek = (C131016Ek) interfaceC21908AcS;
        InterfaceC164647mX interfaceC164647mX = c131016Ek.A00;
        MessageReactionsCount messageReactionsCount = (MessageReactionsCount) interfaceC164647mX.B09(C6EO.A00);
        boolean z2 = false;
        if (messageReactionsCount != null && (immutableList = messageReactionsCount.A01) != null) {
            Iterator<E> it = immutableList.iterator();
            while (it.hasNext()) {
                MessageReactionCount messageReactionCount = (MessageReactionCount) it.next();
                if (C24750yX.areEqual(messageReactionCount.A02, str) && messageReactionCount.A05) {
                    z2 = true;
                }
            }
            if (z2) {
                AbstractC187088rA abstractC187088rA = (AbstractC187088rA) interfaceC164647mX;
                ((InterfaceC22130AgG) this.A01.getValue()).CpV(c131016Ek.A01.A00, Long.valueOf(abstractC187088rA.A02), abstractC187088rA.A08, str);
                return;
            }
        }
        AbstractC187088rA abstractC187088rA2 = (AbstractC187088rA) interfaceC164647mX;
        ((InterfaceC22130AgG) this.A01.getValue()).A7R(c131016Ek.A01.A00, new Reaction(str, C0RG.A00), null, Long.valueOf(abstractC187088rA2.A02), abstractC187088rA2.A08);
    }

    @Override // p000X.InterfaceC22221Ahy
    public void CNz(InterfaceC21908AcS interfaceC21908AcS, String str, List list, int i) {
        C24750yX.A0G(interfaceC21908AcS, 2);
        C0X0 c0x0BjJ = this.A05.BjJ();
        if (c0x0BjJ == null || c0x0BjJ.A1S() || c0x0BjJ.A0a("REACTIONS_REACTOR_FRAGMENT") != null) {
            return;
        }
        EmptyImmutableListMultimap emptyImmutableListMultimapA00 = ImmutableListMultimap.A00();
        ThreadKey threadKey = this.A02;
        C131016Ek c131016Ek = (C131016Ek) interfaceC21908AcS;
        AbstractC187088rA abstractC187088rA = (AbstractC187088rA) c131016Ek.A00;
        String str2 = abstractC187088rA.A08;
        MessageReactorsParams messageReactorsParams = new MessageReactorsParams(threadKey, c131016Ek.A01.A00, this.A04, emptyImmutableListMultimapA00, Long.valueOf(abstractC187088rA.A02), str2, str, list, 0, false);
        MessageReactorsFragment messageReactorsFragment = new MessageReactorsFragment();
        messageReactorsFragment.setArguments(AbstractC071909t.A00(AbstractC93754aD.A1b("PARAM_ARGS", messageReactorsParams)));
        messageReactorsFragment.A05 = this.A03;
        messageReactorsFragment.A0x(c0x0BjJ, "REACTIONS_REACTOR_FRAGMENT");
    }

    @Override // p000X.InterfaceC22221Ahy
    public void CO3(C41681s6 c41681s6, ImmutableMultimap immutableMultimap, String str) {
        C18P.A1I(str, immutableMultimap);
        this.A06.CO3(c41681s6, immutableMultimap, str);
    }

    @Override // p000X.InterfaceC22221Ahy
    public void CO5(String str, List list, int i) {
        AbstractC93754aD.A1K(list, str);
    }
}
