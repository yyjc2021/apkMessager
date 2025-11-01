package p000X;

/* renamed from: X.2Za, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C53242Za implements C2YB {
    public final C2YB[] A00;

    public C53242Za(C2YB... c2ybArr) {
        this.A00 = c2ybArr;
    }

    @Override // p000X.C2YB
    public C1GB Cpm(C41681s6 c41681s6, Object obj, Object obj2) {
        C1GB c1gbCpm;
        C2YB c2yb;
        C24750yX.A0G(c41681s6, 0);
        C2YB[] c2ybArr = this.A00;
        int length = c2ybArr.length;
        int i = 0;
        while (true) {
            c1gbCpm = null;
            if (i >= length || !((c2yb = c2ybArr[i]) == null || (c1gbCpm = c2yb.Cpm(c41681s6, obj, obj2)) == null)) {
                break;
            }
            i++;
        }
        return c1gbCpm;
    }
}
