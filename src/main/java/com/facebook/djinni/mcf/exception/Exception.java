package com.facebook.djinni.mcf.exception;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC10760Rg;
import p000X.C18P;
import p000X.InterfaceC881448s;
import p000X.S1J;

/* loaded from: classes11.dex */
public class Exception extends Throwable {
    public static InterfaceC881448s CONVERTER = S1J.A00(0);
    public static long sMcfTypeId;
    public final String message;

    public Exception(String str) {
        super(str);
        this.message = str;
    }

    public static native Exception createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof Exception) {
                String str = this.message;
                String str2 = ((Exception) obj).message;
                if (str != null ? !str.equals(str2) : str2 != null) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 527 + C18P.A05(this.message);
    }

    @Override // java.lang.Throwable
    public String toString() {
        return AbstractC10760Rg.A0k("Exception{message=", this.message, "}");
    }
}
