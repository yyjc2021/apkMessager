package p000X;

import android.content.DialogInterface;
import android.os.Parcel;
import androidx.compose.runtime.MutableState;
import com.facebook.wearable.applinks.IAppLinkServiceV2$Stub$Proxy;
import com.meta.wearable.applinks.sdk.LinkedAppManagerImpl$getDeviceIdentity$1$1$1;
import java.util.Iterator;
import java.util.UUID;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.microg.safeparcel.AutoSafeParcelable;

/* renamed from: X.TyA */
/* loaded from: classes11.dex */
public final class C59818TyA implements C0RO, Function0 {

    /* renamed from: $t */
    public final int f3431$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public C59818TyA(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f3431$t = i;
        this.A00 = obj3;
        this.A03 = obj2;
        this.A02 = obj4;
        this.A01 = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        C51251OoY c51251OoY;
        UUID uuid;
        EnumC39879IwO enumC39879IwO;
        Function1 function1;
        C55048RYl c55048RYl;
        int i;
        switch (this.f3431$t) {
            case 0:
                Object obj = this.A00;
                C58619TZs c58619TZs = (C58619TZs) this.A01;
                Object obj2 = this.A02;
                TYF tyf = (TYF) this.A03;
                if (!C24750yX.areEqual(obj, c58619TZs.A03) || !C24750yX.areEqual(obj2, c58619TZs.A04)) {
                    c58619TZs.A03 = obj;
                    c58619TZs.A04 = obj2;
                    c58619TZs.A01 = tyf;
                    c58619TZs.A02 = new TYE(tyf, null, c58619TZs.A07, obj, obj2);
                    MutableState.A01(c58619TZs.A09.A02, true);
                    c58619TZs.A05 = false;
                    c58619TZs.A06 = true;
                }
                return C0Es.A00;
            case 1:
                C53942QjS c53942QjS = (C53942QjS) this.A01;
                Iterator it = ((Iterable) c53942QjS.A06.getValue()).iterator();
                while (it.hasNext()) {
                    c53942QjS.A02((C54193Qy1) it.next());
                }
                return C0Es.A00;
            case 2:
                L0J l0j = (L0J) this.A03;
                if (l0j != null) {
                    l0j.Bt5();
                }
                DialogInterface.OnCancelListener onCancelListener = (DialogInterface.OnCancelListener) this.A01;
                if (onCancelListener != null) {
                    onCancelListener.onCancel(null);
                }
                return C0Es.A00;
            case 3:
                c51251OoY = (C51251OoY) this.A00;
                uuid = (UUID) this.A01;
                enumC39879IwO = (EnumC39879IwO) this.A02;
                function1 = (Function1) this.A03;
                AbstractC51209Omj.A00(AbstractC50862Ofx.A00(8), "Link switch failed, attempting to establish BTC link.");
                c55048RYl = new C55048RYl(c51251OoY, uuid, function1, 1);
                i = 21;
                C51251OoY.A04(c51251OoY, enumC39879IwO, uuid, new C55046RYj(function1, i), c55048RYl);
                return C0Es.A00;
            case 4:
                c51251OoY = (C51251OoY) this.A00;
                uuid = (UUID) this.A01;
                enumC39879IwO = (EnumC39879IwO) this.A02;
                function1 = (Function1) this.A03;
                AbstractC51209Omj.A00(AbstractC50862Ofx.A00(8), "Link switch failed, attempting to establish WiFi link.");
                c55048RYl = new C55048RYl(c51251OoY, uuid, function1, 0);
                i = 18;
                C51251OoY.A04(c51251OoY, enumC39879IwO, uuid, new C55046RYj(function1, i), c55048RYl);
                return C0Es.A00;
            default:
                C51251OoY c51251OoY2 = (C51251OoY) this.A00;
                AutoSafeParcelable autoSafeParcelable = (AutoSafeParcelable) this.A01;
                Function2 function2 = (Function2) this.A02;
                Function1 function12 = (Function1) this.A03;
                IAppLinkServiceV2$Stub$Proxy iAppLinkServiceV2$Stub$Proxy = c51251OoY2.A03;
                if (iAppLinkServiceV2$Stub$Proxy != null) {
                    LinkedAppManagerImpl$getDeviceIdentity$1$1$1 linkedAppManagerImpl$getDeviceIdentity$1$1$1 = new LinkedAppManagerImpl$getDeviceIdentity$1$1$1(c51251OoY2, function12, function2);
                    int iA03 = C0DX.A03(804983932);
                    Parcel parcelObtain = Parcel.obtain();
                    Parcel parcelObtain2 = Parcel.obtain();
                    try {
                        parcelObtain.writeInterfaceToken(AbstractC50862Ofx.A00(76));
                        if (autoSafeParcelable != null) {
                            parcelObtain.writeInt(1);
                            autoSafeParcelable.writeToParcel(parcelObtain, 0);
                        } else {
                            parcelObtain.writeInt(0);
                        }
                        parcelObtain.writeStrongInterface(linkedAppManagerImpl$getDeviceIdentity$1$1$1);
                        iAppLinkServiceV2$Stub$Proxy.A00.transact(3, parcelObtain, parcelObtain2, 0);
                        parcelObtain2.readException();
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        C0DX.A09(760851136, iA03);
                    } catch (Throwable th) {
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        C0DX.A09(2144690914, iA03);
                        throw th;
                    }
                }
                return C0Es.A00;
        }
    }
}
