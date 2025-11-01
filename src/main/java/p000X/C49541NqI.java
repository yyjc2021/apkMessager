package p000X;

import android.app.PendingIntent;
import android.content.Intent;
import android.location.Criteria;
import android.location.Location;
import android.location.LocationManager;
import com.google.common.base.Preconditions;

/* renamed from: X.NqI, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49541NqI implements InterfaceC44514Kxw {
    public LocationManager A00;
    public C99214kJ A01;
    public boolean A02;

    @Override // p000X.InterfaceC44514Kxw
    public C48673NGf AT4(Intent intent) {
        return C48673NGf.A00((Location) intent.getParcelableExtra("location"));
    }

    @Override // p000X.InterfaceC44514Kxw
    public void DCJ(PendingIntent pendingIntent, C46855MTa c46855MTa) throws MM8 {
        Preconditions.checkNotNull(pendingIntent);
        Preconditions.checkNotNull(c46855MTa);
        DDH(pendingIntent);
        Integer num = this.A01.A02(C0RG.A0C, false).A01;
        if (num != C0RG.A0N) {
            int iIntValue = num.intValue();
            if (iIntValue == 1) {
                throw new MM8(EnumC46570MFx.LOCATION_UNSUPPORTED, null);
            }
            if (iIntValue == 0) {
                throw new MM8(EnumC46570MFx.PERMISSION_DENIED, null);
            }
            throw new MM8(EnumC46570MFx.LOCATION_UNAVAILABLE, null);
        }
        if (c46855MTa.A03 == C0RG.A00) {
            try {
                LocationManager locationManager = this.A00;
                long j = c46855MTa.A02;
                float f = c46855MTa.A00;
                C0ET.A00();
                locationManager.requestLocationUpdates("passive", j, f, pendingIntent);
                return;
            } catch (Throwable th) {
                C18960nH.A06(C49541NqI.class, "Could not start passive listening", th);
                throw new MM8(EnumC46570MFx.TEMPORARY_ERROR, th);
            }
        }
        Criteria criteria = new Criteria();
        criteria.setCostAllowed(this.A02);
        Integer num2 = c46855MTa.A03;
        int iIntValue2 = num2.intValue();
        int i = 1;
        if (iIntValue2 != 1) {
            i = 2;
            if (iIntValue2 != 2) {
                i = 3;
                if (iIntValue2 != 3) {
                    throw AnonymousClass001.A0L("NO_POWER handled by passive location directly");
                }
            }
        }
        criteria.setPowerRequirement(i);
        int iIntValue3 = num2.intValue();
        int i2 = 2;
        if (iIntValue3 != 1 && iIntValue3 != 2) {
            if (iIntValue3 != 3) {
                throw AnonymousClass001.A0L("NO_POWER handled by passive location directly");
            }
            i2 = 1;
        }
        criteria.setAccuracy(i2);
        try {
            LocationManager locationManager2 = this.A00;
            long j2 = c46855MTa.A01;
            float f2 = c46855MTa.A00;
            C0ET.A00();
            locationManager2.requestLocationUpdates(j2, f2, criteria, pendingIntent);
        } catch (Throwable th2) {
            C18960nH.A06(C49541NqI.class, "Could not start continuous listening", th2);
            throw new MM8(EnumC46570MFx.TEMPORARY_ERROR, th2);
        }
    }

    @Override // p000X.InterfaceC44514Kxw
    public void DDH(PendingIntent pendingIntent) {
        Preconditions.checkNotNull(pendingIntent);
        try {
            LocationManager locationManager = this.A00;
            C0ET.A00();
            locationManager.removeUpdates(pendingIntent);
        } catch (Throwable th) {
            C18960nH.A06(C49541NqI.class, "Could not stop listening", th);
        }
    }
}
