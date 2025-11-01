package com.facebook.rsys.polls.gen;

import com.facebook.djinni.msys.infra.McfReference;
import java.util.ArrayList;
import p000X.AbstractC165617oR;
import p000X.AbstractC165637oT;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C187028r1;
import p000X.C18M;
import p000X.C18N;
import p000X.C1RM;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public class PollOptionModel {
    public static InterfaceC881448s CONVERTER = C187028r1.A00(64);
    public static long sMcfTypeId;
    public final PollOptionContentModel content;

    /* renamed from: id */
    public final String f3818id;
    public final PollOptionPermissionsModel permissions;
    public final float voteFraction;
    public final ArrayList voters;

    public PollOptionModel(String str, PollOptionContentModel pollOptionContentModel, ArrayList arrayList, float f, PollOptionPermissionsModel pollOptionPermissionsModel) {
        AbstractC165617oR.A1Y(str, pollOptionContentModel, arrayList);
        C1RM.A00(Float.valueOf(f));
        C1RM.A00(pollOptionPermissionsModel);
        this.f3818id = str;
        this.content = pollOptionContentModel;
        this.voters = arrayList;
        this.voteFraction = f;
        this.permissions = pollOptionPermissionsModel;
    }

    public static native PollOptionModel createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof PollOptionModel) {
                PollOptionModel pollOptionModel = (PollOptionModel) obj;
                if (!this.f3818id.equals(pollOptionModel.f3818id) || !this.content.equals(pollOptionModel.content) || !this.voters.equals(pollOptionModel.voters) || this.voteFraction != pollOptionModel.voteFraction || !this.permissions.equals(pollOptionModel.permissions)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.permissions, C18N.A01(AnonymousClass002.A03(this.voters, AnonymousClass002.A03(this.content, AnonymousClass001.A04(this.f3818id, 527))), this.voteFraction));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("PollOptionModel{id=");
        sbA0k.append(this.f3818id);
        sbA0k.append(C18M.A00(263));
        sbA0k.append(this.content);
        sbA0k.append(",voters=");
        sbA0k.append(this.voters);
        sbA0k.append(",voteFraction=");
        sbA0k.append(this.voteFraction);
        sbA0k.append(",permissions=");
        return AbstractC165637oT.A0v(this.permissions, sbA0k);
    }
}
