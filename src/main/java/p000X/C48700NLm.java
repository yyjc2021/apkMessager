package p000X;

import com.facebook.endtoend.EndToEnd;
import com.facebook.inject.FbInjector;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* renamed from: X.NLm, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48700NLm {
    public static final ReadWriteLock A0F = new ReentrantReadWriteLock();
    public static volatile InterfaceC056402f A0G;
    public C28051Cd A00;
    public String A01;
    public List A02;
    public String[] A03;
    public final int A04;
    public final int A05;
    public final C0M4 A06;
    public final C0M4 A07;
    public final C0M4 A08;
    public final C0M4 A09;
    public final C28471Ev A0A;
    public final C28471Ev A0B;
    public final String A0C;
    public final Date A0D;
    public final Date A0E;

    public C48700NLm(MJG mjg) throws Throwable {
        String[] strArr;
        Lock lockWriteLock;
        ReadWriteLock readWriteLock;
        String str = mjg.name;
        int i = mjg.groupSize;
        int i2 = mjg.groupCount;
        Date date = mjg.startDate;
        Date date2 = mjg.endDate;
        C28471Ev c28471Ev = mjg.killSwitchMC;
        C28471Ev c28471Ev2 = mjg.launchSwitchMC;
        MI6 mi6 = mjg.universe;
        String[] strArr2 = mi6 != null ? mi6.universeExperiments : null;
        this.A06 = AbstractC93744aC.A0H();
        this.A07 = AbstractC93744aC.A0F();
        this.A09 = AbstractC44811L6q.A0F();
        this.A08 = ECG.A0M();
        this.A0C = str;
        this.A05 = i;
        this.A04 = i2;
        this.A0E = date;
        this.A0D = date2;
        this.A0A = c28471Ev;
        this.A0B = c28471Ev2;
        this.A02 = AnonymousClass001.A0t();
        this.A01 = null;
        C28051Cd c28051Cd = LEY.A01;
        this.A00 = C18N.A0S(c28051Cd, str);
        this.A03 = strArr2;
        MI6 mi62 = mjg.universe;
        if (mi62 == null || (strArr = mi62.universeExperiments) == null || strArr.length == 0) {
            return;
        }
        try {
            readWriteLock = A0F;
            readWriteLock.writeLock().lock();
            if (A0G == null) {
                A0G = AbstractC44815L6u.A0C(FbInjector.A00()).A00("OfflineExperimentUniverse");
            }
            readWriteLock.writeLock().unlock();
        } catch (Throwable th) {
            th = th;
            lockWriteLock = A0F.writeLock();
        }
        try {
            readWriteLock.readLock().lock();
            LEZ.A00 = A0G;
            LEZ.A01 = Calendar.getInstance().getTime();
            ArrayList arrayListA00 = LEZ.A00(mjg, false);
            MI6 mi63 = mjg.universe;
            String str2 = mi63 != null ? mi63.name : null;
            if (!arrayListA00.isEmpty() && str2 != null) {
                this.A01 = str2;
                this.A02 = arrayListA00;
                this.A00 = C18N.A0S(c28051Cd, str2);
            }
            readWriteLock.readLock().unlock();
        } catch (Throwable th2) {
            th = th2;
            lockWriteLock = readWriteLock.readLock();
            lockWriteLock.unlock();
            throw th;
        }
    }

    public static boolean A00(C48700NLm c48700NLm) {
        C28471Ev c28471Ev = c48700NLm.A0A;
        if (!(c28471Ev == null ? false : C18N.A0N(c48700NLm.A08).Ac6(c28471Ev)) && !EndToEnd.isRunningEndToEndTest() && c48700NLm.A05 != 0) {
            Date date = new Date(C18P.A0D(c48700NLm.A06));
            if (!date.before(c48700NLm.A0E) && !date.after(c48700NLm.A0D)) {
                String[] strArr = c48700NLm.A03;
                if (strArr == null || strArr.length == 0) {
                    return true;
                }
                if (!c48700NLm.A02.isEmpty() && c48700NLm.A01 != null) {
                    return true;
                }
            }
        }
        return false;
    }

    public int A01(String str) {
        if (!A00(this) || AbstractC29281Ij.A0A(str)) {
            return -1;
        }
        String str2 = this.A01;
        String str3 = str2;
        if (str2 == null) {
            str2 = this.A0C;
        }
        C28051Cd c28051CdA0S = C18N.A0S(LEY.A01.A06(AbstractC10760Rg.A0Z(str2, "/")), str);
        C0M4 c0m4 = this.A07;
        int iAtr = C18N.A0Q(c0m4).Atr(c28051CdA0S, -1);
        if (iAtr < 0) {
            if (str3 == null) {
                str3 = this.A0C;
            }
            iAtr = AbstractC47261MfA.A00(str, str3);
            C48c c48cA0V = C18P.A0V(c0m4);
            c48cA0V.Ck8(c28051CdA0S, iAtr);
            c48cA0V.commit();
        }
        List list = this.A02;
        if (!list.isEmpty()) {
            return AbstractC47260Mf9.A00(iAtr, this.A05, list);
        }
        int i = this.A05;
        int i2 = this.A04;
        int iFloor = (int) Math.floor(iAtr / i);
        if (iFloor >= i2) {
            return -1;
        }
        return iFloor;
    }

    public boolean A02() {
        C28471Ev c28471Ev;
        if (EndToEnd.isRunningEndToEndTest() || (c28471Ev = this.A0B) == null) {
            return false;
        }
        return C18N.A0N(this.A08).Ac6(c28471Ev);
    }
}
