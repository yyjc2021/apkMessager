package com.facebook.rsys.metaaivoicestate.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC165597oP;
import p000X.AbstractC165627oS;
import p000X.AbstractC165647oU;
import p000X.AnonymousClass001;
import p000X.C18P;
import p000X.InterfaceC881448s;
import p000X.S1J;

/* loaded from: classes11.dex */
public class UgcBotChangeResult {
    public static InterfaceC881448s CONVERTER = S1J.A00(74);
    public static long sMcfTypeId;
    public final String error;
    public final int reqId;
    public final int statusCode;

    public UgcBotChangeResult(int i, int i2, String str) {
        AbstractC165627oS.A1Q(Integer.valueOf(i), i2);
        this.reqId = i;
        this.statusCode = i2;
        this.error = str;
    }

    public static native UgcBotChangeResult createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof UgcBotChangeResult) {
                UgcBotChangeResult ugcBotChangeResult = (UgcBotChangeResult) obj;
                if (this.reqId == ugcBotChangeResult.reqId && this.statusCode == ugcBotChangeResult.statusCode) {
                    String str = this.error;
                    String str2 = ugcBotChangeResult.error;
                    if (str != null ? !str.equals(str2) : str2 != null) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((527 + this.reqId) * 31) + this.statusCode) * 31) + C18P.A05(this.error);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("UgcBotChangeResult{reqId=");
        sbA0k.append(this.reqId);
        sbA0k.append(AbstractC165597oP.A00(266));
        sbA0k.append(this.statusCode);
        sbA0k.append(",error=");
        return AbstractC165647oU.A0b(this.error, sbA0k);
    }
}
