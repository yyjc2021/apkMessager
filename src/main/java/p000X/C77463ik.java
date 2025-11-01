package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.3ik, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C77463ik implements C4Hp {
    @Override // p000X.C4Hp
    public C54832cQ AOC(String str) throws Throwable {
        C1WT c1wt = (C1WT) C272118f.A01(68028);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 65552);
        FbUserSession fbUserSession = C19p.A07;
        List listA01 = c1wt.A00(C1BN.A06(interfaceC90234Iy)).A01(str);
        ArrayList arrayList = new ArrayList(listA01.size());
        Iterator it = listA01.iterator();
        while (it.hasNext()) {
            arrayList.add(((InetAddress) it.next()).getHostAddress());
        }
        return new C54832cQ(arrayList, 1);
    }
}
