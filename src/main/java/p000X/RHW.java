package p000X;

import com.google.common.collect.ImmutableList;

/* loaded from: classes10.dex */
public final class RHW implements InterfaceC55839Rqm {
    public ImmutableList A00;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002c  */
    @Override // p000X.InterfaceC55839Rqm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean AID(C52822Pu1 c52822Pu1) {
        boolean zAID;
        boolean z;
        boolean z2 = false;
        do {
            long jB20 = B20();
            if (jB20 == Long.MIN_VALUE) {
                break;
            }
            int i = 0;
            zAID = false;
            while (true) {
                ImmutableList immutableList = this.A00;
                if (i >= immutableList.size()) {
                    break;
                }
                long jB202 = ((RHX) immutableList.get(i)).A01.B20();
                if (jB202 != Long.MIN_VALUE) {
                    z = jB202 <= c52822Pu1.A02;
                }
                if (jB202 == jB20 || z) {
                    zAID |= ((RHX) immutableList.get(i)).A01.AID(c52822Pu1);
                }
                i++;
            }
            z2 |= zAID;
        } while (zAID);
        return z2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC55839Rqm
    public long B20() {
        int i = 0;
        long jMin = Long.MAX_VALUE;
        while (true) {
            ImmutableList immutableList = this.A00;
            if (i >= immutableList.size()) {
                break;
            }
            long jB20 = ((RHX) immutableList.get(i)).A01.B20();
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
}
