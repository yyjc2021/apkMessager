package p000X;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.activity.result.IntentSenderRequest;
import com.facebook.common.util.ParcelablePair;
import com.facebook.common.util.Triplet;
import com.facebook.profilo.multiprocess.ProfiloIPCParcelable;
import com.facebook.push.fbns.ipc.FbnsAIDLResult;
import com.facebook.secure.file.FileLocationScopeParcelable;
import redex.C$StoreFenceHelper;

/* renamed from: X.17v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C271217v implements Parcelable.Creator {

    /* renamed from: $t */
    public final int f61$t;

    public C271217v(int i) {
        this.f61$t = i;
    }

    @Override // android.os.Parcelable.Creator
    public /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        Parcelable fileLocationScopeParcelable;
        switch (this.f61$t) {
            case 0:
                C24750yX.A0G(parcel, 0);
                Parcelable parcelable = parcel.readParcelable(IntentSender.class.getClassLoader());
                C24750yX.A0F(parcelable);
                fileLocationScopeParcelable = new IntentSenderRequest((Intent) parcel.readParcelable(Intent.class.getClassLoader()), (IntentSender) parcelable, parcel.readInt(), parcel.readInt());
                break;
            case 1:
                C24750yX.A0G(parcel, 0);
                fileLocationScopeParcelable = new ParcelablePair(parcel);
                break;
            case 2:
                C24750yX.A0G(parcel, 0);
                fileLocationScopeParcelable = new Triplet(parcel);
                break;
            case 3:
                ProfiloIPCParcelable profiloIPCParcelable = new ProfiloIPCParcelable();
                profiloIPCParcelable.A00 = parcel.readStrongBinder();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                fileLocationScopeParcelable = profiloIPCParcelable;
                break;
            case 4:
                C24750yX.A0G(parcel, 0);
                fileLocationScopeParcelable = new FbnsAIDLResult(parcel);
                break;
            case 5:
                C24750yX.A0G(parcel, 0);
                String string = parcel.readString();
                string.getClass();
                fileLocationScopeParcelable = new FileLocationScopeParcelable(string);
                break;
            default:
                return null;
        }
        synchronized (AnonymousClass085.A00) {
        }
        return fileLocationScopeParcelable;
    }

    @Override // android.os.Parcelable.Creator
    public /* bridge */ /* synthetic */ Object[] newArray(int i) {
        switch (this.f61$t) {
            case 0:
                return new IntentSenderRequest[i];
            case 1:
                return new ParcelablePair[i];
            case 2:
                return new Triplet[i];
            case 3:
                return new ProfiloIPCParcelable[i];
            case 4:
                return new FbnsAIDLResult[i];
            case 5:
                return new FileLocationScopeParcelable[i];
            default:
                return new Object[0];
        }
    }
}
