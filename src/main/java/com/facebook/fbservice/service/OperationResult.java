package com.facebook.fbservice.service;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Pair;
import com.facebook.common.stringformat.StringFormatUtil;
import dalvik.annotation.optimization.NeverInline;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p000X.AbstractC059703u;
import p000X.AbstractC10760Rg;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C0RG;
import p000X.C18N;
import p000X.C18O;
import p000X.C36180HHt;
import p000X.C61592qo;
import p000X.EnumC37701k2;
import p000X.InterfaceC39441nf;
import p000X.NQ3;

/* loaded from: classes2.dex */
public final class OperationResult implements Parcelable, Serializable {
    public static final OperationResult A00 = new OperationResult();
    public static final Parcelable.Creator CREATOR = new C61592qo(9);
    public static final long serialVersionUID = 1;
    public EnumC37701k2 errorCode;
    public String errorDescription;
    public Throwable errorThrowable;
    public Bundle resultDataBundle;
    public String resultDataString;
    public boolean success;

    @NeverInline
    public OperationResult(Throwable th) {
        this.success = false;
        this.resultDataString = null;
        this.errorCode = null;
        this.errorDescription = null;
        this.errorThrowable = th;
        Bundle bundle = new Bundle();
        this.resultDataBundle = bundle;
        bundle.putInt("resultType", 1);
    }

    @NeverInline
    public static OperationResult A00(Bundle bundle, EnumC37701k2 enumC37701k2, Throwable th) {
        bundle.putInt("resultType", 1);
        return new OperationResult(bundle, enumC37701k2, enumC37701k2.toString(), th);
    }

    @NeverInline
    public static OperationResult A01(Parcelable parcelable) {
        Bundle bundle = new Bundle();
        bundle.putInt("resultType", 1);
        bundle.putParcelable("result", parcelable);
        return new OperationResult(null, bundle);
    }

    @NeverInline
    public static OperationResult A02(EnumC37701k2 enumC37701k2) {
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putInt("resultType", 1);
        return new OperationResult(bundleA0G, enumC37701k2, enumC37701k2.toString(), null);
    }

    @NeverInline
    public static OperationResult A03(EnumC37701k2 enumC37701k2, String str) {
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putInt("resultType", 1);
        return new OperationResult(bundleA0G, enumC37701k2, str, null);
    }

    @NeverInline
    public static OperationResult A04(EnumC37701k2 enumC37701k2, Throwable th) {
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putInt("resultType", 1);
        return new OperationResult(bundleA0G, enumC37701k2, enumC37701k2.toString(), th);
    }

    public static OperationResult A05(Object obj) {
        if (obj instanceof String) {
            return new OperationResult((String) obj, null);
        }
        Bundle bundle = new Bundle();
        bundle.putInt("resultType", (obj == null ? C0RG.A00 : obj instanceof Parcelable ? C0RG.A01 : C0RG.A0C).intValue());
        if (obj instanceof Parcelable) {
            bundle.putParcelable("result", (Parcelable) obj);
        } else if (obj instanceof InterfaceC39441nf) {
            NQ3.A07(bundle, (InterfaceC39441nf) obj, "result");
        } else if (obj != null) {
            throw AnonymousClass001.A0q(AnonymousClass001.A0Z(obj, "Can not create result for object ", AnonymousClass001.A0k()));
        }
        return new OperationResult(null, bundle);
    }

    public static OperationResult A06(String str, Pair... pairArr) {
        Bundle bundleA0G = C18N.A0G();
        Pair pair = pairArr[0];
        bundleA0G.putParcelable((String) pair.first, (Parcelable) pair.second);
        return new OperationResult(str, bundleA0G);
    }

