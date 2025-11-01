package p000X;

import android.app.PendingIntent;
import android.content.Intent;
import android.location.Location;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.google.android.gms.common.internal.safeparcel.SafeParcelableSerializer;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.location.LocationServices;
import com.google.common.base.Preconditions;
import java.util.List;

/* renamed from: X.NqK, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49543NqK implements InterfaceC44514Kxw {
    public FbUserSession A00;
    public C99214kJ A01;
    public MWO A02;

    public static void A00(PendingIntent pendingIntent, O2B o2b, L7H l7h) {
        Preconditions.checkNotNull(l7h);
        try {
            l7h.A06(new MCV(pendingIntent, l7h));
        } catch (SecurityException e) {
            AbstractC19000nL.A04("GooglePlayFbLocationContinuousListener", "Security exception while removing location updates", e);
        } catch (RuntimeException e2) {
            AbstractC47174Mde.A00(e2);
            o2b.Bxf(1);
        }
    }

    @Override // p000X.InterfaceC44514Kxw
    public C48673NGf AT4(Intent intent) {
        try {
            Parcelable.Creator creator = LocationResult.CREATOR;
            if (intent == null) {
                return null;
            }
            if (!intent.hasExtra("com.google.android.gms.location.EXTRA_LOCATION_RESULT") && !intent.hasExtra("com.google.android.gms.location.EXTRA_LOCATION_RESULT_BYTES")) {
                return null;
            }
            Parcelable.Creator creator2 = LocationResult.CREATOR;
            byte[] byteArrayExtra = intent.getByteArrayExtra("com.google.android.gms.location.EXTRA_LOCATION_RESULT_BYTES");
            LocationResult locationResult = (LocationResult) (byteArrayExtra == null ? null : SafeParcelableSerializer.A00(creator2, byteArrayExtra));
            if (locationResult == null && (locationResult = (LocationResult) intent.getParcelableExtra("com.google.android.gms.location.EXTRA_LOCATION_RESULT")) == null) {
                return null;
            }
            List list = locationResult.A00;
            int size = list.size();
            return C48673NGf.A00(size == 0 ? null : (Location) list.get(size - 1));
        } catch (Throwable th) {
            AbstractC19000nL.A04("GooglePlayFbLocationContinuousListener", "Failed to extract location result from intent", th);
            return null;
        }
    }

    @Override // p000X.InterfaceC44514Kxw
    public void DCJ(PendingIntent pendingIntent, C46855MTa c46855MTa) throws MM8 {
        int i;
        Preconditions.checkNotNull(c46855MTa);
        LocationRequest locationRequestA00 = LocationRequest.A00();
        int iIntValue = c46855MTa.A03.intValue();
        if (iIntValue == 0) {
            i = 105;
        } else if (iIntValue == 1) {
            i = EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1;
        } else if (iIntValue == 2) {
            i = 102;
        } else {
            if (iIntValue != 3) {
                throw AbstractC10760Rg.A04("Unknown priority: ", "NO_POWER");
            }
            i = 100;
        }
        AbstractC47434Mi4.A00(i);
        locationRequestA00.A01 = i;
        locationRequestA00.A03(c46855MTa.A01);
        long j = c46855MTa.A02;
        Object[] objArr = {Long.valueOf(j)};
        if (!(j >= 0)) {
            throw C18O.A0T("illegal fastest interval: %d", objArr);
        }
        locationRequestA00.A04 = j;
        float f = c46855MTa.A00;
        if (f < 0.0f) {
            StringBuilder sbA0l = AnonymousClass001.A0l(String.valueOf(f).length() + 22);
            sbA0l.append("invalid displacement: ");
            sbA0l.append(f);
            throw C18O.A0R(sbA0l);
        }
        locationRequestA00.A00 = f;
        new Object[1][0] = 0L;
        locationRequestA00.A05 = 0L;
        Preconditions.checkNotNull(pendingIntent);
        Integer numA04 = this.A01.A04();
        int iIntValue2 = numA04.intValue();
        if (iIntValue2 != 3 && iIntValue2 != 2) {
            if (iIntValue2 == 1) {
                throw new MM8(EnumC46570MFx.LOCATION_UNSUPPORTED, null);
            }
            if (iIntValue2 == 0) {
                throw new MM8(EnumC46570MFx.PERMISSION_DENIED, null);
            }
            throw AbstractC10760Rg.A04("unknown location state: ", AbstractC47171Mdb.A00(numA04));
        }
        C46172Lsh c46172Lsh = new C46172Lsh(pendingIntent, this, locationRequestA00);
        M8F m8fA00 = this.A02.A00(null, LocationServices.A00, c46172Lsh, c46172Lsh);
        ((O2B) c46172Lsh).A00 = m8fA00;
        Preconditions.checkNotNull(m8fA00);
        try {
            m8fA00.A07();
        } catch (RuntimeException e) {
            AbstractC47174Mde.A00(e);
        }
    }

    @Override // p000X.InterfaceC44514Kxw
    public void DDH(PendingIntent pendingIntent) {
        C46171Lsg c46171Lsg = new C46171Lsg(pendingIntent, this);
        M8F m8fA00 = this.A02.A00(null, LocationServices.A00, c46171Lsg, c46171Lsg);
        ((O2B) c46171Lsg).A00 = m8fA00;
        Preconditions.checkNotNull(m8fA00);
        try {
            m8fA00.A07();
        } catch (RuntimeException e) {
            AbstractC47174Mde.A00(e);
        }
    }
}
