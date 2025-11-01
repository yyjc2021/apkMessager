package p000X;

import java.util.ArrayList;

/* loaded from: classes11.dex */
public final class S0C implements InterfaceC60122U8z, UA2 {
    public TD7 A00;
    public volatile boolean A01;

    /* JADX WARN: Removed duplicated region for block: B:69:0x0046 A[Catch: all -> 0x0084, TryCatch #0 {, blocks: (B:55:0x0005, B:57:0x0009, B:59:0x000d, B:60:0x0014, B:62:0x0028, B:64:0x002e, B:66:0x0035, B:81:0x007f, B:67:0x003a, B:69:0x0046, B:70:0x004f, B:80:0x0074, B:73:0x0054, B:75:0x005a, B:77:0x0067, B:79:0x006e, B:84:0x0082), top: B:91:0x0005 }] */
    @Override // p000X.UA2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A56(InterfaceC60122U8z interfaceC60122U8z) {
        int i;
        Object obj;
        if (!this.A01) {
            synchronized (this) {
                if (!this.A01) {
                    TD7 td7 = this.A00;
                    if (td7 == null) {
                        td7 = new TD7();
                        this.A00 = td7;
                    }
                    Object[] objArr = td7.A03;
                    int i2 = td7.A00;
                    int iHashCode = interfaceC60122U8z.hashCode() * (-1640531527);
                    int i3 = (iHashCode ^ (iHashCode >>> 16)) & i2;
                    Object obj2 = objArr[i3];
                    if (obj2 != null) {
                        boolean zEquals = obj2.equals(interfaceC60122U8z);
                        while (!zEquals) {
                            i3 = (i3 + 1) & i2;
                            Object obj3 = objArr[i3];
                            if (obj3 != null) {
                                zEquals = obj3.equals(interfaceC60122U8z);
                            } else {
                                objArr[i3] = interfaceC60122U8z;
                                i = td7.A02 + 1;
                                td7.A02 = i;
                                if (i >= td7.A01) {
                                    Object[] objArr2 = td7.A03;
                                    int length = objArr2.length;
                                    int i4 = length << 1;
                                    int i5 = i4 - 1;
                                    Object[] objArr3 = new Object[i4];
                                    while (true) {
                                        int i6 = i - 1;
                                        if (i == 0) {
                                            break;
                                        }
                                        do {
                                            length--;
                                            obj = objArr2[length];
                                        } while (obj == null);
                                        int iHashCode2 = obj.hashCode() * (-1640531527);
                                        int i7 = (iHashCode2 ^ (iHashCode2 >>> 16)) & i5;
                                        if (objArr3[i7] != null) {
                                            do {
                                                i7 = (i7 + 1) & i5;
                                            } while (objArr3[i7] != null);
                                        }
                                        objArr3[i7] = objArr2[length];
                                        i = i6;
                                    }
                                    td7.A00 = i5;
                                    td7.A01 = (int) (i4 * 0.75f);
                                    td7.A03 = objArr3;
                                }
                            }
                        }
                    } else {
                        objArr[i3] = interfaceC60122U8z;
                        i = td7.A02 + 1;
                        td7.A02 = i;
                        if (i >= td7.A01) {
                        }
                    }
                    return true;
                }
            }
        }
        interfaceC60122U8z.dispose();
        return false;
    }

    @Override // p000X.UA2
    public boolean ANW(InterfaceC60122U8z interfaceC60122U8z) {
        TD7 td7;
        int i;
        Object obj;
        if (this.A01) {
            return false;
        }
        synchronized (this) {
            if (!this.A01 && (td7 = this.A00) != null) {
                Object[] objArr = td7.A03;
                int i2 = td7.A00;
                int iHashCode = interfaceC60122U8z.hashCode() * (-1640531527);
                int i3 = (iHashCode ^ (iHashCode >>> 16)) & i2;
                Object obj2 = objArr[i3];
                while (obj2 != null) {
                    if (obj2.equals(interfaceC60122U8z)) {
                        td7.A02--;
                        while (true) {
                            int i4 = i3 + 1;
                            while (true) {
                                i = i4 & i2;
                                obj = objArr[i];
                                if (obj == null) {
                                    objArr[i3] = null;
                                    return true;
                                }
                                int iHashCode2 = obj.hashCode() * (-1640531527);
                                int i5 = (iHashCode2 ^ (iHashCode2 >>> 16)) & i2;
                                if (i3 > i) {
                                    if (i3 >= i5) {
                                        break;
                                    }
                                    continue;
                                    i4 = i + 1;
                                } else if (i3 < i5) {
                                }
                                if (i5 > i) {
                                    break;
                                }
                                i4 = i + 1;
                            }
                            objArr[i3] = obj;
                            i3 = i;
                        }
                    } else {
                        i3 = (i3 + 1) & i2;
                        obj2 = objArr[i3];
                    }
                }
            }
            return false;
        }
    }

    @Override // p000X.InterfaceC60122U8z
    public void dispose() throws Throwable {
        if (this.A01) {
            return;
        }
        synchronized (this) {
            try {
            } catch (Throwable th) {
                th = th;
            }
            if (this.A01) {
                return;
            }
            this.A01 = true;
            TD7 td7 = this.A00;
            this.A00 = null;
            if (td7 != null) {
                ArrayList arrayListA0t = null;
                for (Object obj : td7.A03) {
                    if (obj instanceof InterfaceC60122U8z) {
                        try {
                            ((InterfaceC60122U8z) obj).dispose();
                        } catch (Throwable th2) {
                            AbstractC47457MiR.A00(th2);
                            if (arrayListA0t == null) {
                                arrayListA0t = AnonymousClass001.A0t();
                            }
                            arrayListA0t.add(th2);
                        }
                    }
                }
                if (arrayListA0t != null) {
                    if (arrayListA0t.size() != 1) {
                        throw new OKR(arrayListA0t);
                    }
                    th = (Throwable) arrayListA0t.get(0);
                    Throwable th3 = TKI.A00;
                    if (!(th instanceof Error)) {
                        if (!(th instanceof RuntimeException)) {
                            throw new RuntimeException(th);
                        }
                        throw th;
                    }
                    throw th;
                }
            }
        }
    }
}
