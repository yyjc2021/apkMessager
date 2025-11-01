package p000X;

import com.facebook.messaging.avatar.plugins.dataload.messagerowdata.AvatarMessageRowData;

/* renamed from: X.AIv, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21365AIv implements InterfaceC30100E8m {
    public final /* synthetic */ AvatarMessageRowData A00;

    public C21365AIv(AvatarMessageRowData avatarMessageRowData) {
        this.A00 = avatarMessageRowData;
    }

    @Override // p000X.InterfaceC30100E8m
    public final void Bqf(BWS bws, String str, boolean z) {
        if (bws != null) {
            AvatarMessageRowData avatarMessageRowData = this.A00;
            C476427v c476427v = (C476427v) avatarMessageRowData.A08.getValue();
            String str2 = avatarMessageRowData.A04.A1f;
            if (str2 == null) {
                str2 = "";
            }
            c476427v.A03(new C195019Hy(str2, true, 0));
        }
    }
}
