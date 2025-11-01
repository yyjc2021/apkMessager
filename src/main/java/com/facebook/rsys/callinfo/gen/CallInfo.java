package com.facebook.rsys.callinfo.gen;

import com.facebook.djinni.msys.infra.McfReference;
import java.util.ArrayList;
import p000X.AbstractC165647oU;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C187028r1;
import p000X.C18P;
import p000X.C1RM;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public class CallInfo {
    public static InterfaceC881448s CONVERTER = new C187028r1(19);
    public static long sMcfTypeId;
    public final int expansionBehavior;
    public final boolean isAdminAddOnly;
    public final String name;
    public final int state;
    public final ArrayList threadAdminIds;
    public final String threadPhotoURL;

    public CallInfo(int i, String str, int i2, ArrayList arrayList, boolean z, String str2) {
        Object objValueOf = Integer.valueOf(i);
        if (objValueOf == null || (objValueOf = Integer.valueOf(i2)) == null || (objValueOf = Boolean.valueOf(z)) == null) {
            C1RM.A00(objValueOf);
            throw C0RU.createAndThrow();
        }
        this.state = i;
        this.name = str;
        this.expansionBehavior = i2;
        this.threadAdminIds = arrayList;
        this.isAdminAddOnly = z;
        this.threadPhotoURL = str2;
    }

    public static native CallInfo createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CallInfo) {
                CallInfo callInfo = (CallInfo) obj;
                if (this.state == callInfo.state) {
                    String str = this.name;
                    String str2 = callInfo.name;
                    if (str != null ? str.equals(str2) : str2 == null) {
                        if (this.expansionBehavior == callInfo.expansionBehavior) {
                            ArrayList arrayList = this.threadAdminIds;
                            ArrayList arrayList2 = callInfo.threadAdminIds;
                            if (arrayList == null) {
                                if (arrayList2 != null) {
                                    return false;
                                }
                            } else if (arrayList.equals(arrayList2)) {
                            }
                            if (this.isAdminAddOnly == callInfo.isAdminAddOnly) {
                                String str3 = this.threadPhotoURL;
                                String str4 = callInfo.threadPhotoURL;
                                if (str3 == null) {
                                    if (str4 != null) {
                                        return false;
                                    }
                                } else if (str3.equals(str4)) {
                                }
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((((527 + this.state) * 31) + C18P.A05(this.name)) * 31) + this.expansionBehavior) * 31) + AnonymousClass001.A00(this.threadAdminIds)) * 31) + (this.isAdminAddOnly ? 1 : 0)) * 31) + AbstractC93734aB.A04(this.threadPhotoURL);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CallInfo{state=");
        sbA0k.append(this.state);
        sbA0k.append(",name=");
        sbA0k.append(this.name);
        sbA0k.append(",expansionBehavior=");
        sbA0k.append(this.expansionBehavior);
        sbA0k.append(",threadAdminIds=");
        sbA0k.append(this.threadAdminIds);
        sbA0k.append(",isAdminAddOnly=");
        sbA0k.append(this.isAdminAddOnly);
        sbA0k.append(",threadPhotoURL=");
        return AbstractC165647oU.A0b(this.threadPhotoURL, sbA0k);
    }
}
