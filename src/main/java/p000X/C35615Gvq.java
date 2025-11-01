package p000X;

import android.os.Parcelable;
import com.facebook.messaging.wellbeing.unknowncontact.reachabilitycontrols.model.ReachabilitySetting;
import com.facebook.messaging.wellbeing.unknowncontact.reachabilitycontrols.model.ReachabilitySettingsData;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gvq, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35615Gvq implements HOD {
    public final /* synthetic */ F4E A00;

    public C35615Gvq(F4E f4e) {
        this.A00 = f4e;
    }

    @Override // p000X.HOD
    public final void Bzv(ReachabilitySetting reachabilitySetting, String str) {
        F4E f4e = this.A00;
        Parcelable.Creator creator = ReachabilitySettingsData.CREATOR;
        ReachabilitySettingsData reachabilitySettingsData = f4e.A04;
        C24750yX.A0G(reachabilitySettingsData, 0);
        ImmutableList immutableList = reachabilitySettingsData.A00;
        ImmutableList.Builder builder = ImmutableList.builder();
        C4GG c4ggA0e = C18N.A0e(reachabilitySettingsData.A01);
        while (c4ggA0e.hasNext()) {
            ReachabilitySetting reachabilitySetting2 = (ReachabilitySetting) c4ggA0e.next();
            if (reachabilitySetting2.A06.equals(reachabilitySetting.A06)) {
                builder.add((Object) reachabilitySetting);
            } else {
                builder.add((Object) reachabilitySetting2);
            }
        }
        ImmutableList immutableListA01 = C1C4.A01(builder);
        String str2 = reachabilitySettingsData.A02;
        ReachabilitySettingsData reachabilitySettingsData2 = new ReachabilitySettingsData();
        reachabilitySettingsData2.A00 = immutableList;
        reachabilitySettingsData2.A01 = immutableListA01;
        reachabilitySettingsData2.A02 = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        f4e.A04 = reachabilitySettingsData2;
    }
}
