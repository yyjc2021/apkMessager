package p000X;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.model.MontageBucket;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.threads.intents.UserThreadIntentHandler;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.SettableFuture;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.json.JSONException;

/* loaded from: classes7.dex */
public final class H8V implements C4LW {

    /* renamed from: $t */
    public final int f2041$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final String A04;

    public H8V(Object obj, Object obj2, Object obj3, Object obj4, String str, int i) {
        this.f2041$t = i;
        this.A04 = str;
        this.A03 = obj3;
        this.A01 = obj4;
        this.A00 = obj;
        this.A02 = obj2;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        switch (this.f2041$t) {
            case 0:
                C18960nH.A0F("ThreadCutoverViewOpenHelper", "failed to resolve one to one thread key");
                break;
            case 1:
                break;
            case 2:
                C18960nH.A08(C32189F4o.class, "Failed to download audio file", th, C18N.A1Z());
                ((AbstractC62992t9) this.A03).setException(th);
                break;
            case 3:
                C24750yX.A0G(th, 0);
                C18960nH.A0H("UserThreadIntentHandler", "Unable to complete resolveOneToOneThreadKeyAsync(...)", th);
                break;
            default:
                AbstractC93754aD.A0I(((Qm2) this.A03).A04).post(new HBQ((HQJ) this.A00));
                break;
        }
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) throws JSONException, NumberFormatException, IOException {
        AbstractC62992t9 abstractC62992t9;
        NullPointerException nullPointerExceptionA0R;
        C1CI c1ciA07;
        Runnable hf6;
        Handler handlerA0I;
        Runnable hbr;
        HT4 ht4;
        HT4 ht4A0J;
        C31438Emd c31438Emd;
        switch (this.f2041$t) {
            case 0:
                ThreadKey threadKey = (ThreadKey) obj;
                if (threadKey != null) {
                    C34234GDz c34234GDz = (C34234GDz) this.A03;
                    c1ciA07 = C273418w.A07(c34234GDz.A06);
                    hf6 = new HF6((Bundle) this.A00, (FbUserSession) this.A01, c34234GDz, threadKey, (ThreadKey) this.A02, this.A04);
                    break;
                } else {
                    return;
                }
            case 1:
                ThreadSummary threadSummary = (ThreadSummary) obj;
                ThreadKey threadKey2 = threadSummary != null ? threadSummary.A0i : (ThreadKey) this.A03;
                EGJ egj = (EGJ) this.A00;
                C0M4 c0m4 = egj.A0G;
                if (c0m4 != null) {
                    ((C145146q2) c0m4.get()).A03(EnumC131656Hr.A0D, C2KN.A0V, threadKey2, threadSummary, egj.A0k, null, 16);
                }
                if (threadKey2 != null) {
                    EnumC81693qi enumC81693qi = EnumC81693qi.A1R;
                    MontageBucket montageBucket = (MontageBucket) this.A01;
                    Boolean bool = (Boolean) this.A02;
                    String str = this.A04;
                    String strA0z = threadKey2.A0z();
                    NavigationTrigger navigationTrigger = egj.A0k;
                    String strA1A = navigationTrigger != null ? AbstractC165607oQ.A1A(navigationTrigger.A04, "rp") : null;
                    if (C18N.A1X(egj.A23, 72341203613391487L)) {
                        int i = strA1A != null ? Integer.parseInt(strA1A) : -1;
                        C3ME c3me = (C3ME) egj.A1e.get();
                        FbUserSession fbUserSession = egj.A0E;
                        Preconditions.checkNotNull(fbUserSession);
                        c3me.A02(enumC81693qi, bool.booleanValue() ? EnumC81763qp.ACTIVE_NOW : EnumC81763qp.OFFLINE, fbUserSession, montageBucket, egj.A0k, str, strA0z, i);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                Uri uri = (Uri) obj;
                if (uri == null) {
                    ((AbstractC62992t9) this.A03).setException(AnonymousClass001.A0R("No audio URI provided"));
                    return;
                }
                uri.toString();
                try {
                    Context context = (Context) this.A01;
                    InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
                    if (inputStreamOpenInputStream == null) {
                        abstractC62992t9 = (AbstractC62992t9) this.A03;
                        nullPointerExceptionA0R = AnonymousClass001.A0R("Failed to open audio URI");
                    } else {
                        ContentResolver contentResolver = context.getContentResolver();
                        String str2 = this.A04;
                        Uri uriA04 = null;
                        try {
                            uriA04 = C0C4.A04(str2);
                        } catch (SecurityException | UnsupportedOperationException unused) {
                        }
                        OutputStream outputStreamOpenOutputStream = contentResolver.openOutputStream(uriA04);
                        if (outputStreamOpenOutputStream != null) {
                            C32189F4o.A00((C32189F4o) this.A00, (SettableFuture) this.A03, inputStreamOpenInputStream, outputStreamOpenOutputStream, str2);
                            return;
                        } else {
                            inputStreamOpenInputStream.close();
                            abstractC62992t9 = (AbstractC62992t9) this.A03;
                            nullPointerExceptionA0R = AnonymousClass001.A0R("Failed to open URI shared by MWA");
                        }
                    }
                    abstractC62992t9.setException(nullPointerExceptionA0R);
                    return;
                } catch (IOException e) {
                    C18960nH.A08(C32189F4o.class, "Failed to open stream from returned input uri or provided output uri", e, C18N.A1Z());
                    ((AbstractC62992t9) this.A03).setException(e);
                    return;
                }
            case 3:
                ThreadKey threadKey3 = (ThreadKey) obj;
                if (threadKey3 != null) {
                    c1ciA07 = C273418w.A07(((UserThreadIntentHandler) this.A03).A02);
                    hf6 = new RunnableC36096HEm((Context) this.A00, (Intent) this.A02, threadKey3, (C83493uC) this.A01);
                    break;
                } else {
                    C18960nH.A0O("UserThreadIntentHandler", "When attempting to open E2EE thread, threadKey fetched is null for userId:%s", this.A04);
                    return;
                }
            default:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                if (abstractC1519679d == null || (ht4 = (HT4) abstractC1519679d.A03) == null || (ht4A0J = C18N.A0J(ht4, C31439Eme.class, 768356679, -1414460724)) == null || (c31438Emd = (C31438Emd) ht4A0J.A0L(-1087772684, C31438Emd.class, 260524500)) == null) {
                    C18960nH.A0G("downloadLyrics", "Error: FBMusicPickerLyricsQueryResponse returned unexpected null");
                    handlerA0I = AbstractC93754aD.A0I(((Qm2) this.A03).A04);
                    hbr = new HBR((HQJ) this.A00);
                } else {
                    Qm2 qm2 = (Qm2) this.A03;
                    Handler handlerA0I2 = AbstractC93754aD.A0I(qm2.A04);
                    HQJ hqj = (HQJ) this.A00;
                    handlerA0I2.post(new HBS(hqj));
                    C52534Pp1 c52534Pp1A00 = Qm2.A00((FbUserSession) this.A01, c31438Emd, this.A04);
                    TLS tls = (TLS) this.A02;
                    tls.A0O = c52534Pp1A00.A00;
                    tls.A0V = c52534Pp1A00.A02;
                    TG8 tg8 = new TG8(tls);
                    handlerA0I = AbstractC93754aD.A0I(qm2.A04);
                    hbr = new HDJ(hqj, tg8);
                }
                handlerA0I.post(hbr);
                return;
        }
        c1ciA07.A06(hf6);
    }
}
