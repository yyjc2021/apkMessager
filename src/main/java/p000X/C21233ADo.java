package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;
import org.json.JSONException;

/* renamed from: X.ADo, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21233ADo implements HPK {
    public final /* synthetic */ View A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ ThreadKey A02;
    public final /* synthetic */ C21469ANx A03;
    public final /* synthetic */ C209869yh A04;
    public final /* synthetic */ ImmutableList A05;

    public C21233ADo(View view, FbUserSession fbUserSession, ThreadKey threadKey, C21469ANx c21469ANx, C209869yh c209869yh, ImmutableList immutableList) {
        this.A04 = c209869yh;
        this.A01 = fbUserSession;
        this.A02 = threadKey;
        this.A05 = immutableList;
        this.A00 = view;
        this.A03 = c21469ANx;
    }

    @Override // p000X.HPK
    public void Bq1() throws JSONException, NumberFormatException {
        FbUserSession fbUserSession = this.A01;
        ThreadKey threadKey = this.A02;
        ImmutableList immutableList = this.A05;
        Context contextA0B = AbstractC93734aB.A0B(this.A00);
        ((C145146q2) AbstractC29061Hl.A06(fbUserSession, 67411)).A04(threadKey, null, null, immutableList, 5);
        C209869yh.A00(contextA0B, fbUserSession, threadKey, this.A03.A00, false);
    }

    @Override // p000X.HPK
    public void CdK() throws JSONException, NumberFormatException {
        FbUserSession fbUserSession = this.A01;
        ThreadKey threadKey = this.A02;
        ImmutableList immutableList = this.A05;
        Context contextA0B = AbstractC93734aB.A0B(this.A00);
        ((C145146q2) AbstractC29061Hl.A06(fbUserSession, 67411)).A04(threadKey, null, null, immutableList, 10);
        C209869yh.A00(contextA0B, fbUserSession, threadKey, this.A03.A00, true);
    }
}
