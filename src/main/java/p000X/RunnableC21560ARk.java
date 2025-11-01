package p000X;

import com.facebook.messaging.composer.mediaclips.avataraudiomessages.msys.data.AvatarAudioMessagePose;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.ARk, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21560ARk implements Runnable {
    public static final String __redex_internal_original_name = "AvatarAudioMessagesStateController$fetchAvailablePoses$1$onSuccess$1";
    public final /* synthetic */ C209609xw A00;
    public final /* synthetic */ List A01;

    public RunnableC21560ARk(C209609xw c209609xw, List list) {
        this.A00 = c209609xw;
        this.A01 = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AvatarAudioMessagePose avatarAudioMessagePose;
        C209609xw c209609xw = this.A00;
        ArrayList arrayList = c209609xw.A01;
        int iIndexOf = arrayList != null ? arrayList.indexOf(c209609xw.A00) : -1;
        AvatarAudioMessagePose avatarAudioMessagePose2 = AvatarAudioMessagePose.A0D;
        ArrayList arrayListA1D = AbstractC16250gj.A1D(avatarAudioMessagePose2);
        c209609xw.A01 = arrayListA1D;
        arrayListA1D.addAll(this.A01);
        ArrayList arrayList2 = c209609xw.A01;
        if (arrayList2 != null) {
            Iterator it = c209609xw.A05.iterator();
            while (it.hasNext()) {
                ((InterfaceC22102Afk) it.next()).CLA(arrayList2);
            }
        }
        if (c209609xw.A02) {
            ArrayList arrayList3 = c209609xw.A01;
            if (arrayList3 != null && arrayList3.size() > 1) {
                c209609xw.A01((AvatarAudioMessagePose) arrayList3.get(1));
            }
            c209609xw.A02 = false;
            return;
        }
        ArrayList arrayList4 = c209609xw.A01;
        if (arrayList4 == null || (avatarAudioMessagePose = (AvatarAudioMessagePose) AbstractC12100Xa.A0a(arrayList4, iIndexOf)) == null) {
            avatarAudioMessagePose = avatarAudioMessagePose2;
        }
        c209609xw.A01(avatarAudioMessagePose);
    }
}