    public static OperationResult A07(ArrayList arrayList) {
        Bundle bundleA0G = C18N.A0G();
        int i = 0;
        bundleA0G.putSerializable("resultNull", Boolean.valueOf(AnonymousClass001.A1T(arrayList)));
        if (arrayList != null) {
            bundleA0G.putInt("resultSize", arrayList.size());
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                bundleA0G.putInt(AbstractC10760Rg.A0V("resultType", i), (next == null ? C0RG.A00 : next instanceof Parcelable ? C0RG.A01 : C0RG.A0C).intValue());
                if (next instanceof Parcelable) {
                    bundleA0G.putParcelable(AbstractC10760Rg.A0V("result", i), (Parcelable) next);
                } else {
                    if (!(next instanceof InterfaceC39441nf)) {
                        throw AnonymousClass001.A0q(AnonymousClass001.A0Z(next, "Can not create result for object ", AnonymousClass001.A0k()));
                    }
                    NQ3.A07(bundleA0G, (InterfaceC39441nf) next, AbstractC10760Rg.A0V("result", i));
                }
                i++;
            }
        }
        return new OperationResult(null, bundleA0G);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        this.success = objectInputStream.readBoolean();
        this.resultDataString = (String) objectInputStream.readObject();
        Bundle bundleA0G = C18N.A0G();
        this.resultDataBundle = bundleA0G;
        bundleA0G.putSerializable("result", (HashMap) objectInputStream.readObject());
        this.errorCode = (EnumC37701k2) objectInputStream.readObject();
        this.errorDescription = (String) objectInputStream.readObject();
        this.errorThrowable = (Throwable) objectInputStream.readObject();
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeBoolean(this.success);
        objectOutputStream.writeObject(this.resultDataString);
        Bundle bundle = this.resultDataBundle;
        objectOutputStream.writeObject(bundle != null ? bundle.getSerializable("result") : null);
        objectOutputStream.writeObject(this.errorCode);
        objectOutputStream.writeObject(this.errorDescription);
        objectOutputStream.writeObject(this.errorThrowable);
    }

    public Bundle A08() {
        Bundle bundle = this.resultDataBundle;
        if (bundle != null) {
            bundle.setClassLoader(C18O.A0Q(this));
        }
        return this.resultDataBundle;
    }

    @NeverInline
    public Object A09() {
        Object objA0A = A0A();
        if (objA0A != null) {
            return objA0A;
        }
        throw new C36180HHt();
    }

    public Object A0A() {
        if (this.resultDataBundle == null) {
            return null;
        }
        Integer num = C0RG.A00(3)[this.resultDataBundle.getInt("resultType")];
        if (C0RG.A00.equals(num)) {
            return null;
        }
        boolean zEquals = C0RG.A0C.equals(num);
        Bundle bundle = this.resultDataBundle;
        if (zEquals) {
            return NQ3.A02(bundle, "result");
        }
        bundle.setClassLoader(getClass().getClassLoader());
        return this.resultDataBundle.get("result");
    }

    public Object A0B(Class cls) {
        Serializable serializable;
        if (Parcelable.class.isAssignableFrom(cls)) {
            return A09();
        }
        if (Bundle.class.equals(cls)) {
            return this.resultDataBundle;
        }
        if (CharSequence.class.isAssignableFrom(cls)) {
            return this.resultDataString;
        }
        if (List.class.isAssignableFrom(cls)) {
            return A0D();
        }
        if (!Map.class.isAssignableFrom(cls)) {
            throw AnonymousClass002.A05(cls, "Invalid result data type: ", AnonymousClass001.A0k());
        }
        Bundle bundle = this.resultDataBundle;
        if (bundle == null || (serializable = bundle.getSerializable("result")) == null) {
            throw new C36180HHt();
        }
        return serializable;
    }

    public Object A0C(String str) {
        Bundle bundle = this.resultDataBundle;
        if (bundle != null) {
            bundle.setClassLoader(C18O.A0Q(this));
        }
        Bundle bundle2 = this.resultDataBundle;
        if (bundle2 != null) {
            return bundle2.get(str);
        }
        return null;
    }

    public ArrayList A0D() {
        ArrayList arrayListA0E = A0E();
        if (arrayListA0E != null) {
            return arrayListA0E;
        }
        throw new C36180HHt();
    }

    public ArrayList A0E() {
        Bundle bundle = this.resultDataBundle;
        if (bundle == null || bundle.getBoolean("resultNull")) {
            return null;
        }
        int i = this.resultDataBundle.getInt("resultSize");
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Integer[] numArrA00 = C0RG.A00(3);
        for (int i2 = 0; i2 < i; i2++) {
            Integer num = numArrA00[this.resultDataBundle.getInt(AbstractC10760Rg.A0V("resultType", i2))];
            if (C0RG.A00.equals(num)) {
                arrayListA0t.add(null);
            } else if (C0RG.A0C.equals(num)) {
                arrayListA0t.add(NQ3.A02(this.resultDataBundle, AbstractC10760Rg.A0V("result", i2)));
            } else {
                Object objA0C = A0C(AbstractC10760Rg.A0V("result", i2));
                if (objA0C == null) {
                    throw new C36180HHt();
                }
                arrayListA0t.add(objA0C);
            }
        }
        return arrayListA0t;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        Boolean boolValueOf = Boolean.valueOf(this.success);
        String str = this.resultDataString;
        if (str == null) {
            str = "";
        }
        Bundle bundle = this.resultDataBundle;
        String string = bundle == null ? "" : bundle.toString();
        EnumC37701k2 enumC37701k2 = this.errorCode;
        String strName = enumC37701k2 == null ? "" : enumC37701k2.name();
        String str2 = this.errorDescription;
        if (str2 == null) {
            str2 = "";
        }
        Throwable th = this.errorThrowable;
        return StringFormatUtil.formatStrLocaleSafe("OperationResult success=%s, resultDataString=%s, resultDataBundle=%s, errorCode=%s, errorDescription=%s, exception=%s", boolValueOf, str, string, strName, str2, th != null ? AbstractC059703u.A00(th) : "");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.success ? 1 : 0);
        parcel.writeString(this.resultDataString);
        parcel.writeBundle(this.resultDataBundle);
        parcel.writeString(this.errorCode.toString());
        parcel.writeString(this.errorDescription);
        parcel.writeSerializable(this.errorThrowable);
    }

    public OperationResult(String str, Bundle bundle) {
        this.success = true;
        this.resultDataString = str;
        this.resultDataBundle = bundle;
        this.errorCode = EnumC37701k2.NO_ERROR;
        this.errorDescription = null;
        this.errorThrowable = null;
    }

    public OperationResult() {
        this.success = true;
        this.resultDataString = null;
        this.resultDataBundle = null;
        this.errorCode = EnumC37701k2.NO_ERROR;
        this.errorDescription = null;
        this.errorThrowable = null;
    }

    public OperationResult(Bundle bundle, EnumC37701k2 enumC37701k2, String str, Throwable th) {
        this.success = false;
        this.resultDataString = null;
        this.resultDataBundle = bundle;
        this.errorCode = enumC37701k2;
        this.errorDescription = str;
        this.errorThrowable = th;
    }
}
