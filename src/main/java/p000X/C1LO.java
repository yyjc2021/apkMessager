package p000X;

import com.facebook.common.build.BuildConstants;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.List;

/* renamed from: X.1LO */
/* loaded from: classes2.dex */
public final class C1LO {
    public final C273418w A00;
    public final C273418w A01;
    public final List A02;
    public final List A03;
    public final boolean A04;
    public final boolean A05;
    public final boolean A06;
    public final boolean A07;

    /* JADX WARN: Removed duplicated region for block: B:31:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1LO() {
        boolean z;
        boolean z2;
        boolean z3;
        C273418w c273418wA00 = C273518x.A00(65933);
        this.A00 = c273418wA00;
        this.A01 = C273518x.A00(131091);
        c273418wA00.A00.get();
        if (!(1 == BuildConstants.A00())) {
            z = ((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A01.A00.get())).Ac4(36321189802558830L);
        }
        this.A07 = z;
        ((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A01.A00.get())).Ac4(36321189802952047L);
        this.A00.A00.get();
        if (1 != BuildConstants.A00()) {
            z2 = ((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A01.A00.get())).Ac4(36321189803017584L);
        }
        this.A04 = z2;
        this.A00.A00.get();
        if (1 != BuildConstants.A00()) {
            z3 = ((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A01.A00.get())).Ac4(36321189803148657L);
        }
        this.A06 = z3;
        this.A05 = ((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A01.A00.get())).Ac4(36321189803279730L);
        String strBGD = ((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A01.A00.get())).BGD(36884139756619273L);
        C24750yX.A0C(strBGD);
        this.A02 = AbstractC18130li.A0N(strBGD, new String[]{InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1}, 0);
        String strBGD2 = ((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A01.A00.get())).BGD(36884139756750346L);
        C24750yX.A0C(strBGD2);
        this.A03 = AbstractC18130li.A0N(strBGD2, new String[]{InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1}, 0);
    }
}
