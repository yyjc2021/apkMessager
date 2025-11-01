package com.facebook.fbservice.service;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.stringformat.StringFormatUtil;
import java.io.Serializable;
import p000X.C3K8;
import p000X.C61592qo;
import p000X.EnumC37701k2;

@Deprecated
/* loaded from: classes2.dex */
public final class ServiceException extends Exception implements Parcelable, Serializable {
    public static final ServiceException A00 = new ServiceException(OperationResult.A00);
    public static final Parcelable.Creator CREATOR = new C61592qo(10);
    public EnumC37701k2 errorCode;
    public OperationResult result;

    public ServiceException(OperationResult operationResult) {
        StringBuilder sb = new StringBuilder();
        sb.append(operationResult.errorCode);
        sb.append(": ");
        sb.append(operationResult.errorDescription);
        super(sb.toString(), operationResult.errorThrowable);
        this.errorCode = operationResult.errorCode;
        this.result = operationResult;
    }

    public static ServiceException A00(Throwable th) {
        if (th instanceof ServiceException) {
            return (ServiceException) th;
        }
        return new ServiceException(OperationResult.A00(C3K8.A00(th), C3K8.A01(th), th));
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // java.lang.Throwable
    public String toString() {
        return StringFormatUtil.formatStrLocaleSafe("ServiceException errorCode=%s, result=%s", this.errorCode.name(), this.result.toString());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeSerializable(this.errorCode);
        parcel.writeParcelable(this.result, i);
    }
}
