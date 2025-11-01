package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.reactions.reactors.fragment.MessageReactorsFragment;
import com.facebook.messaging.msys.thread.reactions.reactors.fragment.MessageReactorsParams;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.reactions.model.Reaction;
import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.ImmutableListMultimap;
import com.google.common.collect.ImmutableMultimap;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.7wJ */
/* loaded from: classes5.dex */
public final class C169647wJ implements InterfaceC22221Ahy {
    public final ThreadKey A00;
    public final InterfaceC875945w A01;
    public final HeterogeneousMap A02;
    public final InterfaceC90084Ig A03;

    public C169647wJ(ThreadKey threadKey, InterfaceC875945w interfaceC875945w, HeterogeneousMap heterogeneousMap, InterfaceC90084Ig interfaceC90084Ig) {
        this.A03 = interfaceC90084Ig;
        this.A00 = threadKey;
        this.A02 = heterogeneousMap;
        this.A01 = interfaceC875945w;
    }

    @Override // p000X.InterfaceC22221Ahy
    public /* synthetic */ void BoL(InterfaceC21908AcS interfaceC21908AcS, List list) {
    }

    @Override // p000X.InterfaceC22221Ahy
    public /* synthetic */ void CNy(C41681s6 c41681s6, InterfaceC21908AcS interfaceC21908AcS, String str, boolean z) {
    }

    @Override // p000X.InterfaceC22221Ahy
    public /* synthetic */ void CNz(InterfaceC21908AcS interfaceC21908AcS, String str, List list, int i) {
    }

    @Override // p000X.InterfaceC22221Ahy
    public void CO3(C41681s6 c41681s6, ImmutableMultimap immutableMultimap, String str) {
        C18P.A1I(str, immutableMultimap);
        C0X0 c0x0BjJ = this.A03.BjJ();
        if (c0x0BjJ == null || c0x0BjJ.A1S() || c0x0BjJ.A0a("REACTIONS_REACTOR_FRAGMENT") != null) {
            return;
        }
        ArrayListMultimap arrayListMultimap = new ArrayListMultimap();
        Map mapAA8 = immutableMultimap.AA8();
        C24750yX.A0C(mapAA8);
        Iterator itA12 = AnonymousClass001.A12(mapAA8);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            Reaction reaction = (Reaction) entryA13.getKey();
            Iterator it = ((Collection) entryA13.getValue()).iterator();
            while (it.hasNext()) {
                arrayListMultimap.Cjv(reaction.A01, it.next());
            }
        }
        ImmutableListMultimap immutableListMultimapA02 = ImmutableListMultimap.A02(arrayListMultimap);
        C24750yX.A0C(immutableListMultimapA02);
        MessageReactorsParams messageReactorsParams = new MessageReactorsParams(this.A00, Capabilities.A02, this.A02, immutableListMultimapA02, null, str, "", C17700kr.A00, 0, false);
        MessageReactorsFragment messageReactorsFragment = new MessageReactorsFragment();
        messageReactorsFragment.setArguments(AbstractC071909t.A00(AbstractC93754aD.A1b("PARAM_ARGS", messageReactorsParams)));
        messageReactorsFragment.A05 = this.A01;
        messageReactorsFragment.A0x(c0x0BjJ, "REACTIONS_REACTOR_FRAGMENT");
    }

    @Override // p000X.InterfaceC22221Ahy
    public /* synthetic */ void CO5(String str, List list, int i) {
    }
}
