package p000X;

import android.os.RemoteException;
import com.facebook.graphservice.tree.TreeJNI;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Dxs, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29759Dxs extends C0RQ implements Function1 {
    public static final C29759Dxs A00 = new C29759Dxs();

    public C29759Dxs() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws RemoteException {
        HT4 ht4;
        TreeJNI treeJNIA0L;
        Boolean boolA0n;
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
        if (abstractC1519679d == null || (ht4 = (HT4) abstractC1519679d.A03) == null || (treeJNIA0L = ht4.A0L(133662726, B87.class, 698092670)) == null || (boolA0n = AbstractC22355AkG.A0n(treeJNIA0L, -1867169789)) == null || boolA0n.equals(C18N.A0g())) {
            throw new RemoteException("unexpected server error");
        }
        return null;
    }
}
