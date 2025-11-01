package p000X;

import com.facebook.common.dextricks.StringTreeSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

/* renamed from: X.79U, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C79U {
    public C101824pG A00;
    public UUID A01;
    public final Set A02;

    public C79U(Class cls) {
        UUID uuidRandomUUID = UUID.randomUUID();
        C24750yX.A0C(uuidRandomUUID);
        this.A01 = uuidRandomUUID;
        String strA03 = C24750yX.A03(uuidRandomUUID);
        String name = cls.getName();
        C24750yX.A0C(name);
        this.A00 = new C101824pG(strA03, name);
        this.A02 = AbstractC23750vr.A06(name);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C79V A00() {
        C79V c101904pO;
        boolean z;
        if (this instanceof C101894pN) {
            c101904pO = new C118465hl(this.A00, this.A02, this.A01);
        } else {
            C101824pG c101824pG = this.A00;
            if (c101824pG.A0K) {
                throw AnonymousClass001.A0L("PeriodicWorkRequests cannot be expedited");
            }
            c101904pO = new C101904pO(c101824pG, this.A02, this.A01);
        }
        C101884pM c101884pM = this.A00.A0B;
        if (!c101884pM.A04.isEmpty() || c101884pM.A05 || c101884pM.A06) {
            z = true;
        } else {
            boolean z2 = c101884pM.A07;
            z = false;
            if (z2) {
            }
        }
        C101824pG c101824pG2 = this.A00;
        if (c101824pG2.A0K) {
            if (z) {
                throw AnonymousClass001.A0L("Expedited jobs only support network and storage constraints");
            }
            if (c101824pG2.A05 > 0) {
                throw AnonymousClass001.A0L("Expedited jobs cannot be delayed");
            }
        }
        if (c101824pG2.A0I == null) {
            List listA0w = C18O.A0w(c101824pG2.A0J, ".", 0);
            String strA02 = (String) (listA0w.size() == 1 ? listA0w.get(0) : AbstractC12100Xa.A0W(listA0w));
            if (strA02.length() > 127) {
                strA02 = C0CQ.A02(strA02, StringTreeSet.OFFSET_BASE_ENCODING);
            }
            c101824pG2.A0I = strA02;
        }
        UUID uuidRandomUUID = UUID.randomUUID();
        C24750yX.A0C(uuidRandomUUID);
        this.A01 = uuidRandomUUID;
        String strA03 = C24750yX.A03(uuidRandomUUID);
        C101824pG c101824pG3 = this.A00;
        String str = c101824pG3.A0J;
        EnumC101844pI enumC101844pI = c101824pG3.A0E;
        String str2 = c101824pG3.A0H;
        C101854pJ c101854pJ = new C101854pJ(c101824pG3.A0C);
        C101854pJ c101854pJ2 = new C101854pJ(c101824pG3.A0D);
        long j = c101824pG3.A05;
        long j2 = c101824pG3.A06;
        long j3 = c101824pG3.A04;
        C101884pM c101884pM2 = new C101884pM(c101824pG3.A0B);
        int i = c101824pG3.A02;
        Integer num = c101824pG3.A0F;
        long j4 = c101824pG3.A03;
        long j5 = c101824pG3.A07;
        long j6 = c101824pG3.A08;
        long j7 = c101824pG3.A0A;
        boolean z3 = c101824pG3.A0K;
        this.A00 = new C101824pG(c101884pM2, c101854pJ, c101854pJ2, enumC101844pI, num, c101824pG3.A0G, strA03, str, str2, c101824pG3.A0I, i, c101824pG3.A01, 0, c101824pG3.A00, c101824pG3.A0M, j, j2, j3, j4, j5, j6, j7, c101824pG3.A09, z3);
        return c101904pO;
    }

    public void A01(long j, TimeUnit timeUnit) {
        this.A00.A05 = timeUnit.toMillis(j);
        if (Long.MAX_VALUE - System.currentTimeMillis() <= this.A00.A05) {
            throw AnonymousClass001.A0L("The given initial delay is too large and will cause an overflow!");
        }
    }
}
