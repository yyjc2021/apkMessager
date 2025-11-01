package p000X;

import android.content.Intent;
import android.net.Uri;
import androidx.activity.result.ActivityResult;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.DFm, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27939DFm implements C0NP {
    public final /* synthetic */ Intent A00;
    public final /* synthetic */ FragmentActivity A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ ThreadKey A03;
    public final /* synthetic */ C22572Anr A04;
    public final /* synthetic */ C03G A05;

    public C27939DFm(Intent intent, FragmentActivity fragmentActivity, FbUserSession fbUserSession, ThreadKey threadKey, C22572Anr c22572Anr, C03G c03g) {
        this.A04 = c22572Anr;
        this.A00 = intent;
        this.A01 = fragmentActivity;
        this.A03 = threadKey;
        this.A02 = fbUserSession;
        this.A05 = c03g;
    }

    @Override // p000X.C0NP
    public /* bridge */ /* synthetic */ void Bnz(Object obj) {
        Intent intent;
        Uri data;
        ActivityResult activityResult = (ActivityResult) obj;
        if (activityResult.A00 != -1 || (intent = activityResult.A01) == null || (data = intent.getData()) == null) {
            return;
        }
        C22572Anr c22572Anr = this.A04;
        String type = this.A00.getType();
        FragmentActivity fragmentActivity = this.A01;
        ThreadKey threadKey = this.A03;
        FbUserSession fbUserSession = this.A02;
        Integer num = C0RG.A00;
        AbstractC42681u7.A02(null, AbstractC43031uk.A02(num), new C29051DmD(threadKey, c22572Anr, fragmentActivity, fbUserSession, data, type, null, 7), AbstractC43031uk.A06(num), 2);
        AbstractC10740Re abstractC10740Re = (AbstractC10740Re) this.A05.element;
        if (abstractC10740Re != null) {
            abstractC10740Re.A00();
        }
    }
}
