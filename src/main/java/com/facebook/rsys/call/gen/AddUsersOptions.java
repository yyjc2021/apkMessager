package com.facebook.rsys.call.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.rsys.callcontext.gen.CallContext;
import java.util.ArrayList;
import p000X.AbstractC165637oT;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C187028r1;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public class AddUsersOptions {
    public static InterfaceC881448s CONVERTER = C187028r1.A00(14);
    public static long sMcfTypeId;
    public final ArrayList customDataMessages;
    public final CallContext newCallContext;

    public AddUsersOptions(CallContext callContext, ArrayList arrayList) {
        this.newCallContext = callContext;
        this.customDataMessages = arrayList;
    }

    public static native AddUsersOptions createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AddUsersOptions) {
                AddUsersOptions addUsersOptions = (AddUsersOptions) obj;
                CallContext callContext = this.newCallContext;
                CallContext callContext2 = addUsersOptions.newCallContext;
                if (callContext != null ? callContext.equals(callContext2) : callContext2 == null) {
                    ArrayList arrayList = this.customDataMessages;
                    ArrayList arrayList2 = addUsersOptions.customDataMessages;
                    if (arrayList == null) {
                        if (arrayList2 != null) {
                            return false;
                        }
                    } else if (arrayList.equals(arrayList2)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((527 + AnonymousClass001.A00(this.newCallContext)) * 31) + AbstractC93734aB.A02(this.customDataMessages);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AddUsersOptions{newCallContext=");
        sbA0k.append(this.newCallContext);
        sbA0k.append(",customDataMessages=");
        return AbstractC165637oT.A0v(this.customDataMessages, sbA0k);
    }
}
