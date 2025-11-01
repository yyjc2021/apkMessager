package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;

/* renamed from: X.Gu0, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35537Gu0 implements HO2 {
    public Context A00;
    public FbUserSession A01;
    public C0M4 A02;
    public C0M4 A03;
    public HO1 A04;

    @Override // p000X.HO2
    public void DAf(ThreadKey threadKey, int i, boolean z) {
        if (!AbstractC31971Xk.A00(this.A00)) {
            this.A03.get();
            Context context = this.A00;
            C24750yX.A0I(context, threadKey);
            ParcelableSecondaryData parcelableSecondaryData = ParcelableSecondaryData.A01;
            C24750yX.A0D(parcelableSecondaryData);
            Intent intentA00 = AbstractC32223F6c.A00(context, threadKey, parcelableSecondaryData, null, null, i, false, z);
            intentA00.setExtrasClassLoader(C35537Gu0.class.getClassLoader());
            this.A04.DBq(intentA00);
            return;
        }
        FbUserSession fbUserSession = this.A01;
        C5Vq c5Vq = (C5Vq) this.A02.get();
        EnumC28021Bz enumC28021Bz = EnumC28021Bz.A0Y;
        C24750yX.A0I(fbUserSession, threadKey);
        Intent intentA002 = C5Vq.A00(c5Vq, "com.facebook.orca.chatheads.ACTION_OPEN_CHAT_HEAD_FOR_THREAD_SETTINGS");
        intentA002.putExtra(AbstractC93724aA.A00(73), threadKey);
        intentA002.putExtra(AnonymousClass000.A00(9), "open_thread_settings");
        intentA002.putExtra("extra_thread_view_source", enumC28021Bz);
        intentA002.putExtra("start_thread_settings_fragment", i);
        intentA002.putExtra("extra_thread_view_message_to_show", (Parcelable) null);
        C5Vq.A01(intentA002, fbUserSession, c5Vq);
    }
}
