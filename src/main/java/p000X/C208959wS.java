package p000X;

import com.facebook.messaging.data.repository.sharedmedia.SharedMediaDataModel;
import com.google.common.collect.ImmutableList;

/* renamed from: X.9wS */
/* loaded from: classes5.dex */
public final class C208959wS {
    public final /* synthetic */ SharedMediaDataModel A00;
    public final /* synthetic */ C197169Qk A01;
    public final /* synthetic */ String A02;

    public C208959wS(SharedMediaDataModel sharedMediaDataModel, C197169Qk c197169Qk, String str) {
        this.A01 = c197169Qk;
        this.A00 = sharedMediaDataModel;
        this.A02 = str;
    }

    public void A00(ImmutableList immutableList) {
        C197169Qk c197169Qk = this.A01;
        ImmutableList immutableListA0d = C18N.A0d(immutableList);
        String str = this.A02;
        ImmutableList.m410of();
        c197169Qk.A00(new SharedMediaDataModel(immutableListA0d, str, "SUCCESS"));
    }
}
