package com.facebook.rsys.polls.gen;

import com.facebook.djinni.msys.infra.McfReference;
import java.util.ArrayList;
import p000X.AbstractC165617oR;
import p000X.AbstractC165627oS;
import p000X.AbstractC165637oT;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C187028r1;
import p000X.C18N;
import p000X.C1RM;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public class PollModel {
    public static InterfaceC881448s CONVERTER = C187028r1.A00(62);
    public static long sMcfTypeId;
    public final PollParticipantModel creator;

    /* renamed from: id */
    public final String f3817id;
    public final ArrayList options;
    public final PollPermissionsModel permissions;
    public final int state;
    public final String title;
    public final int type;

    public PollModel(String str, PollParticipantModel pollParticipantModel, ArrayList arrayList, String str2, int i, int i2, PollPermissionsModel pollPermissionsModel) {
        AbstractC165617oR.A1Y(str, pollParticipantModel, arrayList);
        AbstractC165627oS.A1Q(str2, i);
        C1RM.A00(Integer.valueOf(i2));
        C1RM.A00(pollPermissionsModel);
        this.f3817id = str;
        this.creator = pollParticipantModel;
        this.options = arrayList;
        this.title = str2;
        this.type = i;
        this.state = i2;
        this.permissions = pollPermissionsModel;
    }

    public static native PollModel createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof PollModel) {
                PollModel pollModel = (PollModel) obj;
                if (!this.f3817id.equals(pollModel.f3817id) || !this.creator.equals(pollModel.creator) || !this.options.equals(pollModel.options) || !this.title.equals(pollModel.title) || this.type != pollModel.type || this.state != pollModel.state || !this.permissions.equals(pollModel.permissions)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.permissions, (((AnonymousClass001.A04(this.title, AnonymousClass002.A03(this.options, AnonymousClass002.A03(this.creator, AnonymousClass001.A04(this.f3817id, 527)))) + this.type) * 31) + this.state) * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("PollModel{id=");
        sbA0k.append(this.f3817id);
        sbA0k.append(",creator=");
        sbA0k.append(this.creator);
        sbA0k.append(",options=");
        sbA0k.append(this.options);
        sbA0k.append(",title=");
        sbA0k.append(this.title);
        sbA0k.append(",type=");
        sbA0k.append(this.type);
        sbA0k.append(",state=");
        sbA0k.append(this.state);
        sbA0k.append(",permissions=");
        return AbstractC165637oT.A0v(this.permissions, sbA0k);
    }
}
