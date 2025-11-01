package p000X;

import java.io.File;

/* renamed from: X.0qv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C21010qv implements InterfaceC19730ob {
    public final /* synthetic */ C21070r1 A00;
    public final /* synthetic */ boolean A01;

    @Override // p000X.InterfaceC19730ob
    public final void CI5(EnumC20320pd enumC20320pd, InterfaceC21340rU interfaceC21340rU) {
        C21070r1 c21070r1 = this.A00;
        boolean z = this.A01;
        C23050uS c23050uS = (C23050uS) c21070r1.A06().get();
        String str = AnonymousClass001.A0D(c21070r1).A07;
        AbstractC14480df.A01(AbstractC10760Rg.A0x("processCurrentSession.", enumC20320pd.name(), ".", str));
        try {
            synchronized (C23050uS.A08) {
                File[] fileArrA05 = c23050uS.A00.A05(str);
                int length = fileArrA05.length - 1;
                if (length >= 0) {
                    C23050uS.A00(enumC20320pd, c23050uS, fileArrA05[length], length > 0 ? fileArrA05[length - 1] : null);
                }
            }
            if (z) {
                ((C23260un) c21070r1.A0b.get()).A04(enumC20320pd, false);
            }
        } finally {
            AbstractC14480df.A00();
        }
    }

    public /* synthetic */ C21010qv(C21070r1 c21070r1, boolean z) {
        this.A00 = c21070r1;
        this.A01 = z;
    }
}
