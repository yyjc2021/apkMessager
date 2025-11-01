package p000X;

import com.google.common.base.Present;

/* renamed from: X.9gD */
/* loaded from: classes5.dex */
public final class C201009gD {
    public C273418w A00;
    public C273418w A01;

    public void A00(EnumC175938Jd enumC175938Jd, String str) {
        C8LM c8lm = AbstractC165637oT.A0m(this.A01).A07;
        if (c8lm == null) {
            C78343kV.A03.A06("StateSyncManager", "Attempt to send data to state sync topic (%s) for an unavailable conference call.", enumC175938Jd);
            return;
        }
        String str2 = enumC175938Jd.topicName;
        Present present = new Present(str);
        C24750yX.A0G(str2, 0);
        C8LM.A01(c8lm, new KJC(c8lm, present, str2, 0));
    }
}
