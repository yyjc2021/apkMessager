package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.KJd, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42730KJd implements InterfaceC44368KvW {
    public final /* synthetic */ int A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C42620KEp A02;
    public final /* synthetic */ InterfaceC44369KvX A03;
    public final /* synthetic */ C118825ig A04;

    public C42730KJd(FbUserSession fbUserSession, C42620KEp c42620KEp, InterfaceC44369KvX interfaceC44369KvX, C118825ig c118825ig, int i) {
        this.A00 = i;
        this.A03 = interfaceC44369KvX;
        this.A01 = fbUserSession;
        this.A02 = c42620KEp;
        this.A04 = c118825ig;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0047  */
    @Override // p000X.InterfaceC44368KvW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean DL1(int i, Object obj) {
        List listEmptyList;
        if (obj instanceof List) {
            listEmptyList = (List) obj;
            if (listEmptyList.isEmpty() || !(C18N.A0p(listEmptyList) instanceof L02)) {
                listEmptyList = Collections.emptyList();
            }
        }
        if (listEmptyList.isEmpty() || AbstractC41992JtN.A00(this.A00, i)) {
            return false;
        }
        ArrayList arrayListA0r = C18O.A0r(listEmptyList);
        this.A03.put(i, arrayListA0r);
        Iterator it = listEmptyList.iterator();
        while (it.hasNext()) {
            arrayListA0r.add(AbstractC41936Js2.A00(this.A01, this.A02, AbstractC36435HSq.A14(it), this.A04));
        }
        return false;
    }
}
