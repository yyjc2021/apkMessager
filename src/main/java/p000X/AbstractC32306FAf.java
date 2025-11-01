package p000X;

import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.platform.server.protocol.GetAppPermissionsMethod$Result;
import com.google.common.base.Preconditions;
import java.util.HashMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.FAf, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC32306FAf extends AbstractC46914MWc {
    public final InterfaceC12750aj A00;
    public final InterfaceC93664a3 A01;
    public final String A02;

    public AbstractC32306FAf(InterfaceC93664a3 interfaceC93664a3, String str, InterfaceC12750aj interfaceC12750aj) {
        C24750yX.A0G(interfaceC93664a3, 3);
        super.A00 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A02 = str;
        this.A00 = interfaceC12750aj;
        this.A01 = interfaceC93664a3;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    @Override // p000X.AbstractC46914MWc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public OperationResult A00(C1NL c1nl) {
        Parcelable parcelable;
        String str;
        Preconditions.checkArgument(C24750yX.areEqual(this.A02, c1nl.A06));
        Bundle bundle = c1nl.A00;
        boolean z = this instanceof C32305FAe;
        if (z) {
            str = "taggable_ids";
        } else if (this instanceof C32303FAc) {
            str = "app_scoped_ids";
        } else if (this instanceof C32302FAb) {
            str = "app_info";
        } else {
            if (!(this instanceof C32301FAa)) {
                parcelable = null;
                Object obj = this.A00.get();
                C24750yX.A0C(obj);
                Object objA08 = ((C1UK) obj).A08(this.A01, parcelable);
                if (!z) {
                    HashMap map = (HashMap) objA08;
                    Bundle bundleA0C = AbstractC22356AkH.A0C(map, 1);
                    bundleA0C.putInt("resultType", 1);
                    bundleA0C.putSerializable("result", new HashMap(map));
                    return new OperationResult(null, bundleA0C);
                }
                if (this instanceof C32303FAc) {
                    HashMap map2 = (HashMap) objA08;
                    Bundle bundleA0C2 = AbstractC22356AkH.A0C(map2, 1);
                    bundleA0C2.putInt("resultType", 1);
                    bundleA0C2.putSerializable("result", new HashMap(map2));
                    return new OperationResult(null, bundleA0C2);
                }
                if (this instanceof C32302FAb) {
                    GetAppPermissionsMethod$Result getAppPermissionsMethod$Result = (GetAppPermissionsMethod$Result) objA08;
                    C24750yX.A0G(getAppPermissionsMethod$Result, 1);
                    return OperationResult.A01(getAppPermissionsMethod$Result);
                }
                if (this instanceof C32301FAa) {
                    String str2 = (String) objA08;
                    C24750yX.A0G(str2, 1);
                    return new OperationResult(str2, null);
                }
                OperationResult operationResult = OperationResult.A00;
                C24750yX.A0C(operationResult);
                return operationResult;
            }
            str = "app_name";
        }
        parcelable = bundle.getParcelable(str);
        Object obj2 = this.A00.get();
        C24750yX.A0C(obj2);
        Object objA082 = ((C1UK) obj2).A08(this.A01, parcelable);
        if (!z) {
        }
    }
}
