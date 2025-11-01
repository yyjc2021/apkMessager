package p000X;

/* renamed from: X.20U, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C20U {
    public Object A00;
    public Object A01;
    public volatile C20W A03 = C20V.A00;
    public final Object A02 = new Object();

    public final Object A00() {
        if (AbstractC42311tU.A01()) {
            return this.A01;
        }
        Thread threadCurrentThread = Thread.currentThread();
        if (C24750yX.areEqual(threadCurrentThread.getName(), "ComponentLayoutThread")) {
            return this.A00;
        }
        C20W c20w = this.A03;
        int iA00 = C20W.A00(c20w, threadCurrentThread.getId());
        if (iA00 >= 0) {
            return c20w.A02[iA00];
        }
        return null;
    }

    public final void A01(Object obj) {
        int i;
        if (AbstractC42311tU.A01()) {
            this.A01 = obj;
            return;
        }
        Thread threadCurrentThread = Thread.currentThread();
        if (C24750yX.areEqual(threadCurrentThread.getName(), "ComponentLayoutThread")) {
            this.A00 = obj;
            return;
        }
        synchronized (this.A02) {
            C20W c20w = this.A03;
            long id = threadCurrentThread.getId();
            int iA00 = C20W.A00(c20w, id);
            if (iA00 < 0) {
                Object[] objArr = c20w.A02;
                int i2 = 0;
                int i3 = 0;
                for (Object obj2 : objArr) {
                    if (obj2 != null) {
                        i3++;
                    }
                }
                int i4 = i3 + 1;
                long[] jArr = new long[i4];
                Object[] objArr2 = new Object[i4];
                if (i4 > 1) {
                    int i5 = 0;
                    while (true) {
                        i = c20w.A00;
                        if (i5 >= i) {
                            break;
                        }
                        long j = c20w.A01[i5];
                        Object obj3 = objArr[i5];
                        if (j > id) {
                            jArr[i2] = id;
                            objArr2[i2] = obj;
                            i2++;
                            break;
                        } else {
                            if (obj3 != null) {
                                jArr[i2] = j;
                                objArr2[i2] = obj3;
                                i2++;
                            }
                            i5++;
                            if (i2 >= i4) {
                                break;
                            }
                        }
                    }
                    if (i5 == i) {
                        i2 = i4 - 1;
                        jArr[i2] = id;
                        objArr2[i2] = obj;
                        this.A03 = new C20W(jArr, objArr2, i4);
                    } else {
                        while (i2 < i4) {
                            long j2 = c20w.A01[i5];
                            Object obj4 = objArr[i5];
                            if (obj4 != null) {
                                jArr[i2] = j2;
                                objArr2[i2] = obj4;
                                i2++;
                            }
                            i5++;
                        }
                        this.A03 = new C20W(jArr, objArr2, i4);
                    }
                } else {
                    jArr[i2] = id;
                    objArr2[i2] = obj;
                    this.A03 = new C20W(jArr, objArr2, i4);
                }
            } else {
                c20w.A02[iA00] = obj;
            }
        }
    }
}
