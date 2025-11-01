package p000X;

import com.fasterxml.jackson.databind.JsonSerializer;
import java.util.Arrays;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ptk, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC52808Ptk {
    public boolean A00;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public JsonSerializer A00(Class cls) {
        if (this instanceof C51887PKq) {
            C51887PKq c51887PKq = (C51887PKq) this;
            if (cls == c51887PKq.A01) {
                return c51887PKq.A00;
            }
            return null;
        }
        if (!(this instanceof C51886PKp)) {
            if (this instanceof C51889PKs) {
                return null;
            }
            C51888PKr c51888PKr = (C51888PKr) this;
            if (cls == c51888PKr.A02) {
                return c51888PKr.A00;
            }
            if (cls == c51888PKr.A03) {
                return c51888PKr.A01;
            }
            return null;
        }
        C52481Po6[] c52481Po6Arr = ((C51886PKp) this).A00;
        C52481Po6 c52481Po6 = c52481Po6Arr[0];
        if (c52481Po6.A01 != cls) {
            c52481Po6 = c52481Po6Arr[1];
            if (c52481Po6.A01 != cls) {
                c52481Po6 = c52481Po6Arr[2];
                if (c52481Po6.A01 != cls) {
                    switch (c52481Po6Arr.length) {
                        case 4:
                            c52481Po6 = c52481Po6Arr[3];
                            if (c52481Po6.A01 != cls) {
                                return null;
                            }
                            break;
                        case 5:
                            c52481Po6 = c52481Po6Arr[4];
                            if (c52481Po6.A01 != cls) {
                            }
                            break;
                        case 6:
                            c52481Po6 = c52481Po6Arr[5];
                            if (c52481Po6.A01 != cls) {
                            }
                            break;
                        case 7:
                            c52481Po6 = c52481Po6Arr[6];
                            if (c52481Po6.A01 != cls) {
                            }
                            break;
                        case 8:
                            c52481Po6 = c52481Po6Arr[7];
                            if (c52481Po6.A01 != cls) {
                            }
                            break;
                        default:
                            return null;
                    }
                }
            }
        }
        return c52481Po6.A00;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC52808Ptk A01(JsonSerializer jsonSerializer, Class cls) {
        C52481Po6[] c52481Po6Arr;
        boolean z;
        C51888PKr c51888PKr;
        int i;
        C51887PKq c51887PKq;
        C51887PKq c51887PKq2;
        if (this instanceof C51887PKq) {
            C51887PKq c51887PKq3 = (C51887PKq) this;
            Class cls2 = c51887PKq3.A01;
            JsonSerializer jsonSerializer2 = c51887PKq3.A00;
            C51888PKr c51888PKr2 = new C51888PKr();
            ((AbstractC52808Ptk) c51888PKr2).A00 = ((AbstractC52808Ptk) c51887PKq3).A00;
            i = 0;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c51888PKr2.A02 = cls2;
            c51888PKr2.A00 = jsonSerializer2;
            c51888PKr2.A03 = cls;
            c51888PKr2.A01 = jsonSerializer;
            c51887PKq2 = c51888PKr2;
        } else if (this instanceof C51886PKp) {
            C51886PKp c51886PKp = (C51886PKp) this;
            C52481Po6[] c52481Po6Arr2 = c51886PKp.A00;
            int length = c52481Po6Arr2.length;
            if (length == 8) {
                z = ((AbstractC52808Ptk) c51886PKp).A00;
                if (!z) {
                    return c51886PKp;
                }
                c51887PKq = new C51887PKq();
                ((AbstractC52808Ptk) c51887PKq).A00 = z;
                i = 0;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c51887PKq.A01 = cls;
                c51887PKq.A00 = jsonSerializer;
                c51887PKq2 = c51887PKq;
            } else {
                c52481Po6Arr = (C52481Po6[]) Arrays.copyOf(c52481Po6Arr2, length + 1);
                C52481Po6 c52481Po6 = new C52481Po6();
                c52481Po6.A01 = cls;
                c52481Po6.A00 = jsonSerializer;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c52481Po6Arr[length] = c52481Po6;
                c51888PKr = c51886PKp;
                C51886PKp c51886PKp2 = new C51886PKp();
                ((AbstractC52808Ptk) c51886PKp2).A00 = ((AbstractC52808Ptk) c51888PKr).A00;
                i = 0;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c51886PKp2.A00 = c52481Po6Arr;
                c51887PKq2 = c51886PKp2;
            }
        } else if (this instanceof C51889PKs) {
            C51887PKq c51887PKq4 = new C51887PKq();
            z = this.A00;
            c51887PKq = c51887PKq4;
            ((AbstractC52808Ptk) c51887PKq).A00 = z;
            i = 0;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c51887PKq.A01 = cls;
            c51887PKq.A00 = jsonSerializer;
            c51887PKq2 = c51887PKq;
        } else {
            C51888PKr c51888PKr3 = (C51888PKr) this;
            Class cls3 = c51888PKr3.A02;
            JsonSerializer jsonSerializer3 = c51888PKr3.A00;
            C52481Po6 c52481Po62 = new C52481Po6();
            c52481Po62.A01 = cls3;
            c52481Po62.A00 = jsonSerializer3;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            Class cls4 = c51888PKr3.A03;
            JsonSerializer jsonSerializer4 = c51888PKr3.A01;
            C52481Po6 c52481Po63 = new C52481Po6();
            c52481Po63.A01 = cls4;
            c52481Po63.A00 = jsonSerializer4;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C52481Po6 c52481Po64 = new C52481Po6();
            c52481Po64.A01 = cls;
            c52481Po64.A00 = jsonSerializer;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c52481Po6Arr = new C52481Po6[]{c52481Po62, c52481Po63, c52481Po64};
            c51888PKr = c51888PKr3;
            C51886PKp c51886PKp22 = new C51886PKp();
            ((AbstractC52808Ptk) c51886PKp22).A00 = ((AbstractC52808Ptk) c51888PKr).A00;
            i = 0;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c51886PKp22.A00 = c52481Po6Arr;
            c51887PKq2 = c51886PKp22;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = i;
        return c51887PKq2;
    }
}
