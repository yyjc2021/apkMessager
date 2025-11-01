package p000X;

import com.google.common.collect.ImmutableList;
import java.lang.reflect.InvocationTargetException;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.Nzz, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC49821Nzz implements C0U0 {
    public final C4JT A00;

    public AbstractC49821Nzz(C4JT c4jt) {
        this.A00 = c4jt;
    }

    @Override // p000X.C0U0
    public void Av3(C0VE c0ve, C0U3 c0u3) throws Exception {
        AvB(new C49820Nzy(this, c0ve, c0u3), Collections.singleton(c0u3));
    }

    @Override // p000X.C0U0
    public void AvB(C0VE c0ve, Set set) throws Exception {
        HashSet hashSet = new HashSet(set.size());
        Iterator it = set.iterator();
        while (it.hasNext()) {
            hashSet.add(((C0U3) it.next()).A02);
        }
        try {
            Object objA0n = AbstractC93754aD.A0n(N5W.class);
            C24750yX.A0K(objA0n, "null cannot be cast to non-null type com.facebook.secure.urisigner.graphql.FetchMobileFBSignedURLPublicKeysQuery.BuilderForKeyRequests");
            C0SO c0so = (C0SO) objA0n;
            ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) hashSet);
            NnU nnU = (NnU) c0so;
            C24750yX.A0G(immutableListCopyOf, 0);
            nnU.A01.A07("key_requests", immutableListCopyOf);
            InterfaceC89604Fx interfaceC89604FxACR = nnU.ACR();
            O54 o54 = new O54(3, set, hashSet, c0ve, this);
            this.A00.ASb(new C49374Nmy((C4LW) o54, 9), new C44962LEl((C4LW) o54, 4), interfaceC89604FxACR);
        } catch (Exception e) {
            if (!(e instanceof ClassNotFoundException) && !(e instanceof IllegalAccessException) && !(e instanceof InstantiationException) && !(e instanceof InvocationTargetException) && !(e instanceof NoSuchMethodException)) {
                throw e;
            }
            throw AnonymousClass001.A0U(e);
        }
    }

    @Override // p000X.C0U0
    public void Bdo(C0VE c0ve) throws Exception {
        try {
            Object objA0n = AbstractC93754aD.A0n(N5V.class);
            C24750yX.A0K(objA0n, "null cannot be cast to non-null type com.facebook.secure.urisigner.graphql.FetchMobileFBSignedURLPublicKeysListQuery.Builder");
            InterfaceC89604Fx interfaceC89604FxACR = ((C0TA) objA0n).ACR();
            this.A00.ASb(new C49374Nmy(c0ve, 10), new C44962LEl(c0ve, 5), interfaceC89604FxACR);
        } catch (Exception e) {
            if (!(e instanceof ClassNotFoundException) && !(e instanceof IllegalAccessException) && !(e instanceof InstantiationException) && !(e instanceof InvocationTargetException) && !(e instanceof NoSuchMethodException)) {
                throw e;
            }
            throw AnonymousClass001.A0U(e);
        }
    }
}
