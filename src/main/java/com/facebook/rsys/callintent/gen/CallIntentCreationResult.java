package com.facebook.rsys.callintent.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC165647oU;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C187028r1;
import p000X.C1RM;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public class CallIntentCreationResult {
    public static InterfaceC881448s CONVERTER = new C187028r1(22);
    public static long sMcfTypeId;
    public final CallIntent callIntent;
    public final String collidedLocalCallId;
    public final int statusCode;

    public CallIntentCreationResult(CallIntent callIntent, int i, String str) {
        Integer numValueOf = Integer.valueOf(i);
        if (numValueOf == null) {
            C1RM.A00(numValueOf);
            throw C0RU.createAndThrow();
        }
        this.callIntent = callIntent;
        this.statusCode = i;
        this.collidedLocalCallId = str;
    }

    public static native CallIntentCreationResult createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CallIntentCreationResult) {
                CallIntentCreationResult callIntentCreationResult = (CallIntentCreationResult) obj;
                CallIntent callIntent = this.callIntent;
                CallIntent callIntent2 = callIntentCreationResult.callIntent;
                if (callIntent != null ? callIntent.equals(callIntent2) : callIntent2 == null) {
                    if (this.statusCode == callIntentCreationResult.statusCode) {
                        String str = this.collidedLocalCallId;
                        String str2 = callIntentCreationResult.collidedLocalCallId;
                        if (str == null) {
                            if (str2 != null) {
                                return false;
                            }
                        } else if (str.equals(str2)) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((527 + AnonymousClass001.A00(this.callIntent)) * 31) + this.statusCode) * 31) + AbstractC93734aB.A04(this.collidedLocalCallId);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CallIntentCreationResult{callIntent=");
        sbA0k.append(this.callIntent);
        sbA0k.append(",statusCode=");
        sbA0k.append(this.statusCode);
        sbA0k.append(",collidedLocalCallId=");
        return AbstractC165647oU.A0b(this.collidedLocalCallId, sbA0k);
    }
}
