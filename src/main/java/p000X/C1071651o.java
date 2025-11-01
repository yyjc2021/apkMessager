package p000X;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.51o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1071651o implements InterfaceC78153k7 {
    public Integer A00;
    public final Set A01;

    public C1071651o(Integer num) {
        C24750yX.A0G(num, 1);
        this.A00 = num;
        this.A01 = new HashSet();
    }

    @Override // p000X.InterfaceC78153k7
    public synchronized void A6H(C4BQ c4bq) {
        this.A01.add(c4bq);
    }

    @Override // p000X.InterfaceC78153k7
    public Integer BOI() {
        return this.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0030  */
    @Override // p000X.InterfaceC78153k7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Bki(Integer num) {
        String str;
        String str2;
        Integer num2;
        Integer num3;
        C24750yX.A0G(num, 0);
        AbstractC42311tU.A00();
        Integer num4 = C0RG.A0C;
        if (num == num4 && this.A00 == C0RG.A00) {
            Bki(C0RG.A01);
        }
        Integer num5 = this.A00;
        if (num5 != num4) {
            if (num == num4) {
                num2 = C0RG.A01;
                num3 = num2;
                if (num5 == num2) {
                    this.A00 = num;
                    int iIntValue = num.intValue();
                    synchronized (this) {
                        if (iIntValue == 0) {
                            Iterator it = new ArrayList(this.A01).iterator();
                            while (it.hasNext()) {
                                ((C4BQ) it.next()).CG4(C0RG.A00);
                            }
                        } else if (iIntValue != 1) {
                            Iterator it2 = new ArrayList(this.A01).iterator();
                            while (it2.hasNext()) {
                                ((C4BQ) it2.next()).CG4(num4);
                            }
                        } else {
                            Iterator it3 = new ArrayList(this.A01).iterator();
                            while (it3.hasNext()) {
                                ((C4BQ) it3.next()).CG4(num3);
                            }
                        }
                    }
                    return;
                }
            } else {
                num2 = C0RG.A00;
                if (num == num2) {
                    if (num5 == num2) {
                        return;
                    }
                    num2 = C0RG.A01;
                    num3 = num2;
                    if (num5 == num2) {
                    }
                } else {
                    num3 = C0RG.A01;
                    if (num == num3) {
                        if (num5 == num3) {
                            return;
                        }
                        if (num5 == num2) {
                        }
                    }
                }
            }
        }
        Integer num6 = C0RG.A00;
        switch (num5.intValue()) {
            case 0:
                str = "HINT_VISIBLE";
                break;
            case 1:
                str = "HINT_INVISIBLE";
                break;
            default:
                str = "DESTROYED";
                break;
        }
        switch (num.intValue()) {
            case 0:
                str2 = "HINT_VISIBLE";
                break;
            case 1:
                str2 = "HINT_INVISIBLE";
                break;
            default:
                str2 = "DESTROYED";
                break;
        }
        C2Nt.A01(num6, "LithoVisibilityEventsController", AbstractC10760Rg.A0x("Cannot move from state ", str, " to state ", str2));
    }

    @Override // p000X.InterfaceC78153k7
    public synchronized void Cos(C4BQ c4bq) {
        this.A01.remove(c4bq);
    }

    public C1071651o() {
        this(C0RG.A00);
    }
}
