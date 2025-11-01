package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.prefs.shared.FbSharedPreferences;
import java.lang.ref.WeakReference;

/* renamed from: X.AFh, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21278AFh implements C4GU {
    public FbUserSession A00;
    public C8XH A01;
    public C181488gO A02;
    public Runnable A03;

    @Override // p000X.C4GU
    public void onSharedPreferenceChanged(FbSharedPreferences fbSharedPreferences, C28051Cd c28051Cd) {
        C24750yX.A0G(fbSharedPreferences, 0);
        WeakReference weakReference = this.A01.A00;
        C41681s6 c41681s6 = weakReference != null ? (C41681s6) weakReference.get() : null;
        C181488gO c181488gO = this.A02;
        if (c181488gO == null || c41681s6 == null) {
            return;
        }
        AbstractC165607oQ.A1O(c41681s6);
        Runnable runnable = this.A03;
        C24750yX.A0G(runnable, 4);
        Message message = c181488gO.A03;
        String strBGH = fbSharedPreferences.BGH(AbstractC165637oT.A0h());
        String str = message.A1f;
        if (str == null || !str.equals(strBGH)) {
            return;
        }
        runnable.run();
    }
}
