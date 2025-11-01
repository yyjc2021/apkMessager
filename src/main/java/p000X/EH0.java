package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.forked.viewer.model.AudienceControlData;
import com.facebook.messaging.montage.model.MontageBucket;
import com.facebook.messaging.montage.model.MontageCard;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class EH0 {
    public AudienceControlData A00;
    public ImmutableList A01;
    public final FbUserSession A02;
    public final C0M4 A03 = new C271918d(242);
    public final MontageBucket A04;
    public final Context A05;

    public EH0(Context context, FbUserSession fbUserSession, MontageBucket montageBucket) {
        this.A05 = context;
        this.A04 = montageBucket;
        this.A02 = fbUserSession;
        ImmutableList immutableList = montageBucket.A03;
        ImmutableList.Builder builder = new ImmutableList.Builder();
        if (immutableList != null) {
            C4GG it = immutableList.iterator();
            while (it.hasNext()) {
                builder.add((Object) ((HTL) this.A03.get()).A0m(this.A02, (MontageCard) it.next()));
            }
        }
        this.A01 = builder.build();
    }
}
