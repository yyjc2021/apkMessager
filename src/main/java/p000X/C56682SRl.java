package p000X;

import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import com.google.android.gms.internal.gtm.zzce;
import com.google.android.gms.internal.gtm.zzcf;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* renamed from: X.SRl */
/* loaded from: classes11.dex */
public final class C56682SRl extends AbstractC56687SRq {
    public TWY A00;
    public TME A01;
    public zzce A02;
    public C58422TEq A03;

    public static final void A00(C56682SRl c56682SRl) {
        c56682SRl.A03.A00 = SystemClock.elapsedRealtime();
        c56682SRl.A01.A01(AnonymousClass001.A07(AbstractC58317T9i.A06.A00));
    }

    public final void A0O() {
        C58400TDc.A00();
        A0N();
        try {
            C35021fC.A00().A02(((TVA) this).A00.A00, this.A00);
        } catch (IllegalArgumentException | IllegalStateException unused) {
        }
        if (this.A02 != null) {
            this.A02 = null;
            C56675SRe c56675SRe = ((TVA) this).A00.A06;
            TRs.A01(c56675SRe);
            c56675SRe.A0N();
            C58400TDc.A00();
            C56685SRo c56685SRo = c56675SRe.A00;
            C58400TDc.A00();
            c56685SRo.A0N();
            TVA.A0F(c56685SRo, AbstractC44809L6o.A00(36), 2);
        }
    }

    public final boolean A0P(TMI tmi) {
        C1ZW.A02(tmi);
        C58400TDc.A00();
        A0N();
        zzce zzceVar = this.A02;
        if (zzceVar == null) {
            return false;
        }
        String str = (String) (tmi.A05 ? AbstractC58317T9i.A0N : AbstractC58317T9i.A0M).A00;
        List listEmptyList = Collections.emptyList();
        try {
            Map map = tmi.A04;
            long j = tmi.A02;
            zzcf zzcfVar = (zzcf) zzceVar;
            int iA03 = C0DX.A03(-1871983851);
            int iA032 = C0DX.A03(-2115548688);
            Parcel parcelObtain = Parcel.obtain();
            parcelObtain.writeInterfaceToken(zzcfVar.A01);
            C0DX.A09(-1648238637, iA032);
            parcelObtain.writeMap(map);
            parcelObtain.writeLong(j);
            parcelObtain.writeString(str);
            parcelObtain.writeTypedList(listEmptyList);
            int iA033 = C0DX.A03(2049074816);
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                zzcfVar.A00.transact(1, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                parcelObtain.recycle();
                parcelObtain2.recycle();
                C0DX.A09(687312579, iA033);
                C0DX.A09(1728345890, iA03);
                A00(this);
                return true;
            } catch (Throwable th) {
                parcelObtain.recycle();
                parcelObtain2.recycle();
                C0DX.A09(790498842, iA033);
                throw th;
            }
        } catch (RemoteException unused) {
            TVA.A0F(this, "Failed to send hits to AnalyticsService", 2);
            return false;
        }
    }
}
