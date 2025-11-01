package p000X;

import android.util.Patterns;
import com.facebookpay.offsite.models.message.PaymentDetailChangeTypes$Companion;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import redex.C$StoreFenceHelper;

/* renamed from: X.NeV */
/* loaded from: classes9.dex */
public final class C48984NeV implements InterfaceC874445d {
    public final C273418w A00 = C273518x.A00(69229);
    public final InterfaceC880548h A01 = new C48983NeU(this);

    private final void A00(C0n4 c0n4, ArrayList arrayList) {
        if (c0n4 != null) {
            int i = 0;
            if (c0n4 instanceof C06T) {
                C06T c06t = (C06T) c0n4;
                int i2 = c06t.A00;
                while (i < i2) {
                    A02(c06t.A0E(i), arrayList);
                    i++;
                }
                return;
            }
            if (c0n4 instanceof C066006y) {
                ArrayList arrayList2 = ((C066006y) c0n4).A00;
                int size = arrayList2.size();
                while (i < size) {
                    A02(arrayList2.get(i), arrayList);
                    i++;
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:114:0x00f2, code lost:
    
        if (r7.length() <= 25) goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x00f4, code lost:
    
        r4 = p000X.AbstractC48589NBf.A00;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x00f6, code lost:
    
        r3 = r4.A02;
        r3.readLock().lock();
        r2 = p000X.AnonymousClass001.A10(r4.A01);
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0105, code lost:
    
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x010a, code lost:
    
        if (r2.hasNext() == false) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x010c, code lost:
    
        r1 = p000X.AnonymousClass001.A13(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x011a, code lost:
    
        if (p000X.AbstractC18130li.A0V(r7, (java.lang.CharSequence) r1.getKey(), false) == false) goto L148;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x011c, code lost:
    
        r1 = (p000X.MG0) r1.getValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x0122, code lost:
    
        r3.readLock().unlock();
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x0129, code lost:
    
        if (r1 == null) goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x012b, code lost:
    
        r0 = "MESSAGE";
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x012f, code lost:
    
        r0 = p000X.C18N.A17("NONE", p000X.MG0.A03);
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0139, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x013a, code lost:
    
        r4.A02.readLock().unlock();
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x0143, code lost:
    
        throw r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(C06T c06t, C48984NeV c48984NeV, String str, StackTraceElement[] stackTraceElementArr) {
        Object obj;
        String str2;
        C0M4 c0m4 = c48984NeV.A00.A00;
        if (!((C1LO) c0m4.get()).A07 || ((C1LO) c0m4.get()).A02.contains(str)) {
            return;
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        c48984NeV.A00(c06t, arrayListA0t);
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        Iterator it = arrayListA0t.iterator();
        while (it.hasNext()) {
            String strA0w = AbstractC22356AkH.A0w(it.next());
            C46804MQu c46804MQu = new C46804MQu();
            c46804MQu.A00 = strA0w;
            c46804MQu.A01 = stackTraceElementArr;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0t2.add(c46804MQu);
        }
        if (arrayListA0t2.isEmpty()) {
            return;
        }
        C271818c c271818cA00 = C271818c.A00(69230);
        Iterator itA0z = C18N.A0z(arrayListA0t2);
        while (itA0z.hasNext()) {
            C46804MQu c46804MQu2 = (C46804MQu) C18N.A0o(itA0z);
            String str3 = c46804MQu2.A00;
            C24750yX.A0G(str3, 0);
            Iterator it2 = C18O.A0w(str3, " ", 0).iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                String strA0h = AnonymousClass001.A0h(it2);
                C24750yX.A0G(strA0h, 0);
                MXL mxl = AbstractC48589NBf.A01;
                ReentrantReadWriteLock reentrantReadWriteLock = mxl.A02;
                reentrantReadWriteLock.readLock().lock();
                obj = mxl.A01.get(strA0h);
                reentrantReadWriteLock.readLock().unlock();
                if (obj != null) {
                    if (C18O.A1V(strA0h, Patterns.WEB_URL)) {
                        str2 = "URL";
                        break;
                    } else if (C18O.A1V(strA0h, Patterns.EMAIL_ADDRESS)) {
                        str2 = PaymentDetailChangeTypes$Companion.EMAIL;
                        break;
                    }
                }
            }
            C03R c03rA17 = C18N.A17(str2, obj);
            if (!C24750yX.areEqual(c03rA17.first, "NONE")) {
                StackTraceElement[] stackTraceElementArr2 = c46804MQu2.A01;
                if (stackTraceElementArr2 != null) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    C09U c09u = new C09U(stackTraceElementArr2);
                    while (c09u.hasNext()) {
                        AnonymousClass001.A1H(sbA0k, c09u.next());
                        sbA0k.append("\r\n");
                    }
                    C24750yX.A0C(sbA0k.toString());
                }
                c271818cA00.get();
            }
        }
    }

    private final void A02(Object obj, ArrayList arrayList) {
        String string;
        if (obj != null) {
            if (obj instanceof C0n4) {
                A00((C0n4) obj, arrayList);
                return;
            }
            if (obj instanceof String) {
                if (((CharSequence) obj).length() == 0 || A03((String) obj)) {
                    return;
                }
            } else if (!(obj instanceof CharSequence) || (string = obj.toString()) == null || string.length() == 0 || A03(obj.toString())) {
                return;
            } else {
                obj = obj.toString();
            }
            arrayList.add(obj);
        }
    }

    private final boolean A03(String str) {
        try {
            if (C18O.A1V(str, Patterns.WEB_URL)) {
                if (((C1LO) C273418w.A0D(this.A00)).A03.contains(new URL(str).getHost())) {
                    return true;
                }
            }
        } catch (MalformedURLException unused) {
        }
        return false;
    }

    @Override // p000X.InterfaceC874445d
    public Integer ADK() {
        return Integer.valueOf(((C1LO) C273418w.A0D(this.A00)).A04 ? 20 : 0);
    }

    @Override // p000X.InterfaceC874445d
    public InterfaceC880548h BBf() {
        return this.A01;
    }
}
