package p000X;

import android.app.Application;
import android.os.SystemClock;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.Calendar;

/* renamed from: X.0p4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C20000p4 implements InterfaceC13230bV {
    public Application A00;

    @Override // p000X.InterfaceC13230bV
    public Integer B1V() {
        return C0RG.A0c;
    }

    @Override // p000X.InterfaceC13230bV
    public void Chi(C19700oY c19700oY, EnumC20320pd enumC20320pd) {
        C20850qf c20850qfA00 = C20850qf.A00(this.A00);
        C19700oY.A02(AbstractC19630oQ.A23, c19700oY, (Calendar.getInstance().getTimeInMillis() - SystemClock.elapsedRealtime()) / 1000);
        C19610oM c19610oM = AbstractC19630oQ.A22;
        String strA01 = c20850qfA00.A01(c19610oM.name, ConstantsKt.CAMERA_ID_FRONT);
        if (strA01 != null) {
            C19700oY.A02(c19610oM, c19700oY, Long.parseLong(strA01));
        }
        C19610oM c19610oM2 = AbstractC19630oQ.A24;
        String strA012 = c20850qfA00.A01(c19610oM2.name, ConstantsKt.CAMERA_ID_FRONT);
        if (strA012 != null) {
            C19700oY.A02(c19610oM2, c19700oY, Long.parseLong(strA012));
        }
    }

    @Override // p000X.InterfaceC13230bV
    public /* synthetic */ boolean BRP(Integer num) {
        return false;
    }
}
