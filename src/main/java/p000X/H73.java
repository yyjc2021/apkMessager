package p000X;

import java.util.List;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;

/* loaded from: classes7.dex */
public final class H73 implements OVU {
    public final /* synthetic */ InterfaceC36332HOh A00;
    public final /* synthetic */ GKK A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ List A03;

    public H73(InterfaceC36332HOh interfaceC36332HOh, GKK gkk, String str, List list) {
        this.A01 = gkk;
        this.A03 = list;
        this.A00 = interfaceC36332HOh;
        this.A02 = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x007e  */
    @Override // p000X.OVU
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onFailure(Exception e) {
        InterfaceC36332HOh interfaceC36332HOh;
        EnumC266816d enumC266816d;
        List list;
        String str;
        EnumC266816d enumC266816d2;
        C24750yX.A0G(e, 0);
        GKK gkk = this.A01;
        GPZ gpz = gkk.A01;
        if (gpz.A01 && (e instanceof M82)) {
            C682739i c682739i = (C682739i) e;
            if (gpz.A00.contains(Integer.valueOf(c682739i.mStatus.A00))) {
                try {
                    GIO gio = gkk.A00;
                    int i = gio.A02;
                    int i2 = gio.A01;
                    if (i >= i2) {
                        throw AnonymousClass001.A0P("Max retries reached");
                    }
                    double d = gio.A00;
                    int i3 = i;
                    if (i > i2) {
                        i3 = i2;
                    }
                    int iPow = (int) (d * Math.pow(2.0d, i3));
                    gio.A02 = i + 1;
                    int i4 = c682739i.mStatus.A00;
                    EnumC266816d[] enumC266816dArrValues = EnumC266816d.values();
                    int length = enumC266816dArrValues.length;
                    int i5 = 0;
                    while (true) {
                        if (i5 >= length) {
                            enumC266816d2 = EnumC266816d.A0b;
                            break;
                        }
                        enumC266816d2 = enumC266816dArrValues[i5];
                        if (enumC266816d2.errorCode == i4) {
                            break;
                        } else {
                            i5++;
                        }
                    }
                    List list2 = this.A03;
                    list2.add(enumC266816d2);
                    gkk.A05.schedule(new HES(this.A00, gkk, this.A02, list2), iPow, TimeUnit.MILLISECONDS);
                    return;
                } catch (IllegalStateException e2) {
                    e = e2;
                    interfaceC36332HOh = this.A00;
                    enumC266816d = EnumC266816d.A0Y;
                    list = this.A03;
                    str = "Token retrieval failed after too many retries";
                } catch (RejectedExecutionException e3) {
                    e = e3;
                    interfaceC36332HOh = this.A00;
                    enumC266816d = EnumC266816d.A0W;
                    list = this.A03;
                    str = "Unable to schedule retry for token retrieval";
                }
            }
        } else {
            interfaceC36332HOh = this.A00;
            enumC266816d = EnumC266816d.A0X;
            list = this.A03;
            str = "Retry not allowed";
        }
        C36174HHn c36174HHn = new C36174HHn(str, e);
        AbstractC12100Xa.A0e(C24750yX.A07(enumC266816d), list);
        interfaceC36332HOh.C4i(c36174HHn);
    }
}
