package p000X;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import libraries.access.src.main.base.common.FXAccessLibraryDeviceRequest;
import libraries.access.src.main.base.common.FXAccessLibraryDeviceRequestItem;
import libraries.access.src.main.base.common.FXDeviceItem;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class G93 {
    public C34007Fzx A00;
    public final C273418w A01;

    public G93(Context context, C34007Fzx c34007Fzx) {
        C24750yX.A0G(c34007Fzx, 1);
        this.A00 = c34007Fzx;
        this.A01 = ECG.A0M();
        C24750yX.A0C(context.getPackageName());
    }

    /* JADX WARN: Removed duplicated region for block: B:141:0x0169  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Bundle A00(Bundle bundle, String str) throws JSONException {
        int i;
        Integer num;
        int length;
        MHI mhi;
        String str2;
        boolean z = ((C24750yX.areEqual(FKB.A00.mPackageName, "com.facebook.orca") || C24750yX.areEqual(FKB.A01.mPackageName, "com.facebook.orca")) && ((C4MQ) C273418w.A0D(this.A01)).Ac4(18301568612903405L)) || (C24750yX.areEqual(FKB.A02.mPackageName, "com.facebook.orca") && ((C4MQ) C273418w.A0D(this.A01)).Ac4(18301568613034478L));
        Bundle bundleA0G = C18N.A0G();
        if (z) {
            if (bundle != null) {
                if (str.equals("SAVE")) {
                    num = C0RG.A00;
                } else {
                    if (!str.equals("DELETE")) {
                        throw AnonymousClass001.A0L(str);
                    }
                    num = C0RG.A01;
                }
                try {
                } catch (ClassCastException | Exception unused) {
                } catch (JSONException unused2) {
                    i = -1;
                }
                if (num.intValue() != 0) {
                    ClassLoader classLoader = FXAccessLibraryDeviceRequest.class.getClassLoader();
                    if (classLoader != null) {
                        bundle.setClassLoader(classLoader);
                        FXAccessLibraryDeviceRequest fXAccessLibraryDeviceRequest = (FXAccessLibraryDeviceRequest) bundle.getParcelable("device_request");
                        C34007Fzx c34007Fzx = this.A00;
                        if (fXAccessLibraryDeviceRequest != null) {
                            C36262HLn c36262HLn = (C36262HLn) C273418w.A0D(c34007Fzx.A00);
                            ArrayList arrayListA0t = AnonymousClass001.A0t();
                            for (FXAccessLibraryDeviceRequestItem fXAccessLibraryDeviceRequestItem : fXAccessLibraryDeviceRequest.A00) {
                                arrayListA0t.add(AbstractC10760Rg.A0Z(fXAccessLibraryDeviceRequestItem.A01.prefPrefix, fXAccessLibraryDeviceRequestItem.A02.prefPrefix));
                            }
                            Iterator it = arrayListA0t.iterator();
                            while (it.hasNext()) {
                                String strA0h = AnonymousClass001.A0h(it);
                                C48c c48cA0A = C273418w.A0A(c36262HLn.A00);
                                C28061Ce c28061Ce = AbstractC33503Fqh.A00;
                                C24750yX.A0G(strA0h, 0);
                                c48cA0A.Cph(c28061Ce.A06(strA0h));
                                c48cA0A.commit();
                            }
                            i = 1;
                        } else {
                            i = 0;
                        }
                    }
                } else {
                    ClassLoader classLoader2 = FXDeviceItem.class.getClassLoader();
                    if (classLoader2 != null) {
                        bundle.setClassLoader(classLoader2);
                        Parcelable[] parcelableArray = bundle.getParcelableArray("device_items");
                        if (parcelableArray != null && (length = parcelableArray.length) > 0) {
                            FXDeviceItem[] fXDeviceItemArr = new FXDeviceItem[length];
                            for (int i2 = 0; i2 < length; i2++) {
                                fXDeviceItemArr[i2] = (FXDeviceItem) parcelableArray[i2];
                            }
                            C34007Fzx c34007Fzx2 = this.A00;
                            int i3 = 0;
                            i = 1;
                            do {
                                FXDeviceItem fXDeviceItem = fXDeviceItemArr[i3];
                                if (fXDeviceItem != null) {
                                    C33700Fu4 c33700Fu4 = (C33700Fu4) C273418w.A0D(c34007Fzx2.A01);
                                    int i4 = 0;
                                    EnumC1081956b enumC1081956b = fXDeviceItem.A00;
                                    if (enumC1081956b != null && (mhi = fXDeviceItem.A03) != null && (str2 = fXDeviceItem.A02) != null) {
                                        C28061Ce c28061CeA06 = AbstractC33503Fqh.A00.A06(enumC1081956b.prefPrefix).A06(mhi.prefPrefix);
                                        C48c c48cA0A2 = C273418w.A0A(c33700Fu4.A00);
                                        JSONObject jSONObjectA15 = AnonymousClass001.A15();
                                        jSONObjectA15.put("app_source", enumC1081956b);
                                        jSONObjectA15.put("id_type", mhi);
                                        jSONObjectA15.put("id", str2);
                                        jSONObjectA15.put(AbstractC44809L6o.A00(386), fXDeviceItem.A01);
                                        c48cA0A2.CkF(c28061CeA06, C24750yX.A03(jSONObjectA15));
                                        c48cA0A2.commit();
                                        i4 = 1;
                                    }
                                    i &= i4;
                                }
                                i3++;
                            } while (i3 < length);
                        }
                    }
                }
            } else {
                i = 0;
            }
            bundleA0G.putInt("device_result", i);
        }
        return bundleA0G;
    }
}
