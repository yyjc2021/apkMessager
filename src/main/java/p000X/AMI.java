package p000X;

import android.os.Parcelable;
import com.facebook.messaging.memories.messagecontext.MemoryMessageContext;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.reactions.model.Reaction;
import com.facebook.xapp.messaging.reactions.reactors.model.Reactor;
import com.google.common.collect.CompactHashMap;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableListMultimap;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes5.dex */
public final class AMI implements InterfaceC22249AiT {
    public long A00;
    public C205789pW A01;
    public List A02;

    @Override // p000X.InterfaceC22249AiT
    public C130566Ck AZ0() {
        return C130566Ck.A03;
    }

    @Override // p000X.InterfaceC22249AiT
    public Capabilities Ae2() {
        return Capabilities.A02;
    }

    @Override // p000X.InterfaceC22249AiT
    public Throwable AmZ() {
        return null;
    }

    @Override // p000X.InterfaceC22249AiT
    public long At2() {
        return 0L;
    }

    @Override // p000X.InterfaceC22249AiT
    public long Avj() {
        return 0L;
    }

    @Override // p000X.InterfaceC22249AiT
    public InterfaceC22186AhF Awd() {
        return new C21405ALl();
    }

    @Override // p000X.InterfaceC22249AiT
    public int Awf() {
        return 2;
    }

    @Override // p000X.InterfaceC22249AiT
    public HeterogeneousMap B06() {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        return C35811gf.A02();
    }

    /* JADX WARN: Code restructure failed: missing block: B:82:0x0105, code lost:
    
        throw p000X.C0RU.createAndThrow();
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC22249AiT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List B9h() {
        C205789pW c205789pW = this.A01;
        long j = this.A00;
        List list = this.A02;
        C24750yX.A0G(list, 1);
        ArrayList arrayListA1S = AnonymousClass177.A1S(list);
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                List listA0k = AbstractC12100Xa.A0k(arrayListA1S);
                C24750yX.A0G(listA0k, 0);
                ArrayList arrayListA1S2 = AnonymousClass177.A1S(listA0k);
                int i = 0;
                for (Object obj : listA0k) {
                    int i2 = i + 1;
                    if (i < 0) {
                        AbstractC16250gj.A1L();
                    } else {
                        C6ER c6erA00 = C6EK.A00(((C21383AKj) C273418w.A0D(c205789pW.A00)).A00, listA0k, i);
                        Capabilities capabilities = Capabilities.A02;
                        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
                        arrayListA1S2.add(AbstractC165637oT.A0q(capabilities, c6erA00, (InterfaceC164647mX) obj));
                        i = i2;
                    }
                }
                return arrayListA1S2;
            }
            MemoryMessageContext memoryMessageContext = (MemoryMessageContext) it.next();
            C113905Vz c113905Vz = new C113905Vz();
            c113905Vz.A02 = memoryMessageContext.A02;
            c113905Vz.A03(memoryMessageContext.A01);
            long j2 = memoryMessageContext.A00;
            c113905Vz.A0G = AnonymousClass001.A1O((j2 > j ? 1 : (j2 == j ? 0 : -1)));
            List list2 = memoryMessageContext.A04;
            if (list2 != null) {
                CompactHashMap compactHashMap = null;
                Iterator it2 = AbstractC12100Xa.A0m(AbstractC12100Xa.A0w(list2)).iterator();
                while (it2.hasNext()) {
                    Reaction reaction = new Reaction(AnonymousClass001.A0h(it2), C0RG.A00);
                    Reactor reactor = new Reactor("", "", "", false);
                    if (compactHashMap == null) {
                        compactHashMap = new CompactHashMap();
                    }
                    C1C4 c1c4BuilderWithExpectedSize = (C1C4) compactHashMap.get(reaction);
                    if (c1c4BuilderWithExpectedSize == null) {
                        c1c4BuilderWithExpectedSize = ImmutableList.builderWithExpectedSize(4);
                        compactHashMap.put(reaction, c1c4BuilderWithExpectedSize);
                    }
                    c1c4BuilderWithExpectedSize.add(reactor);
                }
                c113905Vz.A01(C69P.A00, new C6EP(compactHashMap == null ? ImmutableListMultimap.A00() : ImmutableListMultimap.A05(compactHashMap.entrySet(), null), null, false));
            }
            HashSet hashSetA0x = AnonymousClass001.A0x();
            String str = "";
            String strValueOf = String.valueOf(j2);
            if (strValueOf == null) {
                C2N6.A07(strValueOf, "authorId");
                break;
            }
            String str2 = memoryMessageContext.A03;
            if (str2 != null) {
                str = str2;
            }
            c113905Vz.A02(new C5W0(null, null, null, null, null, null, null, strValueOf, "", null, str, null, hashSetA0x, 0L, 0L, 0L));
            arrayListA1S.add(new C5W2(c113905Vz));
        }
    }

    @Override // p000X.InterfaceC22249AiT
    public C5OA B9r() {
        return null;
    }

    @Override // p000X.InterfaceC22249AiT
    public ThreadKey BIw() {
        return null;
    }

    @Override // p000X.InterfaceC22249AiT
    public C130586Cm BJ4() {
        return AbstractC130576Cl.A00;
    }
}
