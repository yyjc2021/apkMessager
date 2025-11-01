package p000X;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.activity.result.ActivityResult;
import androidx.fragment.app.BackStackRecordState;
import androidx.fragment.app.BackStackState;
import androidx.fragment.app.FragmentManager$LaunchedFragmentInfo;
import androidx.fragment.app.FragmentManagerState;
import androidx.fragment.app.FragmentState;
import com.facebook.base.activity.parcel.OpaqueParcelable;
import com.facebook.profilo.ipc.TraceConfigExtras;
import com.facebook.profilo.ipc.TraceContext;
import com.facebook.rti.mqtt.protocol.messages.SubscribeTopic;
import com.facebook.secure.secrettypes.SecretString;
import java.util.ArrayList;
import redex.C$StoreFenceHelper;

/* renamed from: X.17t */
/* loaded from: classes.dex */
public final class C271017t implements Parcelable.Creator {

    /* renamed from: $t */
    public final int f59$t;

    public C271017t(int i) {
        this.f59$t = i;
    }

    @Override // android.os.Parcelable.Creator
    public /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        Parcelable secretString;
        switch (this.f59$t) {
            case 0:
                C24750yX.A0G(parcel, 0);
                secretString = new ActivityResult(parcel.readInt(), parcel.readInt() == 0 ? null : (Intent) Intent.CREATOR.createFromParcel(parcel));
                break;
            case 1:
                secretString = new BackStackRecordState(parcel);
                break;
            case 2:
                BackStackState backStackState = new BackStackState();
                backStackState.A00 = parcel.createStringArrayList();
                backStackState.A01 = parcel.createTypedArrayList(BackStackRecordState.CREATOR);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                secretString = backStackState;
                break;
            case 3:
                FragmentManager$LaunchedFragmentInfo fragmentManager$LaunchedFragmentInfo = new FragmentManager$LaunchedFragmentInfo();
                fragmentManager$LaunchedFragmentInfo.A01 = parcel.readString();
                fragmentManager$LaunchedFragmentInfo.A00 = parcel.readInt();
                secretString = fragmentManager$LaunchedFragmentInfo;
                break;
            case 4:
                FragmentManagerState fragmentManagerState = new FragmentManagerState();
                fragmentManagerState.A01 = null;
                fragmentManagerState.A04 = new ArrayList();
                fragmentManagerState.A05 = new ArrayList();
                fragmentManagerState.A02 = parcel.createStringArrayList();
                fragmentManagerState.A03 = parcel.createStringArrayList();
                fragmentManagerState.A07 = (BackStackRecordState[]) parcel.createTypedArray(BackStackRecordState.CREATOR);
                fragmentManagerState.A00 = parcel.readInt();
                fragmentManagerState.A01 = parcel.readString();
                fragmentManagerState.A04 = parcel.createStringArrayList();
                fragmentManagerState.A05 = parcel.createTypedArrayList(BackStackState.CREATOR);
                fragmentManagerState.A06 = parcel.createTypedArrayList(FragmentManager$LaunchedFragmentInfo.CREATOR);
                secretString = fragmentManagerState;
                break;
            case 5:
                secretString = new FragmentState(parcel);
                break;
            case 6:
                C24750yX.A0G(parcel, 0);
                secretString = new OpaqueParcelable(parcel);
                break;
            case 7:
                secretString = new TraceConfigExtras(parcel);
                break;
            case 8:
                TraceContext traceContext = new TraceContext();
                traceContext.A06 = parcel.readLong();
                traceContext.A0D = parcel.readString();
                traceContext.A01 = parcel.readInt();
                traceContext.A0C = null;
                traceContext.A0B = null;
                traceContext.A05 = parcel.readLong();
                traceContext.A02 = parcel.readInt();
                traceContext.A03 = parcel.readInt();
                traceContext.A00 = parcel.readInt();
                traceContext.A04 = parcel.readInt();
                traceContext.A08 = (TraceConfigExtras) TraceConfigExtras.CREATOR.createFromParcel(parcel);
                secretString = traceContext;
                break;
            case 9:
                secretString = new SubscribeTopic(parcel);
                break;
            case 10:
                secretString = new SecretString(parcel);
                break;
            default:
                return null;
        }
        synchronized (AnonymousClass085.A00) {
        }
        return secretString;
    }

    @Override // android.os.Parcelable.Creator
    public /* bridge */ /* synthetic */ Object[] newArray(int i) {
        switch (this.f59$t) {
            case 0:
                return new ActivityResult[i];
            case 1:
                return new BackStackRecordState[i];
            case 2:
                return new BackStackState[i];
            case 3:
                return new FragmentManager$LaunchedFragmentInfo[i];
            case 4:
                return new FragmentManagerState[i];
            case 5:
                return new FragmentState[i];
            case 6:
                return new OpaqueParcelable[i];
            case 7:
                return new TraceConfigExtras[i];
            case 8:
                return new TraceContext[i];
            case 9:
                return new SubscribeTopic[i];
            case 10:
                return new SecretString[i];
            default:
                return new Object[0];
        }
    }
}
