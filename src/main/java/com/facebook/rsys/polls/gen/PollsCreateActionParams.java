package com.facebook.rsys.polls.gen;

import com.facebook.djinni.msys.infra.McfReference;
import java.util.ArrayList;
import p000X.AbstractC165627oS;
import p000X.AbstractC165637oT;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C18N;
import p000X.C1RM;
import p000X.C51284OpR;
import p000X.InterfaceC881448s;

/* loaded from: classes10.dex */
public class PollsCreateActionParams {
    public static InterfaceC881448s CONVERTER = C51284OpR.A00(27);
    public static long sMcfTypeId;
    public final ArrayList options;
    public final String pollId;
    public final PollPermissionsModel pollPermissions;
    public final int pollType;
    public final String title;

    public PollsCreateActionParams(String str, String str2, ArrayList arrayList, int i, PollPermissionsModel pollPermissionsModel) {
        C1RM.A00(str);
        C1RM.A00(str2);
        AbstractC165627oS.A1Q(arrayList, i);
        C1RM.A00(pollPermissionsModel);
        this.pollId = str;
        this.title = str2;
        this.options = arrayList;
        this.pollType = i;
        this.pollPermissions = pollPermissionsModel;
    }

    public static native PollsCreateActionParams createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof PollsCreateActionParams) {
                PollsCreateActionParams pollsCreateActionParams = (PollsCreateActionParams) obj;
                if (!this.pollId.equals(pollsCreateActionParams.pollId) || !this.title.equals(pollsCreateActionParams.title) || !this.options.equals(pollsCreateActionParams.options) || this.pollType != pollsCreateActionParams.pollType || !this.pollPermissions.equals(pollsCreateActionParams.pollPermissions)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.pollPermissions, (AnonymousClass002.A03(this.options, AnonymousClass001.A04(this.title, AnonymousClass001.A04(this.pollId, 527))) + this.pollType) * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("PollsCreateActionParams{pollId=");
        sbA0k.append(this.pollId);
        sbA0k.append(",title=");
        sbA0k.append(this.title);
        sbA0k.append(",options=");
        sbA0k.append(this.options);
        sbA0k.append(",pollType=");
        sbA0k.append(this.pollType);
        sbA0k.append(",pollPermissions=");
        return AbstractC165637oT.A0v(this.pollPermissions, sbA0k);
    }
}
