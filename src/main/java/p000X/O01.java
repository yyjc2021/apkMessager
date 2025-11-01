package p000X;

import com.facebook.stash.core.Stash;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes9.dex */
public abstract class O01 implements C0UJ {
    public final Stash A00;

    public O01(Stash stash) {
        this.A00 = stash;
    }

    @Override // p000X.C0UJ
    public C11310Tu B88(C0U3 c0u3) throws IOException {
        Stash stash = this.A00;
        String str = c0u3.A02;
        C24750yX.A0C(str);
        byte[] resourceToMemory = stash.readResourceToMemory(str);
        if (resourceToMemory != null) {
            return new C11310Tu(c0u3, AbstractC44813L6s.A0j(resourceToMemory, "UTF8"));
        }
        throw AnonymousClass001.A0H("Missing key");
    }

    @Override // p000X.C0UJ
    public Set Bdn() {
        Set setA0w = AbstractC12100Xa.A0w(this.A00.getAllKeys());
        setA0w.remove("LAST_UPDATED");
        HashSet hashSet = new HashSet(setA0w.size());
        Iterator it = setA0w.iterator();
        while (it.hasNext()) {
            hashSet.add(C0U3.A00(AnonymousClass001.A0h(it)));
        }
        return hashSet;
    }

    @Override // p000X.C0UJ
    public boolean CpT(C0U3 c0u3) {
        C24750yX.A0G(c0u3, 0);
        Stash stash = this.A00;
        String str = c0u3.A02;
        C24750yX.A0C(str);
        return stash.remove(str);
    }

    @Override // p000X.C0UJ
    public boolean D0T(C11310Tu c11310Tu) {
        C24750yX.A0G(c11310Tu, 0);
        Stash stash = this.A00;
        String str = c11310Tu.A00.A02;
        C24750yX.A0C(str);
        stash.write(str, AbstractC44813L6s.A1Z("UTF8", c11310Tu.A01));
        return true;
    }

    @Override // p000X.C0UJ
    public void D0Y(long j) {
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(8).order(ByteOrder.nativeOrder());
        byteBufferOrder.putLong(j);
        Stash stash = this.A00;
        byte[] bArrArray = byteBufferOrder.array();
        C24750yX.A0C(bArrArray);
        stash.write("LAST_UPDATED", bArrArray);
    }
}
