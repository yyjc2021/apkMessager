package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbavatar.sticker.repository.messaging.C0103x869a1e66;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import redex.C$StoreFenceHelper;

/* renamed from: X.Jm2 */
/* loaded from: classes8.dex */
public final class C41700Jm2 {
    public static final FWL A09;
    public FbUserSession A00;
    public FWL A01;
    public C40596JKn A02;
    public C40597JKo A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public AtomicBoolean A07;
    public C0K4 A08;

    static {
        FWL fwl = new FWL();
        fwl.A02 = true;
        fwl.A01 = null;
        fwl.A00 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A09 = fwl;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0025, code lost:
    
        r2 = 0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(FbUserSession fbUserSession, C41700Jm2 c41700Jm2, ThreadKey threadKey, Integer num, List list, boolean z) {
        InterfaceC44422KwQ k5z;
        Object objPutIfAbsent;
        C41790Jnc c41790Jnc = (C41790Jnc) AbstractC29061Hl.A06(fbUserSession, 115567);
        EnumC39852Ivx enumC39852Ivx = EnumC39852Ivx.A02;
        Integer num2 = c41790Jnc.A04;
        if (num2 != null) {
            int iIntValue = num2.intValue();
            ConcurrentHashMap concurrentHashMap = c41790Jnc.A03;
            Class<?> cls = enumC39852Ivx.getClass();
            C08O c08oA1G = AbstractC93734aB.A1G(cls);
            Object obj = concurrentHashMap.get(c08oA1G);
            if (obj == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(c08oA1G, obj)) != null) {
                obj = objPutIfAbsent;
            }
            Number number = (Number) obj;
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append(enumC39852Ivx.value);
            sbA0k.append('_');
            String strA0b = AnonymousClass001.A0b(number, sbA0k);
            AnonymousClass001.A1E(AbstractC93734aB.A1G(cls), concurrentHashMap, number.intValue() + 1);
            C273418w.A0C(c41790Jnc.A01).markerPoint(744830963, iIntValue, AbstractC10760Rg.A0Z(strA0b, "_start"));
            k5z = new K5Z(c41790Jnc, strA0b, iIntValue);
        } else {
            k5z = C41790Jnc.A05;
        }
        InterfaceC44422KwQ interfaceC44422KwQ = k5z;
        C40596JKn c40596JKn = c41700Jm2.A02;
        if (c40596JKn != null) {
            Set setKeySet = c40596JKn.A00.A07.keySet();
            C24750yX.A0C(setKeySet);
            Iterator it = setKeySet.iterator();
            while (it.hasNext()) {
                ((InterfaceC44507Kxp) it.next()).BeW();
            }
        }
        AbstractC42681u7.A02(null, null, new C0103x869a1e66(fbUserSession, c41700Jm2, interfaceC44422KwQ, c41790Jnc, threadKey, num, list, null, z), AbstractC93754aD.A10(), 3);
    }

    public final void A01(ThreadKey threadKey, Integer num, boolean z) {
        FbUserSession fbUserSession = this.A00;
        C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession, 115556);
        AtomicBoolean atomicBoolean = this.A07;
        if (!atomicBoolean.get()) {
            BTQ btq = (BTQ) ((J7T) C273418w.A0D(c273418wA02)).A03.get();
            if (!C24750yX.areEqual(btq != null ? btq.A02 : null, threadKey) && C18P.A1Z(this.A08)) {
                ((J7T) AbstractC29061Hl.A06(this.A00, 115556)).A00(null);
                this.A07.set(false);
                this.A01 = A09;
            }
        }
        if (!this.A01.A02 || atomicBoolean.getAndSet(true)) {
            return;
        }
        if (C18P.A1Z(this.A08)) {
            ((C200959g8) C273418w.A0D(this.A06)).A00(threadKey, new C29728DxL(0, this, threadKey, num, z));
        } else {
            A00(fbUserSession, this, threadKey, num, C17700kr.A00, z);
        }
    }
}
