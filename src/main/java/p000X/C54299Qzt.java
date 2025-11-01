package p000X;

import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.List;

/* renamed from: X.Qzt */
/* loaded from: classes10.dex */
public final class C54299Qzt implements InterfaceC55948Rt3 {
    public long A00;
    public final ImmutableList A01;

    public C54299Qzt(List list, List list2) {
        ImmutableList.Builder builder = ImmutableList.builder();
        int iA0C = 0;
        AbstractC116205dI.A05(AnonymousClass001.A1P(list.size(), list2.size()));
        while (iA0C < list.size()) {
            InterfaceC55948Rt3 interfaceC55948Rt3 = (InterfaceC55948Rt3) list.get(iA0C);
            Collection collection = (Collection) list2.get(iA0C);
            C54298Qzs c54298Qzs = new C54298Qzs();
            c54298Qzs.A00 = interfaceC55948Rt3;
            c54298Qzs.A01 = ImmutableList.copyOf(collection);
            iA0C = AbstractC50863Ofy.A0C(builder, c54298Qzs, iA0C);
        }
        this.A01 = builder.build();
        this.A00 = -9223372036854775807L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x002c  */
    @Override // p000X.InterfaceC55948Rt3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean AIC(C6OA c6oa) {
        boolean zAIC;
        boolean z;
        boolean z2 = false;
        do {
            long jB20 = B20();
            if (jB20 == Long.MIN_VALUE) {
                break;
            }
            int i = 0;
            zAIC = false;
            while (true) {
                ImmutableList immutableList = this.A01;
                if (i >= immutableList.size()) {
                    break;
                }
                long jB202 = ((C54298Qzs) immutableList.get(i)).A00.B20();
                if (jB202 != Long.MIN_VALUE) {
                    z = jB202 <= c6oa.A02;
                }
                if (jB202 == jB20 || z) {
                    zAIC |= ((C54298Qzs) immutableList.get(i)).A00.AIC(c6oa);
                }
                i++;
            }
            z2 |= zAIC;
        } while (zAIC);
        return z2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0040, code lost:
    
        return 0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC55948Rt3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long Acc(long j) {
        int i = 0;
        long jMin = Long.MAX_VALUE;
        while (true) {
            ImmutableList immutableList = this.A01;
            if (i < immutableList.size()) {
                C54298Qzs c54298Qzs = (C54298Qzs) immutableList.get(i);
                if (!C18O.A1Z(c54298Qzs.A01, 3)) {
                    long jAcc = c54298Qzs.A00.Acc(j);
                    if (jAcc != Long.MIN_VALUE) {
                        if (jAcc <= 0) {
                            break;
                        }
                        jMin = Math.min(jMin, jAcc);
                    } else {
                        continue;
                    }
                }
                i++;
            } else if (jMin != Long.MAX_VALUE) {
                return jMin;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC55948Rt3
    public long Acf() {
        int i = 0;
        long jMin = Long.MAX_VALUE;
        long jMin2 = Long.MAX_VALUE;
        while (true) {
            ImmutableList immutableList = this.A01;
            if (i >= immutableList.size()) {
                break;
            }
            C54298Qzs c54298Qzs = (C54298Qzs) immutableList.get(i);
            long jAcf = c54298Qzs.A00.Acf();
            if ((C18O.A1Z(c54298Qzs.A01, 1) || C18O.A1Z(c54298Qzs.A01, 2) || C18O.A1Z(c54298Qzs.A01, 4)) && jAcf != Long.MIN_VALUE) {
                jMin = Math.min(jMin, jAcf);
            }
            if (jAcf != Long.MIN_VALUE) {
                jMin2 = Math.min(jMin2, jAcf);
            }
            i++;
        }
        if (jMin != Long.MAX_VALUE) {
            this.A00 = jMin;
        } else {
            if (jMin2 == Long.MAX_VALUE) {
                return Long.MIN_VALUE;
            }
            jMin = this.A00;
            if (jMin == -9223372036854775807L) {
                return jMin2;
            }
        }
        return jMin;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC55948Rt3
    public long B20() {
        int i = 0;
        long jMin = Long.MAX_VALUE;
        while (true) {
            ImmutableList immutableList = this.A01;
            if (i >= immutableList.size()) {
                break;
            }
            long jB20 = ((C54298Qzs) immutableList.get(i)).A00.B20();
            if (jB20 != Long.MIN_VALUE) {
                jMin = Math.min(jMin, jB20);
            }
            i++;
        }
        if (jMin == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return jMin;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC55948Rt3
    public boolean BYo() {
        int i = 0;
        while (true) {
            ImmutableList immutableList = this.A01;
            if (i >= immutableList.size()) {
                return false;
            }
            if (((C54298Qzs) immutableList.get(i)).A00.BYo()) {
                return true;
            }
            i++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC55948Rt3
    public void Cln(long j) {
        int i = 0;
        while (true) {
            ImmutableList immutableList = this.A01;
            if (i >= immutableList.size()) {
                return;
            }
            ((C54298Qzs) immutableList.get(i)).Cln(j);
            i++;
        }
    }
}
