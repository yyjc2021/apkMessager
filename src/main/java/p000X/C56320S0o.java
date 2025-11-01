package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;

/* renamed from: X.S0o */
/* loaded from: classes11.dex */
public final class C56320S0o {
    public final FbUserSession A00;
    public final C1CI A01;
    public final List A02 = AnonymousClass001.A0t();
    public final ConcurrentMap A04 = AbstractC50863Ofy.A15();
    public final Map A03 = AbstractC50863Ofy.A15();

    public C56320S0o(FbUserSession fbUserSession, C1CI c1ci) {
        this.A00 = fbUserSession;
        this.A01 = c1ci;
    }

    private void A00(ThreadKey threadKey) {
        C126565xc c126565xc = (C126565xc) AbstractC272018e.A05(100098);
        C24750yX.A0G(this.A00, 0);
        SUL sul = C126565xc.A00(threadKey, c126565xc) ? SUL.MSYS_CHAT_THREAD : SUL.CHAT_THREAD;
        Map map = this.A03;
        C18N.A1N(sul, map, (map.containsKey(sul) ? AbstractC50866Og1.A0A(sul, map) : 0) + 1);
    }

    private void A01(ThreadKey threadKey) {
        int iA0A;
        C126565xc c126565xc = (C126565xc) AbstractC272018e.A05(100098);
        C24750yX.A0G(this.A00, 0);
        SUL sul = C126565xc.A00(threadKey, c126565xc) ? SUL.MSYS_CHAT_THREAD : SUL.CHAT_THREAD;
        Map map = this.A03;
        if (!map.containsKey(sul) || (iA0A = AbstractC50866Og1.A0A(sul, map)) == 0) {
            return;
        }
        C18N.A1N(sul, map, iA0A - 1);
    }

    public int A02(ThreadKey threadKey) {
        this.A01.A01();
        return this.A02.indexOf(threadKey.toString());
    }

    public EGS A03(int i) {
        Object obj = this.A02.get(i);
        if (obj != null) {
            return (EGS) this.A04.get(obj);
        }
        return null;
    }

    public EGS A04(ThreadKey threadKey) {
        boolean zEqual;
        this.A01.A01();
        EGS egs = (EGS) this.A04.get(threadKey.toString());
        if (egs == null || (zEqual = Objects.equal(egs.A03, threadKey))) {
            return egs;
        }
        Preconditions.checkState(zEqual);
        throw C0RU.createAndThrow();
    }

    public ImmutableList A05() {
        ImmutableList.Builder builder = ImmutableList.builder();
        Iterator it = this.A02.iterator();
        while (it.hasNext()) {
            Object obj = this.A04.get(it.next());
            if (obj != null) {
                builder.add(obj);
            }
        }
        return builder.build();
    }

    public void A06(EGS egs, ThreadKey threadKey) {
        this.A01.A01();
        Preconditions.checkArgument(C18O.A1W(egs.A02, threadKey));
        ConcurrentMap concurrentMap = this.A04;
        concurrentMap.put(threadKey.toString(), egs);
        A00(threadKey);
        List list = this.A02;
        if (list.indexOf(threadKey.toString()) != 0 && !A09(threadKey, 0)) {
            list.add(0, threadKey.toString());
        }
        Preconditions.checkState(list.size() == concurrentMap.size());
    }

    public void A07(ThreadKey threadKey) {
        this.A01.A01();
        List list = this.A02;
        list.remove(threadKey.toString());
        ConcurrentMap concurrentMap = this.A04;
        concurrentMap.remove(threadKey.toString());
        A01(threadKey);
        Preconditions.checkState(AnonymousClass001.A1P(list.size(), concurrentMap.size()));
    }

    public void A08(ThreadKey threadKey, ThreadKey threadKey2) {
        this.A01.A01();
        int i = 0;
        while (true) {
            List list = this.A02;
            if (i >= list.size()) {
                break;
            }
            if (((String) list.get(i)).equals(threadKey.toString())) {
                ConcurrentMap concurrentMap = this.A04;
                Object obj = concurrentMap.get(threadKey.toString());
                Preconditions.checkNotNull(obj);
                EGS egs = (EGS) obj;
                egs.A02 = threadKey2;
                list.set(i, threadKey2.toString());
                concurrentMap.remove(threadKey.toString());
                concurrentMap.put(threadKey2.toString(), obj);
                Preconditions.checkNotNull(obj);
                egs.A0X(threadKey2);
                break;
            }
            i++;
        }
        A00(threadKey2);
        A01(threadKey);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x000d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A09(ThreadKey threadKey, int i) {
        boolean z;
        if (i >= 0) {
            z = i < this.A04.size();
        }
        Preconditions.checkState(z);
        this.A01.A01();
        List list = this.A02;
        int iIndexOf = list.indexOf(threadKey.toString());
        if (iIndexOf < 0 || iIndexOf == i) {
            return false;
        }
        list.remove(iIndexOf);
        list.add(i, threadKey.toString());
        return true;
    }
}
